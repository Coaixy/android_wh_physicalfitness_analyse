package com.cmic.promopush;

import android.media.MediaPlayer;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private MediaPlayer f4021a;
    private int b = 0;

    public class a implements SurfaceHolder.Callback {
        public a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Surface surface = surfaceHolder.getSurface();
            e.this.f4021a.setLooping(true);
            e.this.f4021a.setSurface(surface);
            e.this.f4021a.prepareAsync();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }
    }

    public class b implements MediaPlayer.OnPreparedListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SurfaceView f4023a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ View d;

        public b(SurfaceView surfaceView, int i, int i2, View view) {
            this.f4023a = surfaceView;
            this.b = i;
            this.c = i2;
            this.d = view;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            e.this.b = 1;
            ViewGroup.LayoutParams layoutParams = this.f4023a.getLayoutParams();
            layoutParams.width = this.b;
            layoutParams.height = this.c;
            this.f4023a.setLayoutParams(layoutParams);
            this.d.setVisibility(8);
            mediaPlayer.start();
        }
    }

    public void b() {
        MediaPlayer mediaPlayer = this.f4021a;
        if (mediaPlayer == null || mediaPlayer.isPlaying() || this.b != 2) {
            return;
        }
        this.b = 1;
        this.f4021a.start();
    }

    public void c() {
        MediaPlayer mediaPlayer = this.f4021a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.f4021a.stop();
            }
            this.f4021a.release();
            this.f4021a = null;
        }
    }

    public void a(SurfaceView surfaceView, String str, View view, int i, int i2) {
        c();
        this.f4021a = new MediaPlayer();
        surfaceView.getHolder().addCallback(new a());
        try {
            this.f4021a.setDataSource(str);
            this.f4021a.setOnPreparedListener(new b(surfaceView, i, i2, view));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a() {
        MediaPlayer mediaPlayer = this.f4021a;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.f4021a.pause();
        this.b = 2;
    }
}
