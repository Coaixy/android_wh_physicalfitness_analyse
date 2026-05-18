package com.volcengine.mobsecBiz.metasec.ml;

import android.content.Context;
import com.volcengine.mobsecBiz.matrix.pgla;
import ms.bz.bd.c.Pgl.p0;
import ms.bz.bd.c.Pgl.pblz;
import ms.bz.bd.c.Pgl.q0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PglMSManagerUtils {
    private PglMSManagerUtils() {
    }

    public static synchronized PglMSManager get(String str) {
        PglMSManager pglMSManager;
        synchronized (PglMSManagerUtils.class) {
            p0 ix = q0.ix(str);
            pglMSManager = ix != null ? new PglMSManager(ix) : null;
        }
        return pglMSManager;
    }

    public static synchronized boolean init(Context context, PglMSConfig pglMSConfig) {
        boolean st;
        synchronized (PglMSManagerUtils.class) {
            st = q0.st(context, pglMSConfig.a());
        }
        return st;
    }

    public static synchronized void initToken(String str) {
        synchronized (PglMSManagerUtils.class) {
            q0.st(str);
        }
    }

    public static void pause() {
        int i = q0.st;
        int i2 = pblz.st;
        pgla.a(67108868, 0, 0L, null, null);
    }

    public static void resume() {
        int i = q0.st;
        int i2 = pblz.st;
        pgla.a(67108869, 0, 0L, null, null);
    }

    public static String versionInfo() {
        int i = q0.st;
        int i2 = pblz.st;
        return (String) pgla.a(67108867, 0, 0L, null, null);
    }
}
