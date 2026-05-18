package com.byazt.ys;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;

@com.byazt.od.st(st = {0, 1, 999, 77})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mp {
    public static String st;

    public static String ix() {
        if (TextUtils.isEmpty(st)) {
            st = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return st;
    }

    public static boolean st() {
        return com.byazt.orw.ix.ix() && com.byazt.hv.dm.iy().jz();
    }

    public static String st(String str) {
        try {
            if (!st()) {
                return str;
            }
            String q = com.byazt.cm.st.v().q();
            if (TextUtils.isEmpty(q)) {
                return str;
            }
            com.byazt.orw.ix.st("TestHelperUtils", "AnyDoorId=" + q);
            return Uri.parse(str).buildUpon().appendQueryParameter(ix(), q).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
