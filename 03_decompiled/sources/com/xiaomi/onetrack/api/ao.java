package com.xiaomi.onetrack.api;

import android.os.Process;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.ar;
import com.xiaomi.onetrack.f.b;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ao implements ar.a, j {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11884a = ijiami_1011.s.s.s.d(new byte[]{123, 8, 0, 49, 16, 7, 2, 14, 97, 73, 68, Ascii.DC2, 81, 11, 44, 8, Ascii.DC2}, "4feebf");
    private static final int b = 102400;
    private static final int c = 512000;
    private static final int d = 2;
    private final ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>();
    private Configuration f;
    private ar g;
    private com.xiaomi.onetrack.util.v h;

    public ao(Configuration configuration, com.xiaomi.onetrack.util.v vVar) {
        this.f = configuration;
        this.h = vVar;
        ar a2 = ar.a();
        this.g = a2;
        a2.a(this);
        com.xiaomi.onetrack.util.i.a(new ap(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            com.xiaomi.onetrack.c.l.a().c(this.f.getAppId());
            if (TextUtils.isEmpty(this.f.getAdEventAppId())) {
                return;
            }
            com.xiaomi.onetrack.c.l.a().c(this.f.getAdEventAppId());
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.a(f11884a, ijiami_1011.s.s.s.d(new byte[]{65, Ascii.DC4, 81, 1, 83, 118, 0, 6, 90, 85, 83, 35, 67, 3, 94, Ascii.SYN, 75, 15, 65}, "5f0b85") + e.toString());
        }
    }

    @Override // com.xiaomi.onetrack.api.ar.a
    public void a() {
        com.xiaomi.onetrack.util.i.a(new aq(this));
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(int i) {
        this.g.a(i);
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(String str, String str2) {
        boolean a2 = a(str2);
        com.xiaomi.onetrack.util.v vVar = this.h;
        if (vVar != null && !vVar.a(str) && !a2) {
            com.xiaomi.onetrack.util.p.a(f11884a, ijiami_1011.s.s.s.d(new byte[]{48, 14, 4, 16, Ascii.SYN, 74, 8, 19, 83, 83, 78, 70, Ascii.DC4, 9, 13, 89, 5, 65, 65, 12, 65, 16, 89, 9, 16, 70, 17, 85, Ascii.DC4, 85, 8, 17, 70, 85, 83, 74, 68, 7, 15, 84, 70, 76, 9, 0, Ascii.DC2, 85, 65, 3, 10, Ascii.DC2, 65, 89, Ascii.NAK, Ascii.CAN, 15, 10, 70, 16, 85, 7, Ascii.ETB, 15, 2, 16, 9, 74, 65, Ascii.ETB, 87, 83, 88, 11, 9, 3, 15, 84, 70, 93, Ascii.ETB, 0, 92, 68, Ascii.ETB, 9, Ascii.SYN, 70, 2, 69, Ascii.NAK, 76, 14, 8, Ascii.DC2, 84, 86, 19, 68, 3, Ascii.ETB, 85, 8, 76, 77, 69, 65, 91, 94, Ascii.SYN, 68, 15, Ascii.NAK, Ascii.RS}, "dfa0f8"));
            return;
        }
        if (a(str, str2, a2)) {
            if (com.xiaomi.onetrack.c.i.b()) {
                com.xiaomi.onetrack.c.i.a(this);
            } else if (!ijiami_1011.s.s.s.d(new byte[]{86, 13, 0, 67, 17, 0, 2, 14, 109, 83, 67, 7, 102, 16, 17, 86, Ascii.ETB, Ascii.DC4, Ascii.DC2}, "9ce7ca").equalsIgnoreCase(str)) {
                com.xiaomi.onetrack.c.i.a(str, str2);
                return;
            }
            if (com.xiaomi.onetrack.util.p.f12021a) {
                com.xiaomi.onetrack.util.p.a(f11884a, ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 69, 88, 91, 95, 16, 15, 4, 95, 85, 13}, "a79840") + str + ijiami_1011.s.s.s.d(new byte[]{16, 92, 4, 68, 83, Ascii.ETB, 91}, "08e027") + str2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 68, 80, 83}, "6097a7") + Process.myTid());
            }
            if (this.g.a(str, str2, this.f, a2)) {
                return;
            }
            String appId = this.f.getAppId();
            if (a2) {
                appId = this.f.getAdEventAppId();
            }
            com.xiaomi.onetrack.c.l.a().a(appId, str, str2);
            if (com.xiaomi.onetrack.util.p.f12021a) {
                com.xiaomi.onetrack.util.p.a(f11884a, ijiami_1011.s.s.s.d(new byte[]{71, 17, 89, 91, 90, Ascii.EM, 12, 44, 125, 94, 82, 50, 65, 2, 91, 83, 98, 92, 19, 19, 91, 83, 82, 70, 90, 16, Ascii.CAN, 86, 68, 85, 13, 68, Ascii.DC2, 99, 78, Ascii.NAK, 71, 6, 85, 113, 92, 73, 34, 4, 81, 88, 82, 43, 82, 13, 89, 95, 84, 75, 65, 6, 83, 83, 95, 3, 19, 7, 89, 76, 80, 3}, "3c8819") + str2);
            }
        }
    }

    @Override // com.xiaomi.onetrack.api.j
    public void a(boolean z) {
        com.xiaomi.onetrack.c.i.a(this);
    }

    private boolean a(String str) {
        try {
            return new JSONObject(str).optJSONObject(ijiami_1011.s.s.s.d(new byte[]{121}, "1756fc")).optBoolean(b.C1168b.F, false);
        } catch (Throwable unused) {
            com.xiaomi.onetrack.util.p.a(f11884a, "");
            return false;
        }
    }

    private boolean a(String str, String str2, boolean z) {
        String str3;
        String d2;
        if (OneTrack.isDisable()) {
            return false;
        }
        if (str != null && str.equals(ijiami_1011.s.s.s.d(new byte[]{88, 95, 87, Ascii.SYN, 65, 2, 2, 14, 109, 82, 66, 1, 104, 67, 87, Ascii.DC2, 92, 17, Ascii.NAK}, "712b3c"))) {
            return true;
        }
        if (z) {
            if (str2 != null && str2.length() > 512000) {
                str3 = f11884a;
                d2 = ijiami_1011.s.s.s.d(new byte[]{82, 93, Ascii.SYN, 39, 65, 0, 15, 17, Ascii.DC2, 67, 94, Ascii.FS, 86, Ascii.EM, 83, 26, 84, 0, 4, 1, Ascii.DC2, 92, 94, 11, 90, 77, 87, Ascii.SYN, 94, 10, 15, 68}, "396b7e");
                com.xiaomi.onetrack.util.p.a(str3, d2);
                return false;
            }
            return true;
        }
        if (str2 != null && str2.length() * 2 > 102400) {
            str3 = f11884a;
            d2 = ijiami_1011.s.s.s.d(new byte[]{125, Ascii.ETB, 87, 87, 76, 68, Ascii.DC2, 12, 72, 85, Ascii.ETB, 3, SignedBytes.MAX_POWER_OF_TWO, 2, 87, 92, 92, 68, 13, 12, 95, 89, 67, 7, 76, 8, 93, 87, Ascii.EM}, "8a298d");
            com.xiaomi.onetrack.util.p.a(str3, d2);
            return false;
        }
        return true;
    }
}
