package com.xiaomi.onetrack.util;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static final String f12026a = ijiami_1011.s.s.s.d(new byte[]{83, 16, 65, Ascii.ETB, 89, 15, 62, 10, 66, 85, 89}, "0e2c6b");
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{6, Ascii.ETB, 67, Ascii.DC2, 92, 88, 62, 6, 94, 95, 68, 3}, "eb0f35");
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{87, 26, 72, 19, 11, 4, 15, 6, 87, 111, 88, Ascii.SYN, 87, 12}, "2b8aba");
    private static final String d = ijiami_1011.s.s.s.d(new byte[]{4, 79, 71, 17, 88, 82, 15, 6, 87, 111, 84, 10, 14, 68, 82}, "a77c17");
    private static final String e = ijiami_1011.s.s.s.d(new byte[]{52, 16, 81, Ascii.DC2, 82, 84, Ascii.CAN, 40, 83, 94, 86, 1, 1, 16}, "db8d37");
    private static final long k = 900000;
    private OneTrack.IEventHook f;
    private Configuration g;
    private boolean h;
    private boolean i;
    private long j = 0;

    public v(Configuration configuration) {
        this.g = configuration;
        this.h = aa.k(r.a(configuration));
    }

    private boolean b() {
        if (Math.abs(System.currentTimeMillis() - this.j) > 900000) {
            this.j = System.currentTimeMillis();
            this.i = q.a(com.xiaomi.onetrack.f.a.b());
        }
        return this.i;
    }

    private boolean c(String str) {
        OneTrack.IEventHook iEventHook = this.f;
        return iEventHook != null && iEventHook.isRecommendEvent(str);
    }

    private boolean d(String str) {
        OneTrack.IEventHook iEventHook = this.f;
        return iEventHook != null && iEventHook.isCustomDauEvent(str);
    }

    public String a() {
        return this.g.isUseCustomPrivacyPolicy() ? this.h ? f12026a : b : b() ? c : d;
    }

    private boolean b(String str) {
        return ijiami_1011.s.s.s.d(new byte[]{93, 92, 84, Ascii.DC2, Ascii.SYN, 87, 2, 14, 109, 84, 86, 19}, "221fd6").equals(str) || ijiami_1011.s.s.s.d(new byte[]{14, 91, 85, Ascii.NAK, 74, 86, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "a50a87").equals(str);
    }

    public void a(OneTrack.IEventHook iEventHook) {
        this.f = iEventHook;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public boolean a(String str) {
        boolean z;
        if (this.g.isUseCustomPrivacyPolicy()) {
            String str2 = e;
            StringBuilder sb = new StringBuilder();
            sb.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 71, 84, 69, 2, 17, Ascii.DC2, 17, 93, 93, Ascii.ETB, Ascii.SYN, 16, 93, 71, 4, 2, Ascii.GS, 65, Ascii.NAK, 93, 92, 94, 5, Ascii.ESC, Ascii.CAN, 17, 17, 9, 1, 65, Ascii.NAK, 93, 92, 94, 5, Ascii.ESC, Ascii.DC4, 88, Ascii.SYN, 65}, "b41ead"));
            sb.append(this.h ? ijiami_1011.s.s.s.d(new byte[]{89, 19, 85, 10}, "6c0d36") : ijiami_1011.s.s.s.d(new byte[]{84, 15, 86, 65, 4}, "7c92a5"));
            p.a(str2, sb.toString());
            z = this.h;
        } else {
            boolean b2 = b();
            String str3 = e;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ijiami_1011.s.s.s.d(new byte[]{76, SignedBytes.MAX_POWER_OF_TWO, 81, 66, 71, 72, Ascii.DC2, 17, 87, 93, Ascii.ETB, 3, 65, 67, 81, 16, 93, 84, 15, 6, 87, 16, 71, 10, 88, 93, Ascii.CAN, 66, SignedBytes.MAX_POWER_OF_TWO, 89, 4, 69, 66, 95, 91, 15, 90, 74, Ascii.DC4, 11, 71, 17}, "934b41"));
            sb2.append(b2 ? ijiami_1011.s.s.s.d(new byte[]{89, 69, 84, 95}, "651193") : ijiami_1011.s.s.s.d(new byte[]{0, 89, 91, 75, 80}, "c5485f"));
            p.a(str3, sb2.toString());
            z = b2;
        }
        if (z) {
            return z;
        }
        boolean b3 = b(str);
        boolean c2 = c(str);
        boolean d2 = d(str);
        String str4 = e;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(ijiami_1011.s.s.s.d(new byte[]{49, 9, 94, Ascii.NAK, 16, 1, Ascii.ETB, 0, 92, 68, Ascii.ETB}, "ea7f0d"));
        sb3.append(str);
        sb3.append(b3 ? ijiami_1011.s.s.s.d(new byte[]{17, 80, 16, Ascii.NAK}, "19c5fb") : ijiami_1011.s.s.s.d(new byte[]{69, 15, Ascii.ETB, 16, 88, 12, Ascii.NAK, 69}, "efd06c"));
        sb3.append(ijiami_1011.s.s.s.d(new byte[]{90, 83, 70, 81, 0, Ascii.DC2, 4, 19, 87, 94, 67, 70, 89, 92, 81, Ascii.CAN}, "8258c2"));
        sb3.append(c2 ? ijiami_1011.s.s.s.d(new byte[]{88, 68}, "175e07") : ijiami_1011.s.s.s.d(new byte[]{80, Ascii.DC2, 66, 12, 93, 70}, "9abb22"));
        sb3.append(ijiami_1011.s.s.s.d(new byte[]{68, Ascii.DC4, 3, 6, 11, 91, 12, 0, 92, 84, Ascii.ETB, 3, Ascii.DC2, 3, 8, 17, 68, 87, 15, 1, Ascii.DC2}, "dffed6"));
        sb3.append(d2 ? ijiami_1011.s.s.s.d(new byte[]{80, 71}, "94082b") : ijiami_1011.s.s.s.d(new byte[]{81, 71, 17, 13, 90, 17}, "841c5e"));
        sb3.append(ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 87, 70, Ascii.ETB, 70, 92, 12, 69, 86, 81, 66, 70, 93, 66, 86, 10, 70}, "843d23"));
        p.a(str4, sb3.toString());
        return b3 || c2 || d2;
    }
}
