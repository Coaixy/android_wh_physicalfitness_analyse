package com.kwad.components.ad.nativead;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.nativead.b;
import com.kwad.components.ad.nativead.monitor.NativeAdMonitor;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.widget.a;
import com.kwad.components.core.widget.c;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.core.AbstractKsNativeAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.KsLiveInfo;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.NativeAdExtraDataImpl;
import com.kwad.sdk.l;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.bx;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.wrapper.m;
import com.life.humanaction.staisport.Constants;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends AbstractKsNativeAd implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener, com.kwad.components.core.internal.api.a {
    private Vibrator hh;
    private AdInfo mAdInfo;
    private final AdResultData mAdResultData;

    @NonNull
    private AdTemplate mAdTemplate;

    @Nullable
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private volatile bx mTimerHelper;
    private b.c oM;
    private b.e oN;
    private boolean oS;

    @Nullable
    private KsNativeAd.AdInteractionListener oT;
    private f oU;
    private e oV;

    @Nullable
    private KsNativeAd.VideoPlayListener oW;
    private com.kwad.components.ad.nativead.e.a pa;
    private com.kwad.components.ad.nativead.c.a pb;
    private boolean pd;
    private boolean oX = false;
    private com.kwad.components.core.internal.api.c bz = new com.kwad.components.core.internal.api.c();
    private int oY = 0;
    private int oZ = 0;
    private KsNativeAd.VideoPlayListener pe = new KsNativeAd.VideoPlayListener() { // from class: com.kwad.components.ad.nativead.d.10
        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayComplete() {
            if (d.this.oW != null) {
                d.this.oW.onVideoPlayComplete();
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayError(int i, int i2) {
            if (d.this.oW != null) {
                d.this.oW.onVideoPlayError(i, i2);
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayPause() {
            if (d.this.oW != null) {
                try {
                    d.this.oW.onVideoPlayPause();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayReady() {
            if (d.this.oW != null) {
                try {
                    d.this.oW.onVideoPlayReady();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayResume() {
            if (d.this.oW != null) {
                try {
                    d.this.oW.onVideoPlayResume();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayStart() {
            if (d.this.oW != null) {
                d.this.oW.onVideoPlayStart();
            }
        }
    };
    private a pf = new a() { // from class: com.kwad.components.ad.nativead.d.2
        @Override // com.kwad.components.ad.nativead.d.a
        public final void ft() {
            if (d.this.oT != null) {
                d.this.oT.onAdShow(d.this);
            }
        }

        @Override // com.kwad.components.ad.nativead.d.a
        public final boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
            if (d.this.oT == null) {
                return false;
            }
            try {
                return d.this.oT.handleDownloadDialog(onClickListener);
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                return false;
            }
        }

        @Override // com.kwad.components.ad.nativead.d.a
        public final void m(View view) {
            if (d.this.oT != null) {
                d.this.oT.onAdClicked(new FrameLayout(m.eL(view.getContext())), d.this);
            }
        }

        @Override // com.kwad.components.ad.nativead.d.a
        public final void onDownloadTipsDialogDismiss() {
            if (d.this.oT != null) {
                try {
                    d.this.oT.onDownloadTipsDialogDismiss();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // com.kwad.components.ad.nativead.d.a
        public final void onDownloadTipsDialogShow() {
            if (d.this.oT != null) {
                try {
                    d.this.oT.onDownloadTipsDialogShow();
                } catch (Throwable unused) {
                }
            }
        }
    };

    public interface a {
        void ft();

        boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener);

        void m(View view);

        void onDownloadTipsDialogDismiss();

        void onDownloadTipsDialogShow();
    }

    public d(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        this.mAdTemplate = r;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(r);
        this.mAdInfo = eM;
        if (com.kwad.sdk.core.response.b.a.aJ(eM)) {
            com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate);
            this.mApkDownloadHelper = dVar;
            dVar.setOnShowListener(this);
            this.mApkDownloadHelper.setOnDismissListener(this);
            this.mApkDownloadHelper.a(new d.a() { // from class: com.kwad.components.ad.nativead.d.1
                @Override // com.kwad.components.core.e.d.d.a
                public final boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
                    return d.this.pf.handleDownloadDialog(onClickListener);
                }
            });
        }
        KSImageLoader.preloadImage(com.kwad.sdk.core.response.b.a.Q(this.mAdInfo), this.mAdTemplate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Vibrator F(Context context) {
        if (this.hh == null) {
            this.hh = (Vibrator) context.getSystemService("vibrator");
        }
        return this.hh;
    }

    private static int[] S(int i) {
        int i2;
        int i3 = 0;
        if (i == 3 || i == 4) {
            i2 = 1;
        } else if (i == 5 || i == 6) {
            i2 = 0;
            i3 = 1;
        } else {
            i2 = 0;
        }
        return new int[]{i % 2 == 0 ? 2 : 1, i3, i2};
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    /* renamed from: fq, reason: merged with bridge method [inline-methods] */
    public com.kwad.components.core.internal.api.d getVideoCoverImage() {
        AdInfo.AdMaterialInfo.MaterialFeature aZ = com.kwad.sdk.core.response.b.a.aZ(this.mAdInfo);
        if (TextUtils.isEmpty(aZ.coverUrl)) {
            return null;
        }
        return new com.kwad.components.core.internal.api.d(aZ.width, aZ.height, aZ.coverUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fr() {
        try {
            NativeAdExtraDataImpl nativeAdExtraDataImpl = this.mAdTemplate.mAdScene.nativeAdExtraData;
            this.oY = nativeAdExtraDataImpl.showLiveStatus;
            this.oZ = nativeAdExtraDataImpl.showLiveStyle;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fs() {
        int i = this.mAdInfo.status;
        return (i == 2 || i == 3) ? false : true;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final boolean enableRotate() {
        AdMatrixInfo.RotateInfo dI = com.kwad.sdk.core.response.b.b.dI(this.mAdTemplate);
        return dI != null && dI.enable;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getActionDescription() {
        return com.kwad.sdk.core.response.b.a.aI(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAdDescription() {
        return com.kwad.sdk.core.response.b.a.ay(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAdSource() {
        return com.kwad.sdk.core.response.b.a.aH(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAdSourceLogoUrl(int i) {
        AdInfo adInfo = this.mAdInfo;
        if (adInfo == null) {
            return null;
        }
        return i != 1 ? adInfo.adBaseInfo.adMarkIcon : adInfo.adBaseInfo.adGrayMarkIcon;
    }

    @Override // com.kwad.components.core.internal.api.a
    @NonNull
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppDownloadCountDes() {
        return com.kwad.sdk.core.response.b.a.aD(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppIconUrl() {
        return com.kwad.sdk.core.response.b.a.ct(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppName() {
        return com.kwad.sdk.core.response.b.a.az(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppPackageName() {
        return com.kwad.sdk.core.response.b.a.aC(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final long getAppPackageSize() {
        return com.kwad.sdk.core.response.b.a.bN(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppPrivacyUrl() {
        return com.kwad.sdk.core.response.b.a.bL(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final float getAppScore() {
        return com.kwad.sdk.core.response.b.a.aE(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getAppVersion() {
        return com.kwad.sdk.core.response.b.a.bM(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getCorporationName() {
        return com.kwad.sdk.core.response.b.a.bG(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.b.a.aV(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final List<KsImage> getImageList() {
        ArrayList arrayList = new ArrayList();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        int bi = com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
        if (bi == 2 || bi == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : eM.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                    arrayList.add(new com.kwad.components.core.internal.api.d(materialFeature.width, materialFeature.height, materialFeature.materialUrl));
                }
            }
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.b.a.aU(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getIntroductionInfo() {
        return com.kwad.sdk.core.response.b.a.bJ(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getIntroductionInfoUrl() {
        return com.kwad.sdk.core.response.b.a.bK(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final KsLiveInfo getLiveInfo() {
        if (com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPi)) {
            return com.kwad.sdk.core.response.b.e.fd(this.mAdTemplate);
        }
        return null;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public final Map<String, Object> getMediaExtraInfo() {
        HashMap hashMap = new HashMap();
        if (com.kwad.sdk.core.config.e.JK()) {
            hashMap.put(KSUtil.REQUEST_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return hashMap;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getPermissionInfo() {
        return com.kwad.sdk.core.response.b.a.bH(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final String getPermissionInfoUrl() {
        return com.kwad.sdk.core.response.b.a.bI(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getProductName() {
        return com.kwad.sdk.core.response.b.a.aB(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    @Nullable
    public final View getRotateView(Context context) {
        if (this.pa == null) {
            com.kwad.components.ad.nativead.e.a aVar = new com.kwad.components.ad.nativead.e.a(context);
            this.pa = aVar;
            aVar.fT();
            NativeAdMonitor.fA();
            NativeAdMonitor.fz();
        }
        return this.pa;
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final Bitmap getSdkLogo() {
        return BitmapFactory.decodeResource(ServiceProvider.getContext().getResources(), R.drawable.ksad_sdk_logo);
    }

    public final synchronized bx getTimerHelper() {
        try {
            if (this.mTimerHelper == null) {
                this.mTimerHelper = new bx();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mTimerHelper;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoDuration() {
        return com.kwad.sdk.core.response.b.a.N(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoHeight() {
        if (com.kwad.sdk.core.response.b.a.cW(this.mAdInfo)) {
            return 1280;
        }
        return com.kwad.sdk.core.response.b.a.aZ(this.mAdInfo).videoHeight;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getVideoUrl() {
        return com.kwad.sdk.core.response.b.a.M(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final View getVideoView2(Context context, boolean z) {
        if (context == null || !l.Gq().Fw()) {
            return null;
        }
        return getVideoView2(context, new KsAdVideoPlayConfig.Builder().videoSoundEnable(z).build());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoWidth() {
        return com.kwad.sdk.core.response.b.a.cW(this.mAdInfo) ? Constants.previewHeight : com.kwad.sdk.core.response.b.a.aZ(this.mAdInfo).videoWidth;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.pf.onDownloadTipsDialogDismiss();
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        a aVar = this.pf;
        if (aVar != null) {
            aVar.onDownloadTipsDialogShow();
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void pauseVideo() {
        f fVar = this.oU;
        if (fVar != null) {
            fVar.setPlayState(2);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, KsNativeAd.AdInteractionListener adInteractionListener) {
        registerViewForInteraction((Activity) null, viewGroup, list, adInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdVideoPlayEnd() {
        com.kwad.sdk.core.adlog.c.cq(getAdTemplate());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdVideoPlayStart() {
        com.kwad.sdk.core.adlog.c.cp(getAdTemplate());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setDownloadListener(KsAppDownloadListener ksAppDownloadListener) {
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar == null || ksAppDownloadListener == null) {
            return;
        }
        dVar.b(ksAppDownloadListener);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.oW = videoPlayListener;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void startVideo() {
        f fVar = this.oU;
        if (fVar != null) {
            fVar.setPlayState(1);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void stopVideo() {
        f fVar = this.oU;
        if (fVar != null) {
            fVar.setPlayState(3);
        }
    }

    @Override // com.kwad.components.core.internal.api.a
    public final boolean supportPushAd() {
        return true;
    }

    private void c(ViewGroup viewGroup) {
        AdTemplate adTemplate;
        try {
            Context wrapContextIfNeed = m.wrapContextIfNeed(viewGroup.getContext());
            if (!(viewGroup instanceof FrameLayout) || (adTemplate = this.mAdTemplate) == null || !com.kwad.sdk.core.response.b.b.dz(adTemplate) || this.pd) {
                return;
            }
            com.kwad.components.ad.nativead.c.a aVar = new com.kwad.components.ad.nativead.c.a(wrapContextIfNeed);
            this.pb = aVar;
            aVar.setAdInteractionListener(this.pf);
            this.pb.a(this.mAdResultData, this.mApkDownloadHelper);
            viewGroup.addView(this.pb);
            this.pd = true;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static com.kwad.components.core.widget.c d(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof com.kwad.components.core.widget.c) {
                return (com.kwad.components.core.widget.c) childAt;
            }
        }
        return null;
    }

    private static void e(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof com.kwad.components.core.widget.a) {
                viewGroup.removeView(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final View view) {
        if (com.kwad.sdk.core.response.b.a.am(this.mAdInfo) || com.kwad.sdk.core.response.b.b.du(this.mAdTemplate)) {
            float dv = com.kwad.sdk.core.response.b.b.dv(this.mAdTemplate);
            if (dv <= 0.0f) {
                dv = com.kwad.sdk.core.response.b.a.an(this.mAdInfo);
            }
            this.oN = new b.e() { // from class: com.kwad.components.ad.nativead.d.8
                @Override // com.kwad.components.ad.nativead.b.e
                public final boolean b(final double d) {
                    if ((d.this.pb != null && d.this.pb.fN() && !d.this.pb.fM()) || !d.this.fs() || !b.bY()) {
                        return false;
                    }
                    com.kwad.components.core.e.d.a.a(new a.C0705a(m.wrapContextIfNeed(view.getContext())).aF(d.this.mAdTemplate).b(d.this.mApkDownloadHelper).az(false).a(new a.b() { // from class: com.kwad.components.ad.nativead.d.8.1
                        @Override // com.kwad.components.core.e.d.a.b
                        public final void onAdClicked() {
                            com.kwad.sdk.core.adlog.c.a(d.this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dS(157).j(d), (JSONObject) null);
                            d.this.pf.m(view);
                        }
                    }));
                    by.a(view.getContext(), d.this.F(view.getContext()));
                    return true;
                }
            };
            b.fo().a(dv, view, this.oN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final View view) {
        AdMatrixInfo.RotateInfo dI = com.kwad.sdk.core.response.b.b.dI(this.mAdTemplate);
        if (dI == null || !dI.enable) {
            return;
        }
        this.oM = new b.c() { // from class: com.kwad.components.ad.nativead.d.9
            @Override // com.kwad.components.ad.nativead.b.c
            public final boolean s(final String str) {
                if (d.this.pb != null && d.this.pb.fO() && !d.this.pb.fM()) {
                    return false;
                }
                if (!cb.r(view, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !d.this.fs() || !b.bY()) {
                    return false;
                }
                com.kwad.components.core.e.d.a.a(new a.C0705a(m.wrapContextIfNeed(view.getContext())).aF(d.this.mAdTemplate).b(d.this.mApkDownloadHelper).az(false).a(new a.b() { // from class: com.kwad.components.ad.nativead.d.9.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        com.kwad.sdk.core.adlog.c.a(d.this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dS(161).ed(str), (JSONObject) null);
                        d.this.pf.m(view);
                    }
                }));
                by.a(view.getContext(), d.this.F(view.getContext()));
                return true;
            }
        };
        b.fo().a(dI, view.getContext(), this.oM);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list, KsNativeAd.AdInteractionListener adInteractionListener) {
        NativeAdMonitor.a(viewGroup, 1);
        this.oT = adInteractionListener;
        b(viewGroup);
        a(activity, viewGroup, list);
        c(viewGroup);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        com.kwad.sdk.core.adlog.c.m(adTemplate, j2);
    }

    public static /* synthetic */ boolean b(d dVar, al.a aVar) {
        return c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(al.a aVar) {
        return com.kwad.sdk.utils.b.a(aVar, com.kwad.sdk.core.response.b.a.X(this.mAdInfo));
    }

    private void b(final ViewGroup viewGroup) {
        if (!this.oS) {
            this.oS = true;
            com.kwad.sdk.commercial.convert.c.cc(this.mAdTemplate);
        }
        if (!com.kwad.sdk.core.config.e.Kb() && com.kwad.sdk.core.config.e.Ka() >= 0.0f) {
            e(viewGroup);
            com.kwad.components.core.widget.a aVar = new com.kwad.components.core.widget.a(viewGroup.getContext(), viewGroup);
            NativeAdMonitor.a(viewGroup, 2);
            aVar.setViewCallback(new a.InterfaceC0751a() { // from class: com.kwad.components.ad.nativead.d.6
                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void ac() {
                    com.kwad.components.ad.i.b.fY().a(d.this);
                    if (d.this.pb != null) {
                        d.this.pb.setVisibility(0);
                    }
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void ad() {
                    try {
                        long WX = d.this.getTimerHelper().WX();
                        if (d.this.mAdTemplate.mPvReported && d.this.oX) {
                            com.kwad.sdk.core.adlog.c.a(d.this.mAdTemplate, WX, (JSONObject) null);
                            d.this.oX = false;
                        }
                        if (com.kwad.sdk.core.response.b.a.cX(d.this.mAdInfo)) {
                            com.kwad.sdk.core.adlog.c.p(d.this.mAdTemplate, ((int) WX) / 1000);
                        }
                        d.this.bz.i(d.this);
                        b.fo().a(d.this.oN);
                        b.fo().a(d.this.oM);
                        com.kwad.components.ad.i.b.fY().b(d.this);
                        if (d.this.pb != null) {
                            d.this.pb.setVisibility(8);
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void ay() {
                    try {
                        if (d.this.mAdTemplate.mPvReported && d.this.oX) {
                            com.kwad.sdk.core.adlog.c.a(d.this.mAdTemplate, d.this.getTimerHelper().WX(), (JSONObject) null);
                            d.this.oX = false;
                            b.fo().a(d.this.oN);
                            b.fo().a(d.this.oM);
                            b.fo().D(viewGroup.getContext());
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void c(View view) {
                    if (!d.this.mAdTemplate.mPvReported) {
                        d.this.pf.ft();
                        d.this.fr();
                        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                        bVar.z(viewGroup.getHeight(), viewGroup.getWidth());
                        if (com.kwad.sdk.core.response.b.a.cW(d.this.mAdInfo)) {
                            a.C0779a c0779a = new a.C0779a();
                            c0779a.showLiveStyle = d.this.oZ;
                            c0779a.showLiveStatus = d.this.oY;
                            bVar.b(c0779a);
                        }
                        com.kwad.components.core.t.b.wE().a(d.this.mAdTemplate, null, bVar);
                        if (d.this.enableRotate()) {
                            com.kwad.sdk.core.adlog.c.b(d.this.mAdTemplate, 184, (JSONObject) null);
                        }
                        NativeAdMonitor.a(viewGroup, 4);
                    }
                    if (!d.this.oX) {
                        d.this.k(view);
                        d.this.l(view);
                        d.this.getTimerHelper().startTiming();
                        d.this.bz.h(d.this);
                    }
                    b.fo().N(viewGroup.getContext());
                    d.this.oX = true;
                }

                @Override // com.kwad.components.core.widget.a.InterfaceC0751a
                public final void onWindowFocusChanged(boolean z) {
                    ViewGroup viewGroup2;
                    if (!z || (viewGroup2 = viewGroup) == null) {
                        return;
                    }
                    viewGroup2.getWidth();
                }
            });
            viewGroup.addView(aVar);
            aVar.zL();
            return;
        }
        com.kwad.components.core.widget.c d = d(viewGroup);
        if (d == null) {
            d = new com.kwad.components.core.widget.c(viewGroup.getContext(), viewGroup);
            viewGroup.addView(d);
        }
        d.setViewCallback(new c.a() { // from class: com.kwad.components.ad.nativead.d.7
            @Override // com.kwad.components.core.widget.c.a
            public final void fu() {
                if (!d.this.mAdTemplate.mPvReported) {
                    d.this.pf.ft();
                }
                d.this.fr();
                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                bVar.z(viewGroup.getHeight(), viewGroup.getWidth());
                if (com.kwad.sdk.core.response.b.a.cW(d.this.mAdInfo)) {
                    a.C0779a c0779a = new a.C0779a();
                    c0779a.showLiveStyle = d.this.oZ;
                    c0779a.showLiveStatus = d.this.oY;
                    bVar.b(c0779a);
                }
                com.kwad.components.core.t.b.wE().a(d.this.mAdTemplate, null, bVar);
                com.kwad.sdk.commercial.convert.c.cd(d.this.mAdTemplate);
            }
        });
        d.setNeedCheckingShow(true);
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    @Nullable
    public final View getVideoView2(Context context, @Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl;
        if (context == null || !l.Gq().Fw()) {
            return null;
        }
        try {
            Context wrapContextIfNeed = m.wrapContextIfNeed(context);
            if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
                kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            } else {
                kSAdVideoPlayConfigImpl = new KSAdVideoPlayConfigImpl();
            }
            if (com.kwad.sdk.core.response.b.a.cW(this.mAdInfo)) {
                return a(wrapContextIfNeed, kSAdVideoPlayConfigImpl);
            }
            return b(wrapContextIfNeed, kSAdVideoPlayConfigImpl);
        } catch (Throwable th) {
            RuntimeException runtimeException = new RuntimeException("getVideoView fail--context:" + context.getClass().getName() + "--classloader:" + context.getClassLoader().getClass().getName());
            if (l.Gq().Ft()) {
                runtimeException.addSuppressed(th);
                com.kwad.components.core.d.a.reportSdkCaughtException(runtimeException);
                return null;
            }
            throw th;
        }
    }

    private void a(@Nullable Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list) {
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            a(activity, viewGroup, 0, it.next(), false);
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(Activity activity, @NonNull ViewGroup viewGroup, @NonNull Map<View, Integer> map, KsNativeAd.AdInteractionListener adInteractionListener) {
        NativeAdMonitor.a(viewGroup, 1);
        this.oT = adInteractionListener;
        b(viewGroup);
        a(activity, viewGroup, map);
        c(viewGroup);
    }

    private void a(@Nullable Activity activity, @NonNull ViewGroup viewGroup, @NonNull Map<View, Integer> map) {
        for (View view : map.keySet()) {
            if (map.get(view) != null) {
                a(activity, viewGroup, map.get(view).intValue(), view, true);
            }
        }
    }

    private static boolean c(al.a aVar) {
        return (Math.abs(aVar.Vv() - aVar.Vx()) < 20) && (Math.abs(aVar.Vw() - aVar.Vy()) < 20);
    }

    private void a(final Activity activity, @NonNull final ViewGroup viewGroup, int i, final View view, final boolean z) {
        final al.a aVar = new al.a();
        if (view == null) {
            return;
        }
        final int[] S = S(i);
        if (view instanceof f) {
            ((f) view).g(S[1], S[2]);
        } else {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.nativead.d.3
                private int[] ph = new int[2];

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        aVar.H(viewGroup.getWidth(), viewGroup.getHeight());
                        viewGroup.getLocationOnScreen(this.ph);
                        aVar.j(Math.abs(motionEvent.getRawX() - this.ph[0]), Math.abs(motionEvent.getRawY() - this.ph[1]));
                    } else if (action == 1) {
                        aVar.k(Math.abs(motionEvent.getRawX() - this.ph[0]), Math.abs(motionEvent.getRawY() - this.ph[1]));
                        if (com.kwad.sdk.utils.b.g(aVar)) {
                            if (S[2] != 1 && d.this.b(aVar)) {
                                view.setPressed(false);
                                d.this.a(activity, view2, aVar, S[0], z, 153);
                            }
                            return true;
                        }
                        if (S[1] != 1 && com.kwad.sdk.core.config.e.Ji()) {
                            if (d.b(d.this, aVar)) {
                                d.this.a(activity, view2, aVar, S[0], z, 0);
                            }
                            return true;
                        }
                    }
                    return false;
                }
            });
            view.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.nativead.d.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int[] iArr = S;
                    if (iArr[1] != 0) {
                        return;
                    }
                    d.this.a(activity, view2, aVar, iArr[0], z, 0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@Nullable Activity activity, final View view, final al.a aVar, int i, boolean z, final int i2) {
        long playDuration;
        com.kwad.components.ad.nativead.d.a aVar2;
        IAdLivePlayModule iAdLivePlayModule;
        Context context = activity;
        if (activity == null) {
            context = view.getContext();
        }
        Context wrapContextIfNeed = m.wrapContextIfNeed(context);
        e eVar = this.oV;
        if (eVar != null && (iAdLivePlayModule = eVar.hZ) != null) {
            playDuration = iAdLivePlayModule.getPlayDuration();
        } else {
            f fVar = this.oU;
            playDuration = (fVar == null || (aVar2 = fVar.pz) == null) ? 0L : aVar2.getPlayDuration();
        }
        com.kwad.components.core.e.d.a.a(new a.C0705a(wrapContextIfNeed).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aG(i).as(true).A(playDuration).az(z).a(new a.b() { // from class: com.kwad.components.ad.nativead.d.5
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.sdk.core.adlog.c.a(d.this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().f(aVar).dS(i2), (JSONObject) null);
                d.this.pf.m(view);
            }
        }));
    }

    @Override // com.kwad.components.core.internal.api.a
    public final void b(com.kwad.components.core.internal.api.b bVar) {
        this.bz.b(bVar);
    }

    private View b(Context context, @NonNull KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl) {
        if (TextUtils.isEmpty(getVideoUrl())) {
            com.kwad.sdk.core.d.c.w("KsNativeAdControl", "videoUrl is empty");
            return null;
        }
        if (this.oU == null) {
            f fVar = new f(context);
            this.oU = fVar;
            fVar.setInnerAdInteractionListener(this.pf);
            this.oU.setVideoPlayListener(this.pe);
            this.oU.a(this.mAdTemplate, this.mApkDownloadHelper, kSAdVideoPlayConfigImpl);
        }
        return this.oU;
    }

    @Override // com.kwad.components.core.internal.api.a
    public final void a(com.kwad.components.core.internal.api.b bVar) {
        this.bz.a(bVar);
    }

    private View a(Context context, @NonNull KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl) {
        com.kwad.components.core.offline.a.c.a aVar = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
        if (aVar == null || !aVar.tt()) {
            return null;
        }
        if (this.oV == null) {
            e eVar = new e(context);
            this.oV = eVar;
            eVar.setInnerAdInteractionListener(this.pf);
            this.oV.setVideoPlayListener(this.pe);
            this.oV.a(context, this.mAdTemplate, this.mApkDownloadHelper, kSAdVideoPlayConfigImpl);
        }
        return this.oV;
    }
}
