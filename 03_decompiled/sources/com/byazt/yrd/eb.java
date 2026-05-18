package com.byazt.yrd;

import com.byazt.cvx.t;
import com.cdo.oaps.ad.OapsKey;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 156, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public ix ax;
    public String dm;
    public int eb = 15;
    public String ek;
    public st ix;
    public int k;
    public int l;
    public int lg;
    public String m;
    public String mi;
    public int re;
    public String sl;
    public boolean st;
    public String t;
    public long v;

    @com.byazt.od.st(st = {0, 1, 156, 789})
    public static class ix {
        public String ix;
        public int st;

        public void st(int i) {
            this.st = i;
        }

        public void st(String str) {
            this.ix = str;
        }
    }

    @com.byazt.od.st(st = {0, 1, 156, 163})
    public static class st {
        public String dm;
        public String eb;
        public String ix;
        public long k;
        public long l;
        public String lg;
        public String m;
        public List<C0323st> mi;
        public String re;
        public String sl;
        public String st;
        public String v;

        @com.byazt.od.st(st = {0, 1, 156, 780})
        /* renamed from: com.byazt.yrd.eb$st$st, reason: collision with other inner class name */
        public static class C0323st {
            public String ix;
            public String st;

            public void ix(String str) {
                this.ix = str;
            }

            public void st(String str) {
                this.st = str;
            }
        }

        public void dm(String str) {
            this.v = str;
        }

        public void eb(String str) {
            this.dm = str;
        }

        public void ix(String str) {
            this.ix = str;
        }

        public void k(String str) {
            this.re = str;
        }

        public void l(String str) {
            this.eb = str;
        }

        public void lg(String str) {
            this.sl = str;
        }

        public void mi(String str) {
            this.m = str;
        }

        public void re(String str) {
            this.lg = str;
        }

        public void st(String str) {
            this.st = str;
        }

        public void ix(long j) {
            this.k = j;
        }

        public void st(long j) {
            this.l = j;
        }

        public void st(List<C0323st> list) {
            this.mi = list;
        }
    }

    public static eb mi(String str) {
        eb ebVar = new eb();
        try {
            JSONObject jSONObject = new JSONObject(str);
            st st2 = st(jSONObject);
            ix ix2 = ix(jSONObject);
            ebVar.st(st2);
            ebVar.st(ix2);
            ebVar.st(jSONObject.optInt("show_auth", 0) == 1);
            ebVar.st(jSONObject.optInt("download_permit"));
            ebVar.ix(jSONObject.optInt("appstore_permit"));
            ebVar.l(jSONObject.optInt("market_online_status", 15));
            ebVar.k(jSONObject.optInt("hijack_permit"));
            ebVar.st(jSONObject.optString("package_name"));
            ebVar.ix(jSONObject.optString("hijack_url"));
            ebVar.eb(jSONObject.optInt("code"));
            ebVar.l(jSONObject.optString("message"));
            ebVar.st(jSONObject.optLong("request_duration", 0L));
            ebVar.k(jSONObject.optString("back_web_url"));
            ebVar.eb(jSONObject.optString("hw_app_id"));
            ebVar.re(jSONObject.optString("deep_link"));
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "ComplianceResult fromJson");
        }
        return ebVar;
    }

    public void eb(int i) {
        this.lg = i;
    }

    public void ix(int i) {
        this.k = i;
    }

    public void k(int i) {
        this.re = i;
    }

    public void l(int i) {
        this.eb = i;
    }

    public void re(String str) {
        this.t = str;
    }

    public void st(boolean z) {
        this.st = z;
    }

    public String toString() {
        return st(this);
    }

    public void eb(String str) {
        this.sl = str;
    }

    public void ix(String str) {
        this.dm = str;
    }

    public void k(String str) {
        this.ek = str;
    }

    public void l(String str) {
        this.m = str;
    }

    public void st(st stVar) {
        this.ix = stVar;
    }

    private static JSONArray l(st stVar) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        List<st.C0323st> list = stVar.mi;
        if (list != null && list.size() > 0) {
            for (st.C0323st c0323st : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("permission_name", c0323st.st);
                jSONObject.putOpt("permission_desc", c0323st.ix);
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public String ix() {
        return this.t;
    }

    public void st(int i) {
        this.l = i;
    }

    private static JSONObject ix(st stVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (stVar != null) {
            jSONObject.putOpt("app_name", stVar.st);
            jSONObject.putOpt(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, stVar.ix);
            jSONObject.putOpt("update_time", Long.valueOf(stVar.l));
            jSONObject.putOpt(OapsKey.KEY_SIZE, Long.valueOf(stVar.k));
            jSONObject.putOpt("developer_name", stVar.eb);
            jSONObject.putOpt("policy_url", stVar.lg);
            jSONObject.putOpt("icon_url", stVar.m);
            jSONObject.putOpt("download_url", stVar.v);
            jSONObject.putOpt("permissions", l(stVar));
            jSONObject.putOpt("permission_classify_url", stVar.dm);
            jSONObject.putOpt("desc_url", stVar.sl);
        }
        return jSONObject;
    }

    public void st(String str) {
        this.mi = str;
    }

    public int st() {
        return this.lg;
    }

    public void st(long j) {
        this.v = j;
    }

    public void st(ix ixVar) {
        this.ax = ixVar;
    }

    public static String st(eb ebVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_auth", Integer.valueOf(ebVar.st ? 1 : 0));
            jSONObject.putOpt("download_permit", Integer.valueOf(ebVar.l));
            jSONObject.putOpt("appstore_permit", Integer.valueOf(ebVar.k));
            jSONObject.putOpt("market_online_status", Integer.valueOf(ebVar.eb));
            jSONObject.putOpt("hijack_permit", Integer.valueOf(ebVar.re));
            jSONObject.putOpt("package_name", ebVar.mi);
            jSONObject.putOpt("hijack_url", ebVar.dm);
            jSONObject.putOpt("code", Integer.valueOf(ebVar.lg));
            jSONObject.putOpt("message", ebVar.m);
            jSONObject.putOpt("request_duration", Long.valueOf(ebVar.v));
            jSONObject.putOpt("auth_info", ix(ebVar.ix));
            jSONObject.putOpt("status", ix(ebVar.ax));
            jSONObject.putOpt("back_web_url", ebVar.ek);
            jSONObject.putOpt("hw_app_id", ebVar.sl);
            jSONObject.putOpt("deep_link", ebVar.t);
        } catch (JSONException e) {
            com.byazt.uzz.l.st().st(e, "ComplianceResult toJson");
        }
        return jSONObject.toString();
    }

    private static ix ix(JSONObject jSONObject) {
        ix ixVar = new ix();
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("status");
            if (optJSONObject != null) {
                ixVar.st(optJSONObject.optInt("status"));
                ixVar.st(optJSONObject.optString("message"));
            }
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "ComplianceResult getStatus");
        }
        return ixVar;
    }

    private static JSONObject ix(ix ixVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (ixVar != null) {
            jSONObject.putOpt("status", Integer.valueOf(ixVar.st));
            jSONObject.putOpt("message", ixVar.ix);
        }
        return jSONObject;
    }

    private static st st(JSONObject jSONObject) {
        st stVar = new st();
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("auth_info");
            if (optJSONObject != null) {
                stVar.st(optJSONObject.optString("app_name"));
                stVar.ix(optJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME));
                stVar.st(t.st(optJSONObject, "update_time"));
                stVar.ix(t.st(optJSONObject, OapsKey.KEY_SIZE));
                stVar.l(optJSONObject.optString("developer_name"));
                stVar.k(optJSONObject.optString("package_name"));
                JSONArray optJSONArray = optJSONObject.optJSONArray("permissions");
                if (optJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    st(optJSONArray, arrayList);
                    stVar.st(arrayList);
                }
                stVar.eb(optJSONObject.optString("permission_classify_url"));
                stVar.re(optJSONObject.optString("policy_url"));
                stVar.mi(optJSONObject.optString("icon_url"));
                stVar.dm(optJSONObject.optString("download_url"));
                stVar.lg(optJSONObject.optString("desc_url"));
            }
        } catch (Exception e) {
            com.byazt.uzz.l.st().st(e, "ComplianceResult getAuthInfo");
        }
        return stVar;
    }

    private static void st(JSONArray jSONArray, List<st.C0323st> list) {
        if (jSONArray == null || list == null) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                st.C0323st c0323st = new st.C0323st();
                c0323st.st(optJSONObject.optString("permission_name"));
                c0323st.ix(optJSONObject.optString("permission_desc"));
                list.add(c0323st);
            }
        }
    }
}
