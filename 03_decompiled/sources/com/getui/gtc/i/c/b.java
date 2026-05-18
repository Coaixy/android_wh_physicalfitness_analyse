package com.getui.gtc.i.c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.e.c;
import com.huawei.openalliance.ad.constant.ba;
import com.igexin.sdk.PushManager;
import com.umeng.analytics.pro.bm;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f4765a = new AtomicBoolean(false);

    private static File a() {
        return new File(CommonUtil.getExternalFilesDir(GtcProvider.context()), GtcProvider.context().getPackageName() + "-online.properties");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File b(File file) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        GZIPOutputStream gZIPOutputStream;
        if (!file.exists()) {
            return null;
        }
        File file2 = new File(file + ".zip");
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    gZIPOutputStream = new GZIPOutputStream(fileOutputStream);
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int read = fileInputStream.read(bArr);
                            if (read != -1) {
                                gZIPOutputStream.write(bArr, 0, read);
                            } else {
                                try {
                                    break;
                                } catch (Throwable th) {
                                    th.printStackTrace();
                                }
                            }
                        }
                        gZIPOutputStream.close();
                        fileOutputStream.close();
                        fileInputStream.close();
                        return file2;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (gZIPOutputStream != null) {
                                try {
                                } catch (Throwable th3) {
                                    return null;
                                }
                            }
                            return null;
                        } finally {
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Throwable th32) {
                                    th32.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    gZIPOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
                gZIPOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            fileInputStream = null;
            gZIPOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Context context) {
        String str = "";
        try {
            Object invoke = PushManager.class.getDeclaredMethod("getClientid", Context.class).invoke(PushManager.class.getDeclaredMethod("getInstance", null).invoke(null, null), context);
            if (invoke != null) {
                str = (String) invoke;
            }
        } catch (Throwable th) {
            a.a("reflect cid", th);
        }
        a.a("reflect cid:".concat(str));
        return str;
    }

    private static JSONObject a(String str) {
        c cVar;
        JSONObject a2;
        int i;
        boolean z;
        c cVar2;
        c cVar3;
        c cVar4;
        try {
            a.a("update file log config:".concat(String.valueOf(str)));
            cVar = c.a.f4735a;
            a2 = cVar.f4734a.a();
            i = 0;
            z = a2 != null && a2.length() > 0;
        } catch (Throwable th) {
            a.c(th);
        }
        if (TextUtils.isEmpty(str)) {
            if (z) {
                a().delete();
                cVar4 = c.a.f4735a;
                cVar4.f4734a.a((JSONObject) null);
                a.a("file log clear old config and properties");
            }
            return null;
        }
        if (z && a2.optString("dycConfig").equals(str)) {
            a.a("file log same config");
            return a2;
        }
        cVar2 = c.a.f4735a;
        cVar2.f4734a.a((JSONObject) null);
        a().delete();
        a.a("file log clear old config and properties");
        String[] split = str.split("\\|");
        if (split.length < 8) {
            throw new IllegalStateException("file log dyc error");
        }
        JSONObject jSONObject = new JSONObject();
        String[] split2 = split[0].split(",");
        String str2 = com.getui.gtc.c.b.d;
        int length = split2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            String str3 = split2[i2];
            if (!TextUtils.isEmpty(str3) && str3.equals(str2)) {
                jSONObject.put("gtcid", str2);
                break;
            }
            i2++;
        }
        String[] split3 = split[1].split(",");
        String b = b(GtcProvider.context());
        int length2 = split3.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            String str4 = split3[i];
            if (!TextUtils.isEmpty(str4) && str4.equals(b)) {
                jSONObject.put(ba.D, b);
                break;
            }
            i++;
        }
        if (!jSONObject.has("gtcid") && !jSONObject.has(ba.D)) {
            a.a("file upload not match cur user");
            return null;
        }
        long time = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(split[2]).getTime();
        long parseLong = Long.parseLong(split[3]);
        if (parseLong <= 0) {
            a.a("file upload interval=" + parseLong + " not valid");
        }
        jSONObject.put("allowMobile", "1".equals(split[6]));
        jSONObject.put("startTime", time);
        jSONObject.put(bm.aY, parseLong);
        jSONObject.put("suffixes", split[4]);
        jSONObject.put("enableKeys", split[5]);
        jSONObject.put("url", split[7]);
        if (a(jSONObject)) {
            jSONObject.put("lastModified", a().lastModified());
        }
        jSONObject.put("dycConfig", str);
        cVar3 = c.a.f4735a;
        cVar3.f4734a.a(jSONObject);
        a.a("save file log dyc to db: " + jSONObject.toString());
        return jSONObject;
    }

    public static void a(Map<String, String> map) {
        c cVar;
        try {
            if (f4765a.getAndSet(true)) {
                return;
            }
            final JSONObject a2 = a(map != null ? map.get("sdk.gtc.fileLog.upload") : null);
            if (a2 != null && a2.length() != 0) {
                final long optLong = a2.optLong("startTime");
                String optString = a2.optString("gtcid");
                String optString2 = a2.optString(ba.D);
                final long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis >= optLong && currentTimeMillis <= 604800000 + optLong) {
                    if ((!TextUtils.isEmpty(optString) && optString.equals(com.getui.gtc.c.b.d)) || (!TextUtils.isEmpty(optString2) && optString2.equals(b(GtcProvider.context())))) {
                        if (CommonUtil.isAppDebugEnable()) {
                            a.b("file log upload is debug, disallow");
                            return;
                        }
                        boolean optBoolean = a2.optBoolean("allowMobile");
                        if (!a(optBoolean)) {
                            a.b("file log upload network is not allowed, allowMobile:".concat(String.valueOf(optBoolean)));
                            return;
                        }
                        File a3 = a();
                        long optLong2 = a2.optLong("lastModified");
                        if (optLong2 == 0 || optLong2 != a3.lastModified()) {
                            if (!a(a2)) {
                                return;
                            }
                            a2.put("lastModified", a3.lastModified());
                            cVar = c.a.f4735a;
                            cVar.f4734a.a(a2);
                        }
                        if (currentTimeMillis - a2.optLong("reportTime") < a2.optLong(bm.aY) * 1000) {
                            a.c("file log report time not expired");
                            return;
                        }
                        Thread thread = new Thread(new Runnable() { // from class: com.getui.gtc.i.c.b.1
                            /* JADX WARN: Removed duplicated region for block: B:58:0x0307 A[Catch: all -> 0x027f, TRY_LEAVE, TryCatch #18 {all -> 0x027f, blocks: (B:63:0x02fe, B:54:0x0301, B:58:0x0307, B:59:0x027c, B:91:0x0260, B:93:0x0269, B:139:0x02c5, B:141:0x02cb), top: B:62:0x02fe }] */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x02fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 866
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.i.c.b.AnonymousClass1.run():void");
                            }
                        });
                        thread.setName("GTC_fileLogUploadThread");
                        thread.start();
                        return;
                    }
                    a().delete();
                    a.a("file log upload gtcid or cid changed");
                    return;
                }
                a.a("current time is not in file log upload time range");
                a().delete();
                return;
            }
            a.a("file log upload no dyc config in db");
        } catch (Throwable th) {
            a.c(th);
        }
    }

    private static boolean a(JSONObject jSONObject) {
        FileOutputStream fileOutputStream = null;
        try {
            long optLong = jSONObject.optLong("startTime");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis >= optLong && currentTimeMillis <= optLong + 604800000) {
                String[] split = jSONObject.optString("enableKeys").split(",");
                StringBuilder sb = new StringBuilder();
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                        sb.append('=');
                        sb.append("true\n");
                    }
                }
                if (sb.length() == 0) {
                    return false;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(a(), false);
                try {
                    fileOutputStream2.write(sb.toString().getBytes());
                    fileOutputStream2.flush();
                    a.a("file log write enableKeys success.");
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (Throwable th) {
                        a.c(th);
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        a.c(th);
                        return false;
                    } finally {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                a.c(th3);
                            }
                        }
                    }
                }
            }
            a.a("current time is not in file log upload time range");
            return false;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private static boolean a(boolean z) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) GtcProvider.context().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                return false;
            }
            if (!z) {
                if (activeNetworkInfo.getType() != 1) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }
}
