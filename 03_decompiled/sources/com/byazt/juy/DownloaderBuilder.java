package com.byazt.juy;

import android.content.Context;
import com.byazt.bgw.gi;
import com.byazt.bgw.wy;
import com.byazt.bk.IDownloadHttpService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

@com.byazt.od.st(st = {0, 1, 40, 1595})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DownloaderBuilder {
    public mi chunkAdjustCalculator;
    public dm chunkCntCalculator;
    public ExecutorService chunkDownloadExecutor;
    public final Context context;
    public ExecutorService cpuThreadExecutor;
    public ExecutorService dbThreadExecutor;
    public m downloadCache;
    public com.byazt.bk.re downloadDns;
    public boolean downloadInMultiProcess;
    public sl downloadLaunchHandler;
    public com.byazt.eid.ix downloadMonitorListener;
    public gi downloadSetting;
    public com.byazt.bk.dm headHttpService;
    public IDownloadHttpService httpService;
    public v idGenerator;
    public ExecutorService ioThreadExecutor;
    public int maxDownloadPoolSize;
    public ExecutorService mixApkDownloadExecutor;
    public ExecutorService mixDefaultDownloadExecutor;
    public ExecutorService mixFrequentDownloadExecutor;
    public iy monitorConfig;
    public wy notificationClickCallback;
    public ExecutorService okHttpDispatcherExecutor;
    public jf ttNetHandler;
    public int writeBufferSize;
    public List<com.byazt.bgw.t> downloadCompleteHandlers = new ArrayList();
    public boolean needAutoRefreshUnSuccessTask = true;
    public int downloadExpSwitch = 1056964607;

    public DownloaderBuilder(Context context) {
        this.context = context;
    }

    public DownloaderBuilder addDownloadCompleteHandler(com.byazt.bgw.t tVar) {
        synchronized (this.downloadCompleteHandlers) {
            if (tVar != null) {
                try {
                    if (!this.downloadCompleteHandlers.contains(tVar)) {
                        this.downloadCompleteHandlers.add(tVar);
                        return this;
                    }
                } finally {
                }
            }
            return this;
        }
    }

    public Downloader build() {
        return new Downloader(this);
    }

    public DownloaderBuilder chunkAdjustCalculator(mi miVar) {
        this.chunkAdjustCalculator = miVar;
        return this;
    }

    public DownloaderBuilder chunkCntCalculator(dm dmVar) {
        this.chunkCntCalculator = dmVar;
        return this;
    }

    public DownloaderBuilder chunkThreadExecutor(ExecutorService executorService) {
        this.chunkDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder cpuThreadExecutor(ExecutorService executorService) {
        this.cpuThreadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder dbThreadExecutor(ExecutorService executorService) {
        this.dbThreadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder downloadCache(m mVar) {
        this.downloadCache = mVar;
        return this;
    }

    public DownloaderBuilder downloadDns(com.byazt.bk.re reVar) {
        this.downloadDns = reVar;
        return this;
    }

    public DownloaderBuilder downloadExpSwitch(int i) {
        this.downloadExpSwitch = i;
        return this;
    }

    public DownloaderBuilder downloadInMultiProcess(boolean z) {
        this.downloadInMultiProcess = z;
        return this;
    }

    public DownloaderBuilder downloadLaunchHandler(sl slVar) {
        this.downloadLaunchHandler = slVar;
        return this;
    }

    public DownloaderBuilder downloadMonitorListener(com.byazt.eid.ix ixVar) {
        this.downloadMonitorListener = ixVar;
        return this;
    }

    public DownloaderBuilder downloadSetting(gi giVar) {
        this.downloadSetting = giVar;
        return this;
    }

    public ExecutorService getCPUThreadExecutor() {
        return this.cpuThreadExecutor;
    }

    public mi getChunkAdjustCalculator() {
        return this.chunkAdjustCalculator;
    }

    public dm getChunkCntCalculator() {
        return this.chunkCntCalculator;
    }

    public ExecutorService getChunkThreadExecutor() {
        return this.chunkDownloadExecutor;
    }

    public Context getContext() {
        return this.context;
    }

    public ExecutorService getDBThreadExecutor() {
        return this.dbThreadExecutor;
    }

    public m getDownloadCache() {
        return this.downloadCache;
    }

    public List<com.byazt.bgw.t> getDownloadCompleteHandlers() {
        return this.downloadCompleteHandlers;
    }

    public com.byazt.bk.re getDownloadDns() {
        return this.downloadDns;
    }

    public int getDownloadExpSwitch() {
        return this.downloadExpSwitch;
    }

    public sl getDownloadLaunchHandler() {
        return this.downloadLaunchHandler;
    }

    public com.byazt.eid.ix getDownloadMonitorListener() {
        return this.downloadMonitorListener;
    }

    public gi getDownloadSetting() {
        return this.downloadSetting;
    }

    public com.byazt.bk.dm getHeadHttpService() {
        return this.headHttpService;
    }

    public IDownloadHttpService getHttpService() {
        return this.httpService;
    }

    public ExecutorService getIOThreadExecutor() {
        return this.ioThreadExecutor;
    }

    public v getIdGenerator() {
        return this.idGenerator;
    }

    public int getMaxDownloadPoolSize() {
        return this.maxDownloadPoolSize;
    }

    public ExecutorService getMixApkDownloadExecutor() {
        return this.mixApkDownloadExecutor;
    }

    public ExecutorService getMixDefaultDownloadExecutor() {
        return this.mixDefaultDownloadExecutor;
    }

    public ExecutorService getMixFrequentDownloadExecutor() {
        return this.mixFrequentDownloadExecutor;
    }

    public iy getMonitorConfig() {
        return this.monitorConfig;
    }

    public wy getNotificationClickCallback() {
        return this.notificationClickCallback;
    }

    public ExecutorService getOkHttpDispatcherExecutor() {
        return this.okHttpDispatcherExecutor;
    }

    public jf getTTNetHandler() {
        return this.ttNetHandler;
    }

    public int getWriteBufferSize() {
        return this.writeBufferSize;
    }

    public DownloaderBuilder headHttpService(com.byazt.bk.dm dmVar) {
        this.headHttpService = dmVar;
        return this;
    }

    public DownloaderBuilder httpService(IDownloadHttpService iDownloadHttpService) {
        this.httpService = iDownloadHttpService;
        return this;
    }

    public DownloaderBuilder idGenerator(v vVar) {
        this.idGenerator = vVar;
        return this;
    }

    public DownloaderBuilder ioThreadExecutor(ExecutorService executorService) {
        this.ioThreadExecutor = executorService;
        return this;
    }

    public boolean isDownloadInMultiProcess() {
        return this.downloadInMultiProcess;
    }

    public DownloaderBuilder maxDownloadPoolSize(int i) {
        this.maxDownloadPoolSize = i;
        return this;
    }

    public DownloaderBuilder mixApkDownloadExecutor(ExecutorService executorService) {
        this.mixApkDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder mixDefaultDownloadExecutor(ExecutorService executorService) {
        this.mixDefaultDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder mixFrequentDownloadExecutor(ExecutorService executorService) {
        this.mixFrequentDownloadExecutor = executorService;
        return this;
    }

    public DownloaderBuilder monitorConfig(iy iyVar) {
        this.monitorConfig = iyVar;
        return this;
    }

    public DownloaderBuilder needAutoRefreshUnSuccessTask(boolean z) {
        this.needAutoRefreshUnSuccessTask = z;
        return this;
    }

    public DownloaderBuilder notificationClickCallback(wy wyVar) {
        this.notificationClickCallback = wyVar;
        return this;
    }

    public DownloaderBuilder okHttpDispatcherExecutor(ExecutorService executorService) {
        this.okHttpDispatcherExecutor = executorService;
        return this;
    }

    public DownloaderBuilder ttNetHandler(jf jfVar) {
        this.ttNetHandler = jfVar;
        return this;
    }

    public DownloaderBuilder writeBufferSize(int i) {
        this.writeBufferSize = i;
        return this;
    }

    public boolean needAutoRefreshUnSuccessTask() {
        return this.needAutoRefreshUnSuccessTask;
    }
}
