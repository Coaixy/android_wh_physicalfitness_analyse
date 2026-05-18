package com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.JProtect;
import com.bytedance.msdk.adapter.ks.KsInterstitialLoader;
import com.bytedance.msdk.adapter.ks.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.ks.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.ks.base.proto.MediationBaseAdBridge;
import com.bytedance.msdk.adapter.ks.base.utils.MediationApiLog;
import com.bytedance.msdk.adapter.ks.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final KsInterstitialLoader f4202a;
    private boolean b;

    public class a extends MediationBaseAdBridge {

        /* renamed from: a, reason: collision with root package name */
        KsLoadManager.InterstitialAdListener f4204a;
        private KsInterstitialAd c;
        private boolean d;

        public a(MediationAdSlotValueSet mediationAdSlotValueSet, Function function) {
            super(mediationAdSlotValueSet, function);
            this.f4204a = new KsLoadManager.InterstitialAdListener() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.j.a.3
                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                @JProtect
                public void onError(int i, String str) {
                    MediationApiLog.i("TMe", "ks_KsInterstitialLoader onError");
                    j.this.f4202a.notifyAdFailed(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                @JProtect
                public void onInterstitialAdLoad(@Nullable List<KsInterstitialAd> list) {
                    if (list == null || list.size() == 0) {
                        j.this.f4202a.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "暂无广告");
                        return;
                    }
                    MediationApiLog.i("TMe", "ks_KsInterstitialLoader onInterstitialAdLoad");
                    a.this.c = list.get(0);
                    a.this.setExpress();
                    if (j.this.f4202a.isClientBidding()) {
                        double ecpm = a.this.c.getECPM();
                        a aVar = a.this;
                        if (ecpm <= 0.0d) {
                            ecpm = 0.0d;
                        }
                        aVar.setCpm(ecpm);
                    }
                    if (a.this.mGMAd != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 8140);
                        sparseArray.put(-99999985, Void.class);
                        sparseArray.put(8059, Integer.valueOf(o.a(a.this.c.getInteractionType())));
                        a.this.mGMAd.apply(sparseArray);
                    }
                    KsInterstitialLoader ksInterstitialLoader = j.this.f4202a;
                    a aVar2 = a.this;
                    ksInterstitialLoader.notifyAdSuccess(aVar2, aVar2.mGMAd);
                    a.this.c.setAdInteractionListener(new KsInterstitialAd.AdInteractionListener() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.j.a.3.1
                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onAdClicked() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onAdClicked");
                            if (a.this.mGMAd != null) {
                                SparseArray<Object> sparseArray2 = new SparseArray<>();
                                sparseArray2.put(-99999987, 1009);
                                sparseArray2.put(-99999985, Void.class);
                                a.this.mGMAd.apply(sparseArray2);
                            }
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onAdClosed() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onAdClosed");
                            a.this.c();
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onAdShow() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onAdShow");
                            if (a.this.mGMAd != null) {
                                SparseArray<Object> sparseArray2 = new SparseArray<>();
                                sparseArray2.put(-99999987, 1008);
                                sparseArray2.put(-99999985, Void.class);
                                a.this.mGMAd.apply(sparseArray2);
                            }
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onPageDismiss() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onPageDismiss");
                            a.this.c();
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onSkippedAd() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onSkippedAd");
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onVideoPlayEnd() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onVideoPlayEnd");
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onVideoPlayError(int i, int i2) {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onVideoPlayError");
                        }

                        @Override // com.kwad.sdk.api.KsInterstitialAd.AdInteractionListener
                        public void onVideoPlayStart() {
                            MediationApiLog.i("TMe", "ks_KsInterstitialLoader onVideoPlayStart");
                        }
                    });
                }

                @Override // com.kwad.sdk.api.KsLoadManager.InterstitialAdListener
                public void onRequestResult(int i) {
                }
            };
        }

        private String d() {
            return j.this.b ? e() : f();
        }

        private String e() {
            try {
                return (String) n.a(new Callable<String>() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.j.a.4
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public String call() {
                        return a.this.f();
                    }
                }).get(500L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String f() {
            Object obj;
            try {
                KsInterstitialAd ksInterstitialAd = this.c;
                if (ksInterstitialAd == null || (obj = ksInterstitialAd.getMediaExtraInfo().get(KSUtil.REQUEST_ID)) == null) {
                    return null;
                }
                return obj.toString();
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.msdk.adapter.ks.base.proto.AdnAdapterBaseFunction
        public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
            if (i == 8113) {
                Activity activity = (Activity) MediationValueUtil.objectValue(sparseArray.get(20033), Activity.class, null);
                if (activity != null) {
                    c(activity);
                }
            } else if (i == 8109) {
                onDestroy();
            } else {
                if (i == 8120) {
                    return (T) Boolean.valueOf(hasDestroyed());
                }
                if (i == 8121) {
                    return (T) isReadyStatusForProto2(isReadyStatus(), sparseArray, cls);
                }
                if (i == 8147) {
                    return (T) d();
                }
                if (i == 8142) {
                    if (o.a(this.c)) {
                        Map map = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                        MediationApiLog.i("-------ks_bid_win --------- map = " + map);
                        if (map != null) {
                            long a2 = o.a((Map<String, Object>) map);
                            long b = o.b((Map<String, Object>) map);
                            MediationApiLog.i("-------ks_bid_win --------- bidEcpm = " + a2 + " loseBidEcpm = " + b);
                            KsInterstitialAd ksInterstitialAd = this.c;
                            if (ksInterstitialAd != null) {
                                ksInterstitialAd.setBidEcpm(a2, b);
                            }
                        }
                    }
                } else if (i == 8144 && o.b(this.c)) {
                    Map map2 = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                    MediationApiLog.i("-------ks_bid_lose --------- map = " + map2);
                    if (map2 != null) {
                        int c = o.c(map2);
                        int d = o.d(map2);
                        int e = o.e(map2);
                        String f = o.f(map2);
                        MediationApiLog.i("-------ks_bid_lose --------- bidEcpm = " + d + " failureCode = " + c);
                        if (this.c != null) {
                            AdExposureFailedReason adExposureFailedReason = new AdExposureFailedReason();
                            adExposureFailedReason.setWinEcpm(d);
                            adExposureFailedReason.setAdnType(e);
                            adExposureFailedReason.setAdnName(f);
                            this.c.reportAdExposureFailed(c, adExposureFailedReason);
                        }
                    }
                }
            }
            return (T) MediationValueUtil.checkClassType(cls);
        }

        public void b() {
            n.b(new Runnable() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.j.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a();
                }
            });
        }

        @Override // com.bykv.vk.openvk.api.proto.Caller
        public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
            return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
        }

        @Override // com.bytedance.msdk.adapter.ks.base.proto.MediationBaseAdBridge
        public boolean hasDestroyed() {
            return this.c == null;
        }

        @Override // com.bytedance.msdk.adapter.ks.base.proto.MediationBaseAdBridge
        public void onDestroy() {
            if (j.this.b) {
                b();
            } else {
                a();
            }
        }

        @Override // com.bykv.vk.openvk.api.proto.Bridge
        public ValueSet values() {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            if (this.d) {
                return;
            }
            this.d = true;
            if (this.mGMAd != null) {
                SparseArray<Object> sparseArray = new SparseArray<>();
                sparseArray.put(-99999987, 1014);
                sparseArray.put(-99999985, Void.class);
                this.mGMAd.apply(sparseArray);
            }
        }

        public void b(final Activity activity) {
            n.b(new Runnable() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.j.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(activity);
                }
            });
        }

        public void a() {
            KsInterstitialAd ksInterstitialAd = this.c;
            if (ksInterstitialAd != null) {
                ksInterstitialAd.setAdInteractionListener(null);
                this.c = null;
            }
        }

        public void c(Activity activity) {
            if (j.this.b) {
                b(activity);
            } else {
                a(activity);
            }
        }

        @JProtect
        public void a(Activity activity) {
            if (this.c != null) {
                this.c.showInterstitialAd(activity, new KsVideoPlayConfig.Builder().videoSoundEnable(!isMuted()).build());
            }
        }

        @JProtect
        public void a(KsScene ksScene) {
            MediationApiLog.i("TMe", "ks_KsInterstitialLoader loadAd");
            KsAdSDK.getLoadManager().loadInterstitialAd(ksScene, this.f4204a);
        }
    }

    public j(KsInterstitialLoader ksInterstitialLoader) {
        this.f4202a = ksInterstitialLoader;
    }

    public void a(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet) {
        boolean a2 = o.a(this.f4202a, mediationAdSlotValueSet);
        this.b = a2;
        if (a2) {
            n.a(new Runnable() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.a(mediationAdSlotValueSet);
                    n.a(getClass().getName(), context);
                }
            });
        } else {
            a(mediationAdSlotValueSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MediationAdSlotValueSet mediationAdSlotValueSet) {
        try {
            new a(mediationAdSlotValueSet, this.f4202a.getGMBridge()).a(new KsScene.Builder(Long.valueOf(this.f4202a.getAdnId()).longValue()).build());
        } catch (Exception unused) {
            this.f4202a.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "代码位不合法");
        }
    }
}
