package com.GGvw.GGvw.GGvw.GGvw;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.JProtect;
import com.bytedance.msdk.adapter.gdt.GdtInterstitialLoader;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.gdt.base.proto.MediationBaseAdBridge;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationApiLog;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.comm.util.AdError;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j extends MediationBaseAdBridge {

    /* renamed from: a, reason: collision with root package name */
    UnifiedInterstitialADListener f1754a;
    private UnifiedInterstitialAD b;
    private final MediationAdSlotValueSet c;
    private final GdtInterstitialLoader d;
    private boolean e;

    public j(MediationAdSlotValueSet mediationAdSlotValueSet, Function function, GdtInterstitialLoader gdtInterstitialLoader) {
        super(mediationAdSlotValueSet, function);
        this.f1754a = new UnifiedInterstitialADListener() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.5
            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @JProtect
            public void onADClicked() {
                MediationApiLog.i("TMe", "GdtInterstitialLoader onADClicked");
                if (j.this.mGMAd != null) {
                    SparseArray<Object> sparseArray = new SparseArray<>();
                    sparseArray.put(-99999987, 1009);
                    sparseArray.put(-99999985, Void.class);
                    j.this.mGMAd.apply(sparseArray);
                }
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @JProtect
            public void onADClosed() {
                MediationApiLog.i("TMe", "GdtInterstitialLoader onADClosed");
                if (j.this.mGMAd != null) {
                    SparseArray<Object> sparseArray = new SparseArray<>();
                    sparseArray.put(-99999987, 1014);
                    sparseArray.put(-99999985, Void.class);
                    j.this.mGMAd.apply(sparseArray);
                }
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @JProtect
            public void onADExposure() {
                MediationApiLog.i("TMe", "GdtInterstitialLoader onADExposure");
                if (j.this.mGMAd != null) {
                    SparseArray<Object> sparseArray = new SparseArray<>();
                    sparseArray.put(-99999987, 1008);
                    sparseArray.put(-99999985, Void.class);
                    j.this.mGMAd.apply(sparseArray);
                }
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @JProtect
            public void onADLeftApplication() {
                MediationApiLog.i("TMe", "GdtInterstitialLoader onADLeftApplication");
                if (j.this.mGMAd != null) {
                    SparseArray<Object> sparseArray = new SparseArray<>();
                    sparseArray.put(-99999987, 1016);
                    sparseArray.put(-99999985, Void.class);
                    j.this.mGMAd.apply(sparseArray);
                }
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @JProtect
            public void onADOpened() {
                MediationApiLog.i("TMe", "GdtInterstitialLoader onADOpened");
                if (j.this.mGMAd != null) {
                    SparseArray<Object> sparseArray = new SparseArray<>();
                    sparseArray.put(-99999987, 1015);
                    sparseArray.put(-99999985, Void.class);
                    j.this.mGMAd.apply(sparseArray);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x008e  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @com.bytedance.JProtect
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onADReceive() {
                /*
                    r4 = this;
                    java.lang.String r0 = "GdtInterstitialLoader onADReceive"
                    java.lang.String r1 = "TMe"
                    com.bytedance.msdk.adapter.gdt.base.utils.MediationApiLog.i(r1, r0)
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.bytedance.msdk.adapter.gdt.GdtInterstitialLoader r0 = com.GGvw.GGvw.GGvw.GGvw.j.a(r0)
                    boolean r0 = r0.isClientBidding()
                    if (r0 == 0) goto L50
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.qq.e.ads.interstitial2.UnifiedInterstitialAD r2 = com.GGvw.GGvw.GGvw.GGvw.j.b(r0)
                    int r2 = r2.getECPM()
                    r3 = -1
                    if (r2 == r3) goto L2c
                    com.GGvw.GGvw.GGvw.GGvw.j r2 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.qq.e.ads.interstitial2.UnifiedInterstitialAD r2 = com.GGvw.GGvw.GGvw.GGvw.j.b(r2)
                    int r2 = r2.getECPM()
                    double r2 = (double) r2
                    goto L2e
                L2c:
                    r2 = 0
                L2e:
                    r0.setCpm(r2)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r2 = "GdtInterstitialLoader GDT_clientBidding 插屏 返回的 cpm价格："
                    r0.append(r2)
                    com.GGvw.GGvw.GGvw.GGvw.j r2 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.qq.e.ads.interstitial2.UnifiedInterstitialAD r2 = com.GGvw.GGvw.GGvw.GGvw.j.b(r2)
                    int r2 = r2.getECPM()
                    r0.append(r2)
                L48:
                    java.lang.String r0 = r0.toString()
                    com.bytedance.msdk.adapter.gdt.base.utils.MediationApiLog.i(r1, r0)
                    goto L81
                L50:
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.bytedance.msdk.adapter.gdt.GdtInterstitialLoader r0 = com.GGvw.GGvw.GGvw.GGvw.j.a(r0)
                    boolean r0 = r0.isMultiBidding()
                    if (r0 == 0) goto L81
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.qq.e.ads.interstitial2.UnifiedInterstitialAD r2 = com.GGvw.GGvw.GGvw.GGvw.j.b(r0)
                    java.lang.String r2 = r2.getECPMLevel()
                    r0.setLevelTag(r2)
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r2 = "GdtInterstitialLoader GDT_多阶底价 插屏 返回的价格标签："
                    r0.append(r2)
                    com.GGvw.GGvw.GGvw.GGvw.j r2 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.qq.e.ads.interstitial2.UnifiedInterstitialAD r2 = com.GGvw.GGvw.GGvw.GGvw.j.b(r2)
                    java.lang.String r2 = r2.getECPMLevel()
                    r0.append(r2)
                    goto L48
                L81:
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.qq.e.ads.interstitial2.UnifiedInterstitialAD r0 = com.GGvw.GGvw.GGvw.GGvw.j.b(r0)
                    int r0 = r0.getAdPatternType()
                    r1 = 2
                    if (r0 != r1) goto L95
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    r1 = 5
                L91:
                    r0.setImageMode(r1)
                    goto L99
                L95:
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    r1 = 3
                    goto L91
                L99:
                    com.GGvw.GGvw.GGvw.GGvw.j r0 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    com.bytedance.msdk.adapter.gdt.GdtInterstitialLoader r0 = com.GGvw.GGvw.GGvw.GGvw.j.a(r0)
                    com.GGvw.GGvw.GGvw.GGvw.j r1 = com.GGvw.GGvw.GGvw.GGvw.j.this
                    java.util.function.Function<android.util.SparseArray<java.lang.Object>, java.lang.Object> r2 = r1.mGMAd
                    r0.notifyAdSuccess(r1, r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.GGvw.GGvw.GGvw.GGvw.j.AnonymousClass5.onADReceive():void");
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            @JProtect
            public void onNoAD(AdError adError) {
                MediationApiLog.i("TMe", "GdtInterstitialLoader onNoAD");
                if (adError != null) {
                    j.this.d.notifyAdFailed(adError.getErrorCode(), adError.getErrorMsg());
                } else {
                    j.this.d.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "暂无广告");
                }
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            public void onRenderFail() {
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            public void onRenderSuccess() {
            }

            @Override // com.qq.e.ads.interstitial2.UnifiedInterstitialADListener
            public void onVideoCached() {
            }
        };
        this.c = mediationAdSlotValueSet;
        this.d = gdtInterstitialLoader;
        this.e = a.a(gdtInterstitialLoader, mediationAdSlotValueSet);
    }

    private Integer d() {
        try {
            Integer num = (Integer) n.a(new Callable<Integer>() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.3
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Integer call() {
                    return j.this.a();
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

    private String e() {
        return this.e ? f() : g();
    }

    private String f() {
        try {
            return (String) n.a(new Callable<String>() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.8
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String call() {
                    return j.this.g();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g() {
        Object obj;
        try {
            UnifiedInterstitialAD unifiedInterstitialAD = this.b;
            if (unifiedInterstitialAD == null || (obj = unifiedInterstitialAD.getExtraInfo().get("request_id")) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        if (i == 8142) {
            MediationApiLog.i("TMe", "GdtInterstitialLoader bidWinNotify");
            Map<String, Object> map = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
            if (map != null) {
                a(map);
            }
        } else if (i == 8144) {
            MediationApiLog.i("TMe", "GdtInterstitialLoader bidLoseNotify");
            Map<String, Object> map2 = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
            if (map2 != null) {
                b(map2);
            }
        } else if (i == 8113) {
            MediationApiLog.i("TMe", "GdtInterstitialLoader showAd");
            Activity activity = (Activity) MediationValueUtil.objectValue(sparseArray.get(20033), Activity.class, null);
            if (activity != null) {
                b(activity);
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
                return (T) e();
            }
        }
        return (T) MediationValueUtil.checkClassType(cls);
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.MediationBaseAdBridge
    public boolean hasDestroyed() {
        return this.b == null;
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.MediationBaseAdBridge
    public Integer isReadyStatus() {
        return this.e ? d() : a();
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.MediationBaseAdBridge
    public void onDestroy() {
        if (this.e) {
            c();
        } else {
            b();
        }
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        return null;
    }

    public Integer a() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.b;
        return Integer.valueOf((unifiedInterstitialAD == null || !unifiedInterstitialAD.isValid()) ? 4 : 2);
    }

    public void b() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.b;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.destroy();
            this.b = null;
        }
    }

    public void c() {
        n.b(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.4
            @Override // java.lang.Runnable
            public void run() {
                j.this.b();
            }
        });
    }

    private void c(final Activity activity) {
        n.b(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.2
            @Override // java.lang.Runnable
            public void run() {
                j.this.a(activity);
            }
        });
    }

    @JProtect
    public void a(Activity activity) {
        if (this.b == null || activity == null || activity.isFinishing()) {
            return;
        }
        this.b.show(activity);
    }

    public void b(Activity activity) {
        if (this.e) {
            c(activity);
        } else {
            a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JProtect
    public void b(Context context) {
        UnifiedInterstitialAD unifiedInterstitialAD;
        VideoOption build;
        MediationApiLog.i("TMe", "GdtInterstitialLoader loadAd adnId:" + this.d.getAdnId());
        if (!(context instanceof Activity)) {
            MediationApiLog.i("TMe", "GdtInterstitialLoader 传入mContext 不是 Activity 请求中断");
            return;
        }
        this.b = new UnifiedInterstitialAD((Activity) context, this.d.getAdnId(), this.f1754a);
        if (getGdtVideoOption() instanceof VideoOption) {
            unifiedInterstitialAD = this.b;
            build = (VideoOption) getGdtVideoOption();
        } else {
            unifiedInterstitialAD = this.b;
            build = new VideoOption.Builder().build();
        }
        unifiedInterstitialAD.setVideoOption(build);
        if (this.c.getGdtMaxVideoDuration() > 0) {
            this.b.setMaxVideoDuration(this.c.getGdtMaxVideoDuration());
        }
        if (this.c.getGdtMinVideoDuration() > 0) {
            this.b.setMinVideoDuration(this.c.getGdtMinVideoDuration());
        }
        this.b.loadAD();
    }

    private void c(final Context context) {
        n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.b(context);
                n.a(getClass().getName(), context);
            }
        });
    }

    public void a(Context context) {
        a.a((Map) this.c.getExtraObject());
        if (this.e) {
            c(context);
        } else {
            b(context);
        }
    }

    public void b(Map<String, Object> map) {
        if (!this.d.isClientBidding() || this.b == null || map == null) {
            return;
        }
        try {
            a(map.get(MediationConstant.BIDDING_LOSE_REASON));
        } catch (Exception unused) {
        }
    }

    private void a(Object obj) {
        final int a2 = a.a(obj);
        if (a2 == -1) {
            return;
        }
        if (this.e) {
            n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.7
                @Override // java.lang.Runnable
                public void run() {
                    j.this.b.sendLossNotification(0, a2, null);
                }
            });
        } else {
            this.b.sendLossNotification(0, a2, null);
        }
    }

    public void a(Map<String, Object> map) {
        UnifiedInterstitialAD unifiedInterstitialAD;
        if (this.d.isClientBidding() && (unifiedInterstitialAD = this.b) != null) {
            try {
                if (this.e) {
                    n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.j.6
                        @Override // java.lang.Runnable
                        public void run() {
                            j.this.b.sendWinNotification((int) j.this.getCpm());
                        }
                    });
                } else {
                    unifiedInterstitialAD.sendWinNotification((int) getCpm());
                }
            } catch (Exception unused) {
            }
        }
    }
}
