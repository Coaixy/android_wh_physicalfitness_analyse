package com.byazt.cm;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static volatile com.byazt.og.l ix;
    public static volatile com.byazt.gfm.st<com.byazt.vmi.st> l;

    @SuppressLint({"StaticFieldLeak"})
    public static volatile Context st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 29})
    public static class st {

        @SuppressLint({"StaticFieldLeak"})
        public static volatile Application st;

        static {
            try {
                Object ix = ix();
                st = (Application) ix.getClass().getMethod("getApplication", null).invoke(ix, null);
                com.byazt.orw.ix.k("MyApplication", "application get success");
            } catch (Throwable th) {
                com.byazt.orw.ix.ix("MyApplication", "application get failed", th);
            }
        }

        private static Object ix() {
            try {
                Method method = Class.forName(Val.AT).getMethod(Val.CAT, null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.byazt.orw.ix.ix("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }

        public static Application st() {
            return st;
        }
    }

    public static Context getContext() {
        if (st == null) {
            st(null);
        }
        return st;
    }

    public static com.byazt.og.l ix() {
        if (ix == null) {
            synchronized (com.byazt.og.l.class) {
                try {
                    if (ix == null) {
                        ix = new com.byazt.og.l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public static com.byazt.gfm.st<com.byazt.vmi.st> st() {
        if (l == null) {
            synchronized (ix.class) {
                try {
                    if (l == null) {
                        l = new com.byazt.gfm.ix();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public static synchronized void st(Context context) {
        synchronized (ix.class) {
            if (st == null) {
                synchronized (ix.class) {
                    if (st.st() != null) {
                        try {
                            Application st2 = st.st();
                            st = st2;
                            if (st2 != null) {
                                return;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (context != null) {
                        st = context.getApplicationContext();
                    }
                }
            }
        }
    }
}
