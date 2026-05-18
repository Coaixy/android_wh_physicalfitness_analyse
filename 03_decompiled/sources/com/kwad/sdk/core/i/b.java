package com.kwad.sdk.core.i;

import android.app.ActivityManager;
import android.content.Context;
import android.net.NetworkInfo;
import android.os.Debug;
import android.os.LocaleList;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.n;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements c {
    private static Locale aYh;
    private String aTk;
    private boolean aYf = true;
    private Map<String, String> aYg = new LinkedHashMap();

    private StringBuilder Ot() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.aYg.entrySet()) {
            sb.append(PPSLabelView.Code);
            sb.append(entry.getKey());
            sb.append("/");
            sb.append(entry.getValue());
        }
        return sb;
    }

    private static String Ou() {
        Locale locale = LocaleList.getDefault().get(0);
        aYh = locale;
        if (locale == null) {
            aYh = Locale.CHINESE;
        }
        return aYh.getLanguage();
    }

    private static long aJ(long j) {
        if (j > 524288000) {
            return 524288000L;
        }
        return j;
    }

    private static long aK(long j) {
        long j2 = j / 512000;
        if (j2 == 0) {
            return 524288000L;
        }
        return (j2 == 1 ? j / 2 : j / 3) * 1024;
    }

    private void ce(Context context) {
        this.aYg.put("Yoda", "3.2.11-rc1");
        this.aYg.put("Kwai", "11.8.10");
        this.aYg.put("OS_PRO_BIT", String.valueOf(AbiUtil.isArm64(context) ? 1 : 0));
        this.aYg.put("MAX_PHY_MEM", String.valueOf(bt.es(context) >> 20));
        this.aYg.put("KDT", "PHONE");
        this.aYg.put("AZPREFIX", "az4");
        this.aYg.put("ICFO", "0");
        this.aYg.put("StatusHT", String.valueOf(com.kwad.sdk.c.a.a.by(context)));
        this.aYg.put("TitleHT", BaseWrapper.ENTER_ID_OAPS_SECUREPAY);
        this.aYg.put("NetType", cg(context));
        this.aYg.put("ISLP", String.valueOf(ch(context)));
        this.aYg.put("ISDM", String.valueOf(ci(context)));
        int er = bt.er(context);
        this.aYg.put("ISLB", String.valueOf((er <= 0 || er >= 15) ? 0 : 1));
        this.aYg.put("locale", Ou());
        this.aYg.put("SHP", String.valueOf(n.getScreenHeight(context)));
        this.aYg.put("SWP", String.valueOf(n.getScreenWidth(context)));
        this.aYg.put("SD", String.valueOf(n.de(context)));
        this.aYg.put("CD", "0");
        this.aYg.put("ISLM", String.valueOf(cj(context)));
    }

    private String cf(Context context) {
        if (!TextUtils.isEmpty(this.aTk)) {
            return this.aTk;
        }
        if (context == null) {
            return "";
        }
        try {
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
        if (!TextUtils.isEmpty(this.aTk)) {
            return this.aTk;
        }
        this.aTk = WebSettings.getDefaultUserAgent(context);
        return this.aTk;
    }

    private static String cg(Context context) {
        NetworkInfo dy;
        if (context == null || (dy = aq.dy(context)) == null) {
            return "DISABLE";
        }
        int type = dy.getType();
        if (type != 0) {
            return type != 1 ? "unknown" : "WIFI";
        }
        String subtypeName = dy.getSubtypeName();
        return TextUtils.isEmpty(subtypeName) ? dy.getTypeName() : subtypeName;
    }

    private static int ch(Context context) {
        return (!AbiUtil.isArm64(context) || (bt.es(context) >> 20) <= 4096) ? 1 : 0;
    }

    private static int ci(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 48) == 32 ? 1 : 0;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return 0;
        }
    }

    private static int cj(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return (memoryInfo.lowMemory || memoryInfo.availMem <= aJ(memoryInfo.threshold) + aK(Debug.getPss())) ? 1 : 0;
    }

    @Override // com.kwad.sdk.core.i.c
    public final String Os() {
        return this.aYf ? "kwai-android aegon/4.6.3.1" : "kwai-android aegon/4.6.3";
    }

    @Override // com.kwad.sdk.core.i.c
    public final void bI(boolean z) {
        this.aYf = z;
    }

    @Override // com.kwad.sdk.core.i.c
    public final String cc(Context context) {
        return cf(context);
    }

    @Override // com.kwad.sdk.core.i.c
    public final String cd(Context context) {
        try {
            if (this.aYg.isEmpty()) {
                ce(context);
            }
            StringBuilder Ot = Ot();
            if (this.aYf) {
                Ot.insert(0, " KRN/3.6.6");
            }
            return Ot.toString();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.w("KwaiUAGetter", "getWebViewUASuffix: " + th.getMessage());
            return "";
        }
    }
}
