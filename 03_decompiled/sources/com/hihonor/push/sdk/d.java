package com.hihonor.push.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static volatile h1 f5172a;
    public static final d b = new d();

    public final void a(Context context) {
        if (f5172a == null) {
            f5172a = new h1(context, "push");
        }
    }

    public synchronized String b(Context context) {
        String str;
        try {
            a(context);
            str = "";
            SharedPreferences sharedPreferences = f5172a.f5183a;
            if (sharedPreferences != null && sharedPreferences.contains("key_push_token")) {
                SharedPreferences sharedPreferences2 = f5172a.f5183a;
                if (sharedPreferences2 == null || !sharedPreferences2.contains("key_aes_gcm")) {
                    f5172a.a("key_push_token");
                } else {
                    SharedPreferences sharedPreferences3 = f5172a.f5183a;
                    String string = sharedPreferences3 != null ? sharedPreferences3.getString("key_push_token", "") : "";
                    SharedPreferences sharedPreferences4 = f5172a.f5183a;
                    byte[] decode = Base64.decode(sharedPreferences4 != null ? sharedPreferences4.getString("key_aes_gcm", "") : "", 0);
                    String str2 = "";
                    if (!TextUtils.isEmpty(string) && decode != null && decode.length >= 16) {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(decode, "AES");
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            String substring = string.substring(0, 24);
                            String substring2 = string.substring(24);
                            if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(substring2)) {
                                cipher.init(2, secretKeySpec, new GCMParameterSpec(128, b.a(substring)));
                                str2 = new String(cipher.doFinal(b.a(substring2)), StandardCharsets.UTF_8);
                            }
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    }
                    if (TextUtils.isEmpty(str2)) {
                        f5172a.a("key_aes_gcm");
                        f5172a.a("key_push_token");
                    } else {
                        str = str2;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public synchronized void a(Context context, String str) {
        byte[] bArr;
        byte[] bArr2;
        try {
            a(context);
            if (TextUtils.isEmpty(str)) {
                f5172a.a("key_push_token");
            } else {
                String a2 = b.a(context, context.getPackageName());
                byte[] a3 = b.a("EA23F5B8C7577CDC744ABD1C6D7E143D5123F8F282BF4E7853C1EC86BD2EDD22");
                byte[] a4 = b.a(a2);
                try {
                    bArr = new byte[32];
                    new SecureRandom().nextBytes(bArr);
                } catch (Exception unused) {
                    bArr = new byte[0];
                }
                String encodeToString = Base64.encodeToString(b.a(b.a(b.a(b.a(a3, -4), a4), 6), bArr), 0);
                boolean a5 = f5172a.a("key_aes_gcm", encodeToString);
                byte[] decode = Base64.decode(encodeToString, 0);
                String str2 = "";
                if (!TextUtils.isEmpty(str) && decode != null && decode.length >= 16) {
                    try {
                        try {
                            bArr2 = new byte[12];
                            new SecureRandom().nextBytes(bArr2);
                        } catch (Exception unused2) {
                            bArr2 = new byte[0];
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        SecretKeySpec secretKeySpec = new SecretKeySpec(decode, "AES");
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr2));
                        byte[] doFinal = cipher.doFinal(bytes);
                        if (doFinal != null && doFinal.length != 0) {
                            str2 = b.a(bArr2) + b.a(doFinal);
                        }
                    } catch (GeneralSecurityException e) {
                        e.getMessage();
                    }
                }
                if (a5 && !TextUtils.isEmpty(str2)) {
                    f5172a.a("key_push_token", str2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
