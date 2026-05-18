package com.zx.a.I8b7;

import android.net.Network;
import android.text.TextUtils;
import com.zx.a.I8b7.x2;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class j implements Runnable {
    public static volatile AtomicBoolean b = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    public long f12666a;

    public j(long j) {
        this.f12666a = j;
    }

    public static JSONObject a(j jVar, int i, String str) throws Throwable {
        jVar.getClass();
        String c = w.c(str, "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC5se07mkN71qsSJHjZ2Z0+Z+4L\nlLvf2sz7Md38VAa3EmAOvI7vZp3hbAxicL724ylcmisTPtZQhT/9C+25AELqy9PN\n9JmzKpwoVTUoJvxG4BoyT49+gGVl6s6zo1byNoHUzTfkmRfmC9MC53HvG8GwKP5x\ntcdptFjAIcgIR7oAWQIDAQAB\n");
        Charset charset = StandardCharsets.UTF_8;
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(charset), "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec("0000000000000000".getBytes(charset));
        StringBuilder a2 = q3.a("timeStamp=");
        a2.append(System.currentTimeMillis());
        String a3 = w.a(w.b("AES/CBC/PKCS5Padding", secretKeySpec, ivParameterSpec, a2.toString().getBytes(charset)));
        StringBuilder sb = new StringBuilder();
        String a4 = w.a(w.a("9390333828Android-30100json" + c + a3 + "1.1", "CCCYQFh5vMFY3K5k04mrkQtFes1rlLCo"));
        sb.append("appId=");
        sb.append("9390333828");
        sb.append("&");
        sb.append("clientType=");
        y3.a(y3.a(y3.a(y3.a(y3.a(sb, "Android-30100", "&", sb, "format="), "json", "&", sb, "version="), "1.1", "&", sb, "paramKey="), c, "&", sb, "paramStr="), a3, "&", sb, "sign=").append(a4);
        JSONObject jSONObject = new JSONObject("{\"method\": \"POST\", \"url\": \"https://id6.me/gw/preuniq.do\", \"header\": {\"Charset\": \"UTF-8\", \"Content-type\": \"application/x-www-form-urlencoded; charset=UTF-8\" }, \"reqBody\": \"" + sb.toString() + "\", \"respBody\": \"\", \"bzt\": " + i + com.alipay.sdk.util.f.d);
        jSONObject.put("Content-type", "application/x-www-form-urlencoded; charset=UTF-8");
        return jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            x2.c.f12731a.a(new a());
        } catch (Throwable th) {
            c3.a(th);
        }
    }

    public class a implements x2.b {
        public a() {
        }

        @Override // com.zx.a.I8b7.x2.b
        public void a(Network network) {
            if (j.b.getAndSet(true)) {
                j.b.set(false);
            } else {
                b(network);
            }
        }

        public final void b(Network network) {
            try {
                int c = j4.c(x3.f12732a);
                if (c == 2) {
                    String substring = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 16);
                    JSONObject a2 = j.a(j.this, c, substring);
                    JSONObject a3 = network != null ? k0.a(network, a2) : l0.a(a2);
                    String string = a3.getString("respBody");
                    int i = a3.getInt("bzt");
                    JSONObject jSONObject = new JSONObject(string);
                    int i2 = jSONObject.getInt("result");
                    String optString = jSONObject.optString("data");
                    if (i2 == 0 && !TextUtils.isEmpty(optString)) {
                        JSONObject a4 = j.a(j.this, substring, optString);
                        a4.put("tokenGenerationTs", j.this.f12666a);
                        s.a(i, a4);
                    }
                }
                j.b.set(false);
            } catch (Throwable th) {
                try {
                    j.b.set(false);
                } catch (Throwable unused) {
                }
                c3.a(th.getMessage());
            }
        }

        @Override // com.zx.a.I8b7.x2.b
        public void a(int i, String str) {
            if (j.b.getAndSet(true)) {
                j.b.set(false);
            }
        }

        @Override // com.zx.a.I8b7.x2.b
        public void a() {
            if (j.b.getAndSet(true)) {
                j.b.set(false);
            } else {
                b(null);
            }
        }
    }

    public static JSONObject a(j jVar, String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException, JSONException {
        jVar.getClass();
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        SecureRandom secureRandom = w.f12722a;
        return new JSONObject(new String(w.a("AES/CBC/PKCS5Padding", new SecretKeySpec(bytes, "AES"), new IvParameterSpec("0000000000000000".getBytes(charset)), w.a(str2)), charset));
    }
}
