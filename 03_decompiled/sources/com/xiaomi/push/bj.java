package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.af;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bj extends af.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f12076a;

    public bj(Context context) {
        this.f12076a = context;
    }

    @Override // com.xiaomi.push.af.a
    /* renamed from: a, reason: collision with other method in class */
    public String mo266a() {
        return "100886";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.channel.commonutils.logger.b.c(this.f12076a.getPackageName() + " begin upload event");
                com.xiaomi.clientreport.manager.a.a(this.f12076a).m142b();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.f12076a).m140a().isEventUploadSwitchOpen();
    }
}
