package com.kwad.components.core.video;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.video.VideoAdapters;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.PhotoInfo;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DetailVideoView extends KSFrameLayout implements View.OnClickListener {
    private boolean amA;
    private final RectF amB;
    private int amC;
    private int amD;
    private long amE;

    @NonNull
    private final d amF;
    public com.kwad.components.core.page.widget.b amt;
    private b amu;
    private SurfaceTexture amv;
    private TextView amw;
    public Surface amx;
    private a amy;
    private PhotoInfo.VideoInfo amz;
    private Matrix mMatrix;

    public interface a {
        void onClickRootView();

        void onClickVideoView();
    }

    public DetailVideoView(Context context) {
        super(context);
        this.amA = false;
        this.amB = new RectF();
        this.amC = 0;
        this.amD = 0;
        this.amE = 0L;
        this.amF = new d();
        B(context);
    }

    private void B(Context context) {
        this.mMatrix = new Matrix();
        this.amt = new com.kwad.components.core.page.widget.b(context);
        addView(this.amt, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        xt();
    }

    private void xt() {
        com.kwad.components.core.page.widget.b bVar;
        if (this.amA && (bVar = this.amt) != null) {
            bVar.setOpaque(false);
        }
        this.amt.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.kwad.components.core.video.DetailVideoView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                if (DetailVideoView.this.amv == surfaceTexture) {
                    return;
                }
                DetailVideoView.this.amv = surfaceTexture;
                DetailVideoView.this.xu();
                DetailVideoView.this.amx = new Surface(surfaceTexture);
                if (DetailVideoView.this.amu != null) {
                    DetailVideoView.this.amu.setSurface(DetailVideoView.this.amx);
                }
                try {
                    if (DetailVideoView.this.amu == null || DetailVideoView.this.amu.isPlaying()) {
                        return;
                    }
                    DetailVideoView.this.amu.seekTo(DetailVideoView.this.amE);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                try {
                    if (DetailVideoView.this.amu == null) {
                        return false;
                    }
                    DetailVideoView detailVideoView = DetailVideoView.this;
                    detailVideoView.amE = detailVideoView.amu.getCurrentPosition();
                    return false;
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTrace(th);
                    return false;
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xu() {
        Surface surface = this.amx;
        if (surface != null) {
            try {
                surface.release();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTrace(th);
            }
            this.amx = null;
        }
    }

    public final void adaptVideoSize(int i, int i2) {
        if (this.amt == null) {
            com.kwad.sdk.core.d.c.w("DetailVideoView", "adaptVideoSize mTextureView is null");
            return;
        }
        this.amD = i2;
        this.amC = i;
        if (this.amF.xv()) {
            int xw = this.amF.xw();
            c bVar = xw != 1 ? xw != 2 ? null : new VideoAdapters.b() : new VideoAdapters.c();
            if (bVar != null) {
                com.kwad.components.core.page.widget.b bVar2 = this.amt;
                bVar.a(bVar2, (View) bVar2.getParent(), i, i2);
                return;
            }
            return;
        }
        if (this.amF.xB()) {
            com.kwad.sdk.c.a.a.L(this.amt);
            return;
        }
        if (this.amF.xx()) {
            com.kwad.sdk.c.a.a.e(this.amt, i, i2);
            return;
        }
        if (this.amF.xz()) {
            com.kwad.sdk.c.a.a.f(this.amt, i, i2);
            return;
        }
        if (this.amF.xy()) {
            com.kwad.sdk.c.a.a.d(this.amt, i, i2);
            return;
        }
        if (this.amF.xA()) {
            a(this.amt, i, i2);
            return;
        }
        View view = (View) this.amt.getParent();
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        PhotoInfo.VideoInfo videoInfo = this.amz;
        if (videoInfo == null || !com.kwad.sdk.core.response.b.h.a(this.mMatrix, width, height, videoInfo)) {
            ViewGroup.LayoutParams layoutParams = this.amt.getLayoutParams();
            layoutParams.width = width;
            layoutParams.height = (int) ((i2 / (i * 1.0f)) * width);
            this.mMatrix.reset();
            this.amt.setTransform(this.mMatrix);
            this.amt.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.amt.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.amt.setTransform(this.mMatrix);
            this.amt.setLayoutParams(layoutParams2);
        }
        this.amB.set(this.amt.getLeft(), this.amt.getTop(), this.amt.getRight(), this.amt.getBottom());
    }

    public final void bQ(int i) {
        if (com.kwad.components.core.a.oF.booleanValue()) {
            if (this.amw == null) {
                if (getContext() == null) {
                    return;
                } else {
                    this.amw = new TextView(getContext());
                }
            }
            removeView(this.amw);
            this.amw.setText(String.valueOf(i));
            this.amw.setTextColor(SupportMenu.CATEGORY_MASK);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 53;
            addView(this.amw, getChildCount(), layoutParams);
        }
    }

    @Deprecated
    public final void fixWidth(boolean z) {
        this.amF.bh(z);
    }

    public final void g(boolean z, int i) {
        this.amF.setAd(true);
        this.amF.bR(i);
    }

    public int getTextureViewGravity() {
        com.kwad.components.core.page.widget.b bVar = this.amt;
        if (bVar == null) {
            return 17;
        }
        ViewGroup.LayoutParams layoutParams = bVar.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return ((FrameLayout.LayoutParams) layoutParams).gravity;
        }
        return 17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.amt) {
            a aVar = this.amy;
            if (aVar != null) {
                aVar.onClickVideoView();
                return;
            }
            return;
        }
        a aVar2 = this.amy;
        if (aVar2 != null) {
            aVar2.onClickRootView();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xu();
        SurfaceTexture surfaceTexture = this.amv;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.amv = null;
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        super.onSizeChanged(i, i2, i3, i4);
        int i6 = this.amC;
        if (i6 <= 0 || (i5 = this.amD) <= 0) {
            return;
        }
        adaptVideoSize(i6, i5);
    }

    @Deprecated
    public void setAd(boolean z) {
        this.amF.setAd(z);
    }

    public void setClickListener(a aVar) {
        this.amy = aVar;
        setOnClickListener(this);
    }

    @Deprecated
    public void setFillXY(boolean z) {
        this.amF.setFillXY(z);
    }

    @Deprecated
    public void setForce(boolean z) {
        this.amF.setForce(z);
    }

    public void setHorizontalVideo(boolean z) {
        this.amF.setHorizontalVideo(z);
    }

    public void setIsAlphaVideoView(boolean z) {
        com.kwad.components.core.page.widget.b bVar;
        this.amA = z;
        if (!z || (bVar = this.amt) == null) {
            return;
        }
        bVar.setOpaque(false);
    }

    public void setMediaPlayer(b bVar) {
        this.amu = bVar;
        Surface surface = this.amx;
        if (surface == null || bVar == null) {
            return;
        }
        bVar.setSurface(surface);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public void setRadius(float f) {
        com.kwad.components.core.widget.h.f(this, f);
    }

    public void setVideoInfo(PhotoInfo.VideoInfo videoInfo) {
        this.amz = videoInfo;
    }

    public final void updateTextureViewGravity(int i) {
        com.kwad.components.core.page.widget.b bVar = this.amt;
        if (bVar == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = bVar.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i;
            this.amt.requestLayout();
        }
    }

    private void a(View view, long j, long j2) {
        View view2;
        if (view == null || j == 0 || j2 == 0 || (view2 = (View) view.getParent()) == null) {
            return;
        }
        int width = view2.getWidth();
        int height = view2.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        view.getLayoutParams();
        float f = j / j2;
        float f2 = height * f;
        float f3 = width;
        if (f2 > f3) {
            height = (int) (f3 / f);
        } else {
            width = (int) f2;
        }
        if (width == 0 || height == 0) {
            height = -1;
            width = -1;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.amt.setLayoutParams(layoutParams);
    }

    public DetailVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.amA = false;
        this.amB = new RectF();
        this.amC = 0;
        this.amD = 0;
        this.amE = 0L;
        this.amF = new d();
        B(context);
    }

    public final ValueAnimator a(AdTemplate adTemplate, int i, final ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        float height = getHeight();
        final float width = height / getWidth();
        final boolean Z = com.kwad.sdk.core.response.b.a.Z(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        final ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ValueAnimator ofInt = ValueAnimator.ofInt((int) height, i);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.core.video.DetailVideoView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (Z) {
                    int i2 = (int) (intValue / width);
                    ViewGroup.LayoutParams layoutParams2 = layoutParams;
                    if (layoutParams2 != null) {
                        layoutParams2.height = intValue;
                        layoutParams2.width = i2;
                        DetailVideoView.this.setLayoutParams(layoutParams2);
                    }
                    DetailVideoView.this.adaptVideoSize(i2, intValue);
                } else {
                    ViewGroup.LayoutParams layoutParams3 = layoutParams;
                    if (layoutParams3 != null) {
                        layoutParams3.height = intValue;
                        layoutParams3.width = -1;
                        DetailVideoView.this.setLayoutParams(layoutParams3);
                    }
                }
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = animatorUpdateListener;
                if (animatorUpdateListener2 != null) {
                    animatorUpdateListener2.onAnimationUpdate(valueAnimator);
                }
            }
        });
        Interpolator create = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ofInt.setDuration(500L);
        ofInt.setInterpolator(create);
        return ofInt;
    }
}
