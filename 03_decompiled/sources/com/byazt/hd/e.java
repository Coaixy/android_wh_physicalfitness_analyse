package com.byazt.hd;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.tianmu.http.constant.HttpConstant;

@com.byazt.od.st(st = {0, 1, 874, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {
    public static boolean eb(Context context) {
        return l(context) == 5;
    }

    public static int ix(Context context) {
        int l = l(context);
        if (l == 1) {
            return 0;
        }
        if (l == 4) {
            return 1;
        }
        if (l == 5) {
            return 4;
        }
        if (l != 6) {
            return l;
        }
        return 6;
    }

    public static boolean k(Context context) {
        return l(context) == 4;
    }

    public static int l(Context context) {
        return gi.st(context, 60000L);
    }

    public static String mi(Context context) {
        int l = l(context);
        return l != 2 ? l != 3 ? l != 4 ? l != 5 ? l != 6 ? "mobile" : NetworkUtil.NETWORK_CLASS_5G : NetworkUtil.NETWORK_CLASS_4G : NetworkUtil.NETWORK_TYPE_WIFI : NetworkUtil.NETWORK_CLASS_3G : NetworkUtil.NETWORK_CLASS_2G;
    }

    public static boolean re(Context context) {
        return l(context) == 6;
    }

    public static void st(iy iyVar) {
        gi.st(iyVar);
    }

    public static boolean st(Context context) {
        return l(context) != 0;
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith(HttpConstant.HTTPS);
    }
}
