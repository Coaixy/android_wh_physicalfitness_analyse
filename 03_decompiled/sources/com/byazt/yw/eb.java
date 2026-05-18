package com.byazt.yw;

import android.text.TextUtils;
import com.byazt.gk.lg;
import com.byazt.oeb.m;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.igexin.push.config.c;
import com.kuaishou.weapon.p0.t;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.onetrack.util.ac;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1598, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends ix {
    public boolean eb;
    public static final long[] ix = {920000};
    public static final long[] l = {920000};
    public static final long[] k = {10000, 10000, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, 60000, 6000, c.g, c.g, 540000, 540000};

    public eb(k kVar) {
        super(kVar);
        this.eb = true;
    }

    @Override // com.byazt.yw.ix
    public long[] ix() {
        int sl = this.st.k().sl();
        if (sl == 0) {
            return k;
        }
        if (sl == 1) {
            return l;
        }
        if (sl == 2) {
            return ix;
        }
        m.ix((Throwable) null);
        return l;
    }

    @Override // com.byazt.yw.ix
    public String k() {
        return t.k;
    }

    @Override // com.byazt.yw.ix
    public boolean l() throws JSONException {
        JSONObject st;
        JSONObject jSONObject = new JSONObject();
        lg k2 = this.st.k();
        JSONObject st2 = k2.st();
        if (st2 != null) {
            jSONObject.put("magic_tag", "ss_app_log");
            synchronized (k2) {
                st = com.byazt.oeb.t.st(st2);
            }
            jSONObject.put("header", st);
            jSONObject.put("_gen_time", System.currentTimeMillis());
            if (!TextUtils.isEmpty(st.optString("device_id")) && com.byazt.oeb.t.k() && this.eb) {
                this.eb = false;
                return false;
            }
            JSONObject st3 = this.st.k().st();
            JSONObject st4 = com.byazt.co.st.st(com.byazt.co.ix.st(this.st.getContext(), st3, this.st.mi().st(), true, com.byazt.un.st.k()), jSONObject);
            if (st4 != null) {
                String optString = st4.optString("device_id", "");
                boolean st5 = this.st.k().st(st4, optString, st4.optString("install_id", ""), st4.optString("ssid", ""));
                com.byazt.ae.st.ix("__kite", "start:" + com.byazt.oeb.t.re());
                try {
                    if (com.byazt.oeb.t.re()) {
                        new com.byazt.dbo.ix(this.st.getContext()).st(st3, optString);
                    }
                } catch (Throwable th) {
                    com.byazt.ae.st.st("__kite", "error:" + com.byazt.oeb.t.re(), th);
                }
                return st5;
            }
        } else {
            m.ix((Throwable) null);
        }
        return false;
    }

    @Override // com.byazt.yw.ix
    public long st() {
        return this.st.k().t() + (this.st.re().l() ? 21600000 : ac.c);
    }
}
