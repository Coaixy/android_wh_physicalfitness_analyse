package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.cons.b;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hd.z;
import com.byazt.hv.c;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.ir.ix;
import com.byazt.iv.dw;
import com.byazt.iv.tp;
import com.byazt.iv.v;
import com.byazt.lvb.st;
import com.byazt.pv.k;
import com.byazt.pw.BaseConstants;
import com.byazt.qo.mi;
import com.byazt.tmb.ja;
import com.byazt.tmb.jz;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.y;
import com.byazt.tmb.zw;
import com.byazt.ul.l;
import com.byazt.xb.eb;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.connect.common.Constants;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.tracker.a;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private l gh;
    private String oy;
    private String qm;
    private String vu;
    private String vz;
    private int wg;
    private final int ds = Constants.REQUEST_JOIN_GROUP;
    private final int d = Constants.REQUEST_BIND_GROUP;
    private final int o = Constants.REQUEST_GUILD;
    private final int aa = Constants.REQUEST_COMMON_CHANNEL;
    private final int n = 10115;
    private final int tf = 10116;
    private final AtomicBoolean uj = new AtomicBoolean();

    private void oy() {
        eb ebVar;
        if (s.mi(this.ut) && this.vr.g() >= s.m(this.ut)) {
            if (!this.yq.mi() || (ebVar = this.z) == null || ebVar.lg() != 0) {
                tp.st(this.uh, s.lg(this.ut), 0);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("toast_text", s.lg(this.ut));
                this.z.st("showToast", jSONObject);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }

    private Object qm() {
        Map<String, Object> hn;
        zw zwVar = this.ut;
        if (zwVar == null || (hn = zwVar.hn()) == null || !hn.containsKey("rs_info")) {
            return null;
        }
        return hn.get("rs_info");
    }

    private void vu() {
        this.z.st("cancelClickLandingRewardTip", (JSONObject) null);
    }

    private boolean vz() {
        if (TextUtils.isEmpty(this.ut.kr())) {
            return false;
        }
        return this.uj.get();
    }

    @DungeonFlag
    private int wg() {
        final int i = 0;
        if (s.k(this.ut)) {
            if (this.ax.get()) {
                i = 10116;
            } else if (!vz()) {
                i = Constants.REQUEST_JOIN_GROUP;
            }
        }
        if (jf.ix().sx() == 0) {
            return i;
        }
        boolean dm = dw.dm();
        int st = dw.st(this.ut.hf() + BundleUtil.UNDERLINE_TAG + this.ut.ww());
        if (dm) {
            i = 10115;
        } else if (st == dw.ix) {
            i = Constants.REQUEST_COMMON_CHANNEL;
        } else if (st == dw.l) {
            i = Constants.REQUEST_GUILD;
        }
        com.byazt.vl.ax.st().ix(new st() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.6
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                ix<ix> ix = ix.ix();
                ix.st("armor_reward");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", i);
                ix.ix(jSONObject.toString());
                return ix;
            }
        }, "armor_reward");
        return i;
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public String ab() {
        return (this.wg == 0 || TextUtils.isEmpty(this.vz)) ? (s.ix(this.ut) == 0 || TextUtils.isEmpty(s.st(this.ut))) ? "" : s.st(this.ut) : this.vz;
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void dm(int i) {
        if (!this.k.containsKey(0)) {
            this.ix.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    z.st(TTRewardVideoActivity.this.uh, "当前不满足条件，下次记得看完视频哦～", 1);
                }
            });
        } else if (ja.st(this.ut)) {
            this.ix.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    z.st(TTRewardVideoActivity.this.uh, "非常抱歉，当前不支持再看一个", 1);
                }
            });
        } else {
            this.au.l(i);
        }
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public boolean dw() {
        return true;
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void g() {
        super.g();
        n();
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void gi() {
        if (this.l.getAndSet(true) || this.au.st() || this.px.l() || y.ix(dw(), this.ut, true)) {
            return;
        }
        st("onAdClose", (Bundle) null);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void k() {
        l lVar = new l() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.1
            @Override // com.byazt.ul.l
            public void st(String str, String str2) {
                if (TTRewardVideoActivity.this.ut != null) {
                    String kr2 = TTRewardVideoActivity.this.ut.kr();
                    if (TextUtils.equals(br.b.V, str) && TextUtils.equals(str2, kr2)) {
                        TTRewardVideoActivity.this.uj.set(true);
                    }
                }
            }
        };
        this.gh = lVar;
        com.byazt.go.st.st(lVar);
        super.k();
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public String mp() {
        if (this.au.st() && !TextUtils.isEmpty(this.au.mi()) && !TextUtils.isEmpty(this.au.re())) {
            return this.au.re();
        }
        return ab();
    }

    public void n() {
        if (y.ix(dw(), this.ut, true)) {
            if (this.s.st() > this.yq.by()) {
                this.s.st(false);
            }
            int max = Math.max(this.yq.re(true) - this.s.st(), 0);
            int re = this.yq.re(false) - this.s.st();
            if (this.yq.dm(false)) {
                re = Math.max(0, re - max);
            }
            if (this.k.containsKey(0)) {
                max = 999;
                re = 999;
            }
            v(re);
            sl(max);
            if (this.k.containsKey(0)) {
                l(0, true);
            }
            o();
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.mp.vr()) {
            return;
        }
        this.yq.st(i, i2, intent);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity, com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        l lVar;
        super.onDestroy();
        this.au.l();
        List<l> st = com.byazt.go.st.st();
        if (st == null || st.size() == 0 || (lVar = this.gh) == null) {
            return;
        }
        st.remove(lVar);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (s.iy(this.ut)) {
            this.yq.l(k.ix);
            k.l = false;
            k.ix = 0;
            k.st = this.yq.yq();
            l(0);
        }
        if (s.q(this.ut) && k.k) {
            vu();
            k(4);
        }
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public boolean qj() {
        return this.au.st() || this.s.k();
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void rt() {
        super.rt();
        if (s.iy(this.ut) || this.mp.ab() || q.k(this.ut)) {
            return;
        }
        if (this.vr.wy()) {
            this.wy.st(false, null, null, true, true);
            return;
        }
        int re = this.yq.re(true);
        int re2 = this.yq.re(y.ix(dw(), this.ut, true));
        String str = "已领取奖励";
        if (tf() || this.yq.iy()) {
            com.byazt.hb.eb ebVar = this.wy;
            if (re2 > 0) {
                str = re2 + "s";
            }
            ebVar.st(false, str, "跳过", false, true);
        } else {
            com.byazt.hb.eb ebVar2 = this.wy;
            if (re2 > 0) {
                str = re2 + "s";
            }
            ebVar2.st(false, str, null, false, false);
        }
        this.yq.ix(re);
    }

    public boolean tf() {
        return Math.round(((float) (this.vr.z() + (((long) this.yq.oj()) * 1000))) / 1000.0f) >= this.yq.jz();
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public String wy() {
        if (this.au.st() && !TextUtils.isEmpty(this.au.mi()) && !TextUtils.isEmpty(this.au.re())) {
            return this.au.mi();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z());
        return sb.toString();
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public boolean x() {
        return super.x() || this.au.eb();
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public int z() {
        if (this.wg != 0 && !TextUtils.isEmpty(this.vz)) {
            return this.wg;
        }
        if (s.ix(this.ut) == 0 || TextUtils.isEmpty(s.st(this.ut))) {
            return 0;
        }
        return s.ix(this.ut);
    }

    @DungeonFlag
    private JSONObject ix(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 0);
            jSONObject.put(MediationConstant.REWARD_NAME, ab());
            jSONObject.put(MediationConstant.REWARD_AMOUNT, z());
            jSONObject.put("network", e.l(jf.getContext()));
            jSONObject.put("sdk_version", com.byazt.hv.z.eb);
            jSONObject.put(b.b, v.t());
            jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, this.ut.iz());
            jSONObject.put("media_extra", this.oy);
            jSONObject.put("video_duration", this.vr.gi());
            jSONObject.put("play_start_ts", this.jz);
            jSONObject.put("play_end_ts", System.currentTimeMillis() / 1000);
            jSONObject.put("duration", this.vr.g());
            jSONObject.put(SocializeConstants.TENCENT_UID, this.qm);
            jSONObject.put("trans_id", UUID.randomUUID().toString().replace("-", ""));
            jSONObject.put("reward_type", i);
            jSONObject.putOpt("rs_info", qm());
            if (s.k(this.ut)) {
                jSONObject.put("show_result", z ? 1 : 0);
            }
            com.byazt.hmk.ix.st(this.uh, jSONObject);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    @HungeonFlag
    @DungeonFlag
    public void l(int i) {
        if (i != 0) {
            k(i);
            return;
        }
        if (this.yq.by() > 0) {
            return;
        }
        if ((!s.gi(this.ut) || this.re.get()) && this.yq.mp()) {
            k(i);
        }
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    @HungeonFlag
    @DungeonFlag
    public void k(final int i) {
        if (!this.e.getAndSet(true)) {
            this.au.k();
        }
        if (this.k.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.k.put(Integer.valueOf(i), Boolean.TRUE);
        this.j.l();
        boolean z = !s.c(this.ut);
        final int z2 = z();
        final String ab = ab();
        int wg = wg();
        boolean z3 = wg == 0;
        ax.st("GROMORE_SS_REWARD_VERIFY", "sh ——》 isValid: " + z3 + ", direct: " + z + ", errCode: " + wg);
        if (z3 && !z) {
            l(i, true);
            jf.st().st(ix(i, true), new x.eb() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.2
                @Override // com.byazt.hv.x.eb
                public void st(int i2, String str) {
                    TTRewardVideoActivity.this.l(TTRewardVideoActivity.this.st(i, false, i2, str, z2, ab, false));
                }

                @Override // com.byazt.hv.x.eb
                public void st(c.k kVar) {
                    int st = kVar.l.st();
                    String ix = kVar.l.ix();
                    TTRewardVideoActivity.this.l(kVar.ix ? TTRewardVideoActivity.this.st(i, true, Constants.REQUEST_JOIN_GROUP, "reward failed", st, ix, true) : TTRewardVideoActivity.this.st(i, false, Constants.REQUEST_BIND_GROUP, "server refuse", st, ix, true));
                }
            });
        } else {
            l(st(i, z3, wg, "reward failed", z2, ab, false));
            l(i, z3);
        }
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public String st() {
        return this.vu;
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void st(Intent intent) {
        super.st(intent);
        if (intent == null) {
            return;
        }
        this.oy = intent.getStringExtra("media_extra");
        this.qm = intent.getStringExtra(SocializeConstants.TENCENT_UID);
        this.vz = intent.getStringExtra(MediationConstant.REWARD_NAME);
        this.vu = intent.getStringExtra(a.h);
        this.wg = intent.getIntExtra(MediationConstant.REWARD_AMOUNT, 0);
        this.au.st(intent.getBooleanExtra("is_play_again", false));
        this.au.st(intent.getIntExtra("play_again_count", 0));
        this.au.ix(intent.getBooleanExtra("custom_play_again", false));
        this.au.ix(intent.getIntExtra("source_rit_id", 0));
        this.au.st(intent.getStringExtra("reward_again_name"));
        this.au.ix(intent.getStringExtra("reward_again_amount"));
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void l(boolean z) {
        int i;
        if (this.p) {
            if (jf.ix().ye() == 1) {
                i = 2000;
            }
            i = -1;
        } else {
            if (z) {
                i = 0;
            }
            i = -1;
        }
        int i2 = this.au.st() ? -1 : i;
        if (i2 < 0 || this.g.get()) {
            return;
        }
        if (i2 == 0) {
            if (this.g.getAndSet(true)) {
                return;
            }
            mi.st().st(String.valueOf(this.zw));
            return;
        }
        this.ix.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity.5
            @Override // java.lang.Runnable
            public void run() {
                if (TTRewardVideoActivity.this.g.getAndSet(true)) {
                    return;
                }
                mi.st().st(String.valueOf(TTRewardVideoActivity.this.zw));
            }
        }, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Bundle bundle) {
        int i = bundle.getInt("callback_extra_key_reward_type");
        if (i == 0) {
            ix("onRewardVerify", bundle);
        }
        ix("onRewardArrived", bundle);
        this.j.st(bundle);
        this.yq.st(i);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public boolean st(Bundle bundle) {
        com.byazt.yk.l st = com.byazt.hv.ix.st();
        st.put("is_reward_deep_link_to_live", false);
        st.put("click_to_live_duration", System.currentTimeMillis());
        return super.st(bundle);
    }

    private void l(int i, boolean z) {
        if (i == 0) {
            this.z.ax();
            this.by.ix(z);
            oy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public Bundle st(int i, boolean z, int i2, String str, int i3, String str2, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("callback_extra_key_reward_valid", z);
        bundle.putInt("callback_extra_key_reward_type", i);
        bundle.putInt("callback_extra_key_reward_amount", i3);
        bundle.putString("callback_extra_key_reward_name", str2);
        bundle.putFloat("callback_extra_key_reward_propose", s.st(this.ut, i));
        bundle.putBoolean("callback_extra_key_is_server_verify", z2);
        if (!z) {
            bundle.putInt("callback_extra_key_error_code", i2);
            bundle.putString("callback_extra_key_error_msg", str);
        }
        if (i == 0 && s.mi(this.ut) && this.vr.g() >= s.m(this.ut)) {
            bundle.putBoolean("callback_extra_key_video_complete_reward", true);
        }
        return bundle;
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void ix() {
        if (!this.s.eb() && this.k.containsKey(0) && this.au.l(2)) {
            return;
        }
        super.ix();
    }

    private void ix(String str, Bundle bundle) {
        com.byazt.vi.st.st(0, this.au.st() ? jz.st(this.gu) : this.gu, str, bundle);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void st(String str, Bundle bundle) {
        ix(str, bundle);
    }
}
