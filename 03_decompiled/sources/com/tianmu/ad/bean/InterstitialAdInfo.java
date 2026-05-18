package com.tianmu.ad.bean;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.listener.InterstitialAdListener;
import com.tianmu.ad.model.ITianmuNativeVideoAd;
import com.tianmu.biz.activity.InterstitialActivity;
import com.tianmu.biz.bean.VideoAutoPlayType;
import com.tianmu.biz.utils.h1;
import com.tianmu.c.b.b.b;
import com.tianmu.c.j.i;
import com.tianmu.c.j.l;
import com.tianmu.c.r.a.e.a;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class InterstitialAdInfo extends b {
    private int A;
    private int B;
    private String C;
    private InterstitialAdListener x;
    private InterstitialAd y;
    private int z;

    public InterstitialAdInfo(l lVar, InterstitialAdListener interstitialAdListener, InterstitialAd interstitialAd, int i, com.tianmu.c.o.b bVar) {
        super(bVar);
        this.C = String.valueOf(hashCode());
        a(lVar);
        this.x = interstitialAdListener;
        this.y = interstitialAd;
        this.z = i;
    }

    @Override // com.tianmu.c.b.b.b
    public String a() {
        return "interstitial";
    }

    public int getAutoCloseSecond() {
        return this.B;
    }

    public View getMediaView(ViewGroup viewGroup) {
        return getMediaView(viewGroup, null, 0);
    }

    public String getPosId() {
        InterstitialAd interstitialAd = this.y;
        return interstitialAd == null ? "" : interstitialAd.getPosId();
    }

    public int getShowType() {
        InterstitialAd interstitialAd = this.y;
        if (interstitialAd == null || interstitialAd.getAdPosId() == null) {
            return 1;
        }
        return this.y.getAdPosId().f();
    }

    public int getSkipShowTIme() {
        return this.z;
    }

    public boolean isShowActionBar() {
        if (getAdData() != null) {
            try {
                if (TextUtils.isEmpty(getAdData().getTitle()) && TextUtils.isEmpty(getAdData().getDesc())) {
                    if (getAdData().j() != null) {
                        if (TextUtils.isEmpty(getAdData().j().d())) {
                            return true;
                        }
                    }
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public boolean isVideo() {
        return getAdData() != null && (getAdData() instanceof ITianmuNativeVideoAd) && getAdData().isVideo();
    }

    @Override // com.tianmu.c.b.b.b
    public void release() {
        super.release();
    }

    public void setAutoCloseSecond(int i) {
        this.B = i;
    }

    public void setShowDirection(int i) {
        this.A = i;
    }

    public void showInterstitial(Context context) {
        com.tianmu.c.p.l.a().a(this.C, this.x, this.y, this);
        if (hasShow()) {
            a(ErrorConfig.AD_ALREADY_SHOW_ERROR, ErrorConfig.MSG_AD_ALREADY_SHOW_ERROR);
            return;
        }
        if (isAvailable()) {
            e();
            if (context != null && getAdData() != null) {
                InterstitialActivity.start(context, this.C, this.A);
            }
            setHasShow(true);
        }
    }

    public View getMediaView(ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i) {
        h1.a(viewGroup, new View[0]);
        if (!isVideo() || getAdData() == null || !(getAdData() instanceof i)) {
            return null;
        }
        ((i) getAdData()).e(false);
        return ((i) getAdData()).getAdView(viewGroup.getContext(), new a(this.d), VideoAutoPlayType.DEFAULT_PLAY, layoutParams, i);
    }
}
