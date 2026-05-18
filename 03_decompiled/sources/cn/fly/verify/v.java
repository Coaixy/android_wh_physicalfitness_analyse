package cn.fly.verify;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.commons.CSCenter;
import cn.fly.tools.utils.Data;
import cn.fly.verify.util.dh;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.common.primitives.SignedBytes;
import com.umeng.socialize.common.SocializeConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, String> f1653a = new HashMap(1);
    private static final Map<String, String> b = new HashMap(1);
    private static final byte[] c = {58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58, 58};
    private static final byte[] d = {71, 67, 77, 108, 71, 75, 58, 77, 73, 89, 123, 77, 89, 67, 104, 57, 78, 91, 79, 72, 75, 91, 95, 75, 75, 62, 77, 68, 75, 78, 73, 72, 99, 91, 65, 72, 109, 91, 73, Utf8.REPLACEMENT_BYTE, 121, 111, 58, Base64.padSymbol, 103, 97, 68, Base64.padSymbol, 59, 123, 121, 89, SignedBytes.MAX_POWER_OF_TWO, 66, 96, 80, 56, 80, 58, 33, 80, 33, 62, 70, 102, 70, 124, 108, 56, 121, 112, Base64.padSymbol, 71, 110, 57, 50, 92, 75, 107, 57, 79, 103, 75, 69, 124, 67, Base64.padSymbol, 124, 80, 122, 57, 98, 104, 75, 114, 99, 105, 70, Base64.padSymbol, 56, 62, 115, 102, 105, 103, 99, 121, 94, 90, 126, 80, 91, 98, 94, 37, 51, 73, 33, 56, Utf8.REPLACEMENT_BYTE, 75, 79, 70, 123, 115, 51, 90, 68, 51, SignedBytes.MAX_POWER_OF_TWO, 103, 112, 65, 122, 125, 101, 92, 94, 95, 101, SignedBytes.MAX_POWER_OF_TWO, 124, 114, 77, 62, 72, 101, 115, 94, 62, 51, 33, 109, 77, 92, 102, 60, 121, 60, 112, 101, 59, 104, 115, 68, 101, 66, 95, 112, 94, 108, 97, 103, 88, 108, 103, 73, 51, 71, 73, Utf8.REPLACEMENT_BYTE, 57, 66, 124, 77, 50, 77, 125, 65, 90, Utf8.REPLACEMENT_BYTE, 114, 126, 105, 110, 122, 126, 76, 96, 75, 67, 105, 109, 67, 88, Base64.padSymbol, 101, 75, 93, 91, 67, 78, 75, 91, 75, 72};
    private static final byte[] e = {103, 101, 110, 111, 102, 55};
    private static final byte[] f = {44, 121, 115, 121, 126, 111, 103, 55};
    private static final byte[] g = {44, 124, 111, 120, 121, 99, 101, 100, 55};
    private static final byte[] h = {44, 99, 121, 89, 110, 97, 70, 101, 109, 99, 100, 55, 59};
    private static final byte[] i = {44, 100, 111, 126, 125, 101, 120, 97, 94, 115, 122, 111, 55};
    private static final byte[] j = {44, 101, 100, 102, 99, 100, 111, 94, 115, 122, 111, 55};
    private static final byte[] k = {44, 126, 99, 103, 111, 89, 126, 107, 103, 122, 55};
    private static final byte[] l = {44, 104, 126, 55};
    private static final byte[] m = {44, 107, Byte.MAX_VALUE, 126, 98, 94, 115, 122, 111, 55, 56};
    private static final byte[] n = {44, 120, 102, 55, 58, 59, 58, 58, 59};
    private static final byte[] o = {44, 122, 99, 122, 102, 55};
    private static final byte[] p = {44, 101, 122, 111, 120, 107, 126, 101, 120, 94, 115, 122, 111, 55};
    private static final byte[] q = {44, 107, 122, 122, 68, 107, 103, 111, 55};
    private static final byte[] r = {107, 122, 122, 67, 110, 55};
    private static final byte[] s = {44, 105, 102, 99, 111, 100, 126, 94, 115, 122, 111, 55};
    private static final byte[] t = {44, 122, 97, 55};
    private static final byte[] u = {44, 122, 121, 55};
    private static final byte[] v = {44, 108, 101, 120, 103, 107, 126, 55};
    private static final byte[] w = {44, 121, 99, 109, 100, 55};
    private static final byte[] x = {122};
    private static final byte[] y = {97};
    private static final byte[] z = {105, Base64.padSymbol, 62, 104, 50, 107, 51, Utf8.REPLACEMENT_BYTE, 51, 111, 62, Base64.padSymbol, 107, 110, 58, 51};
    private static final byte[] A = {85, 58, 59, 56, 57, 62, Utf8.REPLACEMENT_BYTE, 60, Base64.padSymbol, 50, 51, 107, 104, 105, 110, 111, 108, 109, 98, 99, 96, 97, 102, 103, 100, 101, 122, 123, 120, 121, 126, Byte.MAX_VALUE, 124, 125, 114, 115, 112, 75, 72, 73, 78, 79, 76, 77, 66, 67, SignedBytes.MAX_POWER_OF_TWO, 65, 70, 71, 68, 69, 90, 91, 88, 89, 94, 95, 92, 93, 82, 83, 80, 85};
    private static final byte[] B = {57, 58, 58, 56, 58};
    private static final byte[] C = {96, 121, 101, 100};
    private static final byte[] D = {75, 79, 89};
    private static final byte[] E = {75, 79, 89, 37, 73, 72, 73, 37, 90, 65, 73, 89, Base64.padSymbol, 90, 107, 110, 110, 99, 100, 109};
    private static final byte[] F = {66, 103, 107, 105, 89, 66, 75, 59};
    private static boolean G = true;
    private static byte[] H = {68, SignedBytes.MAX_POWER_OF_TWO, 94, 49, 50, 83};

    public static String a() {
        String str = "";
        try {
            String str2 = Thread.currentThread().getId() + "" + Process.myPid();
            if (str2.length() <= 6) {
                return "ctacco";
            }
            str = str2.substring(0, 6);
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String b(Context context) {
        String a2 = a(context);
        return (TextUtils.isEmpty(a2) || a2.equals(com.igexin.push.core.b.m)) ? "15" : a2.equals("2G") ? "10" : a2.equals("3G") ? "11" : a2.equals("4G") ? "12" : a2.equals("5G") ? "16" : a2.equals("WIFI") ? "13" : a2.equals("BOTH") ? "14" : "15";
    }

    public static String c(Context context) {
        String c2 = dh.c();
        return "-1".equals(c2) ? "00000" : c2;
    }

    public static String a(int i2) {
        byte[] bytes = b(A).getBytes(StandardCharsets.UTF_8);
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[i2];
        int length = bytes.length;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            bArr[i3] = bytes[secureRandom.nextInt(length)];
            if (i4 >= i2) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            i3 = i4;
        }
    }

    public static String b(byte[] bArr) {
        try {
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                bArr2[i2] = bArr[i2];
                for (byte b2 : H) {
                    bArr2[i2] = (byte) (b2 ^ bArr2[i2]);
                }
            }
            return new String(bArr2);
        } catch (Throwable th) {
            e.a().a(th);
            return "";
        }
    }

    public static String a(Context context) {
        if (context == null) {
            return com.igexin.push.core.b.m;
        }
        String h2 = dh.h();
        if (NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2) && cn.fly.verify.util.h.b(context)) {
            return "BOTH";
        }
        if (NetworkUtil.NETWORK_CLASS_2G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_CLASS_3G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_CLASS_4G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_CLASS_5G.equalsIgnoreCase(h2) || NetworkUtil.NETWORK_TYPE_WIFI.equalsIgnoreCase(h2)) {
            return h2.toUpperCase();
        }
        if ("none".equalsIgnoreCase(h2)) {
            return com.igexin.push.core.b.m;
        }
        int b2 = dh.b();
        if (b2 == -1) {
            b2 = 0;
        }
        return String.valueOf(b2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0089, code lost:
    
        if (r0 != (-1)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008c, code lost:
    
        r4.append((char) (r0 | ((r8 & 3) << 6)));
        r0 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] b(java.lang.String r10) throws java.lang.Throwable {
        /*
            r0 = 0
            r1 = 61
            r2 = -1
            r3 = 128(0x80, float:1.8E-43)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L56
            r3 = {x00a8: FILL_ARRAY_DATA , data: [-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1} // fill-array     // Catch: java.lang.Throwable -> L56
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L56
            r4.<init>()     // Catch: java.lang.Throwable -> L56
            java.lang.String r5 = "US-ASCII"
            byte[] r10 = r10.getBytes(r5)     // Catch: java.lang.Throwable -> L56
            int r5 = r10.length     // Catch: java.lang.Throwable -> L56
        L17:
            java.lang.String r6 = "iso8859-1"
            if (r0 >= r5) goto L97
        L1b:
            int r7 = r0 + 1
            r0 = r10[r0]     // Catch: java.lang.Throwable -> L56
            r0 = r3[r0]     // Catch: java.lang.Throwable -> L56
            if (r7 >= r5) goto L28
            if (r0 == r2) goto L26
            goto L28
        L26:
            r0 = r7
            goto L1b
        L28:
            if (r0 != r2) goto L2c
            goto L97
        L2c:
            int r8 = r7 + 1
            r7 = r10[r7]     // Catch: java.lang.Throwable -> L56
            r7 = r3[r7]     // Catch: java.lang.Throwable -> L56
            if (r8 >= r5) goto L39
            if (r7 == r2) goto L37
            goto L39
        L37:
            r7 = r8
            goto L2c
        L39:
            if (r7 != r2) goto L3c
            goto L97
        L3c:
            int r0 = r0 << 2
            r9 = r7 & 48
            int r9 = r9 >>> 4
            r0 = r0 | r9
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L56
            r4.append(r0)     // Catch: java.lang.Throwable -> L56
        L47:
            int r0 = r8 + 1
            r8 = r10[r8]     // Catch: java.lang.Throwable -> L56
            if (r8 != r1) goto L58
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> L56
            byte[] r10 = r10.getBytes(r6)     // Catch: java.lang.Throwable -> L56
            return r10
        L56:
            r10 = move-exception
            goto La0
        L58:
            r8 = r3[r8]     // Catch: java.lang.Throwable -> L56
            if (r0 >= r5) goto L61
            if (r8 == r2) goto L5f
            goto L61
        L5f:
            r8 = r0
            goto L47
        L61:
            if (r8 != r2) goto L64
            goto L97
        L64:
            r7 = r7 & 15
            int r7 = r7 << 4
            r9 = r8 & 60
            int r9 = r9 >>> 2
            r7 = r7 | r9
            char r7 = (char) r7     // Catch: java.lang.Throwable -> L56
            r4.append(r7)     // Catch: java.lang.Throwable -> L56
        L71:
            int r7 = r0 + 1
            r0 = r10[r0]     // Catch: java.lang.Throwable -> L56
            if (r0 != r1) goto L80
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> L56
            byte[] r10 = r10.getBytes(r6)     // Catch: java.lang.Throwable -> L56
            return r10
        L80:
            r0 = r3[r0]     // Catch: java.lang.Throwable -> L56
            if (r7 >= r5) goto L89
            if (r0 == r2) goto L87
            goto L89
        L87:
            r0 = r7
            goto L71
        L89:
            if (r0 != r2) goto L8c
            goto L97
        L8c:
            r6 = r8 & 3
            int r6 = r6 << 6
            r0 = r0 | r6
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L56
            r4.append(r0)     // Catch: java.lang.Throwable -> L56
            r0 = r7
            goto L17
        L97:
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> L56
            byte[] r10 = r10.getBytes(r6)     // Catch: java.lang.Throwable -> L56
            return r10
        La0:
            cn.fly.verify.e r0 = cn.fly.verify.e.a()
            r0.a(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.v.b(java.lang.String):byte[]");
    }

    public static String a(Context context, String str) throws Throwable {
        String b2 = b(z);
        String lowerCase = cn.fly.verify.util.a.c(a(10)).toLowerCase();
        if (lowerCase.length() > 16) {
            lowerCase = lowerCase.substring(0, 16);
        }
        byte[] bytes = lowerCase.getBytes();
        byte b3 = bytes[2];
        if (b3 != bytes[13]) {
            bytes[13] = b3;
        }
        return Data.byteToHex(b(b2, (str + "," + new String(bytes)).getBytes(), b(c))).toUpperCase();
    }

    private static byte[] b(String str, byte[] bArr, String str2) throws Throwable {
        return a(str, bArr, str2, true);
    }

    public static String a(Context context, String str, String str2, String str3, String str4) throws Throwable {
        String cellIpv4;
        String cellIpv6;
        String str5 = a() + System.currentTimeMillis();
        String str6 = a() + a(10);
        f1653a.put(str5, str6);
        String a2 = a(str6);
        StringBuilder sb = new StringBuilder();
        long currentTimeMillis = System.currentTimeMillis();
        String g2 = dh.g();
        if (G) {
            String[] i2 = cn.fly.verify.util.h.i();
            cellIpv4 = i2[0];
            cellIpv6 = i2[1];
            if (!TextUtils.isEmpty(cellIpv4)) {
                TextUtils.isEmpty(cellIpv6);
            }
        } else {
            cellIpv4 = CSCenter.getInstance().getCellIpv4();
            cellIpv6 = CSCenter.getInstance().getCellIpv6();
        }
        if (TextUtils.isEmpty(cellIpv4)) {
            if (cellIpv6 == null) {
                cellIpv6 = "";
            }
        } else if (TextUtils.isEmpty(cellIpv6)) {
            cellIpv6 = cellIpv4;
        } else {
            cellIpv6 = cellIpv4 + "," + cellIpv6;
        }
        sb.append(b(e));
        sb.append(cn.fly.verify.util.a.j());
        sb.append(b(f));
        sb.append(cn.fly.verify.util.a.i() + "-" + cn.fly.verify.util.a.j() + "-A:" + Build.VERSION.RELEASE);
        byte[] bArr = g;
        sb.append(b(bArr));
        sb.append(str4);
        sb.append(b(h));
        sb.append(b(i));
        sb.append(a(context));
        sb.append(b(j));
        sb.append(b(context));
        byte[] bArr2 = k;
        sb.append(b(bArr2));
        sb.append(currentTimeMillis);
        sb.append(b(l));
        sb.append(str3);
        sb.append(b(m));
        sb.append(b(n));
        sb.append(b(o));
        sb.append(cellIpv6);
        sb.append(b(p));
        sb.append(c(context));
        sb.append(b(q));
        if (g2 == null) {
            g2 = "";
        }
        sb.append(g2);
        try {
            String upperCase = Data.byteToHex(b(str6, sb.toString().getBytes(), b(c))).toUpperCase();
            String b2 = b(B);
            String b3 = b(C);
            String a3 = a(cn.fly.verify.util.a.c(str2 + currentTimeMillis + cn.fly.verify.util.a.e() + dh.a().toUpperCase()).toUpperCase(), str + b2 + b3 + a2 + upperCase + currentTimeMillis + SocializeConstants.PROTOCOL_VERSON);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(b(x), b(r) + str + b(s) + b2 + b(bArr2) + currentTimeMillis + b(t) + a2 + b(u) + upperCase + b(v) + b3 + b(bArr) + SocializeConstants.PROTOCOL_VERSON + b(w) + a3);
            jSONObject.put(b(y), str5);
            return jSONObject.toString();
        } catch (Throwable th) {
            e.a().a(th);
            throw th;
        }
    }

    public static String a(String str) throws Throwable {
        try {
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(b(b(d))));
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, generatePublic);
            return a(cipher.doFinal(str.getBytes()));
        } catch (Throwable th) {
            e.a().a(th);
            throw th;
        }
    }

    public static String a(String str, String str2) throws Throwable {
        try {
            String b2 = b(F);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), b2);
            Mac mac = Mac.getInstance(b2);
            mac.init(secretKeySpec);
            return Data.byteToHex(mac.doFinal(str2.getBytes())).toUpperCase();
        } catch (Throwable th) {
            e.a().a(th);
            throw th;
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < bArr.length; i2++) {
            sb.append(cArr[(bArr[i2] >> 4) & 15]);
            sb.append(cArr[bArr[i2] & 15]);
        }
        return sb.toString();
    }

    public static void a(boolean z2) {
        G = z2;
    }

    private static byte[] a(String str, byte[] bArr, String str2) throws Throwable {
        return a(str, bArr, str2, false);
    }

    private static byte[] a(String str, byte[] bArr, String str2, boolean z2) throws Throwable {
        try {
            Charset charset = StandardCharsets.UTF_8;
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(charset), b(D));
            Cipher cipher = Cipher.getInstance(b(E));
            cipher.init(z2 ? 1 : 2, secretKeySpec, new IvParameterSpec(str2.getBytes(charset)));
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            e.a().a(th);
            throw th;
        }
    }

    public static byte[] a(byte[] bArr, String str) throws Throwable {
        return a(f1653a.get(str), bArr, b(c));
    }
}
