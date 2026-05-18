package com.getui.gtc.a;

import android.text.TextUtils;
import com.getui.gtc.e.c;
import com.getui.gtc.i.d.b;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    private String f4645a;
    private boolean b = true;
    private long c = 10000;

    @Override // java.lang.Runnable
    public final void run() {
        com.getui.gtc.e.c cVar;
        com.getui.gtc.e.c cVar2;
        com.getui.gtc.e.c cVar3;
        com.getui.gtc.e.c cVar4;
        com.getui.gtc.e.c cVar5;
        com.getui.gtc.e.c cVar6;
        com.getui.gtc.e.c cVar7;
        com.getui.gtc.i.d.b unused;
        Map<String, String> a2 = com.getui.gtc.f.c.a(com.heytap.mcssdk.constant.a.g, (com.getui.gtc.f.e) null);
        if (a2 != null && a2.size() > 0) {
            try {
                if (a2.containsKey("sdk.gtc.type301.enable")) {
                    this.b = Boolean.parseBoolean(a2.get("sdk.gtc.type301.enable"));
                }
            } catch (Exception e) {
                com.getui.gtc.i.c.a.b(e);
            }
            try {
                if (a2.containsKey("sdk.gtc.type301.interval")) {
                    this.c = Long.parseLong(a2.get("sdk.gtc.type301.interval")) * 1000;
                }
            } catch (Exception e2) {
                com.getui.gtc.i.c.a.b(e2);
            }
        }
        if (!this.b) {
            com.getui.gtc.i.c.a.b("type 301 is not enabled");
            return;
        }
        cVar = c.a.f4735a;
        String str = cVar.f4734a.f4736a;
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] split = str.split("\n");
                if (System.currentTimeMillis() - new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA).parse(split[0].split("\\|")[0]).getTime() <= 604800000) {
                    if (split.length > 300) {
                    }
                }
                cVar2 = c.a.f4735a;
                cVar2.f4734a.f("");
                com.getui.gtc.i.c.a.a("type 301 clean stored samples");
            } catch (Exception e3) {
                com.getui.gtc.i.c.a.b("type 301 clean samples error: " + e3.toString());
            }
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
        StringBuilder sb = new StringBuilder();
        sb.append(a.a(simpleDateFormat.format(new Date())));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(a.a(com.getui.gtc.c.b.d));
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(a.a(com.getui.gtc.c.b.f4672a));
        sb.append("|android|");
        unused = b.C0409b.f4772a;
        Calendar calendar = Calendar.getInstance();
        double d = (calendar.get(15) + calendar.get(16)) / 3600000.0d;
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        numberInstance.setMaximumFractionDigits(2);
        sb.append(a.a(numberInstance.format(d)));
        String sb2 = sb.toString();
        cVar3 = c.a.f4735a;
        com.getui.gtc.e.d dVar = cVar3.f4734a;
        if (!TextUtils.isEmpty(sb2)) {
            if (!TextUtils.isEmpty(dVar.f4736a)) {
                sb2 = dVar.f4736a + "\n" + sb2;
            }
            if (dVar.a(7, sb2)) {
                dVar.f4736a = sb2;
            }
        }
        cVar4 = c.a.f4735a;
        this.f4645a = cVar4.f4734a.f4736a;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            cVar5 = c.a.f4735a;
            if (currentTimeMillis - cVar5.f4734a.c < this.c) {
                return;
            }
            com.getui.gtc.h.a.a(this.f4645a, 301);
            cVar6 = c.a.f4735a;
            com.getui.gtc.e.d dVar2 = cVar6.f4734a;
            if (dVar2.a(6, currentTimeMillis)) {
                dVar2.c = currentTimeMillis;
            }
            cVar7 = c.a.f4735a;
            cVar7.f4734a.f("");
        } catch (Exception e4) {
            com.getui.gtc.i.c.a.c("type 301 report error: " + e4.toString());
        }
    }
}
