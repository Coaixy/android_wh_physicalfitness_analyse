package com.byazt.cr;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.ads.ClickAreaSource;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 153})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class yq extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp st;

    public yq(com.byazt.hv.mp mpVar) {
        this.st = mpVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("sendMaterialMeta", (com.byazt.se.eb<?, ?>) new yq(mpVar));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        boolean z;
        com.byazt.tmb.zw st = com.byazt.hv.st.st(jSONObject.optJSONObject(ClickAreaSource.CREATIVE));
        com.byazt.hv.mp mpVar = this.st;
        if (mpVar != null && st != null) {
            mpVar.l(st);
        }
        com.byazt.hv.mp mpVar2 = this.st;
        if (mpVar2 != null) {
            z = mpVar2.ix(st);
            if (st != null && st.hb() == 4) {
                final String yj = st.yj();
                if (this.st.mi(yj) == null) {
                    com.byazt.pq.st st2 = com.byazt.ln.dm.st(com.byazt.hv.jf.getContext(), st, this.st.qj());
                    st2.st(new com.byazt.sv.st() { // from class: com.byazt.cr.yq.1
                        @Override // com.byazt.sv.st
                        public void ix(long j, long j2, String str, String str2) {
                            com.byazt.ii.st.ix(yj, j, j2);
                        }

                        @Override // com.byazt.sv.st
                        public void l(long j, long j2, String str, String str2) {
                            com.byazt.ii.st.l(yj, j, j2);
                        }

                        @Override // com.byazt.sv.st
                        public void st() {
                            com.byazt.ii.st.st(yj);
                        }

                        @Override // com.byazt.sv.st
                        public void st(long j, long j2, String str, String str2) {
                            com.byazt.ii.st.st(yj, j, j2);
                        }

                        @Override // com.byazt.sv.st
                        public void st(long j, String str, String str2) {
                            com.byazt.ii.st.ix(yj);
                        }

                        @Override // com.byazt.sv.st
                        public void st(String str, String str2) {
                            com.byazt.ii.st.l(yj);
                        }
                    });
                    this.st.st(yj, st2);
                }
            }
        } else {
            z = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            jSONObject2.put("code", 0);
            jSONObject2.put("msg", "success");
        } else {
            jSONObject2.put("code", 11);
            jSONObject2.put("msg", "show 7 factors failed");
        }
        return jSONObject2;
    }
}
