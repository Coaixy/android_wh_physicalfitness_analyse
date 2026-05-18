package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.push.af;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bk extends af.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f12077a;

    public bk(Context context) {
        this.f12077a = context;
    }

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo266a() {
        return "100887";
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.clientreport.manager.a.a(this.f12077a).c();
                com.xiaomi.channel.commonutils.logger.b.c(this.f12077a.getPackageName() + " perf begin upload");
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("fail to send perf data. ".concat(String.valueOf(e)));
        }
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.f12077a).m140a().isPerfUploadSwitchOpen();
    }
}
