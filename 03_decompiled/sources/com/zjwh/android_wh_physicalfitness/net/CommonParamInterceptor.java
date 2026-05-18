package com.zjwh.android_wh_physicalfitness.net;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.huawei.hms.push.AttributionReporter;
import com.tencent.connect.common.Constants;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.HttpUtil;
import com.zjwh.android_wh_physicalfitness.utils.SPUtils;
import com.zjwh.android_wh_physicalfitness.utils.SignCode;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonParamInterceptor;", "Lokhttp3/Interceptor;", "()V", "getHeader", "", "", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonParamInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonParamInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/net/CommonParamInterceptor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,107:1\n215#2,2:108\n215#2,2:110\n*S KotlinDebug\n*F\n+ 1 CommonParamInterceptor.kt\ncom/zjwh/android_wh_physicalfitness/net/CommonParamInterceptor\n*L\n46#1:108,2\n50#1:110,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonParamInterceptor implements Interceptor {
    private final Map<String, String> getHeader() {
        UserInfo userInfo;
        String str;
        Object param = SPUtils.getParam(MyKey.HTTP_TOKEN, "");
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) param;
        Object param2 = SPUtils.getParam(MyKey.HTTP_UID, -1);
        Intrinsics.checkNotNull(param2, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) param2).intValue();
        if ((TextUtils.isEmpty(str2) || intValue == -1) && (userInfo = UserManager.getInstance().getUserInfo()) != null && !userInfo.isLogout()) {
            if (TextUtils.isEmpty(str2)) {
                str2 = userInfo.getToken();
            }
            if (intValue == -1) {
                intValue = userInfo.getUid();
            }
            SPUtils.setParam(MyKey.HTTP_TOKEN, TextUtils.isEmpty(str2) ? "" : str2);
            SPUtils.setParam(MyKey.HTTP_UID, Integer.valueOf(intValue));
        }
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(currentTimeMillis);
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(str2) || intValue < 0) {
            str = "";
        } else {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("timeStamp", sb2);
            arrayMap.put("token", str2);
            arrayMap.put("uid", Integer.valueOf(intValue));
            str = SignCode.getSign(arrayMap, MyApplication.INSTANCE.getMInstance().getString(R.string.md5_sign_salt));
        }
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put("Accept", "application/json");
        arrayMap2.put("Content-Type", "application/json");
        String str3 = CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_VERSION_NAME);
        if (str3 == null) {
            str3 = "";
        }
        arrayMap2.put(AttributionReporter.APP_VERSION, str3);
        String deviceId = CacheDataUtils.getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
        arrayMap2.put("DeviceId", deviceId);
        String str4 = CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_OS_VERSION);
        if (str4 == null) {
            str4 = "";
        }
        arrayMap2.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, str4);
        String str5 = CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_DEVICE_NAME);
        if (str5 == null) {
            str5 = "";
        }
        arrayMap2.put(CacheDataUtils.DEVICE_KEY_DEVICE_NAME, str5);
        arrayMap2.put("osType", "0");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(intValue);
        arrayMap2.put("uid", sb3.toString());
        if (str2 == null) {
            str2 = "";
        }
        arrayMap2.put("token", str2);
        arrayMap2.put("timeStamp", sb2);
        arrayMap2.put("tokenSign", str != null ? str : "");
        String uuid = Utils.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        arrayMap2.put(Constants.NONCE, uuid);
        return arrayMap2;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Log.i("请求地址", request.url().getUrl());
        boolean endsWith$default = StringsKt.endsWith$default(request.url().getUrl(), "api/v76/datacollection/verify", false, 2, (Object) null);
        Request.Builder newBuilder = request.newBuilder();
        newBuilder.addHeader("Accept", "application/json");
        newBuilder.addHeader("Content-Type", "application/json");
        newBuilder.addHeader(AttributionReporter.APP_VERSION, String.valueOf(CacheDataUtils.getDeviceInfo().get(CacheDataUtils.DEVICE_KEY_VERSION_NAME)));
        if (endsWith$default) {
            for (Map.Entry<String, String> entry : getHeader().entrySet()) {
                newBuilder.addHeader(entry.getKey(), entry.getValue());
            }
        } else {
            Map<String, String> headerMap = HttpUtil.getHeaderMap(MyApplication.INSTANCE.getMInstance());
            Intrinsics.checkNotNullExpressionValue(headerMap, "getHeaderMap(...)");
            for (Map.Entry<String, String> entry2 : headerMap.entrySet()) {
                String key = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                String value = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                newBuilder.addHeader(key, value);
            }
        }
        return chain.proceed(newBuilder.build());
    }
}
