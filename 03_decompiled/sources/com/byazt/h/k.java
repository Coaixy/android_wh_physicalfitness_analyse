package com.byazt.h;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.h.l;
import com.byazt.hd.ab;
import com.byazt.o.re;
import com.byazt.us.ek;
import com.byazt.us.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_PROCESS_TIMER, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k implements l.eb, l.ix, l.k, l.InterfaceC0169l, l.mi, l.re, l.st, lg, ab.st {
    public com.byazt.o.ix ab;
    public volatile ab ax;
    public boolean dw;
    public int eb;
    public boolean i;
    public SurfaceTexture ix;
    public SurfaceHolder l;
    public boolean m;
    public ArrayList<Runnable> p;
    public boolean v;
    public volatile boolean yq;
    public static final AtomicInteger st = new AtomicInteger(0);
    public static final SparseIntArray c = new SparseIntArray();
    public int k = 0;
    public boolean re = false;
    public volatile l mi = null;
    public final boolean dm = false;
    public boolean lg = false;
    public volatile int sl = 201;
    public long t = -1;
    public volatile boolean ek = false;
    public boolean e = false;
    public long iy = 0;
    public long f = Long.MIN_VALUE;
    public long q = 0;
    public long g = 0;
    public long jf = 0;
    public int x = 0;
    public final List<WeakReference<lg.st>> gi = new CopyOnWriteArrayList();
    public ek qj = null;
    public boolean z = false;
    public volatile int wy = 200;
    public AtomicBoolean mp = new AtomicBoolean(false);
    public AtomicBoolean y = new AtomicBoolean(false);
    public AtomicBoolean vr = new AtomicBoolean(false);
    public Surface ut = null;
    public final Runnable by = new Runnable() { // from class: com.byazt.h.k.1
        @Override // java.lang.Runnable
        public void run() {
            if (k.this.mi == null) {
                return;
            }
            long currentPosition = k.this.getCurrentPosition();
            if (currentPosition > 0 && k.this.isPlaying() && k.this.f != Long.MIN_VALUE) {
                try {
                    if (k.this.f == currentPosition) {
                        if (!k.this.e && k.this.q >= 400) {
                            k.this.ix(701, 800);
                            k.this.e = true;
                        }
                        k.this.q += k.this.wy;
                    } else {
                        if (k.this.e) {
                            k.this.iy += k.this.q;
                            k.this.ix(702, 800);
                            com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "handleMsg:  bufferingDuration =", Long.valueOf(k.this.iy), "  bufferCount =", Integer.valueOf(k.this.k));
                        }
                        k.this.q = 0L;
                        k.this.e = false;
                    }
                } catch (Throwable th) {
                    com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "error:" + th.getMessage());
                }
            }
            if (k.this.getVideoDuration() > 0) {
                if (k.this.f != currentPosition) {
                    if (com.byazt.fo.ix.k()) {
                        com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "run: lastCur = ", Long.valueOf(k.this.f), "  curPosition = ", Long.valueOf(currentPosition));
                    }
                    k kVar = k.this;
                    kVar.st(currentPosition, kVar.getVideoDuration());
                }
                k.this.f = currentPosition;
            }
            if (k.this.isCompleted()) {
                k kVar2 = k.this;
                kVar2.st(kVar2.getVideoDuration(), k.this.getVideoDuration());
            } else if (k.this.ax != null) {
                k.this.ax.postDelayed(this, k.this.wy);
            }
        }
    };
    public final st j = new st();
    public long uh = 0;
    public long tp = 0;
    public boolean zw = true;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_PROCESS_TIMER, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public class st implements Runnable {
        public long ix;
        public boolean l;

        public st() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.mi != null) {
                try {
                    if (!this.l) {
                        long lg = k.this.mi.lg();
                        k.this.t = Math.max(this.ix, lg);
                    }
                    long unused = k.this.t;
                } catch (Throwable unused2) {
                }
            }
            if (k.this.ax != null) {
                k.this.ax.sendEmptyMessageDelayed(100, 0L);
            }
        }

        public void st(boolean z) {
            this.l = z;
        }

        public void st(long j) {
            this.ix = j;
        }
    }

    public k(String str, com.byazt.o.ix ixVar) {
        this.ab = ixVar;
        st("mda_" + str + BundleUtil.UNDERLINE_TAG + st.addAndGet(1), (Looper) null);
        st("0501");
    }

    private boolean st(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.byazt.us.lg
    public void addIVideoPlayerCallback(lg.st stVar) {
        if (stVar == null) {
            return;
        }
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() == stVar) {
                return;
            }
        }
        this.gi.add(new WeakReference<>(stVar));
    }

    @Override // com.byazt.us.lg
    public int getBufferCount() {
        return this.k;
    }

    @Override // com.byazt.us.lg
    public String getCodec() {
        return "";
    }

    @Override // com.byazt.us.lg
    public long getCurrentPosition() {
        if (isReleased()) {
            return 0L;
        }
        if (this.sl == 206 || this.sl == 207) {
            try {
                return this.mi.lg();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    @Override // com.byazt.us.lg
    public SurfaceHolder getSurfaceHolder() {
        return this.l;
    }

    @Override // com.byazt.us.lg
    public SurfaceTexture getSurfaceTexture() {
        return this.ix;
    }

    @Override // com.byazt.us.lg
    public long getTotalBufferTime() {
        if (this.e) {
            long j = this.q;
            if (j > 0) {
                return this.iy + j;
            }
        }
        return this.iy;
    }

    @Override // com.byazt.us.lg
    public int getUpdateProgressInterval() {
        return this.wy;
    }

    @Override // com.byazt.us.lg
    public long getVideoDuration() {
        long j = this.g;
        if (j != 0) {
            return j;
        }
        if (this.sl == 206 || this.sl == 207) {
            try {
                this.g = this.mi.m();
            } catch (Throwable unused) {
            }
        }
        return this.g;
    }

    @Override // com.byazt.us.lg
    public int getVideoHeight() {
        if (this.mi == null || isReleased()) {
            return 0;
        }
        return this.mi.ax();
    }

    @Override // com.byazt.us.lg
    public int getVideoWidth() {
        if (this.mi == null || isReleased()) {
            return 0;
        }
        return this.mi.t();
    }

    @Override // com.byazt.us.lg
    public boolean isCompleted() {
        return this.sl == 209;
    }

    @Override // com.byazt.us.lg
    public boolean isFirstFrameSuccess() {
        return this.re;
    }

    @Override // com.byazt.us.lg
    public boolean isLooping() {
        return (isReleased() || this.mi == null || !this.mi.ek()) ? false : true;
    }

    @Override // com.byazt.us.lg
    public boolean isPaused() {
        return ((this.sl != 207 && !this.yq) || this.ax == null || this.ax.hasMessages(100)) ? false : true;
    }

    @Override // com.byazt.us.lg
    public boolean isPlaying() {
        return (this.sl == 206 || (this.ax != null && this.ax.hasMessages(100))) && !this.yq;
    }

    @Override // com.byazt.us.lg
    public boolean isPrepared() {
        return this.sl == 205;
    }

    @Override // com.byazt.us.lg
    public boolean isReleased() {
        return this.v;
    }

    @Override // com.byazt.us.lg
    public boolean isStarted() {
        return isPrepared() || isPlaying() || isPaused();
    }

    @Override // com.byazt.us.lg
    public void pause() {
        com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "pause: from outer");
        if (isReleased() || this.ax == null) {
            return;
        }
        this.ax.removeMessages(100);
        this.yq = true;
        if (this.zw) {
            if (!this.re && !st(this.qj)) {
                st(new Runnable() { // from class: com.byazt.h.k.17
                    @Override // java.lang.Runnable
                    public void run() {
                        if (k.this.ax != null) {
                            k.this.ax.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            } else {
                if (this.ax != null) {
                    this.ax.sendEmptyMessage(101);
                    return;
                }
                return;
            }
        }
        if (!this.i && !st(this.qj)) {
            st(new Runnable() { // from class: com.byazt.h.k.16
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.ax != null) {
                        k.this.ax.sendEmptyMessage(101);
                    }
                }
            });
        } else if (this.ax != null) {
            this.ax.sendEmptyMessage(101);
        }
    }

    @Override // com.byazt.us.lg
    public void play() {
        if (isReleased() || this.ax == null) {
            return;
        }
        this.mp.set(true);
        this.ax.post(new Runnable() { // from class: com.byazt.h.k.15
            @Override // java.lang.Runnable
            public void run() {
                if (!k.this.isPaused() || k.this.mi == null) {
                    return;
                }
                try {
                    k.this.mi.eb();
                    com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "resume play exec start ");
                    for (WeakReference weakReference : k.this.gi) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((lg.st) weakReference.get()).onResume(k.this);
                        }
                    }
                    k.this.sl = 206;
                } catch (Throwable th) {
                    com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "play: catch exception ", th.getMessage());
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void release() {
        if (isReleased()) {
            return;
        }
        this.v = true;
        sl();
        if (this.ax != null) {
            try {
                this.ax.removeCallbacksAndMessages(null);
                if (this.mi != null) {
                    this.ax.sendEmptyMessage(103);
                }
                re();
            } catch (Throwable unused) {
                re();
            }
        }
    }

    @Override // com.byazt.us.lg
    public void removeIVideoPlayerCallback(lg.st stVar) {
        if (stVar == null) {
            return;
        }
        Iterator<WeakReference<lg.st>> it = this.gi.iterator();
        while (it.hasNext()) {
            WeakReference<lg.st> next = it.next();
            if (next != null && next.get() == stVar) {
                it.remove();
            }
        }
    }

    @Override // com.byazt.us.lg
    @SuppressLint({"unused"})
    public void reset() {
        if (isReleased()) {
            return;
        }
        ix(new Runnable() { // from class: com.byazt.h.k.18
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.ax != null) {
                    k.this.ax.sendEmptyMessage(102);
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void restart() {
        if (isReleased() || this.mi == null) {
            return;
        }
        if (this.sl != 206) {
            ix();
            this.yq = false;
            this.j.st(true);
            st(0L);
            if (this.ax != null) {
                this.ax.removeCallbacks(this.by);
                this.ax.postDelayed(this.by, this.wy);
            }
        }
        this.mp.set(true);
        if ((this.y.get() || this.vr.get()) && this.ax != null) {
            this.ax.post(new Runnable() { // from class: com.byazt.h.k.13
                @Override // java.lang.Runnable
                public void run() {
                    k.this.v();
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void seekTo(final long j) {
        if (isReleased()) {
            return;
        }
        if (this.sl == 207 || this.sl == 206 || this.sl == 209) {
            ix(new Runnable() { // from class: com.byazt.h.k.4
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.ax != null) {
                        k.this.ax.obtainMessage(106, Long.valueOf(j)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void setDataSource(final ek ekVar) {
        if (isReleased()) {
            return;
        }
        this.qj = ekVar;
        if (ekVar != null) {
            this.zw = !ekVar.isAudio();
        }
        ix(new Runnable() { // from class: com.byazt.h.k.7
            @Override // java.lang.Runnable
            public void run() {
                k.this.l();
                if (k.this.ax != null) {
                    k.this.ax.obtainMessage(107, ekVar).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void setDisplay(final SurfaceHolder surfaceHolder) {
        if (isReleased()) {
            return;
        }
        this.l = surfaceHolder;
        setSurfaceValid(true);
        ix(new Runnable() { // from class: com.byazt.h.k.6
            @Override // java.lang.Runnable
            public void run() {
                k.this.l();
                if (k.this.ax != null) {
                    k.this.ax.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void setLoop(boolean z) {
        if (isReleased()) {
            return;
        }
        this.mi.eb(z);
    }

    @Override // com.byazt.us.lg
    public void setPlaySpeedRatio(float f) {
        try {
            com.byazt.fo.st stVar = new com.byazt.fo.st();
            stVar.st(f);
            this.mi.st(stVar);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    @Override // com.byazt.us.lg
    public void setQuietPlay(final boolean z) {
        if (isReleased()) {
            return;
        }
        if (this.ax == null) {
            com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "quietPlay set opHandler is null");
        } else {
            this.ax.post(new Runnable() { // from class: com.byazt.h.k.10
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.isReleased() || k.this.mi == null) {
                        return;
                    }
                    try {
                        k.this.z = z;
                        k.this.mi.k(z);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void setSeekMode(int i) {
        this.eb = i;
    }

    @Override // com.byazt.us.lg
    public void setSurface(final SurfaceTexture surfaceTexture) {
        if (isReleased()) {
            return;
        }
        this.ix = surfaceTexture;
        setSurfaceValid(true);
        ix(new Runnable() { // from class: com.byazt.h.k.5
            @Override // java.lang.Runnable
            public void run() {
                k.this.l();
                if (k.this.ax != null) {
                    k.this.ax.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.byazt.us.lg
    public void setSurfaceValid(final boolean z) {
        if (isReleased()) {
            return;
        }
        this.dw = z;
        if (this.mi != null) {
            this.mi.st(z);
        } else if (this.ax != null) {
            this.ax.post(new Runnable() { // from class: com.byazt.h.k.11
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.mi != null) {
                        k.this.mi.st(z);
                    }
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void setUpdateProgressInterval(int i) {
        if (isReleased()) {
            return;
        }
        this.wy = i;
    }

    @Override // com.byazt.us.lg
    public void start(boolean z, long j, boolean z2) {
        if (isReleased()) {
            return;
        }
        l();
        this.z = z2;
        this.yq = false;
        setQuietPlay(z2);
        if (z) {
            this.t = j;
            k();
        } else {
            st(j);
        }
        if (this.ax != null) {
            this.ax.removeCallbacks(this.by);
            this.ax.postDelayed(this.by, this.wy);
        }
        this.mp.set(true);
        if ((this.y.get() || this.vr.get()) && this.ax != null) {
            this.ax.post(new Runnable() { // from class: com.byazt.h.k.14
                @Override // java.lang.Runnable
                public void run() {
                    k.this.v();
                }
            });
        }
    }

    @Override // com.byazt.us.lg
    public void stop() {
        if (isReleased()) {
            return;
        }
        ix(new Runnable() { // from class: com.byazt.h.k.3
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.ax != null) {
                    k.this.ax.sendEmptyMessage(105);
                }
            }
        });
    }

    private void dm() {
        st("0506");
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.jf;
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onRenderStart(this, elapsedRealtime);
            }
        }
        this.re = true;
    }

    private void eb() {
        com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "releaseMediaPlayer: ");
        if (this.mi == null) {
            return;
        }
        try {
            this.mi.sl();
        } catch (Throwable unused) {
        }
        this.mi.st((l.ix) null);
        this.mi.st((l.mi) null);
        this.mi.st((l.st) null);
        this.mi.st((l.k) null);
        this.mi.st((l.InterfaceC0169l) null);
        this.mi.st((l.eb) null);
        this.mi.st((l.re) null);
        try {
            this.mi.v();
            com.byazt.o.ix ixVar = this.ab;
            if (ixVar != null) {
                ixVar.st(this.f, this.qj);
            }
        } catch (Throwable unused2) {
        }
    }

    private void lg() {
        if (this.ax != null) {
            this.ax.post(new Runnable() { // from class: com.byazt.h.k.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        k.this.mi.mi();
                        k.this.sl = 207;
                        k.this.yq = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void m() {
        if (this.m) {
            return;
        }
        this.m = true;
        Iterator it = new ArrayList(this.p).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.p.clear();
        this.m = false;
    }

    private void mi() {
        SparseIntArray sparseIntArray = c;
        sparseIntArray.put(this.x, sparseIntArray.get(this.x) + 1);
    }

    private void re() {
        ab abVar = this.ax;
        if (abVar == null || abVar.getLooper() == null) {
            return;
        }
        abVar.post(new Runnable() { // from class: com.byazt.h.k.8
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.ax == null || k.this.ax.getLooper() == null) {
                    return;
                }
                try {
                    if (k.this.ek) {
                        k.this.ax.removeCallbacksAndMessages(null);
                    } else {
                        com.byazt.uf.st.st().st(k.this.ax);
                    }
                    k.this.ax = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void sl() {
        ArrayList<Runnable> arrayList = this.p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.p.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        ArrayList<Runnable> arrayList = this.p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m();
    }

    private void ix() {
        this.iy = 0L;
        this.k = 0;
        this.q = 0L;
        this.e = false;
        this.f = Long.MIN_VALUE;
    }

    private void k() {
        ix(new Runnable() { // from class: com.byazt.h.k.2
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.ax != null) {
                    k.this.ax.sendEmptyMessage(104);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.ax != null) {
            this.ax.post(new Runnable() { // from class: com.byazt.h.k.12
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.mi == null) {
                        try {
                            k.this.mi = new ix();
                        } catch (Throwable th) {
                            com.byazt.k.l.l("CSJ_VIDEO_MEDIA", th.getMessage());
                        }
                        if (k.this.mi == null) {
                            return;
                        }
                        l unused = k.this.mi;
                        k.this.mi.st((l.eb) k.this);
                        k.this.mi.st((l.ix) k.this);
                        k.this.mi.st((l.InterfaceC0169l) k.this);
                        k.this.mi.st((l.st) k.this);
                        k.this.mi.st((l.re) k.this);
                        k.this.mi.st((l.k) k.this);
                        k.this.mi.st((l.mi) k.this);
                        try {
                            k.this.mi.l(false);
                        } catch (Throwable unused2) {
                        }
                        k.this.lg = false;
                    }
                }
            });
        }
    }

    @Override // com.byazt.h.l.re
    public void l(l lVar) {
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onSeekCompletion(this, true);
            }
        }
    }

    private void ix(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.mi.st(fileInputStream.getFD());
        fileInputStream.close();
    }

    private void st(String str) {
        com.byazt.o.ix ixVar = this.ab;
        if (ixVar != null) {
            ixVar.st(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j, long j2) {
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onPlayPositionUpdate(this, j, j2);
            }
        }
    }

    @Override // com.byazt.h.l.k
    public boolean ix(l lVar, int i, int i2) {
        com.byazt.k.l.l("CSJ_VIDEO_MEDIA", "what,extra:" + i + "," + i2);
        if (this.mi != lVar) {
            return false;
        }
        if (i2 == -1004) {
            com.byazt.o.l lVar2 = new com.byazt.o.l(i, i2);
            st("0510");
            com.byazt.o.ix ixVar = this.ab;
            if (ixVar != null) {
                ixVar.st(i, i2, "");
            }
            for (WeakReference<lg.st> weakReference : this.gi) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().onError(this, lVar2);
                }
            }
        }
        ix(i, i2);
        return false;
    }

    private void st(String str, Looper looper) {
        this.x = 0;
        if (looper != null) {
            this.ek = true;
            this.ax = new ab(looper, this);
        } else if (this.ax == null) {
            this.ax = com.byazt.uf.st.st().st(this, "csj_" + str);
        }
        l();
    }

    private void st(long j) {
        this.j.st(j);
        if (this.dw) {
            ix(this.j);
        } else if (st(this.qj)) {
            ix(this.j);
        } else {
            st(this.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(int i, int i2) {
        if (i == 701) {
            this.uh = SystemClock.elapsedRealtime();
            this.k++;
            for (WeakReference<lg.st> weakReference : this.gi) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().onBufferStart(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.k));
            return;
        }
        if (i == 702) {
            if (this.uh > 0) {
                this.tp += SystemClock.elapsedRealtime() - this.uh;
                this.uh = 0L;
            }
            for (WeakReference<lg.st> weakReference2 : this.gi) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().onBufferEnd(this, Integer.MAX_VALUE);
                }
            }
            com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.k), " mBufferTotalTime = ", Long.valueOf(this.tp));
            return;
        }
        if (this.zw && i == 3) {
            com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "hasPendingPauseCommand:" + this.yq);
            v();
            dm();
            setQuietPlay(this.z);
            com.byazt.k.l.st("CSJ_VIDEO_MEDIA", "onRenderStart");
        }
    }

    private boolean st(ek ekVar) {
        return ekVar != null && ekVar.isAudio();
    }

    public int st() {
        if (isReleased()) {
            return 203;
        }
        return this.sl;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = this.sl;
        int i2 = message.what;
        if (this.mi != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.sl == 205 || this.sl == 207 || this.sl == 209) {
                            st("0505");
                            this.mi.eb();
                            this.jf = SystemClock.elapsedRealtime();
                            this.sl = 206;
                            if (this.t > 0) {
                                this.mi.st(this.t, this.eb);
                                this.t = -1L;
                            }
                            if (this.qj != null) {
                                setQuietPlay(this.z);
                                return;
                            }
                            return;
                        }
                        break;
                    case 101:
                        if (this.e) {
                            this.iy += this.q;
                        }
                        this.e = false;
                        this.q = 0L;
                        this.f = Long.MIN_VALUE;
                        if (this.sl == 206 || this.sl == 207 || this.sl == 209) {
                            this.mi.mi();
                            st("0507");
                            this.sl = 207;
                            this.yq = false;
                            for (WeakReference<lg.st> weakReference : this.gi) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get().onPause(this);
                                }
                            }
                            return;
                        }
                        break;
                    case 102:
                        this.mi.sl();
                        this.sl = 201;
                        return;
                    case 103:
                        try {
                            eb();
                        } catch (Throwable th) {
                            com.byazt.k.l.l("CSJ_VIDEO_MEDIA", "OP_RELEASE error: ", th);
                        }
                        for (WeakReference<lg.st> weakReference2 : this.gi) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().onRelease(this);
                            }
                        }
                        this.sl = 203;
                        return;
                    case 104:
                        if (this.sl == 202 || this.sl == 208) {
                            try {
                                this.mi.dm();
                                return;
                            } catch (Throwable th2) {
                                com.byazt.k.l.l("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC error: ", th2);
                                return;
                            }
                        }
                        break;
                    case 105:
                        if (this.sl == 205 || this.sl == 206 || this.sl == 208 || this.sl == 207 || this.sl == 209) {
                            this.mi.re();
                            st("0508");
                            this.sl = 208;
                            return;
                        }
                        break;
                    case 106:
                        if (this.sl == 206 || this.sl == 207 || this.sl == 209) {
                            this.mi.st(((Long) message.obj).longValue(), this.eb);
                            return;
                        }
                        break;
                    case 107:
                        ix();
                        if (this.sl == 201 || this.sl == 203) {
                            re reVar = (re) message.obj;
                            if (TextUtils.isEmpty(reVar.getCacheParentDir())) {
                                reVar.setCacheParentDir(com.byazt.fo.ix.st());
                            }
                            File file = new File(reVar.getCacheParentDir(), reVar.getFileNameKey());
                            if (file.exists()) {
                                file.getAbsolutePath();
                                if (com.byazt.fo.ix.ix()) {
                                    ix(file.getAbsolutePath());
                                } else {
                                    this.mi.st(file.getAbsolutePath());
                                }
                            } else {
                                reVar.getUrl();
                                this.mi.st(reVar, this.ab);
                            }
                            st("0503");
                            this.sl = 202;
                            return;
                        }
                        break;
                    case 108:
                    case 109:
                    default:
                        return;
                    case 110:
                        this.mi.st((SurfaceHolder) message.obj);
                        st("0502");
                        this.mi.ix(true);
                        this.y.set(true);
                        if (this.mp.get()) {
                            v();
                            return;
                        }
                        return;
                    case 111:
                        this.ut = new Surface((SurfaceTexture) message.obj);
                        this.mi.st(this.ut);
                        st("0502");
                        this.mi.ix(true);
                        this.vr.set(true);
                        if (this.mp.get()) {
                            v();
                            return;
                        }
                        return;
                }
                this.sl = 200;
                if (this.lg) {
                    return;
                }
                com.byazt.o.l lVar = new com.byazt.o.l(308, i2);
                lVar.setMsg(i + "," + i2);
                st("0510");
                com.byazt.o.ix ixVar = this.ab;
                if (ixVar != null) {
                    ixVar.st(308, i2, "state error");
                }
                for (WeakReference<lg.st> weakReference3 : this.gi) {
                    if (weakReference3 != null && weakReference3.get() != null) {
                        weakReference3.get().onError(this, lVar);
                    }
                }
                this.lg = true;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.byazt.h.l.eb
    public void ix(l lVar) {
        if (isReleased()) {
            return;
        }
        this.sl = 205;
        try {
            ek ekVar = this.qj;
            if (ekVar != null) {
                float playSpeedRatio = ekVar.getPlaySpeedRatio();
                if (playSpeedRatio > 0.0f) {
                    com.byazt.fo.st stVar = new com.byazt.fo.st();
                    stVar.st(playSpeedRatio);
                    this.mi.st(stVar);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.ax != null) {
            if (this.yq) {
                lg();
            } else {
                com.byazt.k.l.l("CSJ_VIDEO_MEDIA", "onPrepared op_Start");
                this.ax.sendMessage(this.ax.obtainMessage(100, -1, -1));
            }
        }
        c.delete(this.x);
        com.byazt.k.l.l("CSJ_VIDEO_MEDIA", "onPrepared:" + this.zw + PPSLabelView.Code + this.i);
        if (!this.zw && !this.i) {
            dm();
            this.i = true;
        }
        st("0504");
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onPrepared(this);
            }
        }
    }

    private void ix(Runnable runnable) {
        if (runnable == null || isReleased()) {
            return;
        }
        if (!this.v) {
            runnable.run();
        } else {
            st(runnable);
        }
    }

    @Override // com.byazt.h.l.st
    public void st(l lVar, int i) {
        if (this.mi != lVar) {
            return;
        }
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onBufferingUpdate(this, i);
            }
        }
    }

    @Override // com.byazt.h.l.ix
    public void st(l lVar) {
        this.sl = 209;
        c.delete(this.x);
        if (this.ax != null) {
            this.ax.removeCallbacks(this.by);
        }
        st("0509");
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onCompletion(this);
            }
        }
    }

    @Override // com.byazt.h.l.InterfaceC0169l
    public boolean st(l lVar, int i, int i2) {
        com.byazt.k.l.l("CSJ_VIDEO_MEDIA", "what=" + i + " extra=" + i2);
        mi();
        this.sl = 200;
        if (this.ax != null) {
            this.ax.removeCallbacks(this.by);
        }
        if (st(i, i2)) {
            re();
        }
        if (!this.mp.get()) {
            return true;
        }
        this.mp.set(false);
        com.byazt.o.l lVar2 = new com.byazt.o.l(i, i2);
        st("0510");
        com.byazt.o.ix ixVar = this.ab;
        if (ixVar != null) {
            ixVar.st(i, i2, "");
        }
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onError(this, lVar2);
            }
        }
        return true;
    }

    private void st(Runnable runnable) {
        try {
            if (this.p == null) {
                this.p = new ArrayList<>();
            }
            this.p.add(runnable);
        } catch (Throwable th) {
            com.byazt.k.l.l("CSJ_VIDEO_MEDIA", th.getMessage());
        }
    }

    @Override // com.byazt.h.l.mi
    public void st(l lVar, int i, int i2, int i3, int i4) {
        for (WeakReference<lg.st> weakReference : this.gi) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().onVideoSizeChanged(this, i, i2);
            }
        }
    }
}
