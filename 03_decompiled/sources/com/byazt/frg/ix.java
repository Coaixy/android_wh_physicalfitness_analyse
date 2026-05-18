package com.byazt.frg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import com.byazt.hx.k;
import com.byazt.juy.Downloader;
import com.byazt.juy.l;
import com.byazt.juy.sl;
import com.byazt.yon.DownloadInfo;
import com.igexin.sdk.PushConsts;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 948, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements sl {
    public BroadcastReceiver ix;
    public List<Integer> st;

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(List<DownloadInfo> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k.v();
        Context zw = l.zw();
        if (zw == null) {
            return;
        }
        boolean ix = re.ix(zw);
        Iterator<DownloadInfo> it = list.iterator();
        while (it.hasNext()) {
            st(zw, it.next(), ix, i);
        }
        List<Integer> list2 = this.st;
        if (list2 == null || list2.isEmpty() || this.ix != null) {
            return;
        }
        this.ix = new BroadcastReceiver() { // from class: com.byazt.frg.ix.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                final Context applicationContext = context.getApplicationContext();
                if (re.ix(applicationContext)) {
                    com.byazt.vej.st.ix("LaunchResume", "onReceive : wifi connected !!!");
                    l.sl().execute(new Runnable() { // from class: com.byazt.frg.ix.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (ix.this.st != null && !ix.this.st.isEmpty()) {
                                    int size = ix.this.st.size();
                                    Integer[] numArr = new Integer[size];
                                    ix.this.st.toArray(numArr);
                                    ix.this.st.clear();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        DownloadInfo downloadInfo = Downloader.getInstance(applicationContext).getDownloadInfo(numArr[i2].intValue());
                                        if (downloadInfo != null) {
                                            if (downloadInfo.getRealStatus() != -5) {
                                                if (downloadInfo.getRealStatus() == -2 && downloadInfo.isPauseReserveOnWifi()) {
                                                }
                                            }
                                            ix.this.st(applicationContext, downloadInfo, true, 2);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                ax.st(e);
                            }
                        }
                    });
                    try {
                        applicationContext.unregisterReceiver(ix.this.ix);
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                    ix.this.ix = null;
                }
            }
        };
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE);
            zw.registerReceiver(this.ix, intentFilter);
        } catch (Throwable th) {
            ax.st(th);
            this.ix = null;
        }
    }

    @Override // com.byazt.juy.sl
    public List<String> st() {
        return com.byazt.hx.l.l();
    }

    @Override // com.byazt.juy.sl
    public void st(final List<DownloadInfo> list, final int i) {
        if (re.k()) {
            l.sl().execute(new Runnable() { // from class: com.byazt.frg.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ix.this.ix(list, i);
                    } catch (Exception e) {
                        ax.st(e);
                    }
                }
            });
        } else {
            ix(list, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(android.content.Context r20, com.byazt.yon.DownloadInfo r21, boolean r22, int r23) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.frg.ix.st(android.content.Context, com.byazt.yon.DownloadInfo, boolean, int):void");
    }

    private void st(DownloadInfo downloadInfo, Context context) {
        com.byazt.ytr.st st = com.byazt.ytr.st.st(downloadInfo.getId());
        int st2 = st.st("paused_resume_max_count", 0);
        double st3 = st.st("paused_resume_max_hours", 72.0d);
        int pausedResumeCount = downloadInfo.getPausedResumeCount();
        if (pausedResumeCount >= st2 || System.currentTimeMillis() - downloadInfo.getLastDownloadTime() >= st3 * 3600000.0d) {
            return;
        }
        com.byazt.nmb.st eb = com.byazt.nmb.ix.st().eb(downloadInfo.getId());
        if (eb == null) {
            eb = new com.byazt.jl.st(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
            com.byazt.nmb.ix.st().st(eb);
        } else {
            eb.st(downloadInfo);
        }
        eb.ix(downloadInfo.getTotalBytes());
        eb.st(downloadInfo.getCurBytes());
        eb.st(downloadInfo.getStatus(), null, false, false);
        downloadInfo.setPausedResumeCount(pausedResumeCount + 1);
        downloadInfo.updateSpData();
    }

    private boolean st(DownloadInfo downloadInfo) {
        if (com.byazt.ytr.st.st(downloadInfo.getId()).ix("uninstall_can_not_resume_for_force_task", false)) {
            return re.st(downloadInfo, false, downloadInfo.getMd5());
        }
        return downloadInfo.isDownloaded();
    }
}
