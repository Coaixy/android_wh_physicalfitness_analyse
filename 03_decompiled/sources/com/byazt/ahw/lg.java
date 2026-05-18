package com.byazt.ahw;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import com.byazt.hd.ax;
import com.byazt.hrl.mi;
import com.byazt.hrl.re;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

@com.byazt.od.st(st = {0, 1, 959, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class lg<R extends com.byazt.hrl.re, W extends com.byazt.hrl.mi> {
    public static final Rect ax = new Rect();
    public static final String mi = "lg";
    public final com.byazt.bos.ix dm;
    public final Set<Bitmap> e;
    public ByteBuffer eb;
    public final Runnable ek;
    public W f;
    public boolean g;
    public final Object iy;
    public volatile ix jf;
    public Map<Bitmap, Canvas> k;
    public int l;
    public final Handler lg;
    public int m;
    public R q;
    public volatile Rect re;
    public final Set<st> sl;
    public final AtomicBoolean t;
    public List<dm<R, W>> st = new ArrayList();
    public int ix = -1;
    public Integer v = null;

    public enum ix {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public interface st {
        void ix();

        void ix(ByteBuffer byteBuffer);

        void st();
    }

    public lg(com.byazt.bos.ix ixVar, st stVar) {
        HashSet hashSet = new HashSet();
        this.sl = hashSet;
        this.t = new AtomicBoolean(true);
        this.ek = new Runnable() { // from class: com.byazt.ahw.lg.1
            @Override // java.lang.Runnable
            public void run() {
                if (lg.this.t.get()) {
                    return;
                }
                if (!lg.this.iy()) {
                    lg.this.lg();
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                lg.this.lg.postDelayed(this, Math.max(0L, lg.this.f() - (System.currentTimeMillis() - currentTimeMillis)));
                Iterator it = lg.this.sl.iterator();
                while (it.hasNext()) {
                    ((st) it.next()).ix(lg.this.eb);
                }
            }
        };
        this.l = 1;
        this.e = new HashSet();
        this.iy = new Object();
        this.k = new WeakHashMap();
        this.f = k();
        this.q = null;
        this.g = false;
        this.jf = ix.IDLE;
        this.dm = ixVar;
        if (stVar != null) {
            hashSet.add(stVar);
        }
        this.lg = com.byazt.uf.st.st().ix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void ax() {
        this.lg.removeCallbacks(this.ek);
        this.st.clear();
        synchronized (this.iy) {
            try {
                for (Bitmap bitmap : this.e) {
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.eb != null) {
            this.eb = null;
        }
        this.k.clear();
        try {
            if (this.q != null) {
                this.q = null;
            }
        } catch (IOException e) {
            ax.st(e);
        }
        l();
        this.jf = ix.IDLE;
        Iterator<st> it = this.sl.iterator();
        while (it.hasNext()) {
            it.next().ix();
        }
    }

    private int e() {
        Integer num = this.v;
        return num != null ? num.intValue() : ix();
    }

    private String ek() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public long f() {
        int i = this.ix + 1;
        this.ix = i;
        if (i >= mi()) {
            this.ix = 0;
            this.m++;
        }
        dm<R, W> st2 = st(this.ix);
        if (st2 == null) {
            return 0L;
        }
        st(st2);
        return st2.sl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean iy() {
        if (!m() || this.st.size() == 0) {
            return false;
        }
        if (e() <= 0 || this.m < e() - 1) {
            return true;
        }
        if (this.m == e() - 1 && this.ix < mi() - 1) {
            return true;
        }
        this.g = true;
        return false;
    }

    public abstract int ix();

    public abstract Rect ix(R r) throws IOException;

    public abstract W k();

    public abstract R l(com.byazt.hrl.re reVar);

    public abstract void l();

    public boolean m() {
        return this.jf == ix.RUNNING || this.jf == ix.INITIALIZING;
    }

    public int sl() {
        return this.l;
    }

    public abstract void st(dm<R, W> dmVar);

    public void v() {
        this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.8
            @Override // java.lang.Runnable
            public void run() {
                lg.this.m = 0;
                lg lgVar = lg.this;
                lgVar.ix = -1;
                lgVar.g = false;
            }
        });
    }

    public void dm() {
        if (this.re == ax) {
            return;
        }
        if (this.jf != ix.RUNNING) {
            ix ixVar = this.jf;
            ix ixVar2 = ix.INITIALIZING;
            if (ixVar != ixVar2) {
                if (this.jf == ix.FINISHING) {
                    ax.k(mi, ek() + " Processing,wait for finish at " + this.jf);
                }
                this.jf = ixVar2;
                if (Looper.myLooper() == this.lg.getLooper()) {
                    st();
                    return;
                } else {
                    this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.6
                        @Override // java.lang.Runnable
                        public void run() {
                            lg.this.st();
                        }
                    });
                    return;
                }
            }
        }
        ax.st(mi, ek() + " Already started");
    }

    public void eb() {
        this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.4
            @Override // java.lang.Runnable
            public void run() {
                if (lg.this.sl.size() == 0) {
                    lg.this.lg();
                }
            }
        });
    }

    public void ix(final st stVar) {
        this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.3
            @Override // java.lang.Runnable
            public void run() {
                lg.this.sl.remove(stVar);
            }
        });
    }

    public int l(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int min = Math.min(re().width() / i, re().height() / i2);
            while (true) {
                int i4 = i3 * 2;
                if (i4 > min) {
                    break;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    public void lg() {
        if (this.re == ax) {
            return;
        }
        ix ixVar = this.jf;
        ix ixVar2 = ix.FINISHING;
        if (ixVar == ixVar2 || this.jf == ix.IDLE) {
            ax.st(mi, ek() + "No need to stop");
            return;
        }
        if (this.jf == ix.INITIALIZING) {
            ax.k(mi, ek() + "Processing,wait for finish at " + this.jf);
        }
        this.jf = ixVar2;
        if (Looper.myLooper() == this.lg.getLooper()) {
            ax();
        } else {
            this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.7
                @Override // java.lang.Runnable
                public void run() {
                    lg.this.ax();
                }
            });
        }
    }

    public int mi() {
        return this.st.size();
    }

    public Rect re() {
        if (this.re == null) {
            if (this.jf == ix.FINISHING) {
                ax.k(mi, "In finishing,do not interrupt");
            }
            final Thread currentThread = Thread.currentThread();
            this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            if (lg.this.re == null) {
                                if (lg.this.q == null) {
                                    lg lgVar = lg.this;
                                    lgVar.q = lgVar.l(lgVar.dm.ix());
                                } else {
                                    lg.this.q.d_();
                                }
                                lg lgVar2 = lg.this;
                                lgVar2.st(lgVar2.ix((lg) lgVar2.q));
                            }
                        } catch (Exception e) {
                            ax.st(e);
                            lg.this.re = lg.ax;
                        }
                        LockSupport.unpark(currentThread);
                    } catch (Throwable th) {
                        LockSupport.unpark(currentThread);
                        throw th;
                    }
                }
            });
            LockSupport.park(currentThread);
        }
        return this.re == null ? ax : this.re;
    }

    public boolean ix(int i, int i2) {
        final int l = l(i, i2);
        if (l == this.l) {
            return false;
        }
        final boolean m = m();
        this.lg.removeCallbacks(this.ek);
        this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                lg.this.ax();
                try {
                    lg lgVar = lg.this;
                    lgVar.l = l;
                    lgVar.st(lgVar.ix((lg) lgVar.l(lgVar.dm.ix())));
                    if (m) {
                        lg.this.st();
                    }
                } catch (IOException e) {
                    ax.st(e);
                }
            }
        });
        return true;
    }

    public Bitmap st(int i, int i2) {
        synchronized (this.iy) {
            try {
                Iterator<Bitmap> it = this.e.iterator();
                Bitmap bitmap = null;
                while (it.hasNext()) {
                    int i3 = i * i2 * 4;
                    Bitmap next = it.next();
                    if (next != null && next.getAllocationByteCount() >= i3) {
                        it.remove();
                        if (next.getWidth() == i) {
                            if (next.getHeight() != i2) {
                            }
                            next.eraseColor(0);
                            return next;
                        }
                        if (i > 0 && i2 > 0) {
                            next.reconfigure(i, i2, Bitmap.Config.ARGB_4444);
                        }
                        next.eraseColor(0);
                        return next;
                    }
                    bitmap = next;
                }
                if (i <= 0 || i2 <= 0) {
                    return null;
                }
                try {
                    try {
                        bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_4444);
                    } catch (Exception e) {
                        ax.st(e);
                    }
                } catch (OutOfMemoryError e2) {
                    ax.st(e2);
                }
                return bitmap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(Bitmap bitmap) {
        synchronized (this.iy) {
            if (bitmap != null) {
                try {
                    this.e.add(bitmap);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void st(final st stVar) {
        this.lg.post(new Runnable() { // from class: com.byazt.ahw.lg.2
            @Override // java.lang.Runnable
            public void run() {
                lg.this.sl.add(stVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Rect rect) {
        this.re = rect;
        int width = rect.width() * rect.height();
        int i = this.l;
        this.eb = ByteBuffer.allocate(((width / (i * i)) + 1) * 4);
        if (this.f == null) {
            this.f = k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void st() {
        this.t.compareAndSet(true, false);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            if (this.st.size() == 0) {
                try {
                    R r = this.q;
                    if (r == null) {
                        this.q = l(this.dm.ix());
                    } else {
                        r.d_();
                    }
                    st(ix((lg<R, W>) this.q));
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
            String str = mi;
            ax.st(str, ek() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.jf = ix.RUNNING;
            if (e() != 0 && this.g) {
                ax.st(str, ek() + " No need to started");
                return;
            }
            this.ix = -1;
            this.ek.run();
            Iterator<st> it = this.sl.iterator();
            while (it.hasNext()) {
                it.next().st();
            }
        } catch (Throwable th2) {
            ax.st(mi, ek() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - currentTimeMillis));
            this.jf = ix.RUNNING;
            throw th2;
        }
    }

    public dm<R, W> st(int i) {
        if (i < 0 || i >= this.st.size()) {
            return null;
        }
        return this.st.get(i);
    }
}
