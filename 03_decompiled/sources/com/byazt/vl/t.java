package com.byazt.vl;

import android.text.TextUtils;
import com.byazt.iv.uh;
import java.util.UUID;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements com.byazt.re.st {
    public static final t st = new t();

    private t() {
    }

    @Override // com.byazt.re.st
    public void st(final com.byazt.lvb.st stVar, final String str, final boolean z) {
        com.byazt.nf.mi.ix(new com.byazt.id.lg("uploadLogEvent") { // from class: com.byazt.vl.t.1
            @Override // java.lang.Runnable
            public void run() {
                if (eb.st(str, 1.0d) || !z) {
                    t.this.st(stVar, z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.lvb.st stVar, boolean z) {
        JSONObject jSONObject;
        try {
            JSONObject st2 = stVar.st().st();
            if (st2 != null) {
                String optString = st2.optString("event_extra");
                if (TextUtils.isEmpty(optString)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(optString);
                }
                int incrementAndGet = ix.ix.incrementAndGet();
                jSONObject.put("stats_index", incrementAndGet);
                jSONObject.put("sdk_session_id", ix.st);
                jSONObject.put("csj_type", com.byazt.hv.dm.iy().uh() ? 1 : 0);
                jSONObject.put("create_ts", System.currentTimeMillis());
                if (!TextUtils.isEmpty(uh.lg)) {
                    jSONObject.put("wrong_stats_url", uh.lg);
                }
                if (!TextUtils.isEmpty(uh.m)) {
                    jSONObject.put("wrong_applog_url", uh.m);
                }
                try {
                    jSONObject.put("device_score", Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value")));
                } catch (Exception unused) {
                }
                try {
                    jSONObject.put("abtest_version", com.byazt.hv.dm.iy().au());
                } catch (Exception unused2) {
                }
                if (com.byazt.hv.dm.iy().mi()) {
                    jSONObject.putOpt("first_of_two", 1);
                }
                st2.put("event_extra", jSONObject.toString());
                com.byazt.st.st stVar2 = new com.byazt.st.st(UUID.randomUUID().toString(), st2);
                stVar2.l((byte) 0);
                if (ix.k.get()) {
                    stVar2.ix((byte) 3);
                    stVar2.st((byte) 1);
                } else {
                    stVar2.ix((byte) 2);
                    stVar2.st((byte) 1);
                }
                ix.st(stVar2, st2.optString("type"), incrementAndGet);
            }
        } catch (Throwable unused3) {
        }
    }
}
