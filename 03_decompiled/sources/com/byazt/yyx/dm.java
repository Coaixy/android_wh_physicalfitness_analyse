package com.byazt.yyx;

import android.content.Context;
import android.os.Environment;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.bgw.IDownloadListener;
import com.byazt.cvx.ax;
import com.byazt.cvx.m;
import com.byazt.gf.AdDownloadModel;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.lkz.DownloadShortInfo;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.suh.jf;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hjq.permissions.Permission;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm implements ax.st {
    public ix eb;
    public long ix;
    public eb k;
    public boolean l = false;
    public com.byazt.bgu.eb st;

    public interface ix {
        void st(DownloadInfo downloadInfo);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 109})
    public static class st extends com.byazt.bgw.st {
        public com.byazt.cvx.ax st;

        public st(com.byazt.cvx.ax axVar) {
            this.st = axVar;
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onCanceled(DownloadInfo downloadInfo) {
            st(downloadInfo, -4);
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            st(downloadInfo, -1);
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onPause(DownloadInfo downloadInfo) {
            st(downloadInfo, -2);
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onPrepare(DownloadInfo downloadInfo) {
            st(downloadInfo, 1);
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onProgress(DownloadInfo downloadInfo) {
            st(downloadInfo, 4);
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onStart(DownloadInfo downloadInfo) {
            st(downloadInfo, 2);
        }

        @Override // com.byazt.bgw.AbsDownloadListener, com.byazt.bgw.IDownloadListener
        public void onSuccessed(DownloadInfo downloadInfo) {
            st(downloadInfo, -3);
        }

        @Override // com.byazt.bgw.st, com.byazt.bgw.q
        public void st(DownloadInfo downloadInfo) {
            st(downloadInfo, 11);
        }

        private void st(DownloadInfo downloadInfo, int i) {
            Message obtain = Message.obtain();
            obtain.what = 3;
            obtain.obj = downloadInfo;
            obtain.arg1 = i;
            this.st.sendMessage(obtain);
        }
    }

    public dm(eb ebVar) {
        this.k = ebVar;
    }

    private boolean eb() {
        return this.st.k.isAddToDownloadManage();
    }

    private boolean k() {
        DownloadModel downloadModel = this.st.ix;
        return (downloadModel == null || TextUtils.isEmpty(downloadModel.getPackageName()) || TextUtils.isEmpty(this.st.ix.getDownloadUrl())) ? false : true;
    }

    private boolean l() {
        return k() && eb();
    }

    private boolean re() {
        return com.byazt.cvx.t.st(this.st.ix) && lg.st(this.st.k.getLinkMode());
    }

    public void ix(@Nullable DownloadInfo downloadInfo) {
        ix ixVar = this.eb;
        if (ixVar != null) {
            ixVar.st(downloadInfo);
            this.eb = null;
        }
    }

    @Override // com.byazt.cvx.ax.st
    public void st(Message message) {
    }

    private boolean eb(DownloadInfo downloadInfo) {
        return !com.byazt.cvx.t.st(this.st.ix) && re(downloadInfo);
    }

    private boolean re(DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.getStatus() == -3 && com.byazt.eox.re.k(downloadInfo.getSavePath(), downloadInfo.getName());
    }

    public void l(DownloadInfo downloadInfo) {
        if (!lg.st(this.st.ix) || this.l) {
            return;
        }
        com.byazt.lt.st.st().st("file_status", (downloadInfo == null || !com.byazt.cvx.t.ix(downloadInfo.getTargetFilePath())) ? 2 : 1, this.st);
        this.l = true;
    }

    public void st(long j) {
        this.ix = j;
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        this.st = eb;
        if (eb.x()) {
            com.byazt.uzz.l.st().st("setAdId ModelBox notValid");
        }
    }

    private void ix(final jf jfVar) {
        String str;
        if (com.byazt.cvx.m.ix("android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (jfVar != null) {
                jfVar.st();
                return;
            }
            return;
        }
        if (com.byazt.cvx.t.st()) {
            str = Permission.READ_MEDIA_IMAGES;
            if (com.byazt.cvx.m.ix(Permission.READ_MEDIA_IMAGES) || com.byazt.cvx.m.ix(Permission.READ_MEDIA_AUDIO) || com.byazt.cvx.m.ix(Permission.READ_MEDIA_VIDEO)) {
                if (jfVar != null) {
                    jfVar.st();
                    return;
                }
                return;
            }
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        com.byazt.cvx.m.st(new String[]{str}, new m.st() { // from class: com.byazt.yyx.dm.2
            @Override // com.byazt.cvx.m.st
            public void st() {
                jf jfVar2 = jfVar;
                if (jfVar2 != null) {
                    jfVar2.st();
                }
            }

            @Override // com.byazt.cvx.m.st
            public void st(String str2) {
                jf jfVar2 = jfVar;
                if (jfVar2 != null) {
                    jfVar2.st(str2);
                }
            }
        });
    }

    public boolean k(DownloadInfo downloadInfo) {
        return re() || eb(downloadInfo);
    }

    public void st(DownloadInfo downloadInfo) {
        this.l = false;
        ix(downloadInfo);
    }

    public boolean st(Context context, int i, boolean z) {
        if (com.byazt.cvx.t.st(this.st.ix)) {
            com.byazt.js.ix k = com.byazt.bgu.re.st().k(this.st.st);
            if (k != null) {
                com.byazt.nmb.ix.st().re(k.q());
            }
            return com.byazt.ht.st.st(this.st);
        }
        if (st(i) && !TextUtils.isEmpty(this.st.ix.getPackageName()) && sl.lg().optInt("disable_market") != 1) {
            if (com.byazt.ht.st.st(this.st, i)) {
                return true;
            }
            return this.k.lg() && this.k.k(true);
        }
        if (!z || this.st.k.getDownloadMode() != 4 || this.k.eb()) {
            return false;
        }
        this.k.l(true);
        return true;
    }

    @Nullable
    public String ix() {
        File externalFilesDir = sl.getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        if (externalFilesDir.exists()) {
            return externalFilesDir.getAbsolutePath();
        }
        return null;
    }

    @NonNull
    public static List<com.byazt.qjk.st> ix(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof com.byazt.qjk.st) {
                    arrayList.add((com.byazt.qjk.st) obj);
                } else {
                    if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof com.byazt.qjk.st) {
                            arrayList.add((com.byazt.qjk.st) softReference.get());
                        }
                    }
                    if (obj instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) obj;
                        if (weakReference.get() instanceof com.byazt.qjk.st) {
                            arrayList.add((com.byazt.qjk.st) weakReference.get());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean st(int i) {
        if (this.st.k.getDownloadMode() == 2 && i == 2) {
            return true;
        }
        return this.st.k.getDownloadMode() == 2 && i == 1 && sl.lg().optInt("disable_lp_if_market", 0) == 1;
    }

    public boolean st(int i, DownloadModel downloadModel) {
        return com.byazt.ho.eb.l() && st(i) && !com.byazt.cvx.t.st(downloadModel);
    }

    public boolean st(boolean z) {
        return !z && this.st.k.getDownloadMode() == 1;
    }

    public void st(@NonNull final jf jfVar) {
        if (!TextUtils.isEmpty(this.st.ix.getFilePath())) {
            String filePath = this.st.ix.getFilePath();
            if (filePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                jfVar.st();
                return;
            }
            try {
                String parent = sl.getContext().getExternalCacheDir().getParent();
                if (parent.endsWith("/cache")) {
                    parent = parent.substring(0, parent.indexOf("/cache"));
                }
                if (filePath.startsWith(parent)) {
                    jfVar.st();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        ix(new jf() { // from class: com.byazt.yyx.dm.1
            @Override // com.byazt.suh.jf
            public void st() {
                jfVar.st();
            }

            @Override // com.byazt.suh.jf
            public void st(String str) {
                sl.l().st(1, sl.getContext(), dm.this.st.ix, "您已禁止使用存储权限，请授权后再下载", null, 1);
                com.byazt.lt.st.st().ix(dm.this.ix, 1);
                jfVar.st(str);
            }
        });
    }

    public void st(Message message, DownloadShortInfo downloadShortInfo, Map<Integer, Object> map) {
        ix ixVar;
        if (message == null || message.what != 3) {
            return;
        }
        DownloadInfo downloadInfo = (DownloadInfo) message.obj;
        int i = message.arg1;
        if (i != 1 && i != 6 && i == 2) {
            if (downloadInfo.getIsFirstDownload()) {
                com.byazt.mk.dm st2 = com.byazt.mk.dm.st();
                com.byazt.bgu.eb ebVar = this.st;
                st2.st(ebVar.ix, ebVar.k, ebVar.l);
                downloadInfo.setFirstDownload(false);
            }
            com.byazt.lt.st.st().st(downloadInfo);
        }
        downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
        m.st(downloadShortInfo);
        int st3 = com.byazt.hx.l.st(downloadInfo.getStatus());
        long totalBytes = downloadInfo.getTotalBytes();
        int curBytes = totalBytes > 0 ? (int) ((downloadInfo.getCurBytes() * 100) / totalBytes) : 0;
        if ((totalBytes > 0 || com.byazt.ytr.st.l().st("fix_click_start")) && (ixVar = this.eb) != null) {
            ixVar.st(downloadInfo);
            this.eb = null;
        }
        for (DownloadStatusChangeListener downloadStatusChangeListener : st(map)) {
            if (st3 != 1) {
                if (st3 == 2) {
                    downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, m.st(downloadInfo.getId(), curBytes));
                } else if (st3 == 3) {
                    if (downloadInfo.getStatus() == -4) {
                        downloadStatusChangeListener.onIdle();
                    } else if (downloadInfo.getStatus() == -1) {
                        downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                    } else if (downloadInfo.getStatus() == -3) {
                        if (com.byazt.cvx.t.st(this.st.ix)) {
                            downloadStatusChangeListener.onInstalled(downloadShortInfo);
                        } else {
                            downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                        }
                    }
                }
            } else if (downloadInfo.getStatus() != 11) {
                downloadStatusChangeListener.onDownloadActive(downloadShortInfo, m.st(downloadInfo.getId(), curBytes));
            } else {
                Iterator<com.byazt.qjk.st> it = ix(map).iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
    }

    public void st() {
        if (this.eb == null) {
            this.eb = new ix() { // from class: com.byazt.yyx.dm.3
                @Override // com.byazt.yyx.dm.ix
                public void st(DownloadInfo downloadInfo) {
                    com.byazt.lt.st.st().st(dm.this.ix, 2, downloadInfo);
                }
            };
        }
    }

    public int st(Context context, IDownloadListener iDownloadListener) {
        com.byazt.nwc.st stVar;
        com.byazt.yon.l st2;
        if (context == null) {
            return 0;
        }
        Map<String, String> headers = this.st.ix.getHeaders();
        ArrayList arrayList = new ArrayList();
        if (sl.lg().optInt("enable_send_click_id_in_apk", 1) == 1 && !TextUtils.isEmpty(this.st.ix.getLogExtra()) && (st2 = st(this.st.ix.getLogExtra())) != null) {
            arrayList.add(st2);
        }
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                if (entry != null) {
                    arrayList.add(new com.byazt.yon.l(entry.getKey(), entry.getValue()));
                }
            }
        }
        String st3 = com.byazt.cvx.k.st(String.valueOf(this.st.ix.getId()), this.st.ix.getNotificationJumpUrl(), this.st.ix.isShowToast(), String.valueOf(this.st.ix.getModelType()));
        com.byazt.ytr.st ix2 = com.byazt.cvx.eb.ix(this.st.ix);
        JSONObject st4 = com.byazt.cvx.eb.st(this.st.ix);
        if (!this.st.k.enableAH()) {
            st4 = com.byazt.cvx.t.st(st4);
            com.byazt.cvx.t.st(st4, "ah_plans", new JSONArray());
        }
        int executorGroup = this.st.ix.getExecutorGroup();
        if (this.st.ix.isAd() || lg.ix(this.st.ix)) {
            executorGroup = 4;
        }
        String st5 = st(ix2);
        DownloadInfo downloadInfo = Downloader.getInstance(sl.getContext()).getDownloadInfo(com.byazt.juy.l.st(this.st.ix.getDownloadUrl(), st5));
        if (downloadInfo != null && 3 == this.st.ix.getModelType()) {
            downloadInfo.setFirstDownload(true);
        }
        com.byazt.hx.re ek = new com.byazt.hx.re(context, this.st.ix.getDownloadUrl()).ix(this.st.ix.getBackupUrls()).st(this.st.ix.getName()).eb(st3).st(arrayList).st(this.st.ix.isShowNotification()).l(this.st.ix.isNeedWifi()).ix(this.st.ix.getFileName()).l(st5).v(this.st.ix.getAppIcon()).dm(this.st.ix.getMd5()).m(this.st.ix.getSdkMonitorScene()).st(this.st.ix.getExpectFileLength()).st(iDownloadListener).sl(this.st.ix.needIndependentProcess() || ix2.st("need_independent_process", 0) == 1).st(this.st.ix.getDownloadFileUriProvider()).ix(this.st.ix.autoInstallWithoutNotification()).mi(this.st.ix.getPackageName()).k(1000).eb(100).st(st4).lg(true).m(true).ix(ix2.st("retry_count", 5)).l(ix2.st("backup_url_retry_count", 0)).m(true).t(ix2.st("need_head_connection", 0) == 1).k(ix2.st("need_https_to_http_retry", 0) == 1).dm(ix2.st("need_chunk_downgrade_retry", 1) == 1).mi(ix2.st("need_retry_delay", 0) == 1).lg(ix2.l("retry_delay_time_array")).v(ix2.st("need_reuse_runnable", 0) == 1).re(executorGroup).e(this.st.ix.isAutoInstall()).ek(this.st.ix.distinctDir());
        if (!TextUtils.isEmpty(this.st.ix.getMimeType())) {
            ek.re(this.st.ix.getMimeType());
        } else {
            ek.re(AdBaseConstants.MIME_APK);
        }
        if (ix2.st("notification_opt_2", 0) == 1) {
            ek.st(false);
            ek.ix(true);
        }
        if (ix2.st("clear_space_use_disk_handler", 0) == 1) {
            stVar = new com.byazt.nwc.st();
            ek.st(stVar);
        } else {
            stVar = null;
        }
        DownloadModel downloadModel = this.st.ix;
        if ((downloadModel instanceof AdDownloadModel) && !TextUtils.isEmpty(((AdDownloadModel) downloadModel).getTaskKey())) {
            ek.k(((AdDownloadModel) this.st.ix).getTaskKey());
        }
        int st6 = lg.st(this.st, l(), ek);
        if (stVar != null) {
            stVar.st(st6);
        }
        return st6;
    }

    private String st(com.byazt.ytr.st stVar) {
        boolean z;
        String str;
        if (!TextUtils.isEmpty(this.st.ix.getFilePath())) {
            return this.st.ix.getFilePath();
        }
        DownloadInfo st2 = com.byazt.hx.k.v().st(sl.getContext(), this.st.ix.getDownloadUrl());
        if (!com.byazt.cvx.t.st()) {
            z = com.byazt.cvx.m.ix("android.permission.WRITE_EXTERNAL_STORAGE");
        } else {
            z = com.byazt.cvx.m.ix(Permission.READ_MEDIA_IMAGES) || com.byazt.cvx.m.ix(Permission.READ_MEDIA_AUDIO) || com.byazt.cvx.m.ix(Permission.READ_MEDIA_VIDEO);
        }
        String ix2 = ix();
        if (st2 != null && !TextUtils.isEmpty(st2.getSavePath())) {
            String savePath = st2.getSavePath();
            if (z || savePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                return savePath;
            }
            try {
                if (!TextUtils.isEmpty(ix2)) {
                    if (savePath.startsWith(ix2)) {
                        return savePath;
                    }
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
            Downloader.getInstance(com.byazt.juy.l.zw()).cancel(st2.getId());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ttdownloader_code", Integer.valueOf(z ? 1 : 2));
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        com.byazt.lt.st.st().st("label_external_permission", jSONObject, this.st);
        try {
            str = com.byazt.hx.l.ix();
        } catch (Exception unused) {
            str = null;
        }
        int st3 = com.byazt.cvx.eb.st(stVar);
        if (st3 != 0) {
            if (st3 != 4 && (z || st3 != 2)) {
                if ((st3 == 3 || (!z && st3 == 1)) && !TextUtils.isEmpty(ix2)) {
                    return ix2;
                }
            } else {
                File filesDir = sl.getContext().getFilesDir();
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (filesDir.exists()) {
                    return filesDir.getAbsolutePath();
                }
            }
        }
        return str;
    }

    public void st(DownloadInfo downloadInfo, boolean z) {
        if (this.st.ix == null || downloadInfo == null || downloadInfo.getId() == 0) {
            return;
        }
        int status = downloadInfo.getStatus();
        if (status != -1 && status != -4) {
            if (lg.st(this.st.ix) || (z && com.byazt.lt.l.st().l() && (status == -2 || status == -3))) {
                com.byazt.lt.st.st().st(this.ix, 2);
            }
        } else {
            com.byazt.lt.st.st().st(this.ix, 2);
        }
        switch (status) {
            case -4:
            case -1:
                st();
                com.byazt.bgu.re st2 = com.byazt.bgu.re.st();
                com.byazt.bgu.eb ebVar = this.st;
                st2.st(new com.byazt.js.ix(ebVar.ix, ebVar.l, ebVar.k, downloadInfo.getId()));
                break;
            case -3:
                if (com.byazt.cvx.t.st(this.st.ix)) {
                    com.byazt.uzz.l.st().ix("SUCCESSED isInstalledApp");
                    break;
                } else {
                    com.byazt.lt.st.st().st(this.ix, 5, downloadInfo);
                    if (z && com.byazt.lt.l.st().ix() && !com.byazt.lt.l.st().ix(this.ix, this.st.ix.getLogExtra())) {
                        com.byazt.lt.st.st().st(this.ix, 2);
                        break;
                    }
                }
                break;
            case -2:
                com.byazt.lt.st.st().st(this.ix, 4, downloadInfo);
                if (z && com.byazt.lt.l.st().ix() && !com.byazt.lt.l.st().ix(this.ix, this.st.ix.getLogExtra())) {
                    com.byazt.lt.st.st().st(this.ix, 2);
                    break;
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                com.byazt.lt.st.st().st(this.ix, 3, downloadInfo);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.yon.DownloadInfo r6, com.byazt.lkz.DownloadShortInfo r7, java.util.List<com.byazt.qjk.DownloadStatusChangeListener> r8, boolean r9) {
        /*
            r5 = this;
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            if (r6 == 0) goto L99
            if (r7 != 0) goto Ld
            goto L99
        Ld:
            r0 = 0
            long r1 = r6.getTotalBytes()     // Catch: java.lang.Exception -> L26
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L2a
            long r1 = r6.getCurBytes()     // Catch: java.lang.Exception -> L26
            r3 = 100
            long r1 = r1 * r3
            long r3 = r6.getTotalBytes()     // Catch: java.lang.Exception -> L26
            long r1 = r1 / r3
            int r1 = (int) r1
            goto L2b
        L26:
            r1 = move-exception
            com.byazt.hd.ax.st(r1)
        L2a:
            r1 = r0
        L2b:
            if (r1 >= 0) goto L2e
            goto L2f
        L2e:
            r0 = r1
        L2f:
            r7.updateFromNewDownloadInfo(r6)
            com.byazt.yyx.m.st(r7)
            java.util.Iterator r8 = r8.iterator()
        L39:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L98
            java.lang.Object r1 = r8.next()
            com.byazt.qjk.DownloadStatusChangeListener r1 = (com.byazt.qjk.DownloadStatusChangeListener) r1
            int r2 = r6.getStatus()
            switch(r2) {
                case -4: goto L83;
                case -3: goto L79;
                case -2: goto L6d;
                case -1: goto L69;
                case 0: goto L83;
                case 1: goto L5d;
                case 2: goto L5d;
                case 3: goto L5d;
                case 4: goto L5d;
                case 5: goto L5d;
                case 6: goto L4c;
                case 7: goto L5d;
                case 8: goto L5d;
                case 9: goto L4c;
                case 10: goto L4c;
                case 11: goto L4d;
                default: goto L4c;
            }
        L4c:
            goto L39
        L4d:
            boolean r2 = r1 instanceof com.byazt.qjk.st
            if (r2 != 0) goto L39
            int r2 = r6.getId()
            int r2 = com.byazt.yyx.m.st(r2, r0)
            r1.onDownloadActive(r7, r2)
            goto L39
        L5d:
            int r2 = r6.getId()
            int r2 = com.byazt.yyx.m.st(r2, r0)
            r1.onDownloadActive(r7, r2)
            goto L39
        L69:
            r1.onDownloadFailed(r7)
            goto L39
        L6d:
            int r2 = r6.getId()
            int r2 = com.byazt.yyx.m.st(r2, r0)
            r1.onDownloadPaused(r7, r2)
            goto L39
        L79:
            if (r9 == 0) goto L7f
            r1.onInstalled(r7)
            goto L39
        L7f:
            r1.onDownloadFinished(r7)
            goto L39
        L83:
            com.byazt.bgu.eb r2 = r5.st
            com.byazt.qjk.DownloadModel r2 = r2.ix
            boolean r2 = com.byazt.cvx.t.st(r2)
            if (r2 == 0) goto L94
            r2 = -3
            r7.status = r2
            r1.onInstalled(r7)
            goto L39
        L94:
            r1.onIdle()
            goto L39
        L98:
            return
        L99:
            java.util.Iterator r6 = r8.iterator()
        L9d:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lad
            java.lang.Object r7 = r6.next()
            com.byazt.qjk.DownloadStatusChangeListener r7 = (com.byazt.qjk.DownloadStatusChangeListener) r7
            r7.onIdle()
            goto L9d
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yyx.dm.st(com.byazt.yon.DownloadInfo, com.byazt.lkz.DownloadShortInfo, java.util.List, boolean):void");
    }

    @NonNull
    public static List<DownloadStatusChangeListener> st(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof DownloadStatusChangeListener) {
                    arrayList.add((DownloadStatusChangeListener) obj);
                } else {
                    if (obj instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) obj;
                        if (softReference.get() instanceof DownloadStatusChangeListener) {
                            arrayList.add((DownloadStatusChangeListener) softReference.get());
                        }
                    }
                    if (obj instanceof WeakReference) {
                        WeakReference weakReference = (WeakReference) obj;
                        if (weakReference.get() instanceof DownloadStatusChangeListener) {
                            arrayList.add((DownloadStatusChangeListener) weakReference.get());
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private com.byazt.yon.l st(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new com.byazt.yon.l("clickid", new JSONObject(str).optString("clickid"));
        } catch (JSONException e) {
            sl.g().st(e, "parseLogExtra Error");
            return null;
        }
    }
}
