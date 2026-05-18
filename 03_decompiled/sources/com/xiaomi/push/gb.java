package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class gb implements XMPushService.n {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f12229a = false;

    /* renamed from: a, reason: collision with other field name */
    private int f526a;

    /* renamed from: a, reason: collision with other field name */
    private Context f527a;
    private boolean b;

    public gb(Context context) {
        this.f527a = context;
    }

    private String a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f527a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* renamed from: a, reason: collision with other method in class */
    public void mo540a() {
        a(this.f527a);
        if (this.b && a()) {
            com.xiaomi.channel.commonutils.logger.b.m131a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            gf a2 = ge.a(this.f527a).a();
            if (a(a2)) {
                f12229a = true;
                gc.a(this.f527a, a2);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m131a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
            }
        }
    }

    private void a(Context context) {
        this.b = com.xiaomi.push.service.ah.a(context).a(gl.TinyDataUploadSwitch.a(), true);
        int a2 = com.xiaomi.push.service.ah.a(context).a(gl.TinyDataUploadFrequency.a(), com.cdo.oaps.ad.p.j);
        this.f526a = a2;
        this.f526a = Math.max(60, a2);
    }

    public static void a(boolean z) {
        f12229a = z;
    }

    private boolean a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f527a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f526a);
    }

    private boolean a(gf gfVar) {
        if (!av.m234a(this.f527a) || gfVar == null || TextUtils.isEmpty(a(this.f527a.getPackageName())) || !new File(this.f527a.getFilesDir(), "tiny_data.data").exists() || f12229a) {
            return false;
        }
        return !com.xiaomi.push.service.ah.a(this.f527a).a(gl.ScreenOnOrChargingTinyDataUploadSwitch.a(), false) || i.m699a(this.f527a) || i.m702b(this.f527a);
    }
}
