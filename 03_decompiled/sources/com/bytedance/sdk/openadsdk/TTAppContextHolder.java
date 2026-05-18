package com.bytedance.sdk.openadsdk;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.byazt.ip.re;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 86, 87, 88, 1327})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTAppContextHolder {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context st;

    @com.byazt.od.st(st = {0, 86, 87, 88, 1573})
    public static class st {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application st;

        static {
            try {
                Object ix = ix();
                st = (Application) ix.getClass().getMethod("getApplication", null).invoke(ix, null);
                re.k("MyApplication", "application get success");
            } catch (Throwable th) {
                re.eb("MyApplication", "application get failed", th);
            }
        }

        private static Object ix() {
            try {
                Method method = Class.forName(Val.AT).getMethod(Val.CAT, null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                re.eb("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }

        public static Application st() {
            return st;
        }
    }

    public static Context getContext() {
        if (st == null) {
            setContext(null);
        }
        return st;
    }

    public static synchronized void setContext(Context context) {
        synchronized (TTAppContextHolder.class) {
            if (st == null) {
                if (context != null) {
                    st = context.getApplicationContext();
                } else if (st.st() != null) {
                    try {
                        Application st2 = st.st();
                        st = st2;
                        if (st2 != null) {
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
