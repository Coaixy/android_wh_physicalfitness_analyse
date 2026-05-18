package com.byazt.ye;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.oeb.t;
import com.byazt.os.ix;
import com.byazt.un.mi;
import com.igexin.push.core.b;
import com.umeng.analytics.pro.bm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2172, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.of.st {
    public final Map<String, com.byazt.av.st> eb;
    public final List<String> re;

    public st(Context context, ix ixVar, com.byazt.dbo.st stVar) {
        super(context, ixVar, stVar);
        this.eb = new HashMap();
        this.re = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        for (Map.Entry<String, com.byazt.av.st> entry : this.eb.entrySet()) {
            if (TextUtils.equals(entry.getKey(), "d_i0")) {
                JSONObject ix = entry.getValue().ix();
                mi mi = t.mi();
                if (mi != null && ix != null) {
                    JSONObject optJSONObject = ix.optJSONObject("data");
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        arrayList.add(keys.next());
                    }
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    int[] iArr = new int[strArr.length];
                    for (int i = 0; i < strArr.length; i++) {
                        iArr[i] = optJSONObject.optInt(strArr[i]);
                    }
                    mi.st(strArr, iArr, false);
                    return;
                }
            }
        }
    }

    public void ix() {
        if (this.st.size() <= 0) {
            com.byazt.ae.st.st("__kite", "return");
            return;
        }
        for (int i = 0; i < this.st.size(); i++) {
            try {
                com.byazt.av.st stVar = this.st.get(i).get();
                this.eb.put(stVar.st(), stVar);
                if (com.byazt.ae.st.ix()) {
                    com.byazt.ae.st.st("__kite", "result: ".concat(String.valueOf(stVar)));
                }
            } catch (Exception e) {
                com.byazt.ae.st.k("__kite", "error " + e.getMessage());
            }
        }
    }

    @Override // com.byazt.of.st
    public List<String> st() {
        this.re.add("d_i0");
        this.re.add("d_a0");
        return this.re;
    }

    public void st(final JSONObject jSONObject, final String str) {
        com.byazt.ae.st.st("__kite", "doReport");
        com.byazt.tyi.st.st().postDelayed(new Runnable() { // from class: com.byazt.ye.st.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ae.st.st("__kite", "run()");
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject st = t.st(jSONObject, str);
                    String st2 = st.this.l.st("d_data");
                    if (TextUtils.isEmpty(st2)) {
                        JSONObject jSONObject3 = new JSONObject();
                        String ix = t.ix(st);
                        jSONObject3.putOpt("header", ix);
                        if (com.byazt.ae.st.ix()) {
                            com.byazt.ae.st.st("__kite", "config 请求header进行sword加密：加密内容：".concat(String.valueOf(st)));
                            com.byazt.ae.st.st("__kite", "config 请求header进行sword加密：加密结果：".concat(String.valueOf(ix)));
                        }
                        jSONObject3.putOpt("fetch_config", Boolean.TRUE);
                        jSONObject3.putOpt("client_time", Long.valueOf(System.currentTimeMillis() / 1000));
                        jSONObject2 = com.byazt.mxa.st.st(st.this.ix, jSONObject3, st.this.st(st));
                        com.byazt.ae.st.st("__kite", "config from server.");
                    } else {
                        jSONObject2.putOpt("message", b.B);
                        jSONObject2.putOpt("data", st2);
                        com.byazt.ae.st.st("__kite", "config from cache");
                    }
                    if (com.byazt.ae.st.ix()) {
                        com.byazt.ae.st.st("__kite", "config: ".concat(String.valueOf(jSONObject2)));
                    }
                    st.this.k.st(jSONObject2);
                    st.this.st(5L);
                    st.this.ix();
                    st.this.l();
                    st.this.ix(st);
                } catch (Exception e) {
                    com.byazt.ae.st.k("__kite", "error " + e.getMessage());
                }
            }
        }, this.k.l());
    }

    public void st(long j) {
        Map<String, JSONObject> st = this.k.st();
        if (st.isEmpty()) {
            com.byazt.ae.st.st("__kite", "map is empty");
        } else {
            st(st, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final JSONObject jSONObject) {
        if (this.eb.size() <= 0) {
            return;
        }
        final JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, com.byazt.av.st> entry : this.eb.entrySet()) {
            try {
                JSONObject ix = entry.getValue().ix();
                jSONObject2.putOpt(entry.getKey(), t.ix(ix));
                if (com.byazt.ae.st.ix()) {
                    com.byazt.ae.st.st("__kite", "report 请求data中的字段进行sword加密：加密内容：".concat(String.valueOf(ix)));
                }
            } catch (JSONException e) {
                com.byazt.ae.st.k("__kite", "error " + e.getMessage());
            }
        }
        com.byazt.tyi.st.st(new Runnable() { // from class: com.byazt.ye.st.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject.putOpt(bm.ai, Build.MODEL);
                    jSONObject.putOpt("device_platform", "android");
                    jSONObject3.putOpt("header", t.ix(jSONObject));
                    if (com.byazt.ae.st.ix()) {
                        com.byazt.ae.st.st("__kite", "report 请求header进行sword加密：加密内容：" + jSONObject);
                    }
                    jSONObject3.putOpt("client_time", Long.valueOf(System.currentTimeMillis() / 1000));
                    jSONObject3.putOpt("data", jSONObject2);
                    jSONObject3.putOpt("version", Integer.valueOf(st.this.k.ix()));
                } catch (Exception e2) {
                    com.byazt.ae.st.st("__kite", "error: " + e2.getMessage());
                }
                JSONObject st = com.byazt.mxa.st.st(st.this.ix, jSONObject3, st.this.st(jSONObject));
                if (com.byazt.ae.st.ix()) {
                    com.byazt.ae.st.l("__kite", "response:".concat(String.valueOf(st)));
                }
                st.this.k.ix(st);
            }
        });
    }
}
