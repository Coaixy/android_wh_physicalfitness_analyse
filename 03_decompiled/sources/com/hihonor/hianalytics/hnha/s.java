package com.hihonor.hianalytics.hnha;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private int f5121a = 0;
    private int b = 0;
    private long c = 0;
    private long d = 0;

    public long a() {
        int i = this.f5121a;
        if (i > 0) {
            return this.d / i;
        }
        return 0L;
    }

    @NonNull
    public String toString() {
        return "TimeStatInfo#" + hashCode() + "{totalCount='" + this.f5121a + ",failCount=" + this.b + ",executeDataLen=" + this.c + ",executeTime=" + this.d + ",agvTime=" + a() + '}';
    }

    public synchronized void a(boolean z, int i, long j) {
        try {
            this.f5121a++;
            if (!z) {
                this.b++;
            }
            this.c += i;
            this.d += j;
        } catch (Throwable th) {
            throw th;
        }
    }
}
