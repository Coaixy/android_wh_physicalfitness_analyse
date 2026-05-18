package com.hihonor.hianalytics.hnha;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class v2 implements r3 {

    /* renamed from: a, reason: collision with root package name */
    private final List<p0> f5135a;
    private final int b;

    public v2(List<p0> list, int i) {
        this.f5135a = list;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        p2.c().a(this.f5135a, this.b);
    }
}
