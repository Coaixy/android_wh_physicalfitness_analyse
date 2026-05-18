package com.tianmu.biz.widget;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.model.IInteractionView;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.biz.utils.h1;
import com.tianmu.config.ErrorConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h extends com.tianmu.c.b.d.e.b.b implements com.tianmu.biz.listener.f, IInteractionView, com.tianmu.biz.listener.b {
    private f A;
    private com.tianmu.biz.listener.a B;
    private com.tianmu.biz.listener.a C;
    private com.tianmu.biz.listener.d D;
    private ObjectAnimator E;
    private ObjectAnimator F;
    private IViewLifecycleCallbacks G;
    private boolean H;
    private boolean z;

    public class a extends com.tianmu.biz.listener.a {
        final h d;

        public a(h hVar) {
            this.d = hVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.p();
        }
    }

    public class b extends com.tianmu.biz.listener.a {
        final h d;

        public b(h hVar) {
            this.d = hVar;
        }

        @Override // com.tianmu.biz.listener.a
        public void onSingleClick(View view) {
            this.d.a(0);
        }
    }

    public class c implements com.tianmu.biz.listener.d {

        /* renamed from: a, reason: collision with root package name */
        final h f10433a;

        public c(h hVar) {
            this.f10433a = hVar;
        }

        @Override // com.tianmu.biz.listener.d
        public void onClick(View view, int i, com.tianmu.c.q.e.a aVar) {
            if (((com.tianmu.c.d.g) this.f10433a).o != null && ((InterstitialAdInfo) ((com.tianmu.c.d.g) this.f10433a).o).getAdData() != null) {
                com.tianmu.c.q.a.a().a(((InterstitialAdInfo) ((com.tianmu.c.d.g) this.f10433a).o).getAdData().E(), aVar);
            }
            this.f10433a.a(i);
        }
    }

    public class d implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final String f10434a;
        final String b;
        final h c;

        public d(h hVar, String str, String str2) {
            this.c = hVar;
            this.f10434a = str;
            this.b = str2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.c.a(this.b) == null) {
                return;
            }
            h1.a((View) ((com.tianmu.c.d.g) this.c).m.get(this.b));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.c.b(this.f10434a);
        }
    }

    public class e implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final com.tianmu.c.b.d.e.a f10435a;
        final h b;

        public e(h hVar, com.tianmu.c.b.d.e.a aVar) {
            this.b = hVar;
            this.f10435a = aVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            com.tianmu.c.b.d.e.a aVar = this.f10435a;
            if (aVar == null) {
                return;
            }
            h1.a(this.b, aVar);
            this.f10435a.k();
        }
    }

    public interface f {
        void onClose();
    }

    public h(InterstitialAd interstitialAd, InterstitialAdInfo interstitialAdInfo, boolean z, f fVar, int i) {
        super(interstitialAd, interstitialAdInfo);
        this.B = new a(this);
        this.C = new b(this);
        this.D = new c(this);
        this.H = false;
        ((InterstitialAdInfo) this.o).setRenderListener(this);
        setSmRemainTime(interstitialAdInfo.getFirstDisplayTime());
        this.A = fVar;
        this.z = z;
        setCountdownSecond(i);
        this.m = new HashMap();
        if (interstitialAdInfo.getWinAdIds() != null) {
            for (int i2 = 0; i2 < interstitialAdInfo.getWinAdIds().size(); i2++) {
                String str = interstitialAdInfo.getWinAdIds().get(i2);
                this.m.put(str, new com.tianmu.c.b.d.e.a(interstitialAd, interstitialAdInfo, interstitialAdInfo.getAdDataByAdId(str), this));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        c();
        ADInfo adinfo = this.o;
        if (adinfo != 0 && ((InterstitialAdInfo) adinfo).getAdInfoStatus() != null) {
            ((InterstitialAdInfo) this.o).getAdInfoStatus().b(true);
        }
        AD ad = this.n;
        if (ad != 0) {
            ((InterstitialAd) ad).onAdExpose(this.o, this);
            ((InterstitialAd) this.n).materialSkip(this.o);
            ((InterstitialAd) this.n).onAdClose(this.o);
        }
        f fVar = this.A;
        if (fVar != null) {
            fVar.onClose();
        }
    }

    @Override // com.tianmu.biz.listener.f
    public void a() {
    }

    @Override // com.tianmu.biz.listener.ILifecycleMonitor
    public void addLifecycleMonitor(IViewLifecycleCallbacks iViewLifecycleCallbacks) {
        this.G = iViewLifecycleCallbacks;
    }

    @Override // com.tianmu.c.b.d.e.b.b
    public void g() {
        super.g();
        Map<String, V> map = this.m;
        if (map == 0 || !map.containsKey(((InterstitialAdInfo) this.o).getKey())) {
            return;
        }
        com.tianmu.c.b.d.e.a aVar = (com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getKey());
        aVar.setCountdownRemainTime(this.w);
        aVar.setClosePosition(getCloseBtnPosition());
        aVar.i();
        if (h()) {
            aVar.getInterstitialBase().c(this.w);
        }
        h1.a(this, aVar);
    }

    public com.tianmu.biz.listener.a getClickListener() {
        return this.C;
    }

    @Override // com.tianmu.ad.model.IInteractionView
    public View getClickableView() {
        ADInfo adinfo;
        Map<String, V> map = this.m;
        if (map != 0 && (adinfo = this.o) != 0 && map.get(((InterstitialAdInfo) adinfo).getUseKey()) != null) {
            com.tianmu.c.b.d.e.a aVar = (com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getUseKey());
            if (aVar.getInterstitialBase() != null) {
                return aVar.getInterstitialBase().k();
            }
        }
        return null;
    }

    public com.tianmu.biz.listener.a getCloseListener() {
        return this.B;
    }

    public com.tianmu.biz.listener.d getInteractClickListener() {
        return this.D;
    }

    @Override // com.tianmu.ad.model.IInteractionView
    public View getInteractionPicView() {
        ADInfo adinfo;
        Map<String, V> map = this.m;
        if (map != 0 && (adinfo = this.o) != 0 && map.get(((InterstitialAdInfo) adinfo).getUseKey()) != null) {
            com.tianmu.c.b.d.e.a aVar = (com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getUseKey());
            if (aVar.getInterstitialBase() != null) {
                return aVar.getInterstitialBase().j();
            }
        }
        return null;
    }

    @Override // com.tianmu.ad.model.IInteractionView
    public View getWakeUpView() {
        ADInfo adinfo;
        Map<String, V> map = this.m;
        if (map != 0 && (adinfo = this.o) != 0 && map.get(((InterstitialAdInfo) adinfo).getUseKey()) != null) {
            com.tianmu.c.b.d.e.a aVar = (com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getUseKey());
            if (aVar.getInterstitialBase() != null) {
                return aVar.getInterstitialBase().e();
            }
        }
        return null;
    }

    @Override // com.tianmu.c.b.d.e.b.b
    public void i() {
        super.i();
        Map<String, V> map = this.m;
        if (map != 0 && map.containsKey(((InterstitialAdInfo) this.o).getKey())) {
            ((com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getKey())).k();
        }
        f();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        ADInfo adinfo;
        if (this.H || (adinfo = this.o) == 0 || ((InterstitialAdInfo) adinfo).getAdInfoStatus() == null) {
            return true;
        }
        return ((InterstitialAdInfo) this.o).getAdInfoStatus().a();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        ADInfo adinfo;
        if (this.H || (adinfo = this.o) == 0 || ((InterstitialAdInfo) adinfo).getAdInfoStatus() == null) {
            return true;
        }
        return ((InterstitialAdInfo) this.o).getAdInfoStatus().b();
    }

    public boolean l() {
        return this.z;
    }

    public void m() {
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.G;
        if (iViewLifecycleCallbacks != null) {
            iViewLifecycleCallbacks.onViewRefreshed();
        }
    }

    public void n() {
        c();
    }

    public void o() {
        f();
    }

    @Override // com.tianmu.ad.model.IInteractionListener
    public void onInteract(int i, Map<Object, Object> map) {
        ADInfo adinfo;
        ADInfo adinfo2;
        if (this.H) {
            return;
        }
        if (i == -2 && (adinfo2 = this.o) != 0 && ((InterstitialAdInfo) adinfo2).getAdData() != null) {
            ((InterstitialAdInfo) this.o).getAdData().j(1);
            return;
        }
        a(i, map);
        Map<String, V> map2 = this.m;
        if (map2 == 0 || (adinfo = this.o) == 0 || map2.get(((InterstitialAdInfo) adinfo).getUseKey()) == null) {
            return;
        }
        com.tianmu.c.b.d.e.a aVar = (com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getUseKey());
        if (aVar.getInterstitialBase() != null) {
            aVar.getInterstitialBase().c();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            j();
        } else {
            k();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        IViewLifecycleCallbacks iViewLifecycleCallbacks = this.G;
        if (iViewLifecycleCallbacks != null) {
            iViewLifecycleCallbacks.onViewVisibilityChanged(i);
        }
    }

    @Override // com.tianmu.c.b.d.e.b.b
    public void setCountDownText(int i) {
        ADInfo adinfo;
        Map<String, V> map = this.m;
        if (map != 0 && (adinfo = this.o) != 0 && map.get(((InterstitialAdInfo) adinfo).getUseKey()) != null) {
            com.tianmu.c.b.d.e.a aVar = (com.tianmu.c.b.d.e.a) this.m.get(((InterstitialAdInfo) this.o).getUseKey());
            if (aVar.getInterstitialBase() != null) {
                aVar.getInterstitialBase().c(i);
            }
        }
        if (i == 0) {
            p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        ADInfo adinfo = this.o;
        if (adinfo != 0 && ((InterstitialAdInfo) adinfo).getAdInfoStatus() != null) {
            ((InterstitialAdInfo) this.o).getAdInfoStatus().a(true);
        }
        setStopMaterialSwitch(true);
        c();
        AD ad = this.n;
        if (ad != 0) {
            ((InterstitialAd) ad).onAdExpose(this.o, this);
        }
        AD ad2 = this.n;
        if (ad2 != 0) {
            ((InterstitialAd) ad2).onAdClick(this, this.o, i);
        }
    }

    @Override // com.tianmu.c.b.d.e.b.b, com.tianmu.c.b.d.e.b.a, com.tianmu.c.d.g
    public void e() {
        this.H = true;
        super.e();
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        ObjectAnimator objectAnimator = this.E;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.E = null;
        }
        ObjectAnimator objectAnimator2 = this.F;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
            this.F = null;
        }
        if (this.G != null) {
            this.G = null;
        }
    }

    public void a(int i, String str) {
        AD ad = this.n;
        if (ad != 0) {
            ((InterstitialAd) ad).onAdFailed(new TianmuError(i, str));
        }
    }

    @Override // com.tianmu.biz.listener.f
    public void b() {
    }

    private void a(int i, Map<Object, Object> map) {
        AD ad;
        if (this.o == 0 || (ad = this.n) == 0 || ((InterstitialAd) ad).isReleased()) {
            return;
        }
        ADInfo adinfo = this.o;
        if (adinfo != 0 && ((InterstitialAdInfo) adinfo).getAdInfoStatus() != null) {
            ((InterstitialAdInfo) this.o).getAdInfoStatus().a(true);
        }
        setStopMaterialSwitch(true);
        c();
        AD ad2 = this.n;
        if (ad2 != 0) {
            ((InterstitialAd) ad2).onAdExpose(this.o, this);
        }
        AD ad3 = this.n;
        if (ad3 != 0) {
            ((InterstitialAd) ad3).onAdClick(this, this.o, i, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        com.tianmu.c.b.d.e.a aVar;
        if (a(str) == null || (aVar = (com.tianmu.c.b.d.e.a) this.m.get(str)) == null) {
            return;
        }
        aVar.setCountdownRemainTime(this.w);
        aVar.setClosePosition(getCloseBtnPosition());
        aVar.i();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.m.get(str), (Property<Object, Float>) View.ALPHA, 0.0f, 1.0f);
        this.F = ofFloat;
        ofFloat.addListener(new e(this, aVar));
        this.F.start();
    }

    private void a(String str, String str2) {
        if (a(str) == null) {
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.m.get(str), (Property<Object, Float>) View.ALPHA, 1.0f, 0.0f);
        this.E = ofFloat;
        ofFloat.addListener(new d(this, str2, str));
        this.E.start();
    }

    @Override // com.tianmu.c.d.g
    public void a(boolean z) {
        try {
            String useKey = ((InterstitialAdInfo) this.o).getUseKey();
            String nextKey = ((InterstitialAdInfo) this.o).getNextKey();
            Map<String, V> map = this.m;
            if (map != 0 && map.containsKey(nextKey)) {
                a(useKey, nextKey);
            } else if (z) {
                a(ErrorConfig.AD_GIVE_POLISH_IMAGE_ERROR, ErrorConfig.MSG_AD_GIVE_POLISH_IMAGE_ERROR);
            } else {
                a(ErrorConfig.AD_FAILED_AD_RENDER_EXCEPTION, ErrorConfig.MSG_AD_FAILED_AD_RENDER_EXCEPTION);
            }
        } catch (Exception unused) {
            a(ErrorConfig.AD_FAILED_AD_RENDER_UNKNOWN_EXCEPTION, ErrorConfig.MSG_AD_FAILED_AD_RENDER_UNKNOWN_EXCEPTION);
        }
    }
}
