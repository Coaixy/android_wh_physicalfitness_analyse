package com.hihonor.adsdk.common.b.j;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.common.b.j.a;
import com.hihonor.adsdk.common.f.m;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    public static final String hnadsa = "LogFileUtils";
    private static final String hnadsb = "HnAdsLog";
    private static final int hnadsc = 4194304;
    private static final int hnadsd = 50;
    private static String hnadse;
    private static final SimpleDateFormat hnadsf = com.hihonor.adsdk.common.safe.b.hnadsa("yyyyMMdd");
    private static String hnadsg;

    private static String hnadsa() {
        try {
            if (com.hihonor.adsdk.common.a.hnadsa().hnadsb() == null) {
                return null;
            }
            if (hnadse == null) {
                hnadse = com.hihonor.adsdk.common.a.hnadsa().hnadsb().getExternalCacheDir().getCanonicalPath();
            }
            return hnadse + File.separatorChar + "logs";
        } catch (Exception e) {
            Log.e(hnadsa, "getLogFolder, get disk log folder path exception, Exception: " + e.getMessage());
            if (hnadsg == null) {
                StringBuilder sb = new StringBuilder();
                char c = File.separatorChar;
                sb.append(c);
                sb.append("sdcard");
                sb.append(c);
                sb.append("Android");
                sb.append(c);
                sb.append("data");
                sb.append(c);
                sb.append(com.hihonor.adsdk.common.a.hnadsa().hnadsb().getPackageName());
                sb.append(c);
                sb.append("logs");
                hnadsg = sb.toString();
            }
            return hnadsg;
        }
    }

    public static boolean hnadsa(String... strArr) {
        String hnadsa2 = hnadsa();
        if (hnadsa2 == null || TextUtils.isEmpty(hnadsa2)) {
            return false;
        }
        FileWriter fileWriter = null;
        try {
            try {
                File hnadsa3 = hnadsa(hnadsa2);
                if (hnadsa3 == null) {
                    m.hnadsa(null);
                    return false;
                }
                FileWriter fileWriter2 = new FileWriter(hnadsa3, true);
                try {
                    for (String str : strArr) {
                        hnadsa(fileWriter2, str);
                    }
                    fileWriter2.flush();
                    m.hnadsa(fileWriter2);
                    return true;
                } catch (Exception e) {
                    e = e;
                    fileWriter = fileWriter2;
                    StringBuilder sb = new StringBuilder();
                    sb.append("writeLogToFile, writer log to disk fail, Exception: ");
                    sb.append(e.getMessage());
                    m.hnadsa(fileWriter);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    m.hnadsa(fileWriter);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void hnadsa(@NonNull FileWriter fileWriter, @NonNull String str) throws IOException {
        fileWriter.append((CharSequence) str);
    }

    private static File hnadsa(@NonNull String str) {
        File file = new File(str);
        SimpleDateFormat simpleDateFormat = hnadsf;
        String format = simpleDateFormat == null ? "" : simpleDateFormat.format(new Date());
        int i = 0;
        File file2 = new File(file, String.format("%s_%s_%s.txt", hnadsb, format, 0));
        if (!file.exists()) {
            if (file.mkdirs()) {
                return file2;
            }
            return null;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            Arrays.sort(listFiles, new Comparator() { // from class: qa1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int hnadsa2;
                    hnadsa2 = a.hnadsa((File) obj, (File) obj2);
                    return hnadsa2;
                }
            });
            hnadsa(listFiles);
            while (file2.exists() && file2.length() >= 4194304) {
                i++;
                file2 = new File(file, String.format("%s_%s_%s.txt", hnadsb, format, Integer.valueOf(i)));
            }
        }
        return file2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int hnadsa(File file, File file2) {
        long lastModified = file.lastModified() - file2.lastModified();
        if (lastModified > 0) {
            return -1;
        }
        return lastModified == 0 ? 0 : 1;
    }

    private static void hnadsa(@NonNull File[] fileArr) {
        int length = fileArr.length;
        File file = fileArr[length - 1];
        if (length >= 50) {
            StringBuilder sb = new StringBuilder();
            sb.append("delete first create file. current logs folder file counts is ");
            sb.append(length);
            if (file != null) {
                file.delete();
            }
        }
    }
}
