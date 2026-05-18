package com.byazt.juy;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.dw;
import com.byazt.bgw.qj;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import java.io.File;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 40, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public String globalDefaultSavePath;
    public String globalDefaultSaveTempPath;

    public static DownloadTask with(Context context) {
        Downloader.getInstance(context);
        return new DownloadTask();
    }

    public void addMainThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().ix(i, iDownloadListener, com.byazt.oqj.re.MAIN, false);
    }

    public void addNotificationListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().ix(i, iDownloadListener, com.byazt.oqj.re.NOTIFICATION, false);
    }

    public void addSubThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().ix(i, iDownloadListener, com.byazt.oqj.re.SUB, false);
    }

    public boolean canResume(int i) {
        return k.st().eb(i);
    }

    public void cancel(int i) {
        cancel(i, true);
    }

    public void clearDownloadData(int i) {
        k.st().k(i, true);
    }

    public void destoryDownloader() {
        l.st();
    }

    public void forceDownloadIngoreRecommendSize(int i) {
        k.st().ax(i);
    }

    public List<DownloadInfo> getAllDownloadInfo() {
        return k.st().eb();
    }

    public long getCurBytes(int i) {
        return k.st().dm(i);
    }

    public IDownloadFileUriProvider getDownloadFileUriProvider(int i) {
        return k.st().f(i);
    }

    public int getDownloadId(String str, String str2) {
        return k.st().st(str, str2);
    }

    public DownloadInfo getDownloadInfo(int i) {
        return k.st().v(i);
    }

    public List<DownloadInfo> getDownloadInfoList(String str) {
        return k.st().st(str);
    }

    public dw getDownloadNotificationEventListener(int i) {
        return k.st().sl(i);
    }

    public List<DownloadInfo> getDownloadingDownloadInfosWithMimeType(String str) {
        return k.st().eb(str);
    }

    public List<DownloadInfo> getFailedDownloadInfosWithMimeType(String str) {
        return k.st().ix(str);
    }

    public File getGlobalSaveDir() {
        return getGlobalSaveDir(this.globalDefaultSavePath, true);
    }

    public File getGlobalSaveTempDir() {
        return getGlobalSaveDir(this.globalDefaultSaveTempPath, false);
    }

    public f getReserveWifiStatusListener() {
        return l.oj();
    }

    public int getStatus(int i) {
        return k.st().lg(i);
    }

    public List<DownloadInfo> getSuccessedDownloadInfosWithMimeType(String str) {
        return k.st().l(str);
    }

    public List<DownloadInfo> getUnCompletedDownloadInfosWithMimeType(String str) {
        return k.st().k(str);
    }

    public boolean isDownloadCacheSyncSuccess() {
        return k.st().re();
    }

    public boolean isDownloadServiceForeground(int i) {
        return k.st().l(i).ix();
    }

    public boolean isDownloadSuccessAndFileNotExist(DownloadInfo downloadInfo) {
        return k.st().st(downloadInfo);
    }

    public boolean isDownloading(int i) {
        boolean m;
        if (!com.byazt.eox.st.st(4194304)) {
            return k.st().m(i);
        }
        synchronized (this) {
            m = k.st().m(i);
        }
        return m;
    }

    public boolean isHttpServiceInit() {
        return k.st().k();
    }

    public void pause(int i) {
        k.st().k(i);
    }

    public void pauseAll() {
        k.st().l();
    }

    public void registerDownloadCacheSyncListener(com.byazt.bgw.v vVar) {
        k.st().st(vVar);
    }

    public void registerDownloaderProcessConnectedListener(qj qjVar) {
        k.st().st(qjVar);
    }

    public void removeMainThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().st(i, iDownloadListener, com.byazt.oqj.re.MAIN, false);
    }

    public void removeNotificationListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().st(i, iDownloadListener, com.byazt.oqj.re.NOTIFICATION, false);
    }

    public void removeSubThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().st(i, iDownloadListener, com.byazt.oqj.re.SUB, false);
    }

    @Deprecated
    public void removeTaskMainListener(int i) {
        k.st().st(i, null, com.byazt.oqj.re.MAIN, true);
    }

    @Deprecated
    public void removeTaskNotificationListener(int i) {
        k.st().st(i, null, com.byazt.oqj.re.NOTIFICATION, true);
    }

    @Deprecated
    public void removeTaskSubListener(int i) {
        k.st().st(i, null, com.byazt.oqj.re.SUB, true);
    }

    public void restart(int i) {
        k.st().mi(i);
    }

    public void restartAllFailedDownloadTasks(List<String> list) {
        k.st().st(list);
    }

    public void restartAllPauseReserveOnWifiDownloadTasks(List<String> list) {
        k.st().ix(list);
    }

    public void resume(int i) {
        k.st().re(i);
    }

    public void setDefaultSavePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.globalDefaultSavePath = str;
    }

    public void setDefaultSaveTempPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.globalDefaultSaveTempPath = str;
    }

    public void setDownloadInMultiProcess() {
        if (!com.byazt.eox.st.st(4194304)) {
            l.ix();
        } else {
            synchronized (this) {
                l.ix();
            }
        }
    }

    public void setDownloadNotificationEventListener(int i, dw dwVar) {
        k.st().st(i, dwVar);
    }

    public void setLogLevel(int i) {
        k.st().e(i);
    }

    @Deprecated
    public void setMainThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().ix(i, iDownloadListener, com.byazt.oqj.re.MAIN, true);
    }

    @Deprecated
    public void setNotificationListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().ix(i, iDownloadListener, com.byazt.oqj.re.NOTIFICATION, true);
    }

    public void setReserveWifiStatusListener(f fVar) {
        l.st(fVar);
    }

    @Deprecated
    public void setSubThreadListener(int i, IDownloadListener iDownloadListener) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().ix(i, iDownloadListener, com.byazt.oqj.re.SUB, true);
    }

    public void setThrottleNetSpeed(int i, long j) {
        k.st().st(i, j);
    }

    public void unRegisterDownloadCacheSyncListener(com.byazt.bgw.v vVar) {
        k.st().ix(vVar);
    }

    public void unRegisterDownloaderProcessConnectedListener(qj qjVar) {
        k.st().ix(qjVar);
    }

    private File getGlobalSaveDir(String str, boolean z) {
        File file = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file2 = new File(str);
            try {
                if (!file2.exists()) {
                    file2.mkdirs();
                } else if (!file2.isDirectory()) {
                    if (!z) {
                        return null;
                    }
                    file2.delete();
                    file2.mkdirs();
                }
                return file2;
            } catch (Throwable unused) {
                file = file2;
                return file;
            }
        } catch (Throwable unused2) {
        }
    }

    public void cancel(int i, boolean z) {
        k.st().l(i, z);
    }

    public void clearDownloadData(int i, boolean z) {
        k.st().k(i, z);
    }

    public DownloadInfo getDownloadInfo(String str, String str2) {
        return k.st().ix(str, str2);
    }

    @Deprecated
    public void setMainThreadListener(int i, IDownloadListener iDownloadListener, boolean z) {
        if (iDownloadListener == null) {
            return;
        }
        k.st().st(i, iDownloadListener, com.byazt.oqj.re.MAIN, true, z);
    }
}
