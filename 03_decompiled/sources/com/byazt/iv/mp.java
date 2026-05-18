package com.byazt.iv;

import android.os.Looper;
import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 111, 77})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mp {
    /* JADX INFO: Access modifiers changed from: private */
    public static void l(com.byazt.tmb.zw zwVar, Double d) {
        if (zwVar == null || zwVar.hn() == null) {
            return;
        }
        zwVar.bg().l(1);
        try {
            Object obj = zwVar.hn().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str = (String) zwVar.hn().get("nurl");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (d != null) {
                    str = str.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.byazt.hv.jf.st().st(st(zwVar, str, "${AUCTION_EXT}"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void st(final com.byazt.tmb.zw zwVar, final Double d) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("win") { // from class: com.byazt.iv.mp.1
                @Override // java.lang.Runnable
                public void run() {
                    mp.l(zwVar, d);
                }
            });
        } else {
            l(zwVar, d);
        }
    }

    public static void st(final com.byazt.tmb.zw zwVar, final Double d, final String str, final String str2) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("loss") { // from class: com.byazt.iv.mp.2
                @Override // java.lang.Runnable
                public void run() {
                    mp.l(zwVar, d, str, str2);
                }
            });
        } else {
            l(zwVar, d, str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String st(com.byazt.tmb.zw r3, java.lang.String r4, java.lang.String r5) throws java.lang.Exception {
        /*
            if (r3 == 0) goto L7b
            if (r4 == 0) goto L7b
            boolean r0 = r4.contains(r5)
            if (r0 != 0) goto Lc
            goto L7b
        Lc:
            java.lang.String r3 = r3.oe()
            com.byazt.eb.re r0 = com.byazt.eb.re.st()
            r1 = 0
            android.util.Pair r3 = r0.st(r3, r1)
            java.lang.String r0 = ""
            r1 = 3
            if (r3 == 0) goto L35
            java.lang.Object r2 = r3.second
            if (r2 == 0) goto L2a
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r0 = "message"
            java.lang.String r0 = r2.optString(r0)
        L2a:
            java.lang.Object r3 = r3.first
            if (r3 == 0) goto L35
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L36
        L35:
            r3 = r1
        L36:
            if (r3 == r1) goto L70
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Exception -> L59
            r3.<init>(r4)     // Catch: java.lang.Exception -> L59
            java.lang.String r3 = r3.getQuery()     // Catch: java.lang.Exception -> L59
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L59
            if (r3 == 0) goto L5b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L59
            r3.<init>()     // Catch: java.lang.Exception -> L59
            r3.append(r4)     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = "?abort_aes=1"
            r3.append(r1)     // Catch: java.lang.Exception -> L59
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L59
            goto L70
        L59:
            r3 = move-exception
            goto L6d
        L5b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L59
            r3.<init>()     // Catch: java.lang.Exception -> L59
            r3.append(r4)     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = "&abort_aes=1"
            r3.append(r1)     // Catch: java.lang.Exception -> L59
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L59
            goto L70
        L6d:
            com.byazt.hd.ax.st(r3)
        L70:
            java.lang.String r3 = "UTF-8"
            java.lang.String r3 = java.net.URLEncoder.encode(r0, r3)
            java.lang.String r3 = r4.replace(r5, r3)
            return r3
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.mp.st(com.byazt.tmb.zw, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(com.byazt.tmb.zw zwVar, Double d, String str, String str2) {
        if (zwVar == null || zwVar.hn() == null) {
            return;
        }
        try {
            zwVar.bg().l(2);
            Object obj = zwVar.hn().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str3 = (String) zwVar.hn().get("lurl");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                if (d != null) {
                    str3 = str3.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    str3 = str3.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    str3 = str3.replace("${AUCTION_WINNER}", str2);
                }
                com.byazt.hv.jf.st().st(st(zwVar, str3, "${AUCTION_EXT}"));
            }
        } catch (Throwable unused) {
        }
    }
}
