package com.byazt.mk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.byazt.juy.Downloader;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.qjk.DownloadStatusChangeListener;
import com.byazt.suh.IDownloadButtonClickListener;
import com.byazt.suh.OnItemClickListener;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.ax;
import com.byazt.yyx.sl;

@com.byazt.od.st(st = {0, 1, 58, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static volatile m st;
    public com.byazt.etv.ix eb;
    public final com.byazt.lsb.st ix;
    public final com.byazt.etv.st k;
    public final dm l;
    public long re;

    /* JADX INFO: Access modifiers changed from: private */
    public dm dm() {
        return this.l;
    }

    public com.byazt.etv.ix eb() {
        if (this.eb == null) {
            this.eb = ix.st();
        }
        return this.eb;
    }

    public com.byazt.etv.st k() {
        return this.k;
    }

    public void l() {
        this.re = System.currentTimeMillis();
    }

    public void mi() {
        eb.st().re();
    }

    public String re() {
        return sl.ax();
    }

    private m(Context context) {
        this.l = dm.st();
        this.ix = new re();
        this.re = System.currentTimeMillis();
        ix(context);
        this.k = st.st();
    }

    private void ix(Context context) {
        sl.st(context);
        Downloader.getInstance(sl.getContext());
        com.byazt.bgu.re.st().ix();
        com.byazt.hx.k.v().st(sl.getContext(), "misc_config", new com.byazt.gnh.mi(), new com.byazt.gnh.re(context), new l());
        com.byazt.gnh.k kVar = new com.byazt.gnh.k();
        com.byazt.hx.k.v().st(kVar);
        Downloader.getInstance(context).registerDownloadCacheSyncListener(kVar);
        com.byazt.hx.k.v().st(new ax());
        com.byazt.juy.l.st(new com.byazt.gnh.eb());
        com.byazt.hx.k.v().st(com.byazt.acd.l.st());
    }

    public static m st(final Context context) {
        if (st == null) {
            synchronized (m.class) {
                try {
                    if (st == null) {
                        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.1
                            @Override // java.lang.Runnable
                            public void run() {
                                m unused = m.st = new m(context);
                            }
                        });
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.lsb.st st() {
        return this.ix;
    }

    public com.byazt.lsb.st st(String str) {
        com.byazt.suh.re ix = mi.st().ix();
        if (ix != null && ix.st(str)) {
            return ix.ix(str);
        }
        return this.ix;
    }

    public long ix() {
        return this.re;
    }

    public DownloadInfo ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.byazt.hx.k.v().st(sl.getContext(), str);
    }

    @MainThread
    public void st(final Context context, final int i, final DownloadStatusChangeListener downloadStatusChangeListener, final DownloadModel downloadModel) {
        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.4
            @Override // java.lang.Runnable
            public void run() {
                m.this.dm().st(context, i, downloadStatusChangeListener, downloadModel);
            }
        });
    }

    @MainThread
    public void st(final String str, final long j, final int i, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final OnItemClickListener onItemClickListener, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.5
            @Override // java.lang.Runnable
            public void run() {
                m.this.dm().st(str, j, i, downloadEventConfig, downloadController, onItemClickListener, iDownloadButtonClickListener);
            }
        });
    }

    @MainThread
    public void st(final String str, final long j, final int i, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController) {
        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.6
            @Override // java.lang.Runnable
            public void run() {
                m.this.dm().st(str, j, i, downloadEventConfig, downloadController);
            }
        });
    }

    @MainThread
    public void st(final String str, final long j, final int i, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.7
            @Override // java.lang.Runnable
            public void run() {
                m.this.dm().st(str, j, i, downloadEventConfig, downloadController, iDownloadButtonClickListener);
            }
        });
    }

    @MainThread
    public void st(final String str, final int i) {
        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.2
            @Override // java.lang.Runnable
            public void run() {
                m.this.dm().st(str, i);
            }
        });
    }

    @MainThread
    public void st(final String str, final boolean z) {
        com.byazt.uzz.ix.st(new Runnable() { // from class: com.byazt.mk.m.3
            @Override // java.lang.Runnable
            public void run() {
                m.this.dm().st(str, z);
            }
        });
    }

    public void st(com.byazt.ajn.st stVar) {
        dm().st(stVar);
    }

    public DownloadInfo st(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) && z) {
            return ix(str);
        }
        return Downloader.getInstance(sl.getContext()).getDownloadInfo(str, str2);
    }
}
