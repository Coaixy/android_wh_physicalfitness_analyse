package com.byazt.ae;

import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 464, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static ix ix = C0101st.st();
    public static int st = 6;

    @com.byazt.od.st(st = {0, 1, 464, 100})
    public static abstract class ix {
        public void ix(String str, String str2) {
        }

        public void l(String str, String str2) {
        }

        public void st(String str, String str2) {
        }

        public void st(String str, String str2, Throwable th) {
        }

        public boolean st(int i) {
            return st.st() <= i;
        }
    }

    @com.byazt.od.st(st = {0, 1, 464, 230})
    /* renamed from: com.byazt.ae.st$st, reason: collision with other inner class name */
    public static final class C0101st extends ix {

        @com.byazt.od.st(st = {0, 1, 464, 1270})
        /* renamed from: com.byazt.ae.st$st$st, reason: collision with other inner class name */
        public static class C0102st {
            public static final C0101st st = new C0101st();
        }

        public static C0101st st() {
            return C0102st.st;
        }

        @Override // com.byazt.ae.st.ix
        public void ix(String str, String str2) {
            ax.k(str, str2);
        }

        @Override // com.byazt.ae.st.ix
        public void l(String str, String str2) {
            ax.ix(str, str2);
        }

        private C0101st() {
        }

        @Override // com.byazt.ae.st.ix
        public void st(String str, String str2) {
            ax.st(str, str2);
        }

        @Override // com.byazt.ae.st.ix
        public void st(String str, String str2, Throwable th) {
            ax.l(str, str2, th);
        }
    }

    public static boolean ix() {
        return st <= 3;
    }

    public static void k(String str, String str2) {
        if (str2 != null && ix.st(6)) {
            ix.ix(str, str2);
        }
    }

    public static void l(String str, String str2) {
        if (str2 != null && ix.st(5)) {
            ix.l(str, str2);
        }
    }

    public static int st() {
        return st;
    }

    public static void ix(String str, String str2) {
        if (str2 != null && ix.st(4)) {
            ix.st(str, str2);
        }
    }

    public static void st(String str) {
        st("Logger", str);
    }

    public static void st(String str, String str2) {
        if (str2 == null) {
            return;
        }
        ix.st(3);
    }

    public static void ix(String str) {
        k("Logger", str);
    }

    public static void st(String str, String str2, Throwable th) {
        if (!(str2 == null && th == null) && ix.st(6)) {
            ix.st(str, str2, th);
        }
    }
}
