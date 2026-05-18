package com.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n.gIm07mI3n;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.mobads.sdk.internal.cn;
import com.bytedance.msdk.adapter.ks.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.ks.base.config.MApiIMediationViewBinderReversal;
import com.bytedance.msdk.adapter.ks.base.config.MediationAdSlotValueSet;
import com.bytedance.msdk.adapter.ks.base.config.MediationInitConfig;
import com.bytedance.msdk.adapter.ks.base.config.MediationViewBinder;
import com.bytedance.msdk.adapter.ks.base.utils.MediationApiLog;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import java.util.Map;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class o {
    public static float a(Context context, float f) {
        if (context == null) {
            return 0.0f;
        }
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static long b(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("lossBidEcpm");
            if (obj instanceof Double) {
                return ((Double) obj).longValue();
            }
        }
        return 0L;
    }

    public static int c(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("failureCode");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return 0;
    }

    public static int d(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("bidEcpm");
            if (obj instanceof Double) {
                return ((Double) obj).intValue();
            }
        }
        return 0;
    }

    public static int e(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("adType");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return 2;
    }

    public static String f(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get(MediationConstant.KEY_ADN_NAME);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return "other";
    }

    public static int a(int i) {
        if (i != 1) {
            return i != 2 ? -1 : 3;
        }
        return 4;
    }

    private static boolean b(MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (mediationAdSlotValueSet.getExtraObject() == null) {
            return false;
        }
        Object obj = mediationAdSlotValueSet.getExtraObject().get("wf_dynamic_adapter_type");
        return (obj instanceof Integer) && ((Integer) obj).intValue() == 1;
    }

    public static int a(Context context) {
        return context.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
    }

    public static boolean b(Object obj) {
        return a(obj, "reportAdExposureFailed", Integer.TYPE, AdExposureFailedReason.class);
    }

    public static long a(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("bidEcpm");
            if (obj instanceof Double) {
                return ((Double) obj).longValue();
            }
        }
        return 0L;
    }

    public static MediationViewBinder a(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return null;
        }
        MApiIMediationViewBinderReversal mApiIMediationViewBinderReversal = new MApiIMediationViewBinderReversal(function);
        return new MediationViewBinder.Builder(mApiIMediationViewBinderReversal.getLayoutId()).callToActionId(mApiIMediationViewBinderReversal.getCallToActionId()).addExtras(mApiIMediationViewBinderReversal.getExtras()).descriptionTextId(mApiIMediationViewBinderReversal.getDecriptionTextId()).groupImage1Id(mApiIMediationViewBinderReversal.getGroupImage1Id()).groupImage1Id(mApiIMediationViewBinderReversal.getGroupImage2Id()).groupImage1Id(mApiIMediationViewBinderReversal.getGroupImage3Id()).iconImageId(mApiIMediationViewBinderReversal.getIconImageId()).mainImageId(mApiIMediationViewBinderReversal.getMainImageId()).mediaViewIdId(mApiIMediationViewBinderReversal.getMediaViewId()).logoLayoutId(mApiIMediationViewBinderReversal.getLogoLayoutId()).shakeViewContainerId(mApiIMediationViewBinderReversal.getShakeViewContainerId()).titleId(mApiIMediationViewBinderReversal.getTitleId()).sourceId(mApiIMediationViewBinderReversal.getSourceId()).build();
    }

    public static String a() {
        try {
            return KsAdSDK.getSDKVersion();
        } catch (Throwable unused) {
            return cn.d;
        }
    }

    public static boolean a(MediationAdLoaderBaseFunction mediationAdLoaderBaseFunction, MediationAdSlotValueSet mediationAdSlotValueSet) {
        boolean z;
        if (mediationAdLoaderBaseFunction != null && mediationAdSlotValueSet != null) {
            boolean a2 = a(mediationAdSlotValueSet);
            boolean isClientBidding = mediationAdLoaderBaseFunction.isClientBidding();
            boolean b = b(mediationAdSlotValueSet);
            if (mediationAdLoaderBaseFunction.getBiddingType() == 0) {
                z = true;
                if ((!a2 && isClientBidding) || (b && z)) {
                    return true;
                }
            }
            z = false;
            if (!a2) {
            }
        }
        return false;
    }

    private static boolean a(MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (mediationAdSlotValueSet.getExtraObject() == null) {
            return false;
        }
        Object obj = mediationAdSlotValueSet.getExtraObject().get("dynamic_adapter_type");
        return (obj instanceof Integer) && ((Integer) obj).intValue() == 1;
    }

    public static boolean a(MediationInitConfig mediationInitConfig) {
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

    public static boolean a(Object obj) {
        Class cls = Long.TYPE;
        return a(obj, "setBidEcpm", cls, cls);
    }

    private static boolean a(Object obj, String str, Class<?>... clsArr) {
        if (obj != null && !TextUtils.isEmpty(str)) {
            try {
                obj.getClass().getMethod(str, clsArr);
                return true;
            } catch (NoSuchMethodException e) {
                MediationApiLog.i("-------ks_no_method --------- " + e.getMessage());
            }
        }
        return false;
    }

    public static boolean a(String str) {
        String a2 = a();
        return (TextUtils.isEmpty(a2) || TextUtils.isEmpty(str) || a2.compareTo(str) < 0) ? false : true;
    }
}
