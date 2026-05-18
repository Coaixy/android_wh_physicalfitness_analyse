package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.ads.jsb.constant.Constant;
import java.util.HashMap;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bi implements Runnable {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public SharedPreferences f12075a;

        /* renamed from: a, reason: collision with other field name */
        private final String f186a = "dc_job_result_time_26";

        private a() {
        }

        private long a() {
            long currentTimeMillis = System.currentTimeMillis();
            Random random = new Random(currentTimeMillis);
            return (((currentTimeMillis / 86400000) + 1) * 86400000) + (random.nextInt(3) * 86400000) + random.nextInt(46800000);
        }

        public a(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
            this.f12075a = sharedPreferences;
            long j = sharedPreferences.getLong("dc_job_result_time_26", 0L);
            if (j <= 0 || j - System.currentTimeMillis() > 259200000) {
                this.f12075a.edit().putLong("dc_job_result_time_26", a()).apply();
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m264a() {
            long j = this.f12075a.getLong("dc_job_result_time_26", 0L);
            long currentTimeMillis = System.currentTimeMillis() - j;
            if (currentTimeMillis >= 0) {
                this.f12075a.edit().putLong("dc_job_result_time_26", j + (((currentTimeMillis / 259200000) + 1) * 259200000)).apply();
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m265a() {
            return System.currentTimeMillis() - this.f12075a.getLong("dc_job_result_time_26", 0L) > 0;
        }
    }

    private bi() {
    }

    public static void a(Context context) {
        if (context == null || !"com.xiaomi.xmsf".equals(context.getPackageName())) {
            return;
        }
        a aVar = new a(context);
        if (aVar.m265a()) {
            new Thread(new bi()).start();
            aVar.m264a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0196 A[Catch: Exception -> 0x011b, TRY_LEAVE, TryCatch #0 {Exception -> 0x011b, blocks: (B:51:0x00fc, B:52:0x0117, B:54:0x0146, B:59:0x0120, B:61:0x012b, B:64:0x0165, B:65:0x017b, B:19:0x018e, B:21:0x0196), top: B:50:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01bc  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.bi.run():void");
    }

    private void a(Context context, bh bhVar, be beVar) {
        gk gkVar = new gk();
        gkVar.d("category_app_channel_info");
        gkVar.c("app_channel_info");
        gkVar.b(bhVar.toString());
        gkVar.a(false);
        gkVar.a(1L);
        gkVar.a("xmsf_channel");
        gkVar.b(System.currentTimeMillis());
        gkVar.g("com.xiaomi.xmsf");
        gkVar.e("com.xiaomi.xmsf");
        gkVar.f(com.xiaomi.push.service.az.a());
        com.xiaomi.push.service.ba.a(context, gkVar);
    }

    private void a(be beVar, bd bdVar, Exception exc) {
        HashMap hashMap = new HashMap();
        String m826a = com.xiaomi.push.service.q.m826a(s.m720a());
        if (!TextUtils.isEmpty(m826a)) {
            hashMap.put(Constant.MAP_KEY_UUID, m826a);
        }
        hashMap.put("appCount", Long.valueOf(beVar.m262a()));
        hashMap.put("channels", Long.valueOf(beVar.b()));
        hashMap.put("packCount", Long.valueOf(beVar.c()));
        hashMap.put("totalSize", Long.valueOf(beVar.d()));
        hashMap.put("isBatch", Integer.valueOf(beVar.a()));
        hashMap.put("maxCallTime", Long.valueOf(bdVar.a()));
        hashMap.put("minCallTime", Long.valueOf(bdVar.b()));
        hashMap.put("callAvg", Long.valueOf(bdVar.c()));
        hashMap.put("duration", Long.valueOf(bdVar.d()));
        if (exc != null) {
            hashMap.put("exception", exc.toString());
        }
        ei.a().a("app_switch_upload", hashMap);
    }
}
