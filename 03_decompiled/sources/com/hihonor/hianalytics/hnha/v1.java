package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.hihonor.hianalytics.util.SystemUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class v1 {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f5134a = new Object();

    private static long a(File file, String str) {
        try {
            if (file.exists()) {
                if (!TextUtils.isEmpty(str)) {
                    if (file.getName().contains(str)) {
                    }
                }
                return file.length();
            }
        } catch (Exception e) {
            j2.b(com.huawei.openalliance.ad.utils.u.Code, "getFileSize:" + SystemUtils.getDesensitizedException(e));
        }
        return 0L;
    }

    public static long b(File file, String str) {
        File[] listFiles;
        long j = 0;
        try {
            listFiles = file.listFiles();
        } catch (Exception e) {
            j2.b(com.huawei.openalliance.ad.utils.u.Code, "getFileSizes:" + SystemUtils.getDesensitizedException(e));
        }
        if (listFiles == null) {
            return 0L;
        }
        for (File file2 : listFiles) {
            j += file2.isDirectory() ? b(file2, str) : a(file2, str);
        }
        return j;
    }

    private static String c(Context context, String str) {
        return "hianalytics_" + str + BundleUtil.UNDERLINE_TAG + context.getPackageName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FileInputStream] */
    public static String d(Context context, String str) {
        FileInputStream fileInputStream;
        ?? r1 = 0;
        if (!a(context, str)) {
            return null;
        }
        synchronized (f5134a) {
            try {
            } catch (Throwable th) {
                th = th;
                r1 = context;
            }
            try {
                com.hihonor.hianalytics.util.c cVar = new com.hihonor.hianalytics.util.c(2048);
                fileInputStream = context.openFileInput(c(context, str));
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        cVar.a(bArr, read);
                    }
                    if (cVar.b() == 0) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                            j2.g(com.huawei.openalliance.ad.utils.u.Code, "IOException happened when getInfoFromFile's FileOutputStream close");
                        }
                        return null;
                    }
                    String str2 = new String(cVar.a(), i.f5086a);
                    try {
                        fileInputStream.close();
                    } catch (IOException unused2) {
                        j2.g(com.huawei.openalliance.ad.utils.u.Code, "IOException happened when getInfoFromFile's FileOutputStream close");
                    }
                    return str2;
                } catch (FileNotFoundException unused3) {
                    j2.g(com.huawei.openalliance.ad.utils.u.Code, "getInfoFromFile(): is not found file");
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused4) {
                            j2.g(com.huawei.openalliance.ad.utils.u.Code, "IOException happened when getInfoFromFile's FileOutputStream close");
                        }
                    }
                    return null;
                } catch (IOException unused5) {
                    j2.g(com.huawei.openalliance.ad.utils.u.Code, "getInfoFromFile(): IOException");
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused6) {
                            j2.g(com.huawei.openalliance.ad.utils.u.Code, "IOException happened when getInfoFromFile's FileOutputStream close");
                        }
                    }
                    return null;
                }
            } catch (FileNotFoundException unused7) {
                fileInputStream = null;
            } catch (IOException unused8) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (r1 != 0) {
                    try {
                        r1.close();
                    } catch (IOException unused9) {
                        j2.g(com.huawei.openalliance.ad.utils.u.Code, "IOException happened when getInfoFromFile's FileOutputStream close");
                    }
                }
                throw th;
            }
        }
    }

    public static List<String> a(Context context) {
        return com.hihonor.hianalytics.util.d.a(context);
    }

    public static void b(Context context, String str) {
        synchronized (f5134a) {
            context.deleteFile(c(context, str));
        }
    }

    private static boolean a(Context context, String str) {
        File file = new File(context.getFilesDir(), c(context, str));
        if (!file.exists()) {
            j2.c(com.huawei.openalliance.ad.utils.u.Code, "cached file not found");
            return false;
        }
        long length = file.length();
        if (length <= CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
            return true;
        }
        j2.c(com.huawei.openalliance.ad.utils.u.Code, "v1 cached file size overlarge - file len: %d limitedSize: %d", Long.valueOf(length), Long.valueOf(CacheDataSink.DEFAULT_FRAGMENT_SIZE));
        return false;
    }

    public static void b(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            if (file.delete()) {
                return;
            }
            j2.g(com.huawei.openalliance.ad.utils.u.Code, "remover file fail!");
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            j2.g(com.huawei.openalliance.ad.utils.u.Code, "not have file remove!");
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                b(file2);
            } else if (!file2.delete()) {
                j2.b(com.huawei.openalliance.ad.utils.u.Code, "remover file fail!");
            }
        }
    }

    public static boolean a(File file) {
        File[] listFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return false;
        }
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                if (!file2.delete()) {
                    j2.c(com.huawei.openalliance.ad.utils.u.Code, "delete file failed : " + file2.getName());
                }
            } else if (file2.isDirectory()) {
                a(file2);
            }
        }
        return file.delete();
    }

    public static boolean a(String str) {
        j2.c(com.huawei.openalliance.ad.utils.u.Code, "deleteComponentFile");
        return a(new File(str));
    }
}
