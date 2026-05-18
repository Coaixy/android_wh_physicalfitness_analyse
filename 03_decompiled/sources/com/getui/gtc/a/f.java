package com.getui.gtc.a;

import android.annotation.TargetApi;
import android.text.TextUtils;
import com.cdo.oaps.ad.af;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.e.c;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.x;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class f implements b {

    /* renamed from: a, reason: collision with root package name */
    private String f4647a;
    private boolean b = false;
    private long c = 86400000;
    private String[] d = {x.af, "com.bbk.launcher2", "net.oneplus.launcher", "com.android.deskclock", af.e, "com.oppo.market"};
    private String[] e = {"com.tencent.mm", "com.tencent.mobileqq", c.q.hnadsb, "com.jingdong.app.mall", "com.ss.android.article.news", "com.taobao.taobao", "com.tmall.wireless", "com.sankuai.meituan", "com.xunmeng.pinduoduo", "com.ss.android.ugc.aweme"};

    private String a() {
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : this.d) {
                try {
                    sb.append(str + "#,");
                } catch (Throwable unused) {
                    com.getui.gtc.i.c.a.b(str + " not found");
                }
            }
            if (sb.toString().endsWith(",")) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.b(th);
            return "";
        }
    }

    @TargetApi(26)
    private String b() {
        File parentFile;
        File parentFile2;
        StringBuilder sb = new StringBuilder();
        try {
            File externalCacheDir = GtcProvider.context().getExternalCacheDir();
            parentFile = (externalCacheDir == null || (parentFile2 = externalCacheDir.getParentFile()) == null) ? null : parentFile2.getParentFile();
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.b(th);
        }
        if (parentFile == null) {
            return "";
        }
        for (String str : this.e) {
            try {
                BasicFileAttributes readAttributes = Files.readAttributes(new File(parentFile, str).toPath(), (Class<BasicFileAttributes>) BasicFileAttributes.class, new LinkOption[0]);
                sb.append(str + "#0#" + readAttributes.creationTime().toMillis() + "#" + readAttributes.lastAccessTime().toMillis());
                sb.append(",");
            } catch (Throwable th2) {
                com.getui.gtc.i.c.a.b(th2);
            }
        }
        if (sb.toString().endsWith(",")) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.getui.gtc.e.c cVar;
        com.getui.gtc.e.c cVar2;
        try {
            Map<String, String> a2 = com.getui.gtc.f.c.a(com.heytap.mcssdk.constant.a.g, (com.getui.gtc.f.e) null);
            if (a2 != null && a2.size() > 0) {
                try {
                    String str = a2.get("sdk.gtc.type304.enable");
                    if (str != null) {
                        this.b = Boolean.parseBoolean(str);
                    }
                } catch (Exception e) {
                    com.getui.gtc.i.c.a.b(e);
                }
                try {
                    String str2 = a2.get("sdk.gtc.type304.interval");
                    if (str2 != null) {
                        this.c = Long.parseLong(str2) * 1000;
                    }
                } catch (Exception e2) {
                    com.getui.gtc.i.c.a.b(e2);
                }
                try {
                    String str3 = a2.get("sdk.gtc.type304.sys_al");
                    if (!TextUtils.isEmpty(str3) && !"none".equalsIgnoreCase(str3)) {
                        String[] split = str3.split(",");
                        if (split.length > 0) {
                            this.d = split;
                            com.getui.gtc.i.c.a.a("type304 dyc sysApp:" + Arrays.toString(split));
                        }
                    }
                } catch (Exception e3) {
                    com.getui.gtc.i.c.a.b(e3);
                }
                try {
                    String str4 = a2.get("sdk.gtc.type304.hot_al");
                    if (!TextUtils.isEmpty(str4) && !"none".equalsIgnoreCase(str4)) {
                        String[] split2 = str4.split(",");
                        if (split2.length > 0) {
                            this.e = split2;
                            com.getui.gtc.i.c.a.a("type304 dyc hotApp:" + Arrays.toString(split2));
                        }
                    }
                } catch (Exception e4) {
                    com.getui.gtc.i.c.a.b(e4);
                }
            }
            if (!this.b) {
                com.getui.gtc.i.c.a.b("type 304 is not enabled");
                return;
            }
            if (CommonUtil.isAppDebugEnable()) {
                com.getui.gtc.i.c.a.b("type 304 is debug, disallow");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            cVar = c.a.f4735a;
            if (currentTimeMillis - cVar.f4734a.p < this.c) {
                return;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);
            String str5 = a.a(simpleDateFormat.format(new Date())) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + a.a(com.getui.gtc.c.b.d) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + a.a(com.getui.gtc.c.b.f4672a) + "|android|" + GtcProvider.context().getPackageName() + "|GTC-3.2.18.0|" + a() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b();
            this.f4647a = str5;
            try {
                com.getui.gtc.h.a.a(str5, 304);
                cVar2 = c.a.f4735a;
                com.getui.gtc.e.d dVar = cVar2.f4734a;
                long currentTimeMillis2 = System.currentTimeMillis();
                if (dVar.a(16, currentTimeMillis2)) {
                    dVar.p = currentTimeMillis2;
                }
            } catch (Exception e5) {
                com.getui.gtc.i.c.a.c("type 304 report error: " + e5.toString());
            }
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.a("type 304", th);
        }
    }
}
