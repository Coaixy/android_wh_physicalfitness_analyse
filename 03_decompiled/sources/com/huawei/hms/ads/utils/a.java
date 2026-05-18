package com.huawei.hms.ads.utils;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.base.R;
import com.huawei.openalliance.ad.constant.v;
import com.huawei.openalliance.ad.inter.data.AppInfo;
import com.huawei.openalliance.ad.utils.bc;
import com.huawei.openalliance.ad.utils.bg;
import com.huawei.openalliance.ad.utils.d;
import com.huawei.openalliance.ad.utils.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String Code = "AppDownloadUtils";

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r1.S() > 0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.huawei.openalliance.ad.download.app.AppStatus Code(com.huawei.openalliance.ad.download.app.AppDownloadTask r1) {
        /*
            int r0 = r1.B()
            switch(r0) {
                case 0: goto L16;
                case 1: goto L1f;
                case 2: goto L1c;
                case 3: goto L19;
                case 4: goto L10;
                case 5: goto Ld;
                case 6: goto La;
                default: goto L7;
            }
        L7:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.DOWNLOAD
            goto L21
        La:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.INSTALLED
            goto L21
        Ld:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.INSTALLING
            goto L21
        L10:
            int r1 = r1.S()
            if (r1 <= 0) goto L7
        L16:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.PAUSE
            goto L21
        L19:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.INSTALL
            goto L21
        L1c:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.DOWNLOADING
            goto L21
        L1f:
            com.huawei.openalliance.ad.download.app.AppStatus r1 = com.huawei.openalliance.ad.download.app.AppStatus.WAITING
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.utils.a.Code(com.huawei.openalliance.ad.download.app.AppDownloadTask):com.huawei.openalliance.ad.download.app.AppStatus");
    }

    public static int V(String str, AppInfo appInfo) {
        if (appInfo != null && !bc.Code(str)) {
            if (Code(appInfo)) {
                return 3;
            }
            if (Code(str)) {
                return 2;
            }
        }
        return 1;
    }

    public static String Code(Context context, AppInfo appInfo) {
        if (context == null || appInfo == null) {
            return "";
        }
        if (!TextUtils.isEmpty(appInfo.n())) {
            return appInfo.n();
        }
        int i = R.string.hiad_download_download;
        if ("11".equals(appInfo.i())) {
            i = R.string.hiad_download_install;
            if (appInfo.U() == 1) {
                i = R.string.hiad_preinstall_restore_and_open;
            }
        }
        return Code(appInfo.l(), context.getString(i));
    }

    public static String Code(Context context, AppInfo appInfo, int i) {
        int i2;
        if (context == null || appInfo == null) {
            return "";
        }
        String m = appInfo.m();
        if (!Code(appInfo)) {
            i2 = R.string.hiad_download_open;
        } else {
            if (i == 1) {
                return context.getString(R.string.hiad_app_preordered);
            }
            i2 = R.string.hiad_app_preorder;
        }
        return Code(context, appInfo, m, i2);
    }

    public static String Code(Context context, AppInfo appInfo, String str) {
        return (appInfo == null || context == null || h.V(context, appInfo.Code()) == null || !TextUtils.isEmpty(appInfo.Q())) ? str : context.getString(R.string.hiad_download_open);
    }

    private static String Code(Context context, AppInfo appInfo, String str, int i) {
        return !TextUtils.isEmpty(appInfo.o()) ? appInfo.o() : Code(str, context.getString(i));
    }

    public static String Code(String str, AppInfo appInfo) {
        if (appInfo != null && !bc.Code(str)) {
            if (Code(appInfo)) {
                return v.Code;
            }
            if (Code(str)) {
                return v.C;
            }
        }
        return "app";
    }

    public static String Code(String str, String str2) {
        return (TextUtils.isEmpty(str) || (!(bg.B() && "zh-CN".equalsIgnoreCase(d.V())) && bg.B())) ? str2 : str;
    }

    public static boolean Code(AppInfo appInfo) {
        return (appInfo == null || TextUtils.isEmpty(appInfo.Q())) ? false : true;
    }

    private static boolean Code(String str) {
        return "com.huawei.fastapp".equalsIgnoreCase(str) || "com.huawei.fastapp.dev".equalsIgnoreCase(str);
    }
}
