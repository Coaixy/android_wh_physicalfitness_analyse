package com.vivo.push.h;

import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f11656a;
    final /* synthetic */ Map b;
    final /* synthetic */ e c;

    public f(e eVar, Context context, Map map) {
        this.c = eVar;
        this.f11656a = context;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent launchIntentForPackage = this.f11656a.getPackageManager().getLaunchIntentForPackage(this.f11656a.getPackageName());
        if (launchIntentForPackage == null) {
            com.vivo.push.util.t.a("NotifyOpenClientTask", "LaunchIntent is null");
            return;
        }
        launchIntentForPackage.setFlags(268435456);
        e.b(launchIntentForPackage, this.b);
        this.f11656a.startActivity(launchIntentForPackage);
    }
}
