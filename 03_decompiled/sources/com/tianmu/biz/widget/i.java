package com.tianmu.biz.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.bean.VideoAutoPlayType;
import com.tianmu.biz.widget.AdVideoView;
import com.tianmu.config.ImageLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i extends RelativeLayout implements AdVideoView.a, com.tianmu.c.k.d {

    /* renamed from: a, reason: collision with root package name */
    private ImageView f10436a;
    private String b;
    private int c;
    private int d;
    private ViewGroup.LayoutParams e;
    private Integer f;
    private com.tianmu.c.r.a.e.a g;
    private String h;
    private com.tianmu.c.b.c.a i;
    private com.tianmu.c.k.c j;
    private boolean k;

    public class a extends com.tianmu.listener.b {

        /* renamed from: a, reason: collision with root package name */
        final i f10437a;

        public a(i iVar) {
            this.f10437a = iVar;
        }

        @Override // com.tianmu.listener.b
        public void onError() {
            if (this.f10437a.i != null) {
                this.f10437a.i.onVideoCoverLoadError();
            }
        }

        @Override // com.tianmu.listener.b
        public void onSuccess() {
            if (this.f10437a.i != null) {
                this.f10437a.i.onVideoCoverLoadSuccess();
            }
        }
    }

    public i(Context context, String str, String str2, com.tianmu.c.r.a.e.a aVar, int i, int i2, com.tianmu.c.b.c.a aVar2, ViewGroup.LayoutParams layoutParams, Integer num, boolean z) {
        super(context);
        this.b = str2;
        this.g = aVar;
        this.c = i;
        this.d = i2;
        this.e = layoutParams;
        this.h = str;
        this.i = aVar2;
        this.f = Integer.valueOf(hashCode());
        this.k = z;
        h();
        f();
    }

    private void f() {
        if (this.j == null) {
            this.j = new com.tianmu.c.k.c(true, false, this);
        }
    }

    private boolean g() {
        com.tianmu.c.r.a.e.a aVar = this.g;
        if (aVar != null) {
            return aVar.b();
        }
        return false;
    }

    private AdVideoView getAdVideoView() {
        AdVideoView a2 = com.tianmu.c.p.g.a().a(this.f);
        if (a2 == null) {
            a2 = new AdVideoView(getContext(), this.b, this.h);
            a2.setScreenScaleType(this.c);
            a2.setMute(this.g.c());
            ViewGroup.LayoutParams layoutParams = this.e;
            ViewGroup.LayoutParams layoutParams2 = layoutParams;
            if (layoutParams == null) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(13);
                layoutParams2 = layoutParams3;
            }
            addView(a2, layoutParams2);
            a2.setVideoListener(this);
            com.tianmu.c.p.g.a().a(this.f, a2);
        }
        return a2;
    }

    private void h() {
        if (TextUtils.isEmpty(this.h)) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.f10436a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImageLoader imageLoader = TianmuSDK.getInstance().getImageLoader();
        if (imageLoader != null) {
            imageLoader.loadImage(getContext(), this.h, this.f10436a, new a(this));
        } else {
            com.tianmu.c.b.c.a aVar = this.i;
            if (aVar != null) {
                aVar.onVideoCoverLoadError();
            }
        }
        addView(this.f10436a, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void i() {
        AdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            adVideoView.E();
        }
    }

    private void j() {
        com.tianmu.c.k.c cVar = this.j;
        if (cVar != null) {
            cVar.e();
            this.j = null;
        }
    }

    private void k() {
        if (!this.k) {
            l();
            return;
        }
        com.tianmu.c.k.c cVar = this.j;
        if (cVar != null) {
            cVar.a(this);
        }
    }

    private void l() {
        AdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            try {
                if (!hasWindowFocus()) {
                    b(true);
                } else if (!g()) {
                    adVideoView.D();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.tianmu.c.k.d
    public void b() {
        l();
    }

    public void c() {
        AdVideoView a2 = com.tianmu.c.p.g.a().a(this.f);
        if (a2 != null) {
            a2.E();
        }
    }

    public void d() {
        removeAllViews();
        com.tianmu.c.p.g.a().b(this.f);
        j();
        this.i = null;
    }

    public void e() {
        k();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(true);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.e == null) {
            setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
            int measuredWidth = getMeasuredWidth();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            i2 = View.MeasureSpec.makeMeasureSpec((int) ((measuredWidth * 9.0f) / 16.0f), 1073741824);
            i = makeMeasureSpec;
        }
        super.onMeasure(i, i2);
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoCompletion(int i) {
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoError() {
        a(getAdVideoView(), 8);
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoPause(int i) {
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoPosition(int i, int i2) {
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoPrepared(long j) {
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoReplay() {
    }

    @Override // com.tianmu.biz.widget.AdVideoView.a
    public void onVideoStart() {
        com.tianmu.c.r.a.e.a aVar;
        AdVideoView adVideoView = getAdVideoView();
        if (adVideoView == null || g() || (aVar = this.g) == null || aVar.a() <= 0) {
            return;
        }
        adVideoView.a(this.g.a());
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        a(false);
    }

    public void setMute(boolean z) {
        com.tianmu.c.r.a.e.a aVar = this.g;
        if (aVar != null) {
            aVar.a(z);
        }
        AdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            adVideoView.setMute(z);
        }
    }

    private void b(boolean z) {
        AdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            if (!z) {
                adVideoView.A();
            } else if (adVideoView.B()) {
                adVideoView.E();
            }
        }
    }

    @Override // com.tianmu.c.k.d
    public void a() {
        i();
    }

    private void a(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
    }

    public void a(boolean z) {
        AdVideoView adVideoView = getAdVideoView();
        if (adVideoView != null) {
            int i = this.d;
            boolean isNativeAutoPlayVideo = i == VideoAutoPlayType.DEFAULT_PLAY ? VideoAutoPlayType.isNativeAutoPlayVideo() : i == VideoAutoPlayType.AUTO_PLAY;
            if (hasWindowFocus()) {
                if (!adVideoView.d() && isNativeAutoPlayVideo) {
                    k();
                    return;
                } else if (adVideoView.d() || isNativeAutoPlayVideo) {
                    return;
                }
            }
            b(z);
        }
    }
}
