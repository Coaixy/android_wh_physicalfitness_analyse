package com.byazt.sfz;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.byazt.aji.v;
import com.byazt.dn.re;
import com.byazt.hv.mp;
import com.byazt.hv.q;
import com.byazt.li.RecyclerView;
import com.byazt.mb.re;
import com.byazt.pvb.ax;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.pvb.m;
import com.byazt.tmb.zw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 767, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements f {
    public ix dm;
    public l eb;
    public com.byazt.zc.mi ix;
    public k k;
    public com.byazt.lr.l<View> l;
    public dm lg;
    public v m;
    public com.byazt.lr.l mi;
    public zw re;
    public String sl;
    public Context st;
    public int t;
    public mp v;

    public re(Context context, com.byazt.zc.mi miVar, zw zwVar, String str, int i) {
        this.st = context;
        this.ix = miVar;
        this.re = zwVar;
        this.sl = str;
        this.t = i;
    }

    @Override // com.byazt.pvb.f
    public void st(com.byazt.lr.l lVar, String str, re.st stVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(JSONObject jSONObject, List<com.byazt.mb.l> list, mi miVar) {
        ek ekVar = new ek(this.st);
        ax axVar = new ax();
        axVar.st(this.st);
        HashMap hashMap = new HashMap();
        hashMap.put("key_material", this.re);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size() && i <= 2; i++) {
            arrayList.add(list.get(i).st());
        }
        mp mpVar = new mp(this.st);
        this.v = mpVar;
        mpVar.st(this.m);
        this.v.st(this.dm);
        this.v.st(this.sl);
        this.v.l(this.t);
        hashMap.put("key_data_list", arrayList);
        hashMap.put("key_js_object", this.v);
        axVar.st(hashMap);
        ekVar.st("aggPage", axVar);
        com.byazt.lr.l<View> st = ekVar.st(jSONObject);
        this.l = st;
        if (st == null || list.size() <= 0) {
            com.byazt.zc.mi miVar2 = this.ix;
            if (miVar2 != null) {
                miVar2.st(-1, "ugeno render fail");
            }
            if (miVar != null) {
                miVar.st(-1, "");
                return;
            }
            return;
        }
        com.byazt.lr.l<View> k = this.l.k("recycler_layout");
        this.mi = k;
        if (k instanceof com.byazt.mb.re) {
            ((com.byazt.mb.re) k).st(list);
            ((com.byazt.mb.re) this.mi).st(new re.ix() { // from class: com.byazt.sfz.re.2
                @Override // com.byazt.mb.re.ix
                public void st() {
                    if (re.this.k != null) {
                        re.this.k.k(re.this.mi);
                    }
                }

                @Override // com.byazt.mb.re.ix
                public void st(int i2, int i3) {
                    if (re.this.k != null) {
                        re.this.k.st(i2, i3);
                    }
                }

                @Override // com.byazt.mb.re.ix
                public void st(RecyclerView recyclerView, int i2) {
                    if (re.this.k != null) {
                        re.this.k.st(recyclerView, i2);
                    }
                }

                @Override // com.byazt.mb.re.ix
                public void st(int i2, View view, com.byazt.mb.l lVar) {
                    if (re.this.k != null) {
                        re.this.k.st(re.this.mi, i2, view, lVar);
                    }
                }
            });
            ((com.byazt.mb.re) this.mi).st(new com.byazt.mb.k() { // from class: com.byazt.sfz.re.3
                @Override // com.byazt.mb.k
                public void ix(com.byazt.lr.l<View> lVar) {
                    if (re.this.k != null) {
                        re.this.k.re(lVar);
                    }
                }

                @Override // com.byazt.mb.k
                public void st(com.byazt.lr.l<View> lVar) {
                    if (re.this.k != null) {
                        re.this.k.eb(lVar);
                    }
                }
            });
        }
        ekVar.st(new m() { // from class: com.byazt.sfz.re.4
            @Override // com.byazt.pvb.m
            public void st(com.byazt.lr.l lVar) {
                if (re.this.eb != null) {
                    re.this.eb.l(lVar);
                }
            }
        });
        ekVar.st(this);
        JSONObject cb = this.re.cb();
        if (list.size() > 0) {
            try {
                cb.put("ugen_sub_meta", list.get(0).st());
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
        }
        ekVar.ix(cb);
        this.ix.st(0L);
        if (miVar != null) {
            miVar.st(this.l);
        }
    }

    public void st(k kVar) {
        this.k = kVar;
    }

    public void st(dm dmVar) {
        this.lg = dmVar;
    }

    public void st(l lVar) {
        this.eb = lVar;
    }

    public void st(final JSONObject jSONObject, final List<com.byazt.mb.l> list, final mi miVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix(jSONObject, list, miVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.sfz.re.1
                @Override // java.lang.Runnable
                public void run() {
                    re.this.ix(jSONObject, (List<com.byazt.mb.l>) list, miVar);
                }
            });
        }
    }

    public void st(v vVar) {
        this.m = vVar;
    }

    public void st(ix ixVar) {
        this.dm = ixVar;
    }

    public com.byazt.lr.l st() {
        return this.mi;
    }

    @Override // com.byazt.pvb.f
    public void st(e eVar, f.ix ixVar, f.st stVar) {
        dm dmVar;
        if (eVar == null) {
            return;
        }
        if (eVar.ix() == 1) {
            ix(eVar, (f.ix) null, (f.st) null);
            return;
        }
        if (eVar.ix() != 10 || (dmVar = this.lg) == null) {
            return;
        }
        dmVar.ix(eVar.st());
        mp mpVar = this.v;
        if (mpVar != null) {
            mpVar.ix("webviewVisible", (JSONObject) null);
        }
    }

    private void ix(e eVar, f.ix ixVar, f.st stVar) {
        if (eVar == null || eVar.st() == null) {
            return;
        }
        JSONObject l = eVar.l();
        String optString = l.optString("type");
        String optString2 = l.optString("nodeId");
        optString.hashCode();
        if (optString.equals("onDismiss")) {
            com.byazt.lr.l<View> k = this.l.k(optString2);
            if (k != null) {
                k.ix(8);
            }
        } else if (!optString.equals("onShow")) {
            l lVar = this.eb;
            if (lVar != null) {
                lVar.l(eVar.st());
            }
        } else {
            com.byazt.lr.l<View> k2 = this.l.k(optString2);
            if (k2 != null) {
                k2.ix(0);
            }
        }
        final String optString3 = l.optString("reportType");
        if (!TextUtils.isEmpty(optString3)) {
            com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.sfz.re.5
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("type", optString3);
                    return com.byazt.ir.ix.ix().st("agg_click").ix(jSONObject.toString());
                }
            }, "agg_click");
        }
        if (ixVar == null || eVar.k() == null) {
            return;
        }
        ixVar.st(eVar.k());
    }
}
