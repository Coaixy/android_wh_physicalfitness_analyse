package com.tianmu.e.r.q.a0;

import com.tianmu.e.r.q.a0.n;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
abstract class d<T extends n> {

    /* renamed from: a, reason: collision with root package name */
    private final Queue<T> f10904a = com.tianmu.e.w.l.a(20);

    public abstract T a();

    public void a(T t) {
        if (this.f10904a.size() < 20) {
            this.f10904a.offer(t);
        }
    }

    public T b() {
        T poll = this.f10904a.poll();
        return poll == null ? a() : poll;
    }
}
