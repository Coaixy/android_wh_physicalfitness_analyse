package com.geetest.core;

import java.math.BigInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p4 extends e4 {
    public p4(o4 o4Var, o4 o4Var2) throws p3 {
        a(30L);
        if (o4Var == null) {
            throw new p3("Numerator is null");
        }
        if (o4Var2 == null) {
            throw new p3("Denominator is null");
        }
        if (o4Var2.a().equals(BigInteger.ZERO)) {
            throw new p3("Denominator is zero");
        }
        a(o4Var);
        a(o4Var2);
    }
}
