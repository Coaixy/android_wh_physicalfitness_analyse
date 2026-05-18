package com.byazt.vmi;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.ys.qj;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements com.byazt.ul.v {
    public static final Handler ix = new Handler(com.byazt.orw.eb.ix());
    public static final Runnable l = new Runnable() { // from class: com.byazt.vmi.lg.2
        @Override // java.lang.Runnable
        public void run() {
            com.byazt.orw.ix.st("TMe", "--==--- upload event routine");
            com.byazt.go.st.l("csj_mediation");
            lg.ix();
        }
    };
    public com.byazt.gfm.st<st> st;

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix() {
        Handler handler = ix;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(l, com.byazt.cm.ix.ix().wy());
    }

    private void ix(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                if (optJSONObject != null) {
                    st(optJSONObject, i, j, i2, jSONObject2 != null ? jSONObject2.optJSONObject("params") : null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.ul.v
    public void st(final List<com.byazt.ul.ix> list, @Nullable final com.byazt.ul.m mVar) {
        if (list != null && list.size() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            final ArrayList arrayList = new ArrayList();
            int i = 0;
            JSONObject jSONObject = null;
            for (com.byazt.ul.ix ixVar : list) {
                JSONObject mi = ixVar.mi();
                byte eb = ixVar.eb();
                byte k = ixVar.k();
                if (eb == 2 && k == 3) {
                    ix(mi, list.size(), currentTimeMillis, i, jSONObject);
                    arrayList.add(new mi(ixVar.l(), mi));
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("not_v3", mi);
                        jSONObject2.putOpt("batchId", Long.valueOf(currentTimeMillis));
                        jSONObject2.putOpt("batchIndex", Integer.valueOf(i));
                        qj.st(jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
                i++;
                jSONObject = mi;
            }
            if (arrayList.size() > 0) {
                com.byazt.orw.eb.mi().execute(new Runnable() { // from class: com.byazt.vmi.lg.1
                    @Override // java.lang.Runnable
                    public void run() {
                        eb st = lg.this.st(arrayList);
                        if (mVar == null || st == null) {
                            return;
                        }
                        com.byazt.hf.ix ixVar2 = new com.byazt.hf.ix(st.st, st.ix, st.l, st.k, "");
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new com.byazt.hf.st(ixVar2, list));
                        mVar.st(arrayList2);
                        if (st.st) {
                            lg.ix();
                        }
                    }
                });
            }
        }
    }

    private void st(JSONObject jSONObject, int i, long j, int i2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString("event_extra");
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(optString);
                jSONObject3.putOpt(OapsKey.KEY_SIZE, Integer.valueOf(i));
                jSONObject3.putOpt("batchId", Long.valueOf(j));
                jSONObject3.putOpt("batchIndex", Integer.valueOf(i2));
                jSONObject3.putOpt("preEventId", jSONObject2 != null ? jSONObject2.optString(a.v) : "-1");
                jSONObject.put("event_extra", jSONObject3.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public eb st(List<st> list) {
        try {
            if (this.st == null) {
                this.st = com.byazt.cm.ix.st();
            }
        } catch (Exception unused) {
        }
        com.byazt.gfm.st<st> stVar = this.st;
        if (stVar == null) {
            return null;
        }
        return stVar.st(list);
    }
}
