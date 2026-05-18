package com.kwad.framework.filedownloader.f;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.framework.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.kwad.sdk.utils.ba;
import com.yfanads.android.adx.thirdpart.filedownload.database.SqliteDatabaseImpl;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {
    private static int aCV = 65536;
    private static long aCW = 2000;
    private static String aCX;
    private static Boolean aCY;
    private static Boolean aCZ;
    private static final Pattern aDa = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");

    private static String B(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        }
        if (str != null) {
            return c("%s%s%s", str, File.separator, str2);
        }
        throw new IllegalStateException("can't generate real path, the directory is null");
    }

    public static int C(String str, String str2) {
        return com.kwad.framework.filedownloader.download.b.BZ().Ca().g(str, str2, false);
    }

    public static void D(String str, String str2) {
        cr(str2);
        cs(str);
    }

    private static int DA() {
        return aCV;
    }

    private static long DB() {
        return aCW;
    }

    private static String DC() {
        return !TextUtils.isEmpty(aCX) ? aCX : c.Dw().getExternalCacheDir() == null ? Environment.getDownloadCacheDirectory().getAbsolutePath() : c.Dw().getExternalCacheDir().getAbsolutePath();
    }

    public static boolean DD() {
        ConnectivityManager connectivityManager = (ConnectivityManager) c.Dw().getSystemService("connectivity");
        if (connectivityManager == null) {
            d.d(f.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    public static String DE() {
        return c("FileDownloader/%s", BuildConfig.VERSION_NAME);
    }

    public static String a(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return B(str, str2);
    }

    public static boolean aY(Context context) {
        boolean endsWith;
        Boolean bool = aCY;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (e.Dy().aCQ) {
            endsWith = true;
        } else {
            if (((ActivityManager) context.getSystemService("activity")) == null) {
                d.d(f.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
            endsWith = ba.getProcessName(context).endsWith(":filedownloader");
        }
        aCY = Boolean.valueOf(endsWith);
        return endsWith;
    }

    public static void aZ(Context context) {
        File ba = ba(context);
        try {
            ba.getParentFile().mkdirs();
            ba.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void af(long j) {
        if (!aY(c.Dw())) {
            throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
        }
        aCW = j;
    }

    public static long b(int i, com.kwad.framework.filedownloader.a.b bVar) {
        long cp = cp(bVar.bU("Content-Length"));
        String bU = bVar.bU(HttpHeaders.TRANSFER_ENCODING);
        if (cp < 0) {
            cp = -1;
            if (bU == null || !bU.equals("chunked")) {
                if (!e.Dy().aCP) {
                    throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
                }
                if (d.aCM) {
                    d.c(f.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
                }
            }
        }
        return cp;
    }

    private static File ba(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + SqliteDatabaseImpl.TABLE_NAME, ".old_file_converted");
    }

    public static String c(String str, Object... objArr) {
        try {
            return String.format(Locale.ENGLISH, str, objArr);
        } catch (Exception unused) {
            return str;
        }
    }

    public static void cU(int i) {
        if (!aY(c.Dw())) {
            throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
        }
        aCV = i;
    }

    public static String ci(String str) {
        return B(DC(), cj(str));
    }

    private static String cj(String str) {
        return md5(str);
    }

    public static String ck(String str) {
        return c("%s.temp", str);
    }

    public static String cl(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = aDa.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    public static String cm(String str) {
        int length = str.length();
        char c = File.separatorChar;
        int i = (c == '\\' && length > 2 && str.charAt(1) == ':') ? 2 : 0;
        int lastIndexOf = str.lastIndexOf(c);
        int i2 = (lastIndexOf != -1 || i <= 0) ? lastIndexOf : 2;
        if (i2 == -1 || str.charAt(length - 1) == c) {
            return null;
        }
        return (str.indexOf(c) == i2 && str.charAt(i) == c) ? str.substring(0, i2 + 1) : str.substring(0, i2);
    }

    public static String cn(String str) {
        return "FileDownloader-" + str;
    }

    public static boolean co(String str) {
        return c.Dw().checkCallingOrSelfPermission(str) == 0;
    }

    private static long cp(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static com.kwad.framework.filedownloader.e.a cq(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("found invalid internal destination path, empty");
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            file.delete();
            if (!file.createNewFile()) {
                throw new RuntimeException(c("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
            }
        }
        if (file.exists() || file.createNewFile()) {
            return com.kwad.framework.filedownloader.download.b.BZ().b(file);
        }
        throw new IOException(c("create new file error  %s", file.getAbsolutePath()));
    }

    private static void cr(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void cs(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static int g(String str, String str2, boolean z) {
        return com.kwad.framework.filedownloader.download.b.BZ().Ca().g(str, str2, z);
    }

    public static boolean i(long j, long j2) {
        return j > ((long) DA()) && j2 > DB();
    }

    public static String md5(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("Huh, MD5 should be supported?", e2);
        }
    }

    public static String a(int i, com.kwad.framework.filedownloader.a.b bVar) {
        if (bVar == null) {
            throw new RuntimeException("connection is null when findEtag");
        }
        String bU = bVar.bU("Etag");
        if (d.aCM) {
            d.c(f.class, "etag find %s for task(%d)", bU, Integer.valueOf(i));
        }
        return bU;
    }

    public static String a(com.kwad.framework.filedownloader.a.b bVar, String str) {
        String cl = cl(bVar.bU("Content-Disposition"));
        if (TextUtils.isEmpty(cl)) {
            cl = cj(str);
        }
        return cl.replaceAll("\\/", BundleUtil.UNDERLINE_TAG);
    }

    public static boolean b(int i, com.kwad.framework.filedownloader.d.c cVar) {
        return a(i, cVar, (Boolean) null);
    }

    private static boolean a(int i, com.kwad.framework.filedownloader.d.c cVar, Boolean bool) {
        if (cVar == null) {
            if (d.aCM) {
                d.c(f.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        }
        if (cVar.Co() == null) {
            if (d.aCM) {
                d.c(f.class, "can't continue %d temp path == null", Integer.valueOf(i));
            }
            return false;
        }
        return a(i, cVar, cVar.Co(), null);
    }

    public static boolean a(int i, com.kwad.framework.filedownloader.d.c cVar, String str, Boolean bool) {
        if (str == null) {
            if (d.aCM) {
                d.c(f.class, "can't continue %d path = null", Integer.valueOf(i));
            }
        } else {
            File file = new File(str);
            boolean exists = file.exists();
            boolean isDirectory = file.isDirectory();
            if (exists && !isDirectory) {
                long length = file.length();
                long CW = cVar.CW();
                if (cVar.CZ() <= 1 && CW == 0) {
                    if (d.aCM) {
                        d.c(f.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
                    }
                } else {
                    long total = cVar.getTotal();
                    if (length >= CW && (total == -1 || (length <= total && CW < total))) {
                        if (bool == null || bool.booleanValue() || total != length) {
                            return true;
                        }
                        if (d.aCM) {
                            d.c(f.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
                        }
                    } else if (d.aCM) {
                        d.c(f.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(CW), Long.valueOf(total));
                    }
                }
            } else if (d.aCM) {
                d.c(f.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(exists), Boolean.valueOf(isDirectory));
            }
        }
        return false;
    }
}
