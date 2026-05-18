package com.byazt.hd;

import android.text.TextUtils;
import com.umeng.analytics.pro.bm;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 874, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class p {
    public static volatile p ix;
    public Map<Integer, Map<String, Object>> eb;
    public st st;
    public Map<Integer, JSONObject> l = new ConcurrentHashMap(1);
    public boolean k = false;

    public interface st {
        void st(int i, Map<String, Object> map);
    }

    public static p st() {
        if (ix == null) {
            synchronized (p.class) {
                try {
                    if (ix == null) {
                        ix = new p();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public void ix(int i) {
        if (i == 0) {
            return;
        }
        try {
            Map<Integer, JSONObject> map = this.l;
            if (map != null) {
                if (map.size() > 20) {
                    this.l.clear();
                } else {
                    this.l.remove(Integer.valueOf(i));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void l(int i) {
        if (this.k && i != 0) {
            try {
                this.eb.remove(Integer.valueOf(i));
            } catch (Throwable unused) {
            }
        }
    }

    public void st(int i, int i2) {
        if (i == 0) {
            return;
        }
        try {
            JSONObject jSONObject = this.l.get(Integer.valueOf(i));
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                this.l.put(Integer.valueOf(i), jSONObject);
            }
            jSONObject.put("click_calculation_type", i2);
            jSONObject.put("click_calculation_time", System.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    public JSONObject st(int i) {
        Map<Integer, JSONObject> map;
        if (i == 0 || (map = this.l) == null) {
            return null;
        }
        return map.get(Integer.valueOf(i));
    }

    public void st(boolean z) {
        this.k = z;
        if (z && this.eb == null) {
            this.eb = new ConcurrentHashMap();
        }
    }

    public void st(int i, int i2, float[] fArr) {
        if (!this.k || i == 0 || this.st == null) {
            return;
        }
        try {
            Map<String, Object> map = this.eb.get(Integer.valueOf(i));
            if (map == null) {
                return;
            }
            HashMap hashMap = new HashMap(map);
            hashMap.put("hashcode", Integer.valueOf(i));
            hashMap.put("type", Integer.valueOf(i2));
            if (i2 == 1) {
                hashMap.put("x", Float.valueOf(fArr[0]));
                hashMap.put("y", Float.valueOf(fArr[1]));
                hashMap.put(bm.aH, Float.valueOf(fArr[2]));
            } else {
                hashMap.put("x", Double.valueOf(Math.toDegrees(fArr[0])));
                hashMap.put("y", Double.valueOf(Math.toDegrees(fArr[1])));
                hashMap.put(bm.aH, Double.valueOf(Math.toDegrees(fArr[2])));
            }
            this.st.st(i, hashMap);
        } catch (Exception unused) {
        }
    }

    public void st(int i, String str, Object obj) {
        if (!this.k || i == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Map<String, Object> map = this.eb.get(Integer.valueOf(i));
            if (map == null) {
                map = new ConcurrentHashMap<>();
                this.eb.put(Integer.valueOf(i), map);
            }
            map.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    public void st(st stVar) {
        this.st = stVar;
    }
}
