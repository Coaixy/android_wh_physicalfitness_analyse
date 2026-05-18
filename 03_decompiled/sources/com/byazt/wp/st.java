package com.byazt.wp;

import com.byazt.cm.ix;
import com.byazt.ys.qj;
import com.huawei.hms.framework.common.BundleUtil;

@com.byazt.od.st(st = {0, 1, 2224, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static qj eb() {
        return qj.st("tt_sdk_gm_data_" + com.byazt.cm.st.v().sl(), ix.getContext());
    }

    public static qj ix() {
        return qj.st("tt_sdk_app_common_settings_" + com.byazt.cm.st.v().sl(), ix.getContext());
    }

    public static qj k() {
        return qj.st("tt_sdk_adn_init_settings_" + com.byazt.cm.st.v().sl(), ix.getContext());
    }

    public static qj l() {
        return qj.st("tt_sdk_mediation_mp_settings", ix.getContext());
    }

    public static qj re() {
        return qj.st("sp_gm_sdk_init_" + com.byazt.cm.st.v().sl(), ix.getContext());
    }

    public static qj st() {
        return qj.st("tt_sdk_new_settings_" + com.byazt.cm.st.v().sl(), ix.getContext());
    }

    public static qj st(int i) {
        return qj.st("tt_sdk_rit_settings_" + com.byazt.cm.st.v().sl() + BundleUtil.UNDERLINE_TAG + com.byazt.esl.st.ix(i), ix.getContext());
    }
}
