package com.xiaomi.onetrack.api;

import android.content.Context;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.ServiceQualityEvent;
import com.xiaomi.onetrack.f.b;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.Map;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{39, SignedBytes.MAX_POWER_OF_TWO, 7, 86, 16, 124, 0, 17, 83, 114, 66, 15, 14, 82, 7, 74}, "b6b8d8");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11898a = ijiami_1011.s.s.s.d(new byte[]{33}, "cdb65f");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{41}, "a2990c");

    public static String a(long j, String str, long j2, long j3, Configuration configuration, OneTrack.IEventHook iEventHook, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{14, 87, 82, 76, 68, 87, 2, 14, 109, 69, 71, 1, 19, 88, 83, 93}, "a97866"), configuration, iEventHook, vVar, z, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{84, 81, 66, 71, 59, 19, 4, Ascii.ETB, 109, 83, 88, 2, 93}, "8013de"), j);
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{85, 86, 65, 71, 111, 19, 4, Ascii.ETB, 109, 94, 86, 11, 92}, "97230e"), str);
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{86, 70, Ascii.DC4, Base64.padSymbol, 65, 6, 19, 58, 81, 95, 83, 3}, "53fb7c"), j2);
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{8, 80, SignedBytes.MAX_POWER_OF_TWO, 69, 103, Ascii.SYN, 17, 2, SignedBytes.MAX_POWER_OF_TWO, 81, 83, 3, 59, 69, 90, 92, 93}, "d1318c"), j3);
        jSONObject.put(f11898a, jSONObject2);
        return jSONObject.toString();
    }

    public static String b(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{88, 77, 62, 17, 16, 14, 7, 12, 94, 85, 104, 15, 89, 90, 19, 4, 15, 4, 15, 17}, "79aaba"), configuration, iEventHook, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String c(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{92, 66, 107, 9, 14, 82, 8, 11}, "364ea5"), configuration, iEventHook, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String d(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{87, 65, 110, 15, 89, 80, 14, 16, 70}, "851c67"), configuration, iEventHook, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(Configuration configuration, OneTrack.IEventHook iEventHook, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{86, 94, 3, 67, Ascii.ETB, 89, 2, 14, 109, 83, 67, 7, 102, 67, Ascii.DC2, 86, 17, 77, Ascii.DC2}, "90f7e8"), configuration, iEventHook, vVar, z, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{67, 3, 89, Ascii.ETB, 4}, "5b5ba6"), com.xiaomi.onetrack.c.i.b());
        jSONObject.put(f11898a, jSONObject2);
        return jSONObject.toString();
    }

    public static String a(Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{9, 86, 81, Ascii.NAK, 70, 5, 2, 14, 109, 84, 86, 19}, "f84a4d"), configuration, iEventHook, vVar, z, false));
        JSONObject jSONObject3 = new JSONObject();
        Context b2 = com.xiaomi.onetrack.f.a.b();
        boolean s = com.xiaomi.onetrack.util.aa.s();
        if (s) {
            com.xiaomi.onetrack.util.aa.c(false);
        }
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{83, 91, 19, 69, Ascii.ETB, 62, 14, Ascii.NAK, 87, 94}, "52a6ca"), s);
        if (!(com.xiaomi.onetrack.util.q.a() ? com.xiaomi.onetrack.util.q.h() : configuration.isInternational())) {
            if (configuration.isIMEIEnable()) {
                jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{12, 94, 86, 10, 16}, "e33ccc"), DeviceUtil.f(b2));
            }
            if (configuration.isIMSIEnable()) {
                jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{92, 85, SignedBytes.MAX_POWER_OF_TWO, 11, SignedBytes.MAX_POWER_OF_TWO}, "583b3d"), DeviceUtil.i(b2));
            }
        }
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{87, 86, 91, 87, 88, 4, 62, Ascii.SYN, 70, 81, 67, 19, 71}, "49511c"), f.a(configuration));
        jSONObject2.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(ServiceQualityEvent serviceQualityEvent, Configuration configuration, OneTrack.IEventHook iEventHook, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{95, 65, 62, 65, 6, Ascii.DC4, Ascii.ETB, 12, 81, 85, 104, Ascii.ETB, 69, 84, 13, 91, Ascii.ETB, Ascii.US}, "05a2cf"), configuration, iEventHook, vVar, z, false));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{67, 1, 10, 85, 94, 86}, "0bb033"), serviceQualityEvent.getScheme());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{9, 11, Ascii.SYN, 71}, "ade3a7"), serviceQualityEvent.getHost());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{17, 9, 68, 76}, "af680a"), serviceQualityEvent.getPort());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{69, 86, 77, 10}, "579b35"), serviceQualityEvent.getPath());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{12, 67, SignedBytes.MAX_POWER_OF_TWO}, "e33fe5"), serviceQualityEvent.getIps());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{69, 81, 65, 72, 12, 10, Ascii.DC2, 0}, "7428cd"), serviceQualityEvent.getResponseCode());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{67, 71, 83, 69, 66, 69}, "032176"), serviceQualityEvent.getStatusCode());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{85, 74, 84, 85, SignedBytes.MAX_POWER_OF_TWO, 17, 8, 10, 92}, "02700e"), serviceQualityEvent.getExceptionTag());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{71, 84, 65, 67, 92, 66}, "512606"), serviceQualityEvent.getResultType());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{65, 84, Ascii.ETB, 19, Ascii.ESC}, "31cabc"), serviceQualityEvent.getRetryCount());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{69, 84, 67, 110, 67, 67}, "712170"), serviceQualityEvent.getRequestTimestamp());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 81, 69, 103, 11, 7, Ascii.NAK}, "f448eb"), serviceQualityEvent.getRequestNetType());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{85, 90, Ascii.NAK}, "14f525"), serviceQualityEvent.getDnsLookupTime());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 91, Ascii.DC2, 105, 87, 95, 15, 11, 87, 83, 67}, "b8b640"), serviceQualityEvent.getTcpConnectTime());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{11, 87, 12, 7, SignedBytes.MAX_POWER_OF_TWO, 90, 0, 14, 87}, "c6bc32"), serviceQualityEvent.getHandshakeTime());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{68, 7, 70, 60, 87, 8, 19, Ascii.SYN, 70, 111, 85, Ascii.US, 66, 7}, "6b5c1a"), serviceQualityEvent.getReceiveFirstByteTime());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{65, 3, SignedBytes.MAX_POWER_OF_TWO, 57, 85, 94, 13, 58, 80, 73, 67, 3}, "3f3f42"), serviceQualityEvent.getReceiveAllByteTime());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 84, 66, 108, 80, 0, Ascii.NAK, 4, 109, 67, 82, 8, 2}, "f1334a"), serviceQualityEvent.getRequestDataSendTime());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{84, Ascii.SYN, 67, 4, 17, 92, 14, 11}, "0c1ee5"), serviceQualityEvent.getDuration());
        jSONObject2.put(ijiami_1011.s.s.s.d(new byte[]{95, 0, 70, 111, 16, 2, 10, 58, 68, 85, 69}, "1e20cf"), serviceQualityEvent.getNetSdkVersion());
        Map<String, Object> extraParams = serviceQualityEvent.getExtraParams();
        if (extraParams != null && extraParams.size() > 0) {
            for (Map.Entry<String, Object> entry : extraParams.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (com.xiaomi.onetrack.util.r.b(value)) {
                    jSONObject2.put(key, value);
                }
            }
        }
        jSONObject.put(f11898a, jSONObject2);
        return jSONObject.toString();
    }

    public static String a(i iVar, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(iVar, configuration, iEventHook, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, String str2, long j, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(b, com.xiaomi.onetrack.f.b.a(str2, configuration, iEventHook, vVar, z, false));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{83, 10, 87, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK}, "0f63f1"), str);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{69, 72, 19, 4}, "11ca1e"), 2);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{0, Ascii.ETB, 17, 0, 17, 10, 14, 11}, "dbcaec"), j);
        jSONObject2.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, boolean z, com.xiaomi.onetrack.util.v vVar, boolean z2) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(b, com.xiaomi.onetrack.f.b.a(str2, configuration, iEventHook, vVar, z2, false));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{91, 93, 87, 69, 69}, "816666"), str);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 76, 71, 3}, "f57f7b"), 1);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{80, 65, 65, 59, 17, 76, 0, Ascii.ETB, 70}, "111db8"), z);
        jSONObject2.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, String str3, String str4, String str5, long j, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject a2 = com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{94, 87, 93, 66, 19, 85, 2, 14, 109, 82, 66, 1, 110, 75, 93, 70, 14, 70, Ascii.NAK}, "1986a4"), configuration, iEventHook, vVar, z, false);
        if (str5 != null) {
            a2.put(b.C1168b.o, str5);
        }
        jSONObject2.put(b, a2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{86, 76, 80, 80, 72, 16, 8, 10, 92}, "34358d"), str);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{77, Ascii.GS, 69, 86}, "9d5393"), str3);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{9, 85, 75, 69, 4, 6, 4}, "d086ea"), str2);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{4, 3, 2, 69, 68, Ascii.SYN, 4}, "bfc11d"), str4);
        jSONObject3.put(ijiami_1011.s.s.s.d(new byte[]{85, Ascii.SYN, 81, Ascii.ETB, 9, 70, 8, 8, 87}, "6d0da2"), j);
        jSONObject2.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject3, jSONObject));
        return jSONObject2.toString();
    }

    public static String a(String str, String str2, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(str2, configuration, iEventHook, str, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject a2 = com.xiaomi.onetrack.f.b.a(str, configuration, iEventHook, vVar, z, true);
        if (jSONArray != null && jSONArray.length() > 0) {
            a2.put(b.C1168b.H, jSONArray);
        }
        jSONObject3.put(b, a2);
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(String str, JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(str, configuration, iEventHook, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }

    public static String a(JSONObject jSONObject, Configuration configuration, OneTrack.IEventHook iEventHook, JSONObject jSONObject2, com.xiaomi.onetrack.util.v vVar, boolean z) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(b, com.xiaomi.onetrack.f.b.a(ijiami_1011.s.s.s.d(new byte[]{9, 68, 59, Ascii.DC4, 74, 95, 7, 12, 94, 85, 104, Ascii.NAK, 3, 68}, "f0dd80"), configuration, iEventHook, vVar, z, false));
        jSONObject3.put(f11898a, com.xiaomi.onetrack.util.r.a(jSONObject, jSONObject2));
        return jSONObject3.toString();
    }
}
