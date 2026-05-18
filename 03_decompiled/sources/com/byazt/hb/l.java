package com.byazt.hb;

import android.os.Bundle;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.g;
import com.byazt.tmb.lg;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.byazt.zc.st;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.openalliance.ad.constant.dd;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1490, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l {
    public View eb;
    public zw ix;
    public boolean k = false;
    public String l;
    public com.byazt.zc.eb re;
    public final TTBaseVideoActivity st;

    @com.byazt.od.st(st = {0, 1, 1490, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st implements com.byazt.ao.st {
        public final long ix;
        public final JSONObject l;
        public final int st;

        public st(int i, long j, JSONObject jSONObject) {
            this.st = i;
            this.ix = j;
            this.l = jSONObject;
        }

        @Override // com.byazt.ao.st
        public void st(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = this.l;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("group_pos", this.st);
            jSONObject2.put("duration", this.ix);
            jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
        }
    }

    public l(TTBaseVideoActivity tTBaseVideoActivity) {
        this.st = tTBaseVideoActivity;
    }

    private boolean re() {
        zw zwVar = this.ix;
        return zwVar == null || g.sl(zwVar) != 1;
    }

    public com.byazt.zc.eb eb() {
        if (this.re == null) {
            this.re = new com.byazt.zc.eb(this.ix, this.l);
        }
        return this.re;
    }

    public void ix() {
        final JSONObject st2 = st(new JSONObject());
        com.byazt.zc.k.st(this.ix, this.l, "skip_endcard", new com.byazt.ao.st() { // from class: com.byazt.hb.l.2
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                com.byazt.agh.st.st(st2, l.this.ix);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, st2);
            }
        });
    }

    @DungeonFlag
    public JSONObject k() {
        try {
            long ax = this.st.a().ax();
            int ek = this.st.a().ek();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", ax);
                jSONObject.put("percent", ek);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void l() {
        final JSONObject st2 = st(new JSONObject());
        com.byazt.zc.k.st(this.ix, this.l, "reward_arrived_begin", new com.byazt.ao.st() { // from class: com.byazt.hb.l.3
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                com.byazt.agh.st.st(st2, l.this.ix);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, st2);
            }
        });
    }

    public void st(zw zwVar, String str, View view) {
        if (this.k) {
            return;
        }
        this.k = true;
        this.ix = zwVar;
        this.l = str;
        this.eb = view;
    }

    @DungeonFlag
    private void ix(View view, m mVar) {
        if (view == null) {
            return;
        }
        if (view.getId() == 2114387609) {
            st("click_play_star_level", (JSONObject) null);
        } else if (view.getId() == 2114387630) {
            st("click_play_star_nums", (JSONObject) null);
        } else if (view.getId() == 2114387875) {
            st("click_play_source", (JSONObject) null);
        } else if (view.getId() == 2114387793) {
            st("click_play_logo", (JSONObject) null);
        } else if (view.getId() != 2114387649 && view.getId() != 2114387925 && view.getId() != 2114387964) {
            if (view.getId() == 2114387642) {
                st("click_video", k());
            } else if (view.getId() == 2114387864) {
                st("fallback_endcard_click", k());
            }
        } else {
            st("click_start_play_bar", k());
        }
        l(view, mVar);
    }

    @DungeonFlag
    private void l(View view, m mVar) {
        if (re() || this.ix == null || view == null) {
            return;
        }
        if (view.getId() == 2114387609 || view.getId() == 2114387630 || view.getId() == 2114387875 || view.getId() == 2114387793 || view.getId() == 2114387649 || view.getId() == 2114387925 || view.getId() == 2114387964 || view.getId() == 2114387830 || view.getId() == 2114387642 || view.getId() == 2114387864) {
            int dm = tp.dm(jf.getContext());
            com.byazt.zc.k.st("click_other", this.ix, new lg.st().re(mVar.iy()).eb(mVar.f()).k(mVar.q()).l(mVar.g()).ix(System.currentTimeMillis()).st(0L).ix(tp.st(this.eb)).st(tp.st((View) null)).l(tp.l(this.eb)).k(tp.l((View) null)).l(mVar.eb()).k(mVar.re()).eb(mVar.mi()).st(mVar.t()).ix(dm.iy().l() ? 1 : 2).st(dm).st(tp.re(jf.getContext())).ix(tp.mi(jf.getContext())).st(), this.l, true, this.st.zw(), -1, false, mVar.st());
        }
    }

    public JSONObject st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (this.st.an() != null) {
                jSONObject.put("reward_full_scene_type", this.st.an().ab());
                this.st.an().st(jSONObject);
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return jSONObject;
    }

    public void st(Map<String, Object> map) {
        if (map == null || this.st.an() == null) {
            return;
        }
        map.put("reward_full_scene_type", Integer.valueOf(this.st.an().ab()));
        this.st.an().st(map);
    }

    public void st() {
        final JSONObject st2 = st(new JSONObject());
        com.byazt.zc.k.st(this.ix, this.l, dd.F, new com.byazt.ao.st() { // from class: com.byazt.hb.l.1
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                com.byazt.agh.st.st(st2, l.this.ix);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, st2);
            }
        });
    }

    public void st(Bundle bundle) {
        int i = bundle.getInt("callback_extra_key_reward_type");
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i2 = bundle.getInt("callback_extra_key_error_code");
        String string = bundle.getString("callback_extra_key_error_msg");
        boolean z2 = bundle.getBoolean("callback_extra_key_is_server_verify");
        String str = z ? "reward_arrived_success" : "reward_arrived_failed";
        final JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("isRewardVerify", z);
            jSONObject2.put("isServerCallback", z2);
            jSONObject2.put(MediationConstant.KEY_REWARD_TYPE, i);
            jSONObject2.put("errorCode", i2);
            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, string);
            jSONObject.put("reward_data_bundle", jSONObject2);
        } catch (Exception e) {
            ax.k("RewardFullEventManager", e.getMessage());
        }
        com.byazt.zc.k.st(this.ix, this.l, str, new com.byazt.ao.st() { // from class: com.byazt.hb.l.4
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject3) throws JSONException {
                com.byazt.agh.st.st(jSONObject, l.this.ix);
                jSONObject3.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, l.this.st(jSONObject));
            }
        });
    }

    public void st(String str, int i, String str2) {
        final JSONObject st2 = st(new JSONObject());
        try {
            st2.put("dialog_type", i);
            st2.put("template_url", str2);
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.zc.k.st(this.ix, this.l, str, new com.byazt.ao.st() { // from class: com.byazt.hb.l.5
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                com.byazt.agh.st.st(st2, l.this.ix);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, l.this.st(st2));
            }
        });
    }

    public void st(boolean z, int i, long j) {
        new st.C0327st().eb(this.ix.yj()).st(this.l).ix(z ? "scroll_up" : "scroll_down").k(this.ix.oe()).st(new st(i, j, st(new JSONObject())));
    }

    public void st(View view, m mVar) {
        try {
            ix(view, mVar);
        } catch (Exception e) {
            ax.k("RewardFullEventManager", "onClickReport error :" + e.getMessage());
        }
    }

    public void st(String str, JSONObject jSONObject) {
        zw zwVar = this.ix;
        String str2 = this.l;
        if (!this.st.dw()) {
            jSONObject = null;
        }
        com.byazt.zc.k.st(zwVar, str2, str, jSONObject);
    }
}
