package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.hf;
import com.xiaomi.push.service.aj;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MiPushClient4VR {
    public static void uploadData(Context context, String str) {
        hf hfVar = new hf();
        hfVar.c(gq.VRUpload.f569a);
        hfVar.b(b.m158a(context).m159a());
        hfVar.d(context.getPackageName());
        hfVar.a("data", str);
        hfVar.a(aj.a());
        u.a(context).a((u) hfVar, gg.Notification, (gt) null);
    }
}
