package com.geetest.gtc4;

import java.io.ByteArrayOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class y2 extends u {
    public y2(ByteArrayOutputStream byteArrayOutputStream) {
        super(byteArrayOutputStream);
    }

    @Override // com.geetest.gtc4.u
    public void a(f[] fVarArr) {
        for (f fVar : fVarArr) {
            fVar.d().h().a(this, true);
        }
    }

    @Override // com.geetest.gtc4.u
    public final y2 b() {
        return this;
    }

    public void a(w wVar) {
        wVar.h().a(this, true);
    }

    @Override // com.geetest.gtc4.u
    public void a(w[] wVarArr) {
        for (w wVar : wVarArr) {
            wVar.h().a(this, true);
        }
    }
}
