package com.byazt.wax;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.un.eb;
import com.byazt.wax.iy;
import com.byazt.wax.lg;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 201, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class e {
    public static final String ix;
    public static final List<com.byazt.un.eb> k;
    public static String m;
    public static boolean sl;
    public static final String st;
    public static long v;
    public Long ax;
    public final Context dm;
    public final iy eb;
    public final ReentrantLock l = new ReentrantLock();
    public final AtomicBoolean lg = new AtomicBoolean(false);
    public final g mi;
    public final boolean re;
    public Map<String, String> t;

    static {
        String str = e.class.getSimpleName() + "#";
        ix = str;
        st = str;
        k = new ArrayList();
    }

    public e(Context context) {
        this.dm = context.getApplicationContext();
        iy st2 = f.st(context);
        this.eb = st2;
        if (st2 != null) {
            this.re = st2.ix(context);
        } else {
            this.re = false;
        }
        this.mi = new g(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        int i;
        try {
            this.l.lock();
            q st2 = this.mi.st();
            long j = -1;
            boolean z = false;
            if (st2 != null) {
                m = st2.st;
                Boolean bool = st2.l;
                sl = bool != null && bool.booleanValue();
                Long l = st2.mi;
                v = l == null ? -1L : l.longValue();
                this.t = st2.st();
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Pair<String, Boolean> st3 = st(this.dm);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            q qVar = null;
            String str = null;
            if (st3.first != null) {
                if (st2 != null) {
                    str = st2.ix;
                    i = st2.re.intValue() + 1;
                } else {
                    i = -1;
                }
                if (TextUtils.isEmpty(str)) {
                    str = UUID.randomUUID().toString();
                }
                String str2 = str;
                if (i <= 0) {
                    i = 1;
                }
                q qVar2 = new q((String) st3.first, str2, (Boolean) st3.second, Long.valueOf(elapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i), this.ax);
                this.mi.st(qVar2);
                qVar = qVar2;
            }
            if (qVar != null) {
                m = qVar.st;
                Boolean bool2 = qVar.l;
                if (bool2 != null && bool2.booleanValue()) {
                    z = true;
                }
                sl = z;
                Long l2 = qVar.mi;
                if (l2 != null) {
                    j = l2.longValue();
                }
                v = j;
                this.t = qVar.st();
            }
            this.l.unlock();
            st(new eb.st(m, sl, v), l());
        } catch (Throwable th) {
            this.l.unlock();
            st(new eb.st(m, sl, v), l());
            throw th;
        }
    }

    private static Object[] l() {
        Object[] array;
        List<com.byazt.un.eb> list = k;
        synchronized (list) {
            try {
                array = list.size() > 0 ? list.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    public void ix() {
        if (this.lg.compareAndSet(false, true)) {
            st(new Runnable() { // from class: com.byazt.wax.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.k();
                }
            });
        }
    }

    @Nullable
    @WorkerThread
    public Map<String, String> st(long j) {
        if (!this.re) {
            return null;
        }
        if (!com.byazt.un.st.ix) {
            q st2 = this.mi.st();
            if (st2 != null) {
                return st2.st();
            }
            return null;
        }
        ix();
        if (this.t == null) {
            SystemClock.elapsedRealtime();
            try {
                if (this.l.tryLock(j, TimeUnit.MILLISECONDS)) {
                    this.l.unlock();
                }
            } catch (InterruptedException e) {
                com.byazt.oeb.m.st(e);
            }
        }
        return this.t;
    }

    @AnyThread
    public static void st(@Nullable com.byazt.un.eb ebVar) {
        List<com.byazt.un.eb> list = k;
        synchronized (list) {
            list.add(ebVar);
        }
        String str = m;
        if (str != null) {
            st(new eb.st(str, sl, v), new Object[]{ebVar});
        }
    }

    public iy st() {
        return this.eb;
    }

    private static void st(@Nullable eb.st stVar, Object[] objArr) {
        if (stVar == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((com.byazt.un.eb) obj).st(stVar);
        }
    }

    public static void st(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            com.byazt.oeb.m.st(e);
        }
    }

    public static <K, V> void st(Map<K, V> map, K k2, V v2) {
        if (k2 == null || v2 == null) {
            return;
        }
        map.put(k2, v2);
    }

    @NonNull
    @WorkerThread
    private Pair<String, Boolean> st(Context context) {
        String str;
        Boolean bool;
        iy.st l;
        iy iyVar = this.eb;
        if (iyVar == null || (l = iyVar.l(context)) == null) {
            str = null;
            bool = null;
        } else {
            str = l.ix;
            bool = Boolean.valueOf(l.l);
            if (l instanceof lg.st) {
                this.ax = Long.valueOf(((lg.st) l).st);
            }
        }
        return new Pair<>(str, bool);
    }

    private static void st(Runnable runnable) {
        dm.st(st + "-query", runnable);
    }
}
