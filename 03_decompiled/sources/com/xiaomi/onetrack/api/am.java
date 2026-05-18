package com.xiaomi.onetrack.api;

import android.content.Context;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.f.b;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class am implements j {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11882a = ijiami_1011.s.s.s.d(new byte[]{44, 15, 83, 50, 65, 4, 2, 14, 126, 95, 84, 7, 15, 40, 91, Ascii.SYN}, "ca6f3e");
    private static final int b = 102400;
    private static final int c = 512000;
    private static final int d = 2;
    private Configuration e;
    private com.xiaomi.onetrack.util.v f;

    public am(Context context, Configuration configuration, com.xiaomi.onetrack.util.v vVar) {
        com.xiaomi.onetrack.f.g.a(context);
        this.e = configuration;
        this.f = vVar;
    }

    private boolean b(String str, String str2) {
        List<String> a2;
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String[] split = str.split(ijiami_1011.s.s.s.d(new byte[]{111, 77}, "3cd9ff"));
            if (split != null && split.length >= 5 && (a2 = com.xiaomi.onetrack.util.z.a(str2, ijiami_1011.s.s.s.d(new byte[]{Ascii.EM}, "53115b"))) != null) {
                if (a2.contains(split[4])) {
                    return true;
                }
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11882a, ijiami_1011.s.s.s.d(new byte[]{11, 71, 117, 85, 68, 90, 9, 44, 86, 16, 82, Ascii.DC4, 16, 91, 74, -37, -116, -93}, "b48409") + e.toString());
        }
        return false;
    }

    private boolean c(String str, String str2) {
        try {
            return com.xiaomi.onetrack.b.h.a().a(str, str2, ijiami_1011.s.s.s.d(new byte[]{84, 8, Ascii.SYN, 7, 85, 14, 4, 58, 94, 95, 80}, "0aef7b"), false);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11882a, ijiami_1011.s.s.s.d(new byte[]{80, 67, 32, 10, 74, 80, 3, 9, 87, 100, 69, 7, 90, 91, 34, 12, 75, 116, Ascii.ETB, 0, 92, 68, Ascii.ETB, 3, 75, 66, 11, 17, 3, 17}, "90dc91") + e.toString());
            return false;
        }
    }

    private boolean d(String str, String str2) {
        long b2 = com.xiaomi.onetrack.b.h.a().b(str, str2);
        long abs = Math.abs(com.xiaomi.onetrack.util.oaid.a.a().a(com.xiaomi.onetrack.f.a.b()).hashCode()) % 100;
        boolean z = b2 > abs;
        com.xiaomi.onetrack.util.p.a(f11882a, ijiami_1011.s.s.s.d(new byte[]{65, 81, 14, Ascii.ETB, 8, 86, 52, Ascii.NAK, 94, 95, 86, 2, 112, SignedBytes.MAX_POWER_OF_TWO, 50, 3, 9, 66, 13, 12, 92, 87, Ascii.ETB}, "29abd2") + str2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, Ascii.NAK, Ascii.CAN, 70, 90, 92, Ascii.DC4, 9, 86, 101, 71, 10, 88, 84, 92, 8}, "758523") + z + ijiami_1011.s.s.s.d(new byte[]{79, Ascii.CAN, 66, 80, 89, 68, 13, 0, 15}, "c81144") + b2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 65, 19, 2, 13, 88}, "4aecae") + abs);
        return !z;
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(int i) {
        com.xiaomi.onetrack.util.i.a(new an(this, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    @Override // com.xiaomi.onetrack.api.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            r0 = 1
            r3 = 11
            r4 = 19
            r5 = 0
            r6 = 22
            r7 = 0
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> L35
            r8.<init>(r13)     // Catch: org.json.JSONException -> L35
            byte[] r9 = new byte[r0]     // Catch: org.json.JSONException -> L32
            r10 = 127(0x7f, float:1.78E-43)
            r9[r5] = r10     // Catch: org.json.JSONException -> L32
            java.lang.String r10 = "78c1cf"
            java.lang.String r9 = ijiami_1011.s.s.s.d(r9, r10)     // Catch: org.json.JSONException -> L32
            org.json.JSONObject r9 = r8.optJSONObject(r9)     // Catch: org.json.JSONException -> L32
            byte[] r0 = new byte[r0]     // Catch: org.json.JSONException -> L30
            r10 = 119(0x77, float:1.67E-43)
            r0[r5] = r10     // Catch: org.json.JSONException -> L30
            java.lang.String r5 = "59ea7c"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r5)     // Catch: org.json.JSONException -> L30
            org.json.JSONObject r0 = r8.optJSONObject(r0)     // Catch: org.json.JSONException -> L30
            r5 = r0
            goto L5c
        L30:
            r0 = move-exception
            goto L38
        L32:
            r0 = move-exception
            r9 = r7
            goto L38
        L35:
            r0 = move-exception
            r8 = r7
            r9 = r8
        L38:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            byte[] r6 = new byte[r6]
            r6 = {x00ec: FILL_ARRAY_DATA , data: [19, 85, 83, 70, 5, 18, 43, 54, 125, 126, 114, 30, 80, 84, 66, 70, 13, 93, 15, 69, 87, 10} // fill-array
            java.lang.String r10 = "3122d2"
            java.lang.String r6 = ijiami_1011.s.s.s.d(r6, r10)
            r5.append(r6)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r5 = com.xiaomi.onetrack.api.am.f11882a
            com.xiaomi.onetrack.util.p.a(r5, r0)
            r5 = r7
        L5c:
            boolean r6 = r11.a(r9)
            com.xiaomi.onetrack.util.v r0 = r11.f
            if (r0 == 0) goto L7f
            boolean r0 = r0.a(r12)
            if (r0 != 0) goto L7f
            if (r6 != 0) goto L7f
            java.lang.String r0 = com.xiaomi.onetrack.api.am.f11882a
            r1 = 112(0x70, float:1.57E-43)
            byte[] r1 = new byte[r1]
            r1 = {x00fc: FILL_ARRAY_DATA , data: [109, 10, 81, 22, 22, 68, 8, 19, 83, 83, 78, 70, 73, 13, 88, 95, 5, 79, 65, 12, 65, 16, 89, 9, 77, 66, 68, 83, 20, 91, 8, 17, 70, 85, 83, 74, 25, 3, 90, 82, 70, 66, 9, 0, 18, 85, 65, 3, 87, 22, 20, 95, 21, 22, 15, 10, 70, 16, 85, 7, 74, 11, 87, 22, 9, 68, 65, 23, 87, 83, 88, 11, 84, 7, 90, 82, 70, 83, 23, 0, 92, 68, 23, 9, 75, 66, 87, 67, 21, 66, 14, 8, 18, 84, 86, 19, 25, 7, 66, 83, 8, 66, 77, 69, 65, 91, 94, 22, 25, 11, 64, 24} // fill-array
            java.lang.String r2 = "9b46f6"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r2)
            com.xiaomi.onetrack.util.p.a(r0, r1)
            return
        L7f:
            boolean r0 = r11.a(r12, r13, r6)
            if (r0 != 0) goto L86
            return
        L86:
            boolean r0 = com.xiaomi.onetrack.c.i.b()
            if (r0 != 0) goto L90
            com.xiaomi.onetrack.c.i.a(r12, r13)
            return
        L90:
            com.xiaomi.onetrack.c.i.a(r11)
            boolean r0 = com.xiaomi.onetrack.util.p.f12021a
            if (r0 == 0) goto Lc7
            byte[] r0 = new byte[r4]
            r0 = {x0138: FILL_ARRAY_DATA , data: [91, 94, 82, 22, 67, 5, 2, 14, 109, 82, 66, 1, 107, 66, 82, 18, 94, 22, 21} // fill-array
            java.lang.String r4 = "407b1d"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r4)
            boolean r0 = r12.equalsIgnoreCase(r0)
            if (r0 != 0) goto Lc7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            byte[] r3 = new byte[r3]
            r3 = {x0146: FILL_ARRAY_DATA , data: [77, 69, 7, 7, 14, 20, 5, 4, 70, 81, 13} // fill-array
            java.lang.String r4 = "97fde4"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r4)
            r0.append(r3)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = com.xiaomi.onetrack.api.am.f11882a
            com.xiaomi.onetrack.util.p.a(r1, r0)
        Lc7:
            if (r6 == 0) goto Ld6
            com.xiaomi.onetrack.b.a r0 = com.xiaomi.onetrack.b.a.a()
            com.xiaomi.onetrack.Configuration r1 = r11.e
            java.lang.String r1 = r1.getAdEventAppId()
            r0.b(r1)
        Ld6:
            com.xiaomi.onetrack.b.a r0 = com.xiaomi.onetrack.b.a.a()
            com.xiaomi.onetrack.Configuration r1 = r11.e
            java.lang.String r1 = r1.getAppId()
            r0.b(r1)
            r1 = r11
            r2 = r12
            r3 = r8
            r4 = r9
            r1.a(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.onetrack.api.am.a(java.lang.String, java.lang.String):void");
    }

    private void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z) {
        String str2 = "";
        String appId = this.e.getAppId();
        if (z) {
            appId = this.e.getAdEventAppId();
        }
        if (a(appId)) {
            com.xiaomi.onetrack.util.p.a(f11882a, ijiami_1011.s.s.s.d(new byte[]{100, 91, 13, SignedBytes.MAX_POWER_OF_TWO, 69, 87, 17, Ascii.NAK, Ascii.DC2, 84, 94, Ascii.NAK, 81, 81, 8, 86, 1, Ascii.SYN, Ascii.NAK, Ascii.ETB, 83, 83, 92, 15, 94, 84, 68, 87, 4, 66, 0, 73, Ascii.DC2, 67, 92, 15, SignedBytes.MAX_POWER_OF_TWO, 19, 13, 71, 75}, "03d3e6"));
            return;
        }
        try {
            String a2 = com.xiaomi.onetrack.b.h.a().a(appId, str, ijiami_1011.s.s.s.d(new byte[]{10, 85, 82, 82, 112, 7, Ascii.DC2}, "d0769c"), "");
            String optString = jSONObject3 == null ? "" : jSONObject3.optString(ijiami_1011.s.s.s.d(new byte[]{69, 12, SignedBytes.MAX_POWER_OF_TWO}, "1e0ab3"));
            String str3 = f11882a;
            com.xiaomi.onetrack.util.p.a(str3, ijiami_1011.s.s.s.d(new byte[]{16, 92, Ascii.SYN, 14, Ascii.SYN}, "d5f466") + optString + ijiami_1011.s.s.s.d(new byte[]{Ascii.US, Ascii.SYN, 15, 6, 93, 93, 40, 1, 65, 10, Ascii.ETB}, "36ac89") + a2);
            if (b(optString, a2)) {
                if (c(appId, str)) {
                    com.xiaomi.onetrack.util.p.a(str3, ijiami_1011.s.s.s.d(new byte[]{17, 102, 95, 10, 66, 17, 4, 19, 87, 94, 67, 70, 85, 91, 68, 2, 83, 93, 4, 1, Ascii.DC2, 68, 69, 7, 82, 89, 94, 13, 86, 17, 5, 4, 70, 81, Ascii.ETB, 74, 17, 65, 92, 10, 65, 17, 8, 17, Ascii.FS}, "127c11"));
                    return;
                } else {
                    if (d(appId, str)) {
                        com.xiaomi.onetrack.util.p.a(str3, ijiami_1011.s.s.s.d(new byte[]{69, 101, 94, 95, 75, Ascii.EM, 4, 19, 87, 94, 67, 70, Ascii.SYN, 89, 89, 67, 84, 93, 65, 11, 93, 68, Ascii.ETB, 19, Ascii.NAK, 93, 89, 87, 92, Ascii.EM, 3, Ascii.FS, Ascii.DC2, 67, 86, 11, Ascii.NAK, 93, 95, 88, 95, Ascii.EM, 77, 69, 65, 91, 94, Ascii.SYN, 69, 88, 66, Ascii.CAN}, "e16689"));
                        return;
                    }
                    str2 = com.xiaomi.onetrack.b.h.a().a(appId, str, ijiami_1011.s.s.s.d(new byte[]{91, 82, 90, 89, 1, 1, 49, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, Ascii.NAK}, "9347de"), "");
                }
            }
            String c2 = com.xiaomi.onetrack.b.h.a().c(appId);
            com.xiaomi.onetrack.util.p.a(str3, ijiami_1011.s.s.s.d(new byte[]{84, 3, 90, 89, 87, 85, 49, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, Ascii.NAK, 112, 13, 70, 118, 66, 65, 91, 69}, "6b4721") + c2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.ESC, Ascii.EM, 3, 82, 95, 15, 4, 1, 98, 81, 69, 7, 90, 74, 39, 92, 67, 36, Ascii.ETB, 0, 92, 68, 13, 70}, "79a31a") + str2);
            Set<String> a3 = com.xiaomi.onetrack.util.z.a(c2, str2, ijiami_1011.s.s.s.d(new byte[]{Ascii.US}, "3fba22"));
            a(jSONObject2, a3);
            a(jSONObject3, a3);
            if (z) {
                com.xiaomi.onetrack.f.d.b(appId, com.xiaomi.onetrack.f.a.e(), str, jSONObject.toString());
            } else {
                com.xiaomi.onetrack.f.d.a(appId, com.xiaomi.onetrack.f.a.e(), str, jSONObject.toString());
            }
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(f11882a, ijiami_1011.s.s.s.d(new byte[]{81, 12, 81, 85, 90, 116, 13, 10, 71, 84, 116, 9, 92, 16, 70, 89, 93, Ascii.ETB, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, -119, -114, -2}, "2d4617") + th.toString());
        }
    }

    private void a(JSONObject jSONObject, Set<String> set) {
        if (jSONObject == null || set == null || set.size() == 0) {
            com.xiaomi.onetrack.util.p.a(f11882a, ijiami_1011.s.s.s.d(new byte[]{82, 17, 92, 95, 118, 87, 11, 0, 81, 68, Ascii.ETB, 15, 75, 66, 93, 68, 85, 89, 65, 10, SignedBytes.MAX_POWER_OF_TWO, 16, 85, 7, 86, 12, 86, 85, 105, 84, 19, 4, 95, 67, Ascii.ETB, 15, 75, 66, 86, 92, 73, 65, Ascii.CAN}, "8b3195"));
            return;
        }
        com.xiaomi.onetrack.util.p.a(f11882a, ijiami_1011.s.s.s.d(new byte[]{90, Ascii.DC2, 93, 13, 126, 83, 11, 0, 81, 68, 13, 70}, "0a2c11") + jSONObject.toString() + ijiami_1011.s.s.s.d(new byte[]{77, 65, 3, 88, 15, 87, 4, 1, 98, 81, 69, 7, 12, Ascii.DC2, 91, Ascii.EM}, "aaa9a9") + set.toString());
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                if (set.contains(keys.next())) {
                    keys.remove();
                }
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11882a, ijiami_1011.s.s.s.d(new byte[]{80, 89, 85, 66, 83, 67, 49, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, Ascii.NAK, Ascii.SYN, 85, 75, 68, 89, 67, -114, -39, -88}, "609661") + e.toString());
        }
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(boolean z) {
        com.xiaomi.onetrack.c.i.a(this);
    }

    private boolean a(String str) {
        try {
            return com.xiaomi.onetrack.b.h.a().a(str, ijiami_1011.s.s.s.d(new byte[]{0, 88, 71, 2, 85, 10, 4, 58, 94, 95, 80}, "d14c7f"));
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11882a, ijiami_1011.s.s.s.d(new byte[]{8, Ascii.DC2, 33, 90, 69, 87, 3, 9, 87, 100, 69, 7, 2, 10, 35, 92, 68, 119, 17, Ascii.NAK, Ascii.DC2, 85, 69, Ascii.DC4, 14, 19, 95, 19}, "aae366") + e.toString());
            return false;
        }
    }

    public boolean a(String str, String str2, boolean z) {
        String str3;
        String d2;
        if (!OneTrack.isDisable() && !OneTrack.isUseSystemNetTrafficOnly()) {
            if (str != null && str.equals(ijiami_1011.s.s.s.d(new byte[]{12, 10, 83, Ascii.SYN, 66, 2, 2, 14, 109, 82, 66, 1, 60, Ascii.SYN, 83, Ascii.DC2, 95, 17, Ascii.NAK}, "cd6b0c"))) {
                return true;
            }
            if (z) {
                if (str2 != null && str2.length() > 512000) {
                    str3 = f11882a;
                    d2 = ijiami_1011.s.s.s.d(new byte[]{85, 7, Ascii.SYN, 112, 79, 92, 15, 17, Ascii.DC2, 67, 94, Ascii.FS, 81, 67, 83, 77, 90, 92, 4, 1, Ascii.DC2, 92, 94, 11, 93, Ascii.ETB, 87, 65, 80, 86, 15, 68}, "4c6599");
                }
                return true;
            }
            if (str2 != null && str2.length() * 2 > 102400) {
                str3 = f11882a;
                d2 = ijiami_1011.s.s.s.d(new byte[]{115, Ascii.ETB, 86, 95, SignedBytes.MAX_POWER_OF_TWO, 68, Ascii.DC2, 12, 72, 85, Ascii.ETB, 3, 78, 2, 86, 84, 80, 68, 13, 12, 95, 89, 67, 7, 66, 8, 92, 95, Ascii.NAK}, "6a314d");
            }
            return true;
        }
        str3 = f11882a;
        d2 = ijiami_1011.s.s.s.d(new byte[]{103, 69, 82, 7, 14, 88, 15, 2, Ascii.DC2, 84, 86, Ascii.DC2, 82, Ascii.ETB, 90, Ascii.ETB, 69, 85, 8, Ascii.SYN, 83, 82, 91, 3, 87, Ascii.ETB, 92, Ascii.SYN, 69, 94, 15, 0, 70, 66, 86, 5, 88, Ascii.ETB, 70, Ascii.ETB, 0, 17, Ascii.DC2, Ascii.FS, 65, 68, 82, 11, 19, 89, 86, 16, 69, 69, 19, 4, 84, 86, 94, 5, 19, 88, 93, 8, Ascii.FS, Ascii.GS, 65, Ascii.SYN, 89, 89, 71, 70, 90, 67, Ascii.GS}, "373de1");
        com.xiaomi.onetrack.util.p.a(str3, d2);
        return false;
    }

    private boolean a(JSONObject jSONObject) {
        try {
            return jSONObject.optBoolean(b.C1168b.F, false);
        } catch (Throwable unused) {
            com.xiaomi.onetrack.util.p.a(f11882a, "");
            return false;
        }
    }
}
