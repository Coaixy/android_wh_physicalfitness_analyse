package com.byazt.hd;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 874, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ax {
    public static int ix = 4;
    public static String k = "";
    public static com.byazt.rh.st l = null;
    public static boolean st = false;

    public static void ix() {
        st = true;
        st(3);
    }

    public static void k(String str, String str2) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.l(k(str), str2);
        }
        if (st && str2 != null && ix <= 6) {
            Log.e(k(str), str2);
        }
    }

    public static boolean l() {
        return st;
    }

    public static void st(com.byazt.rh.st stVar) {
        l = stVar;
    }

    public static void l(String str, String str2) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.st(k(str), str2);
        }
        if (str2 == null) {
            return;
        }
        if (str == null) {
            str = "Logger";
        }
        k(str);
    }

    public static void st(int i) {
        ix = i;
    }

    public static void ix(String str) {
        if (st) {
            ix("Logger", str);
        }
    }

    public static boolean st() {
        return ix <= 3;
    }

    public static void st(String str) {
        if (st) {
            st("Logger", str);
        }
    }

    public static void ix(String str, String str2) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.ix(k(str), str2);
        }
        if (st && str2 != null && ix <= 5) {
            k(str);
        }
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(k)) {
            return str;
        }
        return st("[" + k + "]-[" + str + "]");
    }

    public static void l(String str) {
        if (st) {
            k("Logger", str);
        }
    }

    public static void st(String str, String str2) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.st(k(str), str2);
        }
        if (st && str2 != null && ix <= 4) {
            k(str);
        }
    }

    public static void l(String str, String str2, Throwable th) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.ix(k(str), str2, th);
        }
        if (st) {
            if (!(str2 == null && th == null) && ix <= 6) {
                Log.e(k(str), str2, th);
            }
        }
    }

    public static void ix(String str, String str2, Throwable th) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.st(k(str), str2, th);
        }
        if (st) {
            if (!(str2 == null && th == null) && ix <= 5) {
                k(str);
            }
        }
    }

    public static void st(String str, String str2, Throwable th) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.st(k(str), str2 + Log.getStackTraceString(th));
        }
        if (st) {
            if (!(str2 == null && th == null) && ix <= 4) {
                k(str);
            }
        }
    }

    public static void l(String str, Object... objArr) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.l(k(str), st(objArr));
        }
        if (st && objArr != null && ix <= 6) {
            Log.e(k(str), st(objArr));
        }
    }

    public static void ix(String str, Object... objArr) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.ix(k(str), st(objArr));
        }
        if (st && objArr != null && ix <= 5) {
            k(str);
            st(objArr);
        }
    }

    public static void st(String str, Object... objArr) {
        com.byazt.rh.st stVar = l;
        if (stVar != null) {
            stVar.st(k(str), st(objArr));
        }
        if (st && objArr != null && ix <= 4) {
            k(str);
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

    public static void st(Throwable th) {
        ix(k, "", th);
    }

    public static void st(int i, String str, String str2) {
        st(str, str2);
    }
}
