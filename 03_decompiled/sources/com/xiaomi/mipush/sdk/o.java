package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.af;
import com.xiaomi.push.gg;
import com.xiaomi.push.gm;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.gy;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.ai;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o extends af.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f11827a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f100a = false;

    public o(Context context) {
        this.f11827a = context;
    }

    @Override // com.xiaomi.push.af.a
    /* renamed from: a */
    public String mo266a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        ah a2 = ah.a(this.f11827a);
        gy gyVar = new gy();
        if (this.f100a) {
            gyVar.a(0);
            gyVar.b(0);
        } else {
            gyVar.a(ai.a(a2, gm.MISC_CONFIG));
            gyVar.b(ai.a(a2, gm.PLUGIN_CONFIG));
        }
        hf hfVar = new hf("-1", false);
        hfVar.c(gq.DailyCheckClientConfig.f569a);
        hfVar.a(hq.a(gyVar));
        com.xiaomi.channel.commonutils.logger.b.b("OcVersionCheckJob", "-->check version: checkMessage=", gyVar);
        u.a(this.f11827a).a((u) hfVar, gg.Notification, (gt) null);
    }
}
