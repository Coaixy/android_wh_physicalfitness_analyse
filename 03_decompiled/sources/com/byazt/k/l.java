package com.byazt.k;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.huawei.openalliance.ad.views.PPSLabelView;

@com.byazt.od.st(st = {0, 1, 44, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static int ix = 4;
    public static String l = "";
    public static boolean st = false;

    public static boolean ix() {
        return st;
    }

    public static void l(String str, String str2) {
        if (st && str2 != null && ix <= 6) {
            ax.k(l(str), str2);
        }
    }

    public static void st(int i) {
        ix = i;
    }

    public static void ix(String str, String str2) {
        if (st && str2 != null && ix <= 5) {
            ax.ix(l(str), str2);
        }
    }

    public static void st() {
        st = true;
        st(3);
    }

    public static void l(String str, String str2, Throwable th) {
        if (st) {
            if (!(str2 == null && th == null) && ix <= 6) {
                ax.l(l(str), str2, th);
            }
        }
    }

    public static void st(String str) {
        if (st) {
            st("Logger", str);
        }
    }

    public static void ix(String str, String str2, Throwable th) {
        if (st) {
            if (!(str2 == null && th == null) && ix <= 5) {
                ax.ix(l(str), str2, th);
            }
        }
    }

    public static void st(String str, String str2) {
        if (st && str2 != null && ix <= 4) {
            ax.st(l(str), str2);
        }
    }

    private static String l(String str) {
        if (TextUtils.isEmpty(l)) {
            return str;
        }
        return st("[" + l + "]-[" + str + "]");
    }

    public static void ix(String str, Object... objArr) {
        if (st && objArr != null && ix <= 5) {
            l(str);
            st(objArr);
        }
    }

    public static void st(String str, String str2, Throwable th) {
        if (st) {
            if (!(str2 == null && th == null) && ix <= 4) {
                ax.st(l(str), str2, th);
            }
        }
    }

    public static void ix(String str) {
        if (st) {
            l("Logger", str);
        }
    }

    public static void st(String str, Object... objArr) {
        if (st && objArr != null && ix <= 4) {
            l(str);
            st(objArr);
        }
    }

    private static String st(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(obj.toString());
                } else {
                    sb.append(" null ");
                }
                sb.append(PPSLabelView.Code);
            }
            return sb.toString();
        }
        return "";
    }
}
