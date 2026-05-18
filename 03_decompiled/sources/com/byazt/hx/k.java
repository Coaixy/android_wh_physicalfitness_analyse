package com.byazt.hx;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.bgw.dw;
import com.byazt.bgw.mp;
import com.byazt.bgw.z;
import com.byazt.gxl.ax;
import com.byazt.gxl.e;
import com.byazt.gxl.v;
import com.byazt.juy.Downloader;
import com.byazt.stf.f;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.huawei.hms.ads.dynamicloader.b;
import com.igexin.sdk.PushConsts;
import com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 108, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static boolean dm = false;
    public static volatile k ix = null;
    public static boolean mi = false;
    public static boolean re = false;
    public static final String st = "k";
    public com.byazt.gxl.eb ax;
    public com.byazt.gxl.dm e;
    public com.byazt.gxl.lg ek;
    public com.byazt.gxl.mi f;
    public z g;
    public e i;
    public ax iy;
    public mp jf;
    public String k;
    public String l;
    public Future lg;
    public int m;
    public com.byazt.gxl.l p;
    public v q;
    public com.byazt.gxl.k t;
    public DownloadReceiver eb = new DownloadReceiver();
    public boolean v = false;
    public boolean sl = false;

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        synchronized (this.eb) {
            if (mi) {
                return;
            }
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.MEDIA_MOUNTED");
                intentFilter2.addDataScheme("file");
                com.byazt.juy.l.zw().registerReceiver(this.eb, intentFilter);
                com.byazt.juy.l.zw().registerReceiver(this.eb, intentFilter2);
                mi = true;
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
            com.byazt.vej.st.ix(st, "registerDownloadReceiver mIsRegistered:" + mi);
        }
    }

    private void jf() {
        f.st(new f.ix() { // from class: com.byazt.hx.k.3
            @Override // com.byazt.stf.f.ix
            public void st(DownloadInfo downloadInfo, long j, boolean z, int i) {
                RetryJobSchedulerService.st(downloadInfo, j, z, i);
            }
        });
    }

    public static k v() {
        if (ix == null) {
            synchronized (k.class) {
                try {
                    if (ix == null) {
                        ix = new k();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public ax ax() {
        return this.iy;
    }

    public v dm() {
        return this.q;
    }

    public com.byazt.juy.f e() {
        return Downloader.getInstance(com.byazt.juy.l.zw()).getReserveWifiStatusListener();
    }

    public String eb() {
        return this.k;
    }

    public com.byazt.gxl.dm ek() {
        return this.e;
    }

    public mp f() {
        return this.jf;
    }

    public z iy() {
        return this.g;
    }

    public com.byazt.gxl.lg k() {
        return this.ek;
    }

    public com.byazt.gxl.eb l() {
        return this.ax;
    }

    public File lg() {
        return Downloader.getInstance(com.byazt.juy.l.zw()).getGlobalSaveDir();
    }

    public String m() {
        return this.l;
    }

    public boolean mi() {
        return com.byazt.ytr.st.ix().optInt("package_flag_config", 1) == 1;
    }

    public com.byazt.gxl.mi re() {
        return this.f;
    }

    public void sl() {
        if (com.byazt.ytr.st.l().st("enable_app_install_receiver", 1) <= 0) {
            com.byazt.vej.st.ix(st, "disable app install receiver");
            return;
        }
        synchronized (this.eb) {
            try {
                if (dm) {
                    return;
                }
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                    intentFilter.addDataScheme("package");
                    com.byazt.juy.l.zw().registerReceiver(this.eb, intentFilter);
                    dm = true;
                    e eVar = this.i;
                    if (eVar != null) {
                        eVar.st();
                    }
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
                com.byazt.vej.st.ix(st, "tryRegisterTempAppInstallDownloadReceiver mIsAppInstallRegistered:" + mi);
            } finally {
                ix(0);
            }
        }
    }

    public void t() {
        e eVar;
        synchronized (this.eb) {
            try {
                if (mi) {
                    com.byazt.juy.l.zw().unregisterReceiver(this.eb);
                    if (dm && (eVar = this.i) != null) {
                        eVar.ix();
                    }
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
            mi = false;
            dm = false;
        }
        com.byazt.vej.st.ix(st, "registerDownloadReceiver unRegisterDownloadReceiver");
    }

    private void l(Context context) {
        if (context == null || re) {
            return;
        }
        com.byazt.oqj.eb.st(AdBaseConstants.MIME_APK);
        com.byazt.juy.l.st(context);
        com.byazt.juy.l.st(new com.byazt.frg.ix());
        if (this.sl) {
            com.byazt.juy.l.st(new Runnable() { // from class: com.byazt.hx.k.1
                @Override // java.lang.Runnable
                public void run() {
                    k.this.g();
                }
            }, 5L, TimeUnit.SECONDS);
        } else {
            g();
        }
        jf();
        re = true;
    }

    public com.byazt.gxl.k ix() {
        return this.t;
    }

    public void ix(String str) {
        Downloader.getInstance(com.byazt.juy.l.zw()).setDefaultSavePath(str);
    }

    public com.byazt.gxl.l st() {
        return this.p;
    }

    private void ix(int i) {
        this.m = com.byazt.ytr.st.l().st("app_install_keep_receiver_time_s", 60);
        com.byazt.vej.st.ix(st, "tryUnRegisterTempAppInstallDownloadReceiver mAppInstallReceiverKeepTime:" + this.m);
        if (this.m <= 0) {
            return;
        }
        if (i > 0) {
            this.m = i;
        }
        Future future = this.lg;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
        this.lg = com.byazt.juy.l.st(new Runnable() { // from class: com.byazt.hx.k.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.vej.st.ix(k.st, "registerDownloadReceiver tryUnRegisterTempAppInstallDownloadReceiver run inner");
                k.this.t();
                k.this.g();
            }
        }, this.m, TimeUnit.SECONDS);
    }

    public void st(com.byazt.gxl.l lVar) {
        this.p = lVar;
    }

    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.k = str;
    }

    public void st(com.byazt.gxl.mi miVar) {
        this.f = miVar;
    }

    public void st(v vVar) {
        this.q = vVar;
    }

    @Deprecated
    public void st(Context context, String str, com.byazt.gxl.k kVar, com.byazt.gxl.eb ebVar, com.byazt.gxl.lg lgVar) {
        if (kVar != null) {
            this.t = kVar;
        }
        if (ebVar != null) {
            this.ax = ebVar;
        }
        if (lgVar != null) {
            this.ek = lgVar;
        }
        l(context);
    }

    private DownloadInfo ix(Context context, String str) {
        List<DownloadInfo> downloadInfoList = Downloader.getInstance(context).getDownloadInfoList(str);
        if (downloadInfoList == null) {
            return null;
        }
        for (DownloadInfo downloadInfo : downloadInfoList) {
            if (downloadInfo != null && downloadInfo.isSavePathRedirected()) {
                return downloadInfo;
            }
        }
        return null;
    }

    public static boolean st(Context context, int i) {
        return l.st(context, i, true) == 1;
    }

    public void st(Context context, int i, int i2) {
        try {
            switch (i2) {
                case -4:
                case -1:
                    Downloader.getInstance(context).restart(i);
                    break;
                case -3:
                    l.st(context, i, true);
                    break;
                case -2:
                    Downloader.getInstance(context).resume(i);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    Downloader.getInstance(context).pause(i);
                    break;
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public List<DownloadInfo> ix(Context context) {
        return Downloader.getInstance(context).getDownloadingDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
    }

    public static Pair<Intent, Boolean> ix(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 31 && com.byazt.ytr.st.st(i).ix("enable_target_34") > 0) {
            return new Pair<>(new Intent(context, (Class<?>) DownloadHandleNotificationActivity.class), Boolean.TRUE);
        }
        return new Pair<>(new Intent(context, (Class<?>) DownloadHandlerService.class), Boolean.FALSE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:34|(1:36)|37|(2:41|42)|45|(1:113)(1:52)|53|(2:59|(1:61)(19:62|63|(1:65)|66|(3:68|(2:71|69)|72)|73|74|75|(1:77)(1:110)|78|79|(6:84|(1:107)(1:88)|89|(1:93)|(1:(1:105)(1:104))|106)|108|(1:86)|107|89|(2:91|93)|(0)|106))|112|63|(0)|66|(0)|73|74|75|(0)(0)|78|79|(8:81|84|(0)|107|89|(0)|(0)|106)|108|(0)|107|89|(0)|(0)|106) */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017e A[Catch: all -> 0x0199, TryCatch #2 {all -> 0x0199, blocks: (B:75:0x0172, B:77:0x0178, B:78:0x0183, B:110:0x017e), top: B:74:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:6:0x0010, B:10:0x0023, B:13:0x002d, B:15:0x003b, B:16:0x0047, B:18:0x004f, B:19:0x0058, B:22:0x005f, B:24:0x006b, B:27:0x0077, B:29:0x0086, B:30:0x008a, B:32:0x0091, B:34:0x009a, B:37:0x00a5, B:39:0x00b9, B:45:0x00d3, B:48:0x00ec, B:50:0x00f2, B:53:0x0103, B:55:0x0109, B:57:0x010f, B:59:0x0115, B:61:0x011b, B:62:0x012b, B:63:0x0145, B:65:0x014b, B:66:0x0150, B:68:0x015a, B:69:0x015e, B:71:0x0164, B:73:0x016e, B:79:0x0199, B:81:0x019f, B:86:0x01ab, B:88:0x01b7, B:89:0x01c7, B:91:0x0343, B:93:0x034d, B:96:0x0358, B:98:0x035e, B:100:0x0364, B:102:0x036e, B:104:0x0374, B:105:0x0386), top: B:5:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015a A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:6:0x0010, B:10:0x0023, B:13:0x002d, B:15:0x003b, B:16:0x0047, B:18:0x004f, B:19:0x0058, B:22:0x005f, B:24:0x006b, B:27:0x0077, B:29:0x0086, B:30:0x008a, B:32:0x0091, B:34:0x009a, B:37:0x00a5, B:39:0x00b9, B:45:0x00d3, B:48:0x00ec, B:50:0x00f2, B:53:0x0103, B:55:0x0109, B:57:0x010f, B:59:0x0115, B:61:0x011b, B:62:0x012b, B:63:0x0145, B:65:0x014b, B:66:0x0150, B:68:0x015a, B:69:0x015e, B:71:0x0164, B:73:0x016e, B:79:0x0199, B:81:0x019f, B:86:0x01ab, B:88:0x01b7, B:89:0x01c7, B:91:0x0343, B:93:0x034d, B:96:0x0358, B:98:0x035e, B:100:0x0364, B:102:0x036e, B:104:0x0374, B:105:0x0386), top: B:5:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0178 A[Catch: all -> 0x0199, TryCatch #2 {all -> 0x0199, blocks: (B:75:0x0172, B:77:0x0178, B:78:0x0183, B:110:0x017e), top: B:74:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ab A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:6:0x0010, B:10:0x0023, B:13:0x002d, B:15:0x003b, B:16:0x0047, B:18:0x004f, B:19:0x0058, B:22:0x005f, B:24:0x006b, B:27:0x0077, B:29:0x0086, B:30:0x008a, B:32:0x0091, B:34:0x009a, B:37:0x00a5, B:39:0x00b9, B:45:0x00d3, B:48:0x00ec, B:50:0x00f2, B:53:0x0103, B:55:0x0109, B:57:0x010f, B:59:0x0115, B:61:0x011b, B:62:0x012b, B:63:0x0145, B:65:0x014b, B:66:0x0150, B:68:0x015a, B:69:0x015e, B:71:0x0164, B:73:0x016e, B:79:0x0199, B:81:0x019f, B:86:0x01ab, B:88:0x01b7, B:89:0x01c7, B:91:0x0343, B:93:0x034d, B:96:0x0358, B:98:0x035e, B:100:0x0364, B:102:0x036e, B:104:0x0374, B:105:0x0386), top: B:5:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0343 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:6:0x0010, B:10:0x0023, B:13:0x002d, B:15:0x003b, B:16:0x0047, B:18:0x004f, B:19:0x0058, B:22:0x005f, B:24:0x006b, B:27:0x0077, B:29:0x0086, B:30:0x008a, B:32:0x0091, B:34:0x009a, B:37:0x00a5, B:39:0x00b9, B:45:0x00d3, B:48:0x00ec, B:50:0x00f2, B:53:0x0103, B:55:0x0109, B:57:0x010f, B:59:0x0115, B:61:0x011b, B:62:0x012b, B:63:0x0145, B:65:0x014b, B:66:0x0150, B:68:0x015a, B:69:0x015e, B:71:0x0164, B:73:0x016e, B:79:0x0199, B:81:0x019f, B:86:0x01ab, B:88:0x01b7, B:89:0x01c7, B:91:0x0343, B:93:0x034d, B:96:0x0358, B:98:0x035e, B:100:0x0364, B:102:0x036e, B:104:0x0374, B:105:0x0386), top: B:5:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0356  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int st(com.byazt.hx.re r21) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hx.k.st(com.byazt.hx.re):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(DownloadTask downloadTask, int i, boolean z) {
        if (downloadTask == null) {
            return;
        }
        downloadTask.download();
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo != null) {
            downloadInfo.setAntiHijackErrorCode(i);
        }
        if (downloadInfo == null || !z) {
            return;
        }
        downloadInfo.setSavePathRedirected(z);
    }

    private List<com.byazt.yon.l> st(List<com.byazt.yon.l> list) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (list != null && list.size() > 0) {
            for (com.byazt.yon.l lVar : list) {
                if (lVar != null && !TextUtils.isEmpty(lVar.st()) && !TextUtils.isEmpty(lVar.ix())) {
                    if (lVar.st().equals("User-Agent")) {
                        z = true;
                    }
                    arrayList.add(new com.byazt.yon.l(lVar.st(), lVar.ix()));
                }
            }
        }
        if (!z) {
            arrayList.add(new com.byazt.yon.l("User-Agent", com.byazt.kw.st.st));
        }
        return arrayList;
    }

    public String st(String str, String str2) {
        return (TextUtils.isEmpty(str) || !str.endsWith(b.b) || l.l(str2)) ? str2 : AdBaseConstants.MIME_APK;
    }

    private dw st(final com.byazt.gxl.re reVar) {
        if (reVar == null) {
            return null;
        }
        return new dw() { // from class: com.byazt.hx.k.6
            @Override // com.byazt.bgw.dw
            public void st(int i, DownloadInfo downloadInfo, String str, String str2) {
                if (i != 1 && i != 3) {
                    switch (i) {
                        case 8:
                            downloadInfo.getPackageName();
                            break;
                        case 9:
                            com.byazt.juy.l.zw();
                            break;
                    }
                    return;
                }
                downloadInfo.getStatus();
                downloadInfo.getDownloadTime();
            }

            @Override // com.byazt.bgw.dw
            public boolean st(boolean z) {
                return reVar.st(z);
            }

            @Override // com.byazt.bgw.dw
            public String st() {
                return reVar.st();
            }
        };
    }

    public DownloadInfo st(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                DownloadInfo st2 = st(context, str, lg());
                if (st2 == null) {
                    st2 = st(context, str, com.byazt.nt.ix.st(context, Environment.DIRECTORY_DOWNLOADS));
                }
                if (st2 == null) {
                    st2 = st(context, str, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                }
                if (st2 == null) {
                    st2 = st(context, str, com.byazt.nt.ix.st(context));
                }
                return (st2 == null && com.byazt.ytr.st.l().st("get_download_info_by_list")) ? ix(context, str) : st2;
            } catch (Throwable th) {
                com.byazt.vej.st.ix(st, String.format("getAppDownloadInfo error:%s", th.getMessage()));
            }
        }
        return null;
    }

    private DownloadInfo st(Context context, String str, File file) {
        if (context == null || TextUtils.isEmpty(str) || file == null) {
            return null;
        }
        return Downloader.getInstance(context).getDownloadInfo(str, file.getAbsolutePath());
    }

    public List<DownloadInfo> st(Context context) {
        return Downloader.getInstance(context).getUnCompletedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK);
    }

    public void st(com.byazt.gxl.dm dmVar) {
        this.e = dmVar;
    }

    public void st(com.byazt.juy.f fVar) {
        Downloader.getInstance(com.byazt.juy.l.zw()).setReserveWifiStatusListener(fVar);
    }

    public void st(z zVar) {
        this.g = zVar;
    }

    public void st(mp mpVar) {
        this.jf = mpVar;
    }

    public void st(int i) {
        if (com.byazt.ytr.st.l().st("enable_app_install_receiver", 1) <= 0) {
            return;
        }
        sl();
        ix(i);
    }

    public void st(e eVar) {
        this.i = eVar;
    }

    public static PendingIntent st(Context context, Pair<Intent, Boolean> pair, int i) {
        if (((Boolean) pair.second).booleanValue()) {
            return PendingIntent.getActivity(context, i, (Intent) pair.first, 201326592);
        }
        return PendingIntent.getService(context, i, (Intent) pair.first, 201326592);
    }
}
