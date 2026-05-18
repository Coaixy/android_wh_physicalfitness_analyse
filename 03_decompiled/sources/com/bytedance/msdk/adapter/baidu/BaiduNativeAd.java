package com.bytedance.msdk.adapter.baidu;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.DislikeEvent;
import com.baidu.mobads.sdk.api.INativeVideoListener;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.XAdNativeResponse;
import com.baidu.mobads.sdk.api.XNativeView;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.msdk.adapter.BaiduMobAds.R;
import com.bytedance.msdk.adapter.baidu.base.ad.MediationNativeAd;
import com.bytedance.msdk.adapter.baidu.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.baidu.base.config.MediationViewBinder;
import com.bytedance.msdk.adapter.baidu.base.proto.AdnAdapterBridgeWrapper;
import com.bytedance.msdk.adapter.baidu.base.proto.AdnAdapterValueSetBuilder;
import com.bytedance.msdk.adapter.baidu.base.utils.MediationApiLog;
import com.bytedance.msdk.adapter.baidu.base.utils.MediationValueUtil;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class BaiduNativeAd extends MediationNativeAd {

    /* renamed from: a, reason: collision with root package name */
    private XAdNativeResponse f3875a;
    private boolean b;
    private MediationAdSlotValueSet c;
    private WeakReference<Context> d;
    private BaiduNativeLoader e;
    private boolean f;
    private String g;

    public BaiduNativeAd(Context context, XAdNativeResponse xAdNativeResponse, BaiduNativeLoader baiduNativeLoader, Function<SparseArray<Object>, Object> function, MediationAdSlotValueSet mediationAdSlotValueSet) {
        super(baiduNativeLoader, function);
        double d;
        int i;
        int i2;
        this.b = false;
        this.f = false;
        this.g = "key_baidu_native_eCommerce_container";
        this.e = baiduNativeLoader;
        this.d = new WeakReference<>(context);
        this.f3875a = xAdNativeResponse;
        this.c = mediationAdSlotValueSet;
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(8045, xAdNativeResponse.getTitle());
        sparseArray.put(8046, xAdNativeResponse.getDesc());
        sparseArray.put(8047, Integer.valueOf((int) xAdNativeResponse.getAppSize()));
        sparseArray.put(8048, xAdNativeResponse.getIconUrl());
        sparseArray.put(8049, xAdNativeResponse.getBrandName());
        sparseArray.put(8050, xAdNativeResponse.getImageUrl());
        sparseArray.put(8051, Integer.valueOf(xAdNativeResponse.getMainPicHeight()));
        sparseArray.put(8052, Integer.valueOf(xAdNativeResponse.getMainPicWidth()));
        sparseArray.put(8053, xAdNativeResponse.getMultiPicUrls());
        sparseArray.put(8054, xAdNativeResponse.getAppPackage());
        sparseArray.put(8055, Boolean.valueOf(BaiduAdapterUtil.isDownloadAd(xAdNativeResponse)));
        sparseArray.put(8056, xAdNativeResponse.getBrandName());
        sparseArray.put(8057, xAdNativeResponse.getPublisher());
        sparseArray.put(8079, xAdNativeResponse.getAppPermissionLink());
        sparseArray.put(8080, xAdNativeResponse.getAppPrivacyLink());
        try {
            MediationApiLog.i("app_function_link : " + xAdNativeResponse.getAppFunctionLink());
            sparseArray.put(8551, xAdNativeResponse.getAppFunctionLink());
        } catch (Throwable unused) {
        }
        sparseArray.put(8078, Long.valueOf(xAdNativeResponse.getAppSize()));
        sparseArray.put(8061, a());
        List<DislikeEvent> dislikeList = xAdNativeResponse.getDislikeList();
        if (dislikeList != null && dislikeList.size() > 0) {
            sparseArray.put(8036, dislikeList);
        }
        if (baiduNativeLoader.isClientBidding()) {
            try {
                d = Double.valueOf(xAdNativeResponse.getECPMLevel()).doubleValue();
            } catch (Exception unused2) {
                d = 0.0d;
            }
            sparseArray.put(8016, Double.valueOf(d));
        } else if (baiduNativeLoader.isMultiBidding()) {
            sparseArray.put(8058, xAdNativeResponse.getECPMLevel());
        }
        sparseArray.put(8059, Integer.valueOf(BaiduAdapterUtil.getinteractionType(xAdNativeResponse.getAdActionType())));
        sparseArray.put(8033, Boolean.FALSE);
        if (xAdNativeResponse.getMultiPicUrls() != null && xAdNativeResponse.getMultiPicUrls().size() == 3) {
            i = 4;
        } else {
            if (TextUtils.isEmpty(xAdNativeResponse.getVideoUrl()) && xAdNativeResponse.getMaterialType() != NativeResponse.MaterialType.VIDEO) {
                i2 = 3;
                sparseArray.put(8060, i2);
                notifyNativeValue(sparseArray);
            }
            i = 5;
        }
        i2 = Integer.valueOf(i);
        sparseArray.put(8060, i2);
        notifyNativeValue(sparseArray);
    }

    private XNativeView a(Context context) {
        if (context == null) {
            return null;
        }
        final XNativeView xNativeView = new XNativeView(context);
        xNativeView.setNativeItem(this.f3875a);
        xNativeView.setVideoMute(this.c.isMuted());
        xNativeView.setNativeVideoListener(new INativeVideoListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.4
            @Override // com.baidu.mobads.sdk.api.INativeVideoListener
            public void onCompletion() {
                BaiduNativeAd.this.notifyOnVideoComplete();
            }

            @Override // com.baidu.mobads.sdk.api.INativeVideoListener
            public void onError() {
                BaiduNativeAd.this.notifyOnVideoError(MediationConstant.ErrorCode.ADN_AD_VIDEO_ERROR, "baidu setNativeVideoListener onError");
            }

            @Override // com.baidu.mobads.sdk.api.INativeVideoListener
            public void onPause() {
                BaiduNativeAd.this.notifyOnVideoPause();
            }

            @Override // com.baidu.mobads.sdk.api.INativeVideoListener
            public void onRenderingStart() {
                BaiduNativeAd.this.notifyOnVideoStart();
            }

            @Override // com.baidu.mobads.sdk.api.INativeVideoListener
            public void onResume() {
                BaiduNativeAd.this.notifyOnVideoResume();
            }
        });
        xNativeView.setNativeViewClickListener(new XNativeView.INativeViewClickListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.5
            @Override // com.baidu.mobads.sdk.api.XNativeView.INativeViewClickListener
            public void onNativeViewClick(XNativeView xNativeView2) {
            }
        });
        if (xNativeView.getViewTreeObserver() != null) {
            xNativeView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.6
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (xNativeView.getVisibility() == 0) {
                        xNativeView.render();
                        if (xNativeView.getViewTreeObserver() != null) {
                            xNativeView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        }
                    }
                }
            });
        }
        return xNativeView;
    }

    private ViewGroup.LayoutParams b() {
        BaiduNativeLoader baiduNativeLoader = this.e;
        if (baiduNativeLoader == null) {
            return null;
        }
        Object nativeCouponParams = baiduNativeLoader.getNativeCouponParams();
        if (nativeCouponParams instanceof ViewGroup.LayoutParams) {
            return (ViewGroup.LayoutParams) nativeCouponParams;
        }
        return null;
    }

    private ViewGroup.LayoutParams c() {
        BaiduNativeLoader baiduNativeLoader = this.e;
        if (baiduNativeLoader == null) {
            return null;
        }
        Object nativeECommerceParams = baiduNativeLoader.getNativeECommerceParams();
        if (nativeECommerceParams instanceof ViewGroup.LayoutParams) {
            return (ViewGroup.LayoutParams) nativeECommerceParams;
        }
        return null;
    }

    private ViewGroup.LayoutParams d() {
        BaiduNativeLoader baiduNativeLoader = this.e;
        if (baiduNativeLoader == null) {
            return null;
        }
        Object nativeFlipPageParams = baiduNativeLoader.getNativeFlipPageParams();
        if (nativeFlipPageParams instanceof ViewGroup.LayoutParams) {
            return (ViewGroup.LayoutParams) nativeFlipPageParams;
        }
        return null;
    }

    private int e() {
        Object slotExtraObject = this.e.getSlotExtraObject("key_baidu_native_bullet_height");
        if (slotExtraObject instanceof Integer) {
            return ((Integer) slotExtraObject).intValue();
        }
        return 0;
    }

    private int f() {
        Object slotExtraObject = this.e.getSlotExtraObject("key_baidu_native_bullet_width");
        if (slotExtraObject instanceof Integer) {
            return ((Integer) slotExtraObject).intValue();
        }
        return 0;
    }

    private String g() {
        try {
            XAdNativeResponse xAdNativeResponse = this.f3875a;
            if (xAdNativeResponse != null) {
                return (String) xAdNativeResponse.getAdDataForKey("request_id");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v23, types: [T, java.util.HashMap, java.util.Map] */
    @Override // com.bytedance.msdk.adapter.baidu.base.proto.AdnAdapterBaseFunction
    public <T> T applyFunction(int i, SparseArray<Object> sparseArray, Class<T> cls) {
        XAdNativeResponse xAdNativeResponse;
        Context context;
        Context context2;
        if (i == 8121) {
            return (T) isReadyStatusForProto2(isReadyStatus(), sparseArray, cls);
        }
        if (i == 8163) {
            return (T) String.valueOf(getVideoUrl());
        }
        if (i == 8135) {
            return (T) Boolean.valueOf(hasDislike());
        }
        if (i == 6085) {
            XAdNativeResponse xAdNativeResponse2 = this.f3875a;
            if (xAdNativeResponse2 != null) {
                xAdNativeResponse2.setAdDislikeListener(new NativeResponse.AdDislikeListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.8
                    public void onDislikeClick() {
                        BaiduNativeAd.this.notifyDislikeClick("百度智能优选dislike接口无关闭原因", null);
                        BaiduNativeAd.this.notifyDislikeSelect(0, "百度智能优选dislike接口无关闭原因");
                    }

                    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdDislikeListener
                    public void onDislikeItemClick(String str) {
                        BaiduNativeAd.this.notifyDislikeClick(str, null);
                        BaiduNativeAd.this.notifyDislikeSelect(0, str);
                    }

                    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdDislikeListener
                    public void onDislikeWindowClose() {
                        BaiduNativeAd.this.notifyDislikeOnCancel();
                    }

                    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdDislikeListener
                    public void onDislikeWindowShow() {
                        BaiduNativeAd.this.notifyDislikeOnShow();
                    }
                });
            }
        } else if (i == 8109) {
            this.b = true;
        } else {
            if (i == 8120) {
                return (T) Boolean.valueOf(this.b);
            }
            if (i == 8194) {
                Map map = (Map) MediationValueUtil.objectValue(sparseArray.get(8075), Map.class, null);
                if (map != null && (map.get(MediationConstant.BAIDU_DISLIKE_CLICK_ITEM) instanceof DislikeEvent)) {
                    DislikeEvent dislikeEvent = (DislikeEvent) map.get(MediationConstant.BAIDU_DISLIKE_CLICK_ITEM);
                    XAdNativeResponse xAdNativeResponse3 = this.f3875a;
                    if (xAdNativeResponse3 != null) {
                        xAdNativeResponse3.dislikeClick(dislikeEvent);
                    }
                }
            } else if (i == 8191) {
                XAdNativeResponse xAdNativeResponse4 = this.f3875a;
                if (xAdNativeResponse4 != null) {
                    xAdNativeResponse4.pauseAppDownload();
                }
            } else if (i == 8192) {
                XAdNativeResponse xAdNativeResponse5 = this.f3875a;
                if (xAdNativeResponse5 != null) {
                    xAdNativeResponse5.resumeAppDownload();
                }
            } else if (i == 8193) {
                return (T) Integer.valueOf(getDownloadStatus());
            }
        }
        if (i == 8159) {
            a((Activity) MediationValueUtil.objectValue(sparseArray.get(20033), Activity.class, null), (ViewGroup) MediationValueUtil.objectValue(sparseArray.get(8067), ViewGroup.class, null), (List) MediationValueUtil.objectValue(sparseArray.get(8068), List.class, null), (List) MediationValueUtil.objectValue(sparseArray.get(8069), List.class, null), BaiduAdapterUtil.buildViewBinder(AdnAdapterBridgeWrapper.covertToFunction(MediationValueUtil.objectValue(sparseArray.get(8071), Object.class, null))));
        } else {
            if (i == 8147) {
                return (T) g();
            }
            if (i == 8142) {
                if (BaiduAdapterUtil.hasMethodBiddingSuccess(this.f3875a)) {
                    Map<? extends String, ? extends Object> map2 = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                    MediationApiLog.i("-------baidu_bid_win --------- map = " + map2);
                    if (map2 != null) {
                        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
                        linkedHashMap.putAll(map2);
                        XAdNativeResponse xAdNativeResponse6 = this.f3875a;
                        if (xAdNativeResponse6 != null) {
                            xAdNativeResponse6.biddingSuccess(linkedHashMap, new BiddingListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.9
                                @Override // com.baidu.mobads.sdk.api.BiddingListener
                                public void onBiddingResult(boolean z, String str, HashMap<String, Object> hashMap) {
                                    MediationApiLog.i("baidu-onBiddingResult-win: " + z + "msg: " + str);
                                }
                            });
                        }
                    }
                }
            } else if (i == 8144) {
                if (BaiduAdapterUtil.hasMethodBiddingFail(this.f3875a)) {
                    Map<? extends String, ? extends Object> map3 = (Map) MediationValueUtil.objectValue(sparseArray.get(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p), Map.class, null);
                    MediationApiLog.i("-------baidu_bid_lose --------- map = " + map3);
                    if (map3 != null) {
                        LinkedHashMap<String, Object> linkedHashMap2 = new LinkedHashMap<>();
                        linkedHashMap2.putAll(map3);
                        XAdNativeResponse xAdNativeResponse7 = this.f3875a;
                        if (xAdNativeResponse7 != null) {
                            xAdNativeResponse7.biddingFail(linkedHashMap2, new BiddingListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.10
                                @Override // com.baidu.mobads.sdk.api.BiddingListener
                                public void onBiddingResult(boolean z, String str, HashMap<String, Object> hashMap) {
                                    MediationApiLog.i("baidu-onBiddingResult-loss: " + z + "msg: " + str);
                                }
                            });
                        }
                    }
                }
            } else {
                if (i == 6164) {
                    WeakReference<Context> weakReference = this.d;
                    if (weakReference == null || (context2 = weakReference.get()) == null) {
                        return null;
                    }
                    return (T) a(context2);
                }
                if (i == 8268) {
                    if (this.f3875a != null) {
                        return (T) Double.valueOf(r12.getDuration());
                    }
                } else if (i != 8269) {
                    if (i == 8267) {
                        WeakReference<Context> weakReference2 = this.d;
                        if (weakReference2 != null && (context = weakReference2.get()) != null) {
                            return (T) BitmapFactory.decodeResource(context.getResources(), R.drawable.tt_baidu_logo);
                        }
                    } else if (i == 8239 && (xAdNativeResponse = this.f3875a) != null) {
                        try {
                            Object adDataForKey = xAdNativeResponse.getAdDataForKey("act_url");
                            Object adDataForKey2 = this.f3875a.getAdDataForKey("pk");
                            ?? r2 = (T) new HashMap();
                            r2.put("act_url", adDataForKey);
                            r2.put("pk", adDataForKey2);
                            return r2;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
        return (T) MediationValueUtil.checkClassType(cls);
    }

    @Override // com.bytedance.msdk.adapter.baidu.base.ad.MediationNativeAd, com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        return (T) applyFunction(i, AdnAdapterValueSetBuilder.converToSparseArray(valueSet), cls);
    }

    public int getDownloadStatus() {
        XAdNativeResponse xAdNativeResponse = this.f3875a;
        if (xAdNativeResponse == null) {
            return -1;
        }
        int downloadStatus = xAdNativeResponse.getDownloadStatus();
        if (downloadStatus >= 0 && downloadStatus <= 100) {
            return 2;
        }
        if (downloadStatus == 101) {
            return 9;
        }
        if (downloadStatus == 102) {
            return 12;
        }
        if (downloadStatus == 103) {
            return 10;
        }
        return downloadStatus == 104 ? 11 : 1;
    }

    public String getVideoUrl() {
        XAdNativeResponse xAdNativeResponse;
        return (!isUseCustomVideo() || (xAdNativeResponse = this.f3875a) == null) ? "" : xAdNativeResponse.getVideoUrl();
    }

    public boolean hasDislike() {
        return false;
    }

    public Integer isReadyStatus() {
        WeakReference<Context> weakReference = this.d;
        Context context = weakReference != null ? weakReference.get() : null;
        XAdNativeResponse xAdNativeResponse = this.f3875a;
        return Integer.valueOf((xAdNativeResponse == null || !xAdNativeResponse.isAdAvailable(context)) ? 4 : 2);
    }

    @Override // com.bytedance.msdk.adapter.baidu.base.ad.MediationNativeAd, com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        AdnAdapterValueSetBuilder create = AdnAdapterValueSetBuilder.create();
        create.add(8035, this);
        return create.build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        if (r6.f3875a.getAdActionType() == 2) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a() {
        /*
            r6 = this;
            com.baidu.mobads.sdk.api.XAdNativeResponse r0 = r6.f3875a
            java.lang.String r1 = ""
            if (r0 == 0) goto L46
            int r0 = r0.getDownloadStatus()
            java.lang.String r2 = "去看看"
            java.lang.String r3 = "立即下载"
            r4 = 2
            if (r0 >= 0) goto L1d
            com.baidu.mobads.sdk.api.XAdNativeResponse r0 = r6.f3875a
            int r0 = r0.getAdActionType()
            if (r0 != r4) goto L1b
        L19:
            r1 = r3
            goto L39
        L1b:
            r1 = r2
            goto L39
        L1d:
            r5 = 101(0x65, float:1.42E-43)
            if (r0 >= r5) goto L2d
            com.baidu.mobads.sdk.api.XAdNativeResponse r0 = r6.f3875a
            int r0 = r0.getAdActionType()
            if (r0 != r4) goto L2a
            goto L19
        L2a:
            java.lang.String r1 = "查看详情"
            goto L39
        L2d:
            if (r0 != r5) goto L39
            com.baidu.mobads.sdk.api.XAdNativeResponse r0 = r6.f3875a
            int r0 = r0.getAdActionType()
            if (r0 != r4) goto L1b
            java.lang.String r1 = "点击安装"
        L39:
            com.baidu.mobads.sdk.api.XAdNativeResponse r0 = r6.f3875a
            java.lang.String r0 = r0.getActButtonString()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L46
            r1 = r0
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.a():java.lang.String");
    }

    private void b(ViewGroup viewGroup) {
        a(viewGroup);
    }

    private void c(ViewGroup viewGroup, MediationViewBinder mediationViewBinder) {
        Map<String, Integer> map;
        ViewGroup viewGroup2;
        try {
            if (this.f3875a == null || mediationViewBinder == null || !BaiduAdapterUtil.currentSdkVerGreaterThanOrEqual(BaiduAdapterUtil.VERSION_9_37) || (map = mediationViewBinder.extras) == null || map.get("key_baidu_native_bullet_container_id") == null || (viewGroup2 = (ViewGroup) viewGroup.findViewById(mediationViewBinder.extras.get("key_baidu_native_bullet_container_id").intValue())) == null) {
                return;
            }
            viewGroup2.removeAllViews();
            viewGroup2.setVisibility(0);
            int f = f();
            int e = e();
            if (f <= 0) {
                f = -1;
            }
            if (e <= 0) {
                e = -2;
            }
            View renderBulletView = this.f3875a.renderBulletView(f, e);
            if (renderBulletView != null) {
                removeSelfFromParent(renderBulletView);
                viewGroup2.addView(renderBulletView);
            }
        } catch (Throwable unused) {
        }
    }

    private void b(ViewGroup viewGroup, MediationViewBinder mediationViewBinder) {
        try {
            if (this.f3875a != null && mediationViewBinder != null) {
                if (!(viewGroup instanceof FrameLayout) || !BaiduAdapterUtil.currentSdkVerGreaterThanOrEqual(BaiduAdapterUtil.VERSION_9_35)) {
                    return;
                }
                Map<String, Integer> map = mediationViewBinder.extras;
                if (map != null && map.get("key_baidu_native_flippage_container_id") != null) {
                    ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(mediationViewBinder.extras.get("key_baidu_native_flippage_container_id").intValue());
                    if (viewGroup2 == null) {
                        return;
                    }
                    viewGroup2.removeAllViews();
                    viewGroup2.setVisibility(0);
                    View renderFlipPageView = this.f3875a.renderFlipPageView();
                    if (renderFlipPageView != null) {
                        removeSelfFromParent(renderFlipPageView);
                        ViewGroup.LayoutParams d = d();
                        MediationApiLog.i("Tme", "flipPageLayoutParams:" + d);
                        MediationApiLog.i("Tme", "flipPageContainer:" + viewGroup2);
                        if (d == null) {
                            viewGroup2.addView(renderFlipPageView);
                        } else {
                            viewGroup2.addView(renderFlipPageView, d);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void a(Context context, ViewGroup viewGroup, MediationViewBinder mediationViewBinder) {
        FrameLayout frameLayout;
        XNativeView a2;
        int i;
        ViewGroup viewGroup2;
        if (viewGroup == null || mediationViewBinder == null) {
            return;
        }
        if (context == null) {
            context = viewGroup.getContext();
        }
        a(viewGroup, mediationViewBinder);
        b(viewGroup, mediationViewBinder);
        c(viewGroup, mediationViewBinder);
        View findViewById = viewGroup.findViewById(mediationViewBinder.logoLayoutId);
        if (findViewById instanceof ViewGroup) {
            findViewById.setVisibility(0);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setGravity(17);
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ImageView imageView = new ImageView(context);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(BaiduAdapterUtil.dp2px(context, 15.0f), BaiduAdapterUtil.dp2px(context, 15.0f)));
            linearLayout.addView(imageView);
            ImageView imageView2 = new ImageView(context);
            imageView2.setLayoutParams(new LinearLayout.LayoutParams(BaiduAdapterUtil.dp2px(context, 25.0f), BaiduAdapterUtil.dp2px(context, 13.0f)));
            linearLayout.addView(imageView2);
            new DownloadImageTask(imageView).execute(this.f3875a.getBaiduLogoUrl());
            new DownloadImageTask(imageView2).execute(this.f3875a.getAdLogoUrl());
            ViewGroup viewGroup3 = (ViewGroup) findViewById;
            viewGroup3.removeAllViews();
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            layoutParams.width = BaiduAdapterUtil.dp2px(context, 38.0f);
            layoutParams.height = BaiduAdapterUtil.dp2px(context, 13.0f);
            findViewById.setLayoutParams(layoutParams);
            viewGroup3.addView(linearLayout, -1, -1);
        }
        try {
            MediationAdSlotValueSet mediationAdSlotValueSet = this.c;
            if (mediationAdSlotValueSet != null) {
                r1 = mediationAdSlotValueSet.getShakeViewWidth() > 0.0f ? (int) this.c.getShakeViewWidth() : 80;
                i = this.c.getShakeViewHeight() > 0.0f ? (int) this.c.getShakeViewHeight() : 80;
            } else {
                i = 80;
            }
            View renderShakeView = this.f3875a.renderShakeView(r1, i, new NativeResponse.AdShakeViewListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.3
                @Override // com.baidu.mobads.sdk.api.NativeResponse.AdShakeViewListener
                public void onDismiss() {
                    try {
                        BaiduNativeAd.this.shakeViewDismissed();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            if (renderShakeView != null && (viewGroup2 = (ViewGroup) viewGroup.findViewById(mediationViewBinder.shakeViewContainerId)) != null) {
                viewGroup2.removeView(renderShakeView);
                removeSelfFromParent(renderShakeView);
                viewGroup2.addView(renderShakeView);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if ((!isUseCustomVideo() || TextUtils.isEmpty(this.f3875a.getVideoUrl())) && (frameLayout = (FrameLayout) viewGroup.findViewById(mediationViewBinder.mediaViewId)) != null && getImageMode() == 5 && (a2 = a(context)) != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(a2, -1, -1);
            a2.render();
        }
    }

    private void a(Context context, ViewGroup viewGroup, List<View> list, List<View> list2, MediationViewBinder mediationViewBinder) {
        if (this.f3875a == null || !(viewGroup instanceof FrameLayout)) {
            return;
        }
        if (mediationViewBinder != null) {
            a(context, viewGroup, mediationViewBinder);
        }
        b(viewGroup);
        this.f3875a.registerViewForInteraction(viewGroup, list, list2, new NativeResponse.AdInteractionListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.7
            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADExposed() {
                BaiduNativeAd.this.notifyOnShowAd();
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADExposureFailed(int i) {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onADStatusChanged() {
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onAdClick() {
                BaiduNativeAd.this.notifyOnClickAd();
            }

            @Override // com.baidu.mobads.sdk.api.NativeResponse.AdInteractionListener
            public void onAdUnionClick() {
            }
        });
    }

    private void a(final ViewGroup viewGroup) {
        WeakReference<Context> weakReference;
        try {
            if (this.f3875a != null && (viewGroup instanceof FrameLayout) && !this.f && BaiduAdapterUtil.currentSdkVerGreaterThanOrEqual(BaiduAdapterUtil.VERSION_9_42)) {
                ViewGroup.LayoutParams c = c();
                if (c == null) {
                    MediationApiLog.e("Tme", "eCommerceLayoutParams is null");
                    return;
                }
                MediationApiLog.i("Tme", "eCommerceLayoutParams:" + c);
                View renderECommerceView = this.f3875a.renderECommerceView(new NativeResponse.AdShakeViewListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.2
                    @Override // com.baidu.mobads.sdk.api.NativeResponse.AdShakeViewListener
                    public void onDismiss() {
                        MediationApiLog.i("Tme", "ECommerceFloatView onDismiss()");
                        BaiduNativeAd.this.f = true;
                        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewWithTag(BaiduNativeAd.this.g);
                        if (frameLayout != null) {
                            frameLayout.setVisibility(8);
                        }
                    }
                });
                if (renderECommerceView == null || (weakReference = this.d) == null || weakReference.get() == null) {
                    return;
                }
                FrameLayout frameLayout = (FrameLayout) viewGroup.findViewWithTag(this.g);
                if (frameLayout == null) {
                    frameLayout = new FrameLayout(this.d.get());
                    frameLayout.setTag(this.g);
                    viewGroup.addView(frameLayout, c);
                } else {
                    frameLayout.removeAllViews();
                }
                frameLayout.setVisibility(0);
                removeSelfFromParent(renderECommerceView);
                frameLayout.addView(renderECommerceView);
                MediationApiLog.i("Tme", "showECommerceView addView");
            }
        } catch (Throwable unused) {
        }
    }

    private void a(ViewGroup viewGroup, MediationViewBinder mediationViewBinder) {
        try {
            if (this.f3875a != null && mediationViewBinder != null) {
                if (!(viewGroup instanceof FrameLayout) || !BaiduAdapterUtil.currentSdkVerGreaterThanOrEqual(BaiduAdapterUtil.VERSION_9_35)) {
                    return;
                }
                Map<String, Integer> map = mediationViewBinder.extras;
                if (map != null && map.get("key_baidu_native_coupon_container_id") != null) {
                    ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(mediationViewBinder.extras.get("key_baidu_native_coupon_container_id").intValue());
                    if (viewGroup2 == null) {
                        return;
                    }
                    viewGroup2.removeAllViews();
                    viewGroup2.setVisibility(0);
                    View renderCouponFloatView = this.f3875a.renderCouponFloatView(new NativeResponse.AdShakeViewListener() { // from class: com.bytedance.msdk.adapter.baidu.BaiduNativeAd.1
                        @Override // com.baidu.mobads.sdk.api.NativeResponse.AdShakeViewListener
                        public void onDismiss() {
                            MediationApiLog.i("Tme", "CouponFloatView onDismiss()");
                        }
                    });
                    if (renderCouponFloatView != null) {
                        removeSelfFromParent(renderCouponFloatView);
                        ViewGroup.LayoutParams b = b();
                        MediationApiLog.i("Tme", "couponLayoutParams:" + b);
                        MediationApiLog.i("Tme", "couponFloatContainer:" + viewGroup2);
                        if (b == null) {
                            viewGroup2.addView(renderCouponFloatView);
                        } else {
                            viewGroup2.addView(renderCouponFloatView, b);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
