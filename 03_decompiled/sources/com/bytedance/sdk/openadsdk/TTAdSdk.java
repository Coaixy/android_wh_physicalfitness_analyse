package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.byazt.hv.jf;
import com.byazt.ip.eb;
import com.byazt.ip.re;
import com.byazt.ip.st;
import com.byazt.nt.m;
import com.byazt.ux.l;
import com.bytedance.sdk.openadsdk.mediation.IMediationManager;
import com.bytedance.sdk.openadsdk.mediation.MediationManagerVisitor;
import com.hihonor.adsdk.base.c;
import java.util.Map;

@com.byazt.od.st(st = {0, 86, 87, 88, 659})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class TTAdSdk {
    public static final String BRANCH = "";
    public static final String BUILT_IN_PLUGIN_NAME = "com.byted.pangle";
    public static final String C_H = "7a58b85ec3";
    public static final int EXT_API_VERSION_CODE = 999;
    public static final boolean INCLUDE_LIVE = true;
    public static final boolean IS_BOOST = true;
    public static final boolean IS_P = false;
    public static final String LIVE_PLUGIN_PACKAGE_NAME = "com.byted.live.lite";
    public static final boolean ONLY_API = false;
    public static final boolean PC_BOOST_ABI = false;
    public static final String PLUGIN_ADAPTER_PACKAGE_NAME = "com.byted.mixed";
    public static final int SDK_VERSION_CODE = 7421;
    public static final String SDK_VERSION_NAME = "7.4.2.1";
    public static final String S_C = "main";
    private static volatile TTAdConfig st;

    public interface Callback extends InitCallback {
    }

    @Deprecated
    public interface InitCallback {
        void fail(int i, String str);

        void success();
    }

    @com.byazt.od.st(st = {0, 86, 87, 88, 2074})
    public static final class st {
        private static final com.byazt.ip.st st = new m();
    }

    public static TTAdManager getAdManager() {
        return st.st.ix();
    }

    public static View getEcMallBackUpView() {
        st.l ix = st.st.ix();
        if (ix == null) {
            return null;
        }
        return (View) ix.getExtra(View.class, null);
    }

    public static IMediationManager getMediationManager() {
        return MediationManagerVisitor.getInstance().getMediationManager();
    }

    public static boolean init(Context context, TTAdConfig tTAdConfig) {
        jf.st(context);
        st = tTAdConfig;
        st(context, st);
        return true;
    }

    @Deprecated
    public static boolean isInitSuccess() {
        return st.st.st();
    }

    public static boolean isOpenMediationMap() {
        TTAdManager adManager = getAdManager();
        if (adManager == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("extra_name", "use_mediation_map");
        Map map = (Map) adManager.getExtra(Map.class, bundle);
        if (map == null || !(map.get("use_mediation_map") instanceof Boolean)) {
            return false;
        }
        return ((Boolean) map.get("use_mediation_map")).booleanValue();
    }

    public static boolean isSdkReady() {
        return st.st.st();
    }

    private static void st(Context context, TTAdConfig tTAdConfig) {
        if (tTAdConfig != null && tTAdConfig.isDebug()) {
            re.st();
        }
        st(context, "Context is null, please check.");
        st(tTAdConfig, "TTAdConfig is null, please check.");
        TTAppContextHolder.setContext(context);
        updateConfigAuth(tTAdConfig);
    }

    public static void start(Callback callback) {
        st(st, "TTAdConfig is null, please exec TTAdSdk.init before TTAdSdk.start.");
        st.st.st(TTAppContextHolder.getContext(), st, callback);
    }

    public static void updateAdConfig(TTAdConfig tTAdConfig) {
        st.l ix;
        if (eb.st() || tTAdConfig == null || (ix = st.st.ix()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(tTAdConfig.getData())) {
            bundle.putString("extra_data", tTAdConfig.getData());
        }
        if (!TextUtils.isEmpty(tTAdConfig.getKeywords())) {
            bundle.putString(c.y.hnadsa, tTAdConfig.getKeywords());
        }
        if (!bundle.keySet().isEmpty()) {
            ix.getExtra(SparseArray.class, bundle);
        }
        IMediationManager mediationManager = getMediationManager();
        if (mediationManager != null) {
            if (tTAdConfig.getCustomController() != null) {
                mediationManager.updatePrivacyConfig(tTAdConfig.getCustomController());
            }
            Map<String, Object> initExtra = tTAdConfig.getInitExtra();
            if (initExtra == null || initExtra.isEmpty()) {
                return;
            }
            mediationManager.updateLocalExtra(tTAdConfig.getInitExtra());
        }
    }

    public static void updateConfigAuth(TTAdConfig tTAdConfig) {
        Map<String, Object> initExtra;
        if (eb.st() || tTAdConfig == null || (initExtra = tTAdConfig.getInitExtra()) == null) {
            return;
        }
        Object obj = initExtra.get(TTAdConstant.KEY_INIT_FOR_LIVE);
        if (obj instanceof Map) {
            l.st().st((Map<String, String>) obj);
        }
    }

    public static void updatePaid(boolean z) {
        st.l ix = st.st.ix();
        if (ix == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_paid", z);
        if (bundle.keySet().isEmpty()) {
            return;
        }
        ix.getExtra(SparseArray.class, bundle);
    }

    private static void st(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
