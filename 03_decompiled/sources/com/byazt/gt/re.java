package com.byazt.gt;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.byazt.gt.ix;
import com.byazt.gt.l;
import com.byazt.hd.ax;
import com.byazt.juy.SqlDownloadCacheService;
import com.byazt.juy.g;
import com.byazt.juy.l;
import com.byazt.kwm.lg;
import com.byazt.yon.DownloadInfo;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re implements ServiceConnection, g {
    public static boolean ix;
    public static long k;
    public static int l;
    public Future<?> lg;
    public l.st.InterfaceC0197st mi;

    @Nullable
    public l st;
    public Handler eb = new Handler(Looper.getMainLooper());
    public ix re = null;
    public Runnable dm = new Runnable() { // from class: com.byazt.gt.re.1
        @Override // java.lang.Runnable
        public void run() {
            if (re.ix || re.this.mi == null) {
                return;
            }
            re.this.mi.st();
        }
    };
    public CountDownLatch m = new CountDownLatch(1);

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME, 42})
    /* renamed from: com.byazt.gt.re$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SqlDownloadCacheService.st(com.byazt.juy.l.zw(), re.this);
        }
    }

    public re() {
        SqlDownloadCacheService.st(com.byazt.juy.l.zw(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean mi() {
        return false;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo lg(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.lg(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo m(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.m(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        ix = true;
        this.eb.removeCallbacks(this.dm);
        try {
            this.st = l.st.st(iBinder);
        } catch (Throwable th) {
            ax.st(th);
        }
        this.lg = com.byazt.juy.l.sl().submit(new Runnable() { // from class: com.byazt.gt.re.2
            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinder2;
                IBinder.DeathRecipient deathRecipient;
                synchronized (this) {
                    try {
                        try {
                            if (re.this.re != null && re.this.st != null) {
                                re.this.st.st(re.this.re);
                            }
                            iBinder2 = iBinder;
                            deathRecipient = new IBinder.DeathRecipient() { // from class: com.byazt.gt.re.2.1
                                @Override // android.os.IBinder.DeathRecipient
                                public void binderDied() {
                                    boolean unused = re.ix = false;
                                    if (re.this.mi() || re.this.mi == null) {
                                        return;
                                    }
                                    re.this.eb.postDelayed(re.this.dm, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                                }
                            };
                        } catch (Throwable th2) {
                            try {
                                com.byazt.vej.st.ix("SqlDownloadCacheAidlWra", "onServiceConnected fail", th2);
                                if (re.this.mi != null) {
                                    re.this.mi.st();
                                }
                                re.this.m.countDown();
                                iBinder2 = iBinder;
                                deathRecipient = new IBinder.DeathRecipient() { // from class: com.byazt.gt.re.2.1
                                    @Override // android.os.IBinder.DeathRecipient
                                    public void binderDied() {
                                        boolean unused = re.ix = false;
                                        if (re.this.mi() || re.this.mi == null) {
                                            return;
                                        }
                                        re.this.eb.postDelayed(re.this.dm, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                                    }
                                };
                            } finally {
                                re.this.m.countDown();
                                try {
                                    iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.byazt.gt.re.2.1
                                        @Override // android.os.IBinder.DeathRecipient
                                        public void binderDied() {
                                            boolean unused = re.ix = false;
                                            if (re.this.mi() || re.this.mi == null) {
                                                return;
                                            }
                                            re.this.eb.postDelayed(re.this.dm, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                                        }
                                    }, 0);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        iBinder2.linkToDeath(deathRecipient, 0);
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.st = null;
        ix = false;
    }

    @Override // com.byazt.juy.m
    public Map<Long, lg> sl(int i) {
        return null;
    }

    @Override // com.byazt.juy.m
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public ArrayList<lg> ax(int i) {
        return null;
    }

    @Override // com.byazt.juy.m
    public void t(int i) {
    }

    @Override // com.byazt.juy.m
    public DownloadInfo dm(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.dm(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public boolean eb(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.eb(i);
            }
            return false;
        } catch (RemoteException e) {
            ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo ix(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.ix(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> k(String str) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.k(str);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> l(String str) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.l(str);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public boolean st(int i, Map<Long, lg> map) {
        return false;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo mi(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.mi(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public boolean re(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.re(i);
            }
            return false;
        } catch (RemoteException e) {
            ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.m
    public boolean eb() {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.eb();
            }
            return false;
        } catch (RemoteException e) {
            ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> ix(String str) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.ix(str);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public void k(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.k(i);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public List<com.byazt.yon.ix> l(int i) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.l(i);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    public void st(l.st.InterfaceC0197st interfaceC0197st) {
        this.mi = interfaceC0197st;
    }

    @Override // com.byazt.juy.g
    public void st(final SparseArray<DownloadInfo> sparseArray, final SparseArray<List<com.byazt.yon.ix>> sparseArray2, final k kVar) {
        com.byazt.juy.l.sl().submit(new Runnable() { // from class: com.byazt.gt.re.4
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                k kVar2;
                Future future;
                re.this.st(new ix.st() { // from class: com.byazt.gt.re.4.1
                    @Override // com.byazt.gt.ix
                    public void st(Map map, Map map2) {
                        com.byazt.eox.re.st(sparseArray, map);
                        com.byazt.eox.re.st(sparseArray2, map2);
                        kVar.st();
                        re.this.st((ix) null);
                    }
                });
                try {
                    z = !re.this.m.await(5000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    ax.st(th);
                    z = false;
                }
                if (z && (future = re.this.lg) != null) {
                    future.cancel(true);
                }
                re.this.st();
                if (!z || (kVar2 = kVar) == null) {
                    return;
                }
                kVar2.st();
            }
        });
    }

    public void st(ix ixVar) {
        synchronized (this) {
            l lVar = this.st;
            if (lVar != null) {
                try {
                    lVar.st(ixVar);
                } catch (RemoteException e) {
                    ax.st(e);
                }
            } else {
                this.re = ixVar;
            }
        }
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> ix() {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.ix();
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo k(int i, long j) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.k(i, j);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public void l() {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.l();
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void ix(com.byazt.yon.ix ixVar) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.ix(ixVar);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public boolean k() {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.k();
            }
            return false;
        } catch (RemoteException e) {
            ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo l(int i, long j) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.l(i, j);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    public void st() {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.st();
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo ix(int i, long j) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.ix(i, j);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public List<DownloadInfo> st(String str) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.st(str);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public void ix(DownloadInfo downloadInfo) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.ix(downloadInfo);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void st(com.byazt.yon.ix ixVar) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.st(ixVar);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void ix(int i, List<com.byazt.yon.ix> list) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.ix(i, list);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, long j) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.st(i, i2, j);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, int i3, long j) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.st(i, i2, i3, j);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, int i3, int i4) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.st(i, i2, i3, i4);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, int i2) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.st(i, i2);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public boolean st(DownloadInfo downloadInfo) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.st(downloadInfo);
            }
            return false;
        } catch (RemoteException e) {
            ax.st(e);
            return false;
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, long j, String str, String str2) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.st(i, j, str, str2);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, long j) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                return lVar.st(i, j);
            }
            return null;
        } catch (RemoteException e) {
            ax.st(e);
            return null;
        }
    }

    @Override // com.byazt.juy.m
    public void st(int i, List<com.byazt.yon.ix> list) {
        try {
            l lVar = this.st;
            if (lVar != null) {
                lVar.st(i, list);
            }
        } catch (RemoteException e) {
            ax.st(e);
        }
    }
}
