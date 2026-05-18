package cn.fly.verify;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.commons.CSCenter;
import cn.fly.verify.util.dh;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1656a = true;

    public static String a() {
        StringBuilder sb;
        int i;
        String str = "";
        for (int i2 = 0; i2 < 32; i2++) {
            int nextInt = new Random(100L).nextInt() % 62;
            if (nextInt < 26) {
                sb = new StringBuilder();
                sb.append(str);
                i = nextInt + 97;
            } else if (nextInt < 52) {
                sb = new StringBuilder();
                sb.append(str);
                i = nextInt + 39;
            } else {
                sb = new StringBuilder();
                sb.append(str);
                i = nextInt - 4;
            }
            sb.append(i);
            str = sb.toString();
        }
        return str;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(Charset.defaultCharset()));
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append("0");
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c(String str, String str2) {
        try {
            PublicKey a2 = a(str);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, a2);
            return Base64.encodeToString(cipher.doFinal(str2.getBytes(Charset.defaultCharset())), 0).replace("\n", "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static HashMap<String, Object> d(String str, String str2) {
        String str3;
        String str4;
        String a2 = a();
        String substring = a2.substring(0, 16);
        String substring2 = a2.substring(16, 32);
        str3 = "";
        if (f1656a) {
            String[] i = cn.fly.verify.util.h.i();
            str3 = !TextUtils.isEmpty(i[0]) ? i[0] : "";
            str4 = TextUtils.isEmpty(i[1]) ? "" : i[1];
        } else if (cn.fly.verify.util.h.f()) {
            str3 = CSCenter.getInstance().getCellIpv4();
            str4 = CSCenter.getInstance().getCellIpv6();
        } else {
            str4 = "";
        }
        if (!TextUtils.isEmpty(str3)) {
            str3 = str3.replace(",", "-");
        }
        if (!TextUtils.isEmpty(str4)) {
            str4 = str4.replace(",", "-");
        }
        String a3 = a("{app:{\"c\":" + dh.i() + ",\"md5\":\"" + a(cn.fly.verify.util.a.c()) + "\", \"n\":\"" + dh.g() + "\",\"pk\":\"" + cn.fly.verify.util.a.e() + "\",\"v\":\"" + dh.j() + "\"},sdk: {\"c\":47,\"cm\":\"CUCC\",\"n\":\"SDKFactory\",\"v\":\"安卓4.0.3开放版Z21041415\"},device:{\"imei\":[],\"os\":\"Android\"},sim:[],data:{\"r\":" + System.currentTimeMillis() + ",\"serviceType\":0,\"privateIp\":\"" + str3 + "\",\"privateIp_v6\":\"" + str4 + "\",\"compatible\":\"2\",\"newVersion\":\"10\"}}", substring.trim(), substring2.trim());
        StringBuilder sb = new StringBuilder();
        sb.append(substring);
        sb.append(substring2);
        String c = c(str2, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/dro/netm/v1.0/qc?apiKey=");
        sb2.append(str);
        sb2.append("&params=");
        sb2.append(a3);
        sb2.append("&paramsKey=");
        sb2.append(c);
        String b = b(sb2.toString());
        HashMap hashMap = new HashMap();
        hashMap.put("apiKey", str);
        hashMap.put("params", a3);
        hashMap.put("paramsKey", c);
        HashMap hashMap2 = new HashMap(16);
        if (!TextUtils.isEmpty(b)) {
            hashMap.put("sign", b);
            hashMap.put("sign_Type", "B");
            hashMap2.put("sign", b);
            hashMap2.put("api-protocol", "1.1");
        }
        HashMap<String, Object> hashMap3 = new HashMap<>();
        hashMap3.put("params", hashMap);
        hashMap3.put("sign", hashMap2);
        return hashMap3;
    }

    public static String a(Context context) {
        try {
            String a2 = dh.a();
            if (TextUtils.isEmpty(a2)) {
                return null;
            }
            int length = a2.length() / 2;
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                sb.append(a2.substring(i * 2, i2 * 2));
                if (i < length - 1) {
                    sb.append(":");
                }
                i = i2;
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(String str, String str2) throws Exception {
        RSAPublicKey rSAPublicKey = (RSAPublicKey) a(str2);
        if (TextUtils.isEmpty(str)) {
            throw new Exception("rsaAes key is null");
        }
        return new String(a(rSAPublicKey, Base64.decode(str, 0)), Charset.defaultCharset()).trim();
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String b = b(jSONObject.optString("aesKey"), str2);
            return b(jSONObject.optString("data"), b.substring(0, 16), b.substring(16));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() == 0 || str.trim().length() == 0) {
                return null;
            }
            if (str2 == null) {
                throw new Exception("decrypt key is null");
            }
            if (str2.length() != 16) {
                throw new Exception("decrypt key length error");
            }
            if (str3.length() != 16) {
                throw new Exception(" iv decrypt key length error");
            }
            byte[] decode = Base64.decode(str, 0);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(str2.getBytes(com.igexin.push.g.s.b), "AES"), new IvParameterSpec(str3.getBytes(com.igexin.push.g.s.b)));
            return new String(cipher.doFinal(decode), com.igexin.push.g.s.b);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(String str, String str2, String str3) {
        if (str != null) {
            try {
                if (str.length() == 0 || str.trim().length() == 0 || str2 == null || str2.length() != 16 || str3.length() != 16) {
                    return null;
                }
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, new SecretKeySpec(str2.getBytes(com.igexin.push.g.s.b), "AES"), new IvParameterSpec(str3.getBytes(com.igexin.push.g.s.b)));
                return Base64.encodeToString(cipher.doFinal(str.getBytes(com.igexin.push.g.s.b)), 0).replace("\n", "");
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.util.HashMap<java.lang.String, java.lang.Object> r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L53
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L53
            r1.<init>()     // Catch: java.lang.Exception -> L53
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Exception -> L53
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> L53
        L10:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L49
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Exception -> L53
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L53
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Exception -> L53
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L53
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L10
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L53
            if (r4 != 0) goto L10
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L53
            java.lang.String r4 = "UTF-8"
            java.lang.String r2 = java.net.URLEncoder.encode(r2, r4)     // Catch: java.lang.Exception -> L53
            r1.append(r3)     // Catch: java.lang.Exception -> L53
            java.lang.String r3 = "="
            r1.append(r3)     // Catch: java.lang.Exception -> L53
            r1.append(r2)     // Catch: java.lang.Exception -> L53
            java.lang.String r2 = "&"
            r1.append(r2)     // Catch: java.lang.Exception -> L53
            goto L10
        L49:
            int r5 = r1.length()     // Catch: java.lang.Exception -> L53
            int r5 = r5 + (-1)
            r1.deleteCharAt(r5)     // Catch: java.lang.Exception -> L53
            goto L54
        L53:
            r1 = r0
        L54:
            if (r1 != 0) goto L57
            return r0
        L57:
            java.lang.String r5 = r1.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.y.a(java.util.HashMap):java.lang.String");
    }

    public static PublicKey a(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.getBytes(), 0)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(boolean z) {
        f1656a = z;
    }

    private static byte[] a(RSAPublicKey rSAPublicKey, byte[] bArr) throws Exception {
        if (rSAPublicKey == null) {
            throw new Exception("public key is null");
        }
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, rSAPublicKey);
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException unused) {
            throw new InvalidKeyException("InvalidKey");
        } catch (NoSuchAlgorithmException unused2) {
            throw new NoSuchAlgorithmException("NoSuchAlgorithm");
        } catch (BadPaddingException unused3) {
            throw new BadPaddingException("BadPadding");
        } catch (IllegalBlockSizeException unused4) {
            throw new IllegalBlockSizeException("IllegalBlockSize");
        } catch (NoSuchPaddingException unused5) {
            throw new NoSuchPaddingException("NoSuchPadding or not support this padding");
        }
    }
}
