package com.miui.zeus.mimo.sdk.ad.splash;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.a8;
import com.miui.zeus.mimo.sdk.b8;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.ClickEventType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.e6;
import com.miui.zeus.mimo.sdk.f6;
import com.miui.zeus.mimo.sdk.g6;
import com.miui.zeus.mimo.sdk.i6;
import com.miui.zeus.mimo.sdk.o6;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.r3;
import com.miui.zeus.mimo.sdk.t6;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.video.MimoMediaView;
import com.miui.zeus.mimo.sdk.view.IBindDataView;
import com.miui.zeus.mimo.sdk.view.MimoUniversalSlideView;
import com.miui.zeus.mimo.sdk.view.SkipCountDownView;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP.a;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;
import com.miui.zeus.mimo.sdk.view.component.DownloadButtonICP;
import com.miui.zeus.mimo.sdk.view.component.IconICP;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import com.miui.zeus.mimo.sdk.view.component.RootICP;
import com.miui.zeus.mimo.sdk.view.component.SixElementsView;
import com.miui.zeus.mimo.sdk.view.component.SloganICP;
import com.miui.zeus.mimo.sdk.view.component.SummaryICP;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x5;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoSplashView extends RootICP implements IBindDataView, z7, SkipCountDownView.c {
    private MimoAdInfo mAdInfo;
    private CommonActionHandler mCommonActionHandler;
    private int mCountDownValue;
    private DownloadButtonICP mDownloadButtonICP;
    private r3 mIEventHandler;
    private MimoMediaView mMediaView;
    private b8 mMimoShakeView;
    private Runnable mRunnable;
    private SkipCountDownView mSkipCountDownView;
    private ImageICP mSlipUpView;
    private final t6 mTimerHelper;

    public class a implements SixElementsView.e {
        public a() {
        }

        @Override // com.miui.zeus.mimo.sdk.view.component.SixElementsView.e
        public void a(String str) {
            if (MimoSplashView.this.mIEventHandler != null) {
                MimoSplashView.this.mIEventHandler.onJumpWebView(str);
            }
        }
    }

    public class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ImageView f6595a;

        public b(ImageView imageView) {
            this.f6595a = imageView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MimoSplashView.this.mMediaView != null) {
                this.f6595a.setSelected(MimoSplashView.this.mMediaView.e);
                MimoSplashView.this.mMediaView.setMute(!MimoSplashView.this.mMediaView.e);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MimoSplashView.this.onClick(view, ClickAreaType.TYPE_OTHER);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MimoSplashView.this.onClick(view, ClickAreaType.TYPE_OTHER);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MimoSplashView.this.mCountDownValue > 0) {
                MimoSplashView.access$210(MimoSplashView.this);
                if (MimoSplashView.this.mSkipCountDownView != null) {
                    MimoSplashView.this.mSkipCountDownView.setCountDown(String.valueOf(MimoSplashView.this.mCountDownValue));
                    return;
                }
                return;
            }
            MimoSplashView.this.mCountDownValue = 0;
            MimoSplashView.this.notifyAdViewDismiss();
            if (MimoSplashView.this.mAdInfo == null || MimoSplashView.this.mAdInfo.y()) {
                return;
            }
            MimoSplashView.this.trackViewEvent(AdEvent.PIC_FINISH);
        }
    }

    public class f implements CommonActionHandler.c {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6599a;
        public final /* synthetic */ ClickAreaType b;

        public f(View view, ClickAreaType clickAreaType) {
            this.f6599a = view;
            this.b = clickAreaType;
        }

        @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
        public void a(boolean z) {
            g6 g6Var = null;
            if (MimoSplashView.this.mMimoShakeView != null) {
                g6 extShakeInfo = MimoSplashView.this.mMimoShakeView.getExtShakeInfo();
                MimoSplashView.this.removeShakeView();
                MimoSplashView.this.mMimoShakeView = null;
                g6Var = extShakeInfo;
            }
            MimoSplashView.this.notifyViewClicked(this.f6599a, this.b, g6Var, z);
        }
    }

    public MimoSplashView(@NonNull Context context) {
        super(context);
        this.mTimerHelper = new t6();
        this.mCountDownValue = 5;
        this.mRunnable = new e();
    }

    public static /* synthetic */ int access$210(MimoSplashView mimoSplashView) {
        int i = mimoSplashView.mCountDownValue;
        mimoSplashView.mCountDownValue = i - 1;
        return i;
    }

    private void addShakeView() {
        MimoAdInfo mimoAdInfo = this.mAdInfo;
        if (mimoAdInfo == null || !mimoAdInfo.a1 || mimoAdInfo.a(ClickAreaType.TYPE_NATIVE_SHAKE) == ClickEventType.CLICK_DISABLE) {
            return;
        }
        removeShakeView();
        this.mMimoShakeView = new b8(getContext(), null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        ((RelativeLayout) this.mMediaView.getParent()).addView(this.mMimoShakeView, layoutParams);
        this.mMimoShakeView.a(this.mAdInfo, this);
        this.mMimoShakeView.c();
    }

    private void addSwipeUpView(View view) {
        this.mSlipUpView = new ImageICP(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 165.0f), w8.a(getContext(), 136.0f));
        setTouchMoveSlop(true, this.mAdInfo.c1);
        this.mSlipUpView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.mSlipUpView.a(this.mAdInfo.m1, this, new RequestListener<Drawable>() { // from class: com.miui.zeus.mimo.sdk.ad.splash.MimoSplashView.7

            /* renamed from: com.miui.zeus.mimo.sdk.ad.splash.MimoSplashView$7$a */
            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ImageICP imageICP = MimoSplashView.this.mSlipUpView;
                    int i = a0.P4;
                    MimoSplashView mimoSplashView = MimoSplashView.this;
                    imageICP.getClass();
                    Glide.with(p8.f6839a).load(Integer.valueOf(i)).into(imageICP);
                    if (mimoSplashView == null) {
                        return;
                    }
                    imageICP.setOnClickListener(new a8(imageICP, mimoSplashView));
                }
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                p8.b.post(new a());
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                return false;
            }
        });
        layoutParams.addRule(14);
        layoutParams.addRule(2, view.getId());
        layoutParams.bottomMargin = w8.a(getContext(), 10.0f);
        ((RelativeLayout) view.getParent()).addView(this.mSlipUpView, layoutParams);
    }

    private void addUniversalSlideView(View view) {
        MimoAdInfo mimoAdInfo;
        if (view == null || (mimoAdInfo = this.mAdInfo) == null || mimoAdInfo.a(ClickAreaType.TYPE_UNIVERSAL_SLIDE) == ClickEventType.CLICK_DISABLE) {
            return;
        }
        MimoUniversalSlideView mimoUniversalSlideView = new MimoUniversalSlideView(getContext(), null);
        mimoUniversalSlideView.a(this.mAdInfo, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(2, view.getId());
        layoutParams.bottomMargin = w8.a(getContext(), 10.0f);
        ((RelativeLayout) view.getParent()).addView(mimoUniversalSlideView, layoutParams);
    }

    private e6 getClickViewInfo(View view) {
        return new x5(view, this, this.mSkipCountDownView.getCloseView(), null, new View[]{this.mDownloadButtonICP}, this.mViewEventInfo, true, true).f6987a;
    }

    private int getLayoutId() {
        return getResources().getConfiguration().orientation == 1 ? this.mAdInfo.p0.trim().contains(s.d(new byte[]{101, 90, 85, 76, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 4, 49, 87, 72, 67}, "536852")) ? a0.n4 : a0.T : a0.E2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdViewDismiss() {
        removeAllViews();
        setVisibility(8);
        this.mTimerHelper.a();
        r3 r3Var = this.mIEventHandler;
        if (r3Var != null) {
            r3Var.onClickCloseView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyViewClicked(View view, ClickAreaType clickAreaType, g6 g6Var, boolean z) {
        AdEvent adEvent = AdEvent.CLICK;
        MimoAdInfo mimoAdInfo = this.mAdInfo;
        i6 i6Var = this.mViewEventInfo;
        if (z) {
            clickAreaType = ClickAreaType.TYPE_CPM_BUTTON;
        }
        com.miui.zeus.mimo.sdk.b.a(adEvent, mimoAdInfo, i6Var, f6.a(null, clickAreaType, getClickViewInfo(view), g6Var));
        r3 r3Var = this.mIEventHandler;
        if (r3Var != null) {
            r3Var.onClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeShakeView() {
        b8 b8Var = this.mMimoShakeView;
        if (b8Var != null) {
            b8Var.a();
            RelativeLayout relativeLayout = (RelativeLayout) this.mMediaView.getParent();
            if (relativeLayout != null) {
                relativeLayout.removeView(this.mMimoShakeView);
            }
            this.mMimoShakeView.setVisibility(8);
            this.mMimoShakeView = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackViewEvent(AdEvent adEvent) {
        com.miui.zeus.mimo.sdk.b.a(adEvent, this.mAdInfo, this.mViewEventInfo, (f6) null);
    }

    @Override // com.miui.zeus.mimo.sdk.view.SkipCountDownView.c
    public void clickCountDownView(ClickAreaType clickAreaType) {
        onClick(this.mSkipCountDownView, clickAreaType);
    }

    @Override // com.miui.zeus.mimo.sdk.view.SkipCountDownView.c
    public void clickSkipView(View view) {
        com.miui.zeus.mimo.sdk.b.a(AdEvent.CLOSE, this.mAdInfo, this.mViewEventInfo, f6.a(null, new x5(view, this, this.mSkipCountDownView, null, new View[]{this.mDownloadButtonICP}, this.mViewEventInfo, true, false).f6987a, null));
        notifyAdViewDismiss();
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void destroy() {
        this.mTimerHelper.a();
        CommonActionHandler commonActionHandler = this.mCommonActionHandler;
        if (commonActionHandler != null) {
            commonActionHandler.a();
        }
        DownloadButtonICP downloadButtonICP = this.mDownloadButtonICP;
        if (downloadButtonICP != null) {
            downloadButtonICP.a();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.z7
    public void onClick(View view, ClickAreaType clickAreaType) {
        CommonActionHandler commonActionHandler = this.mCommonActionHandler;
        if (commonActionHandler != null) {
            commonActionHandler.b = new f(view, clickAreaType);
            commonActionHandler.a(this.mAdInfo, clickAreaType);
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void pause() {
        this.mTimerHelper.a();
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void resume() {
        this.mTimerHelper.a(1000L, 1000L, this.mRunnable);
        b8 b8Var = this.mMimoShakeView;
        if (b8Var != null) {
            b8Var.c();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.view.IBindDataView
    public void setAdInfo(Activity activity, MimoAdInfo mimoAdInfo, r3 r3Var) {
        View view;
        if (mimoAdInfo == null) {
            return;
        }
        this.mAdInfo = mimoAdInfo;
        mimoAdInfo.S0 = false;
        this.mIEventHandler = r3Var;
        this.mCountDownValue = mimoAdInfo.d1;
        this.mCommonActionHandler = new CommonActionHandler(getContext(), activity, r3Var);
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        DownloadButtonICP downloadButtonICP = (DownloadButtonICP) frameLayout.findViewById(a0.J);
        this.mDownloadButtonICP = downloadButtonICP;
        downloadButtonICP.a(mimoAdInfo, false, false, this);
        SkipCountDownView skipCountDownView = (SkipCountDownView) frameLayout.findViewById(a0.s);
        this.mSkipCountDownView = skipCountDownView;
        skipCountDownView.setCloseText(s.d(new byte[]{-40, -124, -46, -39, -120, -79}, "03a176"));
        this.mSkipCountDownView.setCountDown(String.valueOf(this.mCountDownValue));
        this.mSkipCountDownView.setOnItemClickListener(this);
        MimoMediaView mimoMediaView = (MimoMediaView) frameLayout.findViewById(a0.M3);
        this.mMediaView = mimoMediaView;
        mimoMediaView.setMute(r3Var.isMuted());
        this.mMediaView.a(getResources().getConfiguration().orientation);
        this.mMediaView.setPicStartCountDown(false);
        this.mMediaView.a(mimoAdInfo, this.mIEventHandler, this);
        AdMarkICP adMarkICP = (AdMarkICP) frameLayout.findViewById(a0.h2);
        adMarkICP.f6948a.setText(mimoAdInfo.a());
        adMarkICP.setOnClickListener(adMarkICP.new a(mimoAdInfo, this));
        BrandICP brandICP = (BrandICP) frameLayout.findViewById(a0.z0);
        if (brandICP != null) {
            brandICP.a(mimoAdInfo.n(), this);
        }
        SummaryICP summaryICP = (SummaryICP) frameLayout.findViewById(a0.u5);
        if (summaryICP != null) {
            summaryICP.a(mimoAdInfo.l(), this);
        }
        IconICP iconICP = (IconICP) frameLayout.findViewById(a0.l1);
        if (iconICP != null) {
            iconICP.a(mimoAdInfo.A, this);
        }
        SixElementsView sixElementsView = (SixElementsView) frameLayout.findViewById(a0.I0);
        sixElementsView.setTextColor(1308622847);
        sixElementsView.a(mimoAdInfo.i, mimoAdInfo.k, mimoAdInfo.e(), mimoAdInfo.m, mimoAdInfo.l, mimoAdInfo.n, false);
        sixElementsView.setVisibility(mimoAdInfo.x() ? 0 : 4);
        if (getResources().getConfiguration().orientation == 2 && sixElementsView.getVisibility() == 0) {
            frameLayout.findViewById(a0.x0).setVisibility(0);
        }
        sixElementsView.setOnItemClickListener(new a());
        setCLickAreaListener(this);
        SloganICP sloganICP = (SloganICP) findViewById(a0.k2);
        if (sloganICP != null) {
            sloganICP.setIClickAreaListener(this);
            if (com.miui.zeus.mimo.sdk.b.h(this.mAdInfo.r1)) {
                sloganICP.setRpkIcon(this.mAdInfo.r1);
            }
            if (com.miui.zeus.mimo.sdk.b.h(this.mAdInfo.q1)) {
                sloganICP.setRpkText(this.mAdInfo.q1);
            }
        }
        ImageView imageView = (ImageView) frameLayout.findViewById(a0.h3);
        if (imageView != null) {
            if (this.mAdInfo.y()) {
                imageView.setSelected(!this.mMediaView.e);
                imageView.setVisibility(0);
                imageView.setOnClickListener(new b(imageView));
            } else {
                imageView.setVisibility(8);
            }
        }
        ClickEventType a2 = this.mAdInfo.a(ClickAreaType.TYPE_NATIVE_SHAKE);
        ClickEventType clickEventType = ClickEventType.CLICK_DISABLE;
        if (a2 != clickEventType) {
            addShakeView();
        }
        if (mimoAdInfo.a(ClickAreaType.TYPE_BUTTON) == clickEventType) {
            this.mDownloadButtonICP.setVisibility(8);
        }
        if (mimoAdInfo.a(ClickAreaType.TYPE_SWIPEUP) != clickEventType) {
            addSwipeUpView(this.mDownloadButtonICP.getVisibility() == 0 ? this.mDownloadButtonICP : sixElementsView);
        }
        if (!this.mAdInfo.y()) {
            trackViewEvent(AdEvent.PIC_START);
        }
        this.mTimerHelper.a(1000L, 1000L, this.mRunnable);
        View findViewById = findViewById(a0.u1);
        if (findViewById != null) {
            findViewById.setOnClickListener(new c());
        }
        View findViewById2 = frameLayout.findViewById(a0.k3);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new d());
        }
        View findViewById3 = frameLayout.findViewById(a0.A4);
        if (findViewById3 != null) {
            float c2 = w8.c(p8.f6839a) / 2400.0f;
            ((RelativeLayout.LayoutParams) findViewById3.getLayoutParams()).topMargin = (int) (w8.c(p8.f6839a) * 0.21f * c2);
            this.mMediaView.getLayoutParams().height = (int) (560.0f * c2);
            if (sloganICP != null) {
                sloganICP.getLayoutParams().height = (int) (276.0f * c2);
            }
            DownloadButtonICP downloadButtonICP2 = this.mDownloadButtonICP;
            if (downloadButtonICP2 != null) {
                downloadButtonICP2.getLayoutParams().height = (int) (c2 * 186.0f);
            }
            ((RelativeLayout.LayoutParams) findViewById3.getLayoutParams()).addRule(14);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById3.getLayoutParams();
            View view2 = this.mSlipUpView;
            if (view2 == null) {
                view2 = this.mDownloadButtonICP;
            }
            layoutParams.addRule(2, view2.getId());
            findViewById3.setOutlineProvider(new o6(w8.a(getContext(), 13.0f)));
            findViewById3.setClipToOutline(true);
        }
        if (getResources().getConfiguration().orientation == 2) {
            view = findViewById;
        } else {
            view = sixElementsView;
            if (this.mDownloadButtonICP.getVisibility() == 0) {
                view = this.mDownloadButtonICP;
            }
        }
        addUniversalSlideView(view);
    }
}
