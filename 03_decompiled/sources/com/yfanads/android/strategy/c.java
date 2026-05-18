package com.yfanads.android.strategy;

import com.yfanads.android.callback.BaseAdapterEvent;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.banner.YFBannerSetting;
import com.yfanads.android.core.draw.YFDrawSetting;
import com.yfanads.android.core.full.YFFullScreenVideoSetting;
import com.yfanads.android.core.inter.YFInterstitialSetting;
import com.yfanads.android.core.nat.YFNativeExpressSetting;
import com.yfanads.android.core.render.YFNativeSetting;
import com.yfanads.android.core.reward.YFRewardVideoSetting;
import com.yfanads.android.core.roll.YFRollAdsSetting;
import com.yfanads.android.core.shop.YFShopMallSetting;
import com.yfanads.android.core.splash.YFSplashSetting;
import com.yfanads.android.core.toppush.YFTopPushSetting;
import com.yfanads.android.model.YFAdType;
import com.yfanads.android.utils.ReflectionUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f12566a;
    public static final HashMap b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f12567a;
        public final Class<?> b;

        public a(String str, Class<?> cls) {
            this.f12567a = str;
            this.b = cls;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f12566a = hashMap;
        HashMap hashMap2 = new HashMap();
        b = hashMap2;
        hashMap.put(1, YFAdsConst.CHANEL_CSJ_PATH);
        hashMap.put(2, YFAdsConst.CHANEL_YLH_PATH);
        hashMap.put(3, YFAdsConst.CHANEL_BD_PATH);
        hashMap.put(4, YFAdsConst.CHANEL_KS_PATH);
        hashMap.put(12, YFAdsConst.CHANEL_ADX_PATH);
        hashMap.put(6, YFAdsConst.CHANEL_HW_PATH);
        hashMap.put(7, YFAdsConst.CHANEL_XM_PATH);
        hashMap.put(8, YFAdsConst.CHANEL_OPPO_PATH);
        hashMap.put(9, YFAdsConst.CHANEL_JD_PATH);
        hashMap.put(10, YFAdsConst.CHANEL_VIVO_PATH);
        hashMap.put(11, YFAdsConst.CHANEL_CSJ_GROMORE_PATH);
        hashMap.put(13, YFAdsConst.CHANEL_RY_PAT);
        hashMap.put(14, YFAdsConst.CHANEL_TANX_PAT);
        hashMap.put(15, YFAdsConst.CHANEL_AY_PATH);
        hashMap.put(16, YFAdsConst.CHANEL_XU_PATH);
        hashMap.put(17, YFAdsConst.CHANEL_GE_PATH);
        hashMap.put(18, YFAdsConst.CHANEL_CJ_PATH);
        hashMap.put(19, YFAdsConst.CHANEL_IN_PATH);
        hashMap.put(20, YFAdsConst.CHANEL_JC_PATH);
        hashMap.put(21, YFAdsConst.CHANEL_NAL_PATH);
        hashMap2.put(YFAdType.SPLASH, new a("SplashAdapter", YFSplashSetting.class));
        hashMap2.put(YFAdType.BANNER, new a("BannerAdapter", YFBannerSetting.class));
        hashMap2.put(YFAdType.INTR, new a("InterstitialAdapter", YFInterstitialSetting.class));
        hashMap2.put(YFAdType.DRAW, new a("DrawAdapter", YFDrawSetting.class));
        hashMap2.put(YFAdType.FULL, new a("FullScreenVideoAdapter", YFFullScreenVideoSetting.class));
        hashMap2.put(YFAdType.REWARD, new a("RewardVideoAdapter", YFRewardVideoSetting.class));
        hashMap2.put(YFAdType.NATIV, new a("NativeExpressAdapter", YFNativeExpressSetting.class));
        hashMap2.put(YFAdType.ROLL, new a("RollAdapter", YFRollAdsSetting.class));
        hashMap2.put(YFAdType.CUSTOM, new a("NativeAdapter", YFNativeSetting.class));
        hashMap2.put(YFAdType.MIXBANNER, new a("MixBannerAdapter", YFNativeExpressSetting.class));
        hashMap2.put(YFAdType.TOPPUSH, new a("TopPushAdapter", YFTopPushSetting.class));
        hashMap2.put(YFAdType.SHOPMALL, new a("ShopMallAdapter", YFShopMallSetting.class));
    }

    public static BaseChanelAdapter a(Integer num, YFAdType yFAdType, BaseAdapterEvent baseAdapterEvent) {
        try {
            String str = (String) f12566a.get(num);
            a aVar = (a) b.get(yFAdType);
            if (aVar == null) {
                return null;
            }
            return (BaseChanelAdapter) ReflectionUtils.getSDKAdapter(num.intValue(), "com.yfanads.ads.chanel." + (str + aVar.f12567a), aVar.b, baseAdapterEvent);
        } catch (Exception unused) {
            YFLog.error("getSdkAdapter error");
            return null;
        }
    }
}
