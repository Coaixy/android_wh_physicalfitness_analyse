package com.opos.cmn.biz.web.c.a.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.byazt.wmm.AdBaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static int a() {
        return 201;
    }

    public static String a(Context context) {
        String str = "";
        if (context == null) {
            return "";
        }
        try {
            if (!com.opos.cmn.an.h.c.a.d(context)) {
                return "nonet";
            }
            str = com.opos.cmn.an.h.c.a.h(context);
            return str;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("JSUtils", str, e);
            return str;
        }
    }

    public static boolean a(Context context, String str) {
        if (context != null) {
            try {
                if (com.opos.cmn.an.d.a.a(str)) {
                    return false;
                }
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.addCategory("android.intent.category.DEFAULT");
                intent.addFlags(268435456);
                intent.setDataAndType(Uri.parse(str), AdBaseConstants.MIME_APK);
                context.startActivity(intent);
                return true;
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("JSUtils", "", e);
                return false;
            }
        }
        return false;
    }
}
