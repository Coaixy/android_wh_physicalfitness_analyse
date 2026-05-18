package com.geetest.gtc4;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class w1 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4535a;

    public w1(Context context) {
        if (context instanceof Application) {
            this.f4535a = context;
        } else {
            this.f4535a = context.getApplicationContext();
        }
    }

    @Override // com.geetest.gtc4.x4
    public final boolean a() {
        Context context = this.f4535a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.gtc4.x4
    public final void a(i3 i3Var) {
        if (this.f4535a != null) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
            i6.a(this.f4535a, intent, i3Var, new v1(this));
        }
    }
}
