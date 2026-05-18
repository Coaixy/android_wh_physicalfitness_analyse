package com.byazt.bw;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ul.eb;
import com.byazt.ul.k;

@com.byazt.od.st(st = {0, 1, 1227, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    private static String ix(String str) {
        k k;
        eb l = l(str);
        if (l == null || (k = l.k()) == null) {
            return null;
        }
        return k.ix();
    }

    public static void k(String str, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(null, str, ebVar.eb(), 100);
    }

    private static eb l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.byazt.go.st.k(str);
    }

    private static boolean st(String str) {
        k k;
        eb l = l(str);
        if (l == null || (k = l.k()) == null) {
            return false;
        }
        return k.st();
    }

    public static void l(String str, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(null, str, ebVar.eb(), 6);
    }

    public static void ix(String str, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(null, str, ebVar.eb(), 5);
    }

    public static void l(String str, String str2, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(str, str2, ebVar.eb(), 6);
    }

    public static void st(String str, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(null, str, ebVar.eb(), 4);
    }

    public static void ix(String str, String str2, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(str, str2, ebVar.eb(), 5);
    }

    public static void st(String str, String str2, eb ebVar) {
        if (ebVar == null) {
            return;
        }
        st(str, str2, ebVar.eb(), 4);
    }

    public static void st(String str, String str2, String str3) {
        st(str, str2, str3, 4);
    }

    private static void st(String str, String str2, String str3, int i) {
        try {
            if (st(str3) || i == 100) {
                String ix = ix(str3);
                if (ix == null) {
                    ix = "";
                }
                String str4 = ix + "log";
                if (!TextUtils.isEmpty(str)) {
                    str4 = str4 + str;
                }
                if (i == 4) {
                    ax.st(str4, str2);
                    return;
                }
                if (i == 5) {
                    ax.ix(str4, str2);
                } else if (i == 6 || i == 100) {
                    ax.k(str4, str2);
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
