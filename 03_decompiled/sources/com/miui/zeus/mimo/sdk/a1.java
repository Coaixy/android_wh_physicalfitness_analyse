package com.miui.zeus.mimo.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.common.base.Ascii;
import com.miui.zeus.comp.videoplayer.PlayState;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.download.AutoDownloadController;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.video.TextureVideoView;
import com.miui.zeus.mimo.sdk.view.MimoVideoTipsView;
import com.miui.zeus.mimo.sdk.view.SkipCountDownView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a1 extends j0 implements z7 {
    public static final /* synthetic */ int v = 0;
    public SkipCountDownView o;
    public MimoVideoTipsView p;
    public i0 q;
    public AutoDownloadController r;
    public i7 s;
    public CommonActionHandler t;
    public Runnable u;

    public class a implements SkipCountDownView.c {
        public a() {
        }

        @Override // com.miui.zeus.mimo.sdk.view.SkipCountDownView.c
        public void clickCountDownView(ClickAreaType clickAreaType) {
            a1 a1Var = a1.this;
            a1Var.onClick(a1Var.o, clickAreaType);
        }

        @Override // com.miui.zeus.mimo.sdk.view.SkipCountDownView.c
        public void clickSkipView(View view) {
            a1 a1Var = a1.this;
            MimoAdInfo mimoAdInfo = a1Var.d;
            if (mimoAdInfo != null ? mimoAdInfo.a(a1Var.e, a1Var.f) : false) {
                a1 a1Var2 = a1.this;
                a1Var2.onClick(a1Var2.h, ClickAreaType.TYPE_CLOSE);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a1.this.b.a();
        }
    }

    public class c implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6544a;
        public final /* synthetic */ ClickAreaType b;

        public c(View view, ClickAreaType clickAreaType) {
            this.f6544a = view;
            this.b = clickAreaType;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            a1 a1Var = a1.this;
            View view = this.f6544a;
            int i = a1.v;
            x5 b = a1Var.b(view);
            AdEvent adEvent = AdEvent.CLICK;
            a1 a1Var2 = a1.this;
            com.miui.zeus.mimo.sdk.b.a(adEvent, a1Var2.d, a1Var2.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{98}, "2f2470"), z ? ClickAreaType.TYPE_CPM_BUTTON : this.b, b.f6987a, this.b == ClickAreaType.TYPE_NATIVE_SHAKE ? a1Var2.getExtShakeInfo() : null));
            r3 r3Var = a1.this.i;
            if (r3Var != null) {
                r3Var.onClicked();
            }
        }
    }

    public a1(Context context) {
        super(context);
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public void a(View view) {
        super.a(view);
        setIClickAreaListener(this);
        this.o = (SkipCountDownView) view.findViewById(a0.g4);
        this.p = (MimoVideoTipsView) view.findViewById(a0.u3);
        this.q = (i0) view.findViewById(a0.B3);
        this.o.setOnItemClickListener(new a());
    }

    public final x5 b(View view) {
        View rootView = getRootView();
        SkipCountDownView skipCountDownView = this.o;
        return new x5(view, rootView, skipCountDownView == null ? this.h : skipCountDownView.getCloseView(), null, new View[]{this.q.getDownloadBtn()}, this.mViewEventInfo, false, false);
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        super.destroy();
        AutoDownloadController autoDownloadController = this.r;
        if (autoDownloadController != null) {
            autoDownloadController.c();
            this.r = null;
        }
        this.q.destroy();
        CommonActionHandler commonActionHandler = this.t;
        if (commonActionHandler != null) {
            commonActionHandler.a();
            this.t = null;
        }
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public int getLayoutId() {
        return a0.Q;
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public ClickAreaType getVideoCLickAreaType() {
        return ClickAreaType.TYPE_FULL_VIDEO;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        ClickEventType a2 = this.d.a(clickAreaType);
        if (AdMarkICP.a(view) || ClickAreaType.TYPE_CLOSE == clickAreaType) {
            MimoMediaView mimoMediaView = this.b;
            if (mimoMediaView != null) {
                mimoMediaView.b();
                this.b.setVisibility(8);
            }
            com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.d, this.mViewEventInfo, f6.a(ijiami_1011.s.s.s.d(new byte[]{113}, "4fd4d5"), b(view).f6987a, clickAreaType));
            r3 r3Var = this.i;
            if (r3Var != null) {
                r3Var.onClickCloseView();
                return;
            }
            return;
        }
        if (a2 == ClickEventType.CLICK_DISABLE) {
            return;
        }
        removeShakeView();
        if (clickAreaType == ClickAreaType.TYPE_FULL_VIDEO && this.d.H0 > 0) {
            if (a2 == ClickEventType.CLICK_AUTO_DOWNLOAD || this.t.b()) {
                return;
            }
            if (a2 == ClickEventType.CLICK_NO_AUTO_DOWNLOAD) {
                MimoMediaView mimoMediaView2 = this.b;
                if (mimoMediaView2 != null) {
                    TextureVideoView textureVideoView = mimoMediaView2.b;
                    if (textureVideoView != null ? textureVideoView.isPlaying() : false) {
                        this.b.a();
                    }
                }
                this.q.setVisibility(8);
                this.p.a(this.d, this, this, this.i, new b1(this));
                this.p.c();
                return;
            }
        }
        CommonActionHandler commonActionHandler = this.t;
        if (commonActionHandler != null) {
            commonActionHandler.b = new c(view, clickAreaType);
            commonActionHandler.a(this.d, clickAreaType);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.y6
    public void onPicEnd() {
        i7 i7Var = this.s;
        if (i7Var != null) {
            i7Var.onNeedEndPage();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.y6
    public void onVideoEnd() {
        this.e = 100L;
        MimoMediaView mimoMediaView = this.b;
        if (mimoMediaView != null) {
            mimoMediaView.setProgress(100);
        }
        i7 i7Var = this.s;
        if (i7Var != null) {
            i7Var.onNeedEndPage();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.y6
    public void onVideoProgressUpdate(int i, int i2) {
        super.onVideoProgressUpdate(i, i2);
        String valueOf = String.valueOf(Math.round(Math.round(Math.max(i2 - i, 0) / 1000.0d)));
        if (this.o != null) {
            MimoAdInfo mimoAdInfo = this.d;
            if (mimoAdInfo != null ? mimoAdInfo.a(this.e, this.f) : false) {
                SkipCountDownView skipCountDownView = this.o;
                skipCountDownView.b.setVisibility(0);
                skipCountDownView.c.setVisibility(0);
            } else {
                SkipCountDownView skipCountDownView2 = this.o;
                skipCountDownView2.b.setVisibility(8);
                skipCountDownView2.c.setVisibility(8);
            }
            this.o.setCountDown(valueOf);
            this.o.setVisibility(0);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        super.pause();
        Runnable runnable = this.u;
        if (runnable != null) {
            p8.b.removeCallbacks(runnable);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        i iVar;
        if (getVisibility() != 0 || this.b == null) {
            return;
        }
        MimoVideoTipsView mimoVideoTipsView = this.p;
        if (mimoVideoTipsView == null || mimoVideoTipsView.getVisibility() != 0) {
            super.resume();
            return;
        }
        TextureVideoView textureVideoView = this.b.getTextureVideoView();
        if (textureVideoView != null && (iVar = textureVideoView.e) != null && iVar.getPlayState() != PlayState.PLAYING) {
            textureVideoView.e.start();
        }
        this.b.postDelayed(new b(), 100L);
    }

    @Override // com.miui.zeus.mimo.sdk.j0, com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        SixElementsView sixElementsView;
        super.setAdInfo(activity, mimoAdInfo, r3Var);
        this.b.a(this.k.getResources().getConfiguration().orientation);
        this.q.setIClickAreaListener(this);
        this.q.setAdInfo(activity, mimoAdInfo, r3Var);
        AutoDownloadController autoDownloadController = new AutoDownloadController(getContext());
        this.r = autoDownloadController;
        autoDownloadController.b();
        this.t = new CommonActionHandler(getContext(), activity, r3Var);
        if (activity.getResources().getConfiguration().orientation == 2) {
            ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).addRule(12, 0);
            ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).addRule(10);
            ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).addRule(14);
            ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).leftMargin = w8.a(getContext(), 21.8f);
            ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).topMargin = w8.a(getContext(), 7.3f);
            ((RelativeLayout.LayoutParams) this.c.getLayoutParams()).rightMargin = w8.a(getContext(), 21.8f);
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).addRule(2, 0);
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).addRule(12);
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).addRule(14);
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).bottomMargin = w8.a(getContext(), 14.5f);
            this.q.getLayoutParams().width = (w8.c(getContext()) * 2) / 3;
            View findViewById = findViewById(a0.n1);
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
        } else if (w8.b(getContext()) > 100 && (sixElementsView = this.c) != null) {
            ((RelativeLayout.LayoutParams) sixElementsView.getLayoutParams()).bottomMargin = w8.b(getContext()) + w8.a(getContext(), 2.0f);
        }
        if (!mimoAdInfo.o() && activity.getResources().getConfiguration().orientation == 1) {
            ((RelativeLayout.LayoutParams) this.q.getLayoutParams()).bottomMargin = w8.a(getContext(), 30.0f);
        }
        i0 i0Var = this.q;
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(330L);
        translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        i0Var.setVisibility(0);
        i0Var.startAnimation(translateAnimation);
        if (mimoAdInfo.p()) {
            this.o.setVisibility(0);
        }
        String str = mimoAdInfo.K0;
        if (com.miui.zeus.mimo.sdk.b.a(str, ijiami_1011.s.s.s.d(new byte[]{83, 71, 87, Ascii.SYN, 70, 81, 15, 2}, "758f68"))) {
            Runnable runnable = this.u;
            if (runnable != null) {
                p8.b.removeCallbacks(runnable);
            }
            c1 c1Var = new c1(this, mimoAdInfo);
            this.u = c1Var;
            p8.b.postDelayed(c1Var, mimoAdInfo.j());
            return;
        }
        if (com.miui.zeus.mimo.sdk.b.a(str, ijiami_1011.s.s.s.d(new byte[]{91, 66, 87, 86, 8, 80}, "9754d5"))) {
            p7 p7Var = new p7(getContext(), getContext().getResources().getConfiguration().orientation);
            int indexOfChild = ((ViewGroup) this.p.getParent()).indexOfChild(this.p);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (activity.getResources().getConfiguration().orientation == 1) {
                layoutParams.topMargin = w8.a(getContext(), mimoAdInfo.v() ? 90.0f : 32.0f);
                layoutParams.bottomMargin = w8.a(getContext(), 52.0f);
            }
            ((ViewGroup) this.p.getParent()).addView(p7Var, indexOfChild, layoutParams);
            p7Var.a(mimoAdInfo.L0, this);
        }
    }

    public void setOnNeedEndPageListener(i7 i7Var) {
        this.s = i7Var;
    }

    @Override // com.miui.zeus.mimo.sdk.j0
    public void a(MimoAdInfo mimoAdInfo) {
    }
}
