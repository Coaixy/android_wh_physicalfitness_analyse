package com.byazt.ku;

import android.annotation.SuppressLint;
import android.content.Context;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 158, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class dm {
    public static volatile ConcurrentHashMap<Integer, String> dm = null;

    @SuppressLint({"StaticFieldLeak"})
    public static com.byazt.j.st eb = null;
    public static long ix = 0;
    public static boolean k = false;
    public static String l = "default";
    public static volatile int m;
    public static Context st;
    public static volatile String v;
    public static com.byazt.j.ix re = new com.byazt.j.ix();
    public static ix mi = new ix();
    public static com.byazt.j.dm lg = null;

    public static boolean dm() {
        return k;
    }

    public static com.byazt.j.ix eb() {
        return re;
    }

    public static ix ix() {
        return mi;
    }

    public static Context k() {
        return st;
    }

    public static com.byazt.j.dm l() {
        if (lg == null) {
            synchronized (dm.class) {
                lg = new com.byazt.j.dm(st);
            }
        }
        return lg;
    }

    public static ConcurrentHashMap<Integer, String> lg() {
        return dm;
    }

    public static int m() {
        return m;
    }

    public static String mi() {
        return l;
    }

    public static long re() {
        return ix;
    }

    public static com.byazt.j.st st() {
        return eb;
    }

    public static String v() {
        return v;
    }

    public static void st(Context context, eb ebVar) {
        ix = System.currentTimeMillis();
        st = context;
        eb = new com.byazt.j.st(context, ebVar);
    }
}
