package com.hihonor.adsdk.base.mediation.adn;

import android.content.Context;
import android.util.ArrayMap;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.api.feed.PictureTextExpressAd;
import com.hihonor.adsdk.base.api.interstitial.InterstitialExpressAd;
import com.hihonor.adsdk.base.api.reward.RewardExpressAd;
import com.hihonor.adsdk.base.api.splash.SplashExpressAd;
import com.hihonor.adsdk.base.g.j.d.c;
import com.hihonor.adsdk.base.g.j.d.x;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.hihonor.adsdk.base.mediation.core.imp.AdapterConstructorBean;
import com.hihonor.adsdk.base.mediation.interfaces.BaseAdapter;
import com.hihonor.adsdk.base.mediation.interfaces.BaseBannerAd;
import com.hihonor.adsdk.common.b.b;
import com.huawei.hms.framework.common.BundleUtil;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class AdnAdapter {
    private static final String TAG = "AdnAdapter";
    private static ArrayMap<String, String> splashPathMap = new ArrayMap<>();
    private static ArrayMap<String, String> nativePathMap = new ArrayMap<>();
    private static ArrayMap<String, String> interstitialPathMap = new ArrayMap<>();
    private static ArrayMap<String, String> rewardPathMap = new ArrayMap<>();

    static {
        splashPathMap.put("0", AdnConfig.d.hnadsa);
        splashPathMap.put("1", AdnConfig.c.hnadsd);
        nativePathMap.put("0", AdnConfig.d.hnadsb);
        nativePathMap.put("1", AdnConfig.c.hnadsb);
        rewardPathMap.put("0", AdnConfig.d.hnadsc);
        rewardPathMap.put("1", AdnConfig.c.hnadsc);
        interstitialPathMap.put("0", AdnConfig.d.hnadsd);
        interstitialPathMap.put("1", AdnConfig.c.hnadse);
    }

    public static <T> T createAdapter(Class<T> cls, String str, Map<String, Object> map) {
        Exception exc;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        T t;
        Context context;
        String str6;
        Integer num;
        String str7;
        Integer num2;
        Integer num3;
        Long l;
        String str8;
        String str9;
        String valueOf;
        String valueOf2;
        String str10;
        Integer num4;
        String str11;
        double doubleValue;
        Class<? extends U> asSubclass;
        String str12 = "";
        try {
            context = (Context) map.get("context");
            str4 = (String) getParamsAgreement(map, "appId", "");
            try {
                str5 = (String) getParamsAgreement(map, "posId", "");
                try {
                    str6 = (String) getParamsAgreement(map, SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, "");
                    num = (Integer) getParamsAgreement(map, "adCount", 0);
                    num.intValue();
                    str7 = (String) getParamsAgreement(map, "adContext", "");
                    num2 = (Integer) getParamsAgreement(map, "adWidth", 0);
                    num2.intValue();
                    num3 = (Integer) getParamsAgreement(map, "adHeight", 0);
                    num3.intValue();
                    l = (Long) getParamsAgreement(map, "timeOutMillis", 0);
                    l.longValue();
                    str8 = (String) getParamsAgreement(map, "mediaRequestId", "");
                    try {
                        valueOf = String.valueOf(getParamsAgreement(map, "brandType", ""));
                        try {
                            valueOf2 = String.valueOf(getParamsAgreement(map, "adnType", ""));
                        } catch (Exception e) {
                            str9 = str8;
                            exc = e;
                            str3 = "";
                            str2 = valueOf;
                        }
                    } catch (Exception e2) {
                        str9 = str8;
                        exc = e2;
                        str2 = "";
                        str3 = str2;
                    }
                } catch (Exception e3) {
                    exc = e3;
                    str2 = "";
                    str3 = str2;
                }
            } catch (Exception e4) {
                exc = e4;
                str2 = "";
                str3 = str2;
                str5 = str3;
            }
        } catch (Exception e5) {
            exc = e5;
            str2 = "";
            str3 = str2;
            str4 = str3;
            str5 = str4;
        }
        try {
            int intValue = ((Integer) getParamsAgreement(map, "adType", 0)).intValue();
            try {
                num4 = (Integer) getParamsAgreement(map, "loadType", -1);
                num4.intValue();
                str11 = (String) getParamsAgreement(map, "rewardName", "");
                doubleValue = ((Double) getParamsAgreement(map, "rewardAmount", 0)).doubleValue();
                asSubclass = Class.forName(str).asSubclass(cls);
                str10 = str8;
            } catch (Exception e6) {
                e = e6;
                str10 = str8;
            }
            try {
                AdapterConstructorBean adapterConstructorBean = new AdapterConstructorBean();
                adapterConstructorBean.setContext(context);
                adapterConstructorBean.setAppId(str4);
                adapterConstructorBean.setPosId(str5);
                adapterConstructorBean.setExt(str6);
                adapterConstructorBean.setRewardName(str11);
                adapterConstructorBean.setRewardAmount(doubleValue);
                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(AdapterConstructorBean.class);
                declaredConstructor.setAccessible(true);
                t = (T) declaredConstructor.newInstance(adapterConstructorBean);
                try {
                    Class cls2 = Integer.TYPE;
                    invoke("setAdCount", cls, t, new Object[]{num}, cls2);
                    invoke("setAdContext", cls, t, new Object[]{str7}, String.class);
                    invoke("setAdWidth", cls, t, new Object[]{num2}, cls2);
                    invoke("setAdHeight", cls, t, new Object[]{num3}, cls2);
                    invoke("setTimeOutMillis", cls, t, new Object[]{l}, Long.TYPE);
                    invoke("setMediaRequestId", cls, t, new Object[]{str10}, String.class);
                    invoke("setLoadType", cls, t, new Object[]{num4}, cls2);
                } catch (Exception e7) {
                    exc = e7;
                    str2 = valueOf;
                    str3 = valueOf2;
                    i = intValue;
                    str12 = str10;
                    b.hnadsb(TAG, "createAdapter, error:" + exc.getMessage(), new Object[0]);
                    c hnadsa = new c.a().hnadsm(str12).hnadsc(str5).hnadsj(String.valueOf(ErrorCode.AD_CREATE_ADAPTER_ERROR)).hnadsk("createAdapter error:" + exc.getMessage()).hnadsw(str4).hnadsb(i).hnadsf(str2).hnadsd(str3).hnadsa();
                    new x(hnadsa, hnadsa.hnadsl(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsa)).hnadse();
                    return t;
                }
            } catch (Exception e8) {
                e = e8;
                exc = e;
                str2 = valueOf;
                str3 = valueOf2;
                i = intValue;
                str12 = str10;
                t = null;
                b.hnadsb(TAG, "createAdapter, error:" + exc.getMessage(), new Object[0]);
                c hnadsa2 = new c.a().hnadsm(str12).hnadsc(str5).hnadsj(String.valueOf(ErrorCode.AD_CREATE_ADAPTER_ERROR)).hnadsk("createAdapter error:" + exc.getMessage()).hnadsw(str4).hnadsb(i).hnadsf(str2).hnadsd(str3).hnadsa();
                new x(hnadsa2, hnadsa2.hnadsl(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsa2)).hnadse();
                return t;
            }
        } catch (Exception e9) {
            str9 = str8;
            exc = e9;
            str2 = valueOf;
            str3 = valueOf2;
            str12 = str9;
            i = 0;
            t = null;
            b.hnadsb(TAG, "createAdapter, error:" + exc.getMessage(), new Object[0]);
            c hnadsa22 = new c.a().hnadsm(str12).hnadsc(str5).hnadsj(String.valueOf(ErrorCode.AD_CREATE_ADAPTER_ERROR)).hnadsk("createAdapter error:" + exc.getMessage()).hnadsw(str4).hnadsb(i).hnadsf(str2).hnadsd(str3).hnadsa();
            new x(hnadsa22, hnadsa22.hnadsl(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsa22)).hnadse();
            return t;
        }
        return t;
    }

    private static String getAdnKey(String str, String str2) {
        return str + BundleUtil.UNDERLINE_TAG + str2;
    }

    public static BaseBannerAd getBannerAd(Map<String, Object> map) {
        return (BaseBannerAd) createAdapter(BaseBannerAd.class, AdnConfig.c.hnadsa, map);
    }

    public static BaseAdapter<InterstitialExpressAd> getInterstitialAd(String str, Map<String, Object> map) {
        return (BaseAdapter) createAdapter(BaseAdapter.class, interstitialPathMap.get(str), map);
    }

    public static BaseAdapter<PictureTextExpressAd> getNativeAd(String str, Map<String, Object> map) {
        return (BaseAdapter) createAdapter(BaseAdapter.class, nativePathMap.get(str), map);
    }

    private static Object getParamsAgreement(Map<String, Object> map, String str, Object obj) {
        Object obj2 = map.get(str);
        return obj2 == null ? obj : obj2;
    }

    public static BaseAdapter<RewardExpressAd> getRewardAd(String str, Map<String, Object> map) {
        return (BaseAdapter) createAdapter(BaseAdapter.class, rewardPathMap.get(str), map);
    }

    public static BaseAdapter<SplashExpressAd> getSplashAd(String str, Map<String, Object> map) {
        return (BaseAdapter) createAdapter(BaseAdapter.class, splashPathMap.get(str), map);
    }

    public static void initCJS(Context context, String str) {
        try {
            Class.forName(AdnConfig.c.hnadsf).getMethod("init", Context.class, String.class).invoke(null, context, str);
        } catch (Exception e) {
            b.hnadsb(TAG, "initCJS, init cjs error, Exception: " + e.getMessage(), new Object[0]);
        }
    }

    private static <T> void invoke(String str, Class<? extends T> cls, T t, Object[] objArr, Class<?>... clsArr) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(t, objArr);
    }
}
