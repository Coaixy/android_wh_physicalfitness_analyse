package io.microshow.rxffmpeg.player;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import io.microshow.rxffmpeg.player.IMediaPlayer;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class SystemMediaPlayerImpl extends SystemMediaPlayer implements TextureView.SurfaceTextureListener {
    private static SurfaceTexture mSurfaceTexture;
    private WeakReference<TextureView> mWeakTextureView;

    private TextureView getTextureView() {
        TextureView textureView;
        WeakReference<TextureView> weakReference = this.mWeakTextureView;
        if (weakReference == null || (textureView = weakReference.get()) == null) {
            return null;
        }
        return textureView;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        if (getTextureView() == null) {
            return;
        }
        if (mSurfaceTexture == null) {
            mSurfaceTexture = surfaceTexture;
            setSurface(new Surface(mSurfaceTexture));
        } else if (getTextureView() != null) {
            getTextureView().setSurfaceTexture(mSurfaceTexture);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // io.microshow.rxffmpeg.player.BaseMediaPlayer
    public void play(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mMediaPlayer.reset();
        setDataSource(str);
        setLooping(z);
        setOnPreparedListener(new IMediaPlayer.OnPreparedListener() { // from class: io.microshow.rxffmpeg.player.SystemMediaPlayerImpl.1
            @Override // io.microshow.rxffmpeg.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                SystemMediaPlayerImpl.this.start();
            }
        });
        prepare();
    }

    @Override // io.microshow.rxffmpeg.player.SystemMediaPlayer, io.microshow.rxffmpeg.player.IMediaPlayer
    public void release() {
        super.release();
        SurfaceTexture surfaceTexture = mSurfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            mSurfaceTexture = null;
        }
    }

    @Override // io.microshow.rxffmpeg.player.BaseMediaPlayer
    public void setTextureView(TextureView textureView) {
        if (textureView != null) {
            this.mWeakTextureView = new WeakReference<>(textureView);
            textureView.setSurfaceTextureListener(this);
        }
    }
}
