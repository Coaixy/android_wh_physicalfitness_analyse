package com.tianmu.c.r.b.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends TextureView implements a, TextureView.SurfaceTextureListener {

    /* renamed from: a, reason: collision with root package name */
    private final b f10818a;
    private SurfaceTexture b;

    @Nullable
    private com.tianmu.c.r.b.b.a c;
    private Surface d;

    public d(Context context) {
        super(context);
        this.f10818a = new b();
        setSurfaceTextureListener(this);
    }

    @Override // com.tianmu.c.r.b.c.a
    public void a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.f10818a.b(i, i2);
        requestLayout();
    }

    @Override // com.tianmu.c.r.b.c.a
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int[] a2 = this.f10818a.a(i, i2);
        setMeasuredDimension(a2[0], a2[1]);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.b;
        if (surfaceTexture2 != null) {
            setSurfaceTexture(surfaceTexture2);
            return;
        }
        this.b = surfaceTexture;
        Surface surface = new Surface(surfaceTexture);
        this.d = surface;
        com.tianmu.c.r.b.b.a aVar = this.c;
        if (aVar != null) {
            aVar.a(surface);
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

    @Override // com.tianmu.c.r.b.c.a
    public void release() {
        Surface surface = this.d;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.b;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // com.tianmu.c.r.b.c.a
    public void setScaleType(int i) {
        this.f10818a.a(i);
        requestLayout();
    }

    @Override // com.tianmu.c.r.b.c.a
    public void setVideoRotation(int i) {
        this.f10818a.b(i);
        setRotation(i);
    }

    @Override // com.tianmu.c.r.b.c.a
    public void a(@NonNull com.tianmu.c.r.b.b.a aVar) {
        this.c = aVar;
    }
}
