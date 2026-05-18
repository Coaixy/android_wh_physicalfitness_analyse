package com.alipay.sdk.widget;

import java.util.Iterator;
import java.util.Stack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    private Stack<e> f2427a = new Stack<>();

    public e a() {
        return this.f2427a.pop();
    }

    public boolean b() {
        return this.f2427a.isEmpty();
    }

    public void c() {
        if (b()) {
            return;
        }
        Iterator<e> it = this.f2427a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f2427a.clear();
    }

    public void a(e eVar) {
        this.f2427a.push(eVar);
    }
}
