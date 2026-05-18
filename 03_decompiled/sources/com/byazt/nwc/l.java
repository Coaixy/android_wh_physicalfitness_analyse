package com.byazt.nwc;

import android.content.Context;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import java.io.File;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1670, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static void ix() {
        List successedDownloadInfosWithMimeType = Downloader.getInstance(sl.getContext()).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
        if (successedDownloadInfosWithMimeType == null || successedDownloadInfosWithMimeType.isEmpty()) {
            return;
        }
        for (int i = 0; i < successedDownloadInfosWithMimeType.size(); i++) {
            DownloadInfo downloadInfo = (DownloadInfo) successedDownloadInfosWithMimeType.get(i);
            if (downloadInfo != null) {
                String str = downloadInfo.getSavePath() + File.separator + downloadInfo.getName();
                File file = new File(str);
                if (file.exists()) {
                    long currentTimeMillis = System.currentTimeMillis() - file.lastModified();
                    long st = com.byazt.ytr.st.st(downloadInfo.getId()).st("download_complete_file_expire_hours", 0) * 3600000;
                    if (st <= 0) {
                        st = 604800000;
                    }
                    if (currentTimeMillis >= st || t.re(sl.getContext(), str)) {
                        st(file);
                    }
                }
            }
        }
    }

    public static void st() {
        List<DownloadInfo> st = com.byazt.hx.k.v().st(sl.getContext());
        if (st == null || st.size() <= 0) {
            return;
        }
        for (int i = 0; i < st.size(); i++) {
            DownloadInfo downloadInfo = st.get(i);
            File file = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
            long lastModified = file.lastModified();
            long st2 = com.byazt.ytr.st.st(downloadInfo.getId()).st("download_file_expire_hours", 0) * 3600000;
            if (st2 <= 0) {
                st2 = 604800000;
            }
            if (file.isFile() && file.exists() && System.currentTimeMillis() - lastModified >= st2) {
                st(file);
                Downloader.getInstance(sl.getContext()).clearDownloadData(downloadInfo.getId());
            }
        }
    }

    public static void st(Context context) {
        File externalCacheDir;
        if (context == null || (externalCacheDir = context.getExternalCacheDir()) == null) {
            return;
        }
        try {
            st(externalCacheDir.getPath());
        } catch (Exception e) {
            ax.st(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void st(java.io.File r3) {
        /*
            r0 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1a
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1a
            java.lang.String r0 = "1"
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16
            r1.write(r0)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16
            r1.close()     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L16
            goto L2b
        L13:
            r3 = move-exception
            r0 = r1
            goto L2f
        L16:
            r0 = move-exception
            goto L1e
        L18:
            r3 = move-exception
            goto L2f
        L1a:
            r1 = move-exception
            r2 = r1
            r1 = r0
            r0 = r2
        L1e:
            com.byazt.hd.ax.st(r0)     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.lang.Exception -> L27
            goto L2b
        L27:
            r0 = move-exception
            com.byazt.hd.ax.st(r0)
        L2b:
            r3.delete()
            return
        L2f:
            if (r0 == 0) goto L39
            r0.close()     // Catch: java.lang.Exception -> L35
            goto L39
        L35:
            r0 = move-exception
            com.byazt.hd.ax.st(r0)
        L39:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.nwc.l.st(java.io.File):void");
    }

    private static void st(String str) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            String[] list = file.list();
            if (list == null) {
                return;
            }
            for (String str2 : list) {
                if (str2 != null) {
                    String str3 = File.separator;
                    String str4 = str.endsWith(str3) ? str + str2 : str + str3 + str2;
                    File file2 = new File(str4);
                    if (file2.isFile()) {
                        file2.delete();
                    }
                    if (file2.isDirectory()) {
                        st(str4);
                    }
                }
            }
            file.delete();
        }
    }
}
