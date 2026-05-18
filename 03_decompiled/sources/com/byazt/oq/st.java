package com.byazt.oq;

import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public ix eb;
    public String ix;
    public List<C0243st> k;
    public String l;
    public Map<String, st> re = new ConcurrentHashMap();
    public String st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, 100})
    public static class ix {
        public String ix;
        public List<Pair<String, String>> l;
        public String st;

        public void ix(String str) {
            this.ix = str;
        }

        public String st() {
            return this.st;
        }

        public List<Pair<String, String>> ix() {
            return this.l;
        }

        public void st(String str) {
            this.st = str;
        }

        public void st(List<Pair<String, String>> list) {
            this.l = list;
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME, 230})
    /* renamed from: com.byazt.oq.st$st, reason: collision with other inner class name */
    public static class C0243st {
        public String ix;
        public int l;
        public String st;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0243st)) {
                return super.equals(obj);
            }
            String str2 = this.st;
            if (str2 != null) {
                C0243st c0243st = (C0243st) obj;
                if (str2.equals(c0243st.st()) && (str = this.ix) != null && str.equals(c0243st.ix())) {
                    return true;
                }
            }
            return false;
        }

        public String ix() {
            return this.ix;
        }

        public int l() {
            return this.l;
        }

        public String st() {
            return this.st;
        }

        public void ix(String str) {
            this.ix = str;
        }

        public void st(String str) {
            this.st = str;
        }

        public void st(int i) {
            this.l = i;
        }
    }

    public String dm() {
        JSONObject mi;
        if (!re() || (mi = mi()) == null) {
            return null;
        }
        return mi.toString();
    }

    public ix eb() {
        return this.eb;
    }

    public List<C0243st> getResources() {
        if (this.k == null) {
            this.k = new ArrayList();
        }
        return this.k;
    }

    public String ix() {
        return this.st;
    }

    public String k() {
        return this.l;
    }

    public String l() {
        return this.ix;
    }

    public JSONObject mi() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", ix());
            jSONObject.putOpt("version", l());
            jSONObject.putOpt("main", k());
            JSONArray jSONArray = new JSONArray();
            if (getResources() != null) {
                for (C0243st c0243st : getResources()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0243st.st());
                    jSONObject2.putOpt("md5", c0243st.ix());
                    jSONObject2.putOpt("level", Integer.valueOf(c0243st.l()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.re.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.re.keySet()) {
                    st stVar = this.re.get(str);
                    if (stVar != null) {
                        jSONObject3.put(str, stVar.mi());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            ix eb = eb();
            if (eb != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", eb.st);
                jSONObject4.put("md5", eb.ix);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> ix2 = eb.ix();
                if (ix2 != null) {
                    for (Pair<String, String> pair : ix2) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean re() {
        return (TextUtils.isEmpty(k()) || TextUtils.isEmpty(l()) || TextUtils.isEmpty(ix())) ? false : true;
    }

    public Map<String, st> st() {
        return this.re;
    }

    public static st k(String str) {
        if (str == null) {
            return null;
        }
        try {
            return st(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void ix(String str) {
        this.ix = str;
    }

    public void l(String str) {
        this.l = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public void st(ix ixVar) {
        this.eb = ixVar;
    }

    public void st(List<C0243st> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.k = list;
    }

    public static st st(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        st stVar = new st();
        stVar.st(jSONObject.optString("name"));
        stVar.ix(jSONObject.optString("version"));
        stVar.l(jSONObject.optString("main"));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                C0243st c0243st = new C0243st();
                c0243st.st(optJSONObject2.optString("url"));
                c0243st.ix(optJSONObject2.optString("md5"));
                c0243st.st(optJSONObject2.optInt("level"));
                arrayList.add(c0243st);
            }
        }
        stVar.st(arrayList);
        try {
            JSONObject optJSONObject3 = jSONObject.optJSONObject("engines");
            if (optJSONObject3 != null) {
                Iterator<String> keys = optJSONObject3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    st st = st(optJSONObject3.optJSONObject(next));
                    if (st != null) {
                        stVar.st().put(next, st);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (optJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            ix ixVar = new ix();
            ixVar.st(optJSONObject.optString("url"));
            ixVar.ix(optJSONObject.optString("md5"));
            JSONObject optJSONObject4 = optJSONObject.optJSONObject("map");
            if (optJSONObject4 != null) {
                Iterator<String> keys2 = optJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    arrayList2.add(new Pair<>(next2, optJSONObject4.optString(next2)));
                }
                ixVar.st(arrayList2);
            }
            stVar.st(ixVar);
        }
        if (stVar.re()) {
            return stVar;
        }
        return null;
    }
}
