package com.byazt.ytr;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.eox.dm;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.juy.l;
import com.byazt.yon.DownloadInfo;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 861, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Boolean eb;
    public static JSONObject k;
    public static JSONObject l;
    public static st mi;
    public static boolean re;
    public final JSONObject dm;
    public final JSONObject lg;
    public final Boolean m;
    public int v;
    public static final dm<Integer, st> st = new dm<>(16, 16);
    public static final st ix = new st(null);

    static {
        st();
    }

    private st(JSONObject jSONObject) {
        Boolean bool;
        this.dm = jSONObject;
        JSONObject jSONObject2 = null;
        r0 = null;
        r0 = null;
        Boolean bool2 = null;
        if (jSONObject == null || re("bugfix")) {
            bool = null;
        } else {
            JSONObject optJSONObject = jSONObject.optJSONObject("bugfix");
            if (optJSONObject != null && optJSONObject.has("default") && !re("default")) {
                bool2 = Boolean.valueOf(optJSONObject.optInt("default", 0) == 1);
            }
            Boolean bool3 = bool2;
            jSONObject2 = optJSONObject;
            bool = bool3;
        }
        this.lg = jSONObject2;
        this.m = bool;
    }

    @NonNull
    public static JSONObject ix() {
        return l.mp();
    }

    @NonNull
    public static st l() {
        return ix;
    }

    public static boolean re(String str) {
        JSONObject jSONObject = l;
        return jSONObject != null && jSONObject.optInt(str, 0) == 1;
    }

    public static void st() {
        Boolean bool;
        JSONObject mp = l.mp();
        re = mp.optInt("disable_task_setting", 0) == 1;
        l = mp.optJSONObject("disabled_task_keys");
        JSONObject optJSONObject = mp.optJSONObject("bugfix");
        if (optJSONObject == null || !optJSONObject.has("default")) {
            bool = null;
        } else {
            bool = Boolean.valueOf(optJSONObject.optInt("default", 0) == 1);
        }
        k = optJSONObject;
        eb = bool;
    }

    public JSONArray eb(String str) {
        JSONObject jSONObject = this.dm;
        return (jSONObject == null || !jSONObject.has(str) || re(str)) ? ix().optJSONArray(str) : this.dm.optJSONArray(str);
    }

    public JSONObject k(String str) {
        JSONObject jSONObject = this.dm;
        return (jSONObject == null || !jSONObject.has(str) || re(str)) ? ix().optJSONObject(str) : this.dm.optJSONObject(str);
    }

    public boolean ix(String str, boolean z) {
        if (this.lg != null && !re(str)) {
            if (this.lg.has(str)) {
                return this.lg.optInt(str, z ? 1 : 0) == 1;
            }
            Boolean bool = this.m;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        JSONObject jSONObject = k;
        if (jSONObject != null) {
            if (jSONObject.has(str)) {
                return k.optInt(str, z ? 1 : 0) == 1;
            }
            Boolean bool2 = eb;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
        }
        return z;
    }

    public String l(String str) {
        return st(str, "");
    }

    private static st l(int i) {
        DownloadInfo downloadInfo;
        if (re) {
            return ix;
        }
        Context zw = l.zw();
        if (zw != null && (downloadInfo = Downloader.getInstance(zw).getDownloadInfo(i)) != null) {
            return ix(downloadInfo);
        }
        return ix;
    }

    public static void st(String str, boolean z) {
        try {
            if (k == null) {
                k = new JSONObject();
            }
            k.put(str, z ? 1 : 0);
        } catch (JSONException unused) {
        }
    }

    @NonNull
    public static st st(int i) {
        return st(i, (DownloadInfo) null);
    }

    public int ix(String str) {
        return st(str, 0);
    }

    public static void ix(int i) {
        st stVar = mi;
        if (stVar != null && stVar.v == i) {
            mi = null;
        }
        dm<Integer, st> dmVar = st;
        synchronized (dmVar) {
            dmVar.remove(Integer.valueOf(i));
        }
    }

    @NonNull
    public static st st(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return ix;
        }
        return st(downloadInfo.getId(), downloadInfo);
    }

    private static st st(int i, DownloadInfo downloadInfo) {
        st stVar;
        st stVar2 = mi;
        if (stVar2 != null && stVar2.v == i) {
            return stVar2;
        }
        dm<Integer, st> dmVar = st;
        synchronized (dmVar) {
            stVar = dmVar.get(Integer.valueOf(i));
        }
        if (stVar == null) {
            stVar = downloadInfo == null ? l(i) : ix(downloadInfo);
            synchronized (dmVar) {
                dmVar.put(Integer.valueOf(i), stVar);
            }
        }
        stVar.v = i;
        mi = stVar;
        return stVar;
    }

    private static st ix(DownloadInfo downloadInfo) {
        if (re) {
            return ix;
        }
        try {
            String downloadSettingString = downloadInfo.getDownloadSettingString();
            if (!TextUtils.isEmpty(downloadSettingString)) {
                return new st(new JSONObject(downloadSettingString));
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return ix;
    }

    public boolean st(String str) {
        return ix(str, false);
    }

    public int st(String str, int i) {
        JSONObject jSONObject = this.dm;
        if (jSONObject != null && jSONObject.has(str) && !re(str)) {
            return this.dm.optInt(str, i);
        }
        return ix().optInt(str, i);
    }

    public long st(String str, long j) {
        JSONObject jSONObject = this.dm;
        if (jSONObject != null && jSONObject.has(str) && !re(str)) {
            return this.dm.optLong(str, j);
        }
        return ix().optLong(str, j);
    }

    public double st(String str, double d) {
        JSONObject jSONObject = this.dm;
        if (jSONObject != null && jSONObject.has(str) && !re(str)) {
            return this.dm.optDouble(str, d);
        }
        return ix().optDouble(str, d);
    }

    public String st(String str, String str2) {
        JSONObject jSONObject = this.dm;
        if (jSONObject != null && jSONObject.has(str) && !re(str)) {
            return this.dm.optString(str, str2);
        }
        return ix().optString(str, str2);
    }

    @NonNull
    public static st st(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject != ix() && !re) {
            st stVar = mi;
            if (stVar != null && stVar.dm == jSONObject) {
                return stVar;
            }
            dm<Integer, st> dmVar = st;
            synchronized (dmVar) {
                try {
                    for (st stVar2 : dmVar.values()) {
                        if (stVar2.dm == jSONObject) {
                            mi = stVar2;
                            return stVar2;
                        }
                    }
                    st stVar3 = new st(jSONObject);
                    mi = stVar3;
                    return stVar3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ix;
    }

    public static void st(int i, JSONObject jSONObject) {
        st stVar;
        if (jSONObject == null || jSONObject == ix() || re) {
            return;
        }
        dm<Integer, st> dmVar = st;
        synchronized (dmVar) {
            try {
                st stVar2 = mi;
                if (stVar2 != null && stVar2.dm == jSONObject) {
                    stVar2.v = i;
                } else {
                    Iterator<st> it = dmVar.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            stVar = null;
                            break;
                        }
                        stVar = it.next();
                        if (stVar.dm == jSONObject) {
                            stVar.v = i;
                            break;
                        }
                    }
                    if (stVar == null) {
                        stVar2 = new st(jSONObject);
                        stVar2.v = i;
                    } else {
                        stVar2 = stVar;
                    }
                    mi = stVar2;
                }
                st.put(Integer.valueOf(i), stVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
