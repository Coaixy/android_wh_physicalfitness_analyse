package com.zjwh.android_wh_physicalfitness.httpmanager.interceptor;

import com.amap.api.services.core.AMapException;
import com.google.gson.JsonSyntaxException;
import com.zjwh.android_wh_physicalfitness.httpmanager.CommonLiveBus;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiException;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import java.io.EOFException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/NetExceptionInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Companion", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetExceptionInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetExceptionInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/httpmanager/interceptor/NetExceptionInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class NetExceptionInterceptor implements Interceptor {
    private static final int AUTHORITY_ERR = 401;
    private static final int DECRYPT_ERR = -999;
    private static final int NETWORK_ERR = 666;
    private static final int RESOURCE_ERR = 404;
    private static final int RESULT_ERR = 400;
    private static final int SERVICE_ERR = 500;
    private static final int UNKNOWN_ERR = 402;

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        BufferedSource source;
        Buffer clone;
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = null;
        try {
            Response proceed = chain.proceed(chain.request());
            if (!proceed.isSuccessful()) {
                int code = proceed.code();
                if (code == 401) {
                    RequestManager.INSTANCE.cancelAllRequests();
                    CommonLiveBus.INSTANCE.getUnAuthorized().postValue(Boolean.TRUE);
                    throw new ApiException(new BasicBean("", 401, "失效异常"));
                }
                if (code == 402) {
                    throw new ApiException(new BasicBean("", 402, "服务器开小差"));
                }
                if (code != 404) {
                    throw new ApiException(new BasicBean("", proceed.code(), "网络连接错误"));
                }
                throw new ApiException(new BasicBean("", 404, "接口地址错误"));
            }
            ResponseBody body = proceed.body();
            if (body != null && (source = body.getSource()) != null) {
                source.request(Long.MAX_VALUE);
                Buffer buffer = source.getBuffer();
                if (buffer != null && (clone = buffer.clone()) != null) {
                    Charset defaultCharset = Charset.defaultCharset();
                    Intrinsics.checkNotNullExpressionValue(defaultCharset, "defaultCharset(...)");
                    str = clone.readString(defaultCharset);
                }
            }
            if (Intrinsics.areEqual(proceed.request().method(), "POST") && str == null) {
                throw new ApiException(new BasicBean("", DECRYPT_ERR, "GSON解析错误"));
            }
            return proceed;
        } catch (Exception e) {
            e.printStackTrace();
            BasicBean basicBean = new BasicBean("", DECRYPT_ERR, AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
            if (e instanceof SocketTimeoutException) {
                basicBean.setErrorCode(400);
                basicBean.setErrorMsg("网络请求超时");
                throw new ApiException(basicBean);
            }
            if (ConnectException.class.isAssignableFrom(e.getClass()) || (e instanceof UnknownHostException)) {
                basicBean.setErrorCode(400);
                basicBean.setErrorMsg("请检查您的网络设置");
                throw new ApiException(basicBean);
            }
            if (e instanceof SocketException) {
                String message = e.getMessage();
                Intrinsics.checkNotNull(message);
                if (!StringsKt.contains$default((CharSequence) message, (CharSequence) "Socket closed", false, 2, (Object) null)) {
                    basicBean.setErrorCode(500);
                    basicBean.setErrorMsg("连接异常");
                    throw new ApiException(basicBean);
                }
            } else if (e instanceof IOException) {
                String message2 = e.getMessage();
                Intrinsics.checkNotNull(message2);
                if (!StringsKt.contains$default((CharSequence) message2, (CharSequence) "Canceled", false, 2, (Object) null)) {
                    basicBean.setErrorCode(666);
                    basicBean.setErrorMsg("数据解析异常");
                    throw new ApiException(basicBean);
                }
            } else if (e instanceof JsonSyntaxException) {
                String message3 = e.getMessage();
                Intrinsics.checkNotNull(message3);
                if (!StringsKt.contains$default((CharSequence) message3, (CharSequence) "Canceled", false, 2, (Object) null)) {
                    basicBean.setErrorCode(DECRYPT_ERR);
                    basicBean.setErrorMsg("GSON解析错误");
                    throw new ApiException(basicBean);
                }
            } else if (EOFException.class.isAssignableFrom(e.getClass())) {
                basicBean.setErrorCode(400);
                basicBean.setErrorMsg("请检查您的网络设置");
                throw new ApiException(basicBean);
            }
            throw new ApiException(basicBean);
        }
    }
}
