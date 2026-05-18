package com.amap.api.col.p0003nsl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hm {
    private a e;
    private List<b> c = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    c f2716a = new c();
    private long d = -1;
    float[] b = new float[6];

    public interface a {
        void a(long j, float[] fArr);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        long f2717a;
        float[] b = new float[6];

        public final void a(long j, float[] fArr) {
            this.f2717a = j;
            int length = fArr.length;
            float[] fArr2 = this.b;
            if (length <= fArr2.length) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            }
        }
    }

    public hm(a aVar) {
        this.e = aVar;
    }

    private void a() {
        this.c.clear();
        this.d = -1L;
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private Queue<b> f2718a = new LinkedList();

        public c() {
            float[] fArr = new float[6];
            for (int i = 0; i < 5; i++) {
                b bVar = new b();
                bVar.a(0L, fArr);
                a(bVar);
            }
        }

        public final b a() {
            b poll = this.f2718a.poll();
            return poll == null ? new b() : poll;
        }

        public final void a(b bVar) {
            if (bVar == null || this.f2718a.size() >= 5) {
                return;
            }
            this.f2718a.offer(bVar);
        }
    }

    public final void a(long j, float[] fArr) {
        if (this.c.size() > 0) {
            if (j - this.c.get(r0.size() - 1).f2717a > 200000000) {
                a();
            }
        }
        if (this.c.size() > 125) {
            this.c.remove(0);
            if (this.c.get(0).f2717a > this.d) {
                a(this.c.get(0).f2717a);
            }
        }
        b a2 = this.f2716a.a();
        a2.a(j, fArr);
        this.c.add(a2);
        if (this.d < 0) {
            a(j);
        }
        while (this.c.size() >= 2) {
            long j2 = this.c.get(r7.size() - 1).f2717a;
            long j3 = this.d;
            if (j2 <= j3) {
                return;
            }
            a(j3 - 40000000, j3);
            this.d += 40000000;
        }
    }

    private void a(long j, long j2) {
        int i;
        long j3 = j;
        int i2 = 0;
        while (true) {
            i = 6;
            if (i2 >= 6) {
                break;
            }
            this.b[i2] = 0.0f;
            i2++;
        }
        long j4 = 0;
        int i3 = -1;
        long j5 = 0;
        int i4 = 1;
        while (i4 < this.c.size()) {
            b bVar = this.c.get(i4 - 1);
            b bVar2 = this.c.get(i4);
            long j6 = bVar2.f2717a;
            int i5 = i3;
            int i6 = i4;
            long j7 = bVar.f2717a;
            long j8 = j5;
            long j9 = j6 - j7;
            if (j9 <= j4 || j6 <= j3 || j7 >= j2) {
                i3 = i5;
            } else {
                long max = Math.max(j7, j3);
                long min = Math.min(bVar2.f2717a, j2) - max;
                j8 += min;
                int i7 = 0;
                while (i7 < i) {
                    float f = bVar2.b[i7];
                    float f2 = bVar.b[i7];
                    float f3 = min;
                    float[] fArr = this.b;
                    fArr[i7] = fArr[i7] + ((f2 + (((f - f2) / j9) * (((0.5f * f3) + max) - bVar.f2717a))) * f3);
                    i7++;
                    min = min;
                    i = 6;
                }
                i3 = i6;
            }
            j5 = j8;
            i4 = i6 + 1;
            j3 = j;
            i = 6;
            j4 = 0;
        }
        int i8 = i3;
        long j10 = j5;
        if (this.e != null && j10 != 0) {
            for (int i9 = 0; i9 < 6; i9++) {
                float[] fArr2 = this.b;
                fArr2[i9] = fArr2[i9] / j10;
            }
            this.e.a(j2, this.b);
        }
        for (int i10 = 0; i10 < i8 - 1; i10++) {
            this.f2716a.a(this.c.remove(0));
        }
    }

    private void a(long j) {
        if (j % 40000000 == 0) {
            this.d = j + 40000000;
        } else {
            this.d = ((long) Math.ceil(j / 4.0E7d)) * 40000000;
        }
    }
}
