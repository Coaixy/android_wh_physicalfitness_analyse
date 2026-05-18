package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class n<A, B> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.w.h<b<A>, B> f10997a;

    public class a extends com.tianmu.e.w.h<b<A>, B> {
        public a(n nVar, long j) {
            super(j);
        }

        public void a(@NonNull b<A> bVar, @Nullable B b) {
            bVar.a();
        }

        @Override // com.tianmu.e.w.h
        public /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable Object obj2) {
            a((b) obj, (b<A>) obj2);
        }
    }

    @VisibleForTesting
    public static final class b<A> {
        private static final Queue<b<?>> d = com.tianmu.e.w.l.a(0);

        /* renamed from: a, reason: collision with root package name */
        private int f10998a;
        private int b;
        private A c;

        private b() {
        }

        public static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a2, i, i2);
            return bVar;
        }

        private void b(A a2, int i, int i2) {
            this.c = a2;
            this.b = i;
            this.f10998a = i2;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.b == bVar.b && this.f10998a == bVar.f10998a && this.c.equals(bVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f10998a * 31) + this.b) * 31) + this.c.hashCode();
        }

        public void a() {
            Queue<b<?>> queue = d;
            synchronized (queue) {
                queue.offer(this);
            }
        }
    }

    public n(long j) {
        this.f10997a = new a(this, j);
    }

    @Nullable
    public B a(A a2, int i, int i2) {
        b<A> a3 = b.a(a2, i, i2);
        B a4 = this.f10997a.a((com.tianmu.e.w.h<b<A>, B>) a3);
        a3.a();
        return a4;
    }

    public void a(A a2, int i, int i2, B b2) {
        this.f10997a.b(b.a(a2, i, i2), b2);
    }
}
