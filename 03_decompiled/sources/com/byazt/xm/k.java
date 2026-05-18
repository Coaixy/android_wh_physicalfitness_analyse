package com.byazt.xm;

import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 204, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static Bundle st(com.byazt.ucq.st stVar) {
        Bundle bundle = new Bundle();
        if (stVar == null) {
            return bundle;
        }
        float ix = stVar.ix();
        String l = stVar.l();
        Map<String, Object> k = stVar.k();
        if (k == null) {
            k = new HashMap<>();
        }
        Object obj = k.get(MediationConstant.KEY_EXTRA_INFO);
        if (obj instanceof Bundle) {
            Bundle bundle2 = (Bundle) obj;
            bundle2.putFloat(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT, ix);
            bundle2.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME, l);
            return bundle2;
        }
        bundle.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME, l);
        bundle.putFloat(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT, ix);
        Object obj2 = k.get(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY);
        if (obj2 instanceof Boolean) {
            bundle.putBoolean(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, ((Boolean) obj2).booleanValue());
        }
        Object obj3 = k.get("transId");
        if (obj3 instanceof String) {
            bundle.putString("transId", (String) obj3);
        }
        Object obj4 = k.get("reason");
        if (obj4 instanceof Integer) {
            bundle.putInt("reason", ((Integer) obj4).intValue());
        }
        Object obj5 = k.get("gromoreExtra");
        if (obj5 instanceof String) {
            bundle.putString("gromoreExtra", (String) obj5);
        }
        Object obj6 = k.get("errorCode");
        if (obj6 instanceof Integer) {
            bundle.putInt("errorCode", ((Integer) obj6).intValue());
        }
        Object obj7 = k.get(MediationConstant.KEY_ERROR_MSG);
        if (obj7 instanceof String) {
            bundle.putString(MediationConstant.KEY_ERROR_MSG, (String) obj7);
        }
        Object obj8 = k.get(MediationConstant.KEY_ADN_NAME);
        if (!(obj8 instanceof String)) {
            return bundle;
        }
        bundle.putString(MediationConstant.KEY_ADN_NAME, (String) obj8);
        return bundle;
    }
}
