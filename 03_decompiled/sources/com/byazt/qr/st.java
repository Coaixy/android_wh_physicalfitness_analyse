package com.byazt.qr;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import com.byazt.dn.re;
import com.byazt.gx.mi;
import com.byazt.hv.q;
import com.byazt.iv.dw;
import com.byazt.lr.l;
import com.byazt.pvb.ax;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.pvb.g;
import com.byazt.rv.ix;
import com.byazt.ss.PageWebView;
import com.byazt.tmb.m;
import com.byazt.tmb.zw;
import com.byazt.xn.ix;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1917, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements f, g {
    public m dm;
    public l eb;
    public ViewGroup ix;
    public zw k;
    public com.byazt.rk.st l;
    public JSONObject lg;
    public Map<String, Object> m;
    public ix mi;
    public com.byazt.emq.st re;
    public Context st;

    public st(Context context, ViewGroup viewGroup, com.byazt.rk.st stVar, zw zwVar) {
        this.st = context;
        this.ix = viewGroup;
        this.l = stVar;
        this.k = zwVar;
    }

    @Override // com.byazt.pvb.f
    public void st(l lVar, String str, re.st stVar) {
    }

    public void ix() {
        PageWebView.st(this.lg);
    }

    public void st(com.byazt.emq.st stVar) {
        this.re = stVar;
    }

    public void st(DownloadListener downloadListener) {
        PageWebView.st(this.lg, downloadListener);
    }

    public void st() {
        com.byazt.rk.st stVar = this.l;
        if (stVar == null) {
            com.byazt.emq.st stVar2 = this.re;
            if (stVar2 != null) {
                stVar2.st(-1);
                return;
            }
            return;
        }
        JSONObject st = mi.st().st(stVar.st(), this.l.ix());
        if (st == null) {
            com.byazt.xn.ix.st(this.l, new ix.InterfaceC0311ix() { // from class: com.byazt.qr.st.1
                @Override // com.byazt.xn.ix.InterfaceC0311ix
                public void st(JSONObject jSONObject) {
                    st.this.st(jSONObject);
                }

                @Override // com.byazt.xn.ix.InterfaceC0311ix
                public void st() {
                    if (st.this.re != null) {
                        st.this.re.st(-1);
                    }
                }
            });
        } else {
            st(st);
        }
    }

    public void st(final JSONObject jSONObject) {
        final ek ekVar = new ek(this.st);
        final JSONObject cb = this.k.cb();
        this.lg = cb;
        ax axVar = new ax();
        axVar.st(this.st);
        HashMap hashMap = new HashMap();
        hashMap.put("key_reward_page", this.m);
        axVar.st(hashMap);
        ekVar.st("reward_page", axVar);
        ekVar.st((f) this);
        q.re().post(new Runnable() { // from class: com.byazt.qr.st.2
            @Override // java.lang.Runnable
            public void run() {
                st.this.eb = ekVar.st(jSONObject);
                if (st.this.eb == null) {
                    if (st.this.re != null) {
                        st.this.re.st(-1);
                    }
                } else {
                    ekVar.ix(cb);
                    st.this.ix.addView(st.this.eb.lg(), new FrameLayout.LayoutParams(st.this.eb.y(), st.this.eb.vr()));
                    if (st.this.re != null) {
                        st.this.re.st(st.this.eb.lg());
                    }
                }
            }
        });
    }

    @Override // com.byazt.pvb.f
    public void st(e eVar, f.ix ixVar, f.st stVar) {
        if (eVar != null && eVar.ix() == 1) {
            st(eVar, eVar.l());
        }
    }

    private void st(e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        optString.hashCode();
        if (!optString.equals("clickEvent")) {
            if (optString.equals("openPolicy")) {
                com.byazt.iv.mi.st(this.st, this.k);
            }
        } else {
            com.byazt.rv.ix ixVar = this.mi;
            if (ixVar != null) {
                ixVar.st(eVar.st().lg(), this.dm);
            }
        }
    }

    public void st(com.byazt.rv.ix ixVar) {
        this.mi = ixVar;
    }

    @Override // com.byazt.pvb.g
    public void st(l lVar, MotionEvent motionEvent) {
        this.dm.l(motionEvent.getDeviceId());
        this.dm.ix(motionEvent.getToolType(0));
        this.dm.k(motionEvent.getSource());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.dm.l(motionEvent.getRawX());
                this.dm.k(motionEvent.getRawY());
                this.dm.ix(System.currentTimeMillis());
                return;
            } else {
                if (actionMasked != 2) {
                    return;
                }
                this.dm.l(motionEvent.getRawX());
                this.dm.k(motionEvent.getRawY());
                return;
            }
        }
        this.dm.eb((int) motionEvent.getRawX());
        this.dm.re((int) motionEvent.getRawY());
        this.dm.st(motionEvent.getRawX());
        this.dm.ix(motionEvent.getRawY());
        this.dm.st(System.currentTimeMillis());
        this.dm.ix(motionEvent.getToolType(0));
        this.dm.l(motionEvent.getDeviceId());
        this.dm.k(motionEvent.getSource());
        this.dm.ix(true);
        dw.st(motionEvent);
    }

    public void st(Map<String, Object> map) {
        this.m = map;
    }
}
