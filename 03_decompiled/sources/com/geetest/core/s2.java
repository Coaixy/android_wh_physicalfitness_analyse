package com.geetest.core;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class s2 extends m0 {
    public s2(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // com.geetest.core.m0
    public void a(u[] uVarArr) throws IOException {
        for (u uVar : uVarArr) {
            uVar.d().i().a(this, true);
        }
    }

    @Override // com.geetest.core.m0
    public s2 b() {
        return this;
    }

    @Override // com.geetest.core.m0
    public void a(o0 o0Var, boolean z) throws IOException {
        o0Var.i().a(this, z);
    }

    @Override // com.geetest.core.m0
    public void a(o0[] o0VarArr) throws IOException {
        for (o0 o0Var : o0VarArr) {
            o0Var.i().a(this, true);
        }
    }
}
