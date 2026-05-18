package com.xiaomi.onetrack.util.oaid;

import android.content.Context;
import android.os.SystemClock;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.n;
import com.xiaomi.onetrack.util.oaid.helpers.b;
import com.xiaomi.onetrack.util.oaid.helpers.g;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.w;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11991a = s.d(new byte[]{4}, "e6a1e5");
    private static volatile a b;
    private static long d;
    private volatile String c = "";
    private final int e = 3;
    private volatile int f = 0;
    private boolean g = false;

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private boolean d() {
        if (this.f > 3) {
            return true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long abs = Math.abs(elapsedRealtime - d);
        if (this.f == 1) {
            if (abs < 3000) {
                return true;
            }
        } else if (this.f == 2) {
            if (abs < 10000) {
                return true;
            }
        } else if (this.f == 3 && abs < 60000) {
            return true;
        }
        p.a(f11991a, s.d(new byte[]{80, 86, Ascii.NAK, Ascii.NAK, 66, 10, 12, 0, -35, -116, -83}, "73a56c") + this.f);
        d = elapsedRealtime;
        return false;
    }

    public void b() {
        this.f = 0;
    }

    public boolean c() {
        return (this.c == null || this.c.equals("")) ? false : true;
    }

    public String a(Context context) {
        String a2;
        synchronized (this.c) {
            try {
                if (w.a()) {
                    if (p.f12021a) {
                        throw new IllegalStateException(s.d(new byte[]{118, 12, 87, 65, Ascii.DC2, 68, Ascii.DC4, Ascii.SYN, 87, 16, 94, Ascii.DC2, Ascii.DC2, 12, 87, 70, Ascii.DC2, 12, 4, 69, 95, 81, 94, 8, Ascii.DC2, Ascii.ETB, 81, Ascii.DC4, 3, 5, 5}, "2c9ffd"));
                    }
                    p.b(f11991a, s.d(new byte[]{6, 80, Ascii.SYN, 42, 80, 91, 5, 77, Ascii.ESC, 16, 67, 14, 19, 90, Ascii.NAK, 69, 84, 74, 2, 0, 66, 68, 94, 9, 15, Ascii.NAK, 88, 69, 117, 93, 15, 66, 70, 16, 66, Ascii.NAK, 4, Ascii.NAK, 11, 17, 17, 93, 15, 69, 70, 88, 82, 70, 12, 84, 11, 11, 17, 70, 9, Ascii.ETB, 87, 81, 83}, "a5be12"));
                    return "";
                }
                if (this.c != null && !this.c.equals("")) {
                    return this.c;
                }
                if (d()) {
                    p.a(f11991a, s.d(new byte[]{95, Ascii.NAK, 43, 10, 16, 39, 13, 9, 93, 71, 82, 2, 113, 3, 17, 42, 5, 15, 5}, "6feedf"));
                    return this.c;
                }
                if (q.a()) {
                    this.c = n.b(context);
                    this.f++;
                    return this.c;
                }
                if (!this.g && (a2 = new g().a(context)) != null && !a2.equals("")) {
                    this.c = a2;
                    this.f++;
                    return a2;
                }
                String a3 = new b().a(context);
                if (a3 == null || a3.equals("")) {
                    this.f++;
                    return this.c;
                }
                this.c = a3;
                this.f++;
                return a3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(boolean z) {
        this.g = z;
        p.a(f11991a, s.d(new byte[]{17, 82, 77, 33, 89, 12, Ascii.DC2, 0, 125, 81, 94, 2, 38, 82, 73, 7, 91, 7, 44, Ascii.SYN, 83, 99, 115, 45, -115, -117, -93}, "b79b5c") + this.g);
    }
}
