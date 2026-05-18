package com.byazt.eox;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadInterceptor;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.ab;
import com.byazt.bgw.by;
import com.byazt.bgw.c;
import com.byazt.bgw.dm;
import com.byazt.bgw.dw;
import com.byazt.bgw.e;
import com.byazt.bgw.eb;
import com.byazt.bgw.ek;
import com.byazt.bgw.f;
import com.byazt.bgw.g;
import com.byazt.bgw.i;
import com.byazt.bgw.iy;
import com.byazt.bgw.jf;
import com.byazt.bgw.lg;
import com.byazt.bgw.m;
import com.byazt.bgw.mi;
import com.byazt.bgw.p;
import com.byazt.bgw.q;
import com.byazt.bgw.re;
import com.byazt.bgw.sl;
import com.byazt.bgw.t;
import com.byazt.bgw.ut;
import com.byazt.bgw.wy;
import com.byazt.bgw.x;
import com.byazt.bgw.y;
import com.byazt.hd.ax;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import com.byazt.yon.st;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 295, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public static Handler st = new Handler(Looper.getMainLooper());

    public static com.byazt.yon.st st(final DownloadTask downloadTask) {
        if (downloadTask == null) {
            return null;
        }
        return new st.AbstractBinderC0320st() { // from class: com.byazt.eox.mi.1
            @Override // com.byazt.yon.st
            public y dm() throws RemoteException {
                return mi.st(DownloadTask.this.getRetryDelayTimeCalculator());
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.dm eb() throws RemoteException {
                return mi.st(DownloadTask.this.getInterceptor());
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.eb ix() throws RemoteException {
                return mi.st(DownloadTask.this.getChunkStrategy());
            }

            @Override // com.byazt.yon.st
            public ab k() throws RemoteException {
                return mi.st(DownloadTask.this.getNotificationClickCallback());
            }

            @Override // com.byazt.yon.st
            public c l() throws RemoteException {
                return mi.st(DownloadTask.this.getNotificationEventListener());
            }

            @Override // com.byazt.yon.st
            public e lg() throws RemoteException {
                return mi.st(DownloadTask.this.getDiskSpaceHandler());
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.m m() throws RemoteException {
                return mi.st(DownloadTask.this.getMonitorDepend());
            }

            @Override // com.byazt.yon.st
            public jf mi() throws RemoteException {
                return mi.st(DownloadTask.this.getForbiddenHandler());
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.re re() throws RemoteException {
                return mi.st(DownloadTask.this.getDepend());
            }

            @Override // com.byazt.yon.st
            public int sl() throws RemoteException {
                return DownloadTask.this.getDownloadCompleteHandlers().size();
            }

            @Override // com.byazt.yon.st
            public DownloadInfo st() throws RemoteException {
                return DownloadTask.this.getDownloadInfo();
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.mi v() throws RemoteException {
                return mi.st(DownloadTask.this.getFileUriProvider());
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.lg ix(int i) throws RemoteException {
                return mi.st(DownloadTask.this.getSingleDownloadListener(re.eb(i)), i != com.byazt.oqj.re.SUB.ordinal());
            }

            @Override // com.byazt.yon.st
            public sl l(int i) throws RemoteException {
                return mi.st(DownloadTask.this.getDownloadCompleteHandlerByIndex(i));
            }

            @Override // com.byazt.yon.st
            public int st(int i) throws RemoteException {
                return DownloadTask.this.getDownloadListenerSize(re.eb(i));
            }

            @Override // com.byazt.yon.st
            public com.byazt.bgw.lg st(int i, int i2) throws RemoteException {
                return mi.st(DownloadTask.this.getDownloadListenerByIndex(re.eb(i), i2), i != com.byazt.oqj.re.SUB.ordinal());
            }
        };
    }

    public static com.byazt.bgw.lg st(final IDownloadListener iDownloadListener, final boolean z) {
        if (iDownloadListener == null) {
            return null;
        }
        return new lg.st() { // from class: com.byazt.eox.mi.12
            @Override // com.byazt.bgw.lg
            public void dm(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.12
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onFirstSuccess(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onFirstSuccess(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void eb(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.8
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onSuccessed(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onSuccessed(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void ix(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.5
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onStart(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onStart(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void k(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.7
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onPause(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onPause(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void l(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.6
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onProgress(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onProgress(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void lg(final DownloadInfo downloadInfo) throws RemoteException {
                IDownloadListener iDownloadListener2 = IDownloadListener.this;
                if (iDownloadListener2 instanceof q) {
                    if (z) {
                        mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.4
                            @Override // java.lang.Runnable
                            public void run() {
                                ((q) IDownloadListener.this).st(downloadInfo);
                            }
                        });
                    } else {
                        ((q) iDownloadListener2).st(downloadInfo);
                    }
                }
            }

            @Override // com.byazt.bgw.lg
            public void mi(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.11
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onFirstStart(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onFirstStart(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void re(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.10
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onCanceled(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onCanceled(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public int st() throws RemoteException {
                return IDownloadListener.this.hashCode();
            }

            @Override // com.byazt.bgw.lg
            public void st(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onPrepare(downloadInfo);
                        }
                    });
                } else {
                    IDownloadListener.this.onPrepare(downloadInfo);
                }
            }

            @Override // com.byazt.bgw.lg
            public void ix(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.2
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onRetry(downloadInfo, baseException);
                        }
                    });
                } else {
                    IDownloadListener.this.onRetry(downloadInfo, baseException);
                }
            }

            @Override // com.byazt.bgw.lg
            public void l(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.3
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onRetryDelay(downloadInfo, baseException);
                        }
                    });
                } else {
                    IDownloadListener.this.onRetryDelay(downloadInfo, baseException);
                }
            }

            @Override // com.byazt.bgw.lg
            public void st(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (z) {
                    mi.st.post(new Runnable() { // from class: com.byazt.eox.mi.12.9
                        @Override // java.lang.Runnable
                        public void run() {
                            IDownloadListener.this.onFailed(downloadInfo, baseException);
                        }
                    });
                } else {
                    IDownloadListener.this.onFailed(downloadInfo, baseException);
                }
            }
        };
    }

    public static c st(final dw dwVar) {
        if (dwVar == null) {
            return null;
        }
        return new c.st() { // from class: com.byazt.eox.mi.23
            @Override // com.byazt.bgw.c
            public void st(int i, DownloadInfo downloadInfo, String str, String str2) throws RemoteException {
                dw.this.st(i, downloadInfo, str, str2);
            }

            @Override // com.byazt.bgw.c
            public boolean st(boolean z) throws RemoteException {
                return dw.this.st(z);
            }

            @Override // com.byazt.bgw.c
            public String st() throws RemoteException {
                return dw.this.st();
            }
        };
    }

    public static ab st(final wy wyVar) {
        if (wyVar == null) {
            return null;
        }
        return new ab.st() { // from class: com.byazt.eox.mi.26
            @Override // com.byazt.bgw.ab
            public boolean ix(DownloadInfo downloadInfo) throws RemoteException {
                return wy.this.ix(downloadInfo);
            }

            @Override // com.byazt.bgw.ab
            public boolean l(DownloadInfo downloadInfo) throws RemoteException {
                return wy.this.l(downloadInfo);
            }

            @Override // com.byazt.bgw.ab
            public boolean st(DownloadInfo downloadInfo) throws RemoteException {
                return wy.this.st(downloadInfo);
            }
        };
    }

    public static y st(final com.byazt.juy.q qVar) {
        if (qVar == null) {
            return null;
        }
        return new y.st() { // from class: com.byazt.eox.mi.27
            @Override // com.byazt.bgw.y
            public long st(int i, int i2) throws RemoteException {
                return com.byazt.juy.q.this.st(i, i2);
            }
        };
    }

    public static jf st(final p pVar) {
        if (pVar == null) {
            return null;
        }
        return new jf.st() { // from class: com.byazt.eox.mi.28
            @Override // com.byazt.bgw.jf
            public boolean st(g gVar) throws RemoteException {
                return p.this.st(mi.st(gVar));
            }
        };
    }

    public static com.byazt.bgw.mi st(final IDownloadFileUriProvider iDownloadFileUriProvider) {
        if (iDownloadFileUriProvider == null) {
            return null;
        }
        return new mi.st() { // from class: com.byazt.eox.mi.29
            @Override // com.byazt.bgw.mi
            public Uri st(String str, String str2) throws RemoteException {
                return IDownloadFileUriProvider.this.getUriForFile(str, str2);
            }
        };
    }

    public static i st(final g gVar) {
        if (gVar == null) {
            return null;
        }
        return new i() { // from class: com.byazt.eox.mi.30
            @Override // com.byazt.bgw.i
            public void st(List<String> list) {
                try {
                    g.this.st(list);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.i
            public boolean st() {
                try {
                    return g.this.st();
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }
        };
    }

    public static e st(final f fVar) {
        if (fVar == null) {
            return null;
        }
        return new e.st() { // from class: com.byazt.eox.mi.31
            @Override // com.byazt.bgw.e
            public boolean st(long j, long j2, ek ekVar) throws RemoteException {
                return f.this.st(j, j2, mi.st(ekVar));
            }
        };
    }

    public static iy st(final ek ekVar) {
        if (ekVar == null) {
            return null;
        }
        return new iy() { // from class: com.byazt.eox.mi.2
            @Override // com.byazt.bgw.iy
            public void st() {
                try {
                    ek.this.st();
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }
        };
    }

    public static com.byazt.bgw.re st(final com.byazt.bgw.ax axVar) {
        if (axVar == null) {
            return null;
        }
        return new re.st() { // from class: com.byazt.eox.mi.3
            @Override // com.byazt.bgw.re
            public void st(DownloadInfo downloadInfo, BaseException baseException, int i) throws RemoteException {
                com.byazt.bgw.ax.this.st(downloadInfo, baseException, i);
            }
        };
    }

    public static com.byazt.bgw.m st(final x xVar) {
        if (xVar == null) {
            return null;
        }
        return new m.st() { // from class: com.byazt.eox.mi.4
            @Override // com.byazt.bgw.m
            public int[] ix() throws RemoteException {
                x xVar2 = x.this;
                if (xVar2 instanceof com.byazt.bgw.l) {
                    return ((com.byazt.bgw.l) xVar2).st();
                }
                return null;
            }

            @Override // com.byazt.bgw.m
            public void st(String str) throws RemoteException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    x.this.st(new JSONObject(str));
                } catch (JSONException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.m
            public String st() throws RemoteException {
                return x.this.ix();
            }
        };
    }

    public static com.byazt.bgw.eb st(final com.byazt.juy.dm dmVar) {
        if (dmVar == null) {
            return null;
        }
        return new eb.st() { // from class: com.byazt.eox.mi.5
            @Override // com.byazt.bgw.eb
            public int st(long j) throws RemoteException {
                return com.byazt.juy.dm.this.st(j);
            }
        };
    }

    public static com.byazt.bgw.dm st(final IDownloadInterceptor iDownloadInterceptor) {
        if (iDownloadInterceptor == null) {
            return null;
        }
        return new dm.st() { // from class: com.byazt.eox.mi.6
            @Override // com.byazt.bgw.dm
            public boolean st() throws RemoteException {
                return IDownloadInterceptor.this.intercepte();
            }
        };
    }

    public static DownloadTask st(com.byazt.yon.st stVar) {
        if (stVar == null) {
            return null;
        }
        try {
            DownloadTask downloadTask = new DownloadTask(stVar.st());
            downloadTask.chunkStategy(st(stVar.ix())).notificationEventListener(st(stVar.l())).interceptor(st(stVar.eb())).depend(st(stVar.re())).monitorDepend(st(stVar.m())).forbiddenHandler(st(stVar.mi())).diskSpaceHandler(st(stVar.lg())).fileUriProvider(st(stVar.v())).notificationClickCallback(st(stVar.k())).retryDelayTimeCalculator(st(stVar.dm()));
            com.byazt.oqj.re reVar = com.byazt.oqj.re.MAIN;
            com.byazt.bgw.lg ix = stVar.ix(reVar.ordinal());
            if (ix != null) {
                downloadTask.mainThreadListenerWithHashCode(ix.hashCode(), st(ix));
            }
            com.byazt.oqj.re reVar2 = com.byazt.oqj.re.SUB;
            com.byazt.bgw.lg ix2 = stVar.ix(reVar2.ordinal());
            if (ix2 != null) {
                downloadTask.subThreadListenerWithHashCode(ix2.hashCode(), st(ix2));
            }
            com.byazt.oqj.re reVar3 = com.byazt.oqj.re.NOTIFICATION;
            com.byazt.bgw.lg ix3 = stVar.ix(reVar3.ordinal());
            if (ix3 != null) {
                downloadTask.notificationListenerWithHashCode(ix3.hashCode(), st(ix3));
            }
            st(downloadTask, stVar, reVar);
            st(downloadTask, stVar, reVar2);
            st(downloadTask, stVar, reVar3);
            st(downloadTask, stVar);
            return downloadTask;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    private static void st(DownloadTask downloadTask, com.byazt.yon.st stVar, com.byazt.oqj.re reVar) throws RemoteException {
        SparseArray<IDownloadListener> sparseArray = new SparseArray<>();
        for (int i = 0; i < stVar.st(reVar.ordinal()); i++) {
            com.byazt.bgw.lg st2 = stVar.st(reVar.ordinal(), i);
            if (st2 != null) {
                sparseArray.put(st2.st(), st(st2));
            }
        }
        downloadTask.setDownloadListeners(sparseArray, reVar);
    }

    private static void st(DownloadTask downloadTask, com.byazt.yon.st stVar) throws RemoteException {
        for (int i = 0; i < stVar.sl(); i++) {
            sl l = stVar.l(i);
            if (l != null) {
                downloadTask.addDownloadCompleteHandler(st(l));
            }
        }
    }

    public static dw st(final c cVar) {
        if (cVar == null) {
            return null;
        }
        return new dw() { // from class: com.byazt.eox.mi.7
            @Override // com.byazt.bgw.dw
            public void st(int i, DownloadInfo downloadInfo, String str, String str2) {
                try {
                    c.this.st(i, downloadInfo, str, str2);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.dw
            public boolean st(boolean z) {
                try {
                    return c.this.st(z);
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }

            @Override // com.byazt.bgw.dw
            public String st() {
                try {
                    return c.this.st();
                } catch (RemoteException e) {
                    ax.st(e);
                    return null;
                }
            }
        };
    }

    public static t st(final sl slVar) {
        if (slVar == null) {
            return null;
        }
        return new t() { // from class: com.byazt.eox.mi.8
            @Override // com.byazt.bgw.t
            public boolean ix(DownloadInfo downloadInfo) {
                try {
                    return sl.this.ix(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }

            @Override // com.byazt.bgw.t
            public void st(DownloadInfo downloadInfo) throws BaseException {
                try {
                    sl.this.st(downloadInfo);
                } catch (RemoteException e) {
                    throw new BaseException(1008, e);
                }
            }
        };
    }

    public static sl st(final t tVar) {
        if (tVar == null) {
            return null;
        }
        return new sl.st() { // from class: com.byazt.eox.mi.9
            @Override // com.byazt.bgw.sl
            public boolean ix(DownloadInfo downloadInfo) throws RemoteException {
                return t.this.ix(downloadInfo);
            }

            @Override // com.byazt.bgw.sl
            public void st(DownloadInfo downloadInfo) throws RemoteException {
                try {
                    t.this.st(downloadInfo);
                } catch (BaseException e) {
                    throw new IllegalArgumentException(e);
                }
            }
        };
    }

    public static wy st(final ab abVar) {
        if (abVar == null) {
            return null;
        }
        return new wy() { // from class: com.byazt.eox.mi.10
            @Override // com.byazt.bgw.wy
            public boolean ix(DownloadInfo downloadInfo) {
                try {
                    return ab.this.ix(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }

            @Override // com.byazt.bgw.wy
            public boolean l(DownloadInfo downloadInfo) {
                try {
                    return ab.this.l(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }

            @Override // com.byazt.bgw.wy
            public boolean st(DownloadInfo downloadInfo) {
                try {
                    return ab.this.st(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }
        };
    }

    public static com.byazt.juy.dm st(final com.byazt.bgw.eb ebVar) {
        if (ebVar == null) {
            return null;
        }
        return new com.byazt.juy.dm() { // from class: com.byazt.eox.mi.11
            @Override // com.byazt.juy.dm
            public int st(long j) {
                try {
                    return com.byazt.bgw.eb.this.st(j);
                } catch (RemoteException e) {
                    ax.st(e);
                    return 0;
                }
            }
        };
    }

    public static com.byazt.bgw.ax st(final com.byazt.bgw.re reVar) {
        if (reVar == null) {
            return null;
        }
        return new com.byazt.bgw.ax() { // from class: com.byazt.eox.mi.13
            @Override // com.byazt.bgw.ax
            public void st(DownloadInfo downloadInfo, BaseException baseException, int i) {
                if (downloadInfo == null) {
                    return;
                }
                try {
                    com.byazt.bgw.re.this.st(downloadInfo, baseException, i);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }
        };
    }

    public static x st(final com.byazt.bgw.m mVar) {
        if (mVar == null) {
            return null;
        }
        return new com.byazt.bgw.l() { // from class: com.byazt.eox.mi.14
            @Override // com.byazt.bgw.x
            public String ix() {
                try {
                    return com.byazt.bgw.m.this.st();
                } catch (RemoteException e) {
                    ax.st(e);
                    return "";
                }
            }

            @Override // com.byazt.bgw.x
            public void st(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    com.byazt.bgw.m.this.st(jSONObject.toString());
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.l
            public int[] st() {
                try {
                    return com.byazt.bgw.m.this.ix();
                } catch (RemoteException e) {
                    ax.st(e);
                    return null;
                }
            }
        };
    }

    public static p st(final jf jfVar) {
        if (jfVar == null) {
            return null;
        }
        return new p() { // from class: com.byazt.eox.mi.15
            @Override // com.byazt.bgw.p
            public boolean st(i iVar) {
                try {
                    return jf.this.st(mi.st(iVar));
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }
        };
    }

    public static g st(final i iVar) {
        if (iVar == null) {
            return null;
        }
        return new g.st() { // from class: com.byazt.eox.mi.16
            @Override // com.byazt.bgw.g
            public void st(List<String> list) {
                i.this.st(list);
            }

            @Override // com.byazt.bgw.g
            public boolean st() {
                return i.this.st();
            }
        };
    }

    public static ut st(final by byVar) {
        if (byVar == null) {
            return null;
        }
        return new ut.st() { // from class: com.byazt.eox.mi.17
            @Override // com.byazt.bgw.ut
            public void st(int i, int i2) {
                by.this.st(i, i2);
            }
        };
    }

    public static by st(final ut utVar) {
        if (utVar == null) {
            return null;
        }
        return new by() { // from class: com.byazt.eox.mi.18
            @Override // com.byazt.bgw.by
            public void st(int i, int i2) {
                try {
                    ut.this.st(i, i2);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }
        };
    }

    public static f st(final e eVar) {
        if (eVar == null) {
            return null;
        }
        return new f() { // from class: com.byazt.eox.mi.19
            @Override // com.byazt.bgw.f
            public boolean st(long j, long j2, iy iyVar) {
                try {
                    return e.this.st(j, j2, mi.st(iyVar));
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }
        };
    }

    public static ek st(final iy iyVar) {
        if (iyVar == null) {
            return null;
        }
        return new ek.st() { // from class: com.byazt.eox.mi.20
            @Override // com.byazt.bgw.ek
            public void st() throws RemoteException {
                iy.this.st();
            }
        };
    }

    public static com.byazt.juy.q st(final y yVar) {
        if (yVar == null) {
            return null;
        }
        return new com.byazt.juy.q() { // from class: com.byazt.eox.mi.21
            @Override // com.byazt.juy.q
            public long st(int i, int i2) {
                try {
                    return y.this.st(i, i2);
                } catch (RemoteException e) {
                    ax.st(e);
                    return 0L;
                }
            }
        };
    }

    public static IDownloadInterceptor st(final com.byazt.bgw.dm dmVar) {
        if (dmVar == null) {
            return null;
        }
        return new IDownloadInterceptor() { // from class: com.byazt.eox.mi.22
            @Override // com.byazt.bgw.IDownloadInterceptor
            public boolean intercepte() {
                try {
                    return com.byazt.bgw.dm.this.st();
                } catch (RemoteException e) {
                    ax.st(e);
                    return false;
                }
            }
        };
    }

    public static IDownloadFileUriProvider st(final com.byazt.bgw.mi miVar) {
        if (miVar == null) {
            return null;
        }
        return new IDownloadFileUriProvider() { // from class: com.byazt.eox.mi.24
            @Override // com.byazt.bgw.IDownloadFileUriProvider
            public Uri getUriForFile(String str, String str2) {
                try {
                    return com.byazt.bgw.mi.this.st(str, str2);
                } catch (RemoteException e) {
                    ax.st(e);
                    return null;
                }
            }
        };
    }

    public static IDownloadListener st(final com.byazt.bgw.lg lgVar) {
        if (lgVar == null) {
            return null;
        }
        return new q() { // from class: com.byazt.eox.mi.25
            @Override // com.byazt.bgw.IDownloadListener
            public void onCanceled(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.re(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    com.byazt.bgw.lg.this.st(downloadInfo, baseException);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onFirstStart(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.mi(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onFirstSuccess(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.dm(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onPause(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.k(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onPrepare(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.st(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onProgress(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.l(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    com.byazt.bgw.lg.this.ix(downloadInfo, baseException);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    com.byazt.bgw.lg.this.l(downloadInfo, baseException);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onStart(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.ix(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.IDownloadListener
            public void onSuccessed(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.eb(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.bgw.q
            public void st(DownloadInfo downloadInfo) {
                try {
                    com.byazt.bgw.lg.this.lg(downloadInfo);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            }
        };
    }
}
