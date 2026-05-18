package com.igexin.push.config;

import com.huawei.hms.framework.common.ContainerUtils;
import com.igexin.push.g.k;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static String f6052a = "FileConfig";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052 A[Catch: all -> 0x0084, Exception -> 0x00e1, TryCatch #18 {Exception -> 0x00e1, all -> 0x0084, blocks: (B:11:0x0045, B:13:0x0052, B:16:0x007c, B:17:0x0083, B:19:0x0086), top: B:10:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f A[Catch: all -> 0x00af, Exception -> 0x00c5, TryCatch #16 {Exception -> 0x00c5, all -> 0x00af, blocks: (B:24:0x0099, B:26:0x009f, B:29:0x00a7), top: B:23:0x0099 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4 A[EDGE_INSN: B:33:0x00b4->B:34:0x00b4 BREAK  A[LOOP:0: B:23:0x0099->B:31:0x0099], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.content.res.AssetManager] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.config.e.a():void");
    }

    public static int b() {
        try {
            k.l();
            Boolean a2 = com.igexin.push.core.d.c.a().a(com.igexin.push.core.d.c.f6128a);
            int i = a2 == null ? -1 : a2.booleanValue() ? 1 : 0;
            com.igexin.c.a.c.a.a(f6052a + "|getGuardMeFromFile gm= " + i, new Object[0]);
            return i;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return -1;
        }
    }

    public static int c() {
        try {
            Boolean a2 = com.igexin.push.core.d.c.a().a(com.igexin.push.core.d.c.b);
            int i = a2 == null ? -1 : a2.booleanValue() ? 1 : 0;
            com.igexin.c.a.c.a.a(f6052a + "|getGuardOthersFromFile gm= " + i, new Object[0]);
            return i;
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
            return -1;
        }
    }

    private static void a(InputStream inputStream) {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            try {
                                bufferedReader2.close();
                                return;
                            } catch (Exception e) {
                                com.igexin.c.a.c.a.a(e);
                                return;
                            }
                        }
                        if (!readLine.startsWith("#")) {
                            String[] split = readLine.split(ContainerUtils.KEY_VALUE_DELIMITER);
                            char c = 2;
                            if (split.length >= 2) {
                                String trim = split[0].trim();
                                String trim2 = split[1].trim();
                                switch (trim.hashCode()) {
                                    case -1784363506:
                                        if (trim.equals("sdk.readlocalcell.enable")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1734610495:
                                        if (trim.equals("sdk.enter.backup.detect.failed.cnt")) {
                                            c = '\r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1286040506:
                                        if (trim.equals("sdk.detect.ip.expired.time")) {
                                            c = 15;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1050591911:
                                        if (trim.equals("sdk.feature.setsilenttime.enable")) {
                                            c = '\t';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1004501973:
                                        if (trim.equals("sdk.config_address")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -416668775:
                                        if (trim.equals("sdk.feature.setsockettimeout.enable")) {
                                            c = 11;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -367623287:
                                        if (trim.equals("sdk.address.id")) {
                                            c = 18;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -52474114:
                                        if (trim.equals("sdk.feature.sendmessage.enable")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 85426222:
                                        if (trim.equals("sdk.cm_address_backup")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 178406040:
                                        if (trim.equals("sdk.stay.backup.time")) {
                                            c = '\f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 275980049:
                                        if (trim.equals("sdk.login.failed.cnt")) {
                                            c = 14;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 352273926:
                                        if (trim.equals("sdk.feature.setheartbeatinterval.enable")) {
                                            c = '\n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 914256432:
                                        if (trim.equals("sdk.bi_address")) {
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1188929677:
                                        if (trim.equals("sdk.feature.settag.enable")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1457933893:
                                        if (trim.equals("sdk.log_address")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1488582065:
                                        if (trim.equals("sdk.address.key")) {
                                            c = 17;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1603576119:
                                        if (trim.equals("sdk.domainbackup.enable")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1676315519:
                                        if (trim.equals("sdk.detect.interval.time")) {
                                            c = 16;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2077859667:
                                        if (trim.equals("sdk.cm_address")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        SDKUrlConfig.setXfrAddressIps(trim2.split(","));
                                        break;
                                    case 1:
                                        SDKUrlConfig.CONFIG_ADDRESS_IPS = trim2.split(",");
                                        break;
                                    case 2:
                                        SDKUrlConfig.BI_ADDRESS_IPS = trim2.split(",");
                                        break;
                                    case 3:
                                        SDKUrlConfig.LOG_ADDRESS_IPS = trim2.split(",");
                                        break;
                                    case 4:
                                        SDKUrlConfig.XFR_ADDRESS_BAK = trim2.split(",");
                                        break;
                                    case 5:
                                        d.g = Boolean.parseBoolean(trim2);
                                        break;
                                    case 6:
                                        d.h = Boolean.parseBoolean(trim2);
                                        break;
                                    case 7:
                                        d.j = Boolean.parseBoolean(trim2);
                                        break;
                                    case '\b':
                                        d.k = Boolean.parseBoolean(trim2);
                                        break;
                                    case '\t':
                                        d.l = Boolean.parseBoolean(trim2);
                                        break;
                                    case '\n':
                                        d.m = Boolean.parseBoolean(trim2);
                                        break;
                                    case 11:
                                        d.n = Boolean.parseBoolean(trim2);
                                        break;
                                    case '\f':
                                        d.r = Long.parseLong(trim2) * 1000;
                                        break;
                                    case '\r':
                                        d.s = Integer.parseInt(trim2);
                                        break;
                                    case 14:
                                        d.t = Integer.parseInt(trim2);
                                        break;
                                    case 15:
                                        d.u = Long.parseLong(trim2) * 1000;
                                        break;
                                    case 16:
                                        d.v = Long.parseLong(trim2) * 1000;
                                        break;
                                    case 17:
                                        com.igexin.push.g.g.f6291a = trim2;
                                        break;
                                    case 18:
                                        com.igexin.push.g.g.b = trim2;
                                        break;
                                }
                                com.igexin.c.a.c.a.a(f6052a + "|loadConfigFromFile, config line:" + readLine, new Object[0]);
                            }
                        }
                    } catch (Exception unused) {
                        bufferedReader = bufferedReader2;
                        com.igexin.c.a.c.a.a(f6052a + "｜no config file found.", new Object[0]);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                return;
                            } catch (Exception e2) {
                                com.igexin.c.a.c.a.a(e2);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e3) {
                                com.igexin.c.a.c.a.a(e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void b(Boolean bool) {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader = null;
        try {
            fileInputStream = new FileInputStream(k.e);
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (readLine.startsWith("#")) {
                            sb.append(readLine);
                        } else {
                            String[] split = readLine.split(ContainerUtils.KEY_VALUE_DELIMITER);
                            if (split.length < 2) {
                                sb.append(readLine);
                            } else {
                                String trim = split[0].trim();
                                split[1].trim();
                                if (!trim.equals("sdk.debug")) {
                                    sb.append(readLine);
                                }
                            }
                        }
                        sb.append("\n");
                    }
                    sb.append("sdk.debug=".concat(String.valueOf(bool)));
                    byte[] bytes = sb.toString().getBytes();
                    if (bytes != null) {
                        k.a(bytes, k.e);
                    }
                    try {
                        bufferedReader2.close();
                    } catch (IOException e) {
                        com.igexin.c.a.c.a.a(e);
                    }
                    try {
                        fileInputStream.close();
                    } catch (Exception e2) {
                        com.igexin.c.a.c.a.a(e2);
                    }
                } catch (Exception unused) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            com.igexin.c.a.c.a.a(e3);
                        }
                    }
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e4) {
                            com.igexin.c.a.c.a.a(e4);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e5) {
                            com.igexin.c.a.c.a.a(e5);
                        }
                    }
                    if (fileInputStream == null) {
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Exception e6) {
                        com.igexin.c.a.c.a.a(e6);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static void a(Boolean bool) {
        try {
            k.l();
            if (new File(k.e).exists()) {
                b(bool);
                return;
            }
            byte[] bytes = "sdk.debug=".concat(String.valueOf(bool)).getBytes();
            if (bytes != null) {
                k.a(bytes, k.e);
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }

    public static void a(boolean z, boolean z2) {
        try {
            k.l();
            com.igexin.push.core.d.c.a().a(com.igexin.push.core.d.c.f6128a, Boolean.valueOf(z));
            com.igexin.push.core.d.c.a().a(com.igexin.push.core.d.c.b, Boolean.valueOf(z2));
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }
}
