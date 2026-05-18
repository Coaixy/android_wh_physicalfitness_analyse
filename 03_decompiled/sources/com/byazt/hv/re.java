package com.byazt.hv;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.nt.PluginConstants;
import com.byazt.un.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public String ix;
    public AtomicBoolean l;
    public volatile String st;

    @com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static final class st {
        public static final re st = new re();
    }

    private void dm() {
        final boolean dm = dm.iy().dm();
        boolean lg = dm.iy().lg();
        com.byazt.un.st.st(dm && !lg);
        final boolean v = dm.iy().v();
        com.byazt.un.st.st(new com.byazt.un.eb() { // from class: com.byazt.hv.re.2
            @Override // com.byazt.un.eb
            public void st(eb.st stVar) {
                if (stVar != null) {
                    com.byazt.iv.c.st(stVar.st);
                }
                if (v || !dm || re.this.l.get()) {
                    return;
                }
                re.this.st(new com.byazt.hmk.k(stVar));
            }
        });
        if (lg) {
            com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.hv.re.3
                @Override // java.lang.Runnable
                public void run() {
                    re.this.st(new com.byazt.hmk.k(com.byazt.iv.c.l(com.byazt.iv.v.l(false))));
                }
            });
        } else {
            if (v || !dm) {
                return;
            }
            com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hv.re.4
                @Override // java.lang.Runnable
                public void run() {
                    if (re.this.l.get()) {
                        return;
                    }
                    re.this.st(new com.byazt.hmk.k("timeout"));
                }
            }, 3000L);
        }
    }

    public String eb() {
        return (String) com.byazt.un.st.st(a.hnadsz, "");
    }

    public int hashCode() {
        return super.hashCode();
    }

    public void ix() {
        com.byazt.un.st.st(dm.iy().dm());
        com.byazt.un.st.st();
    }

    public String k() {
        if (TextUtils.isEmpty(this.ix)) {
            this.ix = com.byazt.un.st.v();
        }
        return this.ix;
    }

    public String l() {
        if (TextUtils.isEmpty(this.st)) {
            this.st = com.byazt.un.st.lg();
            com.byazt.br.l.l(16, this.st);
            com.byazt.eb.k.st().sl(this.st == null ? "" : this.st);
        }
        return this.st;
    }

    public String mi() {
        return "unionser_slardar_applog";
    }

    public String re() {
        return "164362";
    }

    private re() {
        this.st = null;
        this.ix = null;
        this.l = new AtomicBoolean(false);
        st(jf.getContext());
    }

    private void st(Context context) {
        final com.byazt.cy.k f = dm.iy().f();
        com.byazt.un.dm dmVar = new com.byazt.un.dm("164362", "unionser_slardar_applog");
        if (f != null) {
            boolean l = f.l();
            dmVar.k(l);
            if (!l) {
                dmVar.ix(f.m());
            }
            dmVar.l(f.k());
            if (z.k >= 4600) {
                dmVar.eb(f.re());
                if (z.dm() && z.k >= 4900) {
                    dmVar.st(f.ax());
                }
            }
        }
        dmVar.re(!com.byazt.kb.st.l());
        dmVar.st(new com.byazt.un.mi() { // from class: com.byazt.hv.re.1
            @Override // com.byazt.un.mi
            public Looper eb() {
                return com.byazt.hd.lg.st().getLooper();
            }

            @Override // com.byazt.un.mi
            public String ix() {
                return com.byazt.iv.v.ix();
            }

            @Override // com.byazt.un.mi
            public boolean k() {
                return com.byazt.iv.iy.st();
            }

            @Override // com.byazt.un.mi
            public boolean l() {
                return jf.ix().rt();
            }

            @Override // com.byazt.un.mi
            public Looper re() {
                return com.byazt.hd.lg.st().getLooper();
            }

            @Override // com.byazt.un.mi
            public String st() {
                com.byazt.cy.k kVar = f;
                if (kVar == null || kVar.k()) {
                    return com.byazt.hmk.ix.st();
                }
                return null;
            }

            @Override // com.byazt.un.mi
            public String st(Context context2) {
                return com.byazt.hd.q.ix(context2);
            }

            @Override // com.byazt.un.mi
            public String st(String str) {
                return com.byazt.iv.qj.ix(str);
            }

            @Override // com.byazt.un.mi
            public JSONObject st(JSONObject jSONObject) {
                if (jSONObject != null) {
                    JSONArray eb = com.byazt.iv.q.eb();
                    try {
                        if (eb.length() != 0) {
                            jSONObject.put("ipv6_list", eb);
                        }
                    } catch (Exception unused) {
                    }
                }
                return jSONObject;
            }

            @Override // com.byazt.un.mi
            public void st(String[] strArr, int[] iArr, boolean z) {
                com.byazt.khm.st.st().st(iArr);
            }
        });
        dmVar.ix(jf.ix().mp());
        dmVar.st(true);
        dmVar.ix(0);
        dm();
        com.byazt.un.st.st(context, dmVar);
        HashMap hashMap = new HashMap();
        String i = dm.iy().i();
        hashMap.put("host_appid", TextUtils.isEmpty(i) ? "164362" : i);
        hashMap.put("is_plugin", Boolean.valueOf(z.st()));
        hashMap.put("sdk_version", "7.4.2.1");
        hashMap.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
        hashMap.put("sdk_api_version", z.eb);
        hashMap.put("channel", z.re());
        if (jf.ix().dw()) {
            hashMap.put("use_apm_sdk", "1");
        }
        com.byazt.un.st.st((HashMap<String, Object>) hashMap);
    }

    public static void ix(String str, JSONObject jSONObject) {
        com.byazt.un.st.st(str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.hmk.k kVar) {
        this.l.set(true);
        com.byazt.iv.c.st(kVar);
    }

    public static re st() {
        return st.st;
    }

    public void st(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        com.byazt.un.st.ix(str, jSONObject);
    }
}
