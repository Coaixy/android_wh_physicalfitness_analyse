package com.xiaomi.onetrack;

import android.content.Context;
import android.content.Intent;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.api.m;
import com.xiaomi.onetrack.f.a;
import com.xiaomi.onetrack.util.i;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class OneTrack {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f11850a;
    private static boolean b;
    private static boolean c;
    private m d;

    public interface ICommonPropertyProvider {
        Map<String, Object> getDynamicProperty(String str);
    }

    public interface IEventHook {
        boolean isCustomDauEvent(String str);

        boolean isRecommendEvent(String str);
    }

    public enum Mode {
        APP(s.d(new byte[]{7, 68, 67}, "f432f0")),
        PLUGIN(s.d(new byte[]{19, 88, 70, 5, 92, 95}, "c43b51")),
        SDK(s.d(new byte[]{75, 2, 94}, "8f5f8a"));


        /* renamed from: a, reason: collision with root package name */
        private String f11852a;

        Mode(String str) {
            this.f11852a = str;
        }

        public String getType() {
            return this.f11852a;
        }
    }

    public enum NetType {
        NOT_CONNECTED(s.d(new byte[]{47, Byte.MAX_VALUE, 45, 112}, "a0c5d0")),
        MOBILE_2G(s.d(new byte[]{0, 119}, "2023c3")),
        MOBILE_3G(s.d(new byte[]{11, 116}, "83ecca")),
        MOBILE_4G(s.d(new byte[]{1, 114}, "556055")),
        MOBILE_5G(s.d(new byte[]{4, 116}, "1304b4")),
        WIFI(s.d(new byte[]{50, 122, 113, Byte.MAX_VALUE}, "e3766f")),
        ETHERNET(s.d(new byte[]{33, 102, 123, 115, 101, 122, 36, 49}, "d23674")),
        UNKNOWN(s.d(new byte[]{55, 40, 124, 125, 123, 49, 47}, "bf734f")),
        CONNECTED(s.d(new byte[]{119, 45, 121, Byte.MAX_VALUE, 39, 115, 53, 32, 118}, "4b71b0"));


        /* renamed from: a, reason: collision with root package name */
        private String f11853a;

        NetType(String str) {
            this.f11853a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f11853a;
        }
    }

    public enum UserIdType {
        XIAOMI(s.d(new byte[]{73, 88, 83, 92, 92, 12}, "11231e")),
        PHONE_NUMBER(s.d(new byte[]{71, 14, 88, 93, 83, 103, 15, 16, 95, 82, 82, Ascii.DC4}, "7f7368")),
        WEIXIN(s.d(new byte[]{78, 85, 15, Ascii.RS, 93, 90}, "90ff44")),
        WEIBO(s.d(new byte[]{68, 84, 92, 85, 14}, "3157a4")),
        QQ(s.d(new byte[]{Ascii.NAK, 19}, "dbd641")),
        OTHER(s.d(new byte[]{12, 67, 12, 87, 69}, "c7d27d"));


        /* renamed from: a, reason: collision with root package name */
        private String f11854a;

        UserIdType(String str) {
            this.f11854a = str;
        }

        public String getUserIdType() {
            return this.f11854a;
        }
    }

    private OneTrack(Context context, Configuration configuration) {
        a.a(context.getApplicationContext());
        this.d = new m(context, configuration);
        setEventHook(new DefaultEventHook());
    }

    private static void a(Context context) {
        if (context == null) {
            throw new IllegalStateException(s.d(new byte[]{87, 90, 91, 76, 83, Ascii.EM, Ascii.NAK, 69, 91, 67, Ascii.ETB, 8, 65, 89, 89, Ascii.EM}, "45586a"));
        }
        a.a(context.getApplicationContext());
    }

    public static OneTrack createInstance(Context context, Configuration configuration) {
        return new OneTrack(context, configuration);
    }

    public static boolean isDisable() {
        return f11850a;
    }

    public static boolean isRestrictGetNetworkInfo() {
        return c;
    }

    public static boolean isUseSystemNetTrafficOnly() {
        return b;
    }

    public static void registerCrashHook(Context context) {
        CrashAnalysis.a(context);
    }

    public static String sdkVersion() {
        return s.d(new byte[]{11, Ascii.US, 0, 77, 80}, "911cb6");
    }

    public static void setAccessNetworkEnable(Context context, final boolean z) {
        a(context);
        i.a(new Runnable() { // from class: com.xiaomi.onetrack.OneTrack.1
            @Override // java.lang.Runnable
            public void run() {
                com.xiaomi.onetrack.c.i.a(z);
                com.xiaomi.onetrack.c.i.b(z);
            }
        });
    }

    public static void setDebugMode(boolean z) {
        p.a(z);
    }

    public static void setDisable(boolean z) {
        f11850a = z;
    }

    public static void setRestrictGetNetworkInfo(boolean z) {
        c = z;
    }

    public static void setTestMode(boolean z) {
        p.b(z);
    }

    public static void setUseSystemNetTrafficOnly() {
        b = true;
    }

    public void adTrack(String str, Map<String, Object> map) {
        this.d.a(str, map, (List<String>) null);
    }

    public String appActiveBroadcast(Intent intent) {
        return this.d.a(intent);
    }

    public void clearCommonProperty() {
        this.d.a();
    }

    public String getAndroidId(Context context) {
        return this.d.b(context);
    }

    public String getInstanceId() {
        return this.d.b();
    }

    public String getOAID(Context context) {
        return this.d.a(context);
    }

    public boolean hasMemoryOaid() {
        return this.d.d();
    }

    public void login(String str, UserIdType userIdType, Map<String, Object> map) {
        login(str, userIdType, map, false);
    }

    public void logout() {
        logout(null, false);
    }

    public void refreshGetOaidTime() {
        this.d.c();
    }

    public void removeCommonProperty(String str) {
        this.d.b(str);
    }

    public void setBasicModeEnable(boolean z) {
        this.d.c(z);
    }

    public void setCloseOaidDependMsaSDK(boolean z) {
        this.d.d(z);
    }

    public void setCommonProperty(Map<String, Object> map) {
        this.d.c(map);
    }

    public void setCustomPrivacyPolicyAccepted(boolean z) {
        this.d.b(z);
    }

    public void setDynamicCommonProperty(ICommonPropertyProvider iCommonPropertyProvider) {
        this.d.a(iCommonPropertyProvider);
    }

    public void setEventHook(IEventHook iEventHook) {
        this.d.a(iEventHook);
    }

    public void setInstanceId(String str) {
        this.d.c(str);
    }

    public void setUserProfile(String str, Object obj) {
        this.d.a(str, obj);
    }

    public void track(String str, List<String> list, Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put(s.d(new byte[]{3, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 104, 10, 0}, "f8e7cd"), String.join(s.d(new byte[]{Ascii.ESC}, "754673"), list));
        this.d.a(str, (Map<String, Object>) hashMap);
    }

    public void trackEventFromH5(String str) {
        this.d.a(str);
    }

    public void trackPluginEvent(String str, String str2, Map<String, Object> map) {
        this.d.a(str, str2, map);
    }

    public void trackServiceQualityEvent(ServiceQualityEvent serviceQualityEvent) {
        this.d.a(serviceQualityEvent);
    }

    public void userProfileIncrement(String str, Number number) {
        this.d.a(str, number);
    }

    public void adTrack(String str, Map<String, Object> map, List<String> list) {
        this.d.a(str, map, list);
    }

    public void login(String str, UserIdType userIdType, Map<String, Object> map, boolean z) {
        this.d.a(str, userIdType, map, z);
    }

    public void logout(Map<String, Object> map, boolean z) {
        this.d.a(map, z);
    }

    public void setUserProfile(Map<String, Object> map) {
        this.d.a(map);
    }

    public void track(String str, Map<String, Object> map) {
        this.d.a(str, map);
    }

    public void userProfileIncrement(Map<String, ? extends Number> map) {
        this.d.b(map);
    }
}
