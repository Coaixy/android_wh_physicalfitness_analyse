package com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBridgeWrapper;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.hihealth.HiHealthStatusCodes;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeADEventListener;
import com.qq.e.ads.nativ.NativeADMediaListener;
import com.qq.e.ads.nativ.NativeUnifiedADAppMiitInfo;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends AdnAdapterBaseFunction implements Bridge {

    /* renamed from: a, reason: collision with root package name */
    private NativeUnifiedADData f11741a;
    private Function<SparseArray<Object>, Object> b;
    private volatile boolean c = false;
    private NativeADMediaListener d = new NativeADMediaListener() { // from class: com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.c.1
        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoClicked() {
            t.a("onVideoCompleted");
            c.this.b();
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoCompleted() {
            t.a("onVideoCompleted");
            c.this.c();
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoError(AdError adError) {
            t.a("onVideoError adError = " + adError);
            c.this.a(adError);
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoInit() {
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoLoaded(int i) {
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoLoading() {
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoPause() {
            t.a("onVideoPause");
            c.this.g();
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoReady() {
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoResume() {
            t.a("onVideoResume");
            c.this.f();
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoStart() {
            t.a("onVideoStart");
            c.this.h();
        }

        @Override // com.qq.e.ads.nativ.NativeADMediaListener
        public void onVideoStop() {
        }
    };

    public c(NativeUnifiedADData nativeUnifiedADData) {
        this.f11741a = nativeUnifiedADData;
    }

    private void d() {
        this.c = true;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.destroy();
            this.f11741a = null;
        }
    }

    private Map<String, Object> e() {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        if (nativeUnifiedADData != null) {
            return nativeUnifiedADData.getExtraInfo();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60020);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60019);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60018);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    private void i() {
        this.f11741a.setNativeAdEventListener(new NativeADEventListener() { // from class: com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.c.2
            @Override // com.qq.e.ads.nativ.NativeADEventListener
            public void onADClicked() {
                t.a("onADClicked");
                c.this.b();
            }

            @Override // com.qq.e.ads.nativ.NativeADEventListener
            public void onADError(AdError adError) {
            }

            @Override // com.qq.e.ads.nativ.NativeADEventListener
            public void onADExposed() {
                t.a("onADExposed");
                c.this.a();
            }

            @Override // com.qq.e.ads.nativ.NativeADEventListener
            public void onADStatusChanged() {
            }
        });
    }

    private String j() {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return nativeUnifiedADData != null ? nativeUnifiedADData.getImgUrl() : "";
    }

    private String k() {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return nativeUnifiedADData != null ? nativeUnifiedADData.getIconUrl() : "";
    }

    private String l() {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return nativeUnifiedADData != null ? nativeUnifiedADData.getCTAText() : "";
    }

    private String m() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) ? "" : appMiitInfo.getDescriptionUrl();
    }

    private String n() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) ? "" : appMiitInfo.getVersionName();
    }

    private String o() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) ? "" : appMiitInfo.getPrivacyAgreement();
    }

    private String p() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) ? "" : appMiitInfo.getPermissionsUrl();
    }

    private long q() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        if (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) {
            return 0L;
        }
        return appMiitInfo.getPackageSizeBytes();
    }

    private String r() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) ? "" : appMiitInfo.getAuthorName();
    }

    private String s() {
        NativeUnifiedADAppMiitInfo appMiitInfo;
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return (nativeUnifiedADData == null || (appMiitInfo = nativeUnifiedADData.getAppMiitInfo()) == null) ? "" : appMiitInfo.getAppName();
    }

    private String t() {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return nativeUnifiedADData != null ? nativeUnifiedADData.getTitle() : "";
    }

    private String u() {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        return nativeUnifiedADData != null ? nativeUnifiedADData.getDesc() : "";
    }

    public void a() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60009);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v100, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v101, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v102, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v103, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v104, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v105, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v108, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v109, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v142 */
    /* JADX WARN: Type inference failed for: r1v143 */
    /* JADX WARN: Type inference failed for: r1v70, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v97, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v98, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v99, types: [T, java.lang.String] */
    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        NativeUnifiedADData nativeUnifiedADData;
        if (i == 40038) {
            ?? r1 = (T) s();
            t.a("getAppName appName = " + ((String) r1));
            return r1;
        }
        if (i == 40039) {
            ?? r12 = (T) r();
            t.a("getAuthorName authorName = " + ((String) r12));
            return r12;
        }
        if (i == 40040) {
            long q = q();
            t.a("getPackageSizeBytes packageSize = " + q);
            return (T) Long.valueOf(q);
        }
        if (i == 40041) {
            ?? r13 = (T) p();
            t.a("getPermissionsUrl permissionsUrl = " + ((String) r13));
            return r13;
        }
        if (i == 40042) {
            ?? r14 = (T) o();
            t.a("getPrivacyAgreement privacyAgreement = " + ((String) r14));
            return r14;
        }
        if (i == 40044) {
            ?? r15 = (T) m();
            t.a("getDescriptionUrl descriptionUrl = " + ((String) r15));
            return r15;
        }
        if (i == 40043) {
            ?? r16 = (T) n();
            t.a("getVersionName versionName = " + ((String) r16));
            return r16;
        }
        if (i == 40032) {
            ?? r17 = (T) t();
            t.a("getTitle title = " + ((String) r17));
            return r17;
        }
        if (i == 40033) {
            ?? r18 = (T) u();
            t.a("desc title = " + ((String) r18));
            return r18;
        }
        if (i == 40045) {
            ?? r19 = (T) l();
            t.a("getCTAText ctaTest = " + ((String) r19));
            return r19;
        }
        if (i == 40046) {
            ?? r110 = (T) k();
            t.a("getIconUrl iconUrl = " + ((String) r110));
            return r110;
        }
        if (i == 40047) {
            ?? r111 = (T) j();
            t.a("getImgUrl imgUrl = " + ((String) r111));
            return r111;
        }
        if (i == 40048) {
            NativeUnifiedADData nativeUnifiedADData2 = this.f11741a;
            int pictureWidth = nativeUnifiedADData2 != null ? nativeUnifiedADData2.getPictureWidth() : 0;
            t.a("getPictureWidth width = " + pictureWidth);
            return (T) Integer.valueOf(pictureWidth);
        }
        if (i == 40049) {
            NativeUnifiedADData nativeUnifiedADData3 = this.f11741a;
            int pictureHeight = nativeUnifiedADData3 != null ? nativeUnifiedADData3.getPictureHeight() : 0;
            t.a("getPictureHeight height = " + pictureHeight);
            return (T) Integer.valueOf(pictureHeight);
        }
        if (i == 40050) {
            NativeUnifiedADData nativeUnifiedADData4 = this.f11741a;
            T t = nativeUnifiedADData4 != null ? (T) nativeUnifiedADData4.getImgList() : (T) new ArrayList(0);
            StringBuilder sb = new StringBuilder();
            sb.append("getImgList list = ");
            sb.append(t);
            sb.append(" list.size = ");
            sb.append(t != null ? ((List) t).size() : 0);
            t.a(sb.toString());
            return t;
        }
        if (i == 40051) {
            NativeUnifiedADData nativeUnifiedADData5 = this.f11741a;
            int appScore = nativeUnifiedADData5 != null ? nativeUnifiedADData5.getAppScore() : 0;
            t.a("getAppScore appScore = " + appScore);
            return (T) Integer.valueOf(appScore);
        }
        if (i == 40052) {
            NativeUnifiedADData nativeUnifiedADData6 = this.f11741a;
            boolean isAppAd = nativeUnifiedADData6 != null ? nativeUnifiedADData6.isAppAd() : false;
            t.a("isAppAd isAppAd = " + isAppAd);
            return (T) Boolean.valueOf(isAppAd);
        }
        if (i == 40003) {
            NativeUnifiedADData nativeUnifiedADData7 = this.f11741a;
            int ecpm = nativeUnifiedADData7 != null ? nativeUnifiedADData7.getECPM() : -1;
            t.a("getECPM ecpm = " + ecpm);
            return (T) Integer.valueOf(ecpm);
        }
        if (i == 40004) {
            NativeUnifiedADData nativeUnifiedADData8 = this.f11741a;
            ?? r112 = nativeUnifiedADData8 != null ? (T) nativeUnifiedADData8.getECPMLevel() : (T) "";
            t.a("getECPMLevel level = " + ((String) r112));
            return (T) r112;
        }
        if (i == 40053) {
            NativeUnifiedADData nativeUnifiedADData9 = this.f11741a;
            int appStatus = nativeUnifiedADData9 != null ? nativeUnifiedADData9.getAppStatus() : 1;
            t.a("getAppStatus status = " + appStatus);
            return (T) Integer.valueOf(appStatus);
        }
        if (i == 40010) {
            NativeUnifiedADData nativeUnifiedADData10 = this.f11741a;
            T t2 = (T) Boolean.valueOf(nativeUnifiedADData10 != null ? nativeUnifiedADData10.isValid() : false);
            t.a("isValid  flag  = " + t2);
            return t2;
        }
        if (i == 40054) {
            T t3 = (T) Boolean.valueOf(((View) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.UNSUPPORTED_ACCOUNT_ERROR), View.class, null)) instanceof NativeAdContainer);
            t.a("isNativeAdContainer  flag  = " + t3);
            return t3;
        }
        if (i == 40055) {
            Context context = (Context) MediationValueUtil.objectValue(sparseArray.get(10000), Context.class, null);
            t.a("createNativeContainer  context  = " + context);
            if (context != null) {
                return (T) new NativeAdContainer(context);
            }
        } else if (i == 40056) {
            Context context2 = (Context) MediationValueUtil.objectValue(sparseArray.get(10000), Context.class, null);
            ViewGroup viewGroup = (ViewGroup) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.UNSUPPORTED_ACCOUNT_ERROR), ViewGroup.class, null);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) MediationValueUtil.objectValue(sparseArray.get(50017), FrameLayout.LayoutParams.class, null);
            List<View> list = (List) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.NONEXISTENT_DATA_COLLECTOR_ERROR), List.class, null);
            List<View> list2 = (List) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.SAMPLE_SET_TIMESTAMP_ERROR), List.class, null);
            t.a("bindToView context = " + context2 + " container = " + viewGroup + " logoParams = " + layoutParams + " clickViews = " + list + " createViews = " + list2);
            NativeUnifiedADData nativeUnifiedADData11 = this.f11741a;
            if (nativeUnifiedADData11 != null && (viewGroup instanceof NativeAdContainer)) {
                nativeUnifiedADData11.bindAdToView(context2, (NativeAdContainer) viewGroup, layoutParams, list, list2);
            }
        } else if (i == 40057) {
            Context context3 = (Context) MediationValueUtil.objectValue(sparseArray.get(10000), Context.class, null);
            t.a("getMediaView  context  = " + context3);
            if (context3 != null) {
                return (T) new MediaView(context3);
            }
        } else if (i == 40058) {
            ViewGroup viewGroup2 = (ViewGroup) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.UNSUPPORTED_ACCOUNT_ERROR), ViewGroup.class, null);
            Object objectValue = MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.ACTIVITY_RECORD_TIMESTAMPS_ERROR), Object.class, null);
            t.a("bindMediaView  mediaView  = " + viewGroup2 + " VideoOption = " + objectValue);
            VideoOption build = new VideoOption.Builder().build();
            if (objectValue instanceof VideoOption) {
                build = (VideoOption) objectValue;
            }
            if ((viewGroup2 instanceof MediaView) && (nativeUnifiedADData = this.f11741a) != null) {
                nativeUnifiedADData.bindMediaView((MediaView) viewGroup2, build, this.d);
            }
        } else if (i == 40059) {
            List<View> list3 = (List) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.USELESS_SAMPLE_POINT_ERROR), List.class, null);
            t.a("bindCtaViews  ctaViews  = " + list3);
            NativeUnifiedADData nativeUnifiedADData12 = this.f11741a;
            if (nativeUnifiedADData12 != null) {
                nativeUnifiedADData12.bindCTAViews(list3);
            }
        } else if (i == 40060) {
            t.a("setNativeAdEventListener");
            i();
        } else if (i == 40009) {
            this.b = AdnAdapterBridgeWrapper.covertToFunction(MediationValueUtil.objectValue(sparseArray.get(50009), Object.class, null));
        } else {
            if (i == 40021) {
                NativeUnifiedADData nativeUnifiedADData13 = this.f11741a;
                int adPatternType = nativeUnifiedADData13 != null ? nativeUnifiedADData13.getAdPatternType() : 0;
                t.a("getAdPatternType adPatternType = " + adPatternType);
                return (T) Integer.valueOf(adPatternType);
            }
            if (i == 40015) {
                T t4 = (T) e();
                t.a("getExtraInfo  map  = " + t4);
                return t4;
            }
            if (i == 40061) {
                t.a("onResume");
                NativeUnifiedADData nativeUnifiedADData14 = this.f11741a;
                if (nativeUnifiedADData14 != null) {
                    nativeUnifiedADData14.resume();
                }
            } else if (i == 40062) {
                t.a("onPause");
                NativeUnifiedADData nativeUnifiedADData15 = this.f11741a;
                if (nativeUnifiedADData15 != null) {
                    nativeUnifiedADData15.pauseVideo();
                }
            } else if (i == 40011) {
                t.a("onDestroy");
                d();
            } else {
                if (i == 40012) {
                    T t5 = (T) Boolean.valueOf(this.c);
                    t.a("hasDestroy  flag  = " + t5);
                    return t5;
                }
                if (i == 40063) {
                    t.a("pauseAppDownload");
                    NativeUnifiedADData nativeUnifiedADData16 = this.f11741a;
                    if (nativeUnifiedADData16 != null) {
                        nativeUnifiedADData16.pauseAppDownload();
                    }
                } else if (i == 40064) {
                    t.a("resumeAppDownload");
                    NativeUnifiedADData nativeUnifiedADData17 = this.f11741a;
                    if (nativeUnifiedADData17 != null) {
                        nativeUnifiedADData17.resumeAppDownload();
                    }
                } else if (i == 40013) {
                    int intValue = ((Integer) MediationValueUtil.objectValue(sparseArray.get(50007), Integer.class, 0)).intValue();
                    t.a("sendWinNotification  ecpm  = " + intValue);
                    a(intValue);
                } else if (i == 40014) {
                    Map<String, Object> map = (Map) MediationValueUtil.objectValue(sparseArray.get(HiHealthStatusCodes.APP_NOT_ENABLED_ERROR), Map.class, null);
                    t.a("sendLossNotification  map  = " + map);
                    a(map);
                } else if (i == 40065) {
                    t.a("negativeFeedback");
                    NativeUnifiedADData nativeUnifiedADData18 = this.f11741a;
                    if (nativeUnifiedADData18 != null) {
                        nativeUnifiedADData18.negativeFeedback();
                    }
                } else if (i == 40007 && this.f11741a != null) {
                    int intValue2 = ((Integer) MediationValueUtil.objectValue(sparseArray.get(50007), Integer.class, 0)).intValue();
                    t.a("setBidECPM ecpm = " + intValue2);
                    this.f11741a.setBidECPM(intValue2);
                }
            }
        }
        return null;
    }

    public void b() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60004);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    public void c() {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60005);
            sparseArray.put(-99999985, Void.class);
            this.b.apply(sparseArray);
        }
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public SparseArray<Object> get() {
        ValueSet values = values();
        if (values != null) {
            return values.sparseArray();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        return null;
    }

    private void a(int i) {
        NativeUnifiedADData nativeUnifiedADData = this.f11741a;
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.sendWinNotification(i);
        }
    }

    public void a(AdError adError) {
        if (this.b != null) {
            SparseArray<Object> sparseArray = new SparseArray<>();
            sparseArray.put(-99999987, 60010);
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(50006, new h(adError));
            this.b.apply(sparseArray);
        }
    }

    private void a(Map<String, Object> map) {
        int a2;
        if (map == null || this.f11741a == null || (a2 = com.GGvw.GGvw.GGvw.GGvw.a.a(map.get(MediationConstant.BIDDING_LOSE_REASON))) <= 0) {
            return;
        }
        this.f11741a.sendLossNotification(0, a2, null);
    }
}
