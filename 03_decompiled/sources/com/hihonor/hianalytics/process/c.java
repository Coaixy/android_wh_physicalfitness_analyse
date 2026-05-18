package com.hihonor.hianalytics.process;

import android.text.TextUtils;
import com.hihonor.hianalytics.global.AutoCollectEventType;
import com.hihonor.hianalytics.hnha.a2;
import com.hihonor.hianalytics.hnha.g;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.n1;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.hianalytics.util.o;
import com.hihonor.hianalytics.util.p;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c extends d implements HiAnalyticsInstanceEx {
    public c() {
        super("_instance_ex_tag");
    }

    public void a(List<AutoCollectEventType> list) {
        n1 a2;
        boolean z;
        String str;
        j2.c("HianalyticsSDK", "autoCollect() is executed.");
        if (!SystemUtils.a()) {
            str = "userManager.isUserUnlocked() == false";
        } else {
            if (list != null) {
                j2.c("HianalyticsSDK", "autoCollect() executed.");
                if (list.contains(AutoCollectEventType.APP_FIRST_RUN) && a()) {
                    j2.c("HianalyticsSDK", "autoCollect: APP_FIRST_RUN");
                    n1.a().c();
                }
                String d = g.d();
                String o = g.o();
                if (list.contains(AutoCollectEventType.APP_UPGRADE) && a(d, o)) {
                    j2.c("HianalyticsSDK", "autoCollect: APP_UPGRADE");
                    n1.a().a(d, o);
                }
                if (list.contains(AutoCollectEventType.APP_CRASH)) {
                    j2.c("HianalyticsSDK", "autoCollect: APP_CRUSH : true");
                    a2 = n1.a();
                    z = true;
                } else {
                    j2.c("HianalyticsSDK", "autoCollect: APP_CRUSH : false");
                    a2 = n1.a();
                    z = false;
                }
                a2.a(z);
                return;
            }
            str = "autoCollect() eventTypes is null,End this method!";
        }
        j2.g("HianalyticsSDK", str);
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstanceEx
    @Deprecated
    public void handleV1Cache() {
        if (!SystemUtils.a()) {
            j2.g("HianalyticsSDK", "userManager.isUserUnlocked() == false");
        } else {
            j2.c("HianalyticsSDK", "handleV1Cache() is executed.");
            a2.a("_instance_ex_tag");
        }
    }

    @Override // com.hihonor.hianalytics.process.HiAnalyticsInstanceEx
    public void onStartApp(String str, String str2) {
        j2.c("HianalyticsSDK", "onStartApp() is executed.");
        if (!SystemUtils.a()) {
            j2.g("HianalyticsSDK", "userManager.isUserUnlocked() == false");
        } else if (o.b("startType", str, 4096) && o.b("startCMD", str2, 4096)) {
            n1.a().b(str, str2);
        } else {
            j2.g("HianalyticsSDK", "onStartApp() Parameter error, please enter the correct parameter");
        }
    }

    private boolean a() {
        boolean a2 = p.a("global_v2", "isFirstRun", false);
        if (!a2) {
            p.b("global_v2", "isFirstRun", true);
        }
        return !a2;
    }

    private boolean a(String str, String str2) {
        return (TextUtils.isEmpty(str2) || str.equals(str2)) ? false : true;
    }
}
