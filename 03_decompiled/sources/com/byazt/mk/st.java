package com.byazt.mk;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.bgu.k;
import com.byazt.bgw.mp;
import com.byazt.cvx.t;
import com.byazt.hd.ax;
import com.byazt.hx.ix;
import com.byazt.juy.Downloader;
import com.byazt.oqj.DownloadStatus;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yah.st;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;
import com.byazt.yyx.v;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.igexin.push.config.c;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 58, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.etv.st, ix.l, mp, st.InterfaceC0315st {
    public static volatile st k = null;
    public static String st = "st";
    public long ix;
    public ix l;

    @com.byazt.od.st(st = {0, 1, 58, 100})
    public static class ix implements Runnable {
        public long eb;
        public int ix;
        public int k;
        public long l;
        public long st;

        /* JADX INFO: Access modifiers changed from: private */
        public void ix() {
            this.eb = System.currentTimeMillis();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (st()) {
                    st.st().st(this.st, this.ix);
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }

        private ix(long j, int i, long j2, int i2) {
            this.st = j;
            this.ix = i;
            this.l = j2;
            this.k = i2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
        
            if (r9 < r1) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean st() {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.mk.st.ix.st():boolean");
        }

        private int st(boolean z, com.byazt.js.ix ixVar, DownloadInfo downloadInfo, boolean z2, JSONObject jSONObject) {
            com.byazt.ytr.st st = com.byazt.ytr.st.st(downloadInfo.getId());
            int i = 1;
            if (st.st("install_failed_check_ttmd5", 1) == 1) {
                int checkMd5Status = downloadInfo.checkMd5Status();
                try {
                    jSONObject.put("ttmd5_status", checkMd5Status);
                } catch (Throwable unused) {
                }
                if (!com.byazt.eox.re.st(checkMd5Status)) {
                    return 2005;
                }
            }
            int i2 = this.k;
            if (i2 != 2000) {
                return i2;
            }
            if (st.st("install_failed_check_signature", 1) == 1 && t.eb(sl.getContext(), ixVar.eb())) {
                if (!t.st(t.lg(sl.getContext(), downloadInfo.getTargetFilePath()), t.dm(sl.getContext(), ixVar.eb()))) {
                    return 2006;
                }
            }
            if (!z) {
                return 2002;
            }
            long j = this.eb;
            long j2 = this.l;
            if (j <= j2) {
                return 2000;
            }
            try {
                jSONObject.put("install_time", j - j2);
                if (ixVar.z() <= this.l) {
                    i = 0;
                }
                jSONObject.put("install_again", i);
            } catch (Throwable unused2) {
            }
            return !z2 ? 2003 : 2004;
        }
    }

    @com.byazt.od.st(st = {0, 1, 58, 230})
    @WorkerThread
    /* renamed from: com.byazt.mk.st$st, reason: collision with other inner class name */
    public class RunnableC0218st implements Runnable {
        public final int ix;

        public RunnableC0218st(int i) {
            this.ix = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.byazt.bgu.re.st().ix();
                ConcurrentHashMap<Long, com.byazt.js.ix> l = com.byazt.bgu.re.st().l();
                if (l == null || l.isEmpty()) {
                    return;
                }
                st.this.st(l, this.ix);
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    private st() {
        com.byazt.hx.ix.st(this);
        com.byazt.yah.st.st().st(this);
    }

    public static JSONObject ix(JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (jSONObject == null || downloadInfo == null || com.byazt.ytr.st.st(downloadInfo.getId()).st("download_event_opt", 1) == 0) {
            return jSONObject;
        }
        try {
            long ix2 = t.ix(0L);
            double d = ix2;
            jSONObject.put("available_space", d / 1048576.0d);
            long totalBytes = downloadInfo.getTotalBytes();
            double d2 = totalBytes;
            jSONObject.put("apk_size", d2 / 1048576.0d);
            if (ix2 > 0 && totalBytes > 0) {
                jSONObject.put("available_space_ratio", d / d2);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return jSONObject;
    }

    public static String l(@NonNull DownloadInfo downloadInfo, @NonNull com.byazt.js.ix ixVar) {
        File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
        String str = null;
        if (file.exists()) {
            try {
                PackageInfo packageArchiveInfo = sl.getContext().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), com.byazt.hx.l.st());
                if (packageArchiveInfo != null) {
                    str = packageArchiveInfo.packageName;
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        if (TextUtils.isEmpty(str) || str.equals(downloadInfo.getPackageName())) {
            return downloadInfo.getPackageName();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("real_package_name", str);
            jSONObject.put("input_package_name", downloadInfo.getPackageName());
        } catch (JSONException e2) {
            ax.st(e2);
        }
        com.byazt.lt.st.st().st("embeded_ad", "package_name_error", jSONObject, ixVar);
        return str;
    }

    public synchronized void k() {
        ix ixVar = this.l;
        if (ixVar != null) {
            ixVar.ix();
            this.l = null;
        }
    }

    public static st st() {
        if (k == null) {
            synchronized (st.class) {
                try {
                    if (k == null) {
                        k = new st();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    @WorkerThread
    public static synchronized void st(DownloadInfo downloadInfo, com.byazt.js.ix ixVar) {
        synchronized (st.class) {
            if (downloadInfo == null) {
                com.byazt.uzz.l.st().st("onDownloadFinish info null");
                return;
            }
            if (ixVar == null) {
                com.byazt.uzz.l.st().st("onDownloadFinish nativeModel null");
                return;
            }
            if (ixVar.y() != 1) {
                return;
            }
            com.byazt.gnh.dm.st().k(ixVar);
            String l = l(downloadInfo, ixVar);
            com.byazt.bgu.re.st().ix(downloadInfo.getUrl(), l);
            Map<Long, com.byazt.js.ix> st2 = com.byazt.bgu.re.st().st(downloadInfo.getUrl(), l);
            ixVar.re(System.currentTimeMillis());
            ixVar.eb(2);
            ixVar.ix(l);
            st2.put(Long.valueOf(ixVar.ix()), ixVar);
            com.byazt.bgu.lg.st().st(st2.values());
            st(ixVar);
            v.st().ix(ixVar.jf(), downloadInfo);
            ixVar.sl(System.currentTimeMillis());
            dm.st().st(downloadInfo, l);
            if (AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType())) {
                if (com.byazt.cvx.eb.st((com.byazt.js.st) ixVar).st("enable_app_install_receiver", 1) != 1 && sl.lg().optInt("enable_app_install_receiver", 1) != 1) {
                    com.byazt.yyx.t.st().st(ixVar);
                }
                st().ix(downloadInfo, ixVar);
                if (ixVar.yq()) {
                    com.byazt.vr.st.st().st(downloadInfo.getId(), ixVar.ix(), ixVar.sl(), l, downloadInfo.getTitle(), ixVar.k(), downloadInfo.getTargetFilePath());
                }
                ixVar.ix();
                ixVar.k();
            }
        }
    }

    public void ix(DownloadInfo downloadInfo, final com.byazt.js.ix ixVar) {
        if (downloadInfo == null || ixVar == null || com.byazt.ytr.st.st(downloadInfo.getId()).st("install_finish_check_ttmd5", 1) == 0) {
            return;
        }
        final String targetFilePath = downloadInfo.getTargetFilePath();
        if (TextUtils.isEmpty(targetFilePath)) {
            return;
        }
        eb.st().ix(new Runnable() { // from class: com.byazt.mk.st.3
            @Override // java.lang.Runnable
            public void run() {
                String st2 = com.byazt.cvx.st.st(targetFilePath);
                if (TextUtils.isEmpty(st2)) {
                    return;
                }
                com.byazt.zx.k.st(sl.getContext(), "sp_ttdownloader_md5", 0).edit().putString(String.valueOf(ixVar.ix()), st2).apply();
            }
        });
    }

    @Override // com.byazt.yah.st.InterfaceC0315st
    public void ix() {
        com.byazt.vej.st.ix(st, "onAppForeground()");
        k();
        st(5);
    }

    @Override // com.byazt.yah.st.InterfaceC0315st
    public void l() {
        com.byazt.vej.st.ix(st, "onAppBackground()");
        st(6);
    }

    private int ix(com.byazt.js.ix ixVar) {
        int realStatus;
        double st2 = com.byazt.ytr.st.st(ixVar.q()).st("download_failed_finally_hours", 48.0d);
        if (st2 <= 0.0d) {
            return -1;
        }
        if (System.currentTimeMillis() - ixVar.vr() < st2 * 60.0d * 60.0d * 1000.0d) {
            return 1;
        }
        if (ixVar.k.get()) {
            return 0;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(ixVar.q());
        if (downloadInfo == null || (realStatus = downloadInfo.getRealStatus()) == -3 || realStatus == -4) {
            return -1;
        }
        if (!DownloadStatus.isDownloading(realStatus) && ixVar.k.compareAndSet(false, true)) {
            try {
                JSONObject jSONObject = new JSONObject();
                st(jSONObject, downloadInfo);
                jSONObject.putOpt("download_status", Integer.valueOf(realStatus));
                jSONObject.putOpt("fail_status", Integer.valueOf(ixVar.wy()));
                jSONObject.putOpt("fail_msg", ixVar.mp());
                jSONObject.put("download_failed_times", ixVar.x());
                if (downloadInfo.getTotalBytes() > 0) {
                    jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
                }
                jSONObject.put("is_update_download", ixVar.ja() ? 1 : 2);
                com.byazt.lt.st.st().st(ixVar.m(), "download_failed_finally", jSONObject, ixVar);
                com.byazt.bgu.lg.st().st(ixVar);
                return 0;
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return 1;
    }

    private JSONObject ix(@NonNull DownloadInfo downloadInfo, com.byazt.hx.st stVar) {
        com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(downloadInfo);
        if (st2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        stVar.st(jSONObject);
        try {
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
        } catch (Throwable th) {
            ax.st(th);
        }
        com.byazt.cvx.re.st(jSONObject, downloadInfo.getId());
        com.byazt.lt.st.st().st("embeded_ad", "ah_result", jSONObject, st2);
        return jSONObject;
    }

    @WorkerThread
    public synchronized void st(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!t.ix()) {
            final com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(str);
            if (st2 == null) {
                com.byazt.bgu.k.st().st(str);
                return;
            }
            com.byazt.yyx.eb st3 = dm.st().st(st2.st());
            if (st3 != null) {
                st3.re();
            }
            if (st2.l.get()) {
                return;
            }
            if (com.byazt.ytr.st.st(st2.q()).ix("notification_opt_2") == 1) {
                com.byazt.nmb.ix.st().re(st2.q());
            }
            new com.byazt.ht.ix().st(st2, new com.byazt.ht.mi() { // from class: com.byazt.mk.st.1
                @Override // com.byazt.ht.mi
                public void st(boolean z) {
                    com.byazt.vej.st.ix(st.st, "appBackForeground->".concat(String.valueOf(z)));
                    if (!z) {
                        if (com.byazt.ht.st.st(str, st2) || st2.j() != 4) {
                            return;
                        }
                        com.byazt.vr.st.st().st(st2);
                        return;
                    }
                    if (!(com.byazt.ht.re.l(st2) ? com.byazt.ht.st.st(str, st2) : false) && com.byazt.ht.re.k(st2) && st2.j() == 4) {
                        com.byazt.vr.st.st().st(st2);
                    }
                }
            }, com.byazt.cvx.eb.st((com.byazt.js.st) st2).st("try_applink_delay_after_installed", 0));
            com.byazt.gnh.dm.st().re(st2);
            st(str, st2);
            com.byazt.vr.st.st().ix(str);
            DownloadInfo st4 = st((List<DownloadInfo>) Downloader.getInstance(sl.getContext()).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK), str);
            if (st4 != null) {
                if (com.byazt.ytr.st.st(st4.getId()).ix("no_hide_notification") != 1) {
                    com.byazt.nmb.ix.st().st(st4.getId());
                }
                dm.st().ix(st4, str);
                com.byazt.nwc.k.st(st4);
                return;
            }
            dm.st().ix(null, str);
            return;
        }
        throw new RuntimeException("handleAppInstalled in main thread.");
    }

    public void st(DownloadInfo downloadInfo, com.byazt.js.ix ixVar, int i) {
        long max;
        if (downloadInfo == null || ixVar == null) {
            return;
        }
        k();
        long currentTimeMillis = System.currentTimeMillis();
        ixVar.ix(currentTimeMillis);
        ixVar.mi(t.st(Environment.getDataDirectory(), -1L));
        if (i != 2000) {
            max = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        } else {
            long st2 = com.byazt.ytr.st.st(downloadInfo.getId()).st("check_install_failed_delay_time", c.l);
            if (st2 < 0) {
                return;
            } else {
                max = Math.max(st2, 30000L);
            }
        }
        long j = max;
        ix ixVar2 = new ix(ixVar.ix(), downloadInfo.getId(), currentTimeMillis, i);
        eb.st().st(ixVar2, j);
        this.l = ixVar2;
        com.byazt.bgu.lg.st().st(ixVar);
    }

    public void st(final long j, int i) {
        long st2 = com.byazt.ytr.st.st(i).st("check_install_finish_hijack_delay_time", 900000L);
        if (st2 < 0) {
            return;
        }
        eb.st().st(new Runnable() { // from class: com.byazt.mk.st.2
            @Override // java.lang.Runnable
            public void run() {
                st.st().st(j);
            }
        }, Math.max(st2, 300000L));
    }

    public void st(long j) {
        k.st st2;
        int i;
        try {
            com.byazt.js.ix k2 = com.byazt.bgu.re.st().k(j);
            if (k2 != null && !t.ix(k2) && !k2.l.get()) {
                Pair<k.st, Integer> ix2 = com.byazt.bgu.k.st().ix(k2);
                if (ix2 != null) {
                    st2 = (k.st) ix2.first;
                    i = ((Integer) ix2.second).intValue();
                } else {
                    st2 = com.byazt.bgu.k.st().st(k2);
                    i = -1;
                }
                if (st2 == null) {
                    return;
                }
                com.byazt.bgu.k.st().ix(st2.st);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("installed_app_name", st2.k);
                jSONObject.put("installed_pkg_name", st2.st);
                if (i != -1) {
                    jSONObject.put("error_code", i);
                    com.byazt.cvx.re.st(jSONObject, k2.q());
                    com.byazt.lt.st.st().ix("install_finish_hijack", jSONObject, k2);
                    return;
                }
                com.byazt.lt.st.st().ix("install_finish_may_hijack", jSONObject, k2);
            }
        } catch (Throwable th) {
            com.byazt.uzz.l.st().st(th, "trySendInstallFinishHijack");
        }
    }

    public void st(String str, com.byazt.js.ix ixVar) {
        if (ixVar != null && t.ix(ixVar) && ixVar.l.compareAndSet(false, true)) {
            int i = 4;
            if (ixVar.j() == 4) {
                com.byazt.suh.m i2 = sl.i();
                if (i2 != null) {
                    i2.st(ixVar.jf());
                }
            } else {
                i = 3;
            }
            com.byazt.lt.st.st().st(ixVar.m(), "install_finish", st(ixVar, str, i), ixVar);
            com.byazt.bgu.lg.st().st(ixVar);
        }
    }

    private static DownloadInfo st(List<DownloadInfo> list, String str) {
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null) {
                    if (str.equals(downloadInfo.getPackageName())) {
                        return downloadInfo;
                    }
                    if (t.st(sl.getContext(), downloadInfo.getTargetFilePath(), str)) {
                        return downloadInfo;
                    }
                }
            }
        }
        return null;
    }

    public static JSONObject st(JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (jSONObject != null && downloadInfo != null) {
            int i = 1;
            if (com.byazt.ytr.st.st(downloadInfo.getId()).st("download_event_opt", 1) == 0) {
                return jSONObject;
            }
            try {
                jSONObject.put("download_id", downloadInfo.getId());
                jSONObject.put("name", downloadInfo.getName());
                jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.put("current_network_quality", com.byazt.bk.v.st().ix().name());
                jSONObject.put("only_wifi", downloadInfo.isOnlyWifi() ? 1 : 0);
                jSONObject.put("need_https_degrade", downloadInfo.isNeedHttpsToHttpRetry() ? 1 : 0);
                jSONObject.put("https_degrade_retry_used", downloadInfo.isHttpsToHttpRetryUsed() ? 1 : 0);
                jSONObject.put("chunk_count", downloadInfo.getChunkCount());
                jSONObject.put("retry_count", downloadInfo.getRetryCount());
                jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
                jSONObject.put("need_retry_delay", downloadInfo.isNeedRetryDelay() ? 1 : 0);
                jSONObject.put("backup_url_used", downloadInfo.isBackUpUrlUsed() ? 1 : 0);
                jSONObject.put("head_connection_error_msg", downloadInfo.getHeadConnectionException() != null ? downloadInfo.getHeadConnectionException() : "");
                jSONObject.put("need_independent_process", downloadInfo.isNeedIndependentProcess() ? 1 : 0);
                jSONObject.put("total_retry_count", downloadInfo.getTotalRetryCount());
                jSONObject.put("cur_retry_time_in_total", downloadInfo.getCurRetryTimeInTotal());
                jSONObject.put("real_download_time", downloadInfo.getRealDownloadTime());
                jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
                jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
                jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
                jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
                jSONObject.put("chunk_downgrade_retry_used", downloadInfo.isChunkDowngradeRetryUsed() ? 1 : 0);
                jSONObject.put("need_chunk_downgrade_retry", downloadInfo.isNeedChunkDowngradeRetry() ? 1 : 0);
                jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
                jSONObject.put("preconnect_level", downloadInfo.getPreconnectLevel());
                jSONObject.put("md5", downloadInfo.getMd5());
                jSONObject.put("expect_file_length", downloadInfo.getExpectFileLength());
                jSONObject.put("retry_schedule_count", downloadInfo.getRetryScheduleCount());
                jSONObject.put("rw_concurrent", downloadInfo.isRwConcurrent() ? 1 : 0);
                double curBytes = downloadInfo.getCurBytes() / 1048576.0d;
                double realDownloadTime = downloadInfo.getRealDownloadTime() / 1000.0d;
                if (curBytes > 0.0d && realDownloadTime > 0.0d) {
                    double d = curBytes / realDownloadTime;
                    try {
                        jSONObject.put("download_speed", d);
                    } catch (Exception unused) {
                    }
                    com.byazt.vej.st.ix(st, "download speed : " + d + "MB/s");
                }
                try {
                    jSONObject.put("is_download_service_foreground", Downloader.getInstance(sl.getContext()).isDownloadServiceForeground(downloadInfo.getId()) ? 1 : 0);
                } catch (Exception e) {
                    ax.st(e);
                }
                if (downloadInfo.getBackUpUrls() != null) {
                    jSONObject.put("backup_url_count", downloadInfo.getBackUpUrls().size());
                    jSONObject.put("cur_backup_url_index", downloadInfo.getCurBackUpUrlIndex());
                }
                jSONObject.put("clear_space_restart_times", com.byazt.nwc.k.st().ix(downloadInfo.getUrl()));
                jSONObject.put("mime_type", downloadInfo.getMimeType());
                if (!com.byazt.eox.re.l(sl.getContext())) {
                    i = 2;
                }
                jSONObject.put("network_available", i);
                jSONObject.put("status_code", downloadInfo.getHttpStatusCode());
                ix(jSONObject, downloadInfo);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return jSONObject;
    }

    private static void st(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        String gu = TextUtils.isEmpty(ixVar.gu()) ? "" : ixVar.gu();
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(ixVar.q());
        ixVar.sl("");
        com.byazt.bgu.lg.st().st(ixVar);
        JSONObject st2 = st(new JSONObject(), downloadInfo);
        int i = 1;
        try {
            st2.putOpt("finish_reason", gu);
            st2.putOpt("finish_from_reserve_wifi", Integer.valueOf(downloadInfo.isDownloadFromReserveWifi() ? 1 : 0));
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.js.ix st3 = com.byazt.bgu.re.st().st(downloadInfo);
        com.byazt.cvx.re.st(st2, downloadInfo.getId());
        try {
            st2.put("download_failed_times", st3.x());
            st2.put("can_show_notification", com.byazt.jl.k.st() ? 1 : 2);
            if (downloadInfo.getExpectFileLength() > 0 && downloadInfo.getTotalBytes() > 0) {
                st2.put("file_length_gap", downloadInfo.getExpectFileLength() - downloadInfo.getTotalBytes());
            }
            st2.put("ttmd5_status", downloadInfo.getTTMd5CheckStatus());
            st2.put("has_send_download_failed_finally", st3.k.get() ? 1 : 2);
            if (!st3.ja()) {
                i = 2;
            }
            st2.put("is_update_download", i);
            com.byazt.cvx.re.st(st3, st2);
        } catch (Throwable th) {
            ax.st(th);
        }
        com.byazt.lt.st.st().ix("download_finish", st2, ixVar);
    }

    private int st(com.byazt.js.ix ixVar, DownloadInfo downloadInfo, String str, JSONObject jSONObject) {
        int ix2 = com.byazt.hx.l.ix(sl.getContext(), downloadInfo);
        int ix3 = t.ix(sl.getContext(), str);
        if (ix2 > 0 && ix3 > 0 && ix2 != ix3) {
            return ix3 > ix2 ? MspSdkCode.CODE_METHOD_CALL_EXCEPTION : MspSdkCode.CODE_NOT_SUPPORT_KITINFP_SERVICE;
        }
        if (com.byazt.ytr.st.st(ixVar.q()).st("install_finish_check_ttmd5", 1) != 1) {
            return 3001;
        }
        String string = com.byazt.zx.k.st(sl.getContext(), "sp_ttdownloader_md5", 0).getString(String.valueOf(ixVar.ix()), null);
        if (TextUtils.isEmpty(string) && downloadInfo != null) {
            string = com.byazt.cvx.st.st(downloadInfo.getTargetFilePath());
        }
        int st2 = com.byazt.cvx.st.st(string, com.byazt.cvx.st.ix(str));
        try {
            jSONObject.put("ttmd5_status", st2);
        } catch (Throwable unused) {
        }
        if (st2 == 0) {
            return 3000;
        }
        return st2 == 1 ? 3002 : 3001;
    }

    @Override // com.byazt.etv.st
    public void st(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.ix < c.l) {
            return;
        }
        eb.st().st(new RunnableC0218st(i), this.ix > 0 ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : RtspMediaSource.DEFAULT_TIMEOUT_MS);
        this.ix = currentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void st(@NonNull ConcurrentHashMap<Long, com.byazt.js.ix> concurrentHashMap, int i) {
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        for (com.byazt.js.ix ixVar : concurrentHashMap.values()) {
            if (ixVar.l.get()) {
                if (currentTimeMillis - ixVar.vr() >= com.byazt.ytr.st.st(ixVar.q()).st("start_event_expire_hours", 168) * 3600000) {
                    arrayList.add(Long.valueOf(ixVar.ix()));
                }
            } else if (ixVar.y() == 1) {
                if (ix(ixVar) <= 0 && currentTimeMillis - ixVar.vr() >= com.byazt.ytr.st.st(ixVar.q()).st("start_event_expire_hours", 168) * 3600000) {
                    arrayList.add(Long.valueOf(ixVar.ix()));
                }
            } else if (ixVar.y() == 2) {
                if (!ixVar.s()) {
                    if (t.ix(ixVar)) {
                        if (ixVar.j() == 4) {
                            i = ixVar.j();
                            com.byazt.suh.m i2 = sl.i();
                            if (i2 != null) {
                                i2.st(ixVar.jf());
                            }
                        }
                        ixVar.m(false);
                        com.byazt.lt.st.st().st(st(ixVar, ixVar.eb(), i), ixVar);
                        arrayList.add(Long.valueOf(ixVar.ix()));
                        com.byazt.nwc.k.st(ixVar);
                    } else if (ixVar.s() && ixVar.j() == 4 && i == 1 && !t.ix(ixVar)) {
                        com.byazt.cvx.sl.st().st(st, "trySendAndRefreshAdEvent", "命中兜底逻辑,尝试对广播监听执行冷启兜底逻辑");
                        lg.st().st(ixVar);
                    } else if (currentTimeMillis - ixVar.vr() >= com.byazt.ytr.st.st(ixVar.q()).st("finish_event_expire_hours", 168) * 3600000) {
                        arrayList.add(Long.valueOf(ixVar.ix()));
                    } else if (TextUtils.isEmpty(ixVar.eb())) {
                        arrayList.add(Long.valueOf(ixVar.ix()));
                    }
                }
            } else {
                arrayList.add(Long.valueOf(ixVar.ix()));
            }
        }
        com.byazt.bgu.re.st().st(arrayList);
    }

    @Override // com.byazt.hx.ix.l
    public void st(DownloadInfo downloadInfo, com.byazt.hx.st stVar) {
        JSONObject ix2;
        if (downloadInfo == null || stVar == null) {
            return;
        }
        JSONArray eb = com.byazt.ytr.st.st(downloadInfo.getId()).eb("ah_report_config");
        if (stVar.ix != 0) {
            downloadInfo.getTempCacheData().remove(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        }
        if (eb == null || (ix2 = ix(downloadInfo, stVar)) == null) {
            return;
        }
        downloadInfo.getTempCacheData().put("ah_ext_json", ix2);
    }

    @Override // com.byazt.bgw.mp
    public void st(@Nullable final DownloadInfo downloadInfo, @Nullable String str) {
        if (downloadInfo == null) {
            com.byazt.uzz.l.st().st("info is null");
        } else if ((com.byazt.ytr.st.st(downloadInfo).ix("check_applink_mode") & 2) != 0) {
            final JSONObject jSONObject = (JSONObject) downloadInfo.getTempCacheData().get("ah_ext_json");
            com.byazt.ht.eb.st().ix(new com.byazt.ht.k() { // from class: com.byazt.mk.st.4
                @Override // com.byazt.ht.k
                public void st(boolean z) {
                    if (!z) {
                        Intent intent = (Intent) downloadInfo.getTempCacheData().get(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                        if (intent != null) {
                            downloadInfo.getTempCacheData().remove(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                            com.byazt.hx.l.st(sl.getContext(), intent);
                            t.st(jSONObject, LiveConfigKey.BACKUP, (Object) 1);
                        } else {
                            t.st(jSONObject, LiveConfigKey.BACKUP, (Object) 2);
                        }
                    }
                    com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(downloadInfo);
                    if (st2 != null) {
                        com.byazt.lt.st.st().st(z ? "installer_delay_success" : "installer_delay_failed", jSONObject, st2);
                    } else {
                        com.byazt.uzz.l.st().ix("ah nativeModel=null");
                    }
                    if (z) {
                        sl.jf();
                        sl.getContext();
                    }
                }
            });
        }
    }

    private JSONObject st(com.byazt.js.ix ixVar, String str, int i) {
        com.byazt.hx.st st2;
        JSONObject jSONObject = new JSONObject();
        try {
            DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(ixVar.q());
            jSONObject.putOpt(a.InterfaceC0463a.hnadsd, Integer.valueOf(i));
            com.byazt.cvx.re.st(jSONObject, ixVar.q());
            com.byazt.cvx.re.st(ixVar, jSONObject);
            jSONObject.put("is_update_download", ixVar.ja() ? 1 : 2);
            jSONObject.put("install_after_back_app", ixVar.au() ? 1 : 2);
            jSONObject.putOpt("clean_space_install_params", ixVar.oj() ? "1" : "2");
            if (downloadInfo != null) {
                st(jSONObject, downloadInfo);
                try {
                    jSONObject.put("uninstall_resume_count", downloadInfo.getUninstallResumeCount());
                    if (ixVar.z() > 0) {
                        long currentTimeMillis = System.currentTimeMillis() - ixVar.z();
                        jSONObject.put("install_time", currentTimeMillis);
                        if (currentTimeMillis > com.byazt.ytr.st.st(downloadInfo.getId()).st("check_install_finish_expired_duration", 86400000L)) {
                            jSONObject.put("install_expired", 1);
                        } else {
                            jSONObject.put("install_expired", 0);
                        }
                    }
                } catch (Throwable unused) {
                }
                String st3 = com.byazt.eox.re.st(downloadInfo.getTempCacheData().get("ah_attempt"), (String) null);
                if (!TextUtils.isEmpty(st3) && (st2 = com.byazt.hx.st.st(st3)) != null) {
                    st2.st(jSONObject);
                }
            }
            int st4 = st(ixVar, downloadInfo, str, jSONObject);
            jSONObject.put("fail_status", st4);
            if (st4 == 3000) {
                jSONObject.put("hijack", 2);
            } else if (st4 == 3001) {
                jSONObject.put("hijack", 0);
            } else {
                jSONObject.put("hijack", 1);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return jSONObject;
    }

    public void st(DownloadInfo downloadInfo, long j, long j2, long j3, long j4, long j5, boolean z) {
        com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(downloadInfo);
        if (st2 == null) {
            com.byazt.uzz.l.st().st("trySendClearSpaceEvent nativeModel null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("space_before", Double.valueOf(j / 1048576.0d));
            jSONObject.putOpt("space_cleaned", Double.valueOf((j2 - j) / 1048576.0d));
            jSONObject.putOpt("clean_up_time_cost", Long.valueOf(j4));
            jSONObject.putOpt("is_download_restarted", Integer.valueOf(z ? 1 : 0));
            jSONObject.putOpt("byte_required", Long.valueOf(j3));
            jSONObject.putOpt("byte_required_after", Double.valueOf((j3 - j2) / 1048576.0d));
            jSONObject.putOpt("clear_sleep_time", Long.valueOf(j5));
            com.byazt.cvx.re.l(downloadInfo, jSONObject);
            com.byazt.lt.st.st().st("cleanup", jSONObject, st2);
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
