package com.byazt.yyx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.bgw.IDownloadListener;
import com.byazt.cvx.ax;
import com.byazt.gf.AdDownloadModel;
import com.byazt.hx.DownloadHandlerService;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.lkz.DownloadShortInfo;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.qjk.l;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.suh.OnItemClickListener;
import com.byazt.suh.jf;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hjq.permissions.Permission;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements mi, ax.st {
    public static final String st = "eb";
    public long ax;
    public DownloadInfo dm;
    public DownloadEventConfig e;
    public WeakReference<Context> eb;
    public DownloadModel ek;
    public SoftReference<OnItemClickListener> f;
    public final boolean g;
    public final com.byazt.cvx.ax ix;
    public DownloadController iy;
    public SoftReference<IDownloadButtonClickListener> jf;
    public k k;
    public dm l;
    public l lg;
    public final IDownloadListener m;
    public DownloadShortInfo mi;
    public boolean q;
    public final Map<Integer, Object> re;
    public long sl;
    public String t;
    public boolean v;

    public interface ix {
        void st(long j);
    }

    public interface st {
        void st();
    }

    public eb() {
        com.byazt.cvx.ax axVar = new com.byazt.cvx.ax(Looper.getMainLooper(), this);
        this.ix = axVar;
        this.re = new ConcurrentHashMap();
        this.m = new dm.st(axVar);
        this.ax = -1L;
        this.ek = null;
        this.e = null;
        this.iy = null;
        this.l = new dm(this);
        this.k = new k(axVar);
        this.g = com.byazt.ytr.st.l().st("ttdownloader_callback_twice");
    }

    private void ax() {
        String str = st;
        com.byazt.cvx.v.st(str, "pICD", null);
        if (this.l.k(this.dm)) {
            com.byazt.cvx.v.st(str, "pICD BC", null);
            re(false);
        } else {
            com.byazt.cvx.v.st(str, "pICD IC", null);
            v();
        }
    }

    private void e() {
        l lVar = this.lg;
        if (lVar != null && lVar.getStatus() != AsyncTask.Status.FINISHED) {
            this.lg.cancel(true);
        }
        this.lg = new l();
        if (TextUtils.isEmpty(this.t)) {
            com.byazt.cvx.ix.st(this.lg, this.ek.getDownloadUrl(), this.ek.getPackageName());
        } else {
            com.byazt.cvx.ix.st(this.lg, this.ek.getDownloadUrl(), this.ek.getPackageName(), this.t);
        }
    }

    private boolean ek() {
        if (!com.byazt.ytr.st.l().st("fix_click_start")) {
            DownloadInfo downloadInfo = this.dm;
            if (downloadInfo == null) {
                return true;
            }
            return !(downloadInfo.getStatus() == -3 || Downloader.getInstance(sl.getContext()).canResume(this.dm.getId())) || this.dm.getStatus() == 0;
        }
        DownloadInfo downloadInfo2 = this.dm;
        if (downloadInfo2 == null) {
            return true;
        }
        if ((downloadInfo2.getStatus() == -3 && this.dm.getCurBytes() <= 0) || this.dm.getStatus() == 0 || this.dm.getStatus() == -4) {
            return true;
        }
        return com.byazt.eox.re.st(this.dm.getStatus(), this.dm.getSavePath(), this.dm.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        WeakReference<Context> weakReference = this.eb;
        return (weakReference == null || weakReference.get() == null) ? sl.getContext() : this.eb.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DownloadShortInfo iy() {
        if (this.mi == null) {
            this.mi = new DownloadShortInfo();
        }
        return this.mi;
    }

    @NonNull
    private DownloadEventConfig sl() {
        DownloadEventConfig downloadEventConfig = this.e;
        return downloadEventConfig == null ? new l.st().st() : downloadEventConfig;
    }

    @NonNull
    private DownloadController t() {
        if (this.iy == null) {
            this.iy = new com.byazt.qjk.ix();
        }
        return this.iy;
    }

    private void v() {
        SoftReference<OnItemClickListener> softReference = this.f;
        if (softReference != null && softReference.get() != null) {
            this.f.get().onItemClick(this.ek, sl(), t());
            this.f = null;
        } else {
            sl.ix();
            getContext();
            t();
            sl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dm(boolean z) {
        Iterator<DownloadStatusChangeListener> it = dm.st(this.re).iterator();
        while (it.hasNext()) {
            it.next().onDownloadStart(this.ek, t());
        }
        int st2 = this.l.st(sl.getContext(), this.m);
        String str = st;
        com.byazt.cvx.v.st(str, "beginDown id:" + st2, null);
        if (st2 == 0) {
            DownloadInfo st3 = new DownloadInfo.st(this.ek.getDownloadUrl()).st();
            st3.setStatus(-1);
            st(st3);
            com.byazt.lt.st.st().st(this.ax, new BaseException(2, "start download failed, id=0"));
            com.byazt.uzz.l.st().ix("beginDown");
        } else if (this.dm != null && !com.byazt.ytr.st.l().st("fix_click_start")) {
            this.l.st(this.dm, false);
        } else if (z) {
            this.l.st();
        }
        if (this.l.st(l())) {
            com.byazt.cvx.v.st(str, "beginDown IC id:" + st2, null);
            v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi(final boolean z) {
        this.k.st(new com.byazt.bgu.eb(this.ax, this.ek, sl(), t()));
        this.k.st(0, 0L, 0L, new st() { // from class: com.byazt.yyx.eb.9
            @Override // com.byazt.yyx.eb.st
            public void st() {
                if (eb.this.k.st()) {
                    return;
                }
                eb.this.dm(z);
            }
        });
    }

    public boolean eb() {
        return sl.lg().optInt("quick_app_enable_switch", 0) == 0 && this.ek.getQuickAppModel() != null && !TextUtils.isEmpty(this.ek.getQuickAppModel().st()) && com.byazt.yyx.l.st(this.dm) && com.byazt.cvx.t.st(getContext(), new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(this.ek.getQuickAppModel().st())));
    }

    @Override // com.byazt.yyx.mi
    public long k() {
        return this.sl;
    }

    public boolean l() {
        DownloadInfo downloadInfo = this.dm;
        return (downloadInfo == null || downloadInfo.getStatus() == 0) ? false : true;
    }

    public boolean lg() {
        SoftReference<IDownloadButtonClickListener> softReference = this.jf;
        if (softReference == null) {
            return false;
        }
        return lg.st(this.ek, softReference.get());
    }

    public void re() {
        this.ix.post(new Runnable() { // from class: com.byazt.yyx.eb.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator<DownloadStatusChangeListener> it = dm.st((Map<Integer, Object>) eb.this.re).iterator();
                while (it.hasNext()) {
                    it.next().onInstalled(eb.this.iy());
                }
            }
        });
    }

    private boolean l(int i) {
        if (!eb()) {
            return false;
        }
        String st2 = this.ek.getQuickAppModel().st();
        int i2 = i != 1 ? i != 2 ? -1 : 4 : 5;
        DownloadModel downloadModel = this.ek;
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        boolean l2 = com.byazt.cvx.lg.l(sl.getContext(), st2);
        if (l2) {
            com.byazt.lt.st.st().st(this.ax, i);
            Message obtain = Message.obtain();
            obtain.what = i2;
            obtain.obj = Long.valueOf(this.ek.getId());
            com.byazt.yyx.l.st().st(this, i2, this.ek);
        } else {
            com.byazt.lt.st.st().st(this.ax, false, 0);
        }
        return l2;
    }

    private void re(final boolean z) {
        DownloadModel downloadModel;
        DownloadController downloadController;
        DownloadController downloadController2;
        String str = st;
        com.byazt.cvx.v.st(str, "pBCD", null);
        if (ek()) {
            com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(this.ax);
            if (this.q) {
                if (lg()) {
                    if (k(false) && (downloadController2 = eb.k) != null && downloadController2.isAutoDownloadOnCardShow()) {
                        st(z, true);
                        return;
                    }
                    return;
                }
                st(z, true);
                return;
            }
            if (this.ek.isAd() && (downloadController = eb.k) != null && downloadController.enableShowComplianceDialog() && eb.ix != null && com.byazt.yrd.ix.st().st(eb.ix) && com.byazt.yrd.ix.st().st(eb)) {
                return;
            }
            st(z, true);
            return;
        }
        com.byazt.cvx.v.st(str, "pBCD continue download, status:" + this.dm.getStatus(), null);
        DownloadInfo downloadInfo = this.dm;
        if (downloadInfo != null && (downloadModel = this.ek) != null) {
            downloadInfo.setOnlyWifi(downloadModel.isNeedWifi());
        }
        final int status = this.dm.getStatus();
        final int id = this.dm.getId();
        final com.byazt.js.ix st2 = com.byazt.bgu.re.st().st(this.dm);
        if (status != -2 && status != -1) {
            if (ek.st(status)) {
                if (this.ek.enablePause()) {
                    this.k.st(true);
                    com.byazt.gnh.dm.st().ix(com.byazt.bgu.re.st().k(this.ax));
                    if (com.byazt.cvx.eb.st((com.byazt.js.st) st2).st("cancel_pause_optimise_switch", 0) == 1) {
                        com.byazt.dmy.k.st().st(st2, status, new com.byazt.dmy.dm() { // from class: com.byazt.yyx.eb.6
                            @Override // com.byazt.dmy.dm
                            public void st(com.byazt.js.ix ixVar) {
                                if (eb.this.dm == null && com.byazt.ytr.st.l().st("fix_handle_pause")) {
                                    eb.this.dm = Downloader.getInstance(sl.getContext()).getDownloadInfo(id);
                                }
                                eb.this.l.st(eb.this.dm, z);
                                if (eb.this.dm != null && com.byazt.eox.re.ix(sl.getContext()) && eb.this.dm.isPauseReserveOnWifi()) {
                                    eb.this.dm.stopPauseReserveOnWifi();
                                    com.byazt.lt.st.st().st("cancel_pause_reserve_wifi_cancel_on_wifi", st2);
                                } else {
                                    v.st().st(eb.this.ek, eb.this.dm);
                                    ixVar.v(System.currentTimeMillis());
                                    eb ebVar = eb.this;
                                    ebVar.st(id, status, ebVar.dm);
                                }
                            }
                        }, new com.byazt.vr.l() { // from class: com.byazt.yyx.eb.5
                            @Override // com.byazt.vr.l
                            public void delete() {
                                eb.this.st(true);
                            }
                        });
                        return;
                    } else {
                        com.byazt.dmy.v.st().st(st2, status, new com.byazt.dmy.dm() { // from class: com.byazt.yyx.eb.7
                            @Override // com.byazt.dmy.dm
                            public void st(com.byazt.js.ix ixVar) {
                                if (eb.this.dm == null && com.byazt.ytr.st.l().st("fix_handle_pause")) {
                                    eb.this.dm = Downloader.getInstance(sl.getContext()).getDownloadInfo(id);
                                }
                                eb.this.l.st(eb.this.dm, z);
                                if (eb.this.dm != null && com.byazt.eox.re.ix(sl.getContext()) && eb.this.dm.isPauseReserveOnWifi()) {
                                    eb.this.dm.stopPauseReserveOnWifi();
                                    com.byazt.lt.st.st().ix("pause_reserve_wifi_cancel_on_wifi", st2);
                                } else {
                                    v.st().st(eb.this.ek, eb.this.dm);
                                    ixVar.v(System.currentTimeMillis());
                                    eb ebVar = eb.this;
                                    ebVar.st(id, status, ebVar.dm);
                                }
                            }
                        });
                        return;
                    }
                }
                return;
            }
            this.l.st(this.dm, z);
            st(id, status, this.dm);
            return;
        }
        this.l.st(this.dm, z);
        if (st2 != null) {
            st2.dm(System.currentTimeMillis());
            st2.lg(this.dm.getCurBytes());
        }
        this.dm.setDownloadFromReserveWifi(false);
        this.k.st(new com.byazt.bgu.eb(this.ax, this.ek, sl(), t()));
        this.k.st(id, this.dm.getCurBytes(), this.dm.getTotalBytes(), new st() { // from class: com.byazt.yyx.eb.3
            @Override // com.byazt.yyx.eb.st
            public void st() {
                if (eb.this.k.st()) {
                    return;
                }
                eb ebVar = eb.this;
                ebVar.st(id, status, ebVar.dm);
            }
        });
        if (status == -2 && com.byazt.cvx.eb.st((com.byazt.js.st) st2).st("show_pause_continue_toast", 0) == 1) {
            com.byazt.mk.dm.st().ix().postDelayed(new Runnable() { // from class: com.byazt.yyx.eb.4
                @Override // java.lang.Runnable
                public void run() {
                    sl.l().st(13, sl.getContext(), eb.this.ek, "已恢复下载", null, 0);
                }
            }, 500L);
        }
    }

    public boolean k(boolean z) {
        SoftReference<IDownloadButtonClickListener> softReference = this.jf;
        if (softReference != null && softReference.get() != null) {
            try {
                if (!z) {
                    this.jf.get().handleComplianceDialog(true);
                } else {
                    this.jf.get().handleMarketFailedComplianceDialog();
                }
                this.jf = null;
                return true;
            } catch (Exception unused) {
                com.byazt.uzz.l.st().ix("mDownloadButtonClickListener has recycled");
                return false;
            }
        }
        com.byazt.uzz.l.st().ix("mDownloadButtonClickListener has recycled");
        return false;
    }

    public void mi() {
        if (this.re.size() == 0) {
            return;
        }
        Iterator<DownloadStatusChangeListener> it = dm.st(this.re).iterator();
        while (it.hasNext()) {
            it.next().onIdle();
        }
        DownloadInfo downloadInfo = this.dm;
        if (downloadInfo != null) {
            downloadInfo.setStatus(-4);
        }
    }

    @Override // com.byazt.yyx.mi
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public eb ix(Context context) {
        if (context != null) {
            this.eb = new WeakReference<>(context);
        }
        sl.ix(context);
        return this;
    }

    private void eb(boolean z) {
        if (com.byazt.cvx.eb.ix(this.ek).ix("notification_opt_2") == 1 && this.dm != null) {
            com.byazt.nmb.ix.st().re(this.dm.getId());
        }
        re(z);
    }

    @Override // com.byazt.yyx.mi
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public eb ix(int i, DownloadStatusChangeListener downloadStatusChangeListener) {
        if (downloadStatusChangeListener != null) {
            if (sl.lg().optInt("back_use_softref_listener") == 1) {
                this.re.put(Integer.valueOf(i), downloadStatusChangeListener);
            } else if (sl.lg().optInt("use_weakref_listener") == 1) {
                this.re.put(Integer.valueOf(i), new WeakReference(downloadStatusChangeListener));
            } else {
                this.re.put(Integer.valueOf(i), new SoftReference(downloadStatusChangeListener));
            }
        }
        return this;
    }

    @Override // com.byazt.yyx.mi
    public boolean ix() {
        return this.v;
    }

    @Override // com.byazt.yyx.mi
    public void ix(final int i) {
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("error actionType");
        }
        this.l.st(this.ax);
        if (!com.byazt.bgu.re.st().eb(this.ax).c()) {
            com.byazt.uzz.l.st().st("handleDownload ModelBox !isStrictValid");
        }
        if (this.l.st(i, this.ek)) {
            com.byazt.yrd.re.st().st(this.l.st, new com.byazt.yrd.dm() { // from class: com.byazt.yyx.eb.1
                @Override // com.byazt.yrd.dm
                public void st(String str) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("download_miui_new_market", 1);
                        jSONObject.putOpt("download_miui_market_deeplink", str);
                        if (com.byazt.cvx.dm.st(eb.this.getContext(), eb.this.l.st, str, jSONObject, true, i)) {
                            jSONObject.putOpt("download_miui_jump_market_success", 1);
                            com.byazt.yrd.re.st().st(0, eb.this.l.st, jSONObject);
                            return;
                        }
                        jSONObject.putOpt("download_miui_jump_market_success", 0);
                        com.byazt.yrd.re.st().st(1, eb.this.l.st, jSONObject);
                        int i2 = i;
                        if (i2 == 1) {
                            com.byazt.vej.st.st(eb.st, "miui new rollback fail: handleDownload id:" + eb.this.ax + ",tryPerformButtonClick:", null);
                            eb.this.l(true);
                            return;
                        }
                        if (i2 != 2) {
                            return;
                        }
                        com.byazt.vej.st.st(eb.st, "miui new rollback fail: handleDownload id:" + eb.this.ax + ",tryPerformButtonClick:", null);
                        eb.this.ix(true);
                    } catch (Exception e) {
                        com.byazt.uzz.l.st().st(e, "generate miui new market param error");
                    }
                }

                @Override // com.byazt.yrd.dm
                public void st() {
                    int i2 = i;
                    if (i2 == 1) {
                        com.byazt.vej.st.st(eb.st, "miui new get miui deeplink fail: handleDownload id:" + eb.this.ax + ",tryPerformButtonClick:", null);
                        eb.this.l(true);
                        return;
                    }
                    if (i2 != 2) {
                        return;
                    }
                    com.byazt.vej.st.st(eb.st, "miui new get miui deeplink fail: handleDownload id:" + eb.this.ax + ",tryPerformButtonClick:", null);
                    eb.this.ix(true);
                }
            });
            return;
        }
        if (this.l.st(getContext(), i, this.q)) {
            return;
        }
        boolean l2 = l(i);
        if (i == 1) {
            if (l2) {
                return;
            }
            com.byazt.cvx.v.st(st, "handleDownload id:" + this.ax + ",pIC:", null);
            l(true);
            return;
        }
        if (i == 2 && !l2) {
            com.byazt.cvx.v.st(st, "handleDownload id:" + this.ax + ",pBC:", null);
            ix(true);
        }
    }

    @Override // com.byazt.yyx.mi
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public eb ix(DownloadModel downloadModel) {
        if (downloadModel != null) {
            if (downloadModel.isAd()) {
                if (downloadModel.getId() <= 0 || TextUtils.isEmpty(downloadModel.getLogExtra())) {
                    com.byazt.uzz.l.st().st("setDownloadModel ad error");
                }
            } else if (downloadModel.getId() == 0 && (downloadModel instanceof AdDownloadModel)) {
                com.byazt.uzz.l.st().st(false, "setDownloadModel id=0");
                if (com.byazt.ytr.st.l().st("fix_model_id")) {
                    ((AdDownloadModel) downloadModel).setId(downloadModel.getDownloadUrl().hashCode());
                }
            }
            com.byazt.bgu.re.st().st(downloadModel);
            this.ax = downloadModel.getId();
            this.ek = downloadModel;
            if (lg.st(downloadModel)) {
                ((AdDownloadModel) downloadModel).setExtraValue(3L);
                com.byazt.js.ix k = com.byazt.bgu.re.st().k(this.ax);
                if (k != null && k.sl() != 3) {
                    k.eb(3L);
                    com.byazt.bgu.lg.st().st(k);
                }
            }
        }
        return this;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 2323})
    public class l extends com.byazt.yo.ix<String, Void, DownloadInfo> {
        private l() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public DownloadInfo doInBackground(String... strArr) {
            DownloadInfo downloadInfo = null;
            if (strArr == null) {
                return null;
            }
            if (strArr.length > 0 && TextUtils.isEmpty(strArr[0])) {
                return null;
            }
            String str = (strArr.length < 3 || TextUtils.isEmpty(strArr[2])) ? "" : strArr[2];
            String str2 = strArr[0];
            if (eb.this.ek != null && !TextUtils.isEmpty(eb.this.ek.getFilePath())) {
                downloadInfo = !TextUtils.isEmpty(str) ? Downloader.getInstance(sl.getContext()).getDownloadInfo(Downloader.getInstance(sl.getContext()).getDownloadId(str, eb.this.ek.getFilePath())) : Downloader.getInstance(sl.getContext()).getDownloadInfo(str2, eb.this.ek.getFilePath());
            }
            return downloadInfo == null ? !TextUtils.isEmpty(str) ? com.byazt.hx.k.v().st(sl.getContext(), str) : com.byazt.hx.k.v().st(sl.getContext(), str2) : downloadInfo;
        }

        @Override // android.os.AsyncTask
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(DownloadInfo downloadInfo) {
            super.onPostExecute(downloadInfo);
            if (isCancelled() || eb.this.ek == null) {
                return;
            }
            try {
                com.byazt.bgu.l st = com.byazt.cvx.t.st(eb.this.ek.getPackageName(), eb.this.ek.getVersionCode(), eb.this.ek.getVersionName());
                com.byazt.bgu.dm.st().st(eb.this.ek.getVersionCode(), st.ix(), com.byazt.bgu.re.st().st(downloadInfo));
                boolean st2 = st.st();
                if (downloadInfo == null || downloadInfo.getId() == 0 || (!st2 && Downloader.getInstance(sl.getContext()).isDownloadSuccessAndFileNotExist(downloadInfo))) {
                    if (downloadInfo != null && Downloader.getInstance(sl.getContext()).isDownloadSuccessAndFileNotExist(downloadInfo)) {
                        com.byazt.nmb.ix.st().re(downloadInfo.getId());
                        eb.this.dm = null;
                    }
                    if (eb.this.dm != null) {
                        Downloader.getInstance(sl.getContext()).removeTaskMainListener(eb.this.dm.getId());
                        if (eb.this.g) {
                            Downloader.getInstance(eb.this.getContext()).setMainThreadListener(eb.this.dm.getId(), eb.this.m, false);
                        } else {
                            Downloader.getInstance(eb.this.getContext()).setMainThreadListener(eb.this.dm.getId(), eb.this.m);
                        }
                    }
                    if (!st2) {
                        Iterator<DownloadStatusChangeListener> it = dm.st((Map<Integer, Object>) eb.this.re).iterator();
                        while (it.hasNext()) {
                            it.next().onIdle();
                        }
                        eb.this.dm = null;
                    } else {
                        eb ebVar = eb.this;
                        ebVar.dm = new DownloadInfo.st(ebVar.ek.getDownloadUrl()).st();
                        eb.this.dm.setStatus(-3);
                        eb.this.l.st(eb.this.dm, eb.this.iy(), dm.st((Map<Integer, Object>) eb.this.re), st2);
                    }
                    eb.this.l.l(eb.this.dm);
                }
                Downloader.getInstance(sl.getContext()).removeTaskMainListener(downloadInfo.getId());
                if (eb.this.dm == null || eb.this.dm.getStatus() != -4) {
                    eb.this.dm = downloadInfo;
                    if (eb.this.g) {
                        Downloader.getInstance(sl.getContext()).setMainThreadListener(eb.this.dm.getId(), eb.this.m, false);
                    } else {
                        Downloader.getInstance(sl.getContext()).setMainThreadListener(eb.this.dm.getId(), eb.this.m);
                    }
                } else {
                    eb.this.dm = null;
                }
                eb.this.l.st(eb.this.dm, eb.this.iy(), dm.st((Map<Integer, Object>) eb.this.re), st2);
                eb.this.l.l(eb.this.dm);
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
    }

    public void l(boolean z) {
        if (z) {
            com.byazt.lt.st.st().st(this.ax, 1);
        }
        ax();
    }

    @Override // com.byazt.yyx.mi
    public void dm() {
        com.byazt.bgu.re.st().re(this.ax);
    }

    public void ix(boolean z) {
        eb(z);
    }

    @Override // com.byazt.yyx.mi
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public eb ix(DownloadController downloadController) {
        JSONObject extra;
        this.iy = downloadController;
        if (com.byazt.cvx.eb.ix(this.ek).ix("force_auto_open") == 1) {
            t().setLinkMode(1);
        }
        if (com.byazt.ytr.st.l().st("fix_show_dialog") && (extra = this.ek.getExtra()) != null && extra.optInt("subprocess") > 0) {
            t().setEnableNewActivity(false);
        }
        com.byazt.bgu.re.st().st(this.ax, t());
        return this;
    }

    @Override // com.byazt.yyx.mi
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public eb ix(DownloadEventConfig downloadEventConfig) {
        this.e = downloadEventConfig;
        this.q = sl().getDownloadScene() == 0;
        com.byazt.bgu.re.st().st(this.ax, sl());
        return this;
    }

    @Override // com.byazt.yyx.mi
    public mi st(OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            this.f = null;
        } else {
            this.f = new SoftReference<>(onItemClickListener);
        }
        return this;
    }

    @Override // com.byazt.yyx.mi
    public void st() {
        this.v = true;
        com.byazt.bgu.re.st().st(this.ax, sl());
        com.byazt.bgu.re.st().st(this.ax, t());
        this.l.st(this.ax);
        e();
        if (sl.lg().optInt("enable_empty_listener", 1) == 1 && this.re.get(Integer.MIN_VALUE) == null) {
            ix(Integer.MIN_VALUE, new com.byazt.suh.st());
        }
    }

    @Override // com.byazt.yyx.mi
    public boolean st(int i) {
        if (i == 0) {
            this.re.clear();
        } else {
            this.re.remove(Integer.valueOf(i));
        }
        if (this.re.isEmpty()) {
            this.v = false;
            this.sl = System.currentTimeMillis();
            if (this.dm != null) {
                Downloader.getInstance(sl.getContext()).removeTaskMainListener(this.dm.getId());
            }
            l lVar = this.lg;
            if (lVar != null && lVar.getStatus() != AsyncTask.Status.FINISHED) {
                this.lg.cancel(true);
            }
            this.l.st(this.dm);
            String str = st;
            StringBuilder sb = new StringBuilder("onUnbind removeCallbacksAndMessages, downloadUrl:");
            DownloadInfo downloadInfo = this.dm;
            sb.append(downloadInfo == null ? "" : downloadInfo.getUrl());
            com.byazt.cvx.v.st(str, sb.toString(), null);
            this.ix.removeCallbacksAndMessages(null);
            this.mi = null;
            this.dm = null;
            return true;
        }
        if (this.re.size() == 1 && this.re.containsKey(Integer.MIN_VALUE)) {
            this.l.ix(this.dm);
        }
        return false;
    }

    @Override // com.byazt.yyx.mi
    public void st(boolean z) {
        if (this.dm != null) {
            if (z) {
                com.byazt.gxl.eb l2 = com.byazt.hx.k.v().l();
                if (l2 != null) {
                    l2.st(this.dm);
                }
                Downloader.getInstance(com.byazt.juy.l.zw()).cancel(this.dm.getId(), true);
                return;
            }
            Intent intent = new Intent(sl.getContext(), (Class<?>) DownloadHandlerService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_DELETE");
            intent.putExtra("extra_click_download_ids", this.dm.getId());
            sl.getContext().startService(intent);
        }
    }

    @Override // com.byazt.yyx.mi
    public mi st(long j) {
        if (j != 0) {
            DownloadModel st2 = com.byazt.bgu.re.st().st(j);
            if (st2 != null) {
                this.ek = st2;
                this.ax = j;
                this.l.st(j);
            }
        } else {
            com.byazt.uzz.l.st().st(false, "setModelId");
        }
        return this;
    }

    @Override // com.byazt.cvx.ax.st
    public void st(Message message) {
        if (message != null && this.v && message.what == 3) {
            this.dm = (DownloadInfo) message.obj;
            this.l.st(message, iy(), this.re);
        }
    }

    public void st(boolean z, final boolean z2) {
        if (z) {
            com.byazt.lt.st.st().st(this.ax, 2);
        }
        if (!com.byazt.cvx.t.st()) {
            if (!com.byazt.cvx.m.ix("android.permission.WRITE_EXTERNAL_STORAGE") && !t().enableNewActivity()) {
                this.ek.setFilePath(this.l.ix());
            }
        } else if (!com.byazt.cvx.m.ix(Permission.READ_MEDIA_IMAGES) && !com.byazt.cvx.m.ix(Permission.READ_MEDIA_AUDIO) && !com.byazt.cvx.m.ix(Permission.READ_MEDIA_VIDEO) && !t().enableNewActivity()) {
            this.ek.setFilePath(this.l.ix());
        }
        if (com.byazt.cvx.eb.l(this.ek) == 0) {
            com.byazt.cvx.v.st(st, "pBCD not start", null);
            this.l.st(new jf() { // from class: com.byazt.yyx.eb.8
                @Override // com.byazt.suh.jf
                public void st() {
                    com.byazt.cvx.v.st(eb.st, "pBCD start download", null);
                    eb.this.mi(z2);
                }

                @Override // com.byazt.suh.jf
                public void st(String str) {
                    com.byazt.cvx.v.st(eb.st, "pBCD onDenied", null);
                }
            });
        } else {
            mi(z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, int i2, @NonNull DownloadInfo downloadInfo) {
        if (com.byazt.ytr.st.l().st("fix_click_start")) {
            if (i2 != -3 && !com.byazt.juy.k.st().eb(i)) {
                st(false, false);
                return;
            } else {
                com.byazt.hx.k.v().st(sl.getContext(), i, i2);
                return;
            }
        }
        com.byazt.hx.k.v().st(sl.getContext(), i, i2);
    }

    private void st(DownloadInfo downloadInfo) {
        Message obtain = Message.obtain();
        obtain.what = 3;
        obtain.obj = downloadInfo;
        this.ix.sendMessage(obtain);
    }

    @Override // com.byazt.yyx.mi
    public mi st(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.t = str;
        }
        return this;
    }

    @Override // com.byazt.yyx.mi
    public mi st(IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (iDownloadButtonClickListener == null) {
            this.jf = null;
        } else {
            this.jf = new SoftReference<>(iDownloadButtonClickListener);
        }
        return this;
    }
}
