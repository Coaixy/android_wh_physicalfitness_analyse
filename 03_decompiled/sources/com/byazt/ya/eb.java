package com.byazt.ya;

import android.content.Context;
import android.os.Trace;
import com.alibaba.idst.nui.FileUtil;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 50, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static int dm = 0;
    public static String[] eb = null;
    public static boolean ix = false;
    public static boolean k = true;
    public static boolean l = true;
    public static com.byazt.qm.re lg = null;
    public static com.byazt.qm.eb m = null;
    public static int mi = 0;
    public static long[] re = null;
    public static volatile com.byazt.qm.mi sl = null;
    public static boolean st = false;
    public static volatile com.byazt.qm.dm v;

    public static float ix(String str) {
        int i = dm;
        if (i > 0) {
            dm = i - 1;
            return 0.0f;
        }
        if (!ix) {
            return 0.0f;
        }
        int i2 = mi - 1;
        mi = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(eb[i2])) {
            Trace.endSection();
            return (System.nanoTime() - re[mi]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + eb[mi] + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    public static void st(String str) {
        if (ix) {
            int i = mi;
            if (i == 20) {
                dm++;
                return;
            }
            eb[i] = str;
            re[i] = System.nanoTime();
            Trace.beginSection(str);
            mi++;
        }
    }

    public static com.byazt.qm.dm st(Context context) {
        com.byazt.qm.dm dmVar = v;
        if (dmVar == null) {
            synchronized (com.byazt.qm.dm.class) {
                try {
                    dmVar = v;
                    if (dmVar == null) {
                        com.byazt.qm.mi ix2 = ix(context);
                        com.byazt.qm.re reVar = lg;
                        if (reVar == null) {
                            reVar = new com.byazt.qm.ix();
                        }
                        dmVar = new com.byazt.qm.dm(ix2, reVar);
                        v = dmVar;
                    }
                } finally {
                }
            }
        }
        return dmVar;
    }

    public static com.byazt.qm.mi ix(Context context) {
        if (!l) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.byazt.qm.mi miVar = sl;
        if (miVar == null) {
            synchronized (com.byazt.qm.mi.class) {
                try {
                    miVar = sl;
                    if (miVar == null) {
                        com.byazt.qm.eb ebVar = m;
                        if (ebVar == null) {
                            ebVar = new com.byazt.qm.eb() { // from class: com.byazt.ya.eb.1
                                @Override // com.byazt.qm.eb
                                public File st() {
                                    return new File(com.byazt.nt.ix.ix(applicationContext), "lottie_network_cache");
                                }
                            };
                        }
                        miVar = new com.byazt.qm.mi(ebVar);
                        sl = miVar;
                    }
                } finally {
                }
            }
        }
        return miVar;
    }

    public static boolean st() {
        return k;
    }
}
