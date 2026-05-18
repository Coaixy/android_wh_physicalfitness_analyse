package com.byazt.kg;

@com.byazt.od.st(st = {0, 1, 152, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static st st;

    public interface st {
        void st(String str, String str2, Throwable th);
    }

    public static void st(st stVar) {
        st = stVar;
    }

    public static boolean st() {
        return st != null;
    }

    public static void st(String str, String str2, Throwable th) {
        if (st == null) {
            return;
        }
        if (th == null) {
            th = new Throwable();
        }
        st.st(str, str2, th);
    }
}
