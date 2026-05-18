package com.GGvw.GGvw.GGvw.GGvw;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.config.MApiIMediationViewBinderReversal;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.gdt.base.config.MediationInitConfig;
import com.bytedance.msdk.adapter.gdt.base.config.MediationViewBinder;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class a {
    public static int a(int i) {
        if (i <= 0) {
            return 10001;
        }
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i == 2) {
                return 101;
            }
            if (i != 3) {
                return 10001;
            }
        }
        return i2;
    }

    private static boolean b(MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (mediationAdSlotValueSet.getExtraObject() == null) {
            return false;
        }
        Object obj = mediationAdSlotValueSet.getExtraObject().get("dynamic_adapter_type");
        return (obj instanceof Integer) && ((Integer) obj).intValue() == 1;
    }

    private static boolean c(MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (mediationAdSlotValueSet.getExtraObject() == null) {
            return false;
        }
        Object obj = mediationAdSlotValueSet.getExtraObject().get("wf_dynamic_adapter_type");
        return (obj instanceof Integer) && ((Integer) obj).intValue() == 1;
    }

    public static int a(Object obj) {
        int lossReason;
        if (obj instanceof Integer) {
            lossReason = ((Integer) obj).intValue();
        } else {
            if (!(obj instanceof MediationConstant.BiddingLossReason)) {
                return -1;
            }
            lossReason = ((MediationConstant.BiddingLossReason) obj).getLossReason();
        }
        return a(lossReason);
    }

    public static boolean b(MediationInitConfig mediationInitConfig) {
        Map initAdnMap;
        if (mediationInitConfig == null) {
            return false;
        }
        try {
            initAdnMap = mediationInitConfig.getInitAdnMap();
        } catch (Throwable unused) {
        }
        if (initAdnMap == null) {
            return false;
        }
        Object obj = initAdnMap.get("q_x_c");
        if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
            return true;
        }
        Object obj2 = initAdnMap.get("wf_q_x_c");
        if (obj2 instanceof Integer) {
            if (((Integer) obj2).intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public static MediationViewBinder a(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return null;
        }
        MApiIMediationViewBinderReversal mApiIMediationViewBinderReversal = new MApiIMediationViewBinderReversal(function);
        return new MediationViewBinder.Builder(mApiIMediationViewBinderReversal.getLayoutId()).callToActionId(mApiIMediationViewBinderReversal.getCallToActionId()).addExtras(mApiIMediationViewBinderReversal.getExtras()).descriptionTextId(mApiIMediationViewBinderReversal.getDecriptionTextId()).groupImage1Id(mApiIMediationViewBinderReversal.getGroupImage1Id()).groupImage1Id(mApiIMediationViewBinderReversal.getGroupImage2Id()).groupImage1Id(mApiIMediationViewBinderReversal.getGroupImage3Id()).iconImageId(mApiIMediationViewBinderReversal.getIconImageId()).mainImageId(mApiIMediationViewBinderReversal.getMainImageId()).mediaViewIdId(mApiIMediationViewBinderReversal.getMediaViewId()).logoLayoutId(mApiIMediationViewBinderReversal.getLogoLayoutId()).shakeViewContainerId(mApiIMediationViewBinderReversal.getShakeViewContainerId()).titleId(mApiIMediationViewBinderReversal.getTitleId()).sourceId(mApiIMediationViewBinderReversal.getSourceId()).build();
    }

    public static void a(MediationInitConfig mediationInitConfig) {
    }

    public static void a(Map map) {
        a(map, true);
    }

    public static void a(Map map, boolean z) {
        if (map != null) {
            HashMap hashMap = new HashMap();
            Object obj = map.get(com.umeng.analytics.pro.f.D);
            if ((obj instanceof Double) && ((Double) obj).doubleValue() != -1.0d) {
                hashMap.put(com.umeng.analytics.pro.f.D, obj.toString());
            }
            Object obj2 = map.get(com.umeng.analytics.pro.f.C);
            if ((obj2 instanceof Double) && ((Double) obj2).doubleValue() != -1.0d) {
                hashMap.put(com.umeng.analytics.pro.f.C, obj2.toString());
            }
            Object obj3 = map.get("loc_time");
            if ((obj3 instanceof Long) && ((Long) obj3).longValue() != -1) {
                hashMap.put("loc_time", obj3.toString());
            }
            if (!z) {
                hashMap.put("shakable", "0");
            }
            GlobalSetting.setExtraUserData(hashMap);
        }
    }

    public static boolean a(MediationAdLoaderBaseFunction mediationAdLoaderBaseFunction, MediationAdSlotValueSet mediationAdSlotValueSet) {
        boolean z;
        if (mediationAdLoaderBaseFunction != null && mediationAdSlotValueSet != null) {
            boolean b = b(mediationAdSlotValueSet);
            boolean isClientBidding = mediationAdLoaderBaseFunction.isClientBidding();
            boolean c = c(mediationAdSlotValueSet);
            if (mediationAdLoaderBaseFunction.getBiddingType() == 0) {
                z = true;
                if ((!b && isClientBidding) || (c && z)) {
                    return true;
                }
            }
            z = false;
            if (!b) {
            }
        }
        return false;
    }

    public static boolean a(MediationAdSlotValueSet mediationAdSlotValueSet) {
        Map<String, Object> params = mediationAdSlotValueSet.getParams();
        if (params == null) {
            return false;
        }
        Object obj = params.get(MediationConstant.BANNER_AUTO_HEIGHT);
        try {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean a(MediationInitConfig mediationInitConfig, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && mediationInitConfig != null) {
            try {
                Map<String, Object> userPrivacyConfig = mediationInitConfig.userPrivacyConfig();
                if (userPrivacyConfig == null) {
                    return z;
                }
                Object obj = userPrivacyConfig.get(str);
                return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : obj instanceof Integer ? ((Integer) obj).intValue() != 0 : ((obj instanceof String) && "0".equals(obj)) ? false : true;
            } catch (Throwable unused) {
            }
        }
        return z;
    }
}
