package com.byazt.zc;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.x;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public final zw ix;
    public volatile boolean st = false;
    public String l = x.dh;
    public long k = 0;
    public long eb = 0;
    public long re = 0;
    public long mi = 0;
    public long dm = 0;
    public long lg = 0;
    public AtomicInteger m = new AtomicInteger(0);
    public boolean v = false;
    public AtomicBoolean sl = new AtomicBoolean(false);

    public mi(zw zwVar) {
        this.ix = zwVar;
    }

    public void k() {
        if (this.sl.get() || !this.st) {
            return;
        }
        k.st(this.ix, this.l, "load", new com.byazt.ao.st() { // from class: com.byazt.zc.mi.1
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(a.S0, "ugen");
                if (mi.this.ix != null && com.byazt.gx.m.dm(mi.this.ix)) {
                    jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(mi.this.ix.i()));
                }
                com.byazt.agh.st.st(jSONObject2, mi.this.ix);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
                jSONObject.put("duration", Math.min(System.currentTimeMillis() - mi.this.lg, 600000L));
            }
        });
    }

    public void l() {
        this.re = System.currentTimeMillis();
        this.k = System.currentTimeMillis();
    }

    public void ix() {
        if (this.st) {
            return;
        }
        this.mi = System.currentTimeMillis();
        this.lg = System.currentTimeMillis();
        this.st = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(a.S0, "ugen");
            zw zwVar = this.ix;
            if (zwVar != null && com.byazt.gx.m.dm(zwVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.ix.i()));
            }
        } catch (Exception unused) {
        }
        st("load_start", jSONObject);
    }

    public mi st(boolean z) {
        this.v = z;
        return this;
    }

    public void st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(a.S0, "ugen");
            zw zwVar = this.ix;
            if (zwVar != null && com.byazt.gx.m.dm(zwVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.ix.i()));
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        st("open_url_h5", jSONObject);
    }

    public void st(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(a.S0, "ugen");
            zw zwVar = this.ix;
            if (zwVar != null && com.byazt.gx.m.dm(zwVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.ix.i()));
            }
            jSONObject.putOpt("code", Integer.valueOf(i));
            jSONObject.putOpt("msg", str);
        } catch (JSONException e) {
            ax.st(e);
        }
        st("load_fail", jSONObject);
    }

    public void st(long j) {
        if (this.sl.get()) {
            return;
        }
        this.sl.set(true);
        this.dm = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        long j2 = this.dm - this.mi;
        try {
            jSONObject.putOpt(a.S0, "ugen");
            jSONObject.put("net_work_duration", j);
            zw zwVar = this.ix;
            if (zwVar != null && com.byazt.gx.m.dm(zwVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.ix.i()));
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        st("load_finish", jSONObject, Math.min(j2, 600000L));
    }

    public void st(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        this.eb = currentTimeMillis;
        long max = currentTimeMillis - Math.max(this.k, this.re);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_status", 2);
            jSONObject.put("max_scroll_percent", this.m.get());
            jSONObject.put("is_slide", i);
            jSONObject.putOpt(a.S0, "ugen");
            zw zwVar = this.ix;
            if (zwVar != null && com.byazt.gx.m.dm(zwVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.ix.i()));
            }
        } catch (JSONException e) {
            ax.st(e);
        }
        st("stay_page", jSONObject, Math.min(max, 600000L));
    }

    private void st(String str, JSONObject jSONObject) {
        st(str, jSONObject, -1L);
    }

    private void st(String str, JSONObject jSONObject, long j) {
        JSONObject jSONObject2;
        if (!this.v || this.ix == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject3 = null;
        if (jSONObject != null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (JSONException e) {
                e = e;
            }
            try {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                if (j > 0) {
                    jSONObject2.put("duration", j);
                }
                jSONObject3 = jSONObject2;
            } catch (JSONException e2) {
                e = e2;
                jSONObject3 = jSONObject2;
                ax.st(e);
                k.l(this.ix, this.l, str, jSONObject3);
            }
        }
        k.l(this.ix, this.l, str, jSONObject3);
    }
}
