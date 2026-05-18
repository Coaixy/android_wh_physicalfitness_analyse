package com.miui.zeus.comp.zeusplayer.xiaomiplayer;

import android.content.Context;
import android.view.Surface;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.comp.videoplayer.PlayException;
import com.miui.zeus.comp.videoplayer.PlayState;
import com.miui.zeus.mimo.sdk.a9;
import com.miui.zeus.mimo.sdk.b9;
import com.miui.zeus.mimo.sdk.c9;
import com.miui.zeus.mimo.sdk.d9;
import com.miui.zeus.mimo.sdk.e9;
import com.miui.zeus.mimo.sdk.f9;
import com.miui.zeus.mimo.sdk.g9;
import ijiami_1011.s.s.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.videolan.libvlc.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ZeusMediaXiaoMiPlayer extends com.miui.zeus.mimo.sdk.g {
    private static final String LOG_TAG = s.d(new byte[]{105, 81, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 41, 3, 5, 12, 83, 104, 94, 7, 92, 121, 92, 99, 8, 7, Ascii.CAN, 0, SignedBytes.MAX_POWER_OF_TWO}, "3453df");
    private int mSessionId;
    private f9 mMediaPlayer = null;
    private Surface mSurface = null;
    public boolean mPlayWhenReady = false;

    public class a implements d9 {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer;
            try {
                if (!ZeusMediaXiaoMiPlayer.this.isPlayerPlaying() || (mediaPlayer = ZeusMediaXiaoMiPlayer.this.mMediaPlayer.k) == null) {
                    return;
                }
                mediaPlayer.pause();
            } catch (Throwable th) {
                ZeusMediaXiaoMiPlayer.this.onPlayerException(th);
            }
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f6515a;

        public c(int i) {
            this.f6515a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ZeusMediaXiaoMiPlayer.this.isPlayerPlaying()) {
                    ZeusMediaXiaoMiPlayer.this.mMediaPlayer.a(this.f6515a);
                }
            } catch (Throwable th) {
                ZeusMediaXiaoMiPlayer.this.onPlayerException(th);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f9 f9Var = ZeusMediaXiaoMiPlayer.this.mMediaPlayer;
                MediaPlayer mediaPlayer = f9Var.k;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
                f9Var.M = false;
            } catch (Throwable unused) {
            }
        }
    }

    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6517a;

        public e(boolean z) {
            this.f6517a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ZeusMediaXiaoMiPlayer.this.mMediaPlayer.getClass();
            } catch (Throwable unused) {
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f9 f9Var = ZeusMediaXiaoMiPlayer.this.mMediaPlayer;
                f9Var.K = true;
                if (f9Var.k != null) {
                    f9Var.b();
                    f9Var.f = null;
                }
                f9Var.K = false;
                f9 f9Var2 = ZeusMediaXiaoMiPlayer.this.mMediaPlayer;
                if (f9Var2.k != null) {
                    f9Var2.b();
                    f9Var2.a();
                    f9Var2.m = null;
                    f9Var2.f = null;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class g implements a9 {
        public g() {
        }
    }

    public class h implements b9 {
        public h() {
        }
    }

    public class i implements e9 {
        public i() {
        }
    }

    public class j implements c9 {
        public j() {
        }
    }

    public class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Map f6523a;
        public final /* synthetic */ String b;

        public k(Map map, String str) {
            this.f6523a = map;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HashMap hashMap = new HashMap();
                Map map = this.f6523a;
                if (map != null) {
                    hashMap.putAll(map);
                }
                hashMap.put(s.d(new byte[]{Ascii.NAK, 67, 1, 71, 2, SignedBytes.MAX_POWER_OF_TWO, 4, 72, 66, 81, 66, Ascii.NAK, 0, 85}, "e1d7c2"), s.d(new byte[]{5}, "40875a"));
                hashMap.put(s.d(new byte[]{70, 84, 70, Ascii.SYN, 82, Ascii.RS, 0, 3, 70, 85, 69, 75, 83, 90, 85}, "653e73"), s.d(new byte[]{9}, "8ba942"));
                ZeusMediaXiaoMiPlayer.this.mMediaPlayer.a(this.b, hashMap);
                ZeusMediaXiaoMiPlayer.this.mMediaPlayer.g();
            } catch (Throwable th) {
                ZeusMediaXiaoMiPlayer.this.onPlayerException(th);
            }
        }
    }

    public class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6524a;

        public l(boolean z) {
            this.f6524a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                float f = this.f6524a ? 0.0f : 1.0f;
                ZeusMediaXiaoMiPlayer.this.mMediaPlayer.a(f, f);
            } catch (Throwable th) {
                ZeusMediaXiaoMiPlayer.this.onPlayerException(th);
            }
        }
    }

    public class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6525a;

        public m(boolean z) {
            this.f6525a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f9 f9Var = ZeusMediaXiaoMiPlayer.this.mMediaPlayer;
                boolean z = this.f6525a;
                MediaPlayer mediaPlayer = f9Var.k;
                if (mediaPlayer != null) {
                    mediaPlayer.setLooping(z);
                }
            } catch (Exception | OutOfMemoryError e) {
                ZeusMediaXiaoMiPlayer.this.onPlayerException(e);
            }
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (ZeusMediaXiaoMiPlayer.this.isPlayerPlaying()) {
                    return;
                }
                ZeusMediaXiaoMiPlayer.this.mMediaPlayer.j();
            } catch (Throwable th) {
                ZeusMediaXiaoMiPlayer.this.onPlayerException(th);
            }
        }
    }

    public static class o {

        /* renamed from: a, reason: collision with root package name */
        public static ExecutorService f6527a = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncCall(Runnable runnable) {
        o.f6527a.submit(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PlayException getPlayException(int i2) {
        return (i2 == -1004 || i2 == -1007 || i2 == -1010) ? PlayException.createForSource(null) : i2 == -110 ? PlayException.createForTimeout(null) : PlayException.createForUnexpected(null);
    }

    private void initPlayer(Context context) {
        f9 f9Var = new f9(context);
        this.mMediaPlayer = f9Var;
        f9Var.f7002a = new a();
        f9Var.b = new g();
        f9Var.d = new h();
        f9Var.c = new i();
        f9Var.e = new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlayerPlaying() {
        f9 f9Var = this.mMediaPlayer;
        return f9Var != null && f9Var.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPlayerException(Throwable th) {
        notifyOnError(getPlayException(th), 1, 0);
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public long getCurrentPosition() {
        f9 f9Var = this.mMediaPlayer;
        if (f9Var == null || !this.mIsPrepared) {
            return 0L;
        }
        return f9Var.c();
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public long getDuration() {
        f9 f9Var = this.mMediaPlayer;
        if (f9Var == null || !this.mIsPrepared) {
            return -1L;
        }
        return f9Var.d();
    }

    public boolean hasAudioTrack() {
        g9[] g9VarArr;
        MediaPlayer.TrackDescription[] spuTracks;
        MediaPlayer.TrackDescription[] audioTracks;
        MediaPlayer.TrackDescription[] videoTracks;
        f9 f9Var = this.mMediaPlayer;
        if (f9Var != null) {
            if (f9Var.k == null) {
                g9VarArr = null;
            } else {
                ArrayList arrayList = new ArrayList();
                if (f9Var.k.getVideoTracksCount() > 0 && (videoTracks = f9Var.k.getVideoTracks()) != null) {
                    for (MediaPlayer.TrackDescription trackDescription : videoTracks) {
                        if (trackDescription.id >= 0) {
                            f9.a aVar = new f9.a();
                            trackDescription.name.isEmpty();
                            aVar.f6715a = 1;
                            arrayList.add(aVar);
                        }
                    }
                }
                if (f9Var.k.getAudioTracksCount() > 0 && (audioTracks = f9Var.k.getAudioTracks()) != null) {
                    for (MediaPlayer.TrackDescription trackDescription2 : audioTracks) {
                        if (trackDescription2.id >= 0) {
                            f9.a aVar2 = new f9.a();
                            trackDescription2.name.isEmpty();
                            aVar2.f6715a = 2;
                            arrayList.add(aVar2);
                        }
                    }
                }
                if (f9Var.k.getSpuTracksCount() > 0 && (spuTracks = f9Var.k.getSpuTracks()) != null) {
                    for (MediaPlayer.TrackDescription trackDescription3 : spuTracks) {
                        if (trackDescription3.id >= 0) {
                            f9.a aVar3 = new f9.a();
                            trackDescription3.name.isEmpty();
                            aVar3.f6715a = 3;
                            arrayList.add(aVar3);
                        }
                    }
                }
                g9VarArr = (g9[]) arrayList.toArray(new f9.a[arrayList.size()]);
            }
            if (g9VarArr != null && g9VarArr.length > 0) {
                for (g9 g9Var : g9VarArr) {
                    if (g9Var.a() == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void open(String str) {
        open(str, null);
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void pause() {
        this.mPlayWhenReady = false;
        if (this.mState == PlayState.PLAYING) {
            updateState(PlayState.PAUSED);
        }
        asyncCall(new b());
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void release() {
        stop();
        this.mIsMute = false;
        this.mIsPrepared = false;
        asyncCall(new f());
    }

    public void resume() {
        start();
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void seekTo(int i2) {
        asyncCall(new c(i2));
    }

    @Override // com.miui.zeus.mimo.sdk.g
    public void setContext(Context context) {
        super.setContext(context);
        initPlayer(context);
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setLooping(boolean z) {
        try {
            this.mIsLooping = z;
            asyncCall(new m(z));
        } catch (Throwable th) {
            onPlayerException(th);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setMute(boolean z) {
        this.mIsMute = z;
        asyncCall(new l(z));
    }

    @Override // com.miui.zeus.mimo.sdk.g, com.miui.zeus.mimo.sdk.i
    public void setScreenOnWhilePlaying(boolean z) {
        asyncCall(new e(z));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        try {
            this.mMediaPlayer.a(surface);
        } catch (Exception unused) {
        }
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void start() {
        this.mPlayWhenReady = true;
        if (this.mIsPrepared || this.mState == PlayState.PAUSED) {
            updateState(PlayState.PLAYING);
            asyncCall(new n());
        }
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void stop() {
        this.mPlayWhenReady = false;
        updateState(PlayState.IDLE);
        asyncCall(new d());
    }

    private PlayException getPlayException(Throwable th) {
        return th instanceof OutOfMemoryError ? PlayException.createForOutOfMemoryError((OutOfMemoryError) th) : th instanceof IOException ? PlayException.createForSource(th) : PlayException.createForUnexpected(th);
    }

    @Override // com.miui.zeus.mimo.sdk.g, com.miui.zeus.mimo.sdk.i
    public void open(String str, Map<String, String> map) {
        this.mIsPrepared = false;
        this.mPlayWhenReady = false;
        asyncCall(new k(map, str));
    }
}
