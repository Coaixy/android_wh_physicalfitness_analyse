package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.httpmanager.interceptor.NetExceptionInterceptor;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiCall;
import com.zjwh.android_wh_physicalfitness.net.RetrofitClient;
import com.zjwh.android_wh_physicalfitness.utils.log.LogUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/RetrofitClient;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/ApiCall;", "isAddInterceptor", "", "(Z)V", "isAddInterceptors", "configOkHttpBuilder", "Lokhttp3/OkHttpClient$Builder;", "builder", "createLoggerInterceptor", "Lokhttp3/Interceptor;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RetrofitClient extends ApiCall {
    private final boolean isAddInterceptors;

    public RetrofitClient() {
        this(false, 1, null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.StringBuffer] */
    private final Interceptor createLoggerInterceptor() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new StringBuffer();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: no0
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                RetrofitClient.createLoggerInterceptor$lambda$0(Ref.ObjectRef.this, str);
            }
        });
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        return httpLoggingInterceptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.StringBuffer] */
    public static final void createLoggerInterceptor$lambda$0(Ref.ObjectRef logBuilder, String message) {
        Intrinsics.checkNotNullParameter(logBuilder, "$logBuilder");
        Intrinsics.checkNotNullParameter(message, "message");
        if (StringsKt.startsWith$default(message, "--> END", false, 2, (Object) null) || StringsKt.startsWith$default(message, "<-- END", false, 2, (Object) null)) {
            ((StringBuffer) logBuilder.element).append("\n");
            ((StringBuffer) logBuilder.element).append(message);
            LogUtil logUtil = LogUtil.INSTANCE;
            String stringBuffer = ((StringBuffer) logBuilder.element).toString();
            Intrinsics.checkNotNullExpressionValue(stringBuffer, "toString(...)");
            logUtil.d(stringBuffer);
            return;
        }
        if (!StringsKt.startsWith$default(message, "-->", false, 2, (Object) null) && !StringsKt.startsWith$default(message, "<--", false, 2, (Object) null)) {
            ((StringBuffer) logBuilder.element).append("\n");
            ((StringBuffer) logBuilder.element).append(message);
        } else {
            ?? stringBuffer2 = new StringBuffer();
            logBuilder.element = stringBuffer2;
            stringBuffer2.append(message);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.ApiCall
    @NotNull
    public OkHttpClient.Builder configOkHttpBuilder(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.isAddInterceptors) {
            builder.addInterceptor(new NetExceptionInterceptor());
            builder.addInterceptor(new CommonParamInterceptor());
            builder.addInterceptor(new CommonEncryptionInterceptor());
        }
        return builder;
    }

    public RetrofitClient(boolean z) {
        this.isAddInterceptors = z;
    }

    public /* synthetic */ RetrofitClient(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
