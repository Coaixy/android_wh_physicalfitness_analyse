package com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.bytedance.msdk.adapter.ks.KsNativeLoader;
import com.bytedance.msdk.adapter.ks.base.config.MediationAdSlotValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.model.NativeAdExtraData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private boolean f4210a;

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context, MediationAdSlotValueSet mediationAdSlotValueSet, KsNativeLoader ksNativeLoader) {
        try {
            KsScene.Builder adNum = new KsScene.Builder(Long.valueOf(mediationAdSlotValueSet.getADNId()).longValue()).adNum(mediationAdSlotValueSet.getAdCount());
            if (context != null) {
                int a2 = o.a(context);
                if (mediationAdSlotValueSet.getWidth() != 0) {
                    a2 = mediationAdSlotValueSet.getWidth();
                } else if (mediationAdSlotValueSet.getExpressWidth() != 0.0f) {
                    a2 = (int) o.a(context, mediationAdSlotValueSet.getExpressWidth());
                }
                adNum = adNum.width(a2);
            }
            if (mediationAdSlotValueSet.isExpress()) {
                a(context, adNum.build(), mediationAdSlotValueSet, ksNativeLoader);
                return;
            }
            Map<String, Object> extraObject = mediationAdSlotValueSet.getExtraObject();
            if (extraObject != null) {
                Object obj = extraObject.get(MediationConstant.GM_EXTRA_KEY_KS_ENABLE_ROTATE);
                if (obj instanceof Boolean) {
                    try {
                        adNum.setNativeAdExtraData(new NativeAdExtraData().setEnableRotate(((Boolean) obj).booleanValue()));
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            b(context, adNum.build(), mediationAdSlotValueSet, ksNativeLoader);
        } catch (Exception unused) {
            ksNativeLoader.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "代码位不合法");
        }
    }

    public void a(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet, final KsNativeLoader ksNativeLoader) {
        boolean a2 = o.a(ksNativeLoader, mediationAdSlotValueSet);
        this.f4210a = a2;
        if (a2) {
            n.a(new Runnable() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.k.1
                @Override // java.lang.Runnable
                public void run() {
                    k.this.b(context.getApplicationContext(), mediationAdSlotValueSet, ksNativeLoader);
                    n.a(getClass().getName(), context.getApplicationContext());
                }
            });
        } else {
            b(context.getApplicationContext(), mediationAdSlotValueSet, ksNativeLoader);
        }
    }

    private void a(final Context context, KsScene ksScene, final MediationAdSlotValueSet mediationAdSlotValueSet, final KsNativeLoader ksNativeLoader) {
        KsLoadManager loadManager = KsAdSDK.getLoadManager();
        if (loadManager != null) {
            loadManager.loadConfigFeedAd(ksScene, new KsLoadManager.FeedAdListener() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.k.2
                @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                public void onError(int i, String str) {
                    ksNativeLoader.notifyAdFailed(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.FeedAdListener
                public void onFeedAdLoad(@Nullable List<KsFeedAd> list) {
                    if (list == null || list.isEmpty()) {
                        ksNativeLoader.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "返回广告位列表空");
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (KsFeedAd ksFeedAd : list) {
                        if (ksFeedAd != null) {
                            Function<SparseArray<Object>, Object> gMBridge = ksNativeLoader.getGMBridge();
                            new e(context, ksFeedAd, mediationAdSlotValueSet, gMBridge, ksNativeLoader, k.this.f4210a);
                            arrayList.add(gMBridge);
                        }
                    }
                    ksNativeLoader.notifyAdSuccess(arrayList);
                }
            });
        }
    }

    private void b(final Context context, KsScene ksScene, final MediationAdSlotValueSet mediationAdSlotValueSet, final KsNativeLoader ksNativeLoader) {
        KsLoadManager loadManager = KsAdSDK.getLoadManager();
        if (loadManager != null) {
            loadManager.loadNativeAd(ksScene, new KsLoadManager.NativeAdListener() { // from class: com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.k.3
                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public void onError(int i, String str) {
                    ksNativeLoader.notifyAdFailed(i, str);
                }

                @Override // com.kwad.sdk.api.KsLoadManager.NativeAdListener
                public void onNativeAdLoad(@Nullable List<KsNativeAd> list) {
                    if (list == null || list.isEmpty()) {
                        ksNativeLoader.notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "返回广告位列表空");
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (KsNativeAd ksNativeAd : list) {
                        Function<SparseArray<Object>, Object> gMBridge = ksNativeLoader.getGMBridge();
                        new d(context, ksNativeAd, mediationAdSlotValueSet, gMBridge, ksNativeLoader, k.this.f4210a);
                        arrayList.add(gMBridge);
                    }
                    ksNativeLoader.notifyAdSuccess(arrayList);
                }
            });
        }
    }
}
