package com.tianmu.c.b.d;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.SuspendAd;
import com.tianmu.ad.bean.SuspendAdInfo;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.bean.AdType;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.b.d.f.c.e;
import com.tianmu.c.b.d.f.c.f;
import com.tianmu.c.p.v;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.tianmu.c.b.d.d.a.a<SuspendAd, SuspendAdInfo> implements com.tianmu.biz.listener.b {
    private int A;
    private int B;
    private e C;
    private f D;
    private boolean E;
    private String F;
    private int G;
    private float H;
    private String I;
    private boolean J;
    private boolean K;
    private e L;
    private int M;
    private int N;
    private int O;
    private boolean P;
    private int Q;
    private int R;
    private boolean S;
    private com.tianmu.c.b.d.h.a.b v;
    private boolean w;
    private IViewLifecycleCallbacks x;
    private boolean y;
    private boolean z;

    public class a implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final c f10504a;

        public a(c cVar) {
            this.f10504a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (this.f10504a.getAdInfo() != 0 && ((SuspendAdInfo) this.f10504a.getAdInfo()).getAdData() != null) {
                String Q = ((SuspendAdInfo) this.f10504a.getAdInfo()).getAdData().Q();
                if (!TextUtils.isEmpty(Q)) {
                    TargetViewFeedbackActivity.startActivity(this.f10504a.getContext(), Q);
                    return true;
                }
            }
            return false;
        }
    }

    public class b extends com.tianmu.biz.listener.a {
        final c d;

        public b(c cVar) {
            this.d = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.getAdInfo() != 0 && ((SuspendAdInfo) this.d.getAdInfo()).getAdInfoStatus() != null) {
                ((SuspendAdInfo) this.d.getAdInfo()).getAdInfoStatus().b(true);
            }
            ((SuspendAd) this.d.getAd()).getContainer().removeAllViews();
            h1.a(this.d);
            ((SuspendAd) this.d.getAd()).onAdClose(this.d.getAdInfo());
        }
    }

    /* renamed from: com.tianmu.c.b.d.c$c, reason: collision with other inner class name */
    public class C1069c extends com.tianmu.biz.listener.a {
        final c d;

        public C1069c(c cVar) {
            this.d = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [com.tianmu.c.b.b.b] */
        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.getAd() == 0 || ((SuspendAd) this.d.getAd()).getListener() == null || this.d.getAdInfo() == 0 || ((SuspendAdInfo) this.d.getAdInfo()).getAdInfoStatus() == null) {
                return;
            }
            ((SuspendAdInfo) this.d.getAdInfo()).getAdInfoStatus().a(true);
            this.d.e();
            SuspendAd suspendAd = (SuspendAd) this.d.getAd();
            c cVar = this.d;
            suspendAd.onAdClick(cVar, cVar.getAdInfo(), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(SuspendAd suspendAd, boolean z, int i, boolean z2, String str, boolean z3, int i2) {
        super(suspendAd, suspendAd.getAutoRefreshMillisecond());
        this.y = false;
        this.w = z;
        this.G = i;
        this.E = z2;
        this.F = str;
        this.z = z3;
        this.M = i2;
        if (!z || getAd() == 0 || ((SuspendAd) getAd()).getContainer() == null) {
            return;
        }
        this.A = ((SuspendAd) getAd()).getContainerWidth();
        this.B = ((SuspendAd) getAd()).getContainerHeight();
        ((SuspendAd) getAd()).getContainer().removeAllViews();
        ((SuspendAd) getAd()).getContainer().addView(this);
    }

    private void n() {
        com.tianmu.c.b.d.h.a.b bVar = this.v;
        if (bVar != null) {
            setClickView(bVar.getClickView());
        }
    }

    private void o() {
        com.tianmu.c.b.d.h.a.b bVar = this.v;
        if (bVar == null || bVar.getCloseView() == null) {
            return;
        }
        this.v.getCloseView().setOnClickListener(new b(this));
    }

    private void setClickView(View view) {
        view.setOnClickListener(new C1069c(this));
    }

    public void a(float f, String str, boolean z, boolean z2, e eVar) {
        this.H = f;
        this.I = str;
        this.J = z;
        this.K = z2;
        this.L = eVar;
    }

    @Override // com.tianmu.biz.listener.ILifecycleMonitor
    public void addLifecycleMonitor(IViewLifecycleCallbacks iViewLifecycleCallbacks) {
        this.x = iViewLifecycleCallbacks;
    }

    public void b(int i, int i2, boolean z) {
        this.Q = i;
        this.R = i2;
        this.S = z;
    }

    @Override // com.tianmu.c.b.d.d.a.a, com.tianmu.c.b.b.e
    public void f() {
        super.f();
        h1.a(this);
        removeAllViews();
        com.tianmu.c.b.d.h.a.b bVar = this.v;
        if (bVar != null) {
            bVar.b();
            this.v = null;
        }
    }

    @Override // com.tianmu.c.b.b.e
    public View getClickView() {
        com.tianmu.c.b.d.h.a.b bVar = this.v;
        if (bVar != null) {
            return bVar.getClickView();
        }
        return null;
    }

    @Override // com.tianmu.c.b.d.d.a.a
    public void i() {
        T t = this.m;
        if (t != 0) {
            ((SuspendAd) t).requestAutoRefreshAd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        if ((getAd() != 0 && ((SuspendAd) getAd()).isReleased()) || getAdInfo() == 0 || ((SuspendAdInfo) getAdInfo()).getAdInfoStatus() == null) {
            return true;
        }
        return ((SuspendAdInfo) getAdInfo()).getAdInfoStatus().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        if ((getAd() != 0 && ((SuspendAd) getAd()).isReleased()) || getAdInfo() == 0 || ((SuspendAdInfo) getAdInfo()).getAdInfoStatus() == null) {
            return true;
        }
        return ((SuspendAdInfo) getAdInfo()).getAdInfoStatus().b();
    }

    public void m() {
        if (this.v == null) {
            return;
        }
        removeAllViews();
        a(this.v.getView(), TianmuSDK.getInstance().isFlutter() ? new com.tianmu.c.k.a(false, this) : new com.tianmu.c.k.a(true, this), new RelativeLayout.LayoutParams(-2, -2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tianmu.c.b.b.b] */
    @Override // com.tianmu.ad.model.IInteractionListener
    public void onInteract(int i, Map<Object, Object> map) {
        T t;
        if (getAd() == 0 || ((SuspendAd) getAd()).getListener() == null || getAdInfo() == 0 || ((SuspendAdInfo) getAdInfo()).getAdInfoStatus() == null) {
            return;
        }
        ((SuspendAdInfo) getAdInfo()).getAdInfoStatus().a(true);
        e();
        try {
            if (map.containsKey(0) && (map.get(0) instanceof Integer) && ((Integer) map.get(0)).intValue() > 0 && (t = this.m) != 0) {
                ((SuspendAd) t).setIsPst();
            }
        } catch (Exception unused) {
        }
        ((SuspendAd) getAd()).onAdClick(this, getAdInfo(), i, map);
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.k.b
    public void onViewExpose() {
        super.onViewExpose();
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.x;
        if (iViewLifecycleCallbacks == null || this.y) {
            return;
        }
        iViewLifecycleCallbacks.onViewVisibilityChanged(0);
        this.y = true;
        this.x.onViewRefreshed();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.x;
        if (iViewLifecycleCallbacks == null) {
            return;
        }
        iViewLifecycleCallbacks.onViewVisibilityChanged(i);
    }

    public void setContainerPadding(e eVar) {
        this.C = eVar;
    }

    public void setContainerRadius(f fVar) {
        this.D = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(SuspendAdInfo suspendAdInfo) {
        String str;
        boolean z;
        int i;
        double d;
        com.tianmu.c.b.d.h.a.b a2 = com.tianmu.c.b.d.h.a.b.a(getContext(), this.G, this.o);
        this.v = a2;
        a2.setTextAutoScroll(this.J);
        this.v.setHideBackground(this.E);
        this.v.setColorString(this.F);
        this.v.setImagePadding(this.M);
        this.v.a(this.H, this.I, this.J, this.K, this.L);
        this.v.setContainerPadding(this.C);
        this.v.setContainerRadius(this.D);
        this.v.a(this.A, this.B);
        this.v.a(this.N, this.O, this.P);
        this.v.b(this.Q, this.R, this.S);
        if (suspendAdInfo != null) {
            if (suspendAdInfo.getAdData() != null) {
                z = suspendAdInfo.getAdData().h0();
                str = suspendAdInfo.getAdData().R();
                i = suspendAdInfo.getAdData().K();
                d = suspendAdInfo.getAdData().S();
            } else {
                str = "";
                z = false;
                i = 0;
                d = 0.0d;
            }
            v.a().a(getAd() != 0 ? ((SuspendAd) getAd()).getPosId() : "", suspendAdInfo.getKey(), AdType.TYPE_FLOW, 3, this, this.z ? false : z, i, str, d, this);
        }
        this.v.a(((SuspendAdInfo) getAdInfo()).getAdData().getImageUrl(), ((SuspendAdInfo) getAdInfo()).getAdData().getTitle(), ((SuspendAdInfo) getAdInfo()).getAdData().getDesc(), ((SuspendAdInfo) getAdInfo()).getAdData().h(), ((SuspendAdInfo) getAdInfo()).getAdData().f(), ((SuspendAdInfo) getAdInfo()).getAdData().getAppIconUrl());
        this.v.setAdTargetViewLongClickListener(new a(this));
    }

    public void a(int i, int i2, boolean z) {
        this.N = i;
        this.O = i2;
        this.P = z;
    }

    public void a(SuspendAdInfo suspendAdInfo) {
        setAdInfo(suspendAdInfo);
        b(suspendAdInfo);
        n();
        o();
        if (getAd() != 0) {
            if (this.w) {
                m();
            } else {
                suspendAdInfo.setAdView(this);
            }
        }
    }
}
