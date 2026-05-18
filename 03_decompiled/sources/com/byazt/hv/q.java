package com.byazt.hv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.yfanads.android.qapp.Val;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 26, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q {
    public static volatile Handler re = null;
    public static volatile boolean st = false;
    public static AtomicBoolean ix = new AtomicBoolean(false);
    public static AtomicBoolean l = new AtomicBoolean(false);
    public static AtomicBoolean k = new AtomicBoolean(false);
    public static final long eb = SystemClock.elapsedRealtime();

    @com.byazt.od.st(st = {0, 1, 26, 1241})
    public static final class st implements com.byazt.mr.i {
        private st() {
        }

        @Override // com.byazt.mr.i
        public void clearMemoryCache(double d) {
            com.byazt.va.ix.ix().clearMemoryCache(d);
        }

        @Override // com.byazt.mr.i
        public com.byazt.mr.ax from(String str) {
            return com.byazt.va.ix.ix().from(str);
        }

        @Override // com.byazt.mr.i
        public InputStream getCacheStream(String str, String str2) {
            return com.byazt.va.ix.ix().getCacheStream(str, str2);
        }
    }

    private static void dm() {
        com.byazt.eb.k.st().k(UUID.randomUUID().toString());
    }

    public static void eb() {
        com.byazt.cb.st.st().st(new com.byazt.cb.ix() { // from class: com.byazt.hv.q.3
            @Override // com.byazt.cb.ix
            public int delete(String str, String str2, String[] strArr) {
                return com.byazt.ma.st.delete(jf.getContext(), str, str2, strArr);
            }

            @Override // com.byazt.cb.ix
            public void insert(String str, ContentValues contentValues) {
                com.byazt.ma.st.insert(jf.getContext(), str, contentValues);
            }

            @Override // com.byazt.cb.ix
            public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return com.byazt.ma.st.query(jf.getContext(), str, strArr, str2, strArr2, str3, str4, str5);
            }

            @Override // com.byazt.cb.ix
            public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.byazt.ma.st.update(jf.getContext(), str, contentValues, str2, strArr);
            }
        });
        com.byazt.cb.st.st().st(new com.byazt.cb.k() { // from class: com.byazt.hv.q.4
            @Override // com.byazt.cb.k
            public void st(final int i) {
                com.byazt.vl.ax.st().eb(new com.byazt.lvb.st() { // from class: com.byazt.hv.q.4.1
                    @Override // com.byazt.lvb.st
                    public com.byazt.ir.st st() throws Exception {
                        return com.byazt.ir.ix.ix().ix(i).mi(mi.st(i));
                    }
                });
            }
        });
        com.byazt.cb.st.st().st(new st());
        com.byazt.cb.st.st().st(new com.byazt.cb.eb() { // from class: com.byazt.hv.q.5
            @Override // com.byazt.cb.eb
            public void delete(String str, String str2) {
                com.byazt.eb.ix.st().st(str, str2);
            }

            @Override // com.byazt.cb.eb
            public void update(String str, com.byazt.oq.l lVar) {
                com.byazt.eb.ix.st().st(str, lVar);
            }
        });
    }

    public static void ix() {
        jf.ix().st(1);
        if (!k.get()) {
            st();
        }
        Context context = jf.getContext();
        if (context == null) {
            return;
        }
        try {
            com.byazt.xn.eb.st().ix().st(context, com.byazt.zq.ix.l());
        } catch (Exception unused) {
        }
    }

    public static void k() {
        com.byazt.cb.st.st().st(new com.byazt.cb.l() { // from class: com.byazt.hv.q.2
            @Override // com.byazt.cb.l
            public ExecutorService ax() {
                return null;
            }

            @Override // com.byazt.cb.l
            public int dm() {
                return jf.ix().rr();
            }

            @Override // com.byazt.cb.l
            public com.byazt.rf.l eb() {
                return com.byazt.xn.eb.st().ix().l();
            }

            @Override // com.byazt.cb.l
            public int ek() {
                return tp.k(jf.getContext());
            }

            @Override // com.byazt.cb.l
            public Context getContext() {
                return jf.getContext();
            }

            @Override // com.byazt.cb.l
            public Handler ix() {
                return q.re();
            }

            @Override // com.byazt.cb.l
            public com.byazt.rf.ix k() {
                return com.byazt.xn.eb.st().ix().k();
            }

            @Override // com.byazt.cb.l
            public com.byazt.oq.st l() {
                return jf.st().st(1);
            }

            @Override // com.byazt.cb.l
            public int lg() {
                return jf.ix().kr();
            }

            @Override // com.byazt.cb.l
            public int m() {
                return dm.iy().ja();
            }

            @Override // com.byazt.cb.l
            public int mi() {
                return 0;
            }

            @Override // com.byazt.cb.l
            public String re() {
                return dm.iy().i();
            }

            @Override // com.byazt.cb.l
            public boolean sl() {
                return com.byazt.zq.ix.l();
            }

            @Override // com.byazt.cb.l
            public int st() {
                if (jf.ix() == null) {
                    return 0;
                }
                return jf.ix().jm();
            }

            @Override // com.byazt.cb.l
            public ExecutorService t() {
                return null;
            }

            @Override // com.byazt.cb.l
            public int v() {
                return jf.ix().jr();
            }
        });
    }

    public static void l() {
        com.byazt.yk.l st2 = ix.st();
        long j = st2.get("sdk_first_init_timestamp", 0L);
        if (j == 0) {
            j = System.currentTimeMillis();
            st2.put("sdk_first_init_timestamp", j);
        }
        long currentTimeMillis = System.currentTimeMillis();
        String ix2 = uh.ix(j, currentTimeMillis);
        long j2 = st2.get("sdk_init_timestamp", 0L);
        StringBuilder sb = new StringBuilder();
        sb.append(j2 != 0 ? (currentTimeMillis - j2) / 1000 : 0L);
        com.byazt.vl.ax.st().st(ix2, sb.toString());
        st2.put("sdk_init_timestamp", System.currentTimeMillis());
    }

    private static void mi() {
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
            Class<?> cls = Class.forName(Val.AT);
            Method declaredMethod = cls.getDeclaredMethod(Val.CAT, null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(invoke, true);
        } catch (Throwable unused) {
        }
    }

    public static Handler re() {
        if (re == null) {
            synchronized (q.class) {
                try {
                    if (re == null) {
                        re = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return re;
    }

    public static void st() {
        Context context;
        if (k.get() || !jf.ix().b() || (context = jf.getContext()) == null) {
            return;
        }
        try {
            com.byazt.xn.eb.st().ix().st(context, true, (com.byazt.jt.ix) new com.byazt.xn.k(context));
        } catch (Exception unused) {
        }
        k.set(true);
    }

    public static void st(Context context) {
        ix.set(true);
        l.set(true);
        mi();
        tp.st(context);
        dm();
        String l2 = f.l();
        com.byazt.hd.ax.st("appLogID", l2);
        if (!TextUtils.isEmpty(l2)) {
            com.byazt.vl.ix.st(l2);
        }
        if (com.byazt.mw.st.st() != null) {
            com.byazt.mw.st.st().st(l2);
        }
        com.byazt.to.ix.st();
        new com.byazt.kb.ix(256).st(new Runnable() { // from class: com.byazt.hv.q.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.zy.ix.ix();
            }
        });
    }
}
