package com.byazt.kw;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;

@com.byazt.od.st(st = {0, 1, 2419, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final String st;

    static {
        StringBuilder sb = new StringBuilder();
        String str = Build.VERSION.RELEASE;
        boolean z = !TextUtils.isEmpty(str);
        String str2 = Build.ID;
        boolean z2 = !TextUtils.isEmpty(str2);
        boolean z3 = "REL".equals(Build.VERSION.CODENAME) && !TextUtils.isEmpty(Build.MODEL);
        sb.append("AppDownloader");
        if (z) {
            sb.append("/");
            sb.append(str);
        }
        sb.append(" (Linux; U; Android");
        if (z) {
            sb.append(PPSLabelView.Code);
            sb.append(str);
        }
        if (z3 || z2) {
            sb.append(";");
            if (z3) {
                sb.append(PPSLabelView.Code);
                sb.append(Build.MODEL);
            }
            if (z2) {
                sb.append(" Build/");
                sb.append(str2);
            }
        }
        sb.append(")");
        st = sb.toString();
    }
}
