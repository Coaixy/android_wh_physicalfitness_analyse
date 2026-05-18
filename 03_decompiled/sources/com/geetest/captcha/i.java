package com.geetest.captcha;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static String f4243a = "加载遇到一点麻烦";

    @NotNull
    public static String b = "网络错误";

    @NotNull
    public static String c = "网络链接超时";

    @NotNull
    public static String d = "证书错误";

    @NotNull
    public static String e = "参数不合法";

    @NotNull
    public static String f = "验证会话已取消";

    @NotNull
    public static String g = "不支持的 WebView 组件";

    public static void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_web_callback_error", "name");
        String string = applicationContext.getString(t.a(context, "gt4_web_callback_error", "string"));
        Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…gt4_web_callback_error\"))");
        f4243a = string;
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_web_view_load_error", "name");
        String string2 = applicationContext2.getString(t.a(context, "gt4_web_view_load_error", "string"));
        Intrinsics.checkNotNullExpressionValue(string2, "context.applicationConte…t4_web_view_load_error\"))");
        b = string2;
        Context applicationContext3 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_web_view_load_timeout", "name");
        String string3 = applicationContext3.getString(t.a(context, "gt4_web_view_load_timeout", "string"));
        Intrinsics.checkNotNullExpressionValue(string3, "context.applicationConte…_web_view_load_timeout\"))");
        c = string3;
        Context applicationContext4 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_web_view_ssl_error", "name");
        String string4 = applicationContext4.getString(t.a(context, "gt4_web_view_ssl_error", "string"));
        Intrinsics.checkNotNullExpressionValue(string4, "context.applicationConte…gt4_web_view_ssl_error\"))");
        d = string4;
        Context applicationContext5 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_parameter_config_error", "name");
        String string5 = applicationContext5.getString(t.a(context, "gt4_parameter_config_error", "string"));
        Intrinsics.checkNotNullExpressionValue(string5, "context.applicationConte…parameter_config_error\"))");
        e = string5;
        Context applicationContext6 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_user_cancel", "name");
        String string6 = applicationContext6.getString(t.a(context, "gt4_user_cancel", "string"));
        Intrinsics.checkNotNullExpressionValue(string6, "context.applicationConte…text, \"gt4_user_cancel\"))");
        f = string6;
        Context applicationContext7 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("gt4_device_not_supported", "name");
        String string7 = applicationContext7.getString(t.a(context, "gt4_device_not_supported", "string"));
        Intrinsics.checkNotNullExpressionValue(string7, "context.applicationConte…4_device_not_supported\"))");
        g = string7;
    }
}
