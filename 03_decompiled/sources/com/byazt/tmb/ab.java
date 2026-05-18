package com.byazt.tmb;

import com.cdo.oaps.ad.OapsKey;
import com.obs.services.internal.Constants;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ab {
    public static final Set<l> ix = new CopyOnWriteArraySet();
    public static boolean st = false;
    public static final Object l = new Object();

    @com.byazt.od.st(st = {0, 1, 167, 956})
    public static class ix {
        public final String eb;
        public final String ix;
        public final String k;
        public final String l;
        public final String re;
        public final long st;

        public ix(JSONObject jSONObject) {
            this.st = jSONObject.optLong(OapsKey.KEY_SIZE, 0L);
            this.ix = jSONObject.optString("md5");
            this.l = jSONObject.optString("content_hash");
            this.k = jSONObject.optString("url");
            this.eb = jSONObject.optString("mime_type");
            this.re = jSONObject.optString("file_name");
        }

        public String ix() {
            return this.re;
        }

        public JSONObject l() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(OapsKey.KEY_SIZE, this.st);
                jSONObject.put("md5", this.ix);
                jSONObject.put("content_hash", this.l);
                jSONObject.put("mime_type", this.eb);
                jSONObject.put("file_name", this.re);
                jSONObject.put("url", this.k);
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
            return jSONObject;
        }

        public String st() {
            return this.eb;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 2080})
    public static class k {
        public final String ix;
        public final List<ix> l = new ArrayList();
        public final String st;

        public k(JSONObject jSONObject) {
            this.st = jSONObject.optString("resource_url");
            this.ix = jSONObject.optString("content_hash");
            JSONArray optJSONArray = jSONObject.optJSONArray("channel_resource_list");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        this.l.add(new ix(optJSONObject));
                    }
                }
            }
        }

        public String ix() {
            return this.ix;
        }

        public JSONObject k() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("resource_url", this.st);
                jSONObject.put("content_hash", this.ix);
                JSONArray jSONArray = new JSONArray();
                Iterator<ix> it = this.l.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().l());
                }
                jSONObject.put("channel_resource_list", jSONArray);
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
            return jSONObject;
        }

        public List<ix> l() {
            return this.l;
        }

        public String st() {
            return this.st;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 2079})
    public static class l {
        public final String ix;
        public final List<k> l = new ArrayList();
        public final String st;

        public l(JSONObject jSONObject) {
            this.st = jSONObject.optString("channel");
            this.ix = jSONObject.optString(Constants.ObsRequestParams.PREFIX);
            JSONArray optJSONArray = jSONObject.optJSONArray("resource");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        this.l.add(new k(optJSONObject));
                    }
                }
            }
        }

        public JSONObject eb() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("channel", this.st);
                jSONObject.put(Constants.ObsRequestParams.PREFIX, this.ix);
                JSONArray jSONArray = new JSONArray();
                Iterator<k> it = this.l.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().k());
                }
                jSONObject.put("resource", jSONArray);
            } catch (JSONException e) {
                com.byazt.hd.ax.st(e);
            }
            return jSONObject;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                l lVar = (l) obj;
                if (!Objects.equals(this.st, lVar.st) || !Objects.equals(this.ix, lVar.ix)) {
                    return false;
                }
                k l = l();
                k l2 = lVar.l();
                if (l != null && l2 != null) {
                    return Objects.equals(l.st(), l2.st()) && Objects.equals(l.ix(), l2.ix());
                }
                if (l == l2) {
                    return true;
                }
            }
            return false;
        }

        public List<k> getResources() {
            return this.l;
        }

        public int hashCode() {
            String str = this.st;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.ix;
            int hashCode2 = hashCode + (str2 != null ? str2.hashCode() : 0);
            k l = l();
            if (l == null) {
                return hashCode2;
            }
            String st = l.st();
            String ix = l.ix();
            return (((hashCode2 * 31) + (st != null ? st.hashCode() : 0)) * 31) + (ix != null ? ix.hashCode() : 0);
        }

        public String k() {
            String str = this.st;
            if (l() == null) {
                return str;
            }
            return str + "$" + com.byazt.hd.re.ix(l().ix());
        }

        public k l() {
            if (this.l.isEmpty()) {
                return null;
            }
            return this.l.get(0);
        }

        public String ix() {
            return this.ix;
        }

        public String st() {
            return this.st;
        }
    }

    public interface st {
        void ix(l lVar);

        void st(l lVar);
    }

    private static void ix(JSONObject jSONObject, final st stVar) {
        if (st) {
            final HashSet hashSet = new HashSet();
            String str = "h5_cache_resources";
            JSONArray optJSONArray = jSONObject.optJSONArray("h5_cache_resources");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        hashSet.add(new l(optJSONObject));
                    }
                }
            }
            com.byazt.nf.mi.st(new com.byazt.id.lg(str) { // from class: com.byazt.tmb.ab.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.iv.rt.st().st(hashSet, stVar);
                }
            });
        }
    }

    private static void l(com.byazt.yk.l lVar) {
        JSONArray jSONArray = new JSONArray();
        final JSONObject jSONObject = new JSONObject();
        try {
            Set<l> set = ix;
            jSONObject.put("res_length", set.size());
            JSONArray jSONArray2 = new JSONArray();
            for (l lVar2 : set) {
                jSONArray.put(lVar2.eb());
                StringBuilder sb = new StringBuilder();
                sb.append(lVar2.st);
                sb.append("$");
                sb.append(lVar2.ix);
                sb.append("$");
                sb.append(lVar2.l() == null ? "" : lVar2.l().st());
                jSONArray2.put(sb.toString());
            }
            jSONObject.put("res_infos", jSONArray2);
            com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.ab.2
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() {
                    com.byazt.ir.ix st2 = com.byazt.ir.ix.ix().st("h5_resource_report");
                    st2.ix(jSONObject.toString());
                    return st2;
                }
            }, "h5_resource_report");
            lVar.put("h5_cache_resources", jSONArray.toString());
        } catch (OutOfMemoryError e) {
            com.byazt.vl.ax.st().st("h5_resource_oom", jSONObject, e);
        } catch (JSONException unused) {
        }
    }

    public static void st(JSONObject jSONObject, st stVar) {
        if (jSONObject == null) {
            return;
        }
        com.byazt.iv.rt.st().st(stVar);
        st = jSONObject.optBoolean("h5_cache_resources_enable", false);
        ix(jSONObject, stVar);
    }

    public static Set<l> st() {
        return ix;
    }

    public static void st(com.byazt.yk.l lVar) {
        synchronized (l) {
            try {
                st = lVar.get("h5_cache_resources_enable", false);
                JSONArray jSONArray = new JSONArray(lVar.get("h5_cache_resources", ""));
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        ix.add(new l(optJSONObject));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void ix(com.byazt.yk.l lVar) {
        lVar.put("h5_cache_resources_enable", st);
    }

    public static void ix(com.byazt.yk.l lVar, l lVar2) {
        synchronized (l) {
            ix.remove(lVar2);
            l(lVar);
        }
    }

    public static void st(com.byazt.yk.l lVar, l lVar2) {
        synchronized (l) {
            ix.add(lVar2);
            l(lVar);
        }
    }
}
