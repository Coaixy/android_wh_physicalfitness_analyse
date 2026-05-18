package com.zx.a.I8b7;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.bm;
import com.zx.a.I8b7.w2;
import com.zx.a.I8b7.y1;
import com.zx.module.annotation.Java2C;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f12678a;
    public static byte[] b;
    public static final SecureRandom c = new SecureRandom();

    @Java2C.Method2C
    public static native synchronized String a();

    public static void b() throws Exception {
        String str;
        y1.a aVar = new y1.a();
        HashMap<String, String> b2 = p0.b(a());
        aVar.c.clear();
        aVar.c.putAll(b2);
        y1.a a2 = aVar.a("https://zxid-m.mobileservice.cn/sdk/module/getCoreModule");
        a2.b = "POST";
        e1 b3 = e1.b("application/json; charset=utf-8");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("lid", x3.a(x3.h));
        jSONObject2.put(bm.al, x3.i);
        jSONObject.put("ctx", jSONObject2);
        jSONObject.put(com.alipay.sdk.widget.d.u, p0.d());
        jSONObject.put("deviceInfo", p0.b());
        a2.d = a2.a(b3, new String(Base64.encode(w.a(jSONObject.toString(), f12678a, "UDID_ENC_AUTHTAG"), 2), StandardCharsets.UTF_8));
        a2.e = "request getCoreModule api";
        z2 z2Var = p0.f12688a;
        y1 y1Var = new y1(aVar);
        z2Var.getClass();
        b2 a3 = new q1(z2Var, y1Var).a();
        if (a3.b != 200) {
            throw new RuntimeException(a.a("response errCode: ", a3.a("Udid-Error-Code"), ", errMsg: ", a3.a("Udid-Error-Message")));
        }
        JSONObject jSONObject3 = new JSONObject(w.a(Base64.decode(new JSONObject(a3.e.b()).getString("data"), 2), f12678a, "UDID_ENC_AUTHTAG"));
        if (!jSONObject3.getBoolean("enable")) {
            h4 h4Var = w2.a.f12724a.f12723a;
            if (h4Var.b == null) {
                h4Var.b = h4Var.d();
            }
            try {
                SQLiteDatabase sQLiteDatabase = h4Var.b;
                StringBuilder sb = new StringBuilder();
                sb.append("key in(");
                sb.append("17,18");
                sb.append(")");
                sQLiteDatabase.delete("zx_table", sb.toString(), null);
                x3.H = null;
                c3.a("clearCoreModule success");
            } catch (Exception e) {
                StringBuilder a4 = q3.a("clearCoreModule error:");
                a4.append(e.getMessage());
                c3.b(a4.toString());
            }
            c3.a("coreModule enable is false");
            return;
        }
        JSONObject jSONObject4 = jSONObject3.getJSONObject(bm.e);
        jSONObject4.getString("version");
        String string = jSONObject4.getString("checksum");
        byte[] decode = Base64.decode(jSONObject4.getString("data"), 0);
        if (!TextUtils.equals(string, w.a("SHA256", decode))) {
            throw new IOException("zx checksum1 exception");
        }
        c3.a("verify checksum finished");
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("mainVersion", x3.b);
        jSONObject5.put("coreVersion", x3.d);
        jSONObject5.put("checksum", string);
        w2.a.f12724a.f12723a.getClass();
        String string2 = jSONObject5.getString("coreVersion");
        try {
            str = x3.H.getString("coreVersion");
        } catch (Exception unused) {
            str = "";
        }
        if (!TextUtils.isEmpty(string2) && !TextUtils.equals(string2, str)) {
            h4 h4Var2 = w2.a.f12724a.f12723a;
            if (h4Var2.b == null) {
                h4Var2.b = h4Var2.d();
            }
            try {
                String str2 = new String(Base64.encode(w.b("AES/CBC/PKCS5Padding", x3.x, x3.y, decode), 0), StandardCharsets.UTF_8);
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", (Integer) 17);
                contentValues.put("value", str2);
                c3.a("replace resultId = " + h4Var2.b.replace("zx_table", null, contentValues));
            } catch (Exception e2) {
                c3.b("ZXID updateDBValue valueID:17,value:" + decode + ",error:" + e2.toString());
            }
            w2.a.f12724a.f12723a.a(18, jSONObject5.toString(), true);
            x3.H = jSONObject5;
        }
        c3.a("decrypt and checksum finished");
    }
}
