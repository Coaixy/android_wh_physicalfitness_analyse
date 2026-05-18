package com.tianmu.biz.widget;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.tianmu.ad.SplashAd;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.model.IInteractionListener;
import com.tianmu.biz.listener.IAdSContainer;
import com.tianmu.biz.listener.IViewLifecycleCallbacks;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.p.r;
import com.tianmu.c.p.v;
import com.tianmu.config.ErrorConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o extends com.tianmu.c.b.d.g.b.c implements com.tianmu.biz.listener.f, IAdSContainer {
    private View E;
    private boolean F;

    public class a implements IInteractionListener {

        /* renamed from: a, reason: collision with root package name */
        final o f10451a;

        public a(o oVar) {
            this.f10451a = oVar;
        }

        @Override // com.tianmu.ad.model.IInteractionListener
        public void onInteract(int i, Map<Object, Object> map) {
            if (((com.tianmu.c.d.g) this.f10451a).o == null || ((SplashAdInfo) ((com.tianmu.c.d.g) this.f10451a).o).getAdData() == null) {
                return;
            }
            ((SplashAdInfo) ((com.tianmu.c.d.g) this.f10451a).o).getAdData().j(1);
        }
    }

    public o(@NonNull SplashAd splashAd, @NonNull SplashAdInfo splashAdInfo) {
        super(splashAd, splashAdInfo);
        String str;
        double d;
        boolean z;
        int i;
        this.F = false;
        ((SplashAdInfo) this.o).setRenderListener(this);
        setSmRemainTime(splashAdInfo.getFirstDisplayTime());
        String key = splashAdInfo.getKey();
        String posId = splashAd.getPosId();
        if (splashAdInfo.getAdData() != null) {
            boolean h0 = splashAdInfo.getAdData().h0();
            str = splashAdInfo.getAdData().R();
            i = splashAdInfo.getAdData().K();
            d = splashAdInfo.getAdData().S();
            z = h0;
        } else {
            str = "";
            d = 0.0d;
            z = false;
            i = 0;
        }
        View a2 = v.a().a(posId, key, "splash", 0, this, z, i, str, d, new a(this));
        this.E = a2;
        addView(a2, new RelativeLayout.LayoutParams(-1, -1));
        this.m = new HashMap();
        if (splashAdInfo.getWinAdIds() != null) {
            for (int i2 = 0; i2 < splashAdInfo.getWinAdIds().size(); i2++) {
                String str2 = splashAdInfo.getWinAdIds().get(i2);
                this.m.put(str2, new com.tianmu.c.b.d.g.a(splashAd, splashAdInfo, splashAdInfo.getAdDataByAdId(str2), this));
            }
        }
    }

    @Override // com.tianmu.c.b.d.g.b.c, com.tianmu.c.d.g
    public void e() {
        super.e();
        h1.a(this);
        removeAllViews();
        c();
    }

    @Override // com.tianmu.biz.listener.IAdSContainer
    public long getCountDownTime() {
        AD ad = this.n;
        if (ad == 0) {
            return 0L;
        }
        return ((SplashAd) ad).getCountDownTime();
    }

    @Override // com.tianmu.biz.listener.IAdSContainer
    public View getCurrentHotView() {
        Map<String, V> map = this.m;
        if (map == 0 || !map.containsKey(((SplashAdInfo) this.o).getKey())) {
            return null;
        }
        return ((com.tianmu.c.b.d.g.a) this.m.get(((SplashAdInfo) this.o).getKey())).getHotView();
    }

    @Override // com.tianmu.biz.listener.IAdSContainer
    public View getHotClickArea() {
        View clickArea;
        View currentHotView = getCurrentHotView();
        if (currentHotView == null || !(currentHotView instanceof e) || (clickArea = ((e) currentHotView).getClickArea()) == null) {
            return null;
        }
        return clickArea;
    }

    @Override // com.tianmu.c.b.d.g.b.c
    public void i() {
        KeyEvent.Callback callback = this.E;
        if (callback instanceof IViewLifecycleCallbacks) {
            ((IViewLifecycleCallbacks) callback).onActivityPaused();
        }
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdClick() {
        ADInfo adinfo = this.o;
        if (adinfo == 0 || ((SplashAdInfo) adinfo).getAdInfoStatus() == null) {
            return true;
        }
        return ((SplashAdInfo) this.o).getAdInfoStatus().a();
    }

    @Override // com.tianmu.biz.listener.IAdSListener
    public boolean isAdSkipOrClose() {
        ADInfo adinfo = this.o;
        if (adinfo == 0 || ((SplashAdInfo) adinfo).getAdInfoStatus() == null) {
            return true;
        }
        return ((SplashAdInfo) this.o).getAdInfoStatus().b();
    }

    @Override // com.tianmu.c.b.d.g.b.c
    public void j() {
        c();
        AD ad = this.n;
        if (ad != 0) {
            ((SplashAd) ad).onAdExpose(this.o, this);
            ((SplashAd) this.n).materialSkip(this.o);
        }
    }

    @Override // com.tianmu.c.b.d.g.b.c
    public void k() {
        KeyEvent.Callback callback = this.E;
        if (callback instanceof IViewLifecycleCallbacks) {
            ((IViewLifecycleCallbacks) callback).onViewRefreshed();
        }
    }

    @Override // com.tianmu.c.b.d.g.b.c
    public void l() {
        super.l();
        c();
    }

    @Override // com.tianmu.c.b.d.g.b.c
    public void m() {
        super.m();
        Map<String, V> map = this.m;
        if (map != 0 && map.containsKey(((SplashAdInfo) this.o).getKey())) {
            ((com.tianmu.c.b.d.g.a) this.m.get(((SplashAdInfo) this.o).getKey())).i();
        }
        f();
    }

    public void o() {
        Map<String, V> map = this.m;
        if (map == 0 || !map.containsKey(((SplashAdInfo) this.o).getKey())) {
            return;
        }
        com.tianmu.c.b.d.g.a aVar = (com.tianmu.c.b.d.g.a) this.m.get(((SplashAdInfo) this.o).getKey());
        aVar.setClosePosition(getCloseBtnPosition());
        aVar.k();
        View view = this.E;
        if (view instanceof ViewGroup) {
            h1.a((ViewGroup) view, aVar);
        }
    }

    @Override // com.tianmu.c.d.g
    public void setSmRemainTime(long j) {
        if (j >= getCountDownTime()) {
            this.q = 0L;
        }
        if (j >= 0) {
            this.q = j;
        }
        com.tianmu.c.j.f a2 = r.L().a(((SplashAd) this.n).getPosId());
        if (a2 != null) {
            long k = a2.k();
            long j2 = this.q;
            if (k == j2) {
                long j3 = j2 + 200;
                this.q = j3;
                if (j3 >= getCountDownTime()) {
                    this.q = 0L;
                }
            }
        }
    }

    @Override // com.tianmu.biz.listener.f
    public void a() {
        a(ErrorConfig.AD_FAILED_AD_RENDER_EXCEPTION, ErrorConfig.MSG_AD_FAILED_AD_RENDER_EXCEPTION);
    }

    @Override // com.tianmu.biz.listener.f
    public void b() {
        ((SplashAdInfo) this.o).resetKeyPosition();
        if (!this.F) {
            this.F = true;
            try {
                if (this.E instanceof ViewGroup) {
                    h1.a((ViewGroup) this.E, (com.tianmu.c.b.d.g.a) this.m.get(((SplashAdInfo) this.o).getKeys().get(0)));
                    return;
                }
                return;
            } catch (Exception unused) {
            }
        }
        a(ErrorConfig.AD_FAILED_AD_RENDER_UNKNOWN_EXCEPTION, ErrorConfig.MSG_AD_FAILED_AD_RENDER_UNKNOWN_EXCEPTION);
    }

    public void a(int i, String str) {
        AD ad = this.n;
        if (ad != 0) {
            ((SplashAd) ad).onAdFailed(new TianmuError(i, str));
        }
    }

    @Override // com.tianmu.c.d.g
    public void a(boolean z) {
        try {
            String nextKey = ((SplashAdInfo) this.o).getNextKey();
            Map<String, V> map = this.m;
            if (map == 0 || !map.containsKey(nextKey)) {
                if (z) {
                    a(ErrorConfig.AD_GIVE_POLISH_IMAGE_ERROR, ErrorConfig.MSG_AD_GIVE_POLISH_IMAGE_ERROR);
                } else {
                    a(ErrorConfig.AD_FAILED_AD_RENDER_EXCEPTION, ErrorConfig.MSG_AD_FAILED_AD_RENDER_EXCEPTION);
                }
            } else if (this.E instanceof ViewGroup) {
                com.tianmu.c.b.d.g.a aVar = (com.tianmu.c.b.d.g.a) this.m.get(nextKey);
                aVar.setClosePosition(getCloseBtnPosition());
                aVar.k();
                h1.a((ViewGroup) this.E, aVar);
                aVar.i();
            }
        } catch (Exception unused) {
            a(ErrorConfig.AD_FAILED_AD_RENDER_UNKNOWN_EXCEPTION, ErrorConfig.MSG_AD_FAILED_AD_RENDER_UNKNOWN_EXCEPTION);
        }
    }
}
