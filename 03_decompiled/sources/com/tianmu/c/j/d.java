package com.tianmu.c.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private int f10671a = 1;
    private boolean b;

    public int a() {
        return this.f10671a;
    }

    public boolean b() {
        return this.b;
    }

    public void a(int i) {
        this.f10671a = i;
        if (this.b || i != 2) {
            return;
        }
        this.b = true;
    }
}
