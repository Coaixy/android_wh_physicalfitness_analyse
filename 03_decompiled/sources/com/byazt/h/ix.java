package com.byazt.h;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.byazt.hd.ax;
import com.byazt.o.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.RequiresApi;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_PROCESS_TIMER, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix extends com.byazt.h.st {
    public Surface eb;
    public final android.media.MediaPlayer ix;
    public com.byazt.z.st k;
    public final st l;
    public volatile boolean mi;
    public final Object re;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_PROCESS_TIMER, 29})
    public static class st implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        public final WeakReference<ix> st;

        public st(ix ixVar) {
            this.st = new WeakReference<>(ixVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(android.media.MediaPlayer mediaPlayer, int i) {
            try {
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    ixVar.st(i);
                }
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onBufferingUpdate error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(android.media.MediaPlayer mediaPlayer) {
            try {
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    ixVar.l();
                }
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onCompletion error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(android.media.MediaPlayer mediaPlayer, int i, int i2) {
            try {
                com.byazt.k.l.st("CSJ_VIDEO", "onError: ", Integer.valueOf(i), Integer.valueOf(i2));
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    if (ixVar.st(i, i2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onError error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(android.media.MediaPlayer mediaPlayer, int i, int i2) {
            try {
                com.byazt.k.l.st("CSJ_VIDEO", "onInfo: ");
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    if (ixVar.ix(i, i2)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onInfo error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(android.media.MediaPlayer mediaPlayer) {
            try {
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    ixVar.ix();
                }
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onPrepared error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(android.media.MediaPlayer mediaPlayer) {
            try {
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    ixVar.k();
                }
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onSeekComplete error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(android.media.MediaPlayer mediaPlayer, int i, int i2) {
            try {
                ix ixVar = this.st.get();
                if (ixVar != null) {
                    ixVar.st(i, i2, 1, 1);
                }
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onVideoSizeChanged error: ", th);
            }
        }
    }

    public ix() {
        android.media.MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.re = obj;
        synchronized (obj) {
            mediaPlayer = new android.media.MediaPlayer();
            this.ix = mediaPlayer;
        }
        st(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable th) {
            com.byazt.k.l.l("CSJ_VIDEO", "setAudioStreamType error: ", th);
        }
        this.l = new st(this);
        iy();
    }

    private void e() {
        com.byazt.z.st stVar = this.k;
        if (stVar != null) {
            try {
                stVar.close();
            } catch (Throwable th) {
                com.byazt.k.l.l("CSJ_VIDEO", "releaseMediaDataSource error: ", th);
            }
            this.k = null;
        }
    }

    private void f() {
        try {
            Surface surface = this.eb;
            if (surface != null) {
                surface.release();
                this.eb = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void iy() {
        this.ix.setOnPreparedListener(this.l);
        this.ix.setOnBufferingUpdateListener(this.l);
        this.ix.setOnCompletionListener(this.l);
        this.ix.setOnSeekCompleteListener(this.l);
        this.ix.setOnVideoSizeChangedListener(this.l);
        this.ix.setOnErrorListener(this.l);
        this.ix.setOnInfoListener(this.l);
    }

    private void st(android.media.MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object newInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.byazt.fo.ix.getContext(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(newInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, newInstance, null);
            } catch (Throwable th) {
                try {
                    com.byazt.k.l.l("CSJ_VIDEO", "subtitleInstance error: ", th);
                } finally {
                    declaredField.setAccessible(false);
                }
            }
        } catch (Throwable th2) {
            com.byazt.k.l.l("CSJ_VIDEO", "setSubtitleController error: ", th2);
        }
    }

    @Override // com.byazt.h.l
    public int ax() {
        android.media.MediaPlayer mediaPlayer = this.ix;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.byazt.h.l
    public void dm() {
        android.media.MediaPlayer mediaPlayer = this.ix;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.byazt.h.l
    public void eb() throws Throwable {
        this.ix.start();
    }

    @Override // com.byazt.h.l
    public boolean ek() {
        android.media.MediaPlayer mediaPlayer = this.ix;
        if (mediaPlayer != null) {
            return mediaPlayer.isLooping();
        }
        return false;
    }

    public void finalize() throws Throwable {
        super.finalize();
        f();
    }

    @Override // com.byazt.h.l
    public void ix(boolean z) throws Throwable {
        this.ix.setScreenOnWhilePlaying(z);
    }

    @Override // com.byazt.h.l
    public void k(boolean z) throws Throwable {
        android.media.MediaPlayer mediaPlayer = this.ix;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.byazt.h.l
    public void l(boolean z) throws Throwable {
        this.ix.setLooping(z);
    }

    @Override // com.byazt.h.l
    public long lg() {
        try {
            return this.ix.getCurrentPosition();
        } catch (Throwable th) {
            com.byazt.k.l.l("CSJ_VIDEO", "getCurrentPosition error: ", th);
            return 0L;
        }
    }

    @Override // com.byazt.h.l
    public long m() {
        try {
            return this.ix.getDuration();
        } catch (Throwable th) {
            com.byazt.k.l.l("CSJ_VIDEO", "getDuration error: ", th);
            return 0L;
        }
    }

    @Override // com.byazt.h.l
    public void mi() throws Throwable {
        this.ix.pause();
    }

    @Override // com.byazt.h.l
    public void re() throws Throwable {
        this.ix.stop();
    }

    @Override // com.byazt.h.l
    public void sl() throws Throwable {
        try {
            this.ix.reset();
        } catch (Throwable th) {
            com.byazt.k.l.l("CSJ_VIDEO", "reset error: ", th);
        }
        e();
        st();
        iy();
    }

    @Override // com.byazt.h.l
    public int t() {
        android.media.MediaPlayer mediaPlayer = this.ix;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.byazt.h.l
    public void v() throws Throwable {
        synchronized (this.re) {
            try {
                if (!this.mi) {
                    this.ix.release();
                    this.mi = true;
                    f();
                    e();
                    st();
                    iy();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.h.l
    public void eb(boolean z) {
        try {
            android.media.MediaPlayer mediaPlayer = this.ix;
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(z);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // com.byazt.h.l
    public void st(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.re) {
            try {
                if (!this.mi && surfaceHolder != null && surfaceHolder.getSurface() != null && this.st) {
                    this.ix.setDisplay(surfaceHolder);
                }
            } finally {
            }
        }
    }

    @Override // com.byazt.h.l
    @TargetApi(14)
    public void st(Surface surface) {
        f();
        this.eb = surface;
        this.ix.setSurface(surface);
    }

    @Override // com.byazt.h.l
    @RequiresApi(api = 23)
    public void st(com.byazt.fo.st stVar) throws Throwable {
        this.ix.setPlaybackParams(this.ix.getPlaybackParams().setSpeed(stVar.st()));
    }

    @Override // com.byazt.h.l
    public void st(String str) throws Throwable {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.ix.setDataSource(parse.getPath());
        } else {
            this.ix.setDataSource(str);
        }
    }

    @Override // com.byazt.h.l
    public void st(FileDescriptor fileDescriptor) throws Throwable {
        this.ix.setDataSource(fileDescriptor);
    }

    @Override // com.byazt.h.l
    @RequiresApi(api = 23)
    public synchronized void st(re reVar, com.byazt.o.ix ixVar) {
        this.k = com.byazt.z.st.st(com.byazt.fo.ix.getContext(), ixVar, reVar);
        com.byazt.e.l.st(reVar);
        this.ix.setDataSource(this.k);
    }

    @Override // com.byazt.h.l
    public void st(long j, int i) throws Throwable {
        if (i == 0) {
            this.ix.seekTo((int) j, 0);
            return;
        }
        if (i == 1) {
            this.ix.seekTo((int) j, 1);
            return;
        }
        if (i == 2) {
            this.ix.seekTo((int) j, 2);
        } else if (i != 3) {
            this.ix.seekTo((int) j);
        } else {
            this.ix.seekTo((int) j, 3);
        }
    }
}
