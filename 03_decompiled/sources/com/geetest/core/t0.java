package com.geetest.core;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class t0 implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    public int f4374a = 0;
    public final /* synthetic */ v0 b;

    public t0(v0 v0Var) {
        this.b = v0Var;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f4374a < this.b.f4382a.length;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        int i = this.f4374a;
        u[] uVarArr = this.b.f4382a;
        if (i >= uVarArr.length) {
            throw new NoSuchElementException();
        }
        this.f4374a = i + 1;
        return uVarArr[i];
    }
}
