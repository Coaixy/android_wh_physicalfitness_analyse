package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p5 implements b5 {
    @Override // com.geetest.core.b5
    public boolean a() {
        return false;
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (a5Var == null) {
            return;
        }
        new c5("Unsupported");
        ((y4) a5Var).b.countDown();
    }
}
