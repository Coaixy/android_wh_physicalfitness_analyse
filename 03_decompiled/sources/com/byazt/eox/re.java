package com.byazt.eox;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.bgw.vr;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.stf.sl;
import com.byazt.yon.DownloadInfo;
import com.google.common.net.HttpHeaders;
import com.heytap.msp.opos.sv.api.params.ErrorCode;
import com.igexin.push.g.s;
import com.sensetime.stmobile.STMobileHumanActionNative;
import com.yfanads.android.qapp.Val;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.internal.http2.StreamResetException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 295, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re {
    public static ConnectivityManager lg = null;
    public static Boolean m = null;
    public static final String st = "re";
    public static Boolean v;
    public static final Pattern ix = Pattern.compile(".*\\d+ *- *(\\d+) */ *\\d+");
    public static String l = null;
    public static volatile SparseArray<Boolean> k = new SparseArray<>();
    public static volatile SparseArray<List<vr>> eb = new SparseArray<>();
    public static final char[] re = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static Pattern mi = null;
    public static Pattern dm = null;

    public static boolean dm(Throwable th) {
        if (th == null) {
            return false;
        }
        if (th instanceof BaseException) {
            BaseException baseException = (BaseException) th;
            int errorCode = baseException.getErrorCode();
            if (errorCode == 1006) {
                return true;
            }
            if (errorCode == 1023 || errorCode == 1039 || errorCode == 1040 || errorCode == 1054 || errorCode == 1064) {
                String message = baseException.getMessage();
                return !TextUtils.isEmpty(message) && message.contains("ENOSPC");
            }
        } else if (th instanceof IOException) {
            String m2 = m(th);
            if (!TextUtils.isEmpty(m2) && m2.contains("ENOSPC")) {
                return true;
            }
        }
        return false;
    }

    public static String eb(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return st(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean ix(long j) {
        return j == -1;
    }

    public static boolean k(int i) {
        return i == 206 || i == 200;
    }

    public static boolean l(int i) {
        return i == 200 || i == 201 || i == 0;
    }

    private static String lg() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int read = bufferedReader.read();
                if (read <= 0) {
                    break;
                }
                sb.append((char) read);
            }
            if (com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix("Process", "get processName = " + sb.toString());
            }
            String sb2 = sb.toString();
            st(bufferedReader);
            return sb2;
        } catch (Throwable unused2) {
            st(bufferedReader);
            return null;
        }
    }

    private static String m(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            if (mi == null) {
                mi = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
            }
            matcher = mi.matcher(str);
        } catch (Exception unused) {
        }
        if (matcher.find()) {
            return matcher.group(1);
        }
        if (dm == null) {
            dm = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
        }
        Matcher matcher2 = dm.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    public static String mi(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static boolean re(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String k2 = k(com.byazt.juy.l.zw());
        return k2 != null && k2.equals(str);
    }

    public static double st(long j) {
        return j / 1048576.0d;
    }

    private static boolean v(String str) {
        String str2 = st;
        ax.ix(str2, "deleteDirIfEmpty on thread: " + Thread.currentThread());
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.isDirectory()) {
                if (file.delete()) {
                    return true;
                }
                ax.ix(str2, "deleteDirIfEmpty return false");
                return false;
            }
        }
        return false;
    }

    public static long ix(com.byazt.bk.mi miVar) {
        if (miVar == null) {
            return -1L;
        }
        String ix2 = ix(miVar, HttpHeaders.CONTENT_RANGE);
        if (TextUtils.isEmpty(ix2)) {
            return -1L;
        }
        try {
            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(ix2);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            com.byazt.vej.st.k(st, "parse content-length from content-range failed " + e);
        }
        return -1L;
    }

    public static boolean k(DownloadInfo downloadInfo) {
        boolean z = false;
        if (downloadInfo.isDeleteCacheIfCheckFailed() || !TextUtils.isEmpty(downloadInfo.getLastModified())) {
            com.byazt.vej.st.ix(st, "dcache::curt=" + System.currentTimeMillis() + " expired=" + downloadInfo.getCacheExpiredTime());
            if (System.currentTimeMillis() > downloadInfo.getCacheExpiredTime()) {
                z = true;
            }
        } else {
            com.byazt.vej.st.ix(st, "dcache::last modify is emtpy, so just return cache");
        }
        com.byazt.vej.st.ix(st, "cacheExpired::dcache::name=" + downloadInfo.getName() + " expired=" + z);
        return z;
    }

    public static String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("%s.tp", str);
    }

    public static boolean st(int i) {
        return i == 0 || i == 2;
    }

    public static String st(byte[] bArr) {
        if (bArr != null) {
            return st(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static void l(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str, str2);
        if (file.exists()) {
            ax.k(st, "deleteFile: " + str + "/" + str2);
            file.delete();
        }
    }

    public static boolean re(Throwable th) {
        if (th == null) {
            return false;
        }
        String m2 = m(th);
        return !TextUtils.isEmpty(m2) && m2.contains("Requested Range Not Satisfiable");
    }

    public static String st(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i >= 0 && i + i2 <= bArr.length) {
                int i3 = i2 * 2;
                char[] cArr = new char[i3];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    byte b = bArr[i5 + i];
                    int i6 = i4 + 1;
                    char[] cArr2 = re;
                    cArr[i4] = cArr2[(b & 255) >> 4];
                    i4 += 2;
                    cArr[i6] = cArr2[b & 15];
                }
                return new String(cArr, 0, i3);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    private static String eb(Context context) {
        if (context == null) {
            return null;
        }
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        if (com.byazt.vej.st.st()) {
                            com.byazt.vej.st.ix("Process", "processName = " + runningAppProcessInfo.processName);
                        }
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return null;
    }

    public static long re(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0L;
        }
        List<com.byazt.yon.ix> l2 = com.byazt.juy.l.c().l(downloadInfo.getId());
        int chunkCount = downloadInfo.getChunkCount();
        boolean z = chunkCount > 1;
        if (!downloadInfo.isBreakpointAvailable()) {
            return 0L;
        }
        if (z) {
            if (l2 == null || chunkCount != l2.size()) {
                return 0L;
            }
            return ix(l2);
        }
        return downloadInfo.getCurBytes();
    }

    public static long k(String str) throws BaseException {
        try {
            return new StatFs(str).getAvailableBytes();
        } catch (IllegalArgumentException e) {
            throw new BaseException(1050, e);
        } catch (Throwable th) {
            throw new BaseException(1052, th);
        }
    }

    public static boolean mi(Throwable th) {
        return com.byazt.juy.l.tp().st(th);
    }

    private static String v() {
        String str;
        Throwable th;
        Object invoke;
        try {
            Method declaredMethod = Class.forName(Val.AT, false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            invoke = declaredMethod.invoke(null, null);
        } catch (Throwable th2) {
            str = null;
            th = th2;
        }
        if (!(invoke instanceof String)) {
            return null;
        }
        str = (String) invoke;
        try {
            if (!TextUtils.isEmpty(str) && com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix("Process", "processName = " + str);
            }
        } catch (Throwable th3) {
            th = th3;
            ax.st(th);
            return str;
        }
        return str;
    }

    public static File mi() {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (Exception unused) {
            str = "";
        }
        if ("mounted".equals(str)) {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        }
        return null;
    }

    public static boolean dm(String str) {
        Context zw;
        if (com.byazt.ytr.st.l().ix("save_path_security") > 0 && (zw = com.byazt.juy.l.zw()) != null && !TextUtils.isEmpty(str) && !str.startsWith("/data")) {
            if (!str.contains("Android/data/" + zw.getPackageName())) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(DownloadInfo downloadInfo) {
        return st(downloadInfo, downloadInfo.isForce(), downloadInfo.getMd5());
    }

    public static long ix(String str) {
        if (str == null) {
            return -1L;
        }
        String[] split = str.split("/");
        if (split.length >= 2) {
            try {
                return Long.parseLong(split[1]);
            } catch (NumberFormatException unused) {
                com.byazt.vej.st.k(st, "parse instance length failed with " + str);
            }
        }
        return -1L;
    }

    public static boolean l(String str, String str2, String str3) {
        return st(ix(str, str2, str3));
    }

    public static boolean lg(Throwable th) {
        if (!(th instanceof BaseException)) {
            return false;
        }
        int errorCode = ((BaseException) th).getErrorCode();
        return errorCode == 1055 || errorCode == 1023 || errorCode == 1041 || errorCode == 1022 || errorCode == 1048 || errorCode == 1056 || errorCode == 1057 || errorCode == 1058 || errorCode == 1059 || errorCode == 1060 || errorCode == 1061 || errorCode == 1067 || errorCode == 1049 || errorCode == 1047 || errorCode == 1051 || errorCode == 1004 || errorCode == 1011 || errorCode == 1002 || errorCode == 1013;
    }

    public static boolean k(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return new File(str, str2).exists();
    }

    private static String m() {
        String processName;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            processName = Application.getProcessName();
            if (!TextUtils.isEmpty(processName) && com.byazt.vej.st.st()) {
                com.byazt.vej.st.ix("Process", "processName = " + processName);
            }
            return processName;
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static boolean l(com.byazt.bk.mi miVar) {
        if (miVar == null) {
            return false;
        }
        return st.st(8) ? "chunked".equals(miVar.st(HttpHeaders.TRANSFER_ENCODING)) || st(miVar) == -1 : st(miVar) == -1;
    }

    public static String re() {
        return st(Downloader.getInstance(com.byazt.juy.l.zw()).getGlobalSaveTempDir(), false);
    }

    public static long lg(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            Matcher matcher = Pattern.compile("max-age=([0-9]+)").matcher(str);
            if (!matcher.find()) {
                return 0L;
            }
            try {
                j = Long.parseLong(matcher.group(1));
                return j;
            } catch (Throwable th) {
                ax.st(th);
                return 0L;
            }
        } catch (Throwable th2) {
            ax.st(th2);
            return j;
        }
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            try {
                bArr[i] = (byte) (Integer.parseInt(str.substring(i2, i2 + 2), 16) & 255);
            } catch (Exception e) {
                ax.st(e);
            }
        }
        try {
            return new String(bArr, s.b);
        } catch (Exception e2) {
            ax.st(e2);
            return str;
        }
    }

    public static boolean dm() {
        Context zw = com.byazt.juy.l.zw();
        return (zw == null || ix(zw) || !l(zw)) ? false : true;
    }

    public static boolean eb(Throwable th) {
        if (th == null) {
            return false;
        }
        String m2 = m(th);
        return !TextUtils.isEmpty(m2) && m2.contains("Precondition Failed");
    }

    public static String ix(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return null;
        }
        return !TextUtils.isEmpty(str2) ? str2 : str;
    }

    public static String k(Context context) {
        String str = l;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String m2 = m();
        l = m2;
        if (!TextUtils.isEmpty(m2)) {
            return l;
        }
        String v2 = v();
        l = v2;
        if (!TextUtils.isEmpty(v2)) {
            return l;
        }
        String eb2 = eb(context);
        l = eb2;
        if (!TextUtils.isEmpty(eb2)) {
            return l;
        }
        String lg2 = lg();
        l = lg2;
        return lg2;
    }

    public static boolean l(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager st2 = st(context);
            if (st2 == null || (activeNetworkInfo = st2.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Exception unused) {
            return false;
        }
    }

    public static com.byazt.oqj.re eb(int i) {
        com.byazt.oqj.re reVar = com.byazt.oqj.re.MAIN;
        com.byazt.oqj.re reVar2 = com.byazt.oqj.re.SUB;
        if (i != reVar2.ordinal()) {
            reVar2 = com.byazt.oqj.re.NOTIFICATION;
            if (i != reVar2.ordinal()) {
                return reVar;
            }
        }
        return reVar2;
    }

    public static long ix(List<com.byazt.yon.ix> list) {
        Iterator<com.byazt.yon.ix> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().ek();
        }
        return j;
    }

    public static String m(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            return th.toString();
        } catch (Throwable th2) {
            ax.st(th2);
            return "throwable getMsg error";
        }
    }

    public static void ix(DownloadInfo downloadInfo) {
        com.byazt.ytr.st st2;
        JSONObject k2;
        if (downloadInfo == null || (k2 = (st2 = com.byazt.ytr.st.st(downloadInfo.getId())).k("download_dir")) == null) {
            return;
        }
        String optString = k2.optString("ins_desc");
        if (!TextUtils.isEmpty(optString)) {
            l(downloadInfo.getSavePath(), optString);
        }
        String title = downloadInfo.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = downloadInfo.getName();
        }
        String st3 = st(title, st2);
        String savePath = downloadInfo.getSavePath();
        if (TextUtils.isEmpty(st3) || TextUtils.isEmpty(savePath)) {
            return;
        }
        File file = new File(st3);
        for (File file2 = new File(savePath); file != null && file2 != null && file2.isDirectory() && TextUtils.equals(file.getName(), file2.getName()); file2 = file2.getParentFile()) {
            v(file2.getPath());
            file = file.getParentFile();
        }
    }

    public static boolean l() {
        Boolean bool = v;
        if (bool != null) {
            return bool.booleanValue();
        }
        String k2 = k(com.byazt.juy.l.zw());
        if (k2 != null) {
            if (k2.equals(com.byazt.juy.l.zw().getPackageName() + ":downloader")) {
                v = Boolean.TRUE;
                return v.booleanValue();
            }
        }
        v = Boolean.FALSE;
        return v.booleanValue();
    }

    public static long eb(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return -1L;
        }
        List<com.byazt.yon.ix> l2 = com.byazt.juy.l.c().l(downloadInfo.getId());
        if (downloadInfo.getChunkCount() == 1) {
            return downloadInfo.getCurBytes();
        }
        if (l2 != null && l2.size() > 1) {
            long k2 = k(l2);
            if (k2 >= 0) {
                return k2;
            }
        }
        return 0L;
    }

    public static long st(com.byazt.bk.mi miVar) {
        if (miVar == null) {
            return -1L;
        }
        String ix2 = ix(miVar, "Content-Length");
        if (TextUtils.isEmpty(ix2) && st.st(1)) {
            return ix(miVar);
        }
        try {
            return Long.parseLong(ix2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static String eb() {
        return st(Downloader.getInstance(com.byazt.juy.l.zw()).getGlobalSaveDir(), true);
    }

    public static String st(com.byazt.bk.mi miVar, String str) {
        String m2 = m(miVar.st("Content-Disposition"));
        return TextUtils.isEmpty(m2) ? eb(str) : m2;
    }

    public static boolean l(Throwable th) {
        if (th == null) {
            return false;
        }
        String m2 = m(th);
        return !TextUtils.isEmpty(m2) && m2.contains("network not available");
    }

    public static String eb(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String eb2 = eb(str2);
        return (TextUtils.isEmpty(eb2) || str.contains(eb2)) ? str : new File(str, eb2).getAbsolutePath();
    }

    public static boolean k() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static boolean l(BaseException baseException) {
        if (baseException == null) {
            return false;
        }
        if (baseException.getErrorCode() != 1011) {
            return baseException.getCause() != null && (baseException.getCause() instanceof SSLHandshakeException);
        }
        return true;
    }

    public static boolean k(Throwable th) {
        if (th == null) {
            return false;
        }
        String m2 = m(th);
        return !TextUtils.isEmpty(m2) && m2.contains("Exception in connect");
    }

    private static void l(Throwable th, String str) throws com.byazt.leu.mi {
        com.byazt.leu.mi st2 = com.byazt.juy.l.tp().st(th, null);
        if (st2 == null) {
            st2 = com.byazt.juy.l.tp().st(th.getCause(), null);
        }
        if (st2 == null) {
            return;
        }
        throw new com.byazt.leu.mi(st2.getErrorCode(), ix(st2, str)).st(st2.st());
    }

    public static com.byazt.yon.eb st(DownloadInfo downloadInfo, String str, String str2, int i) throws BaseException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str, str2);
            if (file.exists() && file.isDirectory()) {
                throw new BaseException(1035, new IOException(String.format("path is :%s, path is directory:%B:", str, Boolean.valueOf(file.isDirectory()))));
            }
            if (!file.exists()) {
                try {
                    File file2 = new File(str);
                    if (file2.exists()) {
                        if (!file2.isDirectory()) {
                        }
                        file.createNewFile();
                    }
                    if (!file2.exists()) {
                        if (!file2.mkdirs() && !file2.exists()) {
                            boolean z = false;
                            if (com.byazt.ytr.st.st(downloadInfo).st("opt_mkdir_failed", 0) != 1) {
                                throw new BaseException(1030, "download savePath directory can not created:" + str);
                            }
                            int i2 = 0;
                            while (!z) {
                                int i3 = i2 + 1;
                                if (i2 >= 3) {
                                    break;
                                }
                                try {
                                    Thread.sleep(10L);
                                    z = file2.mkdirs();
                                    i2 = i3;
                                } catch (InterruptedException unused) {
                                }
                            }
                            if (!z) {
                                if (k(downloadInfo.getSavePath()) < 16384) {
                                    throw new BaseException(1006, "download savePath directory can not created:" + str);
                                }
                                throw new BaseException(1030, "download savePath directory can not created:" + str);
                            }
                        }
                        file.createNewFile();
                    } else {
                        file2.delete();
                        if (!file2.mkdirs() && !file2.exists()) {
                            throw new BaseException(1031, "download savePath is not directory:path=" + str);
                        }
                        throw new BaseException(1031, "download savePath is not directory:" + str);
                    }
                } catch (IOException e) {
                    throw new BaseException(1036, e);
                }
            }
            return new com.byazt.yon.eb(file, i);
        }
        throw new BaseException(1021, new IOException("path must be not empty"));
    }

    private static long k(List<com.byazt.yon.ix> list) {
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        long j = -1;
        for (com.byazt.yon.ix ixVar : list) {
            if (ixVar != null && (ixVar.ax() <= ixVar.e() || ixVar.e() == 0)) {
                if (j == -1 || j > ixVar.ax()) {
                    j = ixVar.ax();
                }
            }
        }
        return j;
    }

    public static long l(long j) {
        return System.currentTimeMillis() - j;
    }

    public static boolean l(List<com.byazt.yon.l> list) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (com.byazt.yon.l lVar : list) {
            if (lVar != null && !TextUtils.isEmpty(lVar.st()) && !TextUtils.isEmpty(lVar.ix()) && "download-tc21-1-15".equals(lVar.st()) && "download-tc21-1-15".equals(lVar.ix())) {
                return true;
            }
        }
        return false;
    }

    public static int ix(String str, String str2, String str3) {
        return com.byazt.nnq.l.st(str3, new File(str, str2));
    }

    public static String ix(int i) {
        String str = "ttmd5 check code = " + i + ", ";
        if (i != 99) {
            switch (i) {
                case 0:
                    return str + "md5 match";
                case 1:
                    return str + "md5 not match";
                case 2:
                    return str + "md5 empty";
                case 3:
                    return str + "ttmd5 version not support";
                case 4:
                    return str + "ttmd5 tag parser error";
                case 5:
                    return str + "file not exist";
                case 6:
                    return str + "get file md5 error";
                default:
                    return str;
            }
        }
        return str + ErrorCode.ERROR_MSG_UNKNOWN_ERROR;
    }

    @TargetApi(19)
    private static void ix(File file, File file2, boolean z) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileOutputStream.getChannel();
                    try {
                        long size = channel.size();
                        long j = 0;
                        while (j < size) {
                            long j2 = size - j;
                            long transferFrom = channel2.transferFrom(channel, j, j2 > 31457280 ? 31457280L : j2);
                            if (transferFrom == 0) {
                                break;
                            } else {
                                j += transferFrom;
                            }
                        }
                        if (channel2 != null) {
                            channel2.close();
                        }
                        fileOutputStream.close();
                        channel.close();
                        fileInputStream.close();
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            if (z) {
                                file2.setLastModified(file.lastModified());
                                return;
                            }
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static List<com.byazt.yon.ix> st(List<com.byazt.yon.ix> list) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        for (com.byazt.yon.ix ixVar : list) {
            if (ixVar != null) {
                if (ixVar.k()) {
                    sparseArray.put(ixVar.q(), ixVar);
                    List<com.byazt.yon.ix> list2 = (List) sparseArray2.get(ixVar.q());
                    if (list2 != null) {
                        Iterator<com.byazt.yon.ix> it = list2.iterator();
                        while (it.hasNext()) {
                            it.next().st(ixVar);
                        }
                        ixVar.st(list2);
                    }
                } else {
                    com.byazt.yon.ix ixVar2 = (com.byazt.yon.ix) sparseArray.get(ixVar.ix());
                    if (ixVar2 != null) {
                        List<com.byazt.yon.ix> mi2 = ixVar2.mi();
                        if (mi2 == null) {
                            mi2 = new ArrayList<>();
                            ixVar2.st(mi2);
                        }
                        ixVar.st(ixVar2);
                        mi2.add(ixVar);
                    } else {
                        List list3 = (List) sparseArray2.get(ixVar.ix());
                        if (list3 == null) {
                            list3 = new ArrayList();
                            sparseArray2.put(ixVar.ix(), list3);
                        }
                        list3.add(ixVar);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList.isEmpty() ? list : arrayList;
    }

    public static boolean ix(File file, File file2) throws BaseException {
        String str = st;
        ax.k(str, "moveFile1: src:" + file.getPath() + " dest:" + file2.getPath());
        boolean renameTo = file.renameTo(file2);
        if (!renameTo) {
            renameTo = st(file, file2);
            try {
                ax.k(str, "moveFile2: src:" + file.getPath() + " dest:" + file2.getPath());
                file.delete();
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return renameTo;
    }

    public static boolean ix(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager st2 = st(context);
            if (st2 != null && (activeNetworkInfo = st2.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                if (1 == activeNetworkInfo.getType()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return String.format("%s%s%s", str, File.separator, str2);
    }

    public static boolean ix() {
        return !l() && com.byazt.juy.l.l() && sl.st(true).mi();
    }

    public static boolean ix(Throwable th) {
        if (th == null) {
            return false;
        }
        String m2 = m(th);
        if (!(th instanceof com.byazt.leu.ix) || (((com.byazt.leu.ix) th).st() != 403 && (TextUtils.isEmpty(m2) || !m2.contains("403")))) {
            return !TextUtils.isEmpty(m2) && m2.contains("Forbidden");
        }
        return true;
    }

    public static String st(String str, String str2, String str3) {
        String st2;
        if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.isEmpty(str3)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            st2 = st(str2, str3);
        } else {
            st2 = st(str, str3);
        }
        if (TextUtils.isEmpty(st2)) {
            return null;
        }
        return String.format("%s.tp", st2);
    }

    public static boolean ix(BaseException baseException) {
        if (!(baseException instanceof com.byazt.leu.ix)) {
            return false;
        }
        com.byazt.leu.ix ixVar = (com.byazt.leu.ix) baseException;
        return ixVar.st() == 412 || ixVar.st() == 416;
    }

    public static void st(DownloadInfo downloadInfo) {
        st(downloadInfo, true);
    }

    public static String ix(Throwable th, String str) {
        if (str == null) {
            return m(th);
        }
        return str + "-" + m(th);
    }

    public static void st(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        if (z) {
            try {
                l(downloadInfo.getSavePath(), downloadInfo.getName());
            } catch (Throwable th) {
                ax.st(th);
                return;
            }
        }
        l(downloadInfo.getTempPath(), downloadInfo.getTempName());
        if (downloadInfo.isSavePathRedirected()) {
            ix(downloadInfo);
        }
        if (z) {
            String eb2 = eb(downloadInfo.getUrl());
            if (TextUtils.isEmpty(eb2) || TextUtils.isEmpty(downloadInfo.getSavePath()) || !downloadInfo.getSavePath().contains(eb2)) {
                return;
            }
            v(downloadInfo.getSavePath());
        }
    }

    public static void ix(List<com.byazt.yon.l> list, DownloadInfo downloadInfo) {
        long ttnetProtectTimeout = downloadInfo.getTtnetProtectTimeout();
        if (ttnetProtectTimeout > 300) {
            list.add(new com.byazt.yon.l("extra_ttnet_protect_timeout", String.valueOf(ttnetProtectTimeout)));
        }
    }

    public static String ix(com.byazt.bk.mi miVar, String str) {
        if (miVar == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String st2 = miVar.st(str);
        if (!com.byazt.ytr.st.l().ix("fix_get_http_resp_head_ignore_case", true)) {
            return st2;
        }
        if (TextUtils.isEmpty(st2)) {
            st2 = miVar.st(str.toLowerCase());
        }
        return TextUtils.isEmpty(st2) ? miVar.st(str.toUpperCase()) : st2;
    }

    public static boolean st(Context context, String str) {
        return (context == null || TextUtils.isEmpty(str) || context.checkCallingOrSelfPermission(str) != 0) ? false : true;
    }

    public static boolean ix(BaseException baseException, DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.isOnlyWifi() && l(com.byazt.juy.l.zw());
    }

    public static boolean st(DownloadInfo downloadInfo, boolean z, String str) {
        if (!z && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            try {
                if (new File(downloadInfo.getSavePath(), downloadInfo.getName()).exists()) {
                    if (l(downloadInfo.getSavePath(), downloadInfo.getName(), str)) {
                        return true;
                    }
                }
            } catch (OutOfMemoryError e) {
                ax.st(e);
            }
        }
        return false;
    }

    public static int st(File file, String str) {
        return com.byazt.nnq.l.st(str, file);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void st(com.byazt.yon.DownloadInfo r16, com.byazt.bgw.x r17, com.byazt.bgw.vr r18) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.eox.re.st(com.byazt.yon.DownloadInfo, com.byazt.bgw.x, com.byazt.bgw.vr):void");
    }

    private static void st(int i, boolean z, BaseException baseException) {
        synchronized (k) {
            try {
                List<vr> list = eb.get(i);
                if (list != null) {
                    for (vr vrVar : list) {
                        if (vrVar != null) {
                            if (z) {
                                vrVar.st();
                            } else {
                                vrVar.st(baseException);
                            }
                        }
                    }
                }
                com.byazt.vej.st.ix(st, "handleTempSaveCallback id:" + i);
                k.remove(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void st(DownloadInfo downloadInfo, String str) throws BaseException {
        if (downloadInfo == null || TextUtils.isEmpty(str) || str.equals(downloadInfo.getName())) {
            return;
        }
        File file = new File(downloadInfo.getSavePath(), str);
        File file2 = new File(downloadInfo.getSavePath(), downloadInfo.getName());
        ax.k(st, "copyFileFromExistFileWithSameName: existFile:" + file.getPath() + " targetFile:" + file2.getPath());
        if (file2.exists() && !file2.canWrite()) {
            throw new BaseException(1001, "targetPath file exists but read-only");
        }
        if (!st(file, file2)) {
            throw new BaseException(1001, String.format("Can't copy the exist file(%s/%s) to the target file(%s/%s)", downloadInfo.getSavePath(), str, downloadInfo.getSavePath(), downloadInfo.getName()));
        }
    }

    public static boolean st(File file, File file2) throws BaseException {
        return st(file, file2, true);
    }

    public static boolean st(File file, File file2, boolean z) throws BaseException {
        if (file != null && file2 != null) {
            try {
                if (file.exists() && !file.isDirectory() && !file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                        throw new BaseException(1053, "Destination '" + parentFile + "' directory cannot be created");
                    }
                    ax.k(st, "copyFile: srcFile:" + file.getPath() + " destFile:" + file2.getPath());
                    if (file2.exists() && !file2.canWrite()) {
                        throw new IOException("Destination '" + file2 + "' exists but is read-only");
                    }
                    ix(file, file2, z);
                    return true;
                }
            } catch (BaseException e) {
                throw e;
            } catch (Throwable th) {
                st(th, "CopyFile");
                return false;
            }
        }
        return false;
    }

    public static boolean st(int i, String str) {
        if (st.st(16777216)) {
            return i == 206 || i == 1;
        }
        if (i >= 400) {
            return false;
        }
        return i == 206 || i == 1 || "bytes".equals(str);
    }

    public static List<com.byazt.yon.l> st(List<com.byazt.yon.l> list, String str, com.byazt.yon.ix ixVar) {
        return st(list, str, ixVar.t(), ixVar.e());
    }

    public static List<com.byazt.yon.l> st(List<com.byazt.yon.l> list, String str, long j, long j2) {
        String format;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (com.byazt.yon.l lVar : list) {
                if (lVar != null) {
                    arrayList.add(lVar);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new com.byazt.yon.l("If-Match", str));
        }
        arrayList.add(new com.byazt.yon.l("Accept-Encoding", "identity"));
        if (j2 <= 0) {
            format = String.format("bytes=%s-", String.valueOf(j));
        } else {
            format = String.format("bytes=%s-%s", String.valueOf(j), String.valueOf(j2));
        }
        arrayList.add(new com.byazt.yon.l("Range", format));
        com.byazt.vej.st.ix(st, " range CurrentOffset:" + j + " EndOffset:" + j2 + ", range = " + format);
        return arrayList;
    }

    public static boolean st(int i, String str, String str2) {
        return i == -3 && !k(str, str2);
    }

    public static ConnectivityManager st(Context context) {
        ConnectivityManager connectivityManager = lg;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
        lg = connectivityManager2;
        return connectivityManager2;
    }

    public static boolean st() {
        Boolean bool = m;
        if (bool != null) {
            return bool.booleanValue();
        }
        String k2 = k(com.byazt.juy.l.zw());
        boolean z = (k2 == null || !k2.contains(":")) && k2 != null && k2.equals(com.byazt.juy.l.zw().getPackageName());
        m = Boolean.valueOf(z);
        return z;
    }

    public static boolean st(Throwable th) {
        if (th == null) {
            return false;
        }
        String m2 = m(th);
        if (th instanceof SocketTimeoutException) {
            return true;
        }
        return !TextUtils.isEmpty(m2) && (m2.contains("time out") || m2.contains("Time-out"));
    }

    public static boolean st(BaseException baseException) {
        return baseException != null && baseException.getErrorCode() == 1051;
    }

    public static void st(Throwable th, String str) throws BaseException {
        String str2 = !TextUtils.isEmpty(str) ? str : "";
        if (!(th instanceof BaseException)) {
            if (!(th instanceof SSLHandshakeException)) {
                if (!st(th)) {
                    if (!eb(th)) {
                        if (!re(th)) {
                            if (!ix(th)) {
                                if (!l(th)) {
                                    if (!k(th)) {
                                        if (th instanceof IOException) {
                                            l(th, str);
                                            st((IOException) th, str);
                                            return;
                                        }
                                        throw new BaseException(1000, ix(th, str2));
                                    }
                                    throw new BaseException(1041, ix(th, str2));
                                }
                                throw new BaseException(1049, ix(th, str2));
                            }
                            throw new BaseException(1047, ix(th, str2));
                        }
                        throw new com.byazt.leu.ix(1004, 416, ix(th, str2));
                    }
                    throw new com.byazt.leu.ix(1004, 412, ix(th, str2));
                }
                throw new BaseException(1048, ix(th, str2));
            }
            throw new BaseException(1011, ix(th, str2));
        }
        BaseException baseException = (BaseException) th;
        baseException.setErrorMsg(str2 + "-" + baseException.getErrorMessage());
        throw baseException;
    }

    public static void st(IOException iOException, String str) throws BaseException {
        if (str == null) {
            str = "";
        }
        String ix2 = ix(iOException, str);
        if (!(iOException instanceof ConnectException)) {
            if (!(iOException instanceof UnknownHostException)) {
                if (!(iOException instanceof NoRouteToHostException)) {
                    if (!(iOException instanceof UnknownServiceException)) {
                        if (!(iOException instanceof PortUnreachableException)) {
                            if (!(iOException instanceof SocketTimeoutException)) {
                                if (!(iOException instanceof SocketException)) {
                                    if (!(iOException instanceof HttpRetryException)) {
                                        if (!(iOException instanceof ProtocolException)) {
                                            if (!(iOException instanceof MalformedURLException)) {
                                                if (!(iOException instanceof FileNotFoundException)) {
                                                    if (!(iOException instanceof InterruptedIOException)) {
                                                        if (!(iOException instanceof UnsupportedEncodingException)) {
                                                            if (!(iOException instanceof EOFException)) {
                                                                if (!(iOException instanceof StreamResetException)) {
                                                                    if (!(iOException instanceof SSLException)) {
                                                                        if (dm(iOException)) {
                                                                            throw new BaseException(1006, ix2);
                                                                        }
                                                                        throw new BaseException(1023, ix2);
                                                                    }
                                                                    throw new BaseException(1011, ix2);
                                                                }
                                                                throw new BaseException(1067, ix2);
                                                            }
                                                            throw new BaseException(1066, ix2);
                                                        }
                                                        throw new BaseException(1065, ix2);
                                                    }
                                                    throw new BaseException(1064, ix2);
                                                }
                                                throw new BaseException(1063, ix2);
                                            }
                                            throw new BaseException(1062, ix2);
                                        }
                                        throw new BaseException(1061, ix2);
                                    }
                                    throw new BaseException(1060, ix2);
                                }
                                throw new BaseException(1059, ix2);
                            }
                            throw new BaseException(1048, ix2);
                        }
                        throw new BaseException(1058, ix2);
                    }
                    throw new BaseException(1057, ix2);
                }
                throw new BaseException(1056, ix2);
            }
            throw new BaseException(1055, ix2);
        }
        throw new BaseException(1041, ix2);
    }

    public static boolean st(BaseException baseException, DownloadInfo downloadInfo) {
        if (baseException == null) {
            return false;
        }
        int errorCode = baseException.getErrorCode();
        if (errorCode == 1000 || errorCode == 1032 || errorCode == 1033 || errorCode == 1034 || errorCode == 1008 || errorCode == 1026 || errorCode == 1027 || errorCode == 1044 || errorCode == 1020) {
            return true;
        }
        return (errorCode == 1049 || errorCode == 1055 || errorCode == 1006 || downloadInfo == null || downloadInfo.getCurBytes() >= STMobileHumanActionNative.ST_MOBILE_HAND_BLESS) ? false : true;
    }

    public static <K> HashMap<Integer, K> st(SparseArray<K> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        HashMap<Integer, K> hashMap = new HashMap<>();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            hashMap.put(Integer.valueOf(keyAt), sparseArray.valueAt(i));
        }
        return hashMap;
    }

    public static <K> void st(SparseArray<K> sparseArray, Map<Integer, K> map) {
        if (map == null || sparseArray == null) {
            return;
        }
        for (Integer num : map.keySet()) {
            if (num != null) {
                sparseArray.put(num.intValue(), map.get(num));
            }
        }
    }

    public static boolean st(List<com.byazt.yon.l> list, List<com.byazt.yon.l> list2) {
        if (list == list2) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        return new HashSet(list).equals(new HashSet(list2));
    }

    public static void st(Closeable... closeableArr) {
        if (closeableArr == null) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
    }

    public static void st(Cursor... cursorArr) {
        if (cursorArr == null) {
            return;
        }
        for (Cursor cursor : cursorArr) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        }
    }

    public static String st(String str, int i) {
        if (i == 0) {
            return "";
        }
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    public static String st(String str, com.byazt.ytr.st stVar) {
        JSONObject k2;
        if (stVar != null && (k2 = stVar.k("download_dir")) != null) {
            String optString = k2.optString("dir_name");
            if (!TextUtils.isEmpty(optString) && optString.startsWith("/")) {
                optString = optString.substring(1);
            }
            if (TextUtils.isEmpty(optString)) {
                return optString;
            }
            if (!optString.contains("%s")) {
                optString = optString + str;
            } else {
                try {
                    optString = String.format(optString, str);
                } catch (Throwable unused) {
                }
            }
            return optString.length() > 255 ? optString.substring(optString.length() - 255) : optString;
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r1 != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (com.byazt.ytr.st.l().ix("fix_save_external_dir") > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        r4 = com.byazt.nt.ix.st(r0, android.os.Environment.DIRECTORY_DOWNLOADS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (st(r4) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        return r4.getAbsolutePath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0025, code lost:
    
        if (r4 > 29) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String st(java.io.File r4, boolean r5) {
        /*
            android.content.Context r0 = com.byazt.juy.l.zw()
            boolean r1 = st(r4)
            if (r1 == 0) goto Lf
            java.lang.String r4 = r4.getAbsolutePath()
            return r4
        Lf:
            android.content.pm.ApplicationInfo r4 = r0.getApplicationInfo()
            int r4 = r4.targetSdkVersion
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r2 = "fix_save_external_dir"
            r3 = 29
            if (r1 < r3) goto L42
            if (r4 != r3) goto L25
            boolean r1 = defpackage.bl0.OooO00o()
            if (r1 == 0) goto L27
        L25:
            if (r4 <= r3) goto L42
        L27:
            com.byazt.ytr.st r4 = com.byazt.ytr.st.l()
            int r4 = r4.ix(r2)
            if (r4 > 0) goto L6e
            java.lang.String r4 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r4 = com.byazt.nt.ix.st(r0, r4)
            boolean r5 = st(r4)
            if (r5 == 0) goto L6e
            java.lang.String r4 = r4.getAbsolutePath()
            return r4
        L42:
            if (r5 == 0) goto L53
            java.io.File r4 = mi()
            boolean r5 = st(r4)
            if (r5 == 0) goto L53
            java.lang.String r4 = r4.getAbsolutePath()
            return r4
        L53:
            com.byazt.ytr.st r4 = com.byazt.ytr.st.l()
            int r4 = r4.ix(r2)
            if (r4 > 0) goto L6e
            java.lang.String r4 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r4 = com.byazt.nt.ix.st(r0, r4)
            boolean r5 = st(r4)
            if (r5 == 0) goto L6e
            java.lang.String r4 = r4.getAbsolutePath()
            return r4
        L6e:
            java.io.File r4 = com.byazt.nt.ix.st(r0)
            java.lang.String r4 = r4.getAbsolutePath()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.eox.re.st(java.io.File, boolean):java.lang.String");
    }

    public static boolean st(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.exists() || file.mkdirs()) {
                return file.isDirectory();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void st(List<com.byazt.yon.l> list, DownloadInfo downloadInfo) {
        long throttleNetSpeed = downloadInfo.getThrottleNetSpeed();
        if (throttleNetSpeed > 0) {
            list.add(new com.byazt.yon.l("extra_throttle_net_speed", String.valueOf(throttleNetSpeed)));
        }
    }

    public static int st(Object obj, int i) {
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException unused) {
            return i;
        }
    }

    public static String st(Object obj, String str) {
        try {
            return (String) obj;
        } catch (ClassCastException unused) {
            return str;
        }
    }

    public static boolean st(Object obj, boolean z) {
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException unused) {
            return z;
        }
    }
}
