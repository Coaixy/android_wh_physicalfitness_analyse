package com.byazt.fa;

@com.byazt.od.st(st = {0, 1, 1205, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public ix ix;
    public st st;

    public interface ix {
        void st(String str, String str2);
    }

    @com.byazt.od.st(st = {0, 1, 1205, 117})
    /* renamed from: com.byazt.fa.l$l, reason: collision with other inner class name */
    public static class C0150l {
        public static final l st = new l();
    }

    public enum st {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public static void ix(String str, String str2) {
        if (C0150l.st.st.compareTo(st.DEBUG) <= 0) {
            l unused = C0150l.st;
        }
    }

    public static void st(st stVar) {
        synchronized (l.class) {
            C0150l.st.st = stVar;
        }
    }

    private l() {
        this.st = st.OFF;
        this.ix = new com.byazt.fa.ix();
    }

    public static void st(String str, String str2) {
        if (C0150l.st.st.compareTo(st.ERROR) <= 0) {
            C0150l.st.ix.st(str, str2);
        }
    }
}
