package com.byazt.ip;

import com.byazt.hd.ax;
import com.huawei.openalliance.ad.views.PPSLabelView;

@com.byazt.od.st(st = {0, 1, 1115, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static int ix = 4;
    public static boolean st = false;

    public static void eb(String str, String str2) {
        if (st && str2 != null && ix <= 6) {
            ax.k(str, str2);
        }
    }

    public static void ix(String str, String str2) {
    }

    public static void k(String str, String str2) {
        if (st && str2 != null && ix <= 5) {
            ax.ix(str, str2);
        }
    }

    public static void l(String str, String str2) {
        if (st && str2 != null && ix <= 4) {
            ax.st(str, str2);
        }
    }

    public static void st(String str, String str2) {
    }

    public static void ix(String str, String str2, Throwable th) {
    }

    public static void st(String str, String str2, Throwable th) {
    }

    public static void ix(String str, Object... objArr) {
        if (st && objArr != null && ix <= 5) {
            st(objArr);
        }
    }

    public static void st(int i) {
        ix = i;
    }

    public static void eb(String str, String str2, Throwable th) {
        if (st) {
            if (!(str2 == null && th == null) && ix <= 6) {
                ax.l(str, str2, th);
            }
        }
    }

    public static void k(String str, String str2, Throwable th) {
        if (st) {
            if (!(str2 == null && th == null) && ix <= 5) {
                ax.ix(str, str2, th);
            }
        }
    }

    public static void l(String str, String str2, Throwable th) {
        if (st) {
            if (!(str2 == null && th == null) && ix <= 4) {
                ax.st(str, str2, th);
            }
        }
    }

    public static void st() {
        st = true;
        st(3);
    }

    public static void ix(String str) {
        if (st) {
            eb("TTLogger", str);
        }
    }

    public static void st(String str, Object... objArr) {
        if (st && objArr != null && ix <= 3) {
            st(objArr);
        }
    }

    public static void st(String str) {
        if (st) {
            l("TTLogger", str);
        }
    }

    public static void st(Throwable th) {
        k("TTLogger", "", th);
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
