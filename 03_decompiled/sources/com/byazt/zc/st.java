package com.byazt.zc;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.pw.BaseConstants;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.x;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.st.ix {
    public static final AtomicLong l = new AtomicLong(0);
    public AtomicBoolean ax = new AtomicBoolean(false);
    public String dm;
    public String eb;
    public final JSONObject ix;
    public JSONObject k;
    public String lg;
    public com.byazt.ao.st m;
    public String mi;
    public String re;
    public long sl;
    public final String st;
    public long t;
    public String v;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 230})
    /* renamed from: com.byazt.zc.st$st, reason: collision with other inner class name */
    public static final class C0327st {
        public String dm;
        public String eb;
        public String ix;
        public String k;
        public String l;
        public JSONObject lg;
        public com.byazt.ao.ix m;
        public String mi;
        public String re;
        public String st;
        public com.byazt.ao.st v;

        public C0327st eb(String str) {
            this.re = str;
            return this;
        }

        public C0327st ix(String str) {
            this.l = str;
            return this;
        }

        public C0327st k(String str) {
            this.eb = str;
            return this;
        }

        public C0327st l(String str) {
            this.k = str;
            return this;
        }

        public C0327st mi(String str) {
            this.dm = str;
            return this;
        }

        public C0327st re(String str) {
            this.mi = str;
            return this;
        }

        public C0327st st(String str) {
            this.ix = str;
            return this;
        }

        public C0327st st(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.lg = jSONObject;
            return this;
        }

        public void st(com.byazt.ao.st stVar) {
            if (com.byazt.vl.eb.st(this.l, 1.0d)) {
                if (this.eb != null) {
                    com.byazt.ox.l.eb().st(this.l, this.re, this.dm, (JSONObject) null, this.eb);
                }
                this.v = stVar;
                st stVar2 = new st(this);
                try {
                    com.byazt.ao.ix ixVar = this.m;
                    if (ixVar != null) {
                        ixVar.st(stVar2.ix);
                    } else {
                        new com.byazt.ao.l().st(stVar2.ix);
                    }
                } catch (Throwable th) {
                    ax.ix("AdEvent", th);
                }
                com.byazt.vl.ix.st(stVar2, this.l);
            }
        }
    }

    public st(C0327st c0327st) {
        this.k = new JSONObject();
        this.st = TextUtils.isEmpty(c0327st.st) ? UUID.randomUUID().toString() : c0327st.st;
        this.m = c0327st.v;
        this.v = c0327st.eb;
        this.eb = c0327st.ix;
        this.re = c0327st.l;
        if (TextUtils.isEmpty(c0327st.k)) {
            this.mi = "app_union";
        } else {
            this.mi = c0327st.k;
        }
        this.dm = c0327st.re;
        this.lg = c0327st.mi;
        this.k = c0327st.lg = c0327st.lg != null ? c0327st.lg : new JSONObject();
        this.t = System.currentTimeMillis();
        this.ix = new JSONObject();
        try {
            mi();
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private void dm() throws JSONException {
        this.ix.putOpt("tag", this.eb);
        this.ix.putOpt("label", this.re);
        this.ix.putOpt(x.cy, this.mi);
        if (!TextUtils.isEmpty(this.dm)) {
            try {
                this.ix.putOpt("value", Long.valueOf(Long.parseLong(this.dm)));
            } catch (NumberFormatException unused) {
                this.ix.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.lg)) {
            this.ix.putOpt("ext_value", this.lg);
        }
        if (!TextUtils.isEmpty(this.v)) {
            this.ix.putOpt("log_extra", this.v);
        }
        if (!TextUtils.equals(this.re, "pangle_live_sdk_monitor")) {
            this.ix.putOpt(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
        }
        this.ix.putOpt("nt", Integer.valueOf(e.l(jf.getContext())));
        this.ix.putOpt("tob_ab_sdk_version", com.byazt.hv.dm.iy().gu());
        Iterator<String> keys = this.k.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.ix.putOpt(next, this.k.opt(next));
        }
    }

    private void mi() {
        this.sl = l.incrementAndGet();
    }

    public JSONObject eb() {
        if (this.ax.get()) {
            return this.ix;
        }
        try {
            dm();
            com.byazt.ao.st stVar = this.m;
            if (stVar != null) {
                stVar.st(this.ix);
            }
            st(this.ix);
            this.ax.set(true);
        } catch (Throwable th) {
            ax.ix("AdEvent", th);
        }
        return this.ix;
    }

    @Override // com.byazt.st.ix
    public long ix() {
        return this.sl;
    }

    public String k() {
        return this.st;
    }

    public String l() {
        if (!TextUtils.isEmpty(this.re)) {
            return this.re;
        }
        JSONObject jSONObject = this.ix;
        return jSONObject != null ? jSONObject.optString("label") : "";
    }

    public boolean re() {
        JSONObject jSONObject = this.ix;
        if (jSONObject == null) {
            return false;
        }
        String optString = jSONObject.optString("label");
        if (!TextUtils.isEmpty(optString)) {
            return l.st.contains(optString);
        }
        if (TextUtils.isEmpty(this.re)) {
            return false;
        }
        return l.st.contains(this.re);
    }

    @Override // com.byazt.st.ix
    public long st() {
        return this.t;
    }

    @Override // com.byazt.st.ix
    public JSONObject st(String str) {
        JSONObject jSONObject;
        JSONObject eb = eb();
        try {
            String optString = eb.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
            if (TextUtils.isEmpty(optString)) {
                jSONObject = new JSONObject();
                if (jf.ix().z() && !TextUtils.isEmpty(str)) {
                    jSONObject.put("will_save_labels", str);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject(optString);
                if (jf.ix().z() && TextUtils.isEmpty(jSONObject2.optString("will_save_labels")) && !TextUtils.isEmpty(str)) {
                    jSONObject2.put("will_save_labels", str);
                }
                jSONObject = jSONObject2;
            }
            String mi = com.byazt.qd.ix.st().mi();
            if (mi != null) {
                jSONObject.putOpt("live_plugin_version", mi.replaceAll("\\.", ""));
            }
            if (com.byazt.hv.dm.iy().mi()) {
                jSONObject.putOpt("first_of_two", 1);
            }
            eb.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
        } catch (Exception e) {
            ax.st(e);
        }
        return eb;
    }

    private void st(JSONObject jSONObject) {
        String str;
        try {
            if (this.sl != 0) {
                String optString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                if (!TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject2 = new JSONObject(optString);
                    if (jSONObject2.optInt("sdk_event_index") == 0) {
                        str = BaseConstants.EVENT_LABEL_AD_EXTRA_DATA;
                        jSONObject2.put("sdk_event_index", this.sl);
                    } else {
                        str = BaseConstants.EVENT_LABEL_AD_EXTRA_DATA;
                    }
                    if (jSONObject2.optInt("sdk_event_self_count") == 0) {
                        jSONObject2.put("sdk_event_self_count", com.byazt.bw.st.st(this.re));
                    }
                    jSONObject2.put("create_ts", System.currentTimeMillis());
                    jSONObject2.put("csj_type", com.byazt.hv.dm.iy().uh() ? 1 : 0);
                    jSONObject2.put("sdk_boost_type", com.byazt.kb.st.k());
                    jSONObject2.put("device_score", Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value")));
                    jSONObject2.put("sdk_session_id", com.byazt.vl.ix.st);
                    if (!TextUtils.isEmpty(uh.lg)) {
                        jSONObject2.put("wrong_stats_url", uh.lg);
                    }
                    if (!TextUtils.isEmpty(uh.m)) {
                        jSONObject2.put("wrong_applog_url", uh.m);
                    }
                    com.byazt.khm.st.st().st(jSONObject2);
                    jSONObject.put(str, jSONObject2.toString());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sdk_event_index", this.sl);
                jSONObject3.put("sdk_event_self_count", com.byazt.bw.st.st(this.re));
                jSONObject3.put("sdk_session_id", com.byazt.vl.ix.st);
                jSONObject3.put("csj_type", com.byazt.hv.dm.iy().uh() ? 1 : 0);
                jSONObject3.put("sdk_boost_type", com.byazt.kb.st.k());
                jSONObject3.put("device_score", Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value")));
                jSONObject3.put("create_ts", System.currentTimeMillis());
                if (!TextUtils.isEmpty(uh.lg)) {
                    jSONObject3.put("wrong_stats_url", uh.lg);
                }
                if (!TextUtils.isEmpty(uh.m)) {
                    jSONObject3.put("wrong_applog_url", uh.m);
                }
                com.byazt.khm.st.st().st(jSONObject3);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3.toString());
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
