package com.byazt.gg;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.hd.ax;
import com.byazt.mr.e;
import com.byazt.mr.g;
import com.byazt.mr.m;
import com.byazt.mr.sl;
import com.byazt.mr.x;
import com.byazt.mr.z;
import com.byazt.vt.lg;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

@com.byazt.od.st(st = {0, 1, 1014, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements sl {
    public boolean ab;
    public boolean ax;
    public com.byazt.mr.ix c;
    public int dm;
    public int dw;
    public z e;
    public x eb;
    public boolean ek;
    public Queue<lg> f;
    public boolean g;
    public int gi;
    public int i;
    public String ix;
    public int iy;
    public com.byazt.mr.dm jf;
    public String k;
    public String l;
    public int lg;
    public m m;
    public Bitmap.Config mi;
    public re p;
    public final Handler q;
    public boolean qj;
    public ImageView.ScaleType re;
    public WeakReference<ImageView> sl;
    public Future<?> st;
    public volatile boolean t;
    public int v;
    public g wy;
    public com.byazt.gg.st x;
    public ExecutorService z;

    @com.byazt.od.st(st = {0, 1, 1014, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public class st implements x {
        public x ix;

        public st(x xVar) {
            this.ix = xVar;
        }

        @Override // com.byazt.mr.x
        public void onFailed(final int i, final String str, final Throwable th) {
            if (l.this.iy == 5) {
                l.this.q.post(new Runnable() { // from class: com.byazt.gg.l.st.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (st.this.ix != null) {
                            st.this.ix.onFailed(i, str, th);
                        }
                    }
                });
                return;
            }
            x xVar = this.ix;
            if (xVar != null) {
                xVar.onFailed(i, str, th);
            }
        }

        @Override // com.byazt.mr.x
        public void onSuccess(final e eVar) {
            Bitmap coverterTo;
            final ImageView imageView = (ImageView) l.this.sl.get();
            if (imageView != null && l.this.v != 3 && st(imageView) && (eVar.getResult() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) eVar.getResult();
                l.this.q.post(new Runnable() { // from class: com.byazt.gg.l.st.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (l.this.m != null && (eVar.getResult() instanceof Bitmap) && (coverterTo = l.this.m.coverterTo((Bitmap) eVar.getResult())) != null) {
                    eVar.setResult(coverterTo);
                }
            } catch (Throwable unused) {
            }
            if (l.this.iy == 5) {
                l.this.q.postAtFrontOfQueue(new Runnable() { // from class: com.byazt.gg.l.st.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (st.this.ix != null) {
                            st.this.ix.onSuccess(eVar);
                        }
                    }
                });
                return;
            }
            x xVar = this.ix;
            if (xVar != null) {
                xVar.onSuccess(eVar);
            }
        }

        private boolean st(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(l.this.l)) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public sl iy() {
        re reVar;
        try {
            reVar = this.p;
        } catch (Exception e) {
            ax.k("ImageRequest", e.getMessage());
        }
        if (reVar == null) {
            x xVar = this.eb;
            if (xVar != null) {
                xVar.onFailed(1005, "not init !", null);
            }
            return this;
        }
        ExecutorService re = this.z == null ? reVar.re() : null;
        Runnable runnable = new Runnable() { // from class: com.byazt.gg.l.1
            @Override // java.lang.Runnable
            public void run() {
                lg lgVar;
                while (!l.this.t && (lgVar = (lg) l.this.f.poll()) != null) {
                    try {
                        if (l.this.e != null) {
                            l.this.e.onStepStart(lgVar.st(), l.this);
                        }
                        lgVar.st(l.this);
                        if (l.this.e != null) {
                            l.this.e.onStepEnd(lgVar.st(), l.this);
                        }
                    } catch (Throwable th) {
                        l.this.st(2000, th.getMessage(), th);
                        if (l.this.e != null) {
                            l.this.e.onStepEnd("exception", l.this);
                            return;
                        }
                        return;
                    }
                }
                if (l.this.t) {
                    l.this.st(1003, "canceled", null);
                }
            }
        };
        if (this.ab) {
            runnable.run();
        } else {
            ExecutorService executorService = this.z;
            if (executorService != null) {
                this.st = executorService.submit(runnable);
            } else if (re != null) {
                this.st = re.submit(runnable);
            }
        }
        return this;
    }

    public boolean ax() {
        return this.qj;
    }

    @Override // com.byazt.mr.sl
    public boolean cancelRequest() {
        this.t = true;
        Future<?> future = this.st;
        if (future != null) {
            return future.cancel(true);
        }
        return true;
    }

    public String e() {
        return getRawCacheKey();
    }

    public g ek() {
        return this.wy;
    }

    @Override // com.byazt.mr.sl
    public Bitmap.Config getBitmapConfig() {
        return this.mi;
    }

    @Override // com.byazt.mr.sl
    public int getHeight() {
        return this.lg;
    }

    @Override // com.byazt.mr.sl
    public String getMemoryCacheKey() {
        return this.l;
    }

    @Override // com.byazt.mr.sl
    public String getRawCacheKey() {
        return this.k;
    }

    @Override // com.byazt.mr.sl
    public ImageView.ScaleType getScaleType() {
        return this.re;
    }

    @Override // com.byazt.mr.sl
    public String getUrl() {
        return this.ix;
    }

    @Override // com.byazt.mr.sl
    public int getWidth() {
        return this.dm;
    }

    public re sl() {
        return this.p;
    }

    public com.byazt.mr.ix t() {
        return this.c;
    }

    public com.byazt.gg.st v() {
        return this.x;
    }

    @com.byazt.od.st(st = {0, 1, 1014, 877})
    public static class ix implements com.byazt.mr.ax {
        public String ax;
        public int dm;
        public re e;
        public ImageView.ScaleType eb;
        public com.byazt.mr.ix ek;
        public int f;
        public boolean g;
        public boolean i;
        public ImageView ix;
        public m iy;
        public ExecutorService jf;
        public String k;
        public String l;
        public int lg = 1;
        public int m = 5;
        public int mi;
        public g p;
        public int q;
        public Bitmap.Config re;
        public boolean sl;
        public x st;
        public boolean t;
        public z v;

        public ix(re reVar) {
            this.e = reVar;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax cache(com.byazt.mr.ix ixVar) {
            this.ek = ixVar;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax cacheDir(String str) {
            this.ax = str;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax config(Bitmap.Config config) {
            this.re = config;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax converter(m mVar) {
            this.iy = mVar;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax from(String str) {
            this.k = str;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax headers(boolean z) {
            this.sl = z;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax height(int i) {
            this.dm = i;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax key(String str) {
            this.l = str;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax loadSetp(g gVar) {
            this.p = gVar;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax maxHeight(int i) {
            this.q = i;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax maxWidth(int i) {
            this.f = i;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax requestTime(boolean z) {
            this.t = z;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax runIn(ExecutorService executorService) {
            this.jf = executorService;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax scaleType(ImageView.ScaleType scaleType) {
            this.eb = scaleType;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax sync(boolean z) {
            this.i = z;
            return this;
        }

        @Override // com.byazt.mr.ax
        public sl to(x xVar, int i) {
            this.m = i;
            return to(xVar);
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax track(z zVar) {
            this.v = zVar;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax type(int i) {
            this.lg = i;
            return this;
        }

        @Override // com.byazt.mr.ax
        public com.byazt.mr.ax width(int i) {
            this.mi = i;
            return this;
        }

        @Override // com.byazt.mr.ax
        public sl to(x xVar) {
            this.st = xVar;
            return new l(this).iy();
        }

        @Override // com.byazt.mr.ax
        public sl to(ImageView imageView) {
            this.ix = imageView;
            return new l(this).iy();
        }
    }

    private l(ix ixVar) {
        this.f = new LinkedBlockingQueue();
        this.q = new Handler(Looper.getMainLooper());
        this.g = true;
        this.ix = ixVar.k;
        this.eb = new st(ixVar.st);
        this.sl = new WeakReference<>(ixVar.ix);
        this.re = ixVar.eb;
        this.mi = ixVar.re;
        this.dm = ixVar.mi;
        this.lg = ixVar.dm;
        this.v = ixVar.lg;
        this.iy = ixVar.m;
        this.e = ixVar.v;
        this.c = st(ixVar);
        if (!TextUtils.isEmpty(ixVar.l)) {
            ix(ixVar.l);
            st(ixVar.l);
        }
        this.ax = ixVar.sl;
        this.ek = ixVar.t;
        this.p = ixVar.e;
        this.m = ixVar.iy;
        this.gi = ixVar.q;
        this.dw = ixVar.f;
        this.z = ixVar.jf;
        this.qj = ixVar.g;
        this.ab = ixVar.i;
        this.wy = ixVar.p;
        this.f.add(new com.byazt.vt.l());
    }

    public boolean dm() {
        return this.g;
    }

    public int eb() {
        return this.v;
    }

    public int ix() {
        return this.gi;
    }

    public Bitmap.Config k() {
        return this.mi;
    }

    public x l() {
        return this.eb;
    }

    public com.byazt.mr.dm lg() {
        return this.jf;
    }

    public int m() {
        return this.i;
    }

    public boolean mi() {
        return this.ek;
    }

    public boolean re() {
        return this.ax;
    }

    private com.byazt.mr.ix st(ix ixVar) {
        if (ixVar.ek != null) {
            return ixVar.ek;
        }
        if (!TextUtils.isEmpty(ixVar.ax)) {
            return com.byazt.ki.st.st(new File(ixVar.ax));
        }
        return com.byazt.ki.st.st();
    }

    public void ix(String str) {
        WeakReference<ImageView> weakReference = this.sl;
        if (weakReference != null && weakReference.get() != null) {
            this.sl.get().setTag(1094453505, str);
        }
        this.l = str;
    }

    public int st() {
        return this.dw;
    }

    public void st(String str) {
        this.k = str;
    }

    public void st(boolean z) {
        this.g = z;
    }

    public void st(com.byazt.mr.dm dmVar) {
        this.jf = dmVar;
    }

    public void st(int i) {
        this.i = i;
    }

    public void st(com.byazt.gg.st stVar) {
        this.x = stVar;
    }

    public boolean st(lg lgVar) {
        if (this.t) {
            return false;
        }
        return this.f.add(lgVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str, Throwable th) {
        new com.byazt.vt.dm(i, str, th).st(this);
        this.f.clear();
    }
}
