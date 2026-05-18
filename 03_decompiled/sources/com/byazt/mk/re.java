package com.byazt.mk;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.bgw.wy;
import com.byazt.hd.ax;
import com.byazt.hx.DownloadHandlerService;
import com.byazt.juy.Downloader;
import com.byazt.juy.DownloaderBuilder;
import com.byazt.suh.f;
import com.byazt.suh.i;
import com.byazt.suh.t;
import com.byazt.suh.v;
import com.byazt.yah.st;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.sl;

@com.byazt.od.st(st = {0, 1, 58, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements com.byazt.lsb.st {
    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull com.byazt.suh.lg lgVar) {
        sl.st(lgVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull com.byazt.suh.mi miVar) {
        sl.st(miVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull t tVar) {
        sl.st(tVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull com.byazt.suh.dm dmVar) {
        sl.st(dmVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull v vVar) {
        sl.st(vVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull com.byazt.lkz.st stVar) {
        sl.st(stVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(String str) {
        sl.st(str);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(com.byazt.gxl.l lVar) {
        sl.st(lVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(@NonNull final com.byazt.suh.ix ixVar) {
        sl.st(ixVar);
        com.byazt.yah.st.st().st(new st.l() { // from class: com.byazt.mk.re.1
        });
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(DownloaderBuilder downloaderBuilder) {
        if (downloaderBuilder.getNotificationClickCallback() == null) {
            downloaderBuilder.notificationClickCallback(new wy() { // from class: com.byazt.mk.re.2
                private boolean k(DownloadInfo downloadInfo) {
                    i q = sl.q();
                    if (q == null) {
                        return false;
                    }
                    com.byazt.js.ix st = com.byazt.bgu.re.st().st(downloadInfo);
                    String st2 = (st == null || !st.l()) ? com.byazt.yyx.lg.st(downloadInfo) : com.byazt.ytr.st.st(downloadInfo.getId()).st("ad_notification_jump_url", (String) null);
                    if (TextUtils.isEmpty(st2)) {
                        return false;
                    }
                    return q.st(sl.getContext(), st2);
                }

                @Override // com.byazt.bgw.wy
                public boolean ix(DownloadInfo downloadInfo) {
                    return false;
                }

                @Override // com.byazt.bgw.wy
                public boolean l(DownloadInfo downloadInfo) {
                    if (downloadInfo == null) {
                        return false;
                    }
                    com.byazt.js.ix st = com.byazt.bgu.re.st().st(downloadInfo);
                    if (st != null) {
                        com.byazt.ht.st.st(st);
                    } else {
                        com.byazt.cvx.lg.ix(sl.getContext(), downloadInfo.getPackageName());
                    }
                    com.byazt.nmb.ix.st().re(downloadInfo.getId());
                    return true;
                }

                @Override // com.byazt.bgw.wy
                public boolean st(DownloadInfo downloadInfo) {
                    com.byazt.ytr.st st = com.byazt.ytr.st.st(downloadInfo.getId());
                    if (st.ix("notification_opt_2") != 1) {
                        boolean k = k(downloadInfo);
                        if (st.st("disable_delete_dialog", 0) == 1) {
                            return true;
                        }
                        return k;
                    }
                    if (downloadInfo.getStatus() == -2) {
                        DownloadHandlerService.st(sl.getContext(), downloadInfo, com.byazt.hx.k.v().l(), Downloader.getInstance(sl.getContext()).getDownloadNotificationEventListener(downloadInfo.getId()));
                    }
                    return true;
                }
            });
        }
        downloaderBuilder.addDownloadCompleteHandler(new com.byazt.gnh.l());
        Downloader.initOrCover(downloaderBuilder, true);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(com.byazt.gxl.mi miVar) {
        com.byazt.hx.k.v().st(miVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(f fVar) {
        sl.st(fVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public com.byazt.lsb.st st(com.byazt.suh.m mVar) {
        sl.st(mVar);
        return this;
    }

    @Override // com.byazt.lsb.st
    public void st() {
        if (!sl.x()) {
            com.byazt.uzz.l.st().st("ttdownloader init error");
        }
        sl.st(com.byazt.uzz.l.st());
        try {
            com.byazt.hx.k.v().ix(sl.p());
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.hx.k.v().st(st.st());
        eb.st().ix(new Runnable() { // from class: com.byazt.mk.re.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ho.eb.st("");
                if (com.byazt.ho.eb.ek()) {
                    com.byazt.juy.l.st(true);
                }
                if (com.byazt.ytr.st.l().st("disable_security_init", 1) == 1) {
                    com.byazt.ho.re.st(sl.getContext());
                }
            }
        });
    }
}
