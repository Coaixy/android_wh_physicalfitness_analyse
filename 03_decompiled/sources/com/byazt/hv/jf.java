package com.byazt.hv;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.util.SparseArray;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jf {
    public static volatile com.byazt.kl.v ix;
    public static volatile Context k;
    public static final AtomicBoolean l = new AtomicBoolean(false);
    public static volatile x<com.byazt.zc.st> st;

    @com.byazt.od.st(st = {0, 1, 26, 221})
    public static class st {

        @SuppressLint({"StaticFieldLeak"})
        public static volatile Application st;

        static {
            try {
                Object ix = ix();
                st = (Application) ix.getClass().getMethod("getApplication", null).invoke(ix, null);
                com.byazt.hd.ax.ix("MyApplication", "application get success");
            } catch (Throwable th) {
                com.byazt.hd.ax.ix("MyApplication", "application get failed", th);
            }
        }

        private static Object ix() {
            try {
                Method method = Class.forName(Val.AT).getMethod(Val.CAT, null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.byazt.hd.ax.ix("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }

        public static Application st() {
            return st;
        }
    }

    public static Context getContext() {
        if (k == null) {
            k = st.st();
        }
        return k;
    }

    public static com.byazt.kl.v ix() {
        if (ix == null) {
            synchronized (com.byazt.kl.v.class) {
                try {
                    if (ix == null) {
                        ix = new com.byazt.kl.v();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public static synchronized void st(Context context) {
        synchronized (jf.class) {
            if (k == null && context != null) {
                k = context.getApplicationContext();
            }
        }
    }

    public static x<com.byazt.zc.st> st() {
        if (st == null) {
            synchronized (jf.class) {
                try {
                    if (st == null) {
                        st = new c(getContext());
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public static Function<SparseArray<Object>, Object> st(int i) {
        return y.st().st(i);
    }
}
