package com.hihonor.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class j {
    private static final String A = "rootcas.bks";
    private static final String B = "";
    private static final String D = "bks";
    private static final String TAG = "X509CertificateUtil";
    private static final String ap = "052root";
    private static final String aq = "incas.bks";
    private static final String ar = "hihonor application integration ca";
    private Context k;

    public j(Context context) {
        this.k = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.security.KeyStore] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.InputStream] */
    public X509Certificate f(String str, String str2) {
        ?? r5;
        ?? r0 = null;
        X509Certificate x509Certificate = null;
        try {
            try {
                ?? keyStore = KeyStore.getInstance("bks");
                r5 = this.k.getAssets().open(str);
                try {
                    r5.reset();
                    keyStore.load(r5, "".toCharArray());
                    X509Certificate x509Certificate2 = (X509Certificate) keyStore.getCertificate(str2);
                    f.c((InputStream) r5);
                    x509Certificate = x509Certificate2;
                    str = r5;
                } catch (IOException e) {
                    e = e;
                    g.e(TAG, "loadBksCA: exception : " + e.getMessage());
                    f.c((InputStream) r5);
                    str = r5;
                    return x509Certificate;
                } catch (KeyStoreException e2) {
                    e = e2;
                    g.e(TAG, "loadBksCA: exception : " + e.getMessage());
                    f.c((InputStream) r5);
                    str = r5;
                    return x509Certificate;
                } catch (NoSuchAlgorithmException e3) {
                    e = e3;
                    g.e(TAG, "loadBksCA: exception : " + e.getMessage());
                    f.c((InputStream) r5);
                    str = r5;
                    return x509Certificate;
                } catch (CertificateException e4) {
                    e = e4;
                    g.e(TAG, "loadBksCA: exception : " + e.getMessage());
                    f.c((InputStream) r5);
                    str = r5;
                    return x509Certificate;
                }
            } catch (Throwable th) {
                th = th;
                r0 = str;
                f.c((InputStream) r0);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            r5 = 0;
            g.e(TAG, "loadBksCA: exception : " + e.getMessage());
            f.c((InputStream) r5);
            str = r5;
            return x509Certificate;
        } catch (KeyStoreException e6) {
            e = e6;
            r5 = 0;
            g.e(TAG, "loadBksCA: exception : " + e.getMessage());
            f.c((InputStream) r5);
            str = r5;
            return x509Certificate;
        } catch (NoSuchAlgorithmException e7) {
            e = e7;
            r5 = 0;
            g.e(TAG, "loadBksCA: exception : " + e.getMessage());
            f.c((InputStream) r5);
            str = r5;
            return x509Certificate;
        } catch (CertificateException e8) {
            e = e8;
            r5 = 0;
            g.e(TAG, "loadBksCA: exception : " + e.getMessage());
            f.c((InputStream) r5);
            str = r5;
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            f.c((InputStream) r0);
            throw th;
        }
        return x509Certificate;
    }

    public X509Certificate l() {
        return f("rootcas.bks", "052root");
    }

    public X509Certificate m() {
        return f(aq, ar);
    }
}
