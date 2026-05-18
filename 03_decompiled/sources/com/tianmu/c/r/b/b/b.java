package com.tianmu.c.r.b.b;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends com.tianmu.c.r.b.b.a implements MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {
    protected MediaPlayer b;
    private int c;
    protected Context d;
    private boolean e;

    public class a extends Thread {

        /* renamed from: a, reason: collision with root package name */
        final MediaPlayer f10810a;

        public a(b bVar, MediaPlayer mediaPlayer) {
            this.f10810a = mediaPlayer;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f10810a.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public b(Context context) {
        this.d = context.getApplicationContext();
    }

    private boolean o() {
        try {
            for (MediaPlayer.TrackInfo trackInfo : this.b.getTrackInfo()) {
                if (trackInfo.getTrackType() == 1) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public int a() {
        return this.c;
    }

    @Override // com.tianmu.c.r.b.b.a
    public long b() {
        return this.b.getCurrentPosition();
    }

    @Override // com.tianmu.c.r.b.b.a
    public long c() {
        return this.b.getDuration();
    }

    @Override // com.tianmu.c.r.b.b.a
    public float d() {
        float speed;
        try {
            speed = this.b.getPlaybackParams().getSpeed();
        } catch (Exception unused) {
        }
        if (speed == 0.0f) {
            return 1.0f;
        }
        return speed;
    }

    @Override // com.tianmu.c.r.b.b.a
    public long e() {
        return 0L;
    }

    @Override // com.tianmu.c.r.b.b.a
    public void f() {
        this.b = new MediaPlayer();
        n();
        this.b.setAudioStreamType(3);
        this.b.setOnErrorListener(this);
        this.b.setOnCompletionListener(this);
        this.b.setOnInfoListener(this);
        this.b.setOnBufferingUpdateListener(this);
        this.b.setOnPreparedListener(this);
        this.b.setOnVideoSizeChangedListener(this);
    }

    @Override // com.tianmu.c.r.b.b.a
    public boolean g() {
        return this.b.isPlaying();
    }

    @Override // com.tianmu.c.r.b.b.a
    public void h() {
        try {
            this.b.pause();
        } catch (IllegalStateException unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void i() {
        try {
            this.e = true;
            this.b.prepareAsync();
        } catch (IllegalStateException unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void j() {
        this.b.setOnErrorListener(null);
        this.b.setOnCompletionListener(null);
        this.b.setOnInfoListener(null);
        this.b.setOnBufferingUpdateListener(null);
        this.b.setOnPreparedListener(null);
        this.b.setOnVideoSizeChangedListener(null);
        m();
        MediaPlayer mediaPlayer = this.b;
        this.b = null;
        new a(this, mediaPlayer).start();
    }

    @Override // com.tianmu.c.r.b.b.a
    public void k() {
        m();
        this.b.reset();
        this.b.setSurface(null);
        this.b.setDisplay(null);
        this.b.setVolume(1.0f, 1.0f);
    }

    @Override // com.tianmu.c.r.b.b.a
    public void l() {
        try {
            this.b.start();
        } catch (IllegalStateException unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void m() {
        try {
            if (this.b.isPlaying()) {
                this.b.stop();
            }
        } catch (IllegalStateException unused) {
            this.f10809a.e();
        }
    }

    public void n() {
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.c = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.f10809a.a();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        this.f10809a.e();
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i != 3) {
            this.f10809a.a(i, i2);
            return true;
        }
        if (!this.e) {
            return true;
        }
        this.f10809a.a(i, i2);
        this.e = false;
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.f10809a.b();
        l();
        if (o()) {
            return;
        }
        this.f10809a.a(3, 0);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        int videoWidth = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        if (videoWidth == 0 || videoHeight == 0) {
            return;
        }
        this.f10809a.b(videoWidth, videoHeight);
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(float f) {
        try {
            MediaPlayer mediaPlayer = this.b;
            mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(f));
        } catch (Exception unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(float f, float f2) {
        this.b.setVolume(f, f2);
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(long j) {
        try {
            this.b.seekTo(j, 3);
        } catch (IllegalStateException unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(AssetFileDescriptor assetFileDescriptor) {
        try {
            this.b.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        } catch (Exception unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(Surface surface) {
        try {
            this.b.setSurface(surface);
        } catch (Exception unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(String str, Map<String, String> map) {
        try {
            this.b.setDataSource(this.d, Uri.parse(str), map);
        } catch (Exception unused) {
            this.f10809a.e();
        }
    }

    @Override // com.tianmu.c.r.b.b.a
    public void a(boolean z) {
        this.b.setLooping(z);
    }
}
