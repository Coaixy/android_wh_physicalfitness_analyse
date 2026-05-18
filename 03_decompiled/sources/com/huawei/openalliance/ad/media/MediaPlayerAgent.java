package com.huawei.openalliance.ad.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import com.huawei.hms.ads.dw;
import com.huawei.hms.ads.fh;
import com.huawei.openalliance.ad.constant.cf;
import com.huawei.openalliance.ad.media.listener.MediaStateListener;
import com.huawei.openalliance.ad.media.listener.f;
import com.huawei.openalliance.ad.media.listener.g;
import com.huawei.openalliance.ad.media.listener.h;
import com.huawei.openalliance.ad.utils.bb;
import com.huawei.openalliance.ad.utils.be;
import com.huawei.openalliance.ad.utils.bj;
import com.huawei.openalliance.ad.utils.bl;
import com.huawei.openalliance.ad.utils.w;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;

@com.huawei.openalliance.ad.annotations.b
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class MediaPlayerAgent {
    private static final int B = 20;
    private static final int C = 805;
    private static final int F = 2;
    private static final String I = "MediaPlayerAgent";
    private static final int L = 100;
    private static final int S = 300;
    private static final int Z = -10000;

    /* renamed from: a, reason: collision with root package name */
    private static final int f5801a = 0;
    private static final String b = "progress_task";
    private static final int c = 100;
    private static final int d = 200;
    private static final int e = 0;
    private Object A;
    private MediaPlayer D;
    private WeakReference<Surface> E;
    private int G;
    private e J;
    private Context K;
    private volatile String h;
    private boolean i;
    private int n;
    private int o;
    private AudioManager u;
    private static final String Code = "thread_media_player_ctrl";
    private static final w V = new w(Code);
    private int f = 0;
    private boolean j = false;
    private boolean k = false;
    private boolean l = false;
    private int m = 0;
    private final b p = new b();
    private final byte[] q = new byte[0];
    private final byte[] r = new byte[0];
    private final byte[] s = new byte[0];
    private int t = 0;
    private boolean v = false;
    private boolean w = false;
    private int x = 0;
    private boolean y = false;
    private volatile int z = 0;
    private boolean H = false;
    private final CopyOnWriteArraySet<MediaStateListener> M = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<com.huawei.openalliance.ad.media.listener.b> N = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<com.huawei.openalliance.ad.media.listener.c> O = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<f> P = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<com.huawei.openalliance.ad.media.listener.d> Q = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<MediaPlayer.OnVideoSizeChangedListener> R = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<g> T = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArraySet<com.huawei.openalliance.ad.media.listener.e> U = new CopyOnWriteArraySet<>();
    private final MediaPlayer.OnVideoSizeChangedListener W = new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.1
        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            MediaPlayerAgent.this.Code(mediaPlayer, i, i2);
        }
    };
    private MediaPlayer.OnCompletionListener X = new MediaPlayer.OnCompletionListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.12
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (MediaPlayerAgent.this.p.Code(d.ERROR)) {
                return;
            }
            b bVar = MediaPlayerAgent.this.p;
            d dVar = d.PLAYBACK_COMPLETED;
            if (bVar.Code(dVar)) {
                return;
            }
            MediaPlayerAgent.this.p.I(dVar);
            int currentPosition = mediaPlayer.getCurrentPosition();
            int m = MediaPlayerAgent.this.m();
            fh.V(MediaPlayerAgent.I, "onCompletion " + currentPosition + " duration: " + m);
            int max = Math.max(currentPosition, m);
            MediaPlayerAgent.this.V(100, max);
            MediaPlayerAgent.this.B(max);
            MediaPlayerAgent.this.v();
            MediaPlayerAgent.F(MediaPlayerAgent.this.g);
            MediaPlayerAgent.this.m = 0;
            MediaPlayerAgent.this.t = 0;
        }
    };
    private MediaPlayer.OnInfoListener Y = new MediaPlayer.OnInfoListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.23
        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            fh.V(MediaPlayerAgent.I, "onInfo what: %d extra: %d", Integer.valueOf(i), Integer.valueOf(i2));
            if (i == 3) {
                MediaPlayerAgent.this.t();
            } else {
                if (i == 805) {
                    MediaPlayerAgent.this.a(i2);
                    return true;
                }
                if (i == 701) {
                    MediaPlayerAgent.this.s();
                    return true;
                }
                if (i != 702) {
                    return true;
                }
            }
            MediaPlayerAgent.this.v();
            return true;
        }
    };
    private MediaPlayer.OnPreparedListener aa = new MediaPlayer.OnPreparedListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.34
        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            fh.V(MediaPlayerAgent.I, "onPrepared");
            MediaPlayerAgent.this.k = false;
            mediaPlayer.setOnInfoListener(MediaPlayerAgent.this.Y);
            if (MediaPlayerAgent.this.l || MediaPlayerAgent.this.p.V(d.PREPARING)) {
                MediaPlayerAgent.this.p.I(d.PREPARED);
                MediaPlayerAgent mediaPlayerAgent = MediaPlayerAgent.this;
                mediaPlayerAgent.L(mediaPlayerAgent.m());
                return;
            }
            try {
                MediaPlayerAgent.this.p.I(d.PREPARED);
                mediaPlayer.start();
                MediaPlayerAgent.V(mediaPlayer, MediaPlayerAgent.this.o, 3);
                MediaPlayerAgent.this.p.I(d.PLAYING);
                if (fh.Code()) {
                    fh.Code(MediaPlayerAgent.I, "seek to prefer pos: %d", Integer.valueOf(MediaPlayerAgent.this.o));
                }
                MediaPlayerAgent.this.S(mediaPlayer.getCurrentPosition());
                MediaPlayerAgent mediaPlayerAgent2 = MediaPlayerAgent.this;
                mediaPlayerAgent2.L(mediaPlayerAgent2.m());
                MediaPlayerAgent.this.y();
            } catch (IllegalStateException unused) {
                fh.I(MediaPlayerAgent.I, "onPrepared - IllegalStateException");
                MediaPlayerAgent.this.p.I(d.ERROR);
                MediaPlayerAgent.this.Code(0, -1, -1);
            }
        }
    };
    private MediaPlayer.OnErrorListener ab = new MediaPlayer.OnErrorListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.38
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            fh.I(MediaPlayerAgent.I, "onError - what: %d extra: %d currentState: %s - agent: %s", Integer.valueOf(i), Integer.valueOf(i2), MediaPlayerAgent.this.p, MediaPlayerAgent.this);
            MediaPlayerAgent.this.v();
            b bVar = MediaPlayerAgent.this.p;
            d dVar = d.ERROR;
            if (bVar.Code(dVar)) {
                return true;
            }
            MediaPlayerAgent.this.p.I(dVar);
            MediaPlayerAgent.this.Code(mediaPlayer.getCurrentPosition(), i, i2);
            return true;
        }
    };
    private MediaPlayer.OnBufferingUpdateListener ac = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.39
        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            if (MediaPlayerAgent.this.p.Code()) {
                if (i < 0) {
                    i = 0;
                }
                if (i > 100) {
                    i = 100;
                }
                MediaPlayerAgent.this.C(i);
            }
        }
    };
    private Callable<Boolean> ad = new Callable<Boolean>() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.7
        @Override // java.util.concurrent.Callable
        /* renamed from: Code, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(MediaPlayerAgent.this.o());
        }
    };
    private Runnable ae = new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.30
        @Override // java.lang.Runnable
        public void run() {
            int m;
            MediaPlayerAgent.F(MediaPlayerAgent.this.g);
            if (MediaPlayerAgent.this.p.V(d.PREPARING) && MediaPlayerAgent.this.p.V(d.PLAYING) && MediaPlayerAgent.this.p.V(d.PREPARED)) {
                return;
            }
            int B2 = MediaPlayerAgent.this.B();
            if (MediaPlayerAgent.this.M.size() > 0 && (m = MediaPlayerAgent.this.m()) > 0) {
                int ceil = (int) Math.ceil((B2 * 100.0f) / m);
                if (ceil > 100) {
                    ceil = 100;
                }
                MediaPlayerAgent.this.V(ceil, B2);
                if (B2 >= m) {
                    MediaPlayerAgent.p(MediaPlayerAgent.this);
                    if (MediaPlayerAgent.this.t > 2) {
                        fh.V(MediaPlayerAgent.I, "reach end count exceeds");
                        MediaPlayerAgent.this.X.onCompletion(MediaPlayerAgent.this.f());
                        return;
                    }
                }
            }
            if (MediaPlayerAgent.this.i && MediaPlayerAgent.this.N.size() > 0 && MediaPlayerAgent.this.t == 0) {
                if (Math.abs(B2 - MediaPlayerAgent.this.m) < 100) {
                    MediaPlayerAgent.this.s();
                } else {
                    MediaPlayerAgent.this.v();
                    MediaPlayerAgent.this.m = B2;
                }
            }
            MediaPlayerAgent.V(MediaPlayerAgent.this.ae, MediaPlayerAgent.this.g, 200L);
        }
    };
    private AudioManager.OnAudioFocusChangeListener af = new AudioManager.OnAudioFocusChangeListener() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.36
        /* JADX INFO: Access modifiers changed from: private */
        public void Code() {
            if (MediaPlayerAgent.this.H) {
                fh.V(MediaPlayerAgent.I, "handleAudioFocusLoss muteOnlyOnLostAudioFocus: " + MediaPlayerAgent.this.H);
                V();
                return;
            }
            boolean o = MediaPlayerAgent.this.o();
            fh.V(MediaPlayerAgent.I, "handleAudioFocusLoss isPlaying: %s", Boolean.valueOf(o));
            if (o) {
                MediaPlayerAgent.this.Z();
                MediaPlayerAgent.this.v = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I() {
            fh.V(MediaPlayerAgent.I, "handleAudioFocusGain - muteOnlyOnLostAudioFocus: " + MediaPlayerAgent.this.H);
            if (MediaPlayerAgent.this.H) {
                if (MediaPlayerAgent.this.w) {
                    MediaPlayerAgent.this.r();
                }
            } else {
                if (MediaPlayerAgent.this.x == -2 || MediaPlayerAgent.this.x == -1) {
                    if (MediaPlayerAgent.this.v) {
                        MediaPlayerAgent.this.g();
                        MediaPlayerAgent.this.v = false;
                        return;
                    }
                    return;
                }
                if (MediaPlayerAgent.this.x == -3 && MediaPlayerAgent.this.w) {
                    MediaPlayerAgent.this.r();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void V() {
            fh.V(MediaPlayerAgent.I, "handleAudioFocusLossTransientCanDuck soundMuted: " + MediaPlayerAgent.this.y);
            if (MediaPlayerAgent.this.y) {
                return;
            }
            MediaPlayerAgent.this.q();
            MediaPlayerAgent.this.w = true;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            MediaPlayerAgent.V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.36.1
                @Override // java.lang.Runnable
                public void run() {
                    fh.V(MediaPlayerAgent.I, "onAudioFocusChange %d previous: %d", Integer.valueOf(i), Integer.valueOf(MediaPlayerAgent.this.x));
                    int i2 = i;
                    if (i2 == -3) {
                        V();
                    } else if (i2 == -2 || i2 == -1) {
                        Code();
                    } else if (i2 == 1 || i2 == 2) {
                        I();
                    }
                    MediaPlayerAgent.this.x = i;
                }
            });
        }
    };
    private String g = b + hashCode();

    @com.huawei.openalliance.ad.annotations.b
    public MediaPlayerAgent(Context context) {
        this.K = context.getApplicationContext();
        this.u = (AudioManager) context.getSystemService("audio");
        V.Code();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        synchronized (this.q) {
            try {
                fh.V(I, "resetInternal - agent: %s", this);
                try {
                    try {
                        if (this.D != null) {
                            if (this.p.Code()) {
                                int currentPosition = this.D.getCurrentPosition();
                                this.D.stop();
                                if (this.p.Code(d.PLAYBACK_COMPLETED)) {
                                    currentPosition = 0;
                                }
                                F(currentPosition);
                                V(0, 0);
                                C(0);
                            }
                            this.D.reset();
                        }
                    } catch (IllegalStateException unused) {
                        fh.I(I, "media player reset IllegalStateException");
                    }
                } catch (Throwable th) {
                    fh.I(I, "media player reset exception: %s", th.getClass().getSimpleName());
                }
                this.m = 0;
                this.t = 0;
                this.k = false;
                this.w = false;
                this.v = false;
                this.x = 0;
                this.G = 0;
                this.p.I(d.IDLE);
                v();
                F(this.g);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void E() {
        String str;
        if (!H()) {
            fh.I(I, "audio focus is not needed");
            return;
        }
        try {
            fh.V(I, "requestAudioFocus");
            AudioFocusRequest build = new AudioFocusRequest.Builder(2).setOnAudioFocusChangeListener(this.af).build();
            this.A = build;
            this.u.requestAudioFocus(build);
        } catch (IllegalStateException unused) {
            str = "requestAudioFocus IllegalStateException";
            fh.I(I, str);
        } catch (Exception e2) {
            str = "requestAudioFocus " + e2.getClass().getSimpleName();
            fh.I(I, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        String str;
        try {
            try {
                fh.V(I, "abandonAudioFocus");
                Object obj = this.A;
                if (obj instanceof AudioFocusRequest) {
                    this.u.abandonAudioFocusRequest((AudioFocusRequest) obj);
                }
                this.A = null;
            } catch (IllegalStateException unused) {
                str = "abandonAudioFocus IllegalStateException";
                fh.I(I, str);
                this.w = false;
                this.v = false;
                this.x = 0;
            } catch (Exception e2) {
                str = "abandonAudioFocus " + e2.getClass().getSimpleName();
                fh.I(I, str);
                this.w = false;
                this.v = false;
                this.x = 0;
            }
            this.w = false;
            this.v = false;
            this.x = 0;
        } catch (Throwable th) {
            this.w = false;
            this.v = false;
            this.x = 0;
            throw th;
        }
    }

    private boolean H() {
        fh.V(I, "isNeedAudioFocus type: %s soundMute: %s", Integer.valueOf(this.z), Boolean.valueOf(this.y));
        if (this.z == 0) {
            return true;
        }
        if (this.z == 2) {
            return false;
        }
        return (this.z == 1 && this.y) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaPlayer f() {
        MediaPlayer mediaPlayer;
        synchronized (this.q) {
            try {
                if (this.D == null) {
                    MediaPlayer mediaPlayer2 = new MediaPlayer();
                    mediaPlayer2.setOnCompletionListener(this.X);
                    mediaPlayer2.setOnPreparedListener(this.aa);
                    mediaPlayer2.setOnErrorListener(this.ab);
                    mediaPlayer2.setOnBufferingUpdateListener(this.ac);
                    mediaPlayer2.setOnVideoSizeChangedListener(this.W);
                    mediaPlayer2.setLooping(false);
                    mediaPlayer2.setAudioStreamType(3);
                    this.D = mediaPlayer2;
                }
                mediaPlayer = this.D;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.p.Code(d.END)) {
            fh.V(I, "play - current state: %s - agent: %s", this.p, this);
            return;
        }
        fh.Code(I, "play file: %s", bl.Code(this.h));
        this.l = false;
        if (!this.p.Code(d.ERROR) && !this.p.Code(d.IDLE) && !this.p.Code(d.PLAYING)) {
            MediaPlayer f = f();
            fh.V(I, "play - state before play: %s - agent: %s", this.p, this);
            Code(f);
            fh.V(I, "play - current state: %s", this.p);
            return;
        }
        fh.V(I, "play - current state: %s - agent: %s", this.p, this);
        if (!this.p.Code(d.PLAYING)) {
            h();
        } else {
            S(f().getCurrentPosition());
            y();
        }
    }

    private void h() {
        try {
            C(this.h);
            fh.V(I, "play - current state after set file: %s", this.p);
            if (this.p.Code(d.INITIALIZED)) {
                V(true);
            }
        } catch (dw e2) {
            fh.Code(I, "set media file error:%s", e2.getMessage());
            fh.I(I, "set media file error:" + e2.getClass().getSimpleName());
            this.p.I(d.ERROR);
            Code(0, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int m() {
        MediaPlayer mediaPlayer;
        int duration;
        if (this.p.Code(d.END)) {
            return 0;
        }
        int n = n();
        if (!this.p.Code() || this.k) {
            return n;
        }
        try {
            synchronized (this.q) {
                mediaPlayer = this.D;
            }
            return (mediaPlayer == null || (duration = mediaPlayer.getDuration()) <= 0) ? n : duration;
        } catch (IllegalStateException unused) {
            fh.I(I, "getDuration IllegalStateException");
            return n;
        }
    }

    private int n() {
        int i;
        synchronized (this.r) {
            i = this.n;
        }
        return i;
    }

    public static /* synthetic */ int p(MediaPlayerAgent mediaPlayerAgent) {
        int i = mediaPlayerAgent.t;
        mediaPlayerAgent.t = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        CopyOnWriteArraySet<g> copyOnWriteArraySet = this.T;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() == 0) {
            return;
        }
        fh.V(I, "notifyRenderStart");
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.18
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.T.iterator();
                while (it.hasNext()) {
                    g gVar = (g) it.next();
                    if (gVar != null) {
                        gVar.Code();
                    }
                }
            }
        });
    }

    private void w() {
        if (this.y) {
            fh.V(I, "already muted, don't notify");
            return;
        }
        fh.V(I, "notifyMute");
        this.y = true;
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.26
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.P.iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    if (fVar != null) {
                        fVar.Code();
                    }
                }
            }
        });
    }

    private void x() {
        if (!this.y) {
            fh.V(I, "already unmuted, don't notify");
            return;
        }
        fh.V(I, "notifyUnmute");
        this.y = false;
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.27
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.P.iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    if (fVar != null) {
                        fVar.V();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        F(this.g);
        if (this.M.size() > 0) {
            V(this.ae);
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public int B() {
        MediaPlayer mediaPlayer;
        if (!this.p.Code(d.END) && !this.p.Code(d.ERROR) && !this.p.Code(d.IDLE)) {
            try {
                synchronized (this.q) {
                    mediaPlayer = this.D;
                }
                if (mediaPlayer != null) {
                    return mediaPlayer.getCurrentPosition();
                }
            } catch (IllegalStateException unused) {
                fh.I(I, "getCurrentPlayPosition IllegalStateException");
            }
        }
        return 0;
    }

    @com.huawei.openalliance.ad.annotations.b
    public b C() {
        return this.p;
    }

    @com.huawei.openalliance.ad.annotations.b
    public void L() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.11
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.r();
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void a() {
        synchronized (this.s) {
            try {
                int i = this.f - 1;
                this.f = i;
                if (i < 0) {
                    this.f = 0;
                }
                if (fh.Code()) {
                    fh.Code(I, "release - instanceRefCount: %d - agent: %s", Integer.valueOf(this.f), this);
                }
                if (this.f == 0) {
                    V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.31
                        @Override // java.lang.Runnable
                        public void run() {
                            MediaPlayerAgent.this.z();
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void c() {
        synchronized (this.s) {
            try {
                this.f++;
                if (fh.Code()) {
                    fh.Code(I, "acquire - instanceRefCount: %d - agent: %s", Integer.valueOf(this.f), this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public int d() {
        int i;
        synchronized (this.s) {
            i = this.f;
        }
        return i;
    }

    public void e() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.35
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.G();
            }
        });
    }

    public void finalize() {
        super.finalize();
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.32
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.z();
            }
        });
    }

    public String toString() {
        return "MediaPlayerAgent@" + Integer.toHexString(hashCode()) + " [" + bl.Code(this.h) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(final int i) {
        fh.V(I, "notifyMediaCompletion playTime: %d", Integer.valueOf(i));
        e();
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.15
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.M.iterator();
                while (it.hasNext()) {
                    MediaStateListener mediaStateListener = (MediaStateListener) it.next();
                    if (mediaStateListener != null) {
                        mediaStateListener.onMediaCompletion(MediaPlayerAgent.this, i);
                    }
                }
            }
        });
        e eVar = this.J;
        if (eVar != null) {
            eVar.Code(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(final int i) {
        if (this.i) {
            bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.16
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = MediaPlayerAgent.this.N.iterator();
                    while (it.hasNext()) {
                        com.huawei.openalliance.ad.media.listener.b bVar = (com.huawei.openalliance.ad.media.listener.b) it.next();
                        if (bVar != null) {
                            bVar.Code(i);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(final int i) {
        fh.V(I, "notifyDurationReady: %d", Integer.valueOf(i));
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.28
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.Q.iterator();
                while (it.hasNext()) {
                    com.huawei.openalliance.ad.media.listener.d dVar = (com.huawei.openalliance.ad.media.listener.d) it.next();
                    if (dVar != null) {
                        dVar.Code(i);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(final int i) {
        fh.V(I, "notifyMediaStart playTime: %d", Integer.valueOf(i));
        E();
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.21
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.M.iterator();
                while (it.hasNext()) {
                    MediaStateListener mediaStateListener = (MediaStateListener) it.next();
                    if (mediaStateListener != null) {
                        mediaStateListener.onMediaStart(MediaPlayerAgent.this, i);
                    }
                }
            }
        });
        e eVar = this.J;
        if (eVar != null) {
            eVar.Code();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"InlinedApi"})
    public void a(final int i) {
        fh.V(I, "notifyVideoPictureNotPlaying");
        if (i < -10000) {
            int i2 = this.G;
            if (i2 < 20) {
                this.G = i2 + 1;
                Code();
                V();
            } else {
                Code();
                this.ab.onError(f(), 805, i);
            }
        }
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.29
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.Q.iterator();
                while (it.hasNext()) {
                    com.huawei.openalliance.ad.media.listener.d dVar = (com.huawei.openalliance.ad.media.listener.d) it.next();
                    if (dVar != null) {
                        dVar.V(i);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        fh.V(I, "prepareInternal - current state: %s - agent: %s", this.p, this);
        if (this.p.Code(d.END)) {
            return;
        }
        fh.V(I, "prepareInternal - current state after set file: %s", this.p);
        if (this.p.Code(d.INITIALIZED)) {
            this.l = true;
            V(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.p.Code(d.END) || this.p.Code(d.ERROR) || this.p.Code(d.IDLE)) {
            return;
        }
        if (this.p.Code() || this.p.Code(d.PREPARING)) {
            try {
                MediaPlayer f = f();
                int currentPosition = f.getCurrentPosition();
                if (this.p.Code() && !this.k) {
                    f.stop();
                }
                if (this.p.Code(d.PLAYBACK_COMPLETED)) {
                    currentPosition = 0;
                }
                F(currentPosition);
                V(0, 0);
                this.p.I(d.INITIALIZED);
            } catch (IllegalStateException unused) {
                fh.I(I, "stop IllegalStateException");
                this.p.I(d.ERROR);
            }
        }
        this.m = 0;
        this.t = 0;
        v();
        F(this.g);
        fh.V(I, "stop - agent: %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        fh.V(I, "pauseInternal before State: %s - agent: %s", this.p, this);
        this.v = false;
        if (l()) {
            return;
        }
        try {
            MediaPlayer f = f();
            if (f.isPlaying()) {
                f.pause();
            }
            this.p.I(d.PAUSED);
            D(f.getCurrentPosition());
        } catch (IllegalStateException unused) {
            fh.I(I, "pause IllegalStateException");
            this.p.I(d.ERROR);
        }
        v();
        F(this.g);
        fh.V(I, "pause");
    }

    private boolean l() {
        return this.p.Code(d.END) || this.p.Code(d.ERROR) || this.p.Code(d.PAUSED) || this.p.Code(d.INITIALIZED) || this.p.Code(d.IDLE) || this.p.Code(d.PLAYBACK_COMPLETED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        MediaPlayer mediaPlayer;
        if (!this.p.Code()) {
            return false;
        }
        try {
            synchronized (this.q) {
                mediaPlayer = this.D;
            }
            if (mediaPlayer != null) {
                return mediaPlayer.isPlaying();
            }
            return false;
        } catch (IllegalStateException unused) {
            fh.I(I, "isPlaying IllegalStateException");
            return false;
        }
    }

    private Surface p() {
        WeakReference<Surface> weakReference = this.E;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.w = false;
        if (I(0.0f)) {
            w();
        }
        if (this.z == 1 && o()) {
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        this.w = false;
        if (I(1.0f)) {
            x();
        }
        if (this.z == 1 && o()) {
            E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (!this.j && this.i && this.N.size() > 0) {
            if (this.p.Code(d.PLAYING) || this.p.Code(d.PREPARING)) {
                fh.V(I, "notifyBufferingStart currentState: %s", this.p);
                this.j = true;
                bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.17
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it = MediaPlayerAgent.this.N.iterator();
                        while (it.hasNext()) {
                            com.huawei.openalliance.ad.media.listener.b bVar = (com.huawei.openalliance.ad.media.listener.b) it.next();
                            if (bVar != null) {
                                bVar.Code();
                            }
                        }
                    }
                });
            }
        }
    }

    private void u() {
        CopyOnWriteArraySet<com.huawei.openalliance.ad.media.listener.e> copyOnWriteArraySet = this.U;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() == 0) {
            return;
        }
        fh.V(I, "notify player release");
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.19
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.U.iterator();
                while (it.hasNext()) {
                    com.huawei.openalliance.ad.media.listener.e eVar = (com.huawei.openalliance.ad.media.listener.e) it.next();
                    if (eVar != null) {
                        eVar.Code();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (this.j && this.i) {
            this.j = false;
            fh.V(I, "notifyBufferingEnd currentState: %s", this.p);
            bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.20
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = MediaPlayerAgent.this.N.iterator();
                    while (it.hasNext()) {
                        com.huawei.openalliance.ad.media.listener.b bVar = (com.huawei.openalliance.ad.media.listener.b) it.next();
                        if (bVar != null) {
                            bVar.V();
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.media.MediaPlayer, android.media.MediaPlayer$OnVideoSizeChangedListener] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void z() {
        synchronized (this.q) {
            try {
                b bVar = this.p;
                d dVar = d.END;
                if (bVar.Code(dVar)) {
                    return;
                }
                this.p.I(dVar);
                fh.V(I, "release - agent: %s", this);
                V.V();
                A();
                MediaPlayer mediaPlayer = this.D;
                if (mediaPlayer != null) {
                    ?? r2 = 0;
                    r2 = 0;
                    try {
                        try {
                            mediaPlayer.setSurface(null);
                            this.D.setOnVideoSizeChangedListener(null);
                            this.D.release();
                            this.D = null;
                            fh.V(I, "release media player");
                            r2 = "release media player";
                        } catch (IllegalStateException unused) {
                            fh.I(I, "media player reset surface IllegalStateException");
                            this.D.setOnVideoSizeChangedListener(null);
                            this.D.release();
                            this.D = null;
                            fh.V(I, "release media player");
                            r2 = "release media player";
                        }
                        u();
                    } catch (Throwable th) {
                        this.D.setOnVideoSizeChangedListener(r2);
                        this.D.release();
                        this.D = r2;
                        fh.V(I, "release media player");
                        u();
                        throw th;
                    }
                }
                this.M.clear();
                this.N.clear();
                this.O.clear();
                this.P.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.2
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.j();
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void D() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.10
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.q();
            }
        });
    }

    public String F() {
        return this.h;
    }

    @com.huawei.openalliance.ad.annotations.b
    public void I() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.42
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.i();
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Z() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.4
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.k();
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void b() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.33
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.A();
            }
        });
    }

    private void D(final int i) {
        fh.V(I, "notifyMediaPause playTime: %d", Integer.valueOf(i));
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.24
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.M.iterator();
                while (it.hasNext()) {
                    MediaStateListener mediaStateListener = (MediaStateListener) it.next();
                    if (mediaStateListener != null) {
                        mediaStateListener.onMediaPause(MediaPlayerAgent.this, i);
                    }
                }
            }
        });
        e eVar = this.J;
        if (eVar != null) {
            eVar.V(i);
        }
    }

    private void F(final int i) {
        fh.V(I, "notifyMediaStop playTime: %d", Integer.valueOf(i));
        e();
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.22
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.M.iterator();
                while (it.hasNext()) {
                    MediaStateListener mediaStateListener = (MediaStateListener) it.next();
                    if (mediaStateListener != null) {
                        mediaStateListener.onMediaStop(MediaPlayerAgent.this, i);
                    }
                }
            }
        });
        e eVar = this.J;
        if (eVar != null) {
            eVar.Code(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(float f) {
        this.w = false;
        if (I(f)) {
            x();
        }
        if (this.z == 1 && o()) {
            E();
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(final float f) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.13
            @Override // java.lang.Runnable
            public void run() {
                fh.Code(MediaPlayerAgent.I, "setSoundVolume %f result: %s", Float.valueOf(f), Boolean.valueOf(MediaPlayerAgent.this.I(f)));
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void I(int i) {
        fh.Code(I, "setPreferStartPlayTime %s", Integer.valueOf(i));
        this.o = i;
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V() {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.40
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(String str) {
        V.Code(str);
    }

    private void S(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MediaPlayer f = f();
        if (Uri.parse(str).getScheme() != null) {
            cf cfVar = cf.FILE;
            if (str.startsWith(cfVar.toString())) {
                str = str.substring(cfVar.toString().length());
            } else {
                if (str.startsWith(cf.CONTENT.toString())) {
                    if (!Code(str, f)) {
                        fh.I(I, "set remote media fail");
                        throw new dw();
                    }
                    f.setVideoScalingMode(1);
                    this.p.I(d.INITIALIZED);
                }
                if (str.startsWith(cf.HTTP.toString()) || str.startsWith(cf.HTTPS.toString())) {
                    this.i = true;
                }
            }
        }
        f.setDataSource(str);
        f.setVideoScalingMode(1);
        this.p.I(d.INITIALIZED);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(int i) {
        Code(i, 0);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void I(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        if (onVideoSizeChangedListener == null) {
            return;
        }
        this.R.remove(onVideoSizeChangedListener);
    }

    public void V(final float f) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.37
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.Z(f);
            }
        });
    }

    public void Z(int i) {
        this.z = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(String str) {
        if (this.p.Code(d.END)) {
            return;
        }
        fh.Code(I, "setMediaFileUrl: %s", bl.Code(str));
        MediaPlayer f = f();
        try {
            if (this.p.Code()) {
                f.stop();
            }
        } catch (IllegalStateException unused) {
            fh.I(I, "setMediaFileUrl stop IllegalStateException");
        } catch (Throwable th) {
            fh.I(I, "setMediaFileUrl exception: %s", th.getClass().getSimpleName());
        }
        try {
            f.reset();
            this.p.I(d.IDLE);
        } catch (Throwable th2) {
            fh.I(I, "mediaPlayer reset exception: %s", th2.getClass().getSimpleName());
        }
        this.G = 0;
        this.h = str;
        if (TextUtils.isEmpty(str)) {
            fh.I(I, "media file url is empty");
            this.p.I(d.ERROR);
            throw new dw("media file url is empty");
        }
        try {
            S(str);
        } catch (Exception unused2) {
            fh.I(I, "setMediaFileUrl Exception");
            this.p.I(d.ERROR);
            throw new dw("setMediaFileUrl Exception");
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(int i, int i2) {
        MediaPlayer mediaPlayer;
        try {
            if (!this.p.Code() || this.k) {
                return;
            }
            synchronized (this.q) {
                mediaPlayer = this.D;
            }
            int m = (m() * i) / 100;
            V(mediaPlayer, m, i2);
            V(i, m);
        } catch (IllegalStateException unused) {
            fh.I(I, "seekTo IllegalStateException");
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public boolean S() {
        if (this.p.Code(d.END)) {
            return false;
        }
        return ((Boolean) be.Code(this.ad, 300L, Boolean.valueOf(this.p.Code(d.PLAYING)))).booleanValue();
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(int i) {
        synchronized (this.r) {
            this.n = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(final int i, final int i2, final int i3) {
        fh.V(I, "notifyError playTime: %d", Integer.valueOf(i));
        e();
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.25
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.O.iterator();
                while (it.hasNext()) {
                    com.huawei.openalliance.ad.media.listener.c cVar = (com.huawei.openalliance.ad.media.listener.c) it.next();
                    if (cVar != null) {
                        cVar.Code(MediaPlayerAgent.this, i, i2, i3);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(final int i, final int i2) {
        bj.Code(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.14
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaPlayerAgent.this.M.iterator();
                while (it.hasNext()) {
                    MediaStateListener mediaStateListener = (MediaStateListener) it.next();
                    if (mediaStateListener != null) {
                        mediaStateListener.onProgress(i, i2);
                    }
                }
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void I(com.huawei.openalliance.ad.media.listener.e eVar) {
        if (eVar == null) {
            return;
        }
        this.U.remove(eVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Z(final String str) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MediaPlayerAgent.this.C(str);
                } catch (dw e2) {
                    fh.Code(MediaPlayerAgent.I, "set media file error:%s", e2.getMessage());
                    fh.I(MediaPlayerAgent.I, "set media file error:" + e2.getClass().getSimpleName());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(long j, int i) {
        MediaPlayer mediaPlayer;
        try {
            fh.V(I, "seekToMillis " + j);
            if (this.p.Code()) {
                synchronized (this.q) {
                    mediaPlayer = this.D;
                }
                V(mediaPlayer, j, i);
                long m = m();
                if (m > 0) {
                    V((int) ((100 * j) / m), (int) j);
                }
            }
        } catch (IllegalStateException unused) {
            fh.I(I, "seekTo IllegalStateException");
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(final long j, final int i) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.6
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.V(j, i);
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void I(g gVar) {
        if (gVar == null) {
            return;
        }
        this.T.remove(gVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        V(onVideoSizeChangedListener);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void I(final String str) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.5
            @Override // java.lang.Runnable
            public void run() {
                String str2 = str;
                if (str2 == null || !TextUtils.equals(str2, MediaPlayerAgent.this.h)) {
                    return;
                }
                MediaPlayerAgent.this.k();
            }
        });
    }

    public void V(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        if (onVideoSizeChangedListener == null) {
            return;
        }
        this.R.add(onVideoSizeChangedListener);
    }

    private void Code(MediaPlayer mediaPlayer) {
        if (!this.k && (this.p.Code(d.PAUSED) || this.p.Code(d.PLAYBACK_COMPLETED) || this.p.Code(d.PREPARED))) {
            try {
                mediaPlayer.start();
                if (this.p.Code(d.PREPARED)) {
                    mediaPlayer.seekTo(this.o, 3);
                }
                int currentPosition = this.p.Code(d.PLAYBACK_COMPLETED) ? 0 : mediaPlayer.getCurrentPosition();
                this.p.I(d.PLAYING);
                S(currentPosition);
                y();
                return;
            } catch (IllegalStateException unused) {
                fh.I(I, "play - start IllegalStateException");
                this.p.I(d.ERROR);
                Code(mediaPlayer.getCurrentPosition(), -100, 0);
                v();
                return;
            }
        }
        try {
            C(this.h);
            if (this.p.Code(d.INITIALIZED)) {
                V(true);
            }
        } catch (dw e2) {
            fh.Code(I, "set media file error:%s", e2.getMessage());
            fh.I(I, "set media file error:" + e2.getClass().getSimpleName());
            this.p.I(d.ERROR);
            Code(0, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I(float f) {
        if (this.p.Code(d.END)) {
            return false;
        }
        try {
            f().setVolume(f, f);
            return true;
        } catch (IllegalStateException unused) {
            fh.I(I, "mute IllegalStateException");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(MediaPlayer mediaPlayer, long j, int i) {
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(j, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(MediaPlayer mediaPlayer, int i, int i2) {
        Iterator<MediaPlayer.OnVideoSizeChangedListener> it = this.R.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(mediaPlayer, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(Surface surface) {
        String str;
        if (this.p.Code(d.END)) {
            return;
        }
        if (surface != null && !surface.isValid()) {
            fh.I(I, "setSurfaceInternal - surface is invalid");
            return;
        }
        if (surface == p()) {
            fh.V(I, "setSurfaceInternal - pass-in surface is the same as currentSurface");
            return;
        }
        this.E = new WeakReference<>(surface);
        try {
            fh.V(I, "setSurfaceInternal");
            f().setSurface(surface);
        } catch (IllegalArgumentException unused) {
            str = "setSurface IllegalArgumentException";
            fh.I(I, str);
        } catch (IllegalStateException unused2) {
            str = "setSurface IllegalStateException";
            fh.I(I, str);
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(final Surface surface) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.9
            @Override // java.lang.Runnable
            public void run() {
                MediaPlayerAgent.this.V(surface);
            }
        });
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(MediaStateListener mediaStateListener) {
        if (mediaStateListener == null) {
            return;
        }
        this.M.remove(mediaStateListener);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(com.huawei.openalliance.ad.media.listener.b bVar) {
        if (bVar == null) {
            return;
        }
        this.N.remove(bVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(com.huawei.openalliance.ad.media.listener.c cVar) {
        if (cVar == null) {
            return;
        }
        this.O.remove(cVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(com.huawei.openalliance.ad.media.listener.d dVar) {
        if (dVar == null) {
            return;
        }
        this.Q.remove(dVar);
    }

    public void V(com.huawei.openalliance.ad.media.listener.e eVar) {
        if (eVar == null) {
            return;
        }
        this.U.add(eVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(f fVar) {
        if (fVar == null) {
            return;
        }
        this.P.remove(fVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(MediaStateListener mediaStateListener) {
        if (mediaStateListener == null) {
            return;
        }
        this.M.add(mediaStateListener);
    }

    public void V(g gVar) {
        if (gVar == null) {
            return;
        }
        this.T.add(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(Runnable runnable) {
        V.Code(runnable);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(com.huawei.openalliance.ad.media.listener.b bVar) {
        if (bVar == null) {
            return;
        }
        this.N.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void V(Runnable runnable, String str, long j) {
        V.Code(runnable, str, j);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(com.huawei.openalliance.ad.media.listener.c cVar) {
        if (cVar == null) {
            return;
        }
        this.O.add(cVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(com.huawei.openalliance.ad.media.listener.d dVar) {
        if (dVar == null) {
            return;
        }
        this.Q.add(dVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void V(final String str) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.3
            @Override // java.lang.Runnable
            public void run() {
                String str2 = str;
                if (str2 == null || !TextUtils.equals(str2, MediaPlayerAgent.this.h)) {
                    return;
                }
                MediaPlayerAgent.this.j();
            }
        });
    }

    private void V(boolean z) {
        if (this.p.Code(d.END)) {
            return;
        }
        try {
            fh.V(I, "prepareMediaPlayer");
            this.p.I(d.PREPARING);
            this.k = true;
            f().prepareAsync();
            if (z) {
                s();
            }
        } catch (IllegalStateException unused) {
            fh.I(I, "prepareMediaPlayer IllegalStateException");
            this.p.I(d.ERROR);
            Code(0, -1, -1);
        }
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(com.huawei.openalliance.ad.media.listener.e eVar) {
        V(eVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(f fVar) {
        if (fVar == null) {
            return;
        }
        this.P.add(fVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(g gVar) {
        V(gVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(h hVar) {
        if (this.J == null) {
            this.J = new e(this.K);
        }
        this.J.Code(hVar);
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(final String str) {
        V(new Runnable() { // from class: com.huawei.openalliance.ad.media.MediaPlayerAgent.41
            @Override // java.lang.Runnable
            public void run() {
                String str2 = str;
                if (str2 == null || !TextUtils.equals(str2, MediaPlayerAgent.this.h)) {
                    fh.V(MediaPlayerAgent.I, "playWhenUrlMatchs - url not match");
                } else {
                    MediaPlayerAgent.this.g();
                }
            }
        });
    }

    public void Code(boolean z) {
        this.H = z;
    }

    public boolean Code(String str, MediaPlayer mediaPlayer) {
        AssetFileDescriptor openTypedAssetFileDescriptor = this.K.getContentResolver().openTypedAssetFileDescriptor(Uri.parse(str), "*/*", null);
        if (openTypedAssetFileDescriptor == null) {
            bb.Code(openTypedAssetFileDescriptor);
            return false;
        }
        try {
            if (openTypedAssetFileDescriptor.getDeclaredLength() < 0) {
                mediaPlayer.setDataSource(openTypedAssetFileDescriptor.getFileDescriptor());
            } else {
                mediaPlayer.setDataSource(openTypedAssetFileDescriptor.getFileDescriptor(), openTypedAssetFileDescriptor.getStartOffset(), openTypedAssetFileDescriptor.getDeclaredLength());
            }
            bb.Code(openTypedAssetFileDescriptor);
            return true;
        } catch (Throwable th) {
            bb.Code(openTypedAssetFileDescriptor);
            throw th;
        }
    }
}
