package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class i extends IOException {
    private Throwable cause;

    public i(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public i(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
