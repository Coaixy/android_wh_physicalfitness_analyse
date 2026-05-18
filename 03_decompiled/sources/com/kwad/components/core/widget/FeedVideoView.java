package com.kwad.components.core.widget;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.t.y;
import com.kwad.components.core.video.a;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.a;
import com.kwad.sdk.core.view.ScaleAnimSeekBar;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.bw;
import com.kwad.sdk.widget.RatioFrameLayout;
import com.kwad.sdk.wrapper.m;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class FeedVideoView extends b<AdResultData, AdTemplate> implements NestedScrollingChild {
    private NestedScrollingChildHelper aeL;
    private com.kwad.components.core.video.e afc;
    private ViewGroup ahg;
    private Runnable avA;
    private y avB;
    private RatioFrameLayout avc;
    private TextView avd;
    private TextView ave;
    private TextView avf;
    private View avg;
    private KSCornerImageView avh;
    private TextView avi;
    private ScaleAnimSeekBar avj;
    private ImageView avk;
    private ImageView avl;
    private ImageView avm;
    private ViewGroup avn;
    private ViewGroup avo;
    private TextView avp;
    private ViewGroup avq;
    private int avr;
    private boolean avs;
    private boolean avt;
    private long avu;
    private boolean avv;
    private KsAdVideoPlayConfig avw;
    private a avx;
    private View avy;
    private boolean avz;
    private a.InterfaceC0796a cG;
    private List<Integer> cr;
    private com.kwad.sdk.core.video.videoview.a cx;
    private KsAppDownloadListener ed;
    private View.OnClickListener fU;
    private TextView hI;
    private ImageView hU;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    public interface a {
        void ug();

        void uh();
    }

    public FeedVideoView(@NonNull Context context) {
        super(context);
        this.avr = 100;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.FeedVideoView.7
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoView.this.avn.setVisibility(8);
                FeedVideoView.this.avm.setVisibility(8);
                if (FeedVideoView.this.afc != null) {
                    FeedVideoView.this.afc.be(true);
                }
            }
        };
        this.avA = runnable;
        this.avB = new y(runnable);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.ed == null) {
            this.ed = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.core.widget.FeedVideoView.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    FeedVideoView.this.avf.setText(com.kwad.sdk.core.response.b.a.aI(FeedVideoView.this.mAdInfo));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    FeedVideoView.this.avf.setText(com.kwad.sdk.core.response.b.a.cF(FeedVideoView.this.mAdTemplate));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    FeedVideoView.this.avf.setText(com.kwad.sdk.core.response.b.a.aI(FeedVideoView.this.mAdInfo));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    FeedVideoView.this.avf.setText(com.kwad.sdk.core.response.b.a.af(FeedVideoView.this.mAdInfo));
                }

                @Override // com.kwad.sdk.core.download.a.a
                public final void onPaused(int i) {
                    FeedVideoView.this.avf.setText(com.kwad.sdk.core.response.b.a.ew(i));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    FeedVideoView.this.avf.setText(com.kwad.sdk.core.response.b.a.ev(i));
                }
            };
        }
        return this.ed;
    }

    private boolean zQ() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.avu;
        if (j > 888) {
            this.avu = elapsedRealtime;
        }
        return j > 888;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zR() {
        a aVar = this.avx;
        if (aVar != null) {
            aVar.ug();
        }
        if ((this.avr == 100) && zQ()) {
            this.avo.setVisibility(0);
            this.avp.setText(this.mAdInfo.adBaseInfo.adDescription);
            boolean z = com.kwad.sdk.core.response.b.a.T(this.mAdInfo) > com.kwad.sdk.core.response.b.a.S(this.mAdInfo);
            this.avs = as.dB(getContext());
            getContext();
            this.avt = as.VD();
            if (z) {
                as.dE(getContext());
            } else {
                as.dD(getContext());
            }
            ViewGroup viewGroup = (ViewGroup) this.avq.getParent();
            this.ahg = viewGroup;
            if (viewGroup != null) {
                viewGroup.removeView(this.avq);
                View view = new View(this.avq.getContext());
                this.avy = view;
                view.setLayoutParams(new ViewGroup.LayoutParams(this.avq.getWidth(), this.avq.getHeight()));
                viewGroup.addView(this.avy);
            }
            as.i(getContext(), false);
            Activity activityFromContext = m.getActivityFromContext(getContext());
            if (activityFromContext != null) {
                ViewGroup viewGroup2 = (ViewGroup) activityFromContext.getWindow().getDecorView();
                this.avq.setLayoutParams(new ViewGroup.LayoutParams(viewGroup2.getWidth(), viewGroup2.getHeight()));
                if (z && viewGroup2.getWidth() != 0) {
                    this.avc.setRatio(viewGroup2.getHeight() / viewGroup2.getWidth());
                }
                viewGroup2.addView(this.avq, new FrameLayout.LayoutParams(-1, -1));
                setUIWithStateAndMode(101);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zS() {
        if ((this.avr == 101) & zQ()) {
            this.avo.setVisibility(8);
            if (this.avs) {
                as.dB(getContext());
            } else {
                as.dC(getContext());
            }
            if (this.avt) {
                as.dE(getContext());
            } else {
                as.dD(getContext());
            }
            as.i(getContext(), true);
            ViewGroup viewGroup = (ViewGroup) this.avq.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.avq);
            }
            this.avq.setLayoutParams(new ViewGroup.LayoutParams(this.ahg.getWidth(), this.ahg.getHeight()));
            this.avc.setRatio(0.5600000023841858d);
            View view = this.avy;
            if (view != null) {
                this.ahg.removeView(view);
                this.avy = null;
            }
            this.ahg.addView(this.avq, new FrameLayout.LayoutParams(-1, -2));
            this.avq.requestLayout();
            setUIWithStateAndMode(100);
        }
        a aVar = this.avx;
        if (aVar != null) {
            aVar.uh();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, com.kwad.sdk.widget.k
    public final void I(View view) {
        super.I(view);
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bt() {
        super.bt();
        com.kwad.sdk.core.video.videoview.a aVar = this.cx;
        if (aVar == null || aVar.isPlaying()) {
            return;
        }
        uS();
        if (getHandler() != null) {
            getHandler().removeCallbacks(this.avB);
            getHandler().postDelayed(this.avB, 5000L);
        }
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bu() {
        super.bu();
        if (this.cx != null) {
            xi();
            if (getHandler() != null) {
                getHandler().removeCallbacks(this.avB);
                getHandler().postDelayed(this.avB, 5000L);
            }
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void bw() {
        this.aeL = new NestedScrollingChildHelper(this);
        RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) findViewById(R.id.ksad_video_container);
        this.avc = ratioFrameLayout;
        ratioFrameLayout.setRatio(0.5600000023841858d);
        this.hU = (ImageView) findViewById(R.id.ksad_video_first_frame_container);
        this.hI = (TextView) findViewById(R.id.ksad_video_text_below);
        ScaleAnimSeekBar scaleAnimSeekBar = (ScaleAnimSeekBar) findViewById(R.id.ksad_web_video_seek_bar);
        this.avj = scaleAnimSeekBar;
        scaleAnimSeekBar.setMaxProgress(100);
        this.avj.setMinProgress(0);
        this.avf = (TextView) findViewById(R.id.ksad_video_text_below_action_bar);
        this.avg = findViewById(R.id.ksad_video_text_below_action_icon_layout);
        this.avi = (TextView) findViewById(R.id.ksad_video_text_below_action_title);
        this.avh = (KSCornerImageView) findViewById(R.id.ksad_video_text_below_action_icon);
        this.avd = (TextView) findViewById(R.id.ksad_video_control_play_total);
        this.ave = (TextView) findViewById(R.id.ksad_video_control_play_duration);
        this.avk = (ImageView) findViewById(R.id.ksad_video_control_play_button);
        this.avm = (ImageView) findViewById(R.id.ksad_video_control_play_status);
        this.avl = (ImageView) findViewById(R.id.ksad_video_control_fullscreen);
        this.avn = (ViewGroup) findViewById(R.id.ksad_video_control_container);
        this.avq = (ViewGroup) findViewById(R.id.ksad_feed_video_container);
        this.avo = (ViewGroup) findViewById(R.id.ksad_video_control_fullscreen_container);
        this.avp = (TextView) findViewById(R.id.ksad_video_control_fullscreen_title);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.aeL.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.aeL.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.aeL.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.aeL.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // com.kwad.components.core.widget.b
    public int getLayoutId() {
        return R.layout.ksad_feed_video;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.aeL.hasNestedScrollingParent();
    }

    public final boolean isComplete() {
        com.kwad.sdk.core.video.videoview.a aVar = this.cx;
        if (aVar != null) {
            return aVar.isCompleted();
        }
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.aeL.isNestedScrollingEnabled();
    }

    public final void release() {
        com.kwad.components.core.video.e eVar = this.afc;
        if (eVar != null) {
            eVar.release();
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.aeL.setNestedScrollingEnabled(z);
    }

    public void setOnEndBtnClickListener(View.OnClickListener onClickListener) {
        this.fU = onClickListener;
    }

    public void setUIWithStateAndMode(int i) {
        if (i == 101) {
            this.avl.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_exit_fullscreen_btn));
        } else {
            this.avl.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_fullscreen_btn));
        }
        this.avr = i;
    }

    public void setWindowFullScreenListener(a aVar) {
        this.avx = aVar;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return this.aeL.startNestedScroll(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.aeL.stopNestedScroll();
    }

    public final void uO() {
        this.afc.xC();
    }

    public final void uS() {
        this.afc.xF();
        this.afc.setVisibility(0);
        this.afc.setAlpha(1.0f);
        this.avk.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_pause_btn));
        this.avm.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_pause_center));
    }

    public final void xi() {
        this.afc.xE();
        this.avm.setVisibility(0);
        this.avm.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_play_176));
        this.avk.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_video_player_play_btn));
    }

    public final boolean zT() {
        if (this.avr != 101) {
            return false;
        }
        zS();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        int ceil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.cr;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.cr.iterator();
        while (it.hasNext()) {
            if (ceil >= it.next().intValue()) {
                com.kwad.sdk.core.adlog.c.a((AdTemplate) this.mAdTemplate, ceil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void d(@NonNull AdResultData adResultData) {
        super.d((FeedVideoView) adResultData);
    }

    public static /* synthetic */ boolean a(FeedVideoView feedVideoView, boolean z) {
        feedVideoView.avz = true;
        return true;
    }

    public final void a(@NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, com.kwad.components.core.e.d.d dVar) {
        this.mApkDownloadHelper = dVar;
        this.avz = false;
        com.kwad.sdk.core.response.model.b by = com.kwad.sdk.core.response.b.a.by(this.mAdInfo);
        this.avw = ksAdVideoPlayConfig;
        String url = by.getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.hU.setImageDrawable(null);
            KSImageLoader.loadImage(this.hU, url, this.mAdTemplate);
            this.hU.setVisibility(0);
        } else {
            this.hU.setVisibility(8);
        }
        this.cr = com.kwad.sdk.core.response.b.a.bt(this.mAdInfo);
        String M = com.kwad.sdk.core.response.b.a.M(this.mAdInfo);
        if (TextUtils.isEmpty(M)) {
            return;
        }
        this.cx = AdVideoPlayerViewCache.getInstance().fr(M);
        if (com.kwad.sdk.core.response.b.a.au(this.mAdInfo)) {
            this.hI.setVisibility(8);
            View view = this.avg;
            if (view != null) {
                view.setVisibility(0);
                this.avf.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
                this.avi.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
                KSImageLoader.loadAppIcon(this.avh, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), this.mAdTemplate, 4);
                com.kwad.components.core.e.d.d dVar2 = this.mApkDownloadHelper;
                if (dVar2 != null) {
                    dVar2.b(getAppDownloadListener());
                }
                this.avf.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        if (FeedVideoView.this.fU != null) {
                            FeedVideoView.this.fU.onClick(view2);
                        }
                    }
                });
            }
        } else {
            View view2 = this.avg;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.hI.setVisibility(0);
        }
        com.kwad.sdk.core.video.videoview.a aVar = this.cx;
        if (aVar == null) {
            this.cx = new com.kwad.sdk.core.video.videoview.a(getContext());
            com.kwad.sdk.core.response.b.a.ae(this.mAdInfo);
            this.cx.a(new b.a(this.mAdTemplate).a(this.mAdTemplate.mVideoPlayerStatus).dO(com.kwad.sdk.core.response.b.e.eO(this.mAdTemplate)).dP(com.kwad.sdk.core.response.b.h.b(com.kwad.sdk.core.response.b.e.eN(this.mAdTemplate))).b(new com.kwad.sdk.contentalliance.a.a.a(this.mAdTemplate, System.currentTimeMillis())).IC(), null);
            a.InterfaceC0796a interfaceC0796a = new a.InterfaceC0796a() { // from class: com.kwad.components.core.widget.FeedVideoView.6
                @Override // com.kwad.sdk.core.video.videoview.a.InterfaceC0796a
                public final com.kwad.sdk.core.video.a.c a(com.kwad.sdk.contentalliance.a.a.b bVar) {
                    if (!((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPD)).booleanValue() || !((Boolean) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPE)).booleanValue()) {
                        return null;
                    }
                    com.kwad.components.core.video.g gVar = new com.kwad.components.core.video.g(bVar, FeedVideoView.this.mAdTemplate);
                    if (com.kwad.components.core.video.g.isWaynePlayerReady()) {
                        return gVar;
                    }
                    return null;
                }
            };
            this.cG = interfaceC0796a;
            this.cx.setExternalPlayerListener(interfaceC0796a);
            com.kwad.components.core.video.e eVar = new com.kwad.components.core.video.e(this.mContext, this.mAdTemplate, this.cx, ksAdVideoPlayConfig);
            this.afc = eVar;
            eVar.setDataFlowAutoStart(ksAdVideoPlayConfig.isDataFlowAutoStart());
            this.cx.setController(this.afc);
            this.afc.setAutoRelease(false);
            if (com.kwad.sdk.core.config.e.Jg() == 2) {
                AdVideoPlayerViewCache.getInstance().a(M, this.cx);
            }
        } else {
            if (aVar.getTag() != null) {
                try {
                    this.cr = (List) this.cx.getTag();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            com.kwad.components.core.video.e eVar2 = (com.kwad.components.core.video.e) this.cx.getController();
            this.afc = eVar2;
            eVar2.setAutoRelease(false);
            this.afc.getAdTemplate().mAdWebVideoPageShowing = true;
        }
        this.cx.setVideoSoundEnable(ksAdVideoPlayConfig.isVideoSoundEnable());
        if (this.cx.getParent() != null) {
            ((ViewGroup) this.cx.getParent()).removeView(this.cx);
            this.afc.xC();
        }
        if (this.avc.getTag() != null) {
            RatioFrameLayout ratioFrameLayout = this.avc;
            ratioFrameLayout.removeView((View) ratioFrameLayout.getTag());
            this.avc.setTag(null);
        }
        this.avc.addView(this.cx);
        this.avc.setTag(this.cx);
        this.avn.setVisibility(8);
        this.avm.setVisibility(8);
        if (this.mAdInfo.adConversionInfo.h5Type == 1) {
            this.hI.setVisibility(8);
        } else {
            this.hI.setVisibility(0);
            this.hI.setText(this.mAdInfo.adBaseInfo.adDescription);
        }
        a(this.afc, this.cx);
    }

    public FeedVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.avr = 100;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.FeedVideoView.7
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoView.this.avn.setVisibility(8);
                FeedVideoView.this.avm.setVisibility(8);
                if (FeedVideoView.this.afc != null) {
                    FeedVideoView.this.afc.be(true);
                }
            }
        };
        this.avA = runnable;
        this.avB = new y(runnable);
    }

    public FeedVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.avr = 100;
        Runnable runnable = new Runnable() { // from class: com.kwad.components.core.widget.FeedVideoView.7
            @Override // java.lang.Runnable
            public final void run() {
                FeedVideoView.this.avn.setVisibility(8);
                FeedVideoView.this.avm.setVisibility(8);
                if (FeedVideoView.this.afc != null) {
                    FeedVideoView.this.afc.be(true);
                }
            }
        };
        this.avA = runnable;
        this.avB = new y(runnable);
    }

    private void a(com.kwad.components.core.video.a aVar, final com.kwad.sdk.core.video.videoview.a aVar2) {
        this.avq.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (FeedVideoView.this.avn.getVisibility() != 8) {
                    if (FeedVideoView.this.getHandler() != null) {
                        FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avA);
                        if (FeedVideoView.this.avv) {
                            return;
                        }
                        FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.avB, 1000L);
                        return;
                    }
                    return;
                }
                if (!FeedVideoView.this.cx.isCompleted()) {
                    FeedVideoView.this.avn.setVisibility(0);
                    FeedVideoView.this.avm.setVisibility(0);
                    if (FeedVideoView.this.afc != null) {
                        FeedVideoView.this.afc.be(false);
                    }
                    if (FeedVideoView.this.getHandler() != null) {
                        FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avA);
                        FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.avB, 5000L);
                        return;
                    }
                    return;
                }
                if (FeedVideoView.this.avr != 101) {
                    if (FeedVideoView.this.fU != null) {
                        FeedVideoView.this.fU.onClick(view);
                        return;
                    }
                    return;
                }
                FeedVideoView.this.avn.setVisibility(0);
                FeedVideoView.this.avm.setVisibility(8);
                if (FeedVideoView.this.afc != null) {
                    FeedVideoView.this.afc.be(false);
                }
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avA);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.avB, 5000L);
                }
            }
        });
        aVar.setVideoPlayCallback(new a.c() { // from class: com.kwad.components.core.widget.FeedVideoView.9
            private boolean eL = false;

            @Override // com.kwad.components.core.video.a.c
            public final void aq() {
                if (!FeedVideoView.this.avz) {
                    FeedVideoView.a(FeedVideoView.this, true);
                    if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.cx.setVideoSoundEnable(!com.kwad.sdk.core.response.b.a.at(FeedVideoView.this.mAdInfo));
                    }
                    if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.cx.setLooping(com.kwad.sdk.core.response.b.a.as(FeedVideoView.this.mAdInfo));
                    }
                }
                if (this.eL) {
                    return;
                }
                this.eL = true;
                com.kwad.components.core.p.a.vK().a(FeedVideoView.this.mAdTemplate, System.currentTimeMillis(), 1);
            }

            @Override // com.kwad.components.core.video.a.c
            public final void ar() {
                com.kwad.sdk.core.adlog.c.cq(FeedVideoView.this.mAdTemplate);
                FeedVideoView.this.avn.setVisibility(8);
                FeedVideoView.this.avm.setVisibility(8);
                FeedVideoView.this.avj.setProgress(100);
                FeedVideoView.this.ave.setText(bw.at(aVar2.getDuration()));
            }

            @Override // com.kwad.components.core.video.a.c
            public final void d(long j) {
                FeedVideoView.this.c(j);
                float duration = (j * 100.0f) / aVar2.getDuration();
                if (!FeedVideoView.this.avv) {
                    FeedVideoView.this.avj.setProgress((int) duration);
                    FeedVideoView.this.ave.setText(bw.at(j));
                }
                FeedVideoView.this.avd.setText(bw.at(aVar2.getDuration()));
            }

            @Override // com.kwad.components.core.video.a.c
            public final void onVideoPlayStart() {
                if (!FeedVideoView.this.avz) {
                    FeedVideoView.a(FeedVideoView.this, true);
                    if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.cx.setVideoSoundEnable(true ^ com.kwad.sdk.core.response.b.a.at(FeedVideoView.this.mAdInfo));
                    }
                    if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) != 0) {
                        FeedVideoView.this.cx.setLooping(com.kwad.sdk.core.response.b.a.as(FeedVideoView.this.mAdInfo));
                    }
                }
                com.kwad.sdk.core.adlog.c.cp(FeedVideoView.this.mAdTemplate);
                FeedVideoView.this.avd.setText(bw.at(aVar2.getDuration()));
            }
        });
        this.afc.setAdClickListener(new a.InterfaceC0737a() { // from class: com.kwad.components.core.widget.FeedVideoView.10
            @Override // com.kwad.components.core.video.a.InterfaceC0737a
            public final void a(int i, al.a aVar3) {
                int i2 = 171;
                int i3 = 2;
                boolean z = false;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            i2 = com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) != 0 ? 50 : 83;
                            i3 = 1;
                            z = true;
                        } else if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) == 0) {
                            i2 = 108;
                        }
                    } else if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) == 0) {
                        i2 = 82;
                    }
                } else if (com.kwad.sdk.core.response.b.a.ar(FeedVideoView.this.mAdInfo) == 0) {
                    i2 = 13;
                }
                com.kwad.components.core.e.d.a.a(new a.C0705a(FeedVideoView.this.getContext()).aF(FeedVideoView.this.mAdTemplate).ax(true).b(FeedVideoView.this.mApkDownloadHelper).aD(i3).as(z).au(true).aC(i2).d(aVar3).a(new a.b() { // from class: com.kwad.components.core.widget.FeedVideoView.10.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        FeedVideoView.this.zM();
                    }
                }));
            }
        });
        this.avj.setOnSeekBarChangeListener(new ScaleAnimSeekBar.a() { // from class: com.kwad.components.core.widget.FeedVideoView.11
            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.a
            public final void a(ScaleAnimSeekBar scaleAnimSeekBar, boolean z) {
                if (z) {
                    FeedVideoView.this.avj.bK(true);
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avB);
                    FeedVideoView.this.avv = true;
                    FeedVideoView.this.ave.setText(bw.at((int) ((aVar2.getDuration() * scaleAnimSeekBar.getProgress()) / scaleAnimSeekBar.getMaxProgress())));
                }
            }

            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.a
            public final void zU() {
                FeedVideoView.this.avj.bK(true);
                FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avB);
                FeedVideoView.this.avv = true;
            }

            @Override // com.kwad.sdk.core.view.ScaleAnimSeekBar.a
            public final void a(ScaleAnimSeekBar scaleAnimSeekBar) {
                FeedVideoView.this.avj.bK(false);
                aVar2.seekTo((int) ((aVar2.getDuration() * scaleAnimSeekBar.getProgress()) / scaleAnimSeekBar.getMaxProgress()));
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avB);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.avB, 5000L);
                }
                FeedVideoView.this.avv = false;
            }
        });
        this.avk.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (aVar2.isPaused() || aVar2.isIdle()) {
                    FeedVideoView.this.afc.xF();
                    FeedVideoView.this.avk.setImageDrawable(FeedVideoView.this.getResources().getDrawable(R.drawable.ksad_video_player_pause_btn));
                    FeedVideoView.this.avm.setImageDrawable(FeedVideoView.this.getResources().getDrawable(R.drawable.ksad_video_player_pause_center));
                } else if (aVar2.isPlaying()) {
                    FeedVideoView.this.afc.xE();
                    FeedVideoView.this.avm.setVisibility(0);
                    FeedVideoView.this.avm.setImageDrawable(FeedVideoView.this.getContext().getResources().getDrawable(R.drawable.ksad_video_play_176));
                    FeedVideoView.this.avk.setImageDrawable(FeedVideoView.this.getContext().getResources().getDrawable(R.drawable.ksad_video_player_play_btn));
                }
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avB);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.avB, 5000L);
                }
            }
        });
        this.avm.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (FeedVideoView.this.cx.isPaused() || FeedVideoView.this.cx.isIdle()) {
                    FeedVideoView.this.uS();
                } else if (FeedVideoView.this.cx.isPlaying()) {
                    FeedVideoView.this.xi();
                }
                if (FeedVideoView.this.getHandler() != null) {
                    FeedVideoView.this.getHandler().removeCallbacks(FeedVideoView.this.avB);
                    FeedVideoView.this.getHandler().postDelayed(FeedVideoView.this.avB, 5000L);
                }
            }
        });
        this.avo.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedVideoView.this.zS();
            }
        });
        this.avl.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.widget.FeedVideoView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (FeedVideoView.this.avr == 100) {
                    FeedVideoView.this.zR();
                } else if (FeedVideoView.this.avr == 101) {
                    FeedVideoView.this.zS();
                }
            }
        });
    }
}
