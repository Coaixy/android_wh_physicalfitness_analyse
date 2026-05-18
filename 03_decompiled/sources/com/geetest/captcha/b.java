package com.geetest.captcha;

import android.content.Context;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.geetest.captcha.utils.LogUtils;
import com.geetest.gtc4.GeeGuard;
import com.geetest.gtc4.GeeGuardConfiguration;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    public static Map<String, ? extends JSONObject> f4237a;

    public static String a(Context context, String str) {
        try {
            LogUtils.f4252a.e("isGtc4Available");
            Object newInstance = GeeGuardConfiguration.Builder.class.newInstance();
            Method method = GeeGuardConfiguration.Builder.class.getMethod("setAppId", String.class);
            if (method != null) {
                method.invoke(newInstance, "54847f3301740c85982a1d3d566bd24e");
            }
            Method method2 = GeeGuardConfiguration.Builder.class.getMethod("setExtraInfo", HashMap.class);
            if (method2 != null) {
                method2.invoke(newInstance, f4237a);
            }
            Class cls = Boolean.TYPE;
            Method method3 = GeeGuardConfiguration.Builder.class.getMethod("setAlInfo", cls);
            if (method3 != null) {
                method3.invoke(newInstance, Boolean.FALSE);
            }
            Method method4 = GeeGuardConfiguration.Builder.class.getMethod("setDevInfo", cls);
            if (method4 != null) {
                method4.invoke(newInstance, Boolean.TRUE);
            }
            Method method5 = GeeGuardConfiguration.Builder.class.getMethod("setLevel", Integer.TYPE);
            if (method5 != null) {
                method5.invoke(newInstance, 1);
            }
            Method method6 = GeeGuardConfiguration.Builder.class.getMethod("addSignature", String.class);
            if (method6 != null) {
                method6.invoke(newInstance, str);
            }
            Method method7 = GeeGuardConfiguration.Builder.class.getMethod(JsonPOJOBuilder.DEFAULT_BUILD_METHOD, null);
            Object invoke = method7 != null ? method7.invoke(newInstance, null) : null;
            Method method8 = GeeGuard.class.getMethod("getData", Context.class, GeeGuardConfiguration.class);
            Object invoke2 = method8 != null ? method8.invoke(null, context, invoke) : null;
            if (invoke2 != null) {
                return (String) invoke2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Exception e) {
            LogUtils.f4252a.e("gtc4 date:" + e);
            return null;
        }
    }
}
