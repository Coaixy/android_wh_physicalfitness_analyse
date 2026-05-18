package com.byazt.pk;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 166, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends k {
    public final String dm;
    public final String lg;
    public st m;
    public String mi;
    public List<eb> re;

    @com.byazt.od.st(st = {0, 1, 166, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        public String ix;
        public String l;
        public String st;

        public st(String str, String str2, String str3) {
            this.st = str;
            this.ix = str2;
            this.l = str3;
        }
    }

    public mi(String str, String str2, String str3, String str4, int i, String str5) {
        super(str, str2, str3, str4, i);
        this.dm = a.Q0;
        this.lg = "effective_time";
        this.mi = str5;
        if (TextUtils.isEmpty(str2)) {
            this.m = new st("waterfall_show_freq", "waterfall_show_span", "waterfall_show_rule_id");
        } else {
            this.m = new st("freq", TtmlNode.TAG_SPAN, "rule_id");
        }
    }

    public String lg() {
        try {
            JSONArray jSONArray = new JSONArray(this.mi);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                jSONObject.put(a.Q0, 0);
                jSONObject.put("effective_time", re.st(jSONObject.getLong(this.m.ix)));
            }
            this.mi = jSONArray.toString();
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return this.mi;
    }

    public String m() {
        try {
            JSONArray jSONArray = new JSONArray();
            for (eb ebVar : v()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.m.st, ebVar.st());
                jSONObject.put(this.m.ix, ebVar.ix());
                jSONObject.put(this.m.l, ebVar.l());
                jSONObject.put(a.Q0, ebVar.eb());
                jSONObject.put("effective_time", ebVar.k());
                jSONArray.put(jSONObject);
            }
            this.mi = jSONArray.toString();
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return this.mi;
    }

    public void st(String str, int i) {
        for (eb ebVar : v()) {
            if (TextUtils.equals(ebVar.l(), str)) {
                ebVar.ix(i);
                return;
            }
        }
    }

    @Override // com.byazt.pk.k
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.st + "', showRulesVersion='" + this.l + "', timingMode=" + this.eb + "}IntervalFreqctlBean{freqctlRules=" + this.re + ", freqctlRulesJson='" + this.mi + "'}";
    }

    public synchronized List<eb> v() {
        mi m;
        List<eb> list = this.re;
        if (list != null && list.size() != 0) {
            return this.re;
        }
        this.re = new ArrayList();
        if (this.mi == null && (m = t.st().m(this.st)) != null) {
            this.mi = m.mi;
        }
        if (TextUtils.isEmpty(this.mi)) {
            return this.re;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.mi);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                eb ebVar = new eb();
                String string = jSONObject.getString(this.m.l);
                if (!TextUtils.isEmpty(string)) {
                    ebVar.st(jSONObject.optInt(this.m.st));
                    ebVar.st(jSONObject.optLong(this.m.ix));
                    ebVar.st(string);
                    if (jSONObject.has(a.Q0)) {
                        ebVar.ix(jSONObject.optInt(a.Q0));
                    }
                    if (jSONObject.has("effective_time")) {
                        ebVar.ix(jSONObject.optLong("effective_time"));
                    }
                    this.re.add(ebVar);
                }
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        if (this.re.size() > 0) {
            Collections.sort(this.re, new Comparator<eb>() { // from class: com.byazt.pk.mi.1
                @Override // java.util.Comparator
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public int compare(eb ebVar2, eb ebVar3) {
                    long ix = ebVar2.ix() - ebVar3.ix();
                    if (ix == 0) {
                        return 0;
                    }
                    return ix > 0 ? 1 : -1;
                }
            });
        }
        return this.re;
    }

    public void st(String str, long j) {
        for (eb ebVar : v()) {
            if (TextUtils.equals(ebVar.l(), str)) {
                ebVar.ix(j);
                return;
            }
        }
    }
}
