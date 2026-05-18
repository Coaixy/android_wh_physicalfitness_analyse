package com.byazt.ewo;

import android.content.Context;
import android.view.View;
import com.byazt.gx.m;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.mi;
import com.byazt.pq.dm;
import com.byazt.sfz.mi;
import com.byazt.tmb.g;
import com.byazt.tmb.mp;
import com.byazt.tmb.zw;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2012, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public com.byazt.qn.st eb;
    public Context ix;
    public st l;
    public zw st;
    public boolean k = true;
    public boolean re = false;
    public int mi = 0;
    public boolean dm = false;
    public int lg = -1;

    public l(Context context, zw zwVar) {
        this.ix = context;
        this.st = zwVar;
    }

    public boolean k(boolean z) {
        st stVar = this.l;
        if (stVar == null) {
            return true;
        }
        stVar.ix(z || this.dm);
        st stVar2 = this.l;
        if (stVar2 instanceof ix) {
            ix ixVar = (ix) stVar2;
            ixVar.l(this.re);
            ixVar.st(this.mi);
        }
        int i = this.lg;
        if (i == 1) {
            this.l.k = 4;
            return true;
        }
        if (i == 0) {
            return false;
        }
        return this.l.st();
    }

    public void ix(boolean z) {
        this.re = z;
    }

    public void l(boolean z) {
        this.dm = z;
    }

    public void ix(int i) {
        this.lg = i;
    }

    public String l(long j) {
        if (j <= 0) {
            return "-";
        }
        return String.format("%.1fMB", Double.valueOf((j / 1024.0d) / 1024.0d));
    }

    private void ix(final String str) {
        if (g.q(this.st) != 4) {
            return;
        }
        TTDelegateActivity.st(new mi() { // from class: com.byazt.ewo.l.2
            @Override // com.byazt.sfz.mi
            public void st(int i, String str2) {
                l.this.st(str, 1, str2);
                TTDelegateActivity.st((mi) null);
            }

            @Override // com.byazt.sfz.mi
            public void st(com.byazt.lr.l<View> lVar) {
                l.this.st(str, 0, "");
                TTDelegateActivity.st((mi) null);
            }
        });
    }

    private mi l(final String str) {
        return new mi() { // from class: com.byazt.ewo.l.3
            @Override // com.byazt.sfz.mi
            public void st(int i, String str2) {
                l lVar = l.this;
                lVar.st(lVar.st, str, 6, i, str2);
                TTDelegateActivity.st((mi) null);
            }

            @Override // com.byazt.sfz.mi
            public void st(com.byazt.lr.l<View> lVar) {
                l lVar2 = l.this;
                lVar2.st(lVar2.st, str, 5, 0, "");
                TTDelegateActivity.st((mi) null);
            }
        };
    }

    public void st(st stVar) {
        st(stVar, this.st);
    }

    public String ix(long j) {
        if (j >= 100000000) {
            return String.format("%d亿+", Long.valueOf(Math.round(j / 1.0E8d)));
        }
        if (j >= 10000) {
            return String.format("%d万+", Long.valueOf(Math.round(j / 10000.0d)));
        }
        if (j > 0) {
            return String.valueOf(j);
        }
        return "-";
    }

    public void st(st stVar, zw zwVar) {
        this.l = stVar;
        if (stVar == null) {
            return;
        }
        stVar.st(this.ix);
        stVar.st(zwVar);
        stVar.st(this.k);
    }

    private String k(String str) {
        com.byazt.yk.l st = com.byazt.hv.ix.st();
        if (st == null) {
            return null;
        }
        return st.get(str, "");
    }

    public void st(boolean z) {
        this.k = z;
    }

    public void st(com.byazt.qn.st stVar) {
        this.eb = stVar;
    }

    private mi.st ix(final String str, final com.byazt.qn.ix ixVar) {
        return new mi.st() { // from class: com.byazt.ewo.l.4
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                com.byazt.qn.ix ixVar2 = ixVar;
                if (ixVar2 != null) {
                    ixVar2.st();
                }
                if (l.this.eb != null) {
                    l.this.eb.st();
                }
                re.ix = true;
                com.byazt.zc.k.ix(l.this.st, str, "pop_up_download", l.this.st());
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
                com.byazt.zc.k.ix(l.this.st, str, "pop_up_cancel", l.this.st());
            }
        };
    }

    public void st(int i) {
        this.mi = i;
    }

    public void st(String str, com.byazt.qn.ix ixVar) {
        if (this.st == null) {
            return;
        }
        st((com.byazt.tmb.k) null, str, ixVar);
    }

    public void st(com.byazt.tmb.k kVar, final String str, final String str2, final com.byazt.qn.ix ixVar) {
        zw zwVar = this.st;
        if (zwVar == null) {
            return;
        }
        if (kVar == null && zwVar.fi() == 2 && !(this.l instanceof eb)) {
            com.byazt.id.mi.ix(new lg("tt_download_check") { // from class: com.byazt.ewo.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.this.st(jf.st().st(l.this.st, str2), str, ixVar);
                }
            });
        } else {
            st(kVar, str, ixVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.tmb.k kVar, String str, com.byazt.qn.ix ixVar) {
        String h;
        String ix;
        String str2;
        mi.st ix2 = ix(str, ixVar);
        try {
            if (kVar != null) {
                com.byazt.tmb.re yx = this.st.yx();
                if (yx != null) {
                    kVar.st(yx.k());
                    kVar.st(yx.l());
                }
                h = kVar.dm();
                ix = kVar.st();
                str2 = kVar.k();
            } else {
                h = this.st.h();
                ix = dm.ix(this.st);
                mp nx = this.st.nx();
                if (nx != null) {
                    str2 = nx.st();
                } else {
                    str2 = "";
                }
            }
            if (m.lg(this.st)) {
                if (!m.st(this.ix, this.st, ix)) {
                    zw zwVar = this.st;
                    st(zwVar, str, m.ix(this.ix, zwVar, ix), 0, "");
                }
            } else {
                com.byazt.zc.k.ix(this.st, str, "pop_up", st());
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("dialog_title", ix);
            jSONObject.put("dialog_icon_url", str2);
            jSONObject.put("dialog_app_description", this.st.gc());
            String st = st(h);
            ix(str);
            if (m.st(this.ix, this.st, ix)) {
                st(str, ix2, st, str2, jSONObject);
            } else {
                com.byazt.iv.mi.st(this.ix, this.st.yj(), st, jSONObject.toString(), ix2, this.st);
            }
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    private String st(String str) {
        int q = g.q(this.st);
        try {
            if (q != 4) {
                if (q != 3) {
                    return str;
                }
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.put("hand_icon_url", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/ugeno-source/download_hand_tap.json");
                return jSONObject.toString();
            }
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject2.put("ugen_url", g.jf(this.st));
            jSONObject2.put("ugen_md5", g.i(this.st));
            jSONObject2.put("download_num", ix(this.st.fh()));
            if (this.st.iv() == null) {
                return jSONObject2.toString();
            }
            jSONObject2.put("app_size", l(r1.mi()));
            jSONObject2.put("comment_num", st(r1.re()));
            return jSONObject2.toString();
        } catch (JSONException unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, int i, String str2) {
        JSONObject st = st();
        try {
            st.put("ugen_dl_render_fail_msg", str2);
            st.put("ugen_dl_render_fail", i);
        } catch (Exception unused) {
        }
        com.byazt.zc.k.ix(this.st, str, "pop_up", st);
    }

    public String st(long j) {
        if (j >= 100000000) {
            return String.format("%d亿+", Long.valueOf(j / 100000000));
        }
        if (j >= 10000) {
            return String.format("%d万+", Long.valueOf(j / 10000));
        }
        if (j > 0) {
            return String.valueOf(j);
        }
        return "-";
    }

    private void st(String str, mi.st stVar, String str2, String str3, JSONObject jSONObject) throws JSONException {
        jSONObject.put("is_easy_dl_dialog_pop_up_style", true);
        com.byazt.iv.mi.st(this.ix, this.st.yj(), m.st(this.ix, str2, this.st, str3), jSONObject.toString(), stVar, l(str), this.st);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(zw zwVar, String str, int i, int i2, String str2) {
        JSONObject st = st();
        if (6 == i) {
            try {
                st.put("easy_dl_render_fail_code", i2);
                if (zwVar != null) {
                    String l = zwVar.ai().l();
                    st.put("easy_dl_render_fail_msg", str2);
                    st.put("easy_dl_render_fail_dsl", k(l));
                }
            } catch (Exception unused) {
            }
        }
        st.put("show_easy_dl_dialog_code", i);
        com.byazt.zc.k.ix(this.st, str, "pop_up", st);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject st() {
        JSONObject jSONObject = new JSONObject();
        try {
            st stVar = this.l;
            jSONObject.put("download_type", stVar != null ? stVar.ix() : -2);
        } catch (Exception e) {
            ax.st(e);
        }
        return jSONObject;
    }
}
