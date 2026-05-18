package com.byazt.ut;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.byazt.hd.ab;
import com.byazt.lr.l;
import com.byazt.mp.k;
import com.byazt.pvb.ek;
import com.byazt.rsb.ix;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 209, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ab.st {
    public int ax;
    public boolean c;
    public l dm;
    public int dw;
    public int e;
    public l eb;
    public int ek;
    public int g;
    public int gi;
    public int i;
    public ek ix;
    public int iy;
    public int jf;
    public l k;
    public l l;
    public l lg;
    public l m;
    public l mi;
    public boolean p;
    public boolean q;
    public boolean qj;
    public l re;
    public int sl;
    public int t;
    public l v;
    public boolean x;
    public final ab st = new ab(Looper.getMainLooper(), this);
    public int f = Integer.MIN_VALUE;

    public st(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("xCreative");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("xSetting");
            String optString = jSONObject.optString("dynamic_configs", "");
            if (optJSONObject != null) {
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("video");
                if (optJSONObject3 != null) {
                    this.t = optJSONObject3.optInt("video_duration");
                }
                int optInt = optJSONObject.optInt("reward_full_time_type", 0);
                int optInt2 = optJSONObject.optInt("reward_full_play_time", 0);
                if (optInt == 1) {
                    this.ax = optInt2;
                    this.q = true;
                }
            }
            if (optJSONObject2 != null) {
                if (optJSONObject2.optInt("ad_slot_type", 0) == 8) {
                    this.sl = optJSONObject2.optInt("iv_skip_time", 0);
                } else {
                    this.sl = optJSONObject2.optInt("rv_skip_time", 0);
                }
            }
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            try {
                if (new JSONObject(optString).optBoolean("is_show_video_duration", false)) {
                    this.q = false;
                }
            } catch (JSONException unused) {
            }
        }
    }

    private boolean k() {
        return (this.k == null && this.re == null && this.eb == null && this.dm == null && this.m == null) ? false : true;
    }

    private void l() {
        int i;
        int i2;
        int i3;
        l lVar;
        if (this.q) {
            i = this.ax;
            i2 = this.e;
        } else {
            i = this.t;
            i2 = this.ek;
        }
        ek ekVar = this.ix;
        if (ekVar != null && (lVar = this.l) != null) {
            ekVar.st(lVar, "videoProgress", Integer.valueOf(i2));
        }
        int i4 = i2 + this.iy;
        int max = Math.max(0, i - i4);
        boolean z = i4 >= this.sl || max == 0 || this.f <= 0;
        l lVar2 = this.k;
        if ((lVar2 instanceof com.byazt.mp.st) && this.f != Integer.MIN_VALUE) {
            lVar2.ix(0);
            ((com.byazt.mp.st) this.k).st(max, i4, this.f);
        }
        l lVar3 = this.re;
        if (lVar3 instanceof ix) {
            ((ix) lVar3).k(z);
        }
        l lVar4 = this.mi;
        if ((lVar4 instanceof k) && (i3 = this.f) != Integer.MIN_VALUE) {
            ((k) lVar4).st(max, i4, i3);
        }
        l lVar5 = this.eb;
        if (lVar5 instanceof com.byazt.mp.ix) {
            ((com.byazt.mp.ix) lVar5).st(i, i4, max, z);
        }
        l lVar6 = this.dm;
        if (lVar6 instanceof com.byazt.rsb.st) {
            ((com.byazt.rsb.st) lVar6).ix(this.g, this.jf);
        }
        l lVar7 = this.lg;
        if (lVar7 != null) {
            lVar7.ix(this.p ? 0 : 8);
        }
        l lVar8 = this.v;
        if (lVar8 != null) {
            lVar8.ix(this.c ? 0 : 8);
        }
        l lVar9 = this.m;
        if (lVar9 instanceof com.byazt.mp.l) {
            ((com.byazt.mp.l) lVar9).st(this.i, this.dw, this.gi, this.x, this.qj);
        }
    }

    public void ix() {
        this.st.removeCallbacksAndMessages(null);
    }

    public void st(ek ekVar, l lVar) {
        this.ix = ekVar;
        this.l = lVar;
        l eb = lVar.eb("RVCountdown");
        this.k = eb;
        if (eb == null) {
            this.k = this.l.eb("FVCountdown");
        }
        l eb2 = this.l.eb("RVSkip");
        this.re = eb2;
        if (eb2 == null) {
            this.re = this.l.eb("FVSkip");
        }
        this.eb = this.l.eb("CycleCountDownView");
        this.mi = this.l.eb("RewardClickCountdown");
        this.dm = this.l.eb("CycleSkip");
        this.m = this.l.eb("CsjRefreshTip");
        this.lg = this.l.k("CsjRefreshTipContainer");
        this.v = this.l.k("CsjRefreshTipCancel");
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (message.what != 100) {
            return;
        }
        this.st.sendEmptyMessageDelayed(100, 200L);
        l();
    }

    public void st() {
        if (k()) {
            this.st.sendEmptyMessage(100);
        }
    }

    public void st(int i, int i2, int i3, int i4) {
        this.ek = i;
        this.e = i2;
        this.iy = i3;
        this.f = i4;
    }

    public void st(int i, int i2) {
        this.g = i;
        this.jf = i2;
    }

    public void st(int i, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4) {
        this.i = i;
        this.dw = i2;
        this.gi = i3;
        this.p = z2;
        this.x = z3;
        this.c = z4;
        this.qj = z;
    }
}
