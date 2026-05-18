package com.opos.exoplayer.core.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private int f7601a;

    public void a() {
        this.f7601a = 0;
    }

    public final void a_(int i) {
        this.f7601a = i;
    }

    public final void b(int i) {
        this.f7601a = i | this.f7601a;
    }

    public final void c(int i) {
        this.f7601a = (~i) & this.f7601a;
    }

    public final boolean d() {
        return d(1);
    }

    public final boolean d_() {
        return d(Integer.MIN_VALUE);
    }

    public final boolean c() {
        return d(4);
    }

    public final boolean d(int i) {
        return (this.f7601a & i) == i;
    }
}
