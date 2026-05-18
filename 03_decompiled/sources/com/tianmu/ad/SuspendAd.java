package com.tianmu.ad;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C;
import com.tianmu.ad.bean.SuspendAdInfo;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.SuspendAdListener;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.utils.z;
import com.tianmu.c.b.b.a;
import com.tianmu.c.b.d.c;
import com.tianmu.c.b.d.f.c.e;
import com.tianmu.c.j.f;
import com.tianmu.c.j.l;
import com.tianmu.c.o.g;
import com.tianmu.c.p.r;
import com.tianmu.c.p.s;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SuspendAd extends a<SuspendAdListener> {
    private float A;
    private String B;
    private boolean C;
    private boolean D;
    private e E;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private int J;
    private int K;
    private boolean L;
    private SuspendAdInfo M;
    private boolean N;
    private ViewGroup n;
    private long o;
    private f p;
    private Handler q;
    private g r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private com.tianmu.c.b.d.f.c.f w;
    private e x;
    private boolean y;
    private String z;

    public SuspendAd(@NonNull Context context, @NonNull ViewGroup viewGroup) {
        super(context);
        this.o = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
        this.q = new Handler(Looper.getMainLooper());
        this.t = 1;
        this.u = -1;
        this.v = -1;
        this.y = false;
        this.z = "#d1d1d1";
        this.C = true;
        this.D = true;
        viewGroup.removeAllViews();
        this.n = viewGroup;
        this.s = true;
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: com.tianmu.ad.SuspendAd.1

            /* renamed from: a, reason: collision with root package name */
            final SuspendAd f10315a;

            {
                this.f10315a = this;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                SuspendAd suspendAd = this.f10315a;
                suspendAd.u = suspendAd.n.getWidth();
                SuspendAd suspendAd2 = this.f10315a;
                suspendAd2.v = suspendAd2.n.getHeight();
                if (this.f10315a.n != null) {
                    this.f10315a.n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    private void d() {
        SuspendAdInfo suspendAdInfo = this.M;
        if (suspendAdInfo != null) {
            suspendAdInfo.release();
        }
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return AdType.TYPE_FLOW;
    }

    public long getAutoRefreshMillisecond() {
        return this.o;
    }

    public ViewGroup getContainer() {
        return this.n;
    }

    public int getContainerHeight() {
        return this.v;
    }

    public int getContainerWidth() {
        return this.u;
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 2;
    }

    @Override // com.tianmu.c.b.b.a
    public void initAdInfo(l lVar) {
        d();
        this.M = new SuspendAdInfo(lVar, this.r);
        c cVar = new c(this, this.s, this.t, this.y, this.z, this.N, this.F);
        cVar.a(this.G, this.H, this.I);
        cVar.b(this.J, this.K, this.L);
        cVar.a(this.A, this.B, this.C, this.D, this.E);
        cVar.setContainerPadding(this.x);
        cVar.setContainerRadius(this.w);
        cVar.a(this.M);
        this.M.setAdView(cVar);
        g gVar = this.r;
        if (gVar != null) {
            gVar.onAdReceive(this.M);
        }
        b();
    }

    public void loadAd(String str) {
        super.loadAd(str, 1);
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdFailed(TianmuError tianmuError) {
        super.onAdFailed(tianmuError);
        b();
    }

    public void pause() {
        g gVar = this.r;
        if (gVar != null) {
            gVar.u();
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void release() {
        super.release();
        d();
        Handler handler = this.q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.q = null;
        }
    }

    public void requestAutoRefreshAd() {
        if (!s.i().e()) {
            a(true);
        } else {
            s.i().b((com.tianmu.biz.listener.g) null);
            onAdFailed(new TianmuError(ErrorConfig.LOCAL_KEYS_EXPIRE_AD_EMPTY_ERROR, "返回的广告数据为空"));
        }
    }

    public void resume() {
        g gVar = this.r;
        if (gVar != null) {
            gVar.v();
        }
    }

    @Deprecated
    public void setAdSize(AdSize adSize) {
    }

    public void setAutoRefresh(int i) {
        if (i <= 0) {
            i = 0;
        } else if ((i <= 10 && i > 0) || i >= 3600) {
            i = 15;
        }
        this.o = i * 1000;
    }

    public void setBackgroundColor(String str) {
        this.z = str;
    }

    public void setCloseHide(boolean z) {
        this.I = z;
    }

    public void setCloseSize(int i, int i2) {
        this.G = i;
        this.H = i2;
    }

    public void setContainerPadding(int i, int i2, int i3, int i4) {
        this.x = new e(z.a(i), z.a(i2), z.a(i3), z.a(i4));
    }

    public void setContainerRadius(float f, float f2, float f3, float f4) {
        this.w = new com.tianmu.c.b.d.f.c.f(f, f2, f3, f4);
    }

    public void setFontColor(String str) {
        this.B = str;
    }

    public void setFontSize(float f) {
        this.A = f;
    }

    public void setHideBackground(boolean z) {
        this.y = z;
    }

    public void setImagePadding(int i) {
        this.F = i;
    }

    public void setIsPst() {
        this.N = true;
    }

    public void setLogoHide(boolean z) {
        this.L = z;
    }

    public void setLogoSize(int i, int i2) {
        this.J = i;
        this.K = i2;
    }

    public void setStyle(int i) {
        this.t = i;
    }

    public void setTextAutoScroll(boolean z) {
        this.C = z;
    }

    public void setTextPadding(int i, int i2, int i3, int i4) {
        this.E = new e(z.a(i), z.a(i2), z.a(i3), z.a(i4));
    }

    public void setTextShowEllipsis(boolean z) {
        this.D = z;
    }

    @Override // com.tianmu.c.b.b.a
    public void startLoopLoadAd() {
        g gVar = this.r;
        if (gVar != null) {
            gVar.a(this.p, 1);
        }
    }

    @Override // com.tianmu.c.b.b.a
    public com.tianmu.c.d.e a() {
        this.p = r.L().a(getPosId());
        g gVar = new g(this, this.q, this.o);
        this.r = gVar;
        return gVar;
    }
}
