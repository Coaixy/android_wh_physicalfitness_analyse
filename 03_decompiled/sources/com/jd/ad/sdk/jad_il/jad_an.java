package com.jd.ad.sdk.jad_il;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.jd.ad.sdk.jad_jm.jad_cp;
import com.jd.ad.sdk.jad_kn.jad_dq;
import com.jd.android.sdk.coreinfo.util.Logger;
import com.kuaishou.weapon.p0.an;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    public static Context jad_an = null;
    public static boolean jad_bo = false;

    public static String jad_an() {
        int myPid = Process.myPid();
        HashSet hashSet = new HashSet();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(String.format(Locale.ENGLISH, "/proc/%d/maps", Integer.valueOf(myPid))));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(PPSLabelView.Code);
                    if (split.length > 0) {
                        String str = split[split.length - 1];
                        if (str.endsWith(".so") && str.startsWith("/data") && !str.contains("com.jingdong.app.mall")) {
                            String[] strArr = com.jd.ad.sdk.jad_jm.jad_bo.jad_an;
                            int length = strArr.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    hashSet.add(str);
                                    break;
                                }
                                if (Pattern.matches(strArr[i], str)) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                } catch (Exception unused) {
                    bufferedReader = bufferedReader2;
                    jad_cp.jad_an(bufferedReader);
                    return hashSet.toString();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    jad_cp.jad_an(bufferedReader);
                    throw th;
                }
            }
            jad_cp.jad_an(bufferedReader2);
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return hashSet.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|2|3|(2:29|30)|5|6|7|8|(8:10|(1:12)|13|14|(1:16)|(1:18)|21|22)|26|(0)|13|14|(0)|(0)|21|22) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: Exception -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003f, blocks: (B:30:0x000b, B:12:0x0022, B:18:0x0038), top: B:29:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: Exception -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x003f, blocks: (B:30:0x000b, B:12:0x0022, B:18:0x0038), top: B:29:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_bo() {
        /*
            android.content.Context r0 = com.jd.ad.sdk.jad_il.jad_an.jad_an
            r1 = 0
            boolean r2 = android.os.Debug.isDebuggerConnected()     // Catch: java.lang.Exception -> L8
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 == 0) goto L12
            long r2 = com.jd.ad.sdk.jad_kn.jad_an.jad_an     // Catch: java.lang.Exception -> L3f
            r4 = 1
            long r2 = r2 | r4
            com.jd.ad.sdk.jad_kn.jad_an.jad_an = r2     // Catch: java.lang.Exception -> L3f
        L12:
            r2 = 1
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()     // Catch: java.lang.Exception -> L1f
            int r3 = r3.flags     // Catch: java.lang.Exception -> L1f
            r3 = r3 & 2
            if (r3 == 0) goto L1f
            r3 = r2
            goto L20
        L1f:
            r3 = r1
        L20:
            if (r3 == 0) goto L29
            long r3 = com.jd.ad.sdk.jad_kn.jad_an.jad_an     // Catch: java.lang.Exception -> L3f
            r5 = 2
            long r3 = r3 | r5
            com.jd.ad.sdk.jad_kn.jad_an.jad_an = r3     // Catch: java.lang.Exception -> L3f
        L29:
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Exception -> L36
            java.lang.String r3 = "adb_enabled"
            int r0 = android.provider.Settings.Secure.getInt(r0, r3, r1)     // Catch: java.lang.Exception -> L36
            if (r0 <= 0) goto L36
            r1 = r2
        L36:
            if (r1 == 0) goto L3f
            long r0 = com.jd.ad.sdk.jad_kn.jad_an.jad_an     // Catch: java.lang.Exception -> L3f
            r2 = 4
            long r0 = r0 | r2
            com.jd.ad.sdk.jad_kn.jad_an.jad_an = r0     // Catch: java.lang.Exception -> L3f
        L3f:
            long r0 = com.jd.ad.sdk.jad_kn.jad_an.jad_an
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_il.jad_an.jad_bo():java.lang.String");
    }

    public static int jad_cp() {
        Context context = jad_an;
        try {
            boolean z = !new jad_dq(context).jad_cp();
            if (com.jd.ad.sdk.jad_kn.jad_bo.jad_an("ro.product.cpu.abi").contains("x86")) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 1;
            }
            if (com.jd.ad.sdk.jad_kn.jad_bo.jad_an("ro.product.cpu.abilist").contains("x86")) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 2;
            }
            if (!context.getPackageManager().hasSystemFeature("android.hardware.camera")) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 8;
            }
            if (!context.getPackageManager().hasSystemFeature("android.hardware.camera.flash") && z) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 16;
            }
            int i = 0;
            while (true) {
                String[] strArr = com.jd.ad.sdk.jad_kn.jad_bo.jad_bo;
                if (i >= strArr.length) {
                    break;
                }
                if (new File(strArr[i]).exists()) {
                    com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 64;
                    break;
                }
                i++;
            }
            if (com.jd.ad.sdk.jad_kn.jad_bo.jad_an()) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 128;
            }
            if (TextUtils.isEmpty(com.jd.ad.sdk.jad_kn.jad_bo.jad_an("gsm.version.baseband")) && z) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 256;
            }
            String jad_bo2 = com.jd.ad.sdk.jad_kn.jad_bo.jad_bo();
            if (jad_bo2.contains("intel") || jad_bo2.contains("amd")) {
                com.jd.ad.sdk.jad_kn.jad_bo.jad_an |= 512;
            }
        } catch (Exception unused) {
        }
        return (int) com.jd.ad.sdk.jad_kn.jad_bo.jad_an;
    }

    public static String jad_dq() {
        Boolean bool;
        try {
            if (com.jd.ad.sdk.jad_kn.jad_cp.jad_an(jad_an).booleanValue()) {
                com.jd.ad.sdk.jad_kn.jad_cp.jad_an |= 2;
            }
            if (com.jd.ad.sdk.jad_kn.jad_cp.jad_an().booleanValue()) {
                com.jd.ad.sdk.jad_kn.jad_cp.jad_an |= 4;
            }
            try {
                try {
                    Class.forName("de.robv.android.xposed.XC_MethodHook");
                    bool = Boolean.TRUE;
                } catch (Exception unused) {
                    Class.forName(an.f6325a);
                    bool = Boolean.FALSE;
                }
            } catch (Exception unused2) {
                bool = Boolean.FALSE;
            }
            if (bool.booleanValue()) {
                com.jd.ad.sdk.jad_kn.jad_cp.jad_an |= 8;
            }
            Boolean bool2 = Boolean.FALSE;
            try {
                if (System.getProperty("vxp") != null) {
                    bool2 = Boolean.TRUE;
                }
            } catch (Exception unused3) {
            }
            if (bool2.booleanValue()) {
                com.jd.ad.sdk.jad_kn.jad_cp.jad_an |= 16;
            }
        } catch (Exception unused4) {
        }
        return String.valueOf(com.jd.ad.sdk.jad_kn.jad_cp.jad_an);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        com.jd.ad.sdk.jad_kn.jad_er.jad_an |= 64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_er() {
        /*
            android.content.Context r0 = com.jd.ad.sdk.jad_il.jad_an.jad_an
            boolean r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an(r0)     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Lf
            long r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an     // Catch: java.lang.Exception -> Lad
            r3 = 1
            long r1 = r1 | r3
            com.jd.ad.sdk.jad_kn.jad_er.jad_an = r1     // Catch: java.lang.Exception -> Lad
        Lf:
            java.io.File r1 = r0.getFilesDir()     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = r1.getPath()     // Catch: java.lang.Exception -> Lad
            java.lang.String[] r2 = com.jd.ad.sdk.jad_kn.jad_er.jad_cp     // Catch: java.lang.Exception -> Lad
            int r3 = r2.length     // Catch: java.lang.Exception -> Lad
            r4 = 0
            r5 = r4
        L1c:
            if (r5 >= r3) goto L31
            r6 = r2[r5]     // Catch: java.lang.Exception -> Lad
            boolean r6 = r1.contains(r6)     // Catch: java.lang.Exception -> Lad
            if (r6 == 0) goto L2e
            long r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an     // Catch: java.lang.Exception -> Lad
            r5 = 2
            long r1 = r1 | r5
            com.jd.ad.sdk.jad_kn.jad_er.jad_an = r1     // Catch: java.lang.Exception -> Lad
            goto L31
        L2e:
            int r5 = r5 + 1
            goto L1c
        L31:
            boolean r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto L3e
            long r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an     // Catch: java.lang.Exception -> Lad
            r5 = 4
            long r1 = r1 | r5
            com.jd.ad.sdk.jad_kn.jad_er.jad_an = r1     // Catch: java.lang.Exception -> Lad
        L3e:
            android.net.LocalServerSocket r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_bo     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto L43
            goto L56
        L43:
            android.net.LocalServerSocket r1 = new android.net.LocalServerSocket     // Catch: java.io.IOException -> L4f java.lang.Exception -> Lad
            java.lang.String r2 = r0.getPackageName()     // Catch: java.io.IOException -> L4f java.lang.Exception -> Lad
            r1.<init>(r2)     // Catch: java.io.IOException -> L4f java.lang.Exception -> Lad
            com.jd.ad.sdk.jad_kn.jad_er.jad_bo = r1     // Catch: java.io.IOException -> L4f java.lang.Exception -> Lad
            goto L56
        L4f:
            long r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an     // Catch: java.lang.Exception -> Lad
            r5 = 16
            long r1 = r1 | r5
            com.jd.ad.sdk.jad_kn.jad_er.jad_an = r1     // Catch: java.lang.Exception -> Lad
        L56:
            java.lang.String r1 = r0.getPackageName()     // Catch: java.lang.Exception -> Lad
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Lad
            if (r2 == 0) goto L61
            goto L80
        L61:
            java.lang.String r2 = "com.jingdong.app.mall"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 != 0) goto L79
            java.lang.String r2 = "com.jd.pingou"
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r2 != 0) goto L79
            java.lang.String r2 = "com.jd.jdlite"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto L80
        L79:
            long r1 = com.jd.ad.sdk.jad_kn.jad_er.jad_an     // Catch: java.lang.Exception -> Lad
            r5 = 32
            long r1 = r1 | r5
            com.jd.ad.sdk.jad_kn.jad_er.jad_an = r1     // Catch: java.lang.Exception -> Lad
        L80:
            java.util.List r0 = com.jd.ad.sdk.jad_jm.jad_an.jad_an(r0)     // Catch: java.lang.Exception -> Lad
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lad
        L88:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> Lad
            if (r1 == 0) goto Lad
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> Lad
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lad
            java.lang.String[] r2 = com.jd.ad.sdk.jad_kn.jad_er.jad_cp     // Catch: java.lang.Exception -> Lad
            int r3 = r2.length     // Catch: java.lang.Exception -> Lad
            r5 = r4
        L98:
            if (r5 >= r3) goto L88
            r6 = r2[r5]     // Catch: java.lang.Exception -> Lad
            boolean r6 = r1.contains(r6)     // Catch: java.lang.Exception -> Lad
            if (r6 == 0) goto Laa
            long r0 = com.jd.ad.sdk.jad_kn.jad_er.jad_an     // Catch: java.lang.Exception -> Lad
            r2 = 64
            long r0 = r0 | r2
            com.jd.ad.sdk.jad_kn.jad_er.jad_an = r0     // Catch: java.lang.Exception -> Lad
            goto Lad
        Laa:
            int r5 = r5 + 1
            goto L98
        Lad:
            long r0 = com.jd.ad.sdk.jad_kn.jad_er.jad_an
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_il.jad_an.jad_er():java.lang.String");
    }

    public static boolean jad_fs() {
        try {
            return ((KeyguardManager) jad_an.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        } catch (Exception e) {
            Logger.e("AntiSDK", e.getMessage());
            return false;
        }
    }

    public static boolean jad_jt() {
        try {
            return !((PowerManager) jad_an.getSystemService("power")).isScreenOn();
        } catch (Exception e) {
            Logger.e("AntiSDK", e.getMessage());
            return false;
        }
    }
}
