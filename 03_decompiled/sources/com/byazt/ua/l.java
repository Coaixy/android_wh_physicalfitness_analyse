package com.byazt.ua;

import android.app.Activity;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.ps.m;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.mvi.appeal.AppealActivity;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public l(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 1;
    }

    @Override // com.byazt.ps.ix
    public boolean re() {
        return (TextUtils.isEmpty(this.v) || TextUtils.isEmpty(this.sl)) ? false : true;
    }

    @Override // com.byazt.ua.st, com.byazt.ps.ix
    public ix.st st(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediationConstant.REWARD_NAME, this.v);
            jSONObject.put(MediationConstant.REWARD_AMOUNT, this.sl);
            jSONObject.put(AppealActivity.RESULT_INFO, this.st);
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
