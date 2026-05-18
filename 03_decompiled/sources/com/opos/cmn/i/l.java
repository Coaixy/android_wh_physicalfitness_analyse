package com.opos.cmn.i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f7504a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final PackageInfo f7505a;
        public final Signature[] b;

        public a(PackageInfo packageInfo, Signature[] signatureArr) {
            this.f7505a = packageInfo;
            this.b = signatureArr;
        }
    }

    public static final a a(Context context, String str) {
        SigningInfo signingInfo;
        Signature[] apkContentsSigners;
        PackageManager packageManager = context.getPackageManager();
        try {
            if (Build.VERSION.SDK_INT < 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 192);
                if (packageInfo == null) {
                    return null;
                }
                return new a(packageInfo, packageInfo.signatures);
            }
            PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 134217856);
            if (packageInfo2 == null) {
                return null;
            }
            signingInfo = packageInfo2.signingInfo;
            apkContentsSigners = signingInfo.getApkContentsSigners();
            return new a(packageInfo2, apkContentsSigners);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return null;
        }
    }

    public static final String a(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("sha256");
        messageDigest.update(str.getBytes());
        return a(messageDigest.digest());
    }

    public static final String a(String str, Signature signature) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(signature.toByteArray());
        return a(messageDigest.digest());
    }

    public static final String a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f7504a;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static final Signature[] a(Context context) {
        a a2 = a(context, context.getPackageName());
        if (a2 != null) {
            return a2.b;
        }
        return null;
    }
}
