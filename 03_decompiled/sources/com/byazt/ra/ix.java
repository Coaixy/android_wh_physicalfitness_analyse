package com.byazt.ra;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.hv.ab;
import com.byazt.hv.z;

@com.byazt.od.st(st = {0, 1, 101, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static boolean eb() {
        return DispatchAdSdkInitializerHolder.isInitSuccess();
    }

    public static ab ix() {
        return DispatchAdSdkInitializerHolder.getCsjManger();
    }

    public static String k() {
        return "7.4.2.1";
    }

    public static String l() {
        return z.eb;
    }

    public static int st() {
        return z.k;
    }

    public static void st(int i) {
        ab ix = ix();
        if (ix != null) {
            ix.st(i);
        }
    }

    public static void st(boolean z) {
        ab ix = ix();
        if (ix == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_paid", z);
        if (bundle.keySet().isEmpty()) {
            return;
        }
        ix.st(SparseArray.class, bundle);
    }
}
