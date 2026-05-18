package com.byazt.qp;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.ul.eb;
import com.byazt.ul.re;

@com.byazt.od.st(st = {0, 1, 1332, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static boolean eb(eb ebVar) {
        re ix = ebVar.ix();
        return (ix == null || TextUtils.isEmpty(ix.l())) ? false : true;
    }

    private static long ix(int i, Context context, eb ebVar) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / 1048576;
        long maxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (maxMemory <= 0) {
            if (freeMemory <= 2) {
                return 1L;
            }
            return freeMemory <= 10 ? Math.min(i, 10) : Math.min((freeMemory / 2) * 10, i);
        }
        long j = ((freeMemory + maxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        return j <= 10 ? Math.min(i, 10) : Math.min(j * 10, i);
    }

    public static boolean k(eb ebVar) {
        re ix = ebVar.ix();
        return (ix == null || TextUtils.isEmpty(ix.eb())) ? false : true;
    }

    public static boolean l(eb ebVar) {
        re ix = ebVar.ix();
        return (ix == null || TextUtils.isEmpty(ix.k())) ? false : true;
    }

    public static boolean re(eb ebVar) {
        re ix = ebVar.ix();
        return (ix == null || TextUtils.isEmpty(ix.re())) ? false : true;
    }

    public static long st(int i, Context context, eb ebVar) {
        return ix(i, context, ebVar);
    }

    public static boolean st(eb ebVar) {
        re ix = ebVar.ix();
        return (ix == null || TextUtils.isEmpty(ix.st())) ? false : true;
    }

    public static boolean ix(eb ebVar) {
        re ix = ebVar.ix();
        return (ix == null || TextUtils.isEmpty(ix.ix())) ? false : true;
    }
}
