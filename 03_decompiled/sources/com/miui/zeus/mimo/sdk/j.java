package com.miui.zeus.mimo.sdk;

import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.comp.videoplayer.PlayException;
import com.miui.zeus.comp.videoplayer.PlayState;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j extends com.miui.zeus.mimo.sdk.g {

    /* renamed from: a, reason: collision with root package name */
    public MediaPlayer f6743a = null;
    public Surface b = null;
    public boolean c = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.this.f6743a.reset();
                j.this.f6743a.release();
            } catch (Exception | OutOfMemoryError e) {
                StringBuilder sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{14, 7, 83, 95, 3, 65, 17, 9, 83, 73, 82, Ascii.DC4, 67, 16, 82, 90, 7, 0, Ascii.DC2, 0, Ascii.DC2, 85, 69, Ascii.DC4, 12, 16, Ascii.ETB}, "cb76ba"));
                sb.append(e.getMessage());
                ijiami_1011.s.s.s.d(new byte[]{99, 77, 75, 17, 93, 93, 49, 9, 83, 73, 82, Ascii.DC4}, "048e80");
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer = j.this.f6743a;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map f6746a;
        public final /* synthetic */ String b;

        public c(Map map, String str) {
            this.f6746a = map;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.this.f6743a.reset();
                Map map = this.f6746a;
                if (map == null || map.isEmpty()) {
                    j.this.f6743a.setDataSource(this.b);
                } else {
                    j jVar = j.this;
                    jVar.f6743a.setDataSource(jVar.mContext, Uri.parse(this.b), this.f6746a);
                }
                j.this.f6743a.prepareAsync();
            } catch (Exception e) {
                e = e;
                j.a(j.this, e);
            } catch (OutOfMemoryError e2) {
                e = e2;
                j.a(j.this, e);
            }
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6747a;

        public d(boolean z) {
            this.f6747a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                float f = this.f6747a ? 0.0f : 1.0f;
                j.this.f6743a.setVolume(f, f);
            } catch (Exception | OutOfMemoryError e) {
                j.a(j.this, e);
            }
        }
    }

    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6748a;

        public e(boolean z) {
            this.f6748a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.this.f6743a.setLooping(this.f6748a);
            } catch (Exception | OutOfMemoryError e) {
                j.a(j.this, e);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (j.a(j.this)) {
                    return;
                }
                j.this.f6743a.start();
            } catch (Exception | OutOfMemoryError e) {
                j.a(j.this, e);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (j.a(j.this)) {
                    j.this.f6743a.pause();
                }
            } catch (Exception | OutOfMemoryError e) {
                j.a(j.this, e);
            }
        }
    }

    public class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6751a;

        public h(int i) {
            this.f6751a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (j.a(j.this)) {
                    j.this.f6743a.seekTo(this.f6751a);
                }
            } catch (Exception | OutOfMemoryError e) {
                j.a(j.this, e);
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.this.f6743a.stop();
            } catch (Exception | OutOfMemoryError e) {
                StringBuilder sb = new StringBuilder();
                sb.append(ijiami_1011.s.s.s.d(new byte[]{8, 7, 93, 92, 3, 68, 17, 9, 83, 73, 82, Ascii.DC4, 69, 17, 77, 90, Ascii.DC2, 68, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 70}, "eb95bd"));
                sb.append(e.getMessage());
                ijiami_1011.s.s.s.d(new byte[]{50, Ascii.CAN, 17, SignedBytes.MAX_POWER_OF_TWO, 93, 11, 49, 9, 83, 73, 82, Ascii.DC4}, "aab48f");
            }
        }
    }

    /* renamed from: com.miui.zeus.mimo.sdk.j$j, reason: collision with other inner class name */
    public class RunnableC0832j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6753a;

        public RunnableC0832j(boolean z) {
            this.f6753a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.this.f6743a.setScreenOnWhilePlaying(this.f6753a);
            } catch (Exception | OutOfMemoryError e) {
                j.a(j.this, e);
            }
        }
    }

    public static class k {

        /* renamed from: a, reason: collision with root package name */
        public static ExecutorService f6754a = Executors.newSingleThreadExecutor();
    }

    public j() {
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(MediaPlayer mediaPlayer) {
        updateState(PlayState.ENDED);
        notifyOnFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(MediaPlayer mediaPlayer, int i2, int i3) {
        if (i2 == 3) {
            notifyOnFirstFrameRendered();
        } else if (i2 == 701) {
            notifyOnLoadingChanged(true);
        } else if (i2 == 702) {
            notifyOnLoadingChanged(false);
        }
        return true;
    }

    public final void a() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f6743a = mediaPlayer;
        mediaPlayer.setAudioStreamType(3);
        this.f6743a.setOnPreparedListener(j$$Lambda$1.lambdaFactory$(this));
        this.f6743a.setOnCompletionListener(j$$Lambda$2.lambdaFactory$(this));
        this.f6743a.setOnErrorListener(j$$Lambda$3.lambdaFactory$(this));
        this.f6743a.setOnVideoSizeChangedListener(j$$Lambda$4.lambdaFactory$(this));
        this.f6743a.setOnInfoListener(j$$Lambda$5.lambdaFactory$(this));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public long getCurrentPosition() {
        if (this.f6743a == null || !this.mIsPrepared) {
            return 0L;
        }
        return r0.getCurrentPosition();
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public long getDuration() {
        if (this.f6743a == null || !this.mIsPrepared) {
            return -1L;
        }
        return r0.getDuration();
    }

    @Override // com.miui.zeus.mimo.sdk.g, com.miui.zeus.mimo.sdk.i
    public void open(String str, Map<String, String> map) {
        this.mIsPrepared = false;
        this.c = false;
        k.f6754a.submit(new c(map, str));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void pause() {
        this.c = false;
        if (this.mState == PlayState.PLAYING) {
            updateState(PlayState.PAUSED);
        }
        k.f6754a.submit(new g());
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void release() {
        this.c = false;
        updateState(PlayState.IDLE);
        k.f6754a.submit(new i());
        this.mIsMute = false;
        this.mIsPrepared = false;
        this.mIsLooping = false;
        k.f6754a.submit(new a());
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void seekTo(int i2) {
        k.f6754a.submit(new h(i2));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setLooping(boolean z) {
        this.mIsLooping = z;
        k.f6754a.submit(new e(z));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setMute(boolean z) {
        this.mIsMute = z;
        k.f6754a.submit(new d(z));
    }

    @Override // com.miui.zeus.mimo.sdk.g, com.miui.zeus.mimo.sdk.i
    public void setScreenOnWhilePlaying(boolean z) {
        k.f6754a.submit(new RunnableC0832j(z));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setSurface(Surface surface) {
        this.b = surface;
        try {
            this.f6743a.setSurface(surface);
        } catch (Exception e2) {
            StringBuilder sb = new StringBuilder();
            sb.append(ijiami_1011.s.s.s.d(new byte[]{84, 87, 93, 8, 0, 66, 17, 9, 83, 73, 82, Ascii.DC4, Ascii.EM, 65, 92, Ascii.NAK, 50, Ascii.ETB, 19, 3, 83, 83, 82, 70, 92, SignedBytes.MAX_POWER_OF_TWO, 75, 14, 19, 66}, "929aab"));
            sb.append(e2.getMessage());
            ijiami_1011.s.s.s.d(new byte[]{49, SignedBytes.MAX_POWER_OF_TWO, 69, Ascii.NAK, 83, 15, 49, 9, 83, 73, 82, Ascii.DC4}, "b96a6b");
        }
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void start() {
        ijiami_1011.s.s.s.d(new byte[]{98, Ascii.FS, 65, 70, 3, 88, 49, 9, 83, 73, 82, Ascii.DC4}, "1e22f5");
        ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 67, 0, 66, 17, 67, 17, 9, 83, 73}, "e7a0ec");
        this.c = true;
        if (this.mIsPrepared || this.mState == PlayState.PAUSED) {
            updateState(PlayState.PLAYING);
            k.f6754a.submit(new f());
        }
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void stop() {
        this.c = false;
        updateState(PlayState.IDLE);
        k.f6754a.submit(new i());
    }

    public static void a(j jVar, Throwable th) {
        jVar.getClass();
        jVar.notifyOnError(th instanceof OutOfMemoryError ? PlayException.createForOutOfMemoryError((OutOfMemoryError) th) : th instanceof IOException ? PlayException.createForSource(th) : PlayException.createForUnexpected(th), 1, 0);
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{94, 80, 87, 91, 84, 66, 17, 9, 83, 73, 82, Ascii.DC4, 19, 80, 65, SignedBytes.MAX_POWER_OF_TWO, 90, 16, 65}, "35325b"));
        sb.append(th.getMessage());
        ijiami_1011.s.s.s.d(new byte[]{100, 79, 65, 67, 6, 8, 49, 9, 83, 73, 82, Ascii.DC4}, "7627ce");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(MediaPlayer mediaPlayer, int i2, int i3) {
        notifyOnVideoSizeChanged(i2, i3);
    }

    public static boolean a(j jVar) {
        MediaPlayer mediaPlayer = jVar.f6743a;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MediaPlayer mediaPlayer) {
        this.mIsPrepared = true;
        if (this.c) {
            updateState(PlayState.PLAYING);
            k.f6754a.submit(new b());
        } else {
            updateState(PlayState.PAUSED);
        }
        notifyOnPrepared();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(MediaPlayer mediaPlayer, int i2, int i3) {
        PlayException createForSource;
        updateState(PlayState.ERROR);
        if (i3 == -1004 || i3 == -1007 || i3 == -1010) {
            createForSource = PlayException.createForSource(null);
        } else {
            createForSource = i3 == -110 ? PlayException.createForTimeout(null) : PlayException.createForUnexpected(null);
        }
        notifyOnError(createForSource, i2, i3);
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{95, 93, 1, 12, 87, 17, 17, 9, 83, 73, 82, Ascii.DC4, Ascii.DC2, 93, Ascii.ETB, Ascii.ETB, 89, 67, 65, 62}, "28ee61"));
        sb.append(i2);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{70, 74, 67}, "ffc46b"));
        sb.append(i3);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{107}, "654b3e"));
        ijiami_1011.s.s.s.d(new byte[]{49, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 77, 87, 92, 49, 9, 83, 73, 82, Ascii.DC4}, "b9a921");
        return true;
    }
}
