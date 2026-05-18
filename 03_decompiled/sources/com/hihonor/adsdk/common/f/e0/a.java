package com.hihonor.adsdk.common.f.e0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends IllegalStateException {
    private Throwable hnadsd;

    public a(String str, Throwable th) {
        super(str);
        this.hnadsd = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.hnadsd;
    }
}
