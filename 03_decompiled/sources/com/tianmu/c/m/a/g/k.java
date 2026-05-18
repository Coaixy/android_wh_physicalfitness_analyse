package com.tianmu.c.m.a.g;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class k implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10718a;

    public k(Context context) {
        this.f10718a = context;
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        if (this.f10718a == null || bVar == null) {
            return;
        }
        if (!a()) {
            com.tianmu.c.m.a.e.a("Only supports Android 10.0 and above for Nubia");
            bVar.a(new com.tianmu.c.m.a.d("Only supports Android 10.0 and above for Nubia"));
            return;
        }
        try {
            ContentProviderClient acquireContentProviderClient = this.f10718a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (acquireContentProviderClient != null) {
                Bundle call = acquireContentProviderClient.call("getOAID", null, null);
                acquireContentProviderClient.close();
                if (call == null) {
                    throw new com.tianmu.c.m.a.d("OAID query failed: bundle is null");
                }
                String string = call.getInt("code", -1) == 0 ? call.getString("id") : null;
                if (string == null || string.length() == 0) {
                    throw new com.tianmu.c.m.a.d("OAID query failed: " + call.getString("message"));
                }
                com.tianmu.c.m.a.e.a("OAID query success: " + string);
                bVar.a(string);
            }
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
            bVar.a(e);
        }
    }

    @Override // com.tianmu.c.m.a.c
    @SuppressLint({"AnnotateVersionCheck"})
    public boolean a() {
        return Build.VERSION.SDK_INT >= 29;
    }
}
