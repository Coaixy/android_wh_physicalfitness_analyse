package com.yfanads.android.adx.components.rewardvideo;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.byazt.pw.BaseConstants;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import com.yfanads.android.YFAdsConfig;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.api.AdVideoPlayConfig;
import com.yfanads.android.adx.components.base.BaseAppActivity;
import com.yfanads.android.adx.components.base.e;
import com.yfanads.android.adx.components.base.i;
import com.yfanads.android.adx.components.rewardvideo.AdxRewardVideoActivity;
import com.yfanads.android.adx.components.template.AdxRewardVideoTemplateData;
import com.yfanads.android.adx.core.impl.AbstractNativeAd;
import com.yfanads.android.adx.core.model.AdxImage;
import com.yfanads.android.adx.core.model.AdxNativeAd;
import com.yfanads.android.adx.model.SerializableMap;
import com.yfanads.android.adx.player.yfplayer.IPlayVideo;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.adx.service.d;
import com.yfanads.android.custom.view.CustomDialog;
import com.yfanads.android.custom.view.OnFeedClickListener;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.yfanads.android.libs.thirdpart.gson.Gson;
import com.yfanads.android.libs.thirdpart.gson.GsonBuilder;
import com.yfanads.android.libs.thirdpart.lottie.LottieAnimationView;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.libs.utils.YFOptional;
import com.yfanads.android.lifecycle.BFLifecycleListener;
import com.yfanads.android.lifecycle.LifecycleObserver;
import com.yfanads.android.model.FeedCom;
import com.yfanads.android.model.TemplateConf;
import com.yfanads.android.model.template.BaseTemplateData;
import com.yfanads.android.utils.ScreenUtil;
import com.yfanads.android.utils.ViewUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import defpackage.o00OOOOo;
import defpackage.oo0oOO0;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AdxRewardVideoActivity extends BaseAppActivity implements AdxNativeAd.AdInteractionListener, BFLifecycleListener {
    public static final /* synthetic */ int w = 0;
    public com.yfanads.android.adx.components.viewholder.b b;
    public AbstractNativeAd c;
    public b d;
    public c e;
    public com.yfanads.android.adx.components.rewardvideo.c f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public IPlayVideo k;
    public boolean l;
    public boolean m;
    public AdxRewardVideoTemplateData n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public Map<String, Object> u;
    public Gson v;

    public class a implements OnFeedClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TemplateConf f12464a;
        public final /* synthetic */ FeedCom b;

        public a(TemplateConf templateConf, FeedCom feedCom) {
            this.f12464a = templateConf;
            this.b = feedCom;
        }

        @Override // com.yfanads.android.custom.view.OnFeedClickListener
        public final void onDismiss() {
        }

        @Override // com.yfanads.android.custom.view.OnFeedClickListener
        public final void onTraceFeed() {
            AbstractNativeAd abstractNativeAd = AdxRewardVideoActivity.this.c;
            if (abstractNativeAd != null) {
                abstractNativeAd.traceData(this.f12464a, this.b, true);
            }
        }
    }

    public class b extends CountDownTimer {
        public b(long j) {
            super(j, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            AdxRewardVideoActivity adxRewardVideoActivity = AdxRewardVideoActivity.this;
            if (adxRewardVideoActivity.g != 0) {
                adxRewardVideoActivity.e();
                AdxRewardVideoActivity.this.b.a();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            AdxRewardVideoActivity.this.g = (int) (j / 1000);
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startShowCloseTimer onTick showCloseTime=" + AdxRewardVideoActivity.this.g);
            AdxRewardVideoActivity adxRewardVideoActivity = AdxRewardVideoActivity.this;
            if (adxRewardVideoActivity.g == 0) {
                adxRewardVideoActivity.e();
                AdxRewardVideoActivity.this.b.a();
            }
        }
    }

    public class c extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12466a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, String str) {
            super(j, 1000L);
            this.f12466a = str;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity CountDown finish " + AdxRewardVideoActivity.this.h);
            AdxRewardVideoActivity adxRewardVideoActivity = AdxRewardVideoActivity.this;
            if (adxRewardVideoActivity.h != 0) {
                adxRewardVideoActivity.i();
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            AdxRewardVideoActivity adxRewardVideoActivity = AdxRewardVideoActivity.this;
            int i = (int) (j / 1000);
            adxRewardVideoActivity.h = i;
            com.yfanads.android.adx.components.viewholder.b bVar = adxRewardVideoActivity.b;
            String format = String.format(this.f12466a, Integer.valueOf(i));
            bVar.s.setVisibility(0);
            bVar.t.setText(format);
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity CountDown time " + AdxRewardVideoActivity.this.h);
            AdxRewardVideoActivity adxRewardVideoActivity2 = AdxRewardVideoActivity.this;
            if (adxRewardVideoActivity2.h == 0) {
                adxRewardVideoActivity2.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        try {
            if (!this.o) {
                this.b.b();
                this.r = false;
            } else if (this.p) {
                d();
                c();
                i();
            } else {
                this.r = true;
                if (this.q) {
                    return;
                }
                c();
                this.b.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.b.v.setVisibility(0);
    }

    @Override // com.yfanads.android.adx.components.base.BaseAppActivity
    public final void a() {
    }

    @Override // com.yfanads.android.adx.components.base.BaseAppActivity
    public final void b() {
        ImageView imageView;
        Intent intent = getIntent();
        AbstractNativeAd abstractNativeAd = (AbstractNativeAd) intent.getParcelableExtra("nativeAds");
        this.c = abstractNativeAd;
        if (abstractNativeAd == null) {
            com.yfanads.android.adx.utils.a.b("AdxRewardVideoActivity initView nativeAds == null ");
            return;
        }
        TemplateConf templateConf = (TemplateConf) intent.getParcelableExtra("templateConf");
        FeedCom feedCom = (FeedCom) intent.getParcelableExtra("feedCom");
        SerializableMap serializableMap = (SerializableMap) getIntent().getParcelableExtra("data");
        if (serializableMap != null) {
            this.u = serializableMap.f12497a;
        }
        AdxRewardVideoTemplateData adxRewardVideoTemplateData = new AdxRewardVideoTemplateData();
        this.n = adxRewardVideoTemplateData;
        adxRewardVideoTemplateData.setConf(templateConf);
        boolean z = this.c.getMaterialType() == 1;
        AdxRewardVideoTemplateData adxRewardVideoTemplateData2 = this.n;
        this.s = adxRewardVideoTemplateData2.isActionOne();
        this.t = adxRewardVideoTemplateData2.isShake() || adxRewardVideoTemplateData2.isTwist();
        View inflate = LayoutInflater.from(this).inflate(R.layout.item_adx_reward_video, (ViewGroup) this.f12450a, true);
        getApplicationContext();
        com.yfanads.android.adx.components.viewholder.b bVar = new com.yfanads.android.adx.components.viewholder.b(inflate);
        this.b = bVar;
        AbstractNativeAd abstractNativeAd2 = this.c;
        AdxRewardVideoTemplateData adxRewardVideoTemplateData3 = this.n;
        adxRewardVideoTemplateData3.getClass();
        int dip2px = ScreenUtil.dip2px(this, 22.0f);
        TemplateConf templateConf2 = adxRewardVideoTemplateData3.conf;
        if (templateConf2 != null) {
            int i = templateConf2.cbs;
            if (i == 1) {
                dip2px = ScreenUtil.dip2px(this, 11.0f);
            } else if (i == 2) {
                dip2px = ScreenUtil.dip2px(this, 17.0f);
            } else if (i == 4) {
                dip2px = ScreenUtil.dip2px(this, 28.0f);
            } else if (i == 5) {
                dip2px = ScreenUtil.dip2px(this, 33.0f);
            }
        }
        TemplateConf templateConf3 = adxRewardVideoTemplateData3.conf;
        int i2 = templateConf3 != null ? templateConf3.cbp : 2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bVar.g.getLayoutParams();
        layoutParams.width = dip2px;
        layoutParams.height = dip2px;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bVar.s.getLayoutParams();
        if (i2 == 1) {
            layoutParams.addRule(20);
            layoutParams2.addRule(21);
        } else {
            layoutParams.addRule(21);
            layoutParams2.addRule(20);
        }
        bVar.g.setLayoutParams(layoutParams);
        bVar.s.setLayoutParams(layoutParams2);
        float clickRatio = adxRewardVideoTemplateData3.getClickRatio();
        int screenWidth = (int) (ScreenUtil.getScreenWidth(this) * clickRatio);
        int screenHeight = (int) (ScreenUtil.getScreenHeight(this) * clickRatio);
        com.yfanads.android.adx.utils.a.a("updateClickSize width = " + screenWidth + " , height = " + screenHeight + " , clickRatio " + clickRatio);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(screenWidth, screenHeight);
        layoutParams3.addRule(13);
        bVar.f.setLayoutParams(layoutParams3);
        bVar.u.setVisibility(z ? 8 : 0);
        bVar.v.setVisibility(z ? 8 : 0);
        bVar.c.setVisibility(z ? 0 : 8);
        bVar.a(abstractNativeAd2);
        adxRewardVideoTemplateData3.setAdx(true);
        adxRewardVideoTemplateData3.updAdLog(R.mipmap.yf_ad_logo);
        int i3 = adxRewardVideoTemplateData3.adLogo;
        if (i3 > 0 && (imageView = bVar.i) != null) {
            imageView.setImageResource(i3);
        }
        bVar.a(this, abstractNativeAd2);
        bVar.a(this, adxRewardVideoTemplateData3);
        bVar.n.setVisibility(adxRewardVideoTemplateData3.isShowBtn() ? 0 : 8);
        if (z) {
            if (this.c.getVideoCoverImage() == null || TextUtils.isEmpty(this.c.getVideoCoverImage().getImageUrl())) {
                ViewUtils.loadImageByLocal(R.mipmap.yf_ad_no_bg, this.b.b);
            } else {
                ViewUtils.loadBlurImage(this.c.getVideoCoverImage().getImageUrl(), this.b.b, 0);
            }
        } else if (YFListUtils.isEmpty(this.c.getImageList())) {
            ViewUtils.loadImageByLocal(R.mipmap.yf_ad_no_bg, this.b.b);
        } else {
            AdxImage adxImage = this.c.getImageList().get(0);
            if (adxImage == null || !adxImage.isValid() || TextUtils.isEmpty(adxImage.getImageUrl())) {
                ViewUtils.loadImageByLocal(R.mipmap.yf_ad_no_bg, this.b.b);
            } else {
                this.b.v.setVisibility(4);
                ViewUtils.loadBlurImage(adxImage.getImageUrl(), this.b.b, 20);
                ViewUtils.loadImage(adxImage.getImageUrl(), this.b.u, new ViewUtils.ViewImageCallback() { // from class: o0O00o00
                    @Override // com.yfanads.android.utils.ViewUtils.ViewImageCallback
                    public final void onResourceReady() {
                        AdxRewardVideoActivity.this.h();
                    }
                });
            }
        }
        a(templateConf, feedCom);
        a(z, this.b, this.n);
        AdxRewardVideoTemplateData adxRewardVideoTemplateData4 = this.n;
        try {
            int videoKeepTime = this.c.getVideoKeepTime();
            int videoDuration = this.c.getVideoDuration();
            int min = Math.min(videoKeepTime > 0 ? videoKeepTime : videoDuration > 0 ? videoDuration : 5, 30);
            this.h = min;
            TemplateConf templateConf4 = adxRewardVideoTemplateData4.conf;
            int i4 = templateConf4 != null ? templateConf4.cbst : 0;
            this.g = i4;
            if (i4 > min) {
                this.l = true;
            }
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity processTimeLogic receiveRewardTime=" + this.h + " ,showCloseTime=" + this.g);
        } catch (Exception e) {
            e.a(e, new StringBuilder("processTimeLogic "));
        }
        b(this.g);
        a(this.h);
        try {
            AbstractNativeAd abstractNativeAd3 = this.c;
            if (abstractNativeAd3 != null) {
                abstractNativeAd3.reStartInteraction();
            }
        } catch (Exception e2) {
            e.a(e2, new StringBuilder("reStartTwistOrShake "));
        }
        f();
    }

    public final void c() {
        if (this.f != null) {
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity cancelAfterClickTimer");
            this.f.cancel();
            this.f = null;
        }
    }

    public final void d() {
        c cVar = this.e;
        if (cVar != null) {
            cVar.cancel();
            this.e = null;
        }
    }

    public final void e() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.cancel();
            this.d = null;
        }
    }

    public final void f() {
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        AbstractNativeAd abstractNativeAd = this.c;
        AdxRewardVideoTemplateData adxRewardVideoTemplateData = this.n;
        bVar.getClass();
        if (com.yfanads.android.adx.components.viewholder.b.a(abstractNativeAd, adxRewardVideoTemplateData)) {
            com.yfanads.android.adx.utils.b.b.postDelayed(new Runnable() { // from class: o0oO0Ooo
                @Override // java.lang.Runnable
                public final void run() {
                    AdxRewardVideoActivity.this.g();
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
        return false;
    }

    public final void i() {
        String str;
        TemplateConf templateConf;
        AdxNativeAd.AdInteractionListener2 a2 = d.a.f12507a.a(com.yfanads.android.adx.service.a.REWARD);
        if (a2 instanceof AdxNativeAd.RewardAdInteractionListener) {
            AdxRewardVideoTemplateData adxRewardVideoTemplateData = this.n;
            boolean z = (adxRewardVideoTemplateData == null || (templateConf = adxRewardVideoTemplateData.conf) == null || templateConf.sv != 1) ? false : true;
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startReceiveRewardTimer onRewardVerify" + z);
            YFAdsConfig yFAdsConfig = YFAdsManager.getInstance().getYFAdsConfig();
            if (z) {
                if (this.v == null) {
                    this.v = new GsonBuilder().create();
                }
                HashMap hashMap = new HashMap();
                String a3 = a("adID");
                String a4 = a("adnAppID");
                String a5 = a("adnAdID");
                String a6 = a("adnID");
                hashMap.put("userExtra", this.v.toJson(this.u));
                hashMap.put("appID", yFAdsConfig.getAppId());
                hashMap.put("adID", a3);
                hashMap.put("adnAppID", a4);
                hashMap.put("adnAdID", a5);
                hashMap.put("adnID", a6);
                String a7 = a(YFAdsConst.USER_KEY);
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    byte[] digest = MessageDigest.getInstance("SHA-256").digest((a7 + BundleUtil.UNDERLINE_TAG + a3 + BundleUtil.UNDERLINE_TAG + (currentTimeMillis / 1000)).getBytes(StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : digest) {
                        String hexString = Integer.toHexString(b2 & 255);
                        if (hexString.length() == 1) {
                            sb.append('0');
                        }
                        sb.append(hexString);
                    }
                    str = sb.toString();
                } catch (Exception e) {
                    e.a(e, new StringBuilder("generateHash: "));
                    str = "";
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("userID", a7);
                hashMap2.put("timestamp", Long.valueOf(currentTimeMillis));
                hashMap2.put("transID", str);
                hashMap2.put(BaseConstants.EVENT_LABEL_EXTRA, hashMap);
                String encryptRSA = Util.encryptRSA(this.v.toJson(hashMap2), UrlConst.getRsaKey());
                String rewardDomain = UrlConst.getRewardDomain("/api/reward");
                HashMap hashMap3 = new HashMap();
                hashMap3.put("Accept-Encoding", Constants.CP_GZIP);
                UrlHttpUtil.postJson(rewardDomain, encryptRSA, hashMap3, new com.yfanads.android.adx.components.rewardvideo.b(this, a2));
            } else {
                ((AdxNativeAd.RewardAdInteractionListener) a2).onRewardVerify(true, "success");
            }
        }
        String string = getApplicationContext().getString(R.string.adx_received_rewards);
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        bVar.s.setVisibility(0);
        bVar.t.setText(string);
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onFinishAction isGreaterThanReceiveRewardTime=" + this.l);
        if (this.l) {
            e();
            d();
            this.g = 0;
            this.b.a();
        }
        com.yfanads.android.adx.components.viewholder.b bVar2 = this.b;
        bVar2.getClass();
        YFLog.debug("AdxRewardVideoViewHolder hideRewardDialogView");
        FrameLayout frameLayout = bVar2.w;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final void j() {
        IPlayVideo iPlayVideo = this.k;
        if (iPlayVideo != null) {
            iPlayVideo.pause();
        }
    }

    public final void k() {
        AdxNativeAd.AdInteractionListener2 a2;
        if (!this.i && (a2 = d.a.f12507a.a(com.yfanads.android.adx.service.a.REWARD)) != null) {
            a2.onAdClose(null);
        }
        this.i = true;
        AbstractNativeAd abstractNativeAd = this.c;
        if (abstractNativeAd != null) {
            abstractNativeAd.destroy(com.yfanads.android.adx.service.a.REWARD);
            this.c = null;
        }
        d();
        e();
        finish();
    }

    public final void l() {
        this.n.resetActivityStyle(BaseTemplateData.InteractiveStyle.CLICK_NOT_HAS_FINGER.getValue());
        AdxRewardVideoTemplateData adxRewardVideoTemplateData = this.n;
        this.s = adxRewardVideoTemplateData.isActionOne();
        this.t = adxRewardVideoTemplateData.isShake() || adxRewardVideoTemplateData.isTwist();
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        if (bVar != null) {
            bVar.a(this, this.n);
            LottieAnimationView lottieAnimationView = this.b.n;
            if (lottieAnimationView != null) {
                lottieAnimationView.setEnabled(true);
            }
        }
        YFOptional.ofNullable(this.c).ifPresentRun(new o00OOOOo());
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onActivityResult requestCode=" + i + " ,  resultCode=" + i2);
        if (i == 101 && i2 == 101) {
            try {
                AbstractNativeAd abstractNativeAd = this.c;
                if (abstractNativeAd != null) {
                    abstractNativeAd.reStartInteraction();
                }
            } catch (Exception e) {
                e.a(e, new StringBuilder("reStartTwistOrShake "));
            }
            b(this.g);
            a(this.h);
            IPlayVideo iPlayVideo = this.k;
            if (iPlayVideo != null) {
                iPlayVideo.reStart();
            }
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onAdClickedSuccess(boolean z, boolean z2, boolean z3) {
        YFLog.debug("AdxRewardVideoActivity onAdClickedSuccess" + z2);
        this.o = true;
        if (!z2) {
            try {
                AbstractNativeAd abstractNativeAd = this.c;
                if (abstractNativeAd != null) {
                    abstractNativeAd.stopInteraction();
                }
            } catch (Exception e) {
                e.a(e, new StringBuilder("stopTwistOrShake "));
            }
        }
        if (this.m) {
            return;
        }
        if (z2) {
            BaseAppActivity.a(this);
            return;
        }
        d();
        e();
        j();
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onAdHide() {
        d();
        e();
        j();
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onAdShakeCancel() {
        if (this.t && this.s) {
            l();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onAdShakeSuccess(boolean z, boolean z2, boolean z3) {
        this.o = true;
        boolean z4 = this.t && this.s;
        YFLog.debug("AdxRewardVideoActivity onAdShakeSuccess = " + z4);
        if (z4) {
            l();
        }
        if (z4 || (!z2 && !z3)) {
            try {
                AbstractNativeAd abstractNativeAd = this.c;
                if (abstractNativeAd != null) {
                    abstractNativeAd.stopInteraction();
                }
            } catch (Exception e) {
                e.a(e, new StringBuilder("stopTwistOrShake "));
            }
        }
        if (this.m) {
            return;
        }
        if (z2) {
            BaseAppActivity.a(this);
        } else {
            if (z3) {
                return;
            }
            d();
            e();
            j();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onAdShow() {
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onAdShow ");
        if (this.m) {
            j();
            return;
        }
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        if (bVar == null) {
            com.yfanads.android.adx.utils.a.a(" adxRewardHolder == null ");
            return;
        }
        CustomDialog customDialog = bVar.q;
        if (customDialog != null) {
            bVar.r = customDialog.isVisible();
        } else {
            bVar.r = false;
        }
        if (bVar.r) {
            j();
            return;
        }
        try {
            AbstractNativeAd abstractNativeAd = this.c;
            if (abstractNativeAd != null) {
                abstractNativeAd.reStartInteraction();
            }
        } catch (Exception e) {
            e.a(e, new StringBuilder("reStartTwistOrShake "));
        }
        b(this.g);
        a(this.h);
        IPlayVideo iPlayVideo = this.k;
        if (iPlayVideo != null) {
            iPlayVideo.reStart();
        }
        IPlayVideo iPlayVideo2 = this.k;
        if (iPlayVideo2 != null) {
            iPlayVideo2.reStart();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
    }

    @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
    public final void onBackToBackground() {
        AbstractNativeAd abstractNativeAd;
        AdxRewardVideoTemplateData adxRewardVideoTemplateData;
        this.q = true;
        if (!this.o || this.p || this.b == null || (abstractNativeAd = this.c) == null || (adxRewardVideoTemplateData = this.n) == null || !com.yfanads.android.adx.components.viewholder.b.a(abstractNativeAd, adxRewardVideoTemplateData)) {
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onBackToBackground  click " + this.o + " isCompleteExperience " + this.p);
            return;
        }
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onBackToBackground isClicked & needShowRewardDialogView");
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        AbstractNativeAd abstractNativeAd2 = this.c;
        AdxRewardVideoTemplateData adxRewardVideoTemplateData2 = this.n;
        bVar.getClass();
        if (com.yfanads.android.adx.components.viewholder.b.a(abstractNativeAd2, adxRewardVideoTemplateData2)) {
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startAfterClickTimer time=5");
            c();
            if (this.b == null) {
                com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity adxRewardHolder == null ,return");
                return;
            }
            if (this.f == null) {
                com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startAfterClickTimer - ");
                com.yfanads.android.adx.components.rewardvideo.c cVar = new com.yfanads.android.adx.components.rewardvideo.c(this, 5000L, new int[1]);
                this.f = cVar;
                cVar.start();
                com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startAfterClickTimer start");
            }
        }
    }

    @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
    public final void onBackToForeground() {
        this.q = false;
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onBackToForeground canShowExperienceDialog " + this.r);
        c();
        if (this.r) {
            this.b.b();
        }
    }

    @Override // com.yfanads.android.adx.components.base.BaseAppActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        LifecycleObserver.getInstance().registerLifecycleListener(this);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        k();
        LifecycleObserver.getInstance().unRegisterLifecycleListener(this);
        c();
        super.onDestroy();
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onDownloadTipsDismiss() {
        this.m = false;
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onDownloadTipsDismiss showCloseTime=" + this.g);
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onDownloadTipsDismiss receiveRewardTime=" + this.h);
        try {
            AbstractNativeAd abstractNativeAd = this.c;
            if (abstractNativeAd != null) {
                abstractNativeAd.reStartInteraction();
            }
        } catch (Exception e) {
            e.a(e, new StringBuilder("reStartTwistOrShake "));
        }
        b(this.g);
        a(this.h);
        IPlayVideo iPlayVideo = this.k;
        if (iPlayVideo != null) {
            iPlayVideo.reStart();
        }
        IPlayVideo iPlayVideo2 = this.k;
        if (iPlayVideo2 != null) {
            iPlayVideo2.reStart();
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onDownloadTipsShow() {
        this.m = true;
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onDownloadTipsShow ");
        e();
        d();
        j();
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onExposure(boolean z) {
        AdxNativeAd.AdInteractionListener2 a2 = d.a.f12507a.a(com.yfanads.android.adx.service.a.REWARD);
        if (a2 != null) {
            a2.onExposure(z);
        }
    }

    @Override // com.yfanads.android.adx.core.model.AdxNativeAd.AdInteractionListener
    public final void onHandleClick(boolean z) {
        YFLog.debug("AdxRewardVideoActivity onHandleClick");
        AdxNativeAd.AdInteractionListener2 a2 = d.a.f12507a.a(com.yfanads.android.adx.service.a.REWARD);
        if (a2 != null) {
            a2.onHandleClick(z);
        }
    }

    public static /* synthetic */ void a(View view) {
    }

    public final void a(final TemplateConf templateConf, final FeedCom feedCom) {
        this.b.g.setOnClickListener(new View.OnClickListener() { // from class: o0OoO00O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdxRewardVideoActivity.this.c(view);
            }
        });
        this.b.p.setOnClickListener(new View.OnClickListener() { // from class: o0O00O0o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdxRewardVideoActivity.this.a(templateConf, feedCom, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(TemplateConf templateConf, FeedCom feedCom, View view) {
        this.b.a(getFragmentManager(), new a(templateConf, feedCom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(View view) {
        if (com.yfanads.android.adx.utils.b.b()) {
            com.yfanads.android.adx.components.viewholder.b bVar = this.b;
            if (bVar != null) {
                CustomDialog customDialog = bVar.q;
                if (customDialog != null) {
                    bVar.r = customDialog.isVisible();
                } else {
                    bVar.r = false;
                }
                if (!bVar.r) {
                    com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity onClose receiveRewardTime=" + this.h);
                    int i = this.h;
                    if (i > 0) {
                        this.b.a(this, i, new d(this));
                        try {
                            AbstractNativeAd abstractNativeAd = this.c;
                            if (abstractNativeAd != null) {
                                abstractNativeAd.stopInteraction();
                            }
                        } catch (Exception e) {
                            e.a(e, new StringBuilder("stopTwistOrShake "));
                        }
                        e();
                        d();
                        IPlayVideo iPlayVideo = this.k;
                        if (iPlayVideo != null) {
                            iPlayVideo.pause();
                            return;
                        }
                        return;
                    }
                    k();
                    return;
                }
            }
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity adxRewardHolder == null or showDialog");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:4:0x0004, B:6:0x0011, B:9:0x0016, B:11:0x001a, B:14:0x001f, B:16:0x0023, B:20:0x0032, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:28:0x0048, B:29:0x004a, B:31:0x005a, B:33:0x005e, B:34:0x007d, B:36:0x00a5, B:38:0x00aa, B:41:0x00ba, B:43:0x0066, B:45:0x006a, B:46:0x0072, B:48:0x0076), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:4:0x0004, B:6:0x0011, B:9:0x0016, B:11:0x001a, B:14:0x001f, B:16:0x0023, B:20:0x0032, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:28:0x0048, B:29:0x004a, B:31:0x005a, B:33:0x005e, B:34:0x007d, B:36:0x00a5, B:38:0x00aa, B:41:0x00ba, B:43:0x0066, B:45:0x006a, B:46:0x0072, B:48:0x0076), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5 A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:4:0x0004, B:6:0x0011, B:9:0x0016, B:11:0x001a, B:14:0x001f, B:16:0x0023, B:20:0x0032, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:28:0x0048, B:29:0x004a, B:31:0x005a, B:33:0x005e, B:34:0x007d, B:36:0x00a5, B:38:0x00aa, B:41:0x00ba, B:43:0x0066, B:45:0x006a, B:46:0x0072, B:48:0x0076), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:4:0x0004, B:6:0x0011, B:9:0x0016, B:11:0x001a, B:14:0x001f, B:16:0x0023, B:20:0x0032, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:28:0x0048, B:29:0x004a, B:31:0x005a, B:33:0x005e, B:34:0x007d, B:36:0x00a5, B:38:0x00aa, B:41:0x00ba, B:43:0x0066, B:45:0x006a, B:46:0x0072, B:48:0x0076), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba A[Catch: Exception -> 0x002a, TRY_LEAVE, TryCatch #0 {Exception -> 0x002a, blocks: (B:4:0x0004, B:6:0x0011, B:9:0x0016, B:11:0x001a, B:14:0x001f, B:16:0x0023, B:20:0x0032, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:28:0x0048, B:29:0x004a, B:31:0x005a, B:33:0x005e, B:34:0x007d, B:36:0x00a5, B:38:0x00aa, B:41:0x00ba, B:43:0x0066, B:45:0x006a, B:46:0x0072, B:48:0x0076), top: B:3:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0066 A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:4:0x0004, B:6:0x0011, B:9:0x0016, B:11:0x001a, B:14:0x001f, B:16:0x0023, B:20:0x0032, B:22:0x003c, B:24:0x0040, B:26:0x0044, B:28:0x0048, B:29:0x004a, B:31:0x005a, B:33:0x005e, B:34:0x007d, B:36:0x00a5, B:38:0x00aa, B:41:0x00ba, B:43:0x0066, B:45:0x006a, B:46:0x0072, B:48:0x0076), top: B:3:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r5, com.yfanads.android.adx.components.viewholder.b r6, com.yfanads.android.adx.components.template.AdxRewardVideoTemplateData r7) {
        /*
            r4 = this;
            if (r6 == 0) goto Lca
            if (r7 == 0) goto Lca
            java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Exception -> L2a
            r0.<init>()     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r1 = r7.getActiveStyle()     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.SHAKE     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L31
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_SHAKE     // Catch: java.lang.Exception -> L2a
            if (r1 != r2) goto L16
            goto L31
        L16:
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.TWIST     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L2f
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_TWIST     // Catch: java.lang.Exception -> L2a
            if (r1 != r2) goto L1f
            goto L2f
        L1f:
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.SLIDE     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L2d
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_SLIDE     // Catch: java.lang.Exception -> L2a
            if (r1 != r2) goto L28
            goto L2d
        L28:
            r1 = 0
            goto L32
        L2a:
            r5 = move-exception
            goto Lc0
        L2d:
            r1 = 3
            goto L32
        L2f:
            r1 = 2
            goto L32
        L31:
            r1 = 1
        L32:
            r4.j = r1     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r1 = r7.getActiveStyle()     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L4a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_SHAKE     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L4a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_TWIST     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L4a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r2 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_NOT_HAS_FINGER     // Catch: java.lang.Exception -> L2a
            if (r1 == r2) goto L4a
            com.yfanads.android.model.template.BaseTemplateData$InteractiveStyle r1 = com.yfanads.android.model.template.BaseTemplateData.InteractiveStyle.CLICK_SLIDE     // Catch: java.lang.Exception -> L2a
        L4a:
            android.view.View r1 = r6.f     // Catch: java.lang.Exception -> L2a
            r2 = 4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2a
            r0.put(r1, r3)     // Catch: java.lang.Exception -> L2a
            boolean r1 = r7.isWholeClick()     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L66
            android.widget.FrameLayout r1 = r6.w     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L7d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2a
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L2a
            goto L7d
        L66:
            android.widget.FrameLayout r1 = r6.w     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L72
            o0O00O r3 = new o0O00O     // Catch: java.lang.Exception -> L2a
            r3.<init>()     // Catch: java.lang.Exception -> L2a
            r1.setOnClickListener(r3)     // Catch: java.lang.Exception -> L2a
        L72:
            android.widget.ImageView r1 = r6.y     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L7d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2a
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L2a
        L7d:
            android.view.View r1 = r6.o     // Catch: java.lang.Exception -> L2a
            int r2 = r4.j     // Catch: java.lang.Exception -> L2a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2a
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.libs.thirdpart.lottie.LottieAnimationView r1 = r6.m     // Catch: java.lang.Exception -> L2a
            int r2 = r4.j     // Catch: java.lang.Exception -> L2a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2a
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.libs.thirdpart.lottie.LottieAnimationView r1 = r6.n     // Catch: java.lang.Exception -> L2a
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L2a
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L2a
            boolean r1 = r7.isActionClickType()     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.libs.thirdpart.lottie.LottieAnimationView r2 = r6.n     // Catch: java.lang.Exception -> L2a
            if (r2 == 0) goto La8
            r2.setEnabled(r1)     // Catch: java.lang.Exception -> L2a
        La8:
            if (r5 == 0) goto Lba
            android.view.View r5 = r6.e     // Catch: java.lang.Exception -> L2a
            o0O00OO r1 = new o0O00OO     // Catch: java.lang.Exception -> L2a
            r1.<init>()     // Catch: java.lang.Exception -> L2a
            r5.setOnClickListener(r1)     // Catch: java.lang.Exception -> L2a
            com.yfanads.android.adx.core.impl.AbstractNativeAd r5 = r4.c     // Catch: java.lang.Exception -> L2a
            r4.a(r6, r5, r0, r7)     // Catch: java.lang.Exception -> L2a
            goto Lca
        Lba:
            com.yfanads.android.adx.core.impl.AbstractNativeAd r5 = r4.c     // Catch: java.lang.Exception -> L2a
            r4.a(r6, r5, r0, r7)     // Catch: java.lang.Exception -> L2a
            goto Lca
        Lc0:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "registerViewForInteraction "
            r6.<init>(r7)
            com.yfanads.android.adx.components.base.e.a(r5, r6)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.components.rewardvideo.AdxRewardVideoActivity.a(boolean, com.yfanads.android.adx.components.viewholder.b, com.yfanads.android.adx.components.template.AdxRewardVideoTemplateData):void");
    }

    public final void a(final com.yfanads.android.adx.components.viewholder.b bVar, final AbstractNativeAd abstractNativeAd, HashMap hashMap, AdxRewardVideoTemplateData adxRewardVideoTemplateData) {
        abstractNativeAd.registerViewForInteraction(this, com.yfanads.android.adx.service.a.REWARD, bVar.f12458a, hashMap, new AdxNativeAd.InteractionConf(adxRewardVideoTemplateData.isAutoClick(), adxRewardVideoTemplateData), this);
        bVar.u.post(new Runnable() { // from class: o0O00OOO
            @Override // java.lang.Runnable
            public final void run() {
                AdxRewardVideoActivity.a(AdxNativeAd.this, bVar);
            }
        });
    }

    public static /* synthetic */ void a(AdxNativeAd adxNativeAd, com.yfanads.android.adx.components.viewholder.b bVar) {
        int videoWidth = adxNativeAd.getVideoWidth();
        int videoHeight = adxNativeAd.getVideoHeight();
        int width = bVar.u.getWidth();
        int height = bVar.u.getHeight();
        YFLog.info("AdxRewardVideoActivity w" + width + "|h" + height + "|vw" + videoWidth + "|vh" + videoHeight);
        i.a(bVar.u, width, height, videoWidth, videoHeight);
    }

    public final void a(i iVar, AbstractNativeAd abstractNativeAd, HashMap hashMap, AdxRewardVideoTemplateData adxRewardVideoTemplateData) {
        if (abstractNativeAd != null) {
            abstractNativeAd.registerViewForInteraction(this, com.yfanads.android.adx.service.a.REWARD, iVar.f12458a, hashMap, new AdxNativeAd.InteractionConf(adxRewardVideoTemplateData.isAutoClick(), adxRewardVideoTemplateData), this);
            com.yfanads.android.adx.components.viewholder.b bVar = this.b;
            AdxImage videoCoverImage = abstractNativeAd.getVideoCoverImage();
            bVar.getClass();
            if (videoCoverImage != null && !TextUtils.isEmpty(videoCoverImage.getImageUrl())) {
                bVar.d.setVisibility(0);
                ViewUtils.loadImage(videoCoverImage.getImageUrl(), bVar.d);
            }
            IPlayVideo videoView2 = abstractNativeAd.getVideoView2(this, new AdVideoPlayConfig.Builder().videoAutoPlayType(1).videoSoundEnable(!adxRewardVideoTemplateData.isMute()).build());
            this.k = videoView2;
            if (videoView2 == null) {
                com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivityplayVideo == null");
            } else {
                abstractNativeAd.setVideoPlayListener(new com.yfanads.android.adx.components.rewardvideo.a(this, iVar, abstractNativeAd, videoView2.getView()));
            }
        }
    }

    public final void a(AbstractNativeAd abstractNativeAd) {
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        if (bVar != null) {
            bVar.d.setVisibility(0);
            int width = this.b.c.getWidth();
            int height = this.b.c.getHeight();
            YFLog.high("RewardVideo onVideoPlayComplete width " + width + " , height = " + height);
            if (abstractNativeAd != null) {
                if (abstractNativeAd.getEndVideoCoverImage() != null && !TextUtils.isEmpty(abstractNativeAd.getEndVideoCoverImage().getImageUrl())) {
                    ViewUtils.loadImage(abstractNativeAd.getEndVideoCoverImage().getImageUrl(), this.b.d);
                } else {
                    ImageView imageView = this.b.d;
                    Objects.requireNonNull(imageView);
                    abstractNativeAd.getEndVideoBitmap(new oo0oOO0(imageView), width, height);
                }
            }
            this.b.a();
            e();
            this.g = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AbstractNativeAd abstractNativeAd, i iVar, View view) {
        int width;
        int videoWidth = abstractNativeAd.getVideoWidth();
        int videoHeight = abstractNativeAd.getVideoHeight();
        if (videoWidth > 0 && videoHeight > 0) {
            if (iVar.c.getWidth() == 0) {
                width = c.a.f12505a.c;
            } else {
                width = iVar.c.getWidth();
            }
            ViewUtils.setViewSize(this.b.c, width, (int) (width / (videoWidth / videoHeight)));
            YFLog.debug("AdxRewardVideoActivity onVideoPlayStart width " + width + " , videoHeight = " + videoHeight + " , videoWidth = " + videoWidth);
        }
        if (view == null || view.getParent() != null) {
            return;
        }
        this.b.c.removeAllViews();
        this.b.c.addView(view);
    }

    public final void a(long j) {
        String string;
        AbstractNativeAd abstractNativeAd;
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startReceiveRewardTimer time=" + j);
        d();
        if (this.b == null) {
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity adxRewardHolder == null");
            return;
        }
        if (j > 0 && this.e == null) {
            AdxRewardVideoTemplateData adxRewardVideoTemplateData = this.n;
            if (adxRewardVideoTemplateData != null && (abstractNativeAd = this.c) != null && com.yfanads.android.adx.components.viewholder.b.a(abstractNativeAd, adxRewardVideoTemplateData)) {
                string = getApplicationContext().getString(R.string.adx_jump_experience_reward_tips);
                com.yfanads.android.adx.components.viewholder.b bVar = this.b;
                String format = String.format(string, Long.valueOf(j));
                bVar.s.setVisibility(0);
                bVar.t.setText(format);
            } else {
                string = getApplicationContext().getString(R.string.adx_jump_receive_reward_tips);
                com.yfanads.android.adx.components.viewholder.b bVar2 = this.b;
                String format2 = String.format(string, Long.valueOf(j));
                bVar2.s.setVisibility(0);
                bVar2.t.setText(format2);
            }
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startReceiveRewardTimer time=" + j);
            c cVar = new c(j * 1000, string);
            this.e = cVar;
            cVar.start();
            return;
        }
        String string2 = getApplicationContext().getString(R.string.adx_received_rewards);
        com.yfanads.android.adx.components.viewholder.b bVar3 = this.b;
        bVar3.s.setVisibility(0);
        bVar3.t.setText(string2);
    }

    public final void b(final AbstractNativeAd abstractNativeAd, final i iVar, final View view) {
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        if (bVar != null) {
            bVar.d.setVisibility(8);
            iVar.c.post(new Runnable() { // from class: o0O00oO0
                @Override // java.lang.Runnable
                public final void run() {
                    AdxRewardVideoActivity.this.a(abstractNativeAd, iVar, view);
                }
            });
        }
    }

    public final void b(long j) {
        com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity startShowCloseTimer time=" + j);
        e();
        com.yfanads.android.adx.components.viewholder.b bVar = this.b;
        if (bVar == null) {
            com.yfanads.android.adx.utils.a.a("AdxRewardVideoActivity adxRewardHolder == null");
            return;
        }
        if (j > 0 && this.d == null) {
            b bVar2 = new b(j * 1000);
            this.d = bVar2;
            bVar2.start();
            return;
        }
        bVar.a();
    }

    public final String a(String str) {
        Map<String, Object> map;
        try {
            map = this.u;
        } catch (Exception e) {
            e.a(e, new StringBuilder("getValue "));
        }
        if (map != null && !map.isEmpty()) {
            Object remove = this.u.remove(str);
            if (remove instanceof String) {
                return (String) remove;
            }
            return "";
        }
        return "";
    }
}
