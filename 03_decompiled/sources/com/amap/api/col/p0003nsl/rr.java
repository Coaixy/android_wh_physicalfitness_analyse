package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class rr {

    /* renamed from: a, reason: collision with root package name */
    public long f3129a;
    public String b;
    public int d;
    public long e;
    public short g;
    public boolean h;
    public int c = -113;
    public long f = 0;

    public rr(boolean z) {
        this.h = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rr clone() {
        rr rrVar = new rr(this.h);
        rrVar.f3129a = this.f3129a;
        rrVar.b = this.b;
        rrVar.c = this.c;
        rrVar.d = this.d;
        rrVar.e = this.e;
        rrVar.f = this.f;
        rrVar.g = this.g;
        rrVar.h = this.h;
        return rrVar;
    }

    public final String a() {
        return this.h + "#" + this.f3129a;
    }

    public final String toString() {
        return "AmapWifi{mac=" + this.f3129a + ", ssid='" + this.b + "', rssi=" + this.c + ", frequency=" + this.d + ", timestamp=" + this.e + ", lastUpdateUtcMills=" + this.f + ", freshness=" + ((int) this.g) + ", connected=" + this.h + '}';
    }

    public static String a(long j) {
        if (j < 0 || j > 281474976710655L) {
            return null;
        }
        return rz.a(rz.a(j), ":");
    }

    public static long a(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        int i = 0;
        long j = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            long charAt = str.charAt(length);
            long j2 = 48;
            if (charAt < 48 || charAt > 57) {
                if (charAt >= 97 && charAt <= 102) {
                    j2 = 87;
                } else if (charAt < 65 || charAt > 70) {
                    if (charAt != 58 && charAt != 124) {
                        return 0L;
                    }
                } else {
                    j2 = 55;
                }
            }
            j += (charAt - j2) << i;
            i += 4;
        }
        if (i != 48) {
            return 0L;
        }
        return j;
    }
}
