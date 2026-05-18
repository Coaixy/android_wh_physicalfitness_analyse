package cn.fly.verify;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.media.MediaDrm;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import cn.fly.verify.util.dh;
import com.google.common.primitives.SignedBytes;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ae {

    /* renamed from: a, reason: collision with root package name */
    private static byte[] f1585a = {68, SignedBytes.MAX_POWER_OF_TWO, 94, 49, 50, 83};
    private static final byte[] b = {104, 99, 126, 102, 99, 104, 59};
    private static final byte[] c = {Base64.padSymbol, 50};
    private static final byte[] d = "0123456789ABCDEF".getBytes();

    private static int a(char c2) {
        return (c2 >= 'a' ? c2 - 'W' : c2 >= 'A' ? c2 - '7' : c2 - '0') & 15;
    }

    public static String b() {
        Random random = new Random();
        return a(b) + cn.fly.verify.util.a.c(String.valueOf(random.nextInt(2021))).length() + Integer.toString(Integer.parseInt("69599" + (cn.fly.verify.util.a.c(String.valueOf(random.nextInt(2021))).length() * 2)), 36) + a(c);
    }

    public static String c() {
        String a2 = af.a("maatru", "");
        return TextUtils.isEmpty(a2) ? ah.a().G() : a2;
    }

    public static int d(Context context) {
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return 0;
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d ? 2 : 1;
        } catch (Throwable unused) {
            return 2;
        }
    }

    public static DisplayMetrics e(Context context) {
        WindowManager windowManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            windowManager = (WindowManager) context.getSystemService("window");
        } catch (Throwable unused) {
        }
        if (windowManager == null) {
            return null;
        }
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public static int f(Context context) {
        DisplayMetrics e = e(context);
        if (e != null) {
            return e.widthPixels;
        }
        return 0;
    }

    public static int g(Context context) {
        DisplayMetrics e = e(context);
        if (e != null) {
            return e.heightPixels;
        }
        return 0;
    }

    public static String a() {
        try {
            byte[] propertyByteArray = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId");
            if (propertyByteArray == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            for (byte b2 : propertyByteArray) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Context context) {
        return af.a("security_key", b());
    }

    public static String c(String str, String str2) throws Exception {
        byte[] bytes = str.getBytes("UTF-8");
        String[] split = str2.split("\\|");
        if (split.length != 2) {
            throw new IllegalArgumentException("Invalid encrypted content format.");
        }
        byte[] decode = android.util.Base64.decode(split[0], 0);
        byte[] decode2 = android.util.Base64.decode(split[1], 0);
        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
        cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(decode2));
        return new String(cipher.doFinal(decode), "UTF-8");
    }

    public static String a(Context context) {
        String str;
        StringBuilder sb;
        String str2;
        String a2 = af.a("bitlib_device_id", "");
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        if (af.a("config_oa", false)) {
            String k = dh.k();
            if (!TextUtils.isEmpty(k)) {
                sb = new StringBuilder();
                sb.append(cn.fly.verify.util.a.c(k));
                str2 = "2";
                sb.append(str2);
                str = sb.toString();
                af.b("bitlib_device_id", str);
                return str;
            }
        }
        String a3 = a();
        if (TextUtils.isEmpty(a3)) {
            str = cn.fly.verify.util.a.c(UUID.randomUUID().toString()) + "4";
            af.b("bitlib_device_id", str);
            return str;
        }
        sb = new StringBuilder();
        sb.append(cn.fly.verify.util.a.c(a3));
        str2 = "5";
        sb.append(str2);
        str = sb.toString();
        af.b("bitlib_device_id", str);
        return str;
    }

    public static String b(String str, String str2) throws NoSuchAlgorithmException {
        return android.util.Base64.encodeToString(b(str + str2), 2);
    }

    public static void c(Context context) {
        try {
            int a2 = af.a("pkcs", 7);
            String a3 = af.a("pkresult", "");
            if (!TextUtils.isEmpty(a3)) {
                String[] split = a3.split(":");
                if (split.length > 1 && System.currentTimeMillis() - Long.parseLong(split[0]) < a2 * 86400000) {
                    return;
                }
            }
            String a4 = af.a("pkvl", "");
            if (TextUtils.isEmpty(a4)) {
                return;
            }
            String[] split2 = TextUtils.split(a4, ":");
            if (split2.length < 2) {
                return;
            }
            String[] split3 = TextUtils.split(split2[1], ",");
            int parseInt = Integer.parseInt(split2[0]);
            BigInteger bigInteger = new BigInteger(new byte[]{(byte) ((parseInt >> 8) & 255), (byte) (parseInt & 255)});
            for (int i = 0; i < Math.ceil((split3.length * 1.0d) / 8.0d); i++) {
                for (int i2 = 0; i2 < 8; i2++) {
                    int i3 = (i * 8) + i2;
                    if (i3 <= split3.length - 1) {
                        bigInteger = bigInteger.shiftLeft(1);
                        if (a(context, split3[i3])) {
                            bigInteger = bigInteger.add(new BigInteger("1"));
                        }
                    }
                }
            }
            af.b("pkresult", System.currentTimeMillis() + ":" + bigInteger.toString());
        } catch (Throwable unused) {
        }
    }

    public static String a(String str, String str2) {
        if (str == null || str.length() < 17 || str2 == null) {
            return null;
        }
        String substring = str.substring(9, 13);
        StringBuilder sb = new StringBuilder();
        if (str2.length() == 32) {
            String substring2 = str.substring(14, 17);
            String substring3 = str2.substring(0, 3);
            sb.append('B');
            sb.append(substring);
            sb.append('t');
            sb.append(substring2);
            sb.append('b');
            sb.append(str);
            sb.append(substring3);
        } else {
            sb.append(substring);
        }
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(sb.toString().getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b2 : digest) {
                sb2.append(String.format("%02x", Integer.valueOf(b2 & 255)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }

    public static String b(String str, String str2, byte[] bArr, boolean z) throws Throwable {
        byte[] decode = z ? android.util.Base64.decode(str, 2) : a(str);
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr));
        return new String(cipher.doFinal(decode), "UTF-8");
    }

    public static String a(String str, String str2, byte[] bArr, boolean z) throws Throwable {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        byte[] bytes = str.getBytes("UTF-8");
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] doFinal = cipher.doFinal(bytes);
        return z ? android.util.Base64.encodeToString(doFinal, 2) : b(doFinal);
    }

    public static String b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i * 2;
            byte[] bArr3 = d;
            bArr2[i2] = bArr3[(bArr[i] >> 4) & 15];
            bArr2[i2 + 1] = bArr3[bArr[i] & 15];
        }
        return new String(bArr2);
    }

    public static String a(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[bArr.length];
            for (int i = 0; i < bArr.length; i++) {
                bArr2[i] = bArr[i];
                for (byte b2 : f1585a) {
                    bArr2[i] = (byte) (b2 ^ bArr2[i]);
                }
            }
            return new String(bArr2);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static byte[] b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.reset();
        return messageDigest.digest(str.getBytes(Charset.forName("UTF-8")));
    }

    private static boolean a(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static byte[] a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            bArr[i] = (byte) ((a(str.charAt(i2)) << 4) | a(str.charAt(i2 + 1)));
            i++;
            i2 += 2;
        }
        return bArr;
    }
}
