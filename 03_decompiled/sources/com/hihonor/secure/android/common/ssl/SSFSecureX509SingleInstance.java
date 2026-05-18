package com.hihonor.secure.android.common.ssl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import com.hihonor.secure.android.common.ssl.util.BksUtil;
import com.hihonor.secure.android.common.ssl.util.e;
import com.hihonor.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class SSFSecureX509SingleInstance {
    private static final String TAG = "SSFSecureX509SingleInstance";
    private static volatile SecureX509TrustManager r;

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context context) throws CertificateException, NoSuchAlgorithmException, KeyStoreException, IOException {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        com.hihonor.secure.android.common.ssl.util.c.setContext(context);
        if (r == null) {
            synchronized (SSFSecureX509SingleInstance.class) {
                try {
                    if (r == null) {
                        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
                        if (filesBksIS == null) {
                            g.c(TAG, "get assets bks");
                            filesBksIS = context.getAssets().open(SecureX509TrustManager.A);
                        } else {
                            g.c(TAG, "get files bks");
                        }
                        r = new SecureX509TrustManager(filesBksIS, "", true);
                        new e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, context);
                    }
                } finally {
                }
            }
        }
        return r;
    }

    public static void updateBks(InputStream inputStream) {
        String str = TAG;
        g.c(str, "update bks");
        if (inputStream == null || r == null) {
            return;
        }
        r = new SecureX509TrustManager(inputStream, "", true);
        SSFCompatiableSystemCA.a(r);
        SASFCompatiableSystemCA.a(r);
        if (r == null || r.getAcceptedIssuers() == null) {
            return;
        }
        g.b(str, "after updata bks , ca size is : " + r.getAcceptedIssuers().length);
    }
}
