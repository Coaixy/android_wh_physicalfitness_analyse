package com.miui.zeus.mimo.sdk.ad.banner;

import android.app.Activity;
import android.os.Handler;
import android.view.ViewGroup;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.miui.zeus.mimo.sdk.BannerAd;
import com.miui.zeus.mimo.sdk.ad.banner.BannerUIController;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.v6;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class BannerAdImpl extends BaseAdImpl implements BannerUIController.e {
    public static final String u = null;
    public BannerUIController l;
    public BannerAd.BannerLoadListener m;
    public Handler n;
    public a o;
    public BannerAd.BannerInteractionListener p;
    public boolean q = true;
    public int r;
    public long s;
    public long t;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS), this});
        }
    }

    static {
        NCall.IV(new Object[]{319});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(long j) {
        NCall.IV(new Object[]{320, this, Long.valueOf(j)});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR), this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void f() {
        NCall.IV(new Object[]{326, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void g() {
        NCall.IV(new Object[]{327, this});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void h() {
        NCall.IV(new Object[]{328, this});
    }

    public final void i() {
        NCall.IV(new Object[]{329, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerInteractionListener
    public void onAdClick() {
        NCall.IV(new Object[]{330, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerInteractionListener
    public void onAdDismiss() {
        NCall.IV(new Object[]{331, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerInteractionListener
    public void onAdShow() {
        NCall.IV(new Object[]{332, this});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerInteractionListener
    public void onRenderFail(int i, String str) {
        NCall.IV(new Object[]{333, this, Integer.valueOf(i), str});
    }

    @Override // com.miui.zeus.mimo.sdk.BannerAd.BannerInteractionListener
    public void onRenderSuccess() {
        NCall.IV(new Object[]{Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_SEI), this});
    }

    public void a(Activity activity, ViewGroup viewGroup, float f, BannerAd.BannerInteractionListener bannerInteractionListener) {
        NCall.IV(new Object[]{321, this, activity, viewGroup, Float.valueOf(f), bannerInteractionListener});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void b(v6 v6Var) {
        NCall.IV(new Object[]{325, this, v6Var});
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdImpl
    public void a(MimoAdInfo mimoAdInfo) {
        NCall.IV(new Object[]{322, this, mimoAdInfo});
    }

    public void a(MimoAdError mimoAdError, h4 h4Var, boolean z) {
        NCall.IV(new Object[]{323, this, mimoAdError, h4Var, Boolean.valueOf(z)});
    }
}
