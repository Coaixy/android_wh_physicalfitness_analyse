package com.opos.exoplayer.core.i;

import java.util.PriorityQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final Object f7842a;
    private final PriorityQueue<Integer> b;
    private int c;

    public void a(int i) {
        synchronized (this.f7842a) {
            this.b.add(Integer.valueOf(i));
            this.c = Math.max(this.c, i);
        }
    }

    public void b(int i) {
        synchronized (this.f7842a) {
            this.b.remove(Integer.valueOf(i));
            this.c = this.b.isEmpty() ? Integer.MIN_VALUE : this.b.peek().intValue();
            this.f7842a.notifyAll();
        }
    }
}
