package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class JsError {

    /* renamed from: a, reason: collision with root package name */
    private final IX5JsError f10086a;

    public JsError(IX5JsError iX5JsError) {
        this.f10086a = iX5JsError;
    }

    public String getMessage() {
        return this.f10086a.getMessage();
    }

    public String getStack() {
        return this.f10086a.getStack();
    }
}
