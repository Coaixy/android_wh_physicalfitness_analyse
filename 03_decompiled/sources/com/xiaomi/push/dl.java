package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.push.af;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dl {

    /* renamed from: a, reason: collision with root package name */
    private static volatile dl f12142a;

    /* renamed from: a, reason: collision with other field name */
    private Context f300a;

    /* renamed from: a, reason: collision with other field name */
    private a f301a;

    public interface a {
        void a();
    }

    private dl(Context context) {
        this.f300a = context;
    }

    public static int a(int i) {
        return Math.max(60, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        a aVar;
        af a2 = af.a(this.f300a);
        com.xiaomi.push.service.ah a3 = com.xiaomi.push.service.ah.a(this.f300a);
        SharedPreferences sharedPreferences = this.f300a.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", currentTimeMillis);
        if (j == currentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", currentTimeMillis).commit();
        }
        if (Math.abs(currentTimeMillis - j) < com.baidu.mobads.sdk.internal.bn.e) {
            return;
        }
        a(a3, a2, false);
        if (a3.a(gl.StorageCollectionSwitch.a(), true)) {
            int a4 = a(a3.a(gl.StorageCollectionFrequency.a(), 86400));
            a2.a(new dn(this.f300a, a4), a4, 0);
        }
        if (j.m708a(this.f300a) && (aVar = this.f301a) != null) {
            aVar.a();
        }
        if (a3.a(gl.ActivityTSSwitch.a(), false)) {
            a();
        }
        a(a3, a2, true);
    }

    public static dl a(Context context) {
        if (f12142a == null) {
            synchronized (dl.class) {
                try {
                    if (f12142a == null) {
                        f12142a = new dl(context);
                    }
                } finally {
                }
            }
        }
        return f12142a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m353a() {
        af.a(this.f300a).a(new Runnable() { // from class: com.xiaomi.push.dl.1
            @Override // java.lang.Runnable
            public void run() {
                dl.this.b();
            }
        });
    }

    private void a(com.xiaomi.push.service.ah ahVar, af afVar, boolean z) {
        if (ahVar.a(gl.UploadSwitch.a(), true)) {
            Cdo cdo = new Cdo(this.f300a);
            if (z) {
                afVar.a((af.a) cdo, a(ahVar.a(gl.UploadFrequency.a(), 86400)));
            } else {
                afVar.m213a((af.a) cdo);
            }
        }
    }

    private boolean a() {
        try {
            Context context = this.f300a;
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            ((Application) context).registerActivityLifecycleCallbacks(new df(this.f300a, String.valueOf(System.currentTimeMillis() / 1000)));
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }
}
