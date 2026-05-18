package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.server.http.Error;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class v6 {

    /* renamed from: a, reason: collision with root package name */
    public int f6908a;
    public String b;

    public v6() {
        this.f6908a = -1;
        this.b = "";
    }

    public v6(int i, String str) {
        this.f6908a = i;
        this.b = str;
    }

    public v6(Error error) {
        this.f6908a = -1;
        this.b = "";
        this.f6908a = error.value();
    }

    public v6(MimoAdError mimoAdError) {
        this.f6908a = -1;
        this.b = "";
        this.f6908a = mimoAdError.ERROR_CODE;
        this.b = mimoAdError.ERROR_MSG;
    }
}
