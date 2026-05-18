package com.tianmu.c.b.d;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.BannerAd;
import com.tianmu.ad.bean.BannerAdInfo;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.biz.activity.TargetViewFeedbackActivity;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.p.v;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends com.tianmu.c.b.d.d.a.a<BannerAd, BannerAdInfo> implements com.tianmu.biz.listener.b {
    private boolean A;
    private AdSize B;
    private int C;
    private int D;
    private com.tianmu.c.b.d.d.c.c v;
    private Handler w;
    private boolean x;
    private IViewLifecycleCallbacks y;
    private boolean z;

    /* renamed from: com.tianmu.c.b.d.a$a, reason: collision with other inner class name */
    public class ViewOnLongClickListenerC1068a implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final a f10502a;

        public ViewOnLongClickListenerC1068a(a aVar) {
            this.f10502a = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (this.f10502a.getAdInfo() != 0 && ((BannerAdInfo) this.f10502a.getAdInfo()).getAdData() != null) {
                String Q = ((BannerAdInfo) this.f10502a.getAdInfo()).getAdData().Q();
                if (!TextUtils.isEmpty(Q)) {
                    TargetViewFeedbackActivity.startActivity(this.f10502a.getContext(), Q);
                    return true;
                }
            }
            return false;
        }
    }

    public class b extends com.tianmu.biz.listener.a {
        final a d;

        public b(a aVar) {
            this.d = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.getAdInfo() != 0 && ((BannerAdInfo) this.d.getAdInfo()).getAdInfoStatus() != null) {
                ((BannerAdInfo) this.d.getAdInfo()).getAdInfoStatus().b(true);
            }
            ((BannerAd) this.d.getAd()).getContainer().removeAllViews();
            h1.a(this.d);
            ((BannerAd) this.d.getAd()).onAdClose(this.d.getAdInfo());
        }
    }

    public class c extends com.tianmu.biz.listener.a {
        final a d;

        public c(a aVar) {
            this.d = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [com.tianmu.c.b.b.b] */
        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            if (this.d.getAd() == 0 || ((BannerAd) this.d.getAd()).getListener() == null || this.d.getAdInfo() == 0 || ((BannerAdInfo) this.d.getAdInfo()).getAdInfoStatus() == null) {
                return;
            }
            ((BannerAdInfo) this.d.getAdInfo()).getAdInfoStatus().a(true);
            this.d.e();
            BannerAd bannerAd = (BannerAd) this.d.getAd();
            a aVar = this.d;
            bannerAd.onAdClick(aVar, aVar.getAdInfo(), 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(BannerAd bannerAd, AdSize adSize, boolean z) {
        super(bannerAd, bannerAd.getAutoRefresh());
        this.w = new Handler(Looper.getMainLooper());
        this.z = false;
        this.A = false;
        this.x = z;
        this.B = adSize;
        if (!z || getAd() == 0 || ((BannerAd) getAd()).getContainer() == null) {
            return;
        }
        ((BannerAd) getAd()).getContainer().removeAllViews();
        ((BannerAd) getAd()).getContainer().addView(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(BannerAdInfo bannerAdInfo) {
        boolean z;
        int i;
        double d;
        String str;
        this.v = com.tianmu.c.b.d.d.c.c.a(getContext(), (!com.tianmu.c.b.d.d.b.a.b.equals(getStyleId()) && n()) ? 1 : 4, "", this.o);
        if (bannerAdInfo != null) {
            if (bannerAdInfo.getAdData() != null) {
                z = bannerAdInfo.getAdData().h0();
                str = bannerAdInfo.getAdData().R();
                i = bannerAdInfo.getAdData().K();
                d = bannerAdInfo.getAdData().S();
            } else {
                z = false;
                i = 0;
                d = 0.0d;
                str = "";
            }
            v.a().a(getAd() == 0 ? "" : ((BannerAd) getAd()).getPosId(), bannerAdInfo.getKey(), "banner", 0, this, z, i, str, d, this);
        }
        com.tianmu.c.b.d.d.c.c cVar = this.v;
        if (cVar != null) {
            cVar.a(((BannerAdInfo) getAdInfo()).getAdData().getImageUrl(), ((BannerAdInfo) getAdInfo()).getAdData().getTitle(), ((BannerAdInfo) getAdInfo()).getAdData().getDesc(), ((BannerAdInfo) getAdInfo()).getAdData().h(), ((BannerAdInfo) getAdInfo()).getAdData().f());
        }
        com.tianmu.c.b.d.d.c.c cVar2 = this.v;
        if (cVar2 != null) {
            cVar2.setBannerAdTargetViewLongClickListener(new ViewOnLongClickListenerC1068a(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getStyleId() {
        try {
            return ((BannerAdInfo) getAdInfo()).getAdData().g().a();
        } catch (Exception unused) {
            return com.tianmu.c.b.d.d.b.a.f10506a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean n() {
        try {
            if (TextUtils.isEmpty(((BannerAdInfo) getAdInfo()).getAdData().getTitle())) {
                if (TextUtils.isEmpty(((BannerAdInfo) getAdInfo()).getAdData().getDesc())) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void o() {
        com.tianmu.c.b.d.d.c.c cVar = this.v;
        if (cVar != null) {
            setClickView(cVar.getClickView());
        }
    }

    private void p() {
        com.tianmu.c.b.d.d.c.c cVar = this.v;
        if (cVar == null || cVar.getCloseView() == null) {
            return;
        }
        this.v.getCloseView().setOnClickListener(new b(this));
    }

    private void setClickView(View view) {
        view.setOnClickListener(new c(this));
    }

    public void a(int i, int i2) {
        com.tianmu.c.b.d.d.c.c cVar = this.v;
        if (cVar != null) {
            cVar.a(i, i2, this.B);
        }
    }

    @Override // com.tianmu.biz.listener.ILifecycleMonitor
    public void addLifecycleMonitor(IViewLifecycleCallbacks iViewLifecycleCallbacks) {
        this.y = iViewLifecycleCallbacks;
    }

    @Override // com.tianmu.c.b.d.d.a.a, com.tianmu.c.b.b.e
    public void f() {
        super.f();
        h1.a(this);
        removeAllViews();
        com.tianmu.c.b.d.d.c.c cVar = this.v;
        if (cVar != null) {
            cVar.c();
            this.v = null;
        }
        Handler handler = this.w;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.w = null;
        }
    }

    @Override // com.tianmu.c.b.b.e
    public View getClickView() {
        com.tianmu.c.b.d.d.c.c cVar = this.v;
        if (cVar != null) {
            return cVar.getClickView();
        }
        return null;
    }

    @Override // com.tianmu.c.b.d.d.a.a
    public void i() {
        T t = this.m;
        if (t != 0) {
            ((BannerAd) t).requestAutoRefreshAd();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        if ((getAd() != 0 && ((BannerAd) getAd()).isReleased()) || getAdInfo() == 0 || ((BannerAdInfo) getAdInfo()).getAdInfoStatus() == null) {
            return true;
        }
        return ((BannerAdInfo) getAdInfo()).getAdInfoStatus().a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        if ((getAd() != 0 && ((BannerAd) getAd()).isReleased()) || getAdInfo() == 0 || ((BannerAdInfo) getAdInfo()).getAdInfoStatus() == null) {
            return true;
        }
        return ((BannerAdInfo) getAdInfo()).getAdInfoStatus().b();
    }

    public void m() {
        View view;
        com.tianmu.c.k.a aVar;
        if (this.v == null) {
            return;
        }
        removeAllViews();
        if (TianmuSDK.getInstance().isFlutter()) {
            view = this.v.getView();
            aVar = new com.tianmu.c.k.a(false, this);
        } else {
            view = this.v.getView();
            aVar = new com.tianmu.c.k.a(this);
        }
        a(view, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tianmu.c.b.b.b] */
    @Override // com.tianmu.ad.model.IInteractionListener
    public void onInteract(int i, Map<Object, Object> map) {
        if (getAd() == 0 || ((BannerAd) getAd()).getListener() == null || getAdInfo() == 0 || ((BannerAdInfo) getAdInfo()).getAdInfoStatus() == null) {
            return;
        }
        ((BannerAdInfo) getAdInfo()).getAdInfoStatus().a(true);
        e();
        ((BannerAd) getAd()).onAdClick(this, getAdInfo(), i, map);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A) {
            return;
        }
        a(this.C, this.D);
        this.A = true;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.C = measuredWidth;
        this.D = (measuredWidth * this.B.getHeight()) / this.B.getWidth();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.C, 1073741824), View.MeasureSpec.makeMeasureSpec(this.D, 1073741824));
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.k.b
    public void onViewExpose() {
        super.onViewExpose();
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.y;
        if (iViewLifecycleCallbacks == null || this.z) {
            return;
        }
        iViewLifecycleCallbacks.onViewVisibilityChanged(0);
        this.z = true;
        this.y.onViewRefreshed();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.y;
        if (iViewLifecycleCallbacks == null) {
            return;
        }
        iViewLifecycleCallbacks.onViewVisibilityChanged(i);
    }

    public void a(BannerAdInfo bannerAdInfo) {
        setAdInfo(bannerAdInfo);
        b(bannerAdInfo);
        o();
        p();
        if (getAd() != 0) {
            if (this.x) {
                m();
            } else {
                bannerAdInfo.setAdView(this);
            }
        }
    }
}
