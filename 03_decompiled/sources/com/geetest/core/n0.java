package com.geetest.core;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class n0 extends IllegalStateException {
    private Throwable cause;

    public n0(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public n0(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
