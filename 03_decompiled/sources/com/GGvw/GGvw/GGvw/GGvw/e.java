package com.GGvw.GGvw.GGvw.GGvw;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.msdk.adapter.gdt.GdtNativeLoader;
import com.bytedance.msdk.adapter.gdt.base.ad.MediationNativeAd;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.ads.nativ.NativeExpressMediaListener;
import com.qq.e.comm.util.AdError;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e extends MediationNativeAd {

    /* renamed from: a, reason: collision with root package name */
    private NativeExpressADView f1696a;
    private volatile boolean b;
    private k c;
    private boolean d;
    private NativeExpressMediaListener e;

    public e(k kVar, GdtNativeLoader gdtNativeLoader, Function<SparseArray<Object>, Object> function, NativeExpressADView nativeExpressADView, boolean z) {
        super(gdtNativeLoader, function);
        this.b = false;
        this.e = new NativeExpressMediaListener() { // from class: com.GGvw.GGvw.GGvw.GGvw.e.1
            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoCached(NativeExpressADView nativeExpressADView2) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoComplete(NativeExpressADView nativeExpressADView2) {
                e.this.notifyOnVideoComplete();
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoError(NativeExpressADView nativeExpressADView2, AdError adError) {
                e eVar = e.this;
                if (adError != null) {
                    eVar.notifyOnVideoError(adError.getErrorCode(), adError.getErrorMsg());
                } else {
                    eVar.notifyOnVideoError(MediationConstant.ErrorCode.ADN_AD_VIDEO_ERROR, "aderror is null");
                }
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoInit(NativeExpressADView nativeExpressADView2) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoLoading(NativeExpressADView nativeExpressADView2) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoPageClose(NativeExpressADView nativeExpressADView2) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoPageOpen(NativeExpressADView nativeExpressADView2) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoPause(NativeExpressADView nativeExpressADView2) {
                e.this.notifyOnVideoPause();
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoReady(NativeExpressADView nativeExpressADView2, long j) {
            }

            @Override // com.qq.e.ads.nativ.NativeExpressMediaListener
            public void onVideoStart(NativeExpressADView nativeExpressADView2) {
                e.this.notifyOnVideoStart();
            }
        };
        this.f1696a = nativeExpressADView;
        this.c = kVar;
        this.d = z;
        b();
    }

    private String c() {
        return this.d ? d() : e();
    }

    private String d() {
        try {
            return (String) n.a(new Callable<String>() { // from class: com.GGvw.GGvw.GGvw.GGvw.e.2
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String call() {
                    return e.this.e();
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
            NativeExpressADView nativeExpressADView = this.f1696a;
            if (nativeExpressADView == null || (obj = nativeExpressADView.getExtraInfo().get("request_id")) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        if (i == 6083) {
            if (this.d) {
                n.b(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.e.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (e.this.f1696a != null) {
                            e.this.f1696a.render();
                        }
                    }
                });
            } else {
                NativeExpressADView nativeExpressADView = this.f1696a;
                if (nativeExpressADView != null) {
                    nativeExpressADView.render();
                }
            }
        } else {
            if (i == 6081) {
                if (isServerBidding()) {
                    NativeExpressADView nativeExpressADView2 = this.f1696a;
                    nativeExpressADView2.setBidECPM(nativeExpressADView2.getECPM());
                }
                return (T) this.f1696a;
            }
            if (i == 8135) {
                return (T) Boolean.TRUE;
            }
            if (i == 8109) {
                this.b = true;
                if (this.c.a() != null) {
                    this.c.a().remove(this.f1696a);
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.e.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (e.this.f1696a != null) {
                            e.this.f1696a.destroy();
                        }
                    }
                });
            } else {
                if (i == 8120) {
                    return (T) Boolean.valueOf(this.b);
                }
                try {
                    if (i == 8142) {
                        NativeExpressADView nativeExpressADView3 = this.f1696a;
                        if (nativeExpressADView3 != null) {
                            if (this.d) {
                                n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.e.5
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        e.this.f1696a.sendWinNotification((int) e.this.getCpm());
                                    }
                                });
                            } else {
                                nativeExpressADView3.sendWinNotification((int) getCpm());
                            }
                        }
                    } else if (i == 8144) {
                        Map map = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                        if (map != null && this.f1696a != null) {
                            a(map.get(MediationConstant.BIDDING_LOSE_REASON));
                        }
                    } else if (i == 8147) {
                        return (T) c();
                    }
                } catch (Exception unused) {
                }
            }
        }
        return (T) MediationValueUtil.checkClassType(cls);
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.ad.MediationNativeAd, com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.ad.MediationNativeAd, com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b() {
        /*
            r8 = this;
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            com.qq.e.ads.nativ.NativeExpressADView r1 = r8.f1696a
            com.qq.e.comm.pi.AdData r1 = r1.getBoundData()
            int r2 = r1.getAdPatternType()
            r3 = 2
            r4 = 3
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6 = 8060(0x1f7c, float:1.1294E-41)
            if (r2 != r3) goto L29
            com.qq.e.ads.nativ.NativeExpressADView r2 = r8.f1696a
            com.qq.e.ads.nativ.NativeExpressMediaListener r3 = r8.e
            r2.setMediaListener(r3)
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L25:
            r0.put(r6, r2)
            goto L46
        L29:
            int r2 = r1.getAdPatternType()
            r3 = 4
            if (r2 == r3) goto L43
            int r2 = r1.getAdPatternType()
            r7 = 1
            if (r2 != r7) goto L38
            goto L43
        L38:
            int r2 = r1.getAdPatternType()
            if (r2 != r4) goto L43
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            goto L25
        L43:
            r0.put(r6, r5)
        L46:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3 = 8033(0x1f61, float:1.1257E-41)
            r0.put(r3, r2)
            r4 = 8045(0x1f6d, float:1.1273E-41)
            java.lang.String r6 = r1.getTitle()
            r0.put(r4, r6)
            r4 = 8046(0x1f6e, float:1.1275E-41)
            java.lang.String r6 = r1.getDesc()
            r0.put(r4, r6)
            r4 = 8059(0x1f7b, float:1.1293E-41)
            r0.put(r4, r5)
            boolean r4 = r8.isClientBidding()
            if (r4 == 0) goto L7f
            int r1 = r1.getECPM()
            double r4 = (double) r1
            r6 = 0
            double r4 = java.lang.Math.max(r4, r6)
            java.lang.Double r1 = java.lang.Double.valueOf(r4)
            r4 = 8016(0x1f50, float:1.1233E-41)
        L7b:
            r0.put(r4, r1)
            goto L8c
        L7f:
            boolean r4 = r8.isMultiBidding()
            if (r4 == 0) goto L8c
            r4 = 8058(0x1f7a, float:1.1292E-41)
            java.lang.String r1 = r1.getECPMLevel()
            goto L7b
        L8c:
            r0.put(r3, r2)
            r8.notifyNativeValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.GGvw.GGvw.GGvw.GGvw.e.b():void");
    }

    public void a() {
        notifyDislikeClick("gdt信息流模板dislike接口无关闭原因", new HashMap());
        notifyDislikeSelect(-1, "gdt信息流模板dislike接口无关闭原因");
    }

    private void a(Object obj) {
        final int a2 = a.a(obj);
        if (a2 == -1) {
            return;
        }
        if (this.d) {
            n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.e.6
                @Override // java.lang.Runnable
                public void run() {
                    e.this.f1696a.sendLossNotification(0, a2, null);
                }
            });
        } else {
            this.f1696a.sendLossNotification(0, a2, null);
        }
    }
}
