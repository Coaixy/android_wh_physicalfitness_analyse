package com.byazt.xh;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.hd.ax;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.id.lg;
import com.byazt.iv.mi;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.ln.dm;
import com.byazt.pvb.e;
import com.byazt.sfz.eb;
import com.byazt.tmb.ez;
import com.byazt.tmb.k;
import com.byazt.tmb.re;
import com.byazt.tmb.zw;
import com.byazt.xh.ix;
import com.byazt.xn.ix;
import com.byazt.zc.mi;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.ads.ClickAreaSource;
import com.huawei.openalliance.ad.constant.dd;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1276, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ix.st {
    public com.byazt.ac.ix ax;
    public ViewGroup dm;
    public com.byazt.wy.st e;
    public int eb;
    public com.byazt.me.ix ek;
    public ix ix;
    public com.byazt.sv.st iy = new com.byazt.sv.st() { // from class: com.byazt.xh.st.1
        @Override // com.byazt.sv.st
        public void ix(long j, long j2, String str, String str2) {
        }

        @Override // com.byazt.sv.st
        public void l(long j, long j2, String str, String str2) {
        }

        @Override // com.byazt.sv.st
        public void st() {
        }

        @Override // com.byazt.sv.st
        public void st(long j, long j2, String str, String str2) {
        }

        @Override // com.byazt.sv.st
        public void st(long j, String str, String str2) {
        }

        @Override // com.byazt.sv.st
        public void st(String str, String str2) {
        }
    };
    public String k;
    public com.byazt.emq.st l;
    public com.byazt.lr.l lg;
    public com.byazt.sv.l m;
    public Activity mi;
    public mi re;
    public k sl;
    public zw st;
    public String t;
    public JSONObject v;

    public st(Activity activity, ViewGroup viewGroup, mi miVar, zw zwVar, String str, int i, com.byazt.wy.st stVar) {
        this.st = zwVar;
        this.mi = activity;
        this.re = miVar;
        this.dm = viewGroup;
        this.k = str;
        this.eb = i;
        this.e = stVar;
    }

    private void dm() {
        if (this.m == null) {
            com.byazt.sv.l st = dm.st(this.mi, this.t, this.st, this.k);
            this.m = st;
            st.st(com.byazt.pq.dm.st(this.st));
            this.m.st(this.iy, false);
            this.m.st(false);
        }
        this.m.st(this.mi);
    }

    private void lg() {
        com.byazt.ac.ix ixVar = this.ax;
        if (ixVar != null) {
            ixVar.st(this.e);
        }
    }

    private String mi() {
        return uh.q(this.st);
    }

    public void st(com.byazt.lr.l<View> lVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        zw zwVar = this.st;
        if (zwVar == null || ez.m(zwVar) != 200) {
            return;
        }
        com.byazt.lr.l k = this.lg.k("video");
        if (k instanceof com.byazt.ac.ix) {
            com.byazt.ac.ix ixVar = (com.byazt.ac.ix) k;
            this.ax = ixVar;
            ixVar.eb(true);
            lg();
        }
        com.byazt.lr.l k2 = this.lg.k(dd.C);
        if (k2 instanceof com.byazt.me.ix) {
            this.ek = (com.byazt.me.ix) k2;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.getPaint().setColor(Color.parseColor("#99333333"));
            shapeDrawable.setIntrinsicWidth(tp.l(this.mi, 28.0f));
            shapeDrawable.setIntrinsicHeight(tp.l(this.mi, 28.0f));
            this.ek.lg().setBackground(shapeDrawable);
        }
        com.byazt.wy.st stVar = this.e;
        if (stVar != null) {
            st(stVar.dm);
        } else {
            st(true);
        }
    }

    private void k(final JSONObject jSONObject) {
        if (this.sl != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.sl.dm());
                jSONObject2.put("is_support_func_desc", "true");
                jSONObject.put("app", jSONObject2);
                l(jSONObject);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        String re = re();
        this.t = re;
        if (!TextUtils.isEmpty(re)) {
            com.byazt.id.mi.ix(new lg("tt_pl_download_check") { // from class: com.byazt.xh.st.5
                @Override // java.lang.Runnable
                public void run() {
                    st stVar = st.this;
                    x<com.byazt.zc.st> st = jf.st();
                    st stVar2 = st.this;
                    stVar.sl = st.st(stVar2.st, stVar2.t);
                    try {
                        JSONObject jSONObject3 = st.this.sl != null ? new JSONObject(st.this.sl.dm()) : st.this.st.h() != null ? new JSONObject(st.this.st.h()) : new JSONObject();
                        jSONObject3.put("is_support_func_desc", "true");
                        jSONObject.put("app", jSONObject3);
                        jSONObject3.put("download_url", st.this.t);
                        st.this.l(jSONObject);
                    } catch (Throwable unused2) {
                    }
                }
            });
            return;
        }
        com.byazt.emq.st stVar = this.l;
        if (stVar != null) {
            stVar.st(-4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final JSONObject jSONObject) {
        eb.st(this.st.p(), "lp_" + this.st.i(), this.st.x(), new eb.st() { // from class: com.byazt.xh.st.3
            @Override // com.byazt.sfz.eb.st
            public void st(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    st.this.re.st(-1, "template info load fail");
                    com.byazt.emq.st stVar = st.this.l;
                    if (stVar != null) {
                        stVar.st(-1);
                        return;
                    }
                    return;
                }
                try {
                    jSONObject.put(ClickAreaSource.CREATIVE, st.this.st.cb());
                    st.this.st(jSONObject);
                    st.this.st(jSONObject2, jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        });
    }

    private String re() {
        JSONObject jSONObject = this.v;
        if (jSONObject == null) {
            return mi();
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("download_buttons");
        if (optJSONArray == null) {
            return mi();
        }
        JSONObject optJSONObject = optJSONArray.optJSONObject(0);
        if (optJSONObject == null) {
            return mi();
        }
        String optString = optJSONObject.optString("url");
        return TextUtils.isEmpty(optString) ? mi() : optString;
    }

    public void st(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(JSONObject jSONObject) {
        this.v = jSONObject;
        k(jSONObject);
    }

    private void ix(boolean z) {
        dm();
        com.byazt.sv.l lVar = this.m;
        if (lVar instanceof com.byazt.pq.mi) {
            ((com.byazt.pq.mi) lVar).dm().st(z);
        }
    }

    private void l(boolean z) {
        ix(false);
        k(z);
    }

    private void l(zw zwVar) {
        String lg;
        if (zwVar == null) {
            return;
        }
        re yx = zwVar.yx();
        k kVar = this.sl;
        if (kVar != null) {
            lg = kVar.eb();
        } else {
            lg = yx == null ? "" : yx.lg();
        }
        com.byazt.iv.mi.ix(this.mi, lg, zwVar.yj(), new mi.st() { // from class: com.byazt.xh.st.8
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                st.this.k(true);
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }
        });
    }

    private boolean ix(e eVar) {
        if (eVar == null) {
            return false;
        }
        View lg = eVar.st().lg();
        if (!(lg instanceof TextView)) {
            return false;
        }
        CharSequence text = ((TextView) lg).getText();
        if (TextUtils.isEmpty(text)) {
            return false;
        }
        return text.toString().contains(c.g1.hnadsa);
    }

    public void st(com.byazt.emq.st stVar) {
        this.l = stVar;
    }

    public void st() {
        this.ix = new ix(this.mi, this.re, this.k, this.eb);
        if (this.st.dw() != null) {
            try {
                ix(new JSONObject(this.st.dw().toString()));
                return;
            } catch (JSONException e) {
                ax.st(e);
                return;
            }
        }
        int i = this.st.i();
        if (i != 5 && i != 4) {
            com.byazt.xn.ix.st(this.st.jf(), new ix.st() { // from class: com.byazt.xh.st.2
                @Override // com.byazt.xn.ix.st
                public void st(JSONObject jSONObject) {
                    st.this.ix(jSONObject);
                }

                @Override // com.byazt.xn.ix.st
                public void st(int i2, String str) {
                    st.this.re.st(-3, "ad meta info load fail");
                    com.byazt.emq.st stVar = st.this.l;
                    if (stVar != null) {
                        stVar.st(-3);
                    }
                }
            });
        } else {
            ix(new JSONObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(boolean z) {
        dm();
        com.byazt.rv.st stVar = new com.byazt.rv.st(this.mi, this.st, "embeded_ad_landingpage", this.eb);
        ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).l(true);
        ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(true);
        this.m.ix(z);
        this.m.st(this.st, false);
        ((com.byazt.sn.st) stVar.st(com.byazt.sn.st.class)).st(this.m);
        this.m.st(uh.i(this.st), false);
    }

    public void l() {
        com.byazt.sv.l lVar = this.m;
        if (lVar != null) {
            lVar.ix();
        }
        com.byazt.ac.ix ixVar = this.ax;
        if (ixVar != null) {
            ixVar.sp();
        }
    }

    private void ix(zw zwVar) {
        String h;
        if (zwVar == null) {
            return;
        }
        if (this.sl != null) {
            re yx = zwVar.yx();
            if (yx != null) {
                this.sl.st(yx.k());
                this.sl.st(yx.l());
            }
            h = this.sl.dm();
        } else {
            h = zwVar.h();
        }
        Activity activity = this.mi;
        if (activity instanceof TTNativePageActivity) {
            ((TTNativePageActivity) activity).m();
        }
        com.byazt.iv.mi.st(this.mi, zwVar.yj(), new mi.st() { // from class: com.byazt.xh.st.7
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                st.this.k(true);
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }
        }, h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONObject jSONObject, JSONObject jSONObject2) {
        this.re.ix();
        this.ix.st(this);
        this.ix.st(jSONObject, jSONObject2, new com.byazt.sfz.mi() { // from class: com.byazt.xh.st.4
            @Override // com.byazt.sfz.mi
            public void st(int i, String str) {
                com.byazt.emq.st stVar = st.this.l;
                if (stVar != null) {
                    stVar.st(i);
                }
            }

            @Override // com.byazt.sfz.mi
            public void st(com.byazt.lr.l<View> lVar) {
                st.this.lg = lVar;
                st.this.dm.addView(lVar.lg(), new FrameLayout.LayoutParams(lVar.y(), lVar.vr()));
                com.byazt.emq.st stVar = st.this.l;
                if (stVar != null) {
                    stVar.st(lVar.lg());
                }
                st.this.eb();
                st.this.st(lVar);
            }
        });
    }

    public void k() {
        com.byazt.sv.l lVar = this.m;
        if (lVar != null) {
            lVar.l();
        }
    }

    private void st(boolean z) {
        com.byazt.ac.ix ixVar = this.ax;
        if (ixVar != null) {
            ixVar.k(z);
        }
        com.byazt.me.ix ixVar2 = this.ek;
        if (ixVar2 == null || ixVar2.lg() == null) {
            return;
        }
        i.st((Context) this.mi, z ? "tt_mute" : "tt_unmute", (ImageView) this.ek.lg());
    }

    public void ix() {
        com.byazt.ac.ix ixVar = this.ax;
        if (ixVar != null) {
            ixVar.px();
        }
    }

    @Override // com.byazt.xh.ix.st
    public void st(e eVar) {
        JSONObject l;
        com.byazt.ac.ix ixVar;
        if (eVar == null || eVar.ix() != 1 || (l = eVar.l()) == null) {
            return;
        }
        String optString = l.optString("type");
        optString.hashCode();
        switch (optString) {
            case "openAppPermission":
                st(this.st);
                break;
            case "clickVideo":
                com.byazt.ac.ix ixVar2 = this.ax;
                if (ixVar2 != null) {
                    ixVar2.o();
                    break;
                }
                break;
            case "openAppFunctionDesc":
                l(this.st);
                break;
            case "downloadEvent":
                ix(true);
                k(ix(eVar));
                break;
            case "downloadDirect":
                l(ix(eVar));
                break;
            case "muteVideo":
                if (this.ek != null && (ixVar = this.ax) != null) {
                    st(!ixVar.dm());
                    break;
                }
                break;
            case "openAppPolicy":
                ix(this.st);
                break;
            case "openInfringement":
                com.byazt.iv.mi.st(this.mi, this.k, this.st);
                break;
        }
    }

    private void st(zw zwVar) {
        String h;
        if (zwVar == null) {
            return;
        }
        if (this.sl != null) {
            re yx = zwVar.yx();
            if (yx != null) {
                this.sl.st(yx.k());
                this.sl.st(yx.l());
            }
            h = this.sl.dm();
        } else {
            h = zwVar.h();
        }
        Activity activity = this.mi;
        if (activity instanceof TTNativePageActivity) {
            ((TTNativePageActivity) activity).m();
        }
        com.byazt.iv.mi.st(this.mi, zwVar.yj(), h, new mi.st() { // from class: com.byazt.xh.st.6
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                st.this.k(true);
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
                if (st.this.mi instanceof TTNativePageActivity) {
                    ((TTNativePageActivity) st.this.mi).v();
                }
            }
        });
    }
}
