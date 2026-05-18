package com.zx.a.I8b7;

import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.model.YFAdError;
import com.zx.module.annotation.Java2C;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import javax.crypto.SecretKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class x1 {

    /* renamed from: a, reason: collision with root package name */
    public static String f12728a = "";
    public static String b = "";
    public static SecretKey d;
    public static byte[] e;
    public static LinkedList<String> c = new LinkedList<>();
    public static final SecureRandom f = new SecureRandom();
    public static long g = 0;

    public static HashMap<String, String> a() throws JSONException {
        JSONObject jSONObject = !TextUtils.isEmpty(x3.z) ? new JSONObject(x3.z) : new JSONObject();
        JSONArray optJSONArray = jSONObject.optJSONArray("lv1");
        JSONObject optJSONObject = jSONObject.optJSONObject("lv2");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return new HashMap<>();
        }
        if (optJSONObject == null) {
            HashMap<String, String> hashMap = new HashMap<>();
            for (int i = 0; i < optJSONArray.length(); i++) {
                String string = optJSONArray.getString(i);
                if (YFAdError.ERROR_DEFAULT.equals(string)) {
                    hashMap.put(string, b1.a());
                } else {
                    hashMap.put(string, j4.a(string));
                }
            }
            return hashMap;
        }
        HashMap<String, String> hashMap2 = new HashMap<>();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            String string2 = optJSONArray.getString(i2);
            String a2 = YFAdError.ERROR_DEFAULT.equals(string2) ? b1.a() : j4.a(string2);
            if (!TextUtils.isEmpty(a2) && optJSONObject.has(string2)) {
                string2.getClass();
                switch (string2) {
                    case "48":
                    case "49":
                    case "98":
                        String[] split = a2.split("#");
                        HashMap hashMap3 = new HashMap();
                        for (String str : split) {
                            String str2 = str.split(",")[0];
                            hashMap3.put(str2, str.substring(str2.length() + 1));
                        }
                        JSONObject jSONObject2 = optJSONObject.getJSONObject(string2);
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            try {
                                String str3 = string2 + FileUtil.FILE_EXTENSION_SEPARATOR + next;
                                String str4 = (String) hashMap3.get(w.a(jSONObject2.getString(next), true));
                                hashMap2.put(str3, str4);
                                if (!TextUtils.isEmpty(str4)) {
                                    c.add(str3);
                                }
                            } catch (Throwable th) {
                                c3.a(th);
                            }
                        }
                        break;
                }
            }
            hashMap2.put(string2, a2);
        }
        return hashMap2;
    }

    @Java2C.Method2C
    private static native void a(JSONObject jSONObject) throws Throwable;

    public static JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            return !TextUtils.isEmpty(x3.F) ? new JSONObject(x3.F) : jSONObject;
        } catch (JSONException e2) {
            StringBuilder a2 = q3.a("ZXID buildOldLv1 error:");
            a2.append(e2.getMessage());
            c3.b(a2.toString());
            return jSONObject;
        }
    }

    @Java2C.Method2C
    private static native void b(JSONObject jSONObject) throws Throwable;

    @Java2C.Method2C
    public static native synchronized String c();

    public static JSONObject c(JSONArray jSONArray, HashMap<String, String> hashMap, JSONObject jSONObject) {
        StringBuffer stringBuffer = new StringBuffer();
        JSONObject jSONObject2 = new JSONObject();
        StringBuffer stringBuffer2 = new StringBuffer();
        JSONObject b2 = b();
        int i = 0;
        while (true) {
            String str = "";
            if (i >= jSONArray.length()) {
                break;
            }
            try {
                String string = jSONArray.getString(i);
                String str2 = hashMap.get(string);
                if (str2 == null) {
                    str2 = "";
                }
                String a2 = a(string, str2, jSONObject);
                if (a2 != null) {
                    str = a2;
                }
                jSONObject2.put(string, str);
                stringBuffer.append(str2);
                stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                stringBuffer2.append(a(string, b2));
                stringBuffer2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            } catch (JSONException e2) {
                StringBuilder a3 = q3.a("ZXID handleType3 error:");
                a3.append(e2.getMessage());
                c3.b(a3.toString());
            }
            i++;
        }
        Iterator<String> it = c.iterator();
        while (it.hasNext()) {
            String next = it.next();
            try {
                String str3 = hashMap.get(next);
                if (str3 == null) {
                    str3 = "";
                }
                String a4 = a(next, str3, jSONObject);
                if (a4 == null) {
                    a4 = "";
                }
                jSONObject2.put(next, a4);
                stringBuffer.append(str3);
                stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                stringBuffer2.append(a(next, b2));
                stringBuffer2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            } catch (JSONException e3) {
                StringBuilder a5 = q3.a("ZXID handleType3 childIndex error:");
                a5.append(e3.getMessage());
                c3.b(a5.toString());
            }
        }
        return !TextUtils.equals(w.b(stringBuffer.toString(), "SHA256"), w.b(stringBuffer2.toString(), "SHA256")) ? jSONObject2 : new JSONObject();
    }

    public static JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            c.clear();
            HashMap<String, String> a2 = a();
            x3.G = new JSONObject(a2).toString();
            JSONObject jSONObject2 = !TextUtils.isEmpty(x3.A) ? new JSONObject(x3.A) : new JSONObject();
            JSONObject jSONObject3 = !TextUtils.isEmpty(x3.B) ? new JSONObject(x3.B) : new JSONObject();
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject4 = jSONObject2.getJSONObject(next);
                int i = jSONObject4.getInt("type");
                JSONArray jSONArray = jSONObject4.getJSONArray("list");
                if (i == 1) {
                    jSONObject.put(next, a(jSONArray, a2, jSONObject3));
                } else if (i == 2) {
                    jSONObject.put(next, b(jSONArray, a2, jSONObject3));
                } else if (i == 3) {
                    jSONObject.put(next, c(jSONArray, a2, jSONObject3));
                }
            }
        } catch (Throwable th) {
            StringBuilder a3 = q3.a("ZXID 获取data参数异常:");
            a3.append(th.getMessage());
            c3.b(a3.toString());
        }
        return jSONObject;
    }

    @Java2C.Method2C
    private static native String e();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c9, code lost:
    
        if (r7.length() > 0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void f() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zx.a.I8b7.x1.f():void");
    }

    public static JSONObject b(JSONArray jSONArray, HashMap<String, String> hashMap, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject b2 = b();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                String str = hashMap.get(string);
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                if (!TextUtils.equals(a(string, b2), str)) {
                    String a2 = a(string, str, jSONObject);
                    if (a2 != null) {
                        str2 = a2;
                    }
                    jSONObject2.put(string, str2);
                }
            } catch (JSONException e2) {
                StringBuilder a3 = q3.a("ZXID handleType2 error:");
                a3.append(e2.getMessage());
                c3.b(a3.toString());
            }
        }
        return jSONObject2;
    }

    public static JSONObject a(JSONArray jSONArray, HashMap<String, String> hashMap, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                String string = jSONArray.getString(i);
                String a2 = a(string, hashMap.get(string), jSONObject);
                if (a2 == null) {
                    a2 = "";
                }
                jSONObject2.put(string, a2);
            } catch (JSONException e2) {
                StringBuilder a3 = q3.a("ZXID handleType1 error:");
                a3.append(e2.getMessage());
                c3.b(a3.toString());
            }
        }
        return jSONObject2;
    }

    public static String a(String str, String str2, JSONObject jSONObject) {
        String b2;
        if (jSONObject == null || !jSONObject.has(str) || TextUtils.isEmpty(str2)) {
            return str2;
        }
        try {
            int i = jSONObject.getInt(str);
            if (i == 1) {
                return new String(Base64.encode(w.a(str2, d, "UDID_ENC_AUTHTAG"), 2), StandardCharsets.UTF_8);
            }
            if (i == 2) {
                b2 = w.b(w.b(str2, "MD5").substring(0, 20), "MD5");
            } else {
                if (i != 3) {
                    return str2;
                }
                String b3 = w.b(str2, "MD5");
                StringBuilder sb = new StringBuilder();
                sb.append(b3.substring(0, 20));
                PackageManager packageManager = j4.f12671a;
                sb.append(Build.MODEL);
                b2 = w.b(sb.toString(), "MD5");
            }
            return b2;
        } catch (Exception e2) {
            c3.b("加密脱敏失败:" + str + ",error:" + e2);
            return null;
        }
    }

    public static String a(String str, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0 && !jSONObject.isNull(str)) {
            return jSONObject.optString(str);
        }
        return "";
    }
}
