package com.geetest.gtc4;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c6 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4441a;

    public c6(Context context) {
        this.f4441a = context;
    }

    @Override // com.geetest.gtc4.x4
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @Override // com.geetest.gtc4.x4
    public final void a(i3 i3Var) {
        if (this.f4441a != null) {
            if (!a()) {
                new e6("Only supports Android 10.0 and above for Nubia");
                i3Var.b.countDown();
                return;
            }
            try {
                ContentProviderClient acquireContentProviderClient = this.f4441a.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
                if (acquireContentProviderClient == null) {
                    return;
                }
                Bundle call = acquireContentProviderClient.call("getOAID", null, null);
                acquireContentProviderClient.close();
                if (call == null) {
                    throw new e6("OAID query failed: bundle is null");
                }
                String string = call.getInt("code", -1) == 0 ? call.getString("id") : null;
                if (string == null || string.isEmpty()) {
                    throw new e6("OAID query failed: " + call.getString("message"));
                }
                i3Var.f4468a.set(string);
                i3Var.b.countDown();
            } catch (Exception unused) {
                i3Var.b.countDown();
            }
        }
    }
}
