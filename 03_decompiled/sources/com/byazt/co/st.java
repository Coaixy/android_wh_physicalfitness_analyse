package com.byazt.co;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.byakv.z.TTEncryptUtils;
import com.byazt.hd.ax;
import com.byazt.oeb.l;
import com.byazt.oeb.t;
import com.efs.sdk.base.Constants;
import com.igexin.push.core.b;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1264, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile int dm;
    public static volatile boolean lg;
    public static volatile boolean re;
    public static JSONObject st;
    public static final String[] k = {"GET", "POST"};
    public static final String[] eb = {"aid", "app_version", "tt_data"};
    public static final String[] ix = {"aid", "version_code", "ab_client", "ab_version", "ab_feature", "ab_group", "iid", "device_platform"};
    public static final String[] l = {"tt_data", "device_platform"};
    public static Object mi = new Object();

    private static void ix(Context context) {
        if (lg || context == null) {
            return;
        }
        synchronized (mi) {
            try {
                SharedPreferences.Editor edit = t.ix(context).edit();
                if (dm > 2) {
                    dm -= 2;
                } else {
                    dm = 0;
                }
                edit.putInt("app_log_encrypt_faild_count", dm);
                edit.apply();
                lg = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static JSONObject l(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String st2 = st(1, str, null, l.st(jSONObject.toString()));
        if (st2 != null) {
            try {
                jSONObject2 = new JSONObject(st2);
            } catch (JSONException e) {
                ax.st(e);
            }
            if (jSONObject2 == null && "success".equals(jSONObject2.optString("message", ""))) {
                return jSONObject2.optJSONObject("data");
            }
            return null;
        }
        jSONObject2 = null;
        if (jSONObject2 == null) {
        }
        return null;
    }

    public static boolean st(int i) {
        return i >= 500 && i < 600;
    }

    private static String st(String str) {
        if (TextUtils.isEmpty(str) || !com.byazt.un.st.dm()) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String query = parse.getQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : eb) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        for (Pair pair : arrayList) {
            buildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        buildUpon.appendQueryParameter("tt_info", new String(Base64.encode(l.st(query), 8)));
        return buildUpon.build().toString();
    }

    public static JSONObject ix(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        HashMap hashMap = new HashMap(2);
        if (com.byazt.un.st.dm()) {
            hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            hashMap.put("Content-Type", "application/json; charset=utf-8");
        }
        String st2 = st(1, str, hashMap, l.st(jSONObject.toString()));
        if (st2 != null) {
            try {
                jSONObject2 = new JSONObject(st2);
            } catch (JSONException e) {
                ax.st(e);
            }
            if (jSONObject2 == null && "ss_app_log".equals(jSONObject2.optString("magic_tag", ""))) {
                return jSONObject2.optJSONObject(b.X);
            }
            return null;
        }
        jSONObject2 = null;
        if (jSONObject2 == null) {
        }
        return null;
    }

    public static String st(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        HashMap hashMap = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                hashMap.put(str2, queryParameter);
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        for (String str3 : hashMap.keySet()) {
            buildUpon.appendQueryParameter(str3, (String) hashMap.get(str3));
        }
        return buildUpon.build().toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x017d, code lost:
    
        if (r0 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x017f, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a6, code lost:
    
        if (r0 == null) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String st(int r8, java.lang.String r9, java.util.HashMap<java.lang.String, java.lang.String> r10, byte[] r11) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.co.st.st(int, java.lang.String, java.util.HashMap, byte[]):java.lang.String");
    }

    public static JSONObject st(String str, JSONObject jSONObject) {
        HashMap hashMap = new HashMap(2);
        if (com.byazt.un.st.dm()) {
            hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            hashMap.put("Content-Type", "application/json; charset=utf-8");
        }
        String st2 = st(1, st(str), hashMap, l.st(jSONObject.toString()));
        if (st2 != null) {
            try {
                return new JSONObject(st2);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        return null;
    }

    public static String st(Context context, String str, byte[] bArr, String str2, boolean z, boolean z2) {
        byte[] st2;
        try {
            try {
                HashMap hashMap = new HashMap();
                if (z) {
                    try {
                        st2 = st(bArr);
                        hashMap.put("Content-Encoding", Constants.CP_GZIP);
                    } catch (Exception unused) {
                        return null;
                    }
                } else {
                    st2 = st(context, bArr);
                    hashMap.put("log-encode-type", Constants.CP_GZIP);
                    str = str + "&tt_data=a";
                    if (z2) {
                        str = str + "&config_retry=b";
                    }
                    hashMap.remove("Content-Encoding");
                    hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
                }
                if (!TextUtils.isEmpty(str2)) {
                    hashMap.put("Content-Type", str2);
                }
                return st(1, str, hashMap, st2);
            } catch (RuntimeException e) {
                com.byazt.ae.st.l("__kite", e.getMessage());
                return "";
            }
        } catch (Exception e2) {
            com.byazt.ae.st.l("__kite", e2.getMessage());
            return "";
        }
    }

    public static byte[] st(byte[] bArr) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(8192);
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        } catch (Throwable th) {
            th = th;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            throw th;
        }
    }

    private static byte[] st(Context context, byte[] bArr) throws Exception {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (context != null) {
                st(context);
                if (dm >= 3) {
                    return null;
                }
                byte[] st2 = TTEncryptUtils.st(byteArray, byteArray.length);
                ix(context);
                return st2;
            }
            return TTEncryptUtils.st(byteArray, byteArray.length);
        } catch (Throwable th) {
            try {
                com.byazt.ae.st.l("__kite", "gzip " + th);
                return null;
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    private static void st(Context context) {
        if (re || context == null) {
            return;
        }
        synchronized (mi) {
            try {
                SharedPreferences ix2 = t.ix(context);
                dm = ix2.getInt("app_log_encrypt_faild_count", 0);
                SharedPreferences.Editor edit = ix2.edit();
                edit.putInt("app_log_encrypt_faild_count", dm + 1);
                edit.apply();
                re = true;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int st(java.lang.String[] r8, byte[] r9, com.byazt.gk.dm r10) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.co.st.st(java.lang.String[], byte[], com.byazt.gk.dm):int");
    }
}
