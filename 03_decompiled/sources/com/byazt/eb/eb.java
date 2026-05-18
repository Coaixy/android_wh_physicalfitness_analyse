package com.byazt.eb;

import android.content.SharedPreferences;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.igexin.sdk.PushConsts;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public volatile String mi;
    public volatile String re;
    public String st;
    public volatile int l = -1;
    public volatile long k = -1;
    public volatile float eb = -1.0f;
    public volatile int dm = -1;
    public volatile int lg = -1;
    public volatile int m = -1;
    public volatile int v = -1;
    public volatile int sl = 0;
    public volatile int t = -1;
    public volatile int ax = -1;
    public volatile int ek = -1;
    public volatile SharedPreferences ix = com.byazt.nt.ix.ix(jf.getContext(), f(), 0);

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 163})
    public static class st {
        public static eb st = new eb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f() {
        return "sp_exec_getad_config_bst";
    }

    public void e() {
        try {
            SharedPreferences.Editor edit = this.ix.edit();
            edit.clear();
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public int ek() {
        if (this.ek == -1) {
            this.ek = st("splash_policy", 0);
        }
        return this.ek;
    }

    public int ax() {
        if (this.sl <= 0) {
            this.sl = st("splash_render_timeout_backup", 100);
        }
        return this.sl;
    }

    public int lg() {
        if (this.ax == -1) {
            this.ax = st("cypher_version", PushConsts.SET_FENCE_LABELS_ERROR_NULL);
        }
        return this.ax;
    }

    public boolean m() {
        return st("is_spl_cache_remove_change", false);
    }

    public int sl() {
        if (this.m == -1) {
            this.m = st("spl_thread_conf", 1);
        }
        return this.m;
    }

    public int t() {
        if (this.v == -1) {
            this.v = st("spl_common_conf", 0);
        }
        return this.v;
    }

    public int v() {
        if (this.dm == -1) {
            this.dm = st("spl_cache_conf", 14);
        }
        return this.dm;
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 789})
    public static class ix {
        public Map<String, Object> st = new HashMap();

        public ix dm(int i) {
            if (eb.st().t == i) {
                return this;
            }
            eb.st().t = i;
            this.st.put("dl_storage_internal", Integer.valueOf(i));
            return this;
        }

        public ix eb(int i) {
            if (eb.st().v == i) {
                return this;
            }
            eb.st().v = i;
            this.st.put("spl_common_conf", Integer.valueOf(i));
            return this;
        }

        public ix ix(String str) {
            if (str != null && str.equals(eb.st().mi)) {
                return this;
            }
            eb.st().mi = str;
            Map<String, Object> map = this.st;
            if (str == null) {
                str = "";
            }
            map.put("ab_test_param", str);
            return this;
        }

        public ix k(int i) {
            if (eb.st().m == i) {
                return this;
            }
            this.st.put("spl_thread_conf", Integer.valueOf(i));
            return this;
        }

        public ix l(int i) {
            if (eb.st().dm == i) {
                return this;
            }
            eb.st().dm = i;
            this.st.put("spl_cache_conf", Integer.valueOf(i));
            return this;
        }

        public ix mi(int i) {
            if (eb.st().sl == i) {
                return this;
            }
            eb.st().sl = i;
            this.st.put("splash_render_timeout_backup", Integer.valueOf(i));
            return this;
        }

        public ix re(int i) {
            if (eb.st().lg == i) {
                return this;
            }
            eb.st().lg = i;
            this.st.put("spl_cache_expired", Integer.valueOf(i));
            return this;
        }

        public ix st(long j) {
            if (eb.st().k == j) {
                return this;
            }
            eb.st().k = j;
            this.st.put("duration", Long.valueOf(j));
            return this;
        }

        public ix ix(int i) {
            if (eb.st().ax == i) {
                return this;
            }
            eb.st().ax = i;
            this.st.put("cypher_version", Integer.valueOf(i));
            return this;
        }

        public ix l(String str) {
            if (str != null && str.equals(eb.st().st)) {
                return this;
            }
            eb.st().st = str;
            Map<String, Object> map = this.st;
            if (str == null) {
                str = "";
            }
            map.put("drop_cache_black_conf", str);
            return this;
        }

        public ix st(int i) {
            if (eb.st().l == i) {
                return this;
            }
            eb.st().l = i;
            this.st.put("max", Integer.valueOf(i));
            return this;
        }

        public ix st(float f) {
            if (eb.st().eb == f) {
                return this;
            }
            eb.st().eb = f;
            this.st.put("aggMultiple", Float.valueOf(f));
            return this;
        }

        public ix st(String str) {
            if (str != null && str.equals(eb.st().re)) {
                return this;
            }
            eb.st().re = str;
            Map<String, Object> map = this.st;
            if (str == null) {
                str = "";
            }
            map.put("ab_test_version", str);
            return this;
        }

        public ix st(boolean z) {
            this.st.put("is_spl_cache_remove_change", Boolean.valueOf(z));
            return this;
        }

        public ix st(JSONObject jSONObject) {
            int optInt;
            if (jSONObject == null || eb.st().ek == (optInt = jSONObject.optInt("splash_policy", 0))) {
                return this;
            }
            eb.st().ek = optInt;
            this.st.put("splash_policy", Integer.valueOf(optInt));
            return this;
        }

        public void st() {
            try {
                if (!l.st().ix()) {
                    SharedPreferences.Editor edit = eb.st().ix.edit();
                    for (Map.Entry<String, Object> entry : this.st.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            edit.putBoolean(key, ((Boolean) value).booleanValue());
                        } else if (value instanceof Long) {
                            edit.putLong(key, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            edit.putFloat(key, ((Float) value).floatValue());
                        } else if (value instanceof Integer) {
                            edit.putInt(key, ((Integer) value).intValue());
                        } else if (value instanceof String) {
                            edit.putString(key, (String) value);
                        }
                    }
                    edit.commit();
                    return;
                }
                String f = eb.f();
                for (Map.Entry<String, Object> entry2 : this.st.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Boolean) {
                        com.byazt.xz.ix.st(f, key2, (Boolean) value2);
                    } else if (value2 instanceof Long) {
                        com.byazt.xz.ix.st(f, key2, (Long) value2);
                    } else if (value2 instanceof Float) {
                        com.byazt.xz.ix.st(f, key2, (Float) value2);
                    } else if (value2 instanceof Integer) {
                        com.byazt.xz.ix.st(f, key2, (Integer) value2);
                    } else if (value2 instanceof String) {
                        com.byazt.xz.ix.st(f, key2, (String) value2);
                    }
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public boolean dm() {
        if (this.t == -1) {
            this.t = st("dl_storage_internal", 1);
        }
        return this.t == 1;
    }

    public String eb() {
        if (this.re == null) {
            this.re = ix("ab_test_version", "");
        }
        return this.re;
    }

    public float k() {
        if (this.eb == -1.0f) {
            this.eb = st("aggMultiple", -1.0f);
        }
        return this.eb;
    }

    public int l() {
        if (this.l == -1) {
            this.l = st("max", 50);
        }
        return this.l;
    }

    public void mi() {
        this.mi = "";
        this.re = "";
        st("ab_test_version", "");
        st("ab_test_param", "");
    }

    public String re() {
        if (this.mi == null) {
            this.mi = ix("ab_test_param", "");
        }
        return this.mi;
    }

    public long ix() {
        if (this.k == -1) {
            this.k = st("duration", 10000L);
        }
        return this.k;
    }

    public static eb st() {
        return st.st;
    }

    public String ix(String str, String str2) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.ix(f(), str, str2);
            }
            return this.ix.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public boolean st(String str, boolean z) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st(f(), str, z);
            }
            return this.ix.getBoolean(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public long st(String str, long j) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st(f(), str, j);
            }
            return this.ix.getLong(str, j);
        } catch (Throwable unused) {
            return j;
        }
    }

    public float st(String str, float f) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st(f(), str, f);
            }
            return this.ix.getFloat(str, f);
        } catch (Throwable unused) {
            return f;
        }
    }

    public int st(String str, int i) {
        try {
            if (l.st().ix()) {
                return com.byazt.xz.ix.st(f(), str, i);
            }
            return this.ix.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public void st(String str, String str2) {
        try {
            if (l.st().ix()) {
                com.byazt.xz.ix.st(f(), str, str2);
                return;
            }
            SharedPreferences.Editor edit = this.ix.edit();
            edit.putString(str, str2);
            edit.apply();
        } catch (Throwable unused) {
        }
    }
}
