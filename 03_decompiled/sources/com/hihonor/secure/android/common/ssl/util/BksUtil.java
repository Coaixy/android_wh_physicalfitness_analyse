package com.hihonor.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BksUtil {
    private static final String AUTHORITY = "com.hihonor.id";
    private static final Uri AUTHORITY_URI = Uri.parse("content://com.hihonor.id");
    private static final String TAG = "BksUtil";
    private static final String Z = "com.hihonor.id";
    private static final String aa = "com.hihonor.push";
    private static final String ab = "com.hihonor.id.tv";
    private static final String ac = "files/rootcas.bks";
    private static final String ad = "4.0.2.300";
    private static final String ae = "aegis";
    private static final String af = "rootcas.bks";
    private static final long ag = 604800000;
    private static final String ah = "last_update_time";

    private static void a(InputStream inputStream, Context context) {
        FileOutputStream fileOutputStream;
        if (inputStream == null || context == null) {
            return;
        }
        String b = b(context);
        if (!new File(b).exists()) {
            b(b);
        }
        File file = new File(b, "rootcas.bks");
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                g.c(TAG, "write output stream ");
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = inputStream.read(bArr, 0, 2048);
                if (read == -1) {
                    f.a((OutputStream) fileOutputStream);
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            g.e(TAG, " IOException");
            f.a((OutputStream) fileOutputStream2);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            f.a((OutputStream) fileOutputStream2);
            throw th;
        }
    }

    private static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File file = new File(str);
        if (file.exists()) {
            g.d(TAG, "The directory  has already exists");
            return 1;
        }
        if (file.mkdirs()) {
            g.b(TAG, "create directory  success");
            return 0;
        }
        g.e(TAG, "create directory  failed");
        return -1;
    }

    private static boolean c(Context context) {
        return new File(b(context) + File.separator + "rootcas.bks").exists();
    }

    private static String d(Context context) {
        return b(context) + File.separator + "rootcas.bks";
    }

    private static void e(Context context) {
        g.c(TAG, "load bks from aegis folder , time is : " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(i.b(ah, 0L, context))));
    }

    public static synchronized InputStream getBksFromTss(Context context) {
        synchronized (BksUtil.class) {
            try {
                String str = TAG;
                g.c(str, "get bks from tss begin");
                if (context != null) {
                    c.setContext(context);
                }
                Context k = c.k();
                if (k == null) {
                    g.e(str, "context is null");
                    return null;
                }
                if (!h.g("com.hihonor.id") && !h.g(aa)) {
                    g.e(str, "id and push not exist");
                    return null;
                }
                if (!c(h.h("com.hihonor.id")) && !c(h.h(aa))) {
                    g.e(str, "hihonor id version code is too low : " + h.h("com.hihonor.id"));
                    return null;
                }
                if (!a(k, "com.hihonor.id") && !b(k, aa)) {
                    g.e(str, "id and push sign error");
                    return null;
                }
                try {
                    InputStream openInputStream = k.getContentResolver().openInputStream(Uri.withAppendedPath(AUTHORITY_URI, ac));
                    long b = i.b(ah, 0L, k);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (c(k) && currentTimeMillis - b <= 604800000 && b != 0) {
                        g.c(str, "load bks from core");
                        return openInputStream;
                    }
                    i.a(ah, currentTimeMillis, k);
                    a(openInputStream, k);
                    g.c(str, "save last bks and update bks timestamp");
                    if (openInputStream != null) {
                        f.c(openInputStream);
                    }
                    return getFilesBksIS(k);
                } catch (Exception unused) {
                    g.e(TAG, "Get bks from CORE_VERSION_CODE exception : No content provider");
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static InputStream getFilesBksIS(Context context) {
        if (!c(context)) {
            return null;
        }
        e(context);
        try {
            return new FileInputStream(d(context));
        } catch (FileNotFoundException unused) {
            g.e(TAG, "FileNotFoundExceptio: ");
            return null;
        }
    }

    public static String getFromAssets(Context context, String str) {
        String str2 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                str2 = str2 + readLine;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str2.split(ContainerUtils.KEY_VALUE_DELIMITER)[1];
    }

    private static boolean c(String str) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        g.c(TAG, "core version code is : " + str);
        String[] split = str.split("\\.");
        String[] split2 = ad.split("\\.");
        int length = split.length;
        int length2 = split2.length;
        int max = Math.max(length, length2);
        int i = 0;
        while (i < max) {
            if (i < length) {
                try {
                    parseInt = Integer.parseInt(split[i]);
                } catch (Exception e) {
                    g.e(TAG, " exception : " + e.getMessage());
                    return i >= length2;
                }
            } else {
                parseInt = 0;
            }
            int parseInt2 = i < length2 ? Integer.parseInt(split2[i]) : 0;
            if (parseInt < parseInt2) {
                return false;
            }
            if (parseInt > parseInt2) {
                return true;
            }
            i++;
        }
        return true;
    }

    private static String b(Context context) {
        return context.createDeviceProtectedStorageContext().getFilesDir() + File.separator + ae;
    }

    private static boolean b(Context context, String str) {
        return getFromAssets(context, "ssl_red_ak.properties").equalsIgnoreCase(a(c(context, str)));
    }

    private static String b(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
        return "";
    }

    private static byte[] c(Context context, String str) {
        PackageInfo packageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                    return packageInfo.signatures[0].toByteArray();
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(TAG, "PackageManager.NameNotFoundException : " + e.getMessage());
            } catch (Exception e2) {
                Log.e(TAG, "get pm exception : " + e2.getMessage());
            }
            return new byte[0];
        }
        Log.e(TAG, "packageName is null or context is null");
        return new byte[0];
    }

    private static boolean a(Context context, String str) {
        byte[] c = c(context, str);
        String[] strArr = {getFromAssets(context, "ssl_red_ai.properties"), getFromAssets(context, "ssl_red_ak.properties")};
        for (int i = 0; i < 2; i++) {
            if (strArr[i].equalsIgnoreCase(a(c))) {
                return true;
            }
        }
        return false;
    }

    private static String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return b(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, "NoSuchAlgorithmException" + e.getMessage());
            return "";
        }
    }
}
