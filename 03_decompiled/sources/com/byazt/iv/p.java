package com.byazt.iv;

import android.net.Uri;
import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 111, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class p {
    public static void st(final Uri uri, final com.byazt.hv.mp mpVar) {
        if (mpVar == null || !mpVar.st(uri)) {
            return;
        }
        try {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.p.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.hv.mp.this.ix(uri);
                }
            });
        } catch (Exception e) {
            com.byazt.hd.ax.ix("WebView", "TTAndroidObj handleUri exception: ".concat(String.valueOf(e)));
        }
    }

    public static void st(final com.byazt.pn.l lVar, final int i, final boolean z) {
        if (lVar == null) {
            return;
        }
        com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.iv.p.2
            @Override // java.lang.Runnable
            public void run() {
                String userAgentString = com.byazt.pn.l.this.getUserAgentString();
                if (TextUtils.isEmpty(userAgentString)) {
                    return;
                }
                StringBuilder sb = new StringBuilder(userAgentString);
                sb.append(" open_news open_news_u_s/");
                sb.append(i);
                if (z) {
                    sb.append("/");
                    sb.append(uh.m());
                }
                com.byazt.pn.l.this.setUserAgentString(sb.toString());
            }
        });
    }
}
