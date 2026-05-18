package com.GGvw.GGvw.GGvw.GGvw;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.JProtect;
import com.bytedance.msdk.adapter.gdt.R;
import com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.ad.MediationNativeAd;
import com.bytedance.msdk.adapter.gdt.base.config.MediationViewBinder;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBridgeWrapper;
import com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.gdt.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeADEventListener;
import com.qq.e.ads.nativ.NativeADMediaListener;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d extends MediationNativeAd {

    /* renamed from: a, reason: collision with root package name */
    private NativeUnifiedADData f1681a;
    private volatile boolean b;
    private FrameLayout.LayoutParams c;
    private VideoOption d;
    private boolean e;
    private Context f;
    private MediaView g;
    private NativeADMediaListener h;

    public d(Context context, MediationAdLoaderBaseFunction mediationAdLoaderBaseFunction, Function function, NativeUnifiedADData nativeUnifiedADData, FrameLayout.LayoutParams layoutParams, VideoOption videoOption, boolean z) {
        super(mediationAdLoaderBaseFunction, function);
        this.b = false;
        this.h = new NativeADMediaListener() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.9
            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            @JProtect
            public void onVideoClicked() {
                d.this.notifyOnClickAd();
            }

            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            @JProtect
            public void onVideoCompleted() {
                d.this.notifyOnVideoComplete();
            }

            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            @JProtect
            public void onVideoError(AdError adError) {
                if (adError != null) {
                    d.this.notifyOnVideoError(adError.getErrorCode(), adError.getErrorMsg());
                } else {
                    d.this.notifyOnVideoError(MediationConstant.ErrorCode.ADN_AD_VIDEO_ERROR, "error is null");
                }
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
            @JProtect
            public void onVideoPause() {
                d.this.notifyOnVideoPause();
            }

            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            public void onVideoReady() {
            }

            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            @JProtect
            public void onVideoResume() {
                d.this.notifyOnVideoResume();
            }

            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            @JProtect
            public void onVideoStart() {
                d.this.notifyOnVideoStart();
            }

            @Override // com.qq.e.ads.nativ.NativeADMediaListener
            public void onVideoStop() {
            }
        };
        this.f = context;
        this.f1681a = nativeUnifiedADData;
        this.c = layoutParams;
        this.d = videoOption;
        this.e = z;
        b();
    }

    private int c() {
        return this.e ? e() : d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        NativeUnifiedADData nativeUnifiedADData = this.f1681a;
        if (nativeUnifiedADData != null) {
            int appStatus = nativeUnifiedADData.getAppStatus();
            if (appStatus == 0) {
                return 0;
            }
            if (appStatus == 1) {
                return 6;
            }
            if (appStatus == 2) {
                return 8;
            }
            if (appStatus == 4) {
                return 2;
            }
            if (appStatus == 8) {
                return 5;
            }
            if (appStatus == 16) {
                return 4;
            }
            if (appStatus == 32) {
                return 3;
            }
            if (appStatus == 64) {
                return 7;
            }
        }
        return 1;
    }

    private int e() {
        try {
            Integer num = (Integer) n.a(new Callable<Integer>() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.1
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Integer call() {
                    return Integer.valueOf(d.this.d());
                }
            }).get(500L, TimeUnit.MILLISECONDS);
            if (num != null) {
                return num.intValue();
            }
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer f() {
        NativeUnifiedADData nativeUnifiedADData = this.f1681a;
        return Integer.valueOf((nativeUnifiedADData == null || !nativeUnifiedADData.isValid()) ? 4 : 2);
    }

    private Integer g() {
        try {
            Integer num = (Integer) n.a(new Callable<Integer>() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.7
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public Integer call() {
                    return d.this.f();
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

    private VideoOption h() {
        VideoOption videoOption = this.d;
        return videoOption == null ? new VideoOption.Builder().build() : videoOption;
    }

    private MediaView i() {
        if (this.f == null) {
            return null;
        }
        if (this.g == null) {
            MediaView mediaView = new MediaView(this.f);
            this.g = mediaView;
            mediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
        MediaView mediaView2 = this.g;
        if (mediaView2 != null && mediaView2.getParent() != null) {
            ((ViewGroup) this.g.getParent()).removeView(this.g);
        }
        return this.g;
    }

    private String j() {
        return this.e ? k() : l();
    }

    private String k() {
        try {
            return (String) n.a(new Callable<String>() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.10
                @Override // java.util.concurrent.Callable
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String call() {
                    return d.this.l();
                }
            }).get(500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String l() {
        Object obj;
        try {
            NativeUnifiedADData nativeUnifiedADData = this.f1681a;
            if (nativeUnifiedADData == null || (obj = nativeUnifiedADData.getExtraInfo().get("request_id")) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        Context context;
        Runnable runnable;
        if (i == 8148) {
            if (!this.e) {
                NativeUnifiedADData nativeUnifiedADData = this.f1681a;
                if (nativeUnifiedADData != null) {
                    nativeUnifiedADData.resume();
                }
                return (T) MediationValueUtil.checkClassType(cls);
            }
            runnable = new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.11
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f1681a != null) {
                        d.this.f1681a.resume();
                    }
                }
            };
        } else {
            if (i != 8149) {
                if (i == 8109) {
                    this.b = true;
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.13
                        @Override // java.lang.Runnable
                        public void run() {
                            if (d.this.f1681a != null) {
                                d.this.f1681a.destroy();
                            }
                            if (d.this.g != null) {
                                d.this.g = null;
                            }
                        }
                    });
                } else {
                    if (i == 8120) {
                        return (T) Boolean.valueOf(this.b);
                    }
                    if (i == 8191) {
                        if (this.e) {
                            runnable = new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.14
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (d.this.f1681a != null) {
                                        d.this.f1681a.pauseAppDownload();
                                    }
                                }
                            };
                        } else {
                            NativeUnifiedADData nativeUnifiedADData2 = this.f1681a;
                            if (nativeUnifiedADData2 != null) {
                                nativeUnifiedADData2.pauseAppDownload();
                            }
                        }
                    } else if (i == 8192) {
                        if (this.e) {
                            runnable = new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (d.this.f1681a != null) {
                                        d.this.f1681a.resumeAppDownload();
                                    }
                                }
                            };
                        } else {
                            NativeUnifiedADData nativeUnifiedADData3 = this.f1681a;
                            if (nativeUnifiedADData3 != null) {
                                nativeUnifiedADData3.resumeAppDownload();
                            }
                        }
                    } else {
                        if (i == 8193) {
                            return (T) Integer.valueOf(c());
                        }
                        if (i == 8121) {
                            return (T) isReadyStatusForProto2(a(), sparseArray, cls);
                        }
                        try {
                            if (i == 8142) {
                                NativeUnifiedADData nativeUnifiedADData4 = this.f1681a;
                                if (nativeUnifiedADData4 != null) {
                                    if (this.e) {
                                        n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                d.this.f1681a.sendWinNotification((int) d.this.getCpm());
                                            }
                                        });
                                    } else {
                                        nativeUnifiedADData4.sendWinNotification((int) getCpm());
                                    }
                                }
                            } else if (i == 8144) {
                                Map map = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                                if (map != null && this.f1681a != null) {
                                    a(map.get(MediationConstant.BIDDING_LOSE_REASON));
                                }
                            } else if (i == 8194) {
                                if (this.e) {
                                    runnable = new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (d.this.f1681a != null) {
                                                d.this.f1681a.negativeFeedback();
                                            }
                                        }
                                    };
                                } else {
                                    NativeUnifiedADData nativeUnifiedADData5 = this.f1681a;
                                    if (nativeUnifiedADData5 != null) {
                                        nativeUnifiedADData5.negativeFeedback();
                                    }
                                }
                            } else if (i == 8159) {
                                final Activity activity = (Activity) MediationValueUtil.objectValue(sparseArray.get(20033), Activity.class, null);
                                final ViewGroup viewGroup = (ViewGroup) MediationValueUtil.objectValue(sparseArray.get(8067), ViewGroup.class, null);
                                final List<View> list = (List) MediationValueUtil.objectValue(sparseArray.get(8068), List.class, null);
                                final List<View> list2 = (List) MediationValueUtil.objectValue(sparseArray.get(8069), List.class, null);
                                final List<View> list3 = (List) MediationValueUtil.objectValue(sparseArray.get(8070), List.class, null);
                                final Object objectValue = MediationValueUtil.objectValue(sparseArray.get(8071), Object.class, null);
                                if (this.e) {
                                    n.b(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.5
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            d.this.a(activity, viewGroup, list, list2, list3, a.a(AdnAdapterBridgeWrapper.covertToFunction(objectValue)));
                                        }
                                    });
                                } else {
                                    a(activity, viewGroup, list, list2, list3, a.a(AdnAdapterBridgeWrapper.covertToFunction(objectValue)));
                                }
                            } else {
                                if (i == 8147) {
                                    return (T) j();
                                }
                                if (i == 6164) {
                                    if (this.f != null) {
                                        return (T) i();
                                    }
                                    return null;
                                }
                                if (i == 8268) {
                                    if (this.f1681a != null) {
                                        return (T) Double.valueOf(r11.getVideoDuration());
                                    }
                                } else if (i != 8269 && i == 8267 && (context = this.f) != null) {
                                    return (T) BitmapFactory.decodeResource(context.getResources(), R.drawable.tt_gdt_logo);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                return (T) MediationValueUtil.checkClassType(cls);
            }
            if (!this.e) {
                NativeUnifiedADData nativeUnifiedADData6 = this.f1681a;
                if (nativeUnifiedADData6 != null) {
                    nativeUnifiedADData6.pauseVideo();
                }
                return (T) MediationValueUtil.checkClassType(cls);
            }
            runnable = new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.12
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.f1681a != null) {
                        d.this.f1681a.pauseVideo();
                    }
                }
            };
        }
        n.b(runnable);
        return (T) MediationValueUtil.checkClassType(cls);
    }

    @Override // com.bytedance.msdk.adapter.gdt.base.ad.MediationNativeAd, com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.GGvw.GGvw.GGvw.GGvw.d.b():void");
    }

    public Integer a() {
        return this.e ? g() : f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, MediationViewBinder mediationViewBinder) {
        NativeAdContainer nativeAdContainer;
        Object tag;
        NativeUnifiedADData nativeUnifiedADData;
        if (list3 != null) {
            if (list2 == null) {
                list2 = new ArrayList<>();
            }
            list2.addAll(list3);
        }
        List<View> list4 = list2;
        if (isServerBidding() && (nativeUnifiedADData = this.f1681a) != null) {
            nativeUnifiedADData.setBidECPM(nativeUnifiedADData.getECPM());
        }
        if (this.f1681a != null) {
            if (context == null) {
                context = viewGroup.getContext();
            }
            Context context2 = context;
            int i = 0;
            if (viewGroup.getChildCount() == 0 || !(viewGroup.getChildAt(0) instanceof NativeAdContainer)) {
                nativeAdContainer = new NativeAdContainer(context2);
                nativeAdContainer.setTag(R.id.tt_mediation_gdt_developer_view_root_tag_key, MediationConstant.TT_GDT_NATIVE_ROOT_VIEW_TAG);
                while (viewGroup.getChildCount() > 0) {
                    View childAt = viewGroup.getChildAt(0);
                    childAt.setTag(R.id.tt_mediation_gdt_developer_view_tag_key, MediationConstant.TT_GDT_NATIVE_VIEW_TAG);
                    viewGroup.removeViewInLayout(childAt);
                    nativeAdContainer.addView(childAt, childAt.getLayoutParams());
                }
                viewGroup.removeAllViews();
                viewGroup.addView(nativeAdContainer, -1, -1);
            } else {
                nativeAdContainer = (NativeAdContainer) viewGroup.getChildAt(0);
                while (i < nativeAdContainer.getChildCount()) {
                    View childAt2 = nativeAdContainer.getChildAt(i);
                    if (childAt2 == null || ((tag = childAt2.getTag(R.id.tt_mediation_gdt_developer_view_tag_key)) != null && (tag instanceof String) && ((String) tag).equals(MediationConstant.TT_GDT_NATIVE_VIEW_TAG))) {
                        i++;
                    } else {
                        nativeAdContainer.removeView(childAt2);
                    }
                }
            }
            NativeAdContainer nativeAdContainer2 = nativeAdContainer;
            if (mediationViewBinder != null) {
                a(viewGroup, mediationViewBinder);
            } else {
                a(list4);
            }
            this.f1681a.bindAdToView(context2, nativeAdContainer2, this.c, list, list4);
            MediaView mediaView = this.g;
            if (mediaView != null) {
                this.f1681a.bindMediaView(mediaView, h(), this.h);
            }
            this.f1681a.setNativeAdEventListener(new NativeADEventListener() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.8
                @Override // com.qq.e.ads.nativ.NativeADEventListener
                public void onADClicked() {
                    d.this.notifyOnClickAd();
                }

                @Override // com.qq.e.ads.nativ.NativeADEventListener
                public void onADError(AdError adError) {
                }

                @Override // com.qq.e.ads.nativ.NativeADEventListener
                public void onADExposed() {
                    d.this.notifyOnShowAd();
                }

                @Override // com.qq.e.ads.nativ.NativeADEventListener
                public void onADStatusChanged() {
                }
            });
        }
    }

    private void a(ViewGroup viewGroup, MediationViewBinder mediationViewBinder) {
        if (viewGroup == null || mediationViewBinder == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(mediationViewBinder.mediaViewId);
        if (frameLayout != null && getImageMode() == 5) {
            MediaView i = i();
            frameLayout.removeAllViews();
            frameLayout.addView(i, -1, -1);
        }
        if (TextUtils.isEmpty(this.f1681a.getCTAText())) {
            return;
        }
        View findViewById = viewGroup.findViewById(mediationViewBinder.callToActionId);
        ArrayList arrayList = new ArrayList();
        arrayList.add(findViewById);
        this.f1681a.bindCTAViews(arrayList);
    }

    private void a(Object obj) {
        final int a2 = a.a(obj);
        if (a2 == -1) {
            return;
        }
        if (this.e) {
            n.a(new Runnable() { // from class: com.GGvw.GGvw.GGvw.GGvw.d.6
                @Override // java.lang.Runnable
                public void run() {
                    d.this.f1681a.sendLossNotification(0, a2, null);
                }
            });
        } else {
            this.f1681a.sendLossNotification(0, a2, null);
        }
    }

    private void a(List<View> list) {
        NativeUnifiedADData nativeUnifiedADData;
        if (list == null || (nativeUnifiedADData = this.f1681a) == null || TextUtils.isEmpty(nativeUnifiedADData.getCTAText())) {
            return;
        }
        this.f1681a.bindCTAViews(list);
    }
}
