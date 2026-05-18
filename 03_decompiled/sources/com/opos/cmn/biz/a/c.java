package com.opos.cmn.biz.a;

import android.content.Context;
import com.byazt.pw.BaseConstants;
import com.cdo.oaps.ad.af;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7292a = "com." + com.opos.cmn.an.b.a.c + ".market";
    private static final String b = "com." + com.opos.cmn.an.b.a.f7205a + ".market";
    private static final String c = "com." + com.opos.cmn.an.b.a.d + ".browser";

    public static String a(Context context) {
        if (com.opos.cmn.an.h.d.a.d(context, af.e)) {
            return af.e;
        }
        String str = f7292a;
        if (com.opos.cmn.an.h.d.a.d(context, str)) {
            return str;
        }
        String str2 = b;
        return com.opos.cmn.an.h.d.a.d(context, str2) ? str2 : "";
    }

    public static String b(Context context) {
        if (com.opos.cmn.an.h.d.a.d(context, BaseConstants.KLLK_PROMOTION_HEYTAP_PKG_INFO)) {
            return BaseConstants.KLLK_PROMOTION_HEYTAP_PKG_INFO;
        }
        String str = c;
        return com.opos.cmn.an.h.d.a.d(context, str) ? str : com.opos.cmn.an.h.d.a.d(context, "com.nearme.browser") ? "com.nearme.browser" : com.opos.cmn.an.h.d.a.d(context, BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO) ? BaseConstants.KLLK_PROMOTION_NORMAL_PKG_INFO : "";
    }
}
