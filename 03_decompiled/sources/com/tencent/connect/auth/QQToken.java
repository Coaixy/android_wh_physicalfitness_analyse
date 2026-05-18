package com.tencent.connect.auth;

import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.connect.common.Constants;
import com.tencent.open.log.SLog;
import com.tencent.open.utils.h;
import com.tencent.open.utils.n;
import com.tencent.open.utils.p;
import com.tencent.open.web.security.JniInterface;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class QQToken {
    public static final int AUTH_QQ = 2;
    public static final int AUTH_QZONE = 3;
    public static final int AUTH_WEB = 1;
    private static SharedPreferences g;

    /* renamed from: a, reason: collision with root package name */
    private String f9972a;
    private String b;
    private String c;
    private int d = 1;
    private long e = -1;
    private com.tencent.open.utils.a f;

    public QQToken(String str) {
        this.f9972a = str;
        try {
            new Thread() { // from class: com.tencent.connect.auth.QQToken.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    QQToken.this.a("create");
                }
            }.start();
        } catch (Exception unused) {
        }
    }

    private static String b(String str) {
        return Base64.encodeToString(p.j(str), 2) + "_aes_google";
    }

    @Deprecated
    private static String c(String str) {
        return Base64.encodeToString(p.j(str), 2);
    }

    @Deprecated
    private static String d(String str) {
        return Base64.encodeToString(p.j(str), 2) + "_spkey";
    }

    public String getAccessToken() {
        return this.b;
    }

    public String getAppId() {
        return this.f9972a;
    }

    public int getAuthSource() {
        return this.d;
    }

    public long getExpireTimeInSecond() {
        return this.e;
    }

    public String getOpenId() {
        return this.c;
    }

    public String getOpenIdWithCache() {
        String openId = getOpenId();
        try {
            if (TextUtils.isEmpty(openId)) {
                JSONObject loadSession = loadSession(this.f9972a);
                if (loadSession != null) {
                    openId = loadSession.getString("openid");
                    if (!TextUtils.isEmpty(openId)) {
                        setOpenId(openId);
                    }
                }
                SLog.i("openSDK_LOG.QQToken", "getOpenId from Session openId = " + openId + " appId = " + this.f9972a);
            } else {
                SLog.i("openSDK_LOG.QQToken", "getOpenId from field openId = " + openId + " appId = " + this.f9972a);
            }
        } catch (Exception e) {
            SLog.i("openSDK_LOG.QQToken", "getLocalOpenIdByAppId " + e.toString());
        }
        return openId;
    }

    public boolean isSessionValid() {
        return this.b != null && System.currentTimeMillis() < this.e;
    }

    public JSONObject loadSession(String str) {
        try {
            a("loadSession");
            return a(str, this.f);
        } catch (Exception e) {
            SLog.i("openSDK_LOG.QQToken", "login loadSession" + e.toString());
            return null;
        }
    }

    public void removeSession(String str) {
        SharedPreferences.Editor edit = a().edit();
        edit.remove(d(str));
        edit.remove(d(str));
        edit.remove(b(str));
        edit.apply();
        SLog.i("openSDK_LOG.QQToken", "removeSession sucess");
    }

    public boolean saveSession(JSONObject jSONObject) {
        try {
            a("saveSession");
            return a(this.f9972a, jSONObject, this.f);
        } catch (Exception e) {
            SLog.i("openSDK_LOG.QQToken", "login saveSession" + e.toString());
            return false;
        }
    }

    public void setAccessToken(String str, String str2) throws NumberFormatException {
        this.b = str;
        this.e = 0L;
        if (str2 != null) {
            this.e = System.currentTimeMillis() + (Long.parseLong(str2) * 1000);
        }
    }

    public void setAppId(String str) {
        this.f9972a = str;
    }

    public void setAuthSource(int i) {
        this.d = i;
    }

    public void setOpenId(String str) {
        this.c = str;
        com.tencent.open.b.b.a().a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str) {
        if (this.f == null) {
            SLog.i("openSDK_LOG.QQToken", "initAESUtils " + str);
            this.f = new com.tencent.open.utils.a(h.a());
            SLog.i("openSDK_LOG.QQToken", "initAESUtils " + str + " end");
        }
    }

    @TargetApi(11)
    private static synchronized SharedPreferences a() {
        SharedPreferences sharedPreferences;
        synchronized (QQToken.class) {
            try {
                if (g == null) {
                    g = h.a().getSharedPreferences("token_info_file", 0);
                }
                sharedPreferences = g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }

    private static synchronized JSONObject a(String str, com.tencent.open.utils.a aVar) {
        String b;
        synchronized (QQToken.class) {
            if (h.a() == null) {
                SLog.i("openSDK_LOG.QQToken", "loadJsonPreference context null");
                return null;
            }
            if (str == null) {
                SLog.i("openSDK_LOG.QQToken", "loadJsonPreference prefKey is null");
                return null;
            }
            String string = a().getString(b(str), "");
            if (TextUtils.isEmpty(string)) {
                if (!JniInterface.isJniOk) {
                    n.a(AuthAgent.SECURE_LIB_FILE_NAME, AuthAgent.SECURE_LIB_NAME, 5);
                    JniInterface.loadSo();
                }
                if (!JniInterface.isJniOk) {
                    SLog.i("openSDK_LOG.QQToken", "loadJsonPreference jni load fail SECURE_LIB_VERSION=5");
                    return null;
                }
                String d = d(str);
                String string2 = a().getString(d, "");
                try {
                    if (TextUtils.isEmpty(string2)) {
                        String c = c(str);
                        String string3 = a().getString(c, "");
                        try {
                            if (TextUtils.isEmpty(string3)) {
                                SLog.i("openSDK_LOG.QQToken", "loadJsonPreference oldDesValue null");
                                return null;
                            }
                            try {
                                b = JniInterface.d1(string3);
                                if (TextUtils.isEmpty(b)) {
                                    SLog.i("openSDK_LOG.QQToken", "loadJsonPreference decodeResult d1 empty");
                                    return null;
                                }
                                a(str, new JSONObject(b), aVar);
                            } catch (Exception e) {
                                SLog.e("openSDK_LOG.QQToken", "Catch Exception", e);
                                return null;
                            }
                        } finally {
                            a().edit().remove(c).apply();
                        }
                    } else {
                        try {
                            b = JniInterface.d2(string2);
                            a(str, new JSONObject(b), aVar);
                        } catch (Exception e2) {
                            SLog.e("openSDK_LOG.QQToken", "Catch Exception", e2);
                            return null;
                        }
                    }
                } finally {
                    a().edit().remove(d).apply();
                }
            } else {
                b = aVar.b(string);
            }
            try {
                JSONObject jSONObject = new JSONObject(b);
                SLog.i("openSDK_LOG.QQToken", "loadJsonPreference sucess");
                return jSONObject;
            } catch (Exception e3) {
                SLog.i("openSDK_LOG.QQToken", "loadJsonPreference decode " + e3.toString());
                return null;
            }
        }
    }

    private static synchronized boolean a(String str, JSONObject jSONObject, com.tencent.open.utils.a aVar) {
        synchronized (QQToken.class) {
            if (h.a() == null) {
                SLog.i("openSDK_LOG.QQToken", "saveJsonPreference context null");
                return false;
            }
            if (str != null && jSONObject != null) {
                try {
                    String string = jSONObject.getString("expires_in");
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject.put(Constants.PARAM_EXPIRES_TIME, System.currentTimeMillis() + (Long.parseLong(string) * 1000));
                        String b = b(str);
                        String a2 = aVar.a(jSONObject.toString());
                        if (b.length() > 6 && a2 != null) {
                            a().edit().putString(b, a2).commit();
                            SLog.i("openSDK_LOG.QQToken", "saveJsonPreference sucess");
                            return true;
                        }
                        SLog.i("openSDK_LOG.QQToken", "saveJsonPreference keyEncode or josnEncode null");
                        return false;
                    }
                    SLog.i("openSDK_LOG.QQToken", "expires is null");
                    return false;
                } catch (Exception e) {
                    SLog.e("openSDK_LOG.QQToken", "saveJsonPreference exception:" + e.toString());
                    return false;
                }
            }
            SLog.i("openSDK_LOG.QQToken", "saveJsonPreference prefKey or jsonObject null");
            return false;
        }
    }
}
