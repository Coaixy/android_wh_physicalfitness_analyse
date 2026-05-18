package com.byazt.t;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.hd.ax;
import com.byazt.v.l;
import java.util.Set;

@com.byazt.od.st(st = {0, 1, 71, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static volatile boolean dm = false;
    public static volatile com.byazt.v.l ix = null;
    public static volatile Integer k = null;
    public static volatile int l = 3;
    public static volatile com.byazt.f.l m;
    public static volatile boolean re;
    public static volatile com.byazt.v.ix st;

    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context v;
    public static final boolean eb = ax.l();
    public static volatile boolean mi = true;
    public static volatile int lg = 0;

    public static Context getContext() {
        return v;
    }

    public static com.byazt.v.ix ix() {
        return st;
    }

    public static void st(boolean z) {
        dm = z;
    }

    public static void st(int i) {
        lg = i;
    }

    public static void st(com.byazt.v.l lVar, Context context) {
        if (lVar != null && context != null) {
            v = context.getApplicationContext();
            if (ix != null) {
                return;
            }
            com.byazt.v.ix ixVar = st;
            if (ixVar != null && ixVar.st.getAbsolutePath().equals(lVar.st.getAbsolutePath())) {
                throw new IllegalArgumentException("DiskLruCache and DiskCache can't use the same dir");
            }
            ix = lVar;
            m = com.byazt.f.l.st(context);
            ix.st(new l.st() { // from class: com.byazt.t.k.1
                @Override // com.byazt.v.l.st
                public void st(String str) {
                    if (k.eb) {
                        ax.st("TAG_PROXY_DiskLruCache", "new cache created: ".concat(String.valueOf(str)));
                    }
                }

                @Override // com.byazt.v.l.st
                public void st(Set<String> set) {
                    k.m.st(set, 0);
                    if (k.eb) {
                        ax.st("TAG_PROXY_DiskLruCache", "cache file removed, ".concat(String.valueOf(set)));
                    }
                }
            });
            l st2 = l.st();
            st2.st(lVar);
            st2.st(m);
            return;
        }
        throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
    }

    public static com.byazt.v.l st() {
        return ix;
    }
}
