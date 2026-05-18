package com.huawei.openalliance.ad.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.ads.DefaultTemplate;
import com.huawei.hms.ads.base.R;
import com.huawei.hms.ads.dynamic.IObjectWrapper;
import com.huawei.hms.ads.ek;
import com.huawei.hms.ads.el;
import com.huawei.hms.ads.fh;
import com.huawei.hms.ads.uiengine.IPPSUiEngineCallback;
import com.huawei.openalliance.ad.beans.inner.BaseAdReqParam;
import com.huawei.openalliance.ad.beans.metadata.CtrlExt;
import com.huawei.openalliance.ad.beans.metadata.PromoteInfo;
import com.huawei.openalliance.ad.constant.da;
import com.huawei.openalliance.ad.constant.db;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.AppInfo;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String Code = "AdDataUtil";
    private static final int I = 30459301;
    private static final String V = "updateStyleFcFlag";

    public static Bundle Code(String str, Bundle bundle, IObjectWrapper iObjectWrapper) {
        try {
            com.huawei.hms.ads.uiengine.d V2 = com.huawei.hms.ads.h.V();
            if (V2 != null) {
                return V2.Code(str, bundle, iObjectWrapper);
            }
            return null;
        } catch (Throwable th) {
            fh.I(Code, "invoke ui engine method %s, err: %s", str, th.getClass().getSimpleName());
            return null;
        }
    }

    private static String V(Context context, int i) {
        return context.getResources().getString(i, context.getResources().getString(R.string.hiad_appGallery));
    }

    public static BaseAdReqParam Code(Context context) {
        final at Code2 = at.Code(context);
        i.Code(new Runnable() { // from class: com.huawei.openalliance.ad.utils.c.1
            @Override // java.lang.Runnable
            public void run() {
                el elVar = new el(c.Code(da.Code, (Bundle) null, (IObjectWrapper) null));
                String w = elVar.w(db.Code);
                String w2 = elVar.w(db.V);
                fh.V(c.Code, "cache uiEngineInfo, dslVersion: %s, cachedDslEngineVer: %s", w, w2);
                at.this.Z(w);
                at.this.B(w2);
            }
        });
        String d = Code2.d();
        String e = Code2.e();
        fh.V(Code, "uiEngineInfo from propertiesCache, dslVersion: %s, cachedDslEngineVer: %s", d, e);
        if (TextUtils.isEmpty(d) || TextUtils.isEmpty(e)) {
            return null;
        }
        BaseAdReqParam baseAdReqParam = new BaseAdReqParam();
        baseAdReqParam.Code(d);
        baseAdReqParam.V(e);
        return baseAdReqParam;
    }

    private static String V(Context context, AdContentData adContentData) {
        String str;
        int j = adContentData.j();
        if (j == 0) {
            return null;
        }
        PromoteInfo z = adContentData.z();
        if (j == 10) {
            if (z != null && z.getType() == 2 && !TextUtils.isEmpty(z.getName())) {
                return context.getResources().getString(R.string.hiad_wechat_mini_spec, z.getName());
            }
            String string = context.getResources().getString(R.string.hiad_wechat_mini_spec, "");
            if (string == null) {
                return null;
            }
            return string.trim();
        }
        if (j == 11) {
            return context.getResources().getString(R.string.hiad_share_wx);
        }
        if (j == 8) {
            return context.getResources().getString(R.string.hiad_appGallery);
        }
        if (z != null) {
            str = z.getName();
            if (z.getType() == 1) {
                boolean isEmpty = TextUtils.isEmpty(str);
                Resources resources = context.getResources();
                if (!isEmpty) {
                    return resources.getString(R.string.hiad_fast_app_spec, str);
                }
                String string2 = resources.getString(R.string.hiad_fast_app_spec, "");
                if (string2 == null) {
                    return null;
                }
                return string2.trim();
            }
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        AppInfo y = adContentData.y();
        if (y == null) {
            return null;
        }
        return (TextUtils.isEmpty(y.L()) || !h.Code(context, y.Code())) ? str : y.L();
    }

    public static String Code(Context context, int i) {
        int i2;
        String V2 = V(context, R.string.hiad_click_card_to_open);
        if (context == null) {
            return V2;
        }
        if (i == 7 || i == 8) {
            i2 = R.string.hiad_click_open_to;
        } else {
            if (i != 12) {
                return V2;
            }
            i2 = R.string.hiad_click_material_open;
        }
        return V(context, i2);
    }

    public static boolean V() {
        String Code2 = com.huawei.hms.ads.h.Code();
        return !TextUtils.isEmpty(Code2) && 30461200 <= Integer.parseInt(Code2);
    }

    public static String Code(Context context, AdContentData adContentData, int i) {
        if (context == null || adContentData == null) {
            return null;
        }
        String V2 = V(context, adContentData);
        if (TextUtils.isEmpty(V2)) {
            return null;
        }
        Resources resources = context.getResources();
        return i == 0 ? resources.getString(R.string.hiad_touch_jump_to, V2) : resources.getString(R.string.hiad_jump_to, V2);
    }

    public static String Code(AdContentData adContentData, Context context) {
        return (adContentData != null && adContentData.j() == 8) ? Code(context, adContentData.Z()) : "";
    }

    public static void Code(Context context, AdContentData adContentData) {
        if (adContentData == null) {
            return;
        }
        String bg = adContentData.bg();
        if (bc.Code(bg)) {
            return;
        }
        Map map = (Map) ad.V(bg, Map.class, new Class[0]);
        if (al.Code(map)) {
            return;
        }
        Code(context, (Map<String, String>) map);
    }

    public static void Code(Context context, String str) {
        if (bc.Code(str)) {
            return;
        }
        Map map = (Map) ad.V(str, Map.class, new Class[0]);
        if (al.Code(map)) {
            return;
        }
        Code(context, (Map<String, String>) map);
    }

    private static void Code(Context context, Map<String, String> map) {
        int Code2 = bc.Code(map.get(V), 0);
        if (ek.Code(context).Code() == 0 && Code2 == 1) {
            ek.Code(context).Code(1);
            fh.Code(Code, "updateStyleFcFlag: %s", Integer.valueOf(ek.Code(context).Code()));
        }
    }

    public static void Code(String str, Bundle bundle, IObjectWrapper iObjectWrapper, IPPSUiEngineCallback iPPSUiEngineCallback) {
        try {
            com.huawei.hms.ads.uiengine.d V2 = com.huawei.hms.ads.h.V();
            if (V2 != null) {
                V2.Code(str, bundle, iObjectWrapper, iPPSUiEngineCallback);
            }
        } catch (Throwable th) {
            fh.I(Code, "async invoke ui engine method %s, err: %s", str, th.getClass().getSimpleName());
        }
    }

    public static void Code(String str, IPPSUiEngineCallback iPPSUiEngineCallback) {
        if (bc.Code(str)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("queryH5Dsl", str);
        Code("queryH5Dsl", bundle, (IObjectWrapper) null, iPPSUiEngineCallback);
    }

    public static boolean Code() {
        String Code2 = com.huawei.hms.ads.h.Code();
        return !TextUtils.isEmpty(Code2) && 30482100 <= Integer.parseInt(Code2);
    }

    private static boolean Code(int i, String str) {
        com.huawei.hms.ads.uiengine.d V2 = com.huawei.hms.ads.h.V();
        if (V2 == null) {
            return false;
        }
        try {
            return V2.Code(str, i, (Bundle) null);
        } catch (Throwable th) {
            fh.V(Code, "check valid err: %s", th.getClass().getSimpleName());
            return false;
        }
    }

    public static boolean Code(Context context, DefaultTemplate defaultTemplate, String str, int i) {
        String str2;
        if (context == null) {
            return false;
        }
        String Code2 = com.huawei.hms.ads.h.Code();
        if (TextUtils.isEmpty(Code2) || I > Integer.parseInt(Code2)) {
            str2 = "uiengine not support";
        } else if (defaultTemplate == null || !defaultTemplate.I()) {
            str2 = "data is invalid";
        } else {
            if (Code(i, defaultTemplate.Code())) {
                if (defaultTemplate.V() == null) {
                    fh.V(Code, "isShowV2Tpt, no fcCtl");
                    return true;
                }
                Integer V2 = defaultTemplate.V();
                int intValue = V2.intValue();
                int I2 = ek.Code(context).I(str);
                fh.V(Code, "isShowV2Tpt, tptFcCtl = %s, showTimes = %s", V2, Integer.valueOf(I2));
                return intValue > I2;
            }
            str2 = "templateId is invalid";
        }
        fh.V(Code, str2);
        return false;
    }

    public static boolean Code(CtrlExt ctrlExt) {
        if (ctrlExt == null) {
            return false;
        }
        return "1".equals(ctrlExt.Code());
    }

    public static boolean Code(CtrlExt ctrlExt, Integer num) {
        return Code(ctrlExt) && Code(num);
    }

    public static boolean Code(Integer num) {
        if (num == null) {
            return false;
        }
        int intValue = num.intValue();
        if (intValue != 1 && intValue != 2 && intValue != 6) {
            switch (intValue) {
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public static boolean Code(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(db.I, str);
        bundle.putString(db.Code, str2);
        el elVar = new el(Code(da.V, bundle, (IObjectWrapper) null));
        boolean Code2 = elVar.Code(db.Z);
        String Code3 = elVar.Code(db.B, "");
        fh.V(Code, "update style result:%s", Boolean.valueOf(Code2));
        if (!Code2) {
            fh.Code(Code, "error msg:%s", Code3);
        }
        return Code2;
    }
}
