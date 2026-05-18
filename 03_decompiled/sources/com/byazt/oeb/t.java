package com.byazt.oeb;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.ContainerUtils;
import com.umeng.analytics.pro.bm;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public static String st = ":push";

    public static Looper dm() {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t == null || (mp = t.mp()) == null) {
            return null;
        }
        return mp.re();
    }

    public static boolean eb() {
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t == null) {
            return false;
        }
        return t.c();
    }

    public static boolean ix() {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t == null || (mp = t.mp()) == null) {
            return false;
        }
        return mp.l();
    }

    public static boolean k() {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t == null || (mp = t.mp()) == null) {
            return false;
        }
        return mp.k();
    }

    public static String l() {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        return (t == null || (mp = t.mp()) == null) ? "" : mp.ix();
    }

    public static com.byazt.un.mi mi() {
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t == null) {
            return null;
        }
        return t.mp();
    }

    public static boolean re() {
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t == null) {
            return false;
        }
        return t.f();
    }

    public static boolean st(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean st(JSONObject jSONObject, JSONObject jSONObject2) {
        return (jSONObject == null || jSONObject2 == null) ? st((Object) jSONObject, (Object) jSONObject2) : jSONObject.toString().equals(jSONObject2.toString());
    }

    public static String ix(JSONObject jSONObject) {
        try {
            byte[] bytes = jSONObject.toString().getBytes("UTF-8");
            if (bytes.length == 0) {
                return "";
            }
            return com.byakv.z.TTEncryptUtils.clientPackedBase64(bytes, bytes.length);
        } catch (Exception e) {
            com.byazt.ae.st.ix("parseEncrypt#parse error: " + e.getMessage());
            return "";
        }
    }

    public static String st(Context context) {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t != null && (mp = t.mp()) != null) {
            return mp.st(context);
        }
        return "";
    }

    public static boolean l(Context context) {
        String st2 = st(context);
        return st2 != null && st2.endsWith(st);
    }

    public static JSONObject l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        ix(jSONObject2, jSONObject);
        try {
            String st2 = com.byazt.wax.mi.st(jSONObject2.optJSONObject(a.hnadsw));
            if (TextUtils.isEmpty(st2)) {
                return jSONObject2;
            }
            jSONObject2.put(a.hnadsw, st2);
            return jSONObject2;
        } catch (Exception e) {
            m.ix(e);
            return jSONObject2;
        }
    }

    public static SharedPreferences ix(Context context) {
        return com.byazt.nt.ix.ix(context, com.byazt.gk.dm.st(), 0);
    }

    public static boolean st() {
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t != null) {
            return t.qj();
        }
        return true;
    }

    public static Looper ix(com.byazt.gk.dm dmVar) {
        com.byazt.un.dm oj;
        com.byazt.un.mi mp;
        if (dmVar == null || (oj = dmVar.oj()) == null || (mp = oj.mp()) == null) {
            return null;
        }
        return mp.re();
    }

    public static JSONObject st(JSONObject jSONObject) {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        return (t == null || (mp = t.mp()) == null) ? jSONObject : mp.st(jSONObject);
    }

    public static JSONObject ix(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            }
        } catch (JSONException e) {
            m.ix(e);
        }
        return jSONObject;
    }

    public static JSONObject st(JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("aid", com.byazt.un.st.mi());
            jSONObject2.putOpt("os", "android");
            jSONObject2.putOpt("os_version", Build.VERSION.RELEASE);
            jSONObject2.putOpt(bm.F, Build.BRAND);
            jSONObject2.putOpt(bm.ai, Build.MODEL);
            jSONObject2.putOpt("device_platform", "android");
            if (jSONObject != null) {
                jSONObject2.putOpt("app_version", jSONObject.optString("app_version"));
                if (TextUtils.isEmpty(str)) {
                    jSONObject2.putOpt("device_id", jSONObject.optString("device_id"));
                } else {
                    jSONObject2.putOpt("device_id", str);
                }
                jSONObject2.putOpt("device_model", jSONObject.optString("device_model"));
                jSONObject2.putOpt("os_api", Integer.valueOf(jSONObject.optInt("os_api")));
                jSONObject2.putOpt("display_name", jSONObject.optString("display_name"));
                jSONObject2.putOpt("package", jSONObject.optString("package"));
                jSONObject2.putOpt("rom", jSONObject.optString("rom"));
                jSONObject2.putOpt(a.k, com.byazt.xv.st.ix());
                jSONObject2.putOpt("sdk_version", jSONObject.optString(a.hnadsz));
                jSONObject2.putOpt("version_code", jSONObject.optString("version_code"));
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return jSONObject2;
    }

    public static Looper st(com.byazt.gk.dm dmVar) {
        com.byazt.un.dm oj;
        com.byazt.un.mi mp;
        if (dmVar == null || (oj = dmVar.oj()) == null || (mp = oj.mp()) == null) {
            return null;
        }
        return mp.eb();
    }

    public static String st(String str, HashMap<String, String> hashMap, String str2) {
        StringBuilder sb = new StringBuilder(str);
        for (String str3 : hashMap.keySet()) {
            String st2 = st(str3, str2);
            String str4 = hashMap.get(str3);
            String st3 = str4 != null ? st(str4, str2) : "";
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(st2);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(st3);
        }
        return sb.toString();
    }

    private static String st(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static void st(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable th) {
                m.st(th);
            }
        }
    }

    public static void st(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                m.ix(th);
            }
        }
    }

    public static String st(String str) {
        com.byazt.un.mi mp;
        com.byazt.un.dm t = com.byazt.un.st.t();
        if (t != null && (mp = t.mp()) != null) {
            return mp.st(str);
        }
        return "";
    }
}
