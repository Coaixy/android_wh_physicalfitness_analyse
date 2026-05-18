package com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.JProtect;
import com.bytedance.msdk.adapter.ks.KsSplashLoader;
import com.bytedance.msdk.adapter.ks.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.ks.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.ks.base.proto.MediationBaseAdBridge;
import com.bytedance.msdk.adapter.ks.base.utils.MediationApiLog;
import com.bytedance.msdk.adapter.ks.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private final KsSplashLoader f4223a;
    private boolean b;

    public class a extends MediationBaseAdBridge {

        /* renamed from: a, reason: collision with root package name */
        KsLoadManager.SplashScreenAdListener f4225a;
        private KsSplashScreenAd c;

        public a(MediationAdSlotValueSet mediationAdSlotValueSet, Function function) {
            super(mediationAdSlotValueSet, function);
            this.f4225a = new KsLoadManager.SplashScreenAdListener() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.m.a.4
                @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                public void onError(int i, String str) {
                    MediationApiLog.i("TMe", "KsSplashLoader load  onError");
                    m.this.f4223a.notifyAdFailed(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                public void onRequestResult(int i) {
                }

                @Override // com.kwad.sdk.api.KsLoadManager.SplashScreenAdListener
                public void onSplashScreenAdLoad(@Nullable KsSplashScreenAd ksSplashScreenAd) {
                    MediationApiLog.i("TMe", "KsSplashLoader load  onSplashScreenAdLoad ksSplashScreenAd:" + ksSplashScreenAd);
                    if (ksSplashScreenAd == null) {
                        m.this.f4223a.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "ksSplashScreenAd is null");
                        return;
                    }
                    a.this.c = ksSplashScreenAd;
                    if (m.this.f4223a.isClientBidding()) {
                        double ecpm = ksSplashScreenAd.getECPM();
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
                    a.this.setExpress();
                    MediationApiLog.i("KsRewardLoader", "load success");
                    KsSplashLoader ksSplashLoader = m.this.f4223a;
                    a aVar2 = a.this;
                    ksSplashLoader.notifyAdSuccess(aVar2, aVar2.mGMAd);
                }
            };
        }

        private String c() {
            return m.this.b ? d() : e();
        }

        private String d() {
            try {
                return (String) n.a(new Callable<String>() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.m.a.5
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public String call() {
                        return a.this.e();
                    }
                }).get(500L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String e() {
            Object obj;
            try {
                KsSplashScreenAd ksSplashScreenAd = this.c;
                if (ksSplashScreenAd == null || (obj = ksSplashScreenAd.getMediaExtraInfo().get(KSUtil.REQUEST_ID)) == null) {
                    return null;
                }
                return obj.toString();
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.msdk.adapter.ks.base.proto.AdnAdapterBaseFunction
        public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
            if (i == 6152) {
                MediationApiLog.i("TMe", "KsSplashLoader showSplashAd");
                ViewGroup viewGroup = (ViewGroup) MediationValueUtil.objectValue(sparseArray.get(20060), ViewGroup.class, null);
                if (viewGroup != null) {
                    a(viewGroup);
                }
            } else if (i != 6154) {
                if (i == 6161) {
                    MediationApiLog.i("TMe", "KsSplashLoader showMinWindow");
                    Rect rect = (Rect) MediationValueUtil.objectValue(sparseArray.get(20067), Rect.class, null);
                    if (rect != null) {
                        a(rect);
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
                        return (T) c();
                    }
                    if (i == 8142) {
                        if (o.a(this.c)) {
                            Map map = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                            MediationApiLog.i("-------ks_bid_win --------- map = " + map);
                            if (map != null) {
                                long a2 = o.a((Map<String, Object>) map);
                                long b = o.b((Map<String, Object>) map);
                                MediationApiLog.i("-------ks_bid_win --------- bidEcpm = " + a2 + " loseBidEcpm = " + b);
                                KsSplashScreenAd ksSplashScreenAd = this.c;
                                if (ksSplashScreenAd != null) {
                                    ksSplashScreenAd.setBidEcpm(a2, b);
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
            }
            return (T) MediationValueUtil.checkClassType(cls);
        }

        public Integer b() {
            try {
                Integer num = (Integer) n.a(new Callable<Integer>() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.m.a.3
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Integer call() {
                        return a.this.a();
                    }
                }).get(500L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    return num;
                }
                return 4;
            } catch (Exception e) {
                e.printStackTrace();
                return 4;
            }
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
        public Integer isReadyStatus() {
            return m.this.b ? b() : a();
        }

        @Override // com.bytedance.msdk.adapter.ks.base.proto.MediationBaseAdBridge
        public void onDestroy() {
            if (this.c != null) {
                this.c = null;
            }
        }

        @Override // com.bykv.vk.openvk.api.proto.Bridge
        public ValueSet values() {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(ViewGroup viewGroup) {
            View view;
            KsSplashScreenAd ksSplashScreenAd = this.c;
            if (ksSplashScreenAd == null || viewGroup == null || (view = ksSplashScreenAd.getView(viewGroup.getContext(), new KsSplashScreenAd.SplashScreenAdInteractionListener() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.m.a.2
                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onAdClicked() {
                    MediationApiLog.i("TMe", "KsSplashLoader onAdClicked");
                    if (a.this.mGMAd != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 1009);
                        sparseArray.put(-99999985, Void.class);
                        a.this.mGMAd.apply(sparseArray);
                    }
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onAdShowEnd() {
                    MediationApiLog.i("TMe", "KsSplashLoader onAdShowEnd");
                    if (a.this.mGMAd != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 1011);
                        sparseArray.put(-99999985, Void.class);
                        a.this.mGMAd.apply(sparseArray);
                    }
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onAdShowError(int i, String str) {
                    MediationApiLog.i("TMe", "KsSplashLoader onAdShowError");
                    if (a.this.mGMAd != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 1017);
                        sparseArray.put(-99999985, Void.class);
                        sparseArray.put(8014, Integer.valueOf(i));
                        sparseArray.put(8015, str);
                        a.this.mGMAd.apply(sparseArray);
                    }
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onAdShowStart() {
                    MediationApiLog.i("TMe", "KsSplashLoader onAdShowStart");
                    if (a.this.mGMAd != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 1008);
                        sparseArray.put(-99999985, Void.class);
                        a.this.mGMAd.apply(sparseArray);
                    }
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onDownloadTipsDialogCancel() {
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onDownloadTipsDialogDismiss() {
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onDownloadTipsDialogShow() {
                }

                @Override // com.kwad.sdk.api.KsSplashScreenAd.SplashScreenAdInteractionListener
                public void onSkippedAd() {
                    MediationApiLog.i("TMe", "KsSplashLoader onSkippedAd");
                    if (a.this.mGMAd != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 1019);
                        sparseArray.put(-99999985, Void.class);
                        a.this.mGMAd.apply(sparseArray);
                    }
                }
            })) == null) {
                return;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        }

        private void b(final ViewGroup viewGroup) {
            n.b(new Runnable() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.m.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.c(viewGroup);
                }
            });
        }

        public Integer a() {
            KsSplashScreenAd ksSplashScreenAd = this.c;
            return Integer.valueOf((ksSplashScreenAd == null || !ksSplashScreenAd.isAdEnable()) ? 4 : 2);
        }

        public void a(Rect rect) {
        }

        public void a(ViewGroup viewGroup) {
            b(viewGroup);
        }

        @JProtect
        public void a(KsScene ksScene) {
            MediationApiLog.i("TMe", "KsSplashLoader loadAd");
            KsAdSDK.getLoadManager().loadSplashScreenAd(ksScene, this.f4225a);
        }
    }

    public m(KsSplashLoader ksSplashLoader) {
        this.f4223a = ksSplashLoader;
    }

    public void a(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet) {
        boolean a2 = o.a(this.f4223a, mediationAdSlotValueSet);
        this.b = a2;
        if (a2) {
            n.a(new Runnable() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.m.1
                @Override // java.lang.Runnable
                public void run() {
                    m.this.a(mediationAdSlotValueSet);
                    n.a(getClass().getName(), context.getApplicationContext());
                }
            });
        } else {
            a(mediationAdSlotValueSet);
        }
    }

    public void a(MediationAdSlotValueSet mediationAdSlotValueSet) {
        MediationApiLog.i("TMe", "KsSplashLoader realLoader adnId:" + this.f4223a.getAdnId());
        try {
            new a(mediationAdSlotValueSet, this.f4223a.getGMBridge()).a(new KsScene.Builder(Long.valueOf(this.f4223a.getAdnId()).longValue()).build());
        } catch (Exception unused) {
            this.f4223a.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "代码位不合法");
        }
    }
}
