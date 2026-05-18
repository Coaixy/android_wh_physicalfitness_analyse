package com.byazt.e;

import android.content.Context;
import com.byazt.hd.ax;
import com.byazt.lx.ax;
import com.byazt.lx.sl;
import com.byazt.us.ek;
import com.byazt.us.sl;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 106, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public File eb;
    public ek ix;
    public File k;
    public Context st;
    public volatile boolean l = false;
    public final List<sl.st> re = new ArrayList();
    public volatile boolean mi = false;

    public ix(Context context, ek ekVar) {
        this.k = null;
        this.eb = null;
        this.st = context;
        this.ix = ekVar;
        this.k = com.byazt.b.l.ix(ekVar.getCacheParentDir(), ekVar.getFileNameKey());
        this.eb = com.byazt.b.l.l(ekVar.getCacheParentDir(), ekVar.getFileNameKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        try {
            if (this.k.renameTo(this.eb)) {
                return;
            }
            throw new IOException("Error renaming file " + this.k + " to " + this.eb + " for completion!");
        } catch (Throwable th) {
            ax.st(th);
            com.byazt.k.l.st("VideoPreload", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        try {
            this.eb.delete();
            this.k.delete();
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void l() {
        sl.st ix = com.byazt.fo.ix.l() != null ? com.byazt.fo.ix.l().ix() : new sl.st("v_preload");
        long connectTimeOutMills = this.ix.getConnectTimeOutMills();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ix.st(connectTimeOutMills, timeUnit).ix(this.ix.getReadTimeOutMills(), timeUnit).l(this.ix.getWriteTimeOutMills(), timeUnit);
        com.byazt.lx.sl st = ix.st();
        ax.st stVar = new ax.st();
        final long length = this.k.length();
        int preloadSize = this.ix.getPreloadSize();
        boolean isPreloadAll = this.ix.isPreloadAll();
        int pitayaCacheSize = this.ix.getPitayaCacheSize();
        if (pitayaCacheSize > 0) {
            if (pitayaCacheSize >= this.ix.getVideoSize()) {
                isPreloadAll = true;
            } else {
                preloadSize = pitayaCacheSize;
            }
        }
        if (isPreloadAll) {
            stVar.st("RANGE", "bytes=" + length + "-").st(this.ix.getUrl()).st().ix();
        } else {
            stVar.st("RANGE", "bytes=" + length + "-" + preloadSize).st(this.ix.getUrl()).st().ix();
        }
        st.st(stVar.ix()).st(new com.byazt.lx.l() { // from class: com.byazt.e.ix.1
            @Override // com.byazt.lx.l
            public void onFailure(com.byazt.lx.ix ixVar, IOException iOException) {
                ix ixVar2 = ix.this;
                ixVar2.st(ixVar2.ix, 601, iOException.getMessage());
                l.st(ix.this.ix);
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x01f5 A[Catch: all -> 0x01fa, TryCatch #6 {all -> 0x01fa, blocks: (B:19:0x01e5, B:21:0x01f5, B:22:0x01fc), top: B:18:0x01e5 }] */
            @Override // com.byazt.lx.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(com.byazt.lx.ix r22, com.byazt.lx.e r23) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 629
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.byazt.e.ix.AnonymousClass1.onResponse(com.byazt.lx.ix, com.byazt.lx.e):void");
            }
        });
    }

    private boolean ix() {
        if (this.eb.exists()) {
            return true;
        }
        if (!this.ix.isPreloadAll()) {
            if (this.k.length() >= this.ix.getPreloadSize()) {
                return true;
            }
            if (this.ix.getPitayaCacheSize() > 0 && this.k.length() >= this.ix.getPitayaCacheSize()) {
                return true;
            }
        }
        return false;
    }

    public void st(sl.st stVar) {
        if (this.mi) {
            synchronized (sl.st.class) {
                this.re.add(stVar);
            }
            return;
        }
        this.re.add(stVar);
        if (ix()) {
            com.byazt.k.l.st("VideoPreload", "Cache file is exist");
            this.ix.setSourceType(1);
            st(this.ix, 200);
            l.st(this.ix);
            return;
        }
        this.mi = true;
        this.ix.setSourceType(0);
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(ek ekVar, int i) {
        synchronized (sl.st.class) {
            try {
                for (sl.st stVar : this.re) {
                    if (stVar != null) {
                        stVar.cancel(ekVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public ek st() {
        return this.ix;
    }

    public void st(boolean z) {
        this.l = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(ek ekVar, int i) {
        synchronized (sl.st.class) {
            try {
                for (sl.st stVar : this.re) {
                    if (stVar != null) {
                        stVar.onVideoPreloadSuccess(ekVar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(ek ekVar, int i, String str) {
        synchronized (sl.st.class) {
            try {
                for (sl.st stVar : this.re) {
                    if (stVar != null) {
                        stVar.onVideoPreloadFail(ekVar, i, str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
