package com.opos.exoplayer.core.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    private long f7846a;
    private long b;
    private volatile long c = -9223372036854775807L;

    public w(long j) {
        c(j);
    }

    public long a() {
        return this.f7846a;
    }

    public long b() {
        if (this.c != -9223372036854775807L) {
            return this.c;
        }
        long j = this.f7846a;
        if (j != Long.MAX_VALUE) {
            return j;
        }
        return -9223372036854775807L;
    }

    public long c() {
        if (this.f7846a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.c == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.b;
    }

    public long d(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.c != -9223372036854775807L) {
            long b = b(this.c);
            long j2 = (4294967296L + b) / 8589934592L;
            long j3 = ((j2 - 1) * 8589934592L) + j;
            j += j2 * 8589934592L;
            if (Math.abs(j3 - b) < Math.abs(j - b)) {
                j = j3;
            }
        }
        return e(a(j));
    }

    public long e(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.c != -9223372036854775807L) {
            this.c = j;
        } else {
            long j2 = this.f7846a;
            if (j2 != Long.MAX_VALUE) {
                this.b = j2 - j;
            }
            synchronized (this) {
                this.c = j;
                notifyAll();
            }
        }
        return j + this.b;
    }

    public static long a(long j) {
        return (j * 1000000) / com.baidu.oauth.sdkbqt.auth.i.f3673a;
    }

    public static long b(long j) {
        return (j * com.baidu.oauth.sdkbqt.auth.i.f3673a) / 1000000;
    }

    public synchronized void c(long j) {
        a.b(this.c == -9223372036854775807L);
        this.f7846a = j;
    }

    public void d() {
        this.c = -9223372036854775807L;
    }
}
