package com.qq.e.comm.managers.devtool;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DevTools {

    /* renamed from: a, reason: collision with root package name */
    private String f9824a;

    public String getDemoGameUrl() {
        String str = this.f9824a;
        this.f9824a = null;
        return str;
    }

    public void testDemoGame(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context.getPackageName().equals("com.qq.e.union.demo.union")) {
            this.f9824a = str;
        }
    }
}
