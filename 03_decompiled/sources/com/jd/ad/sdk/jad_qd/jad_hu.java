package com.jd.ad.sdk.jad_qd;

import android.os.Build;
import com.jd.ad.sdk.jad_qd.jad_fs;
import com.jd.ad.sdk.jad_uh.jad_an;
import com.jd.ad.sdk.multi.BuildConfig;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_hu {
    public static long jad_an;

    public static String jad_an() {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an(CacheDataUtils.DEVICE_KEY_OS_VERSION)) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an(CacheDataUtils.DEVICE_KEY_OS_VERSION, true)) {
            return jad_anVar.jad_dq(CacheDataUtils.DEVICE_KEY_OS_VERSION);
        }
        str = Build.VERSION.RELEASE;
        jad_anVar.jad_bo(CacheDataUtils.DEVICE_KEY_OS_VERSION, str);
        return str;
    }

    public static String jad_bo() {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an("osUpdateTime")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("osUpdateTime", true)) {
            return jad_anVar.jad_dq("osUpdateTime");
        }
        str = "" + Build.TIME;
        jad_anVar.jad_bo("osUpdateTime", str);
        return str;
    }

    public static String jad_cp() {
        if (!jad_fs.jad_an.jad_an.jad_an("osApiVersion")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("osApiVersion", true)) {
            return jad_anVar.jad_dq("osApiVersion");
        }
        StringBuilder jad_an2 = com.jd.ad.sdk.jad_bo.jad_bo.jad_an("");
        jad_an2.append(Build.VERSION.SDK_INT);
        String sb = jad_an2.toString();
        jad_anVar.jad_bo("osApiVersion", sb);
        return sb;
    }

    public static String jad_dq() {
        String str = "";
        if (!jad_fs.jad_an.jad_an.jad_an("ua")) {
            return "";
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("ua", true)) {
            return jad_anVar.jad_dq("ua");
        }
        str = System.getProperty("http.agent") + " JADYunSDK/" + BuildConfig.VERSION_NAME;
        jad_anVar.jad_bo("ua", str);
        return str;
    }

    public static boolean jad_er() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            com.jd.ad.sdk.jad_pc.jad_an jad_an2 = com.jd.ad.sdk.jad_re.jad_an.jad_an();
            int i = 10;
            if (jad_an2 != null) {
                i = Math.max(10, jad_an2.jad_wj);
            }
            long j = i * 1000;
            long j2 = jad_an;
            return j2 == 0 || currentTimeMillis - j2 > j;
        } catch (Exception unused) {
            return true;
        }
    }

    public static int jad_fs() {
        if (!jad_fs.jad_an.jad_an.jad_an("tbAppInstalled")) {
            return -1;
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("tbAppInstalled", true)) {
            return jad_anVar.jad_cp("tbAppInstalled");
        }
        if (!jad_er()) {
            return -1;
        }
        jad_an = System.currentTimeMillis();
        boolean jad_an2 = com.jd.ad.sdk.jad_fq.jad_bo.jad_an("com.taobao.taobao");
        jad_anVar.jad_bo("tbAppInstalled", Integer.valueOf(jad_an2 ? 1 : 0));
        return jad_an2 ? 1 : 0;
    }

    public static int jad_jt() {
        if (!jad_fs.jad_an.jad_an.jad_an("wcAppInstalled")) {
            return -1;
        }
        com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
        if (jad_anVar.jad_an("wcAppInstalled", true)) {
            return jad_anVar.jad_cp("wcAppInstalled");
        }
        if (!jad_er()) {
            return -1;
        }
        jad_an = System.currentTimeMillis();
        boolean jad_an2 = com.jd.ad.sdk.jad_fq.jad_bo.jad_an("com.tencent.mm");
        jad_anVar.jad_bo("wcAppInstalled", Integer.valueOf(jad_an2 ? 1 : 0));
        return jad_an2 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    public static synchronized int jad_an(boolean z) {
        synchronized (jad_hu.class) {
            try {
                int i = -1;
                if (!jad_fs.jad_an.jad_an.jad_an("jdAppInstalled")) {
                    return -1;
                }
                com.jd.ad.sdk.jad_uh.jad_an jad_anVar = jad_an.jad_bo.jad_an;
                if (jad_anVar.jad_an("jdAppInstalled", true) && !jad_er()) {
                    i = jad_anVar.jad_cp("jdAppInstalled");
                } else if (z) {
                    i = com.jd.ad.sdk.jad_fq.jad_bo.jad_an("com.jingdong.app.mall");
                    jad_anVar.jad_bo("jdAppInstalled", Integer.valueOf((int) i));
                    jad_an = System.currentTimeMillis();
                }
                return i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
