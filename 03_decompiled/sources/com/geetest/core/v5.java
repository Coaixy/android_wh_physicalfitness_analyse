package com.geetest.core;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class v5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4384a;

    public v5(Context context) {
        this.f4384a = context;
    }

    @Override // com.geetest.core.b5
    @SuppressLint({"AnnotateVersionCheck"})
    public boolean a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4384a == null || a5Var == null) {
            return;
        }
        if (!a()) {
            new c5("Only supports Android 10.0 and above for Nubia");
            ((y4) a5Var).b.countDown();
            return;
        }
        try {
            ContentProviderClient acquireContentProviderClient = this.f4384a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (acquireContentProviderClient == null) {
                return;
            }
            Bundle call = acquireContentProviderClient.call("getOAID", null, null);
            acquireContentProviderClient.close();
            if (call == null) {
                throw new c5("OAID query failed: bundle is null");
            }
            String string = call.getInt("code", -1) == 0 ? call.getString("id") : null;
            if (string == null || string.length() == 0) {
                throw new c5("OAID query failed: " + call.getString("message"));
            }
            y4 y4Var = (y4) a5Var;
            y4Var.f4396a[0] = string;
            y4Var.b.countDown();
        } catch (Exception unused) {
            ((y4) a5Var).b.countDown();
        }
    }
}
