package com.kwad.components.core.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.kwad.components.core.video.f;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bw;
import com.kwad.sdk.widget.KSRelativeLayout;

@SuppressLint({"ViewConstructor"})
@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.core.video.videoview.b implements View.OnClickListener {
    protected ImageView Ed;
    protected TextView Ee;
    private int alA;
    private boolean alB;
    private KSRelativeLayout alC;
    private RelativeLayout alD;
    private boolean alE;
    private boolean alF;
    private LinearLayout alG;
    private LinearLayout alH;
    private ImageView alI;
    public ViewGroup alJ;
    protected TextView alK;
    private c alL;
    private InterfaceC0737a alM;
    protected com.kwad.components.core.video.a.a alN;
    protected View alO;
    protected final com.kwad.sdk.core.download.a.a alP;
    protected boolean alw;
    private boolean alx;
    protected boolean aly;
    private int alz;
    protected AdInfo mAdInfo;

    @NonNull
    protected AdTemplate mAdTemplate;
    protected com.kwad.components.core.e.d.d mApkDownloadHelper;
    protected Context mContext;
    protected ImageView pH;
    protected TextView pI;
    private ProgressBar qc;
    private boolean qr;

    /* renamed from: com.kwad.components.core.video.a$a, reason: collision with other inner class name */
    public interface InterfaceC0737a {
        void a(int i, al.a aVar);
    }

    public interface b extends c {
        void onVideoPlayError(int i, int i2);
    }

    public interface c {
        void aq();

        void ar();

        void d(long j);

        void onVideoPlayStart();
    }

    public a(Context context, @NonNull AdTemplate adTemplate, @NonNull com.kwad.sdk.core.video.videoview.c cVar) {
        super(context, cVar);
        this.alx = true;
        this.aly = false;
        this.alF = false;
        this.alP = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.core.video.a.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                a aVar = a.this;
                aVar.alK.setText(com.kwad.sdk.core.response.b.a.aI(aVar.mAdInfo));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                a aVar = a.this;
                aVar.alK.setText(com.kwad.sdk.core.response.b.a.cF(aVar.mAdTemplate));
            }

            @Override // com.kwad.sdk.core.download.a.a, com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadStarted() {
                a.this.alK.setText(com.kwad.sdk.core.response.b.a.ev(0));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                a aVar = a.this;
                aVar.bn(com.kwad.sdk.core.response.b.a.aI(aVar.mAdInfo));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                a aVar = a.this;
                aVar.alK.setText(com.kwad.sdk.core.response.b.a.af(aVar.mAdInfo));
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                a.this.alK.setText(com.kwad.sdk.core.response.b.a.Nq());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                a.this.alK.setText(com.kwad.sdk.core.response.b.a.ev(i));
            }
        };
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        init();
    }

    private void bO(int i) {
        try {
            InterfaceC0737a interfaceC0737a = this.alM;
            if (interfaceC0737a != null) {
                interfaceC0737a.a(i, this.alC.getTouchCoords());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void fE() {
        ViewGroup viewGroup = this.alJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    private void init() {
        this.alO = com.kwad.sdk.wrapper.m.inflate(this.mContext, R.layout.ksad_feed_video_palyer_controller, this);
        this.alC = (KSRelativeLayout) findViewById(R.id.ksad_video_root_container);
        this.alD = (RelativeLayout) findViewById(R.id.ksad_data_flow_container);
        this.pI = (TextView) findViewById(R.id.ksad_data_flow_play_tip);
        ImageView imageView = (ImageView) findViewById(R.id.ksad_data_flow_play_btn);
        this.pH = imageView;
        imageView.setOnClickListener(this);
        this.alG = (LinearLayout) findViewById(R.id.ksad_video_network_unavailable);
        this.alH = (LinearLayout) findViewById(R.id.ksad_video_error_container);
        this.qc = (ProgressBar) findViewById(R.id.ksad_video_progress);
        this.alI = (ImageView) findViewById(R.id.ksad_video_thumb_image);
        String url = com.kwad.sdk.core.response.b.a.by(this.mAdInfo).getUrl();
        if (TextUtils.isEmpty(url)) {
            this.alI.setVisibility(8);
        } else {
            this.alI.setImageDrawable(null);
            KSImageLoader.loadImage(this.alI, url, this.mAdTemplate);
            this.alI.setVisibility(0);
        }
        this.pI.setText(bw.at(com.kwad.sdk.core.response.b.a.N(this.mAdInfo) * 1000));
        this.alN = com.kwad.components.core.video.a.d.a(this.mAdTemplate, this.aYK.getMediaPlayerType(), false);
        xc();
    }

    private void setTopBottomVisible(boolean z) {
        if (this.alF) {
            return;
        }
        this.qc.setVisibility(z ? 0 : 8);
        this.alE = z;
    }

    private void xg() {
        this.alD.setVisibility(8);
    }

    public final void be(boolean z) {
        if (this.alF) {
            return;
        }
        if (!z) {
            this.qc.setVisibility(8);
        } else if (this.alE) {
            this.qc.setVisibility(0);
        }
    }

    public final void bn(String str) {
        TextView textView = (TextView) findViewById(R.id.ksad_app_download);
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }

    public void fD() {
        try {
            if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
                LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ksad_video_complete_app_container);
                this.Ed = (ImageView) findViewById(R.id.ksad_video_complete_app_icon);
                this.Ee = (TextView) findViewById(R.id.ksad_app_name);
                this.alK = (TextView) findViewById(R.id.ksad_app_download);
                KSImageLoader.loadAppIcon(this.Ed, com.kwad.sdk.core.response.b.e.eR(this.mAdTemplate), this.mAdTemplate, 12);
                this.Ee.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
                this.alK.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
                this.alJ = linearLayout;
                this.Ed.setOnClickListener(this);
                this.Ee.setOnClickListener(this);
                this.alK.setOnClickListener(this);
                com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate);
                this.mApkDownloadHelper = dVar;
                dVar.b(this.alP);
            } else {
                LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.ksad_video_complete_h5_container);
                TextView textView = (TextView) findViewById(R.id.ksad_h5_open);
                this.alK = textView;
                textView.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
                this.alK.setOnClickListener(this);
                this.alJ = linearLayout2;
            }
            this.alJ.setOnClickListener(this);
            this.alJ.setVisibility(0);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
    }

    public AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.pH) {
            this.alw = true;
            this.alx = true;
            startPlay();
        } else {
            if (view == this.Ed) {
                bO(1);
                return;
            }
            if (view == this.Ee) {
                bO(2);
            } else if (view == this.alK) {
                bO(3);
            } else {
                bO(4);
            }
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void onPlayStateChanged(int i) {
        com.kwad.components.core.video.a.a aVar;
        com.kwad.sdk.core.d.c.d("AdVideoPlayerController", "onPlayStateChanged playState=" + i);
        if (i == -1) {
            xq();
            setTopBottomVisible(false);
            this.alG.setVisibility(8);
            this.alH.setVisibility(0);
            c cVar = this.alL;
            if (cVar instanceof f.a) {
                ((f.a) cVar).onVideoPlayError(this.alz, this.alA);
            }
            c cVar2 = this.alL;
            if (cVar2 instanceof b) {
                ((b) cVar2).onVideoPlayError(this.alz, this.alA);
            }
            com.kwad.components.core.p.a.vK().g(this.mAdTemplate, this.alz, this.alA);
            com.kwad.components.core.video.a.a aVar2 = this.alN;
            if (aVar2 != null) {
                aVar2.onMediaPlayError(this.alz, this.alA);
                return;
            }
            return;
        }
        if (i == 9) {
            xq();
            this.mAdTemplate.setmCurPlayTime(-1L);
            setTopBottomVisible(false);
            if (!this.alB) {
                KSImageLoader.loadImage(this.alI, com.kwad.sdk.core.response.b.a.aa(this.mAdInfo), this.mAdTemplate);
                this.alI.setVisibility(0);
                fD();
            }
            c cVar3 = this.alL;
            if (cVar3 != null) {
                cVar3.ar();
            }
            com.kwad.components.core.video.a.a aVar3 = this.alN;
            if (aVar3 != null) {
                aVar3.onMediaPlayCompleted();
                return;
            }
            return;
        }
        if (i == 1) {
            xg();
            this.alG.setVisibility(8);
            this.alH.setVisibility(8);
            this.qc.setVisibility(8);
            fE();
            return;
        }
        if (i == 2) {
            c cVar4 = this.alL;
            if (cVar4 != null) {
                cVar4.onVideoPlayStart();
            }
            com.kwad.components.core.video.a.a aVar4 = this.alN;
            if (aVar4 != null) {
                aVar4.onMediaPlayStart();
            }
            setTopBottomVisible(true);
            xp();
            return;
        }
        if (i == 4) {
            c cVar5 = this.alL;
            if (cVar5 != null) {
                cVar5.aq();
            }
            this.alI.setVisibility(8);
            com.kwad.components.core.video.a.a aVar5 = this.alN;
            if (aVar5 != null) {
                aVar5.qL();
                this.alN.onMediaPlaying();
                return;
            }
            return;
        }
        if (i == 5) {
            com.kwad.components.core.video.a.a aVar6 = this.alN;
            if (aVar6 != null) {
                aVar6.onMediaPlayPaused();
                return;
            }
            return;
        }
        if (i != 6) {
            if (i == 7 && (aVar = this.alN) != null) {
                aVar.onVideoPlayBufferingPaused();
                return;
            }
            return;
        }
        com.kwad.components.core.video.a.a aVar7 = this.alN;
        if (aVar7 != null) {
            aVar7.onVideoPlayBufferingPlaying();
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void q(int i, int i2) {
        this.alA = i2;
        this.alz = i;
    }

    public void release() {
        this.aYK.release();
        com.kwad.components.core.video.a.a aVar = this.alN;
        if (aVar != null) {
            aVar.onRelease();
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    @UiThread
    public final void reset() {
        xq();
        this.qc.setProgress(0);
        this.qc.setSecondaryProgress(0);
        xg();
        this.alG.setVisibility(8);
        this.alH.setVisibility(8);
        this.qc.setVisibility(8);
        this.alI.setVisibility(8);
        this.alD.setVisibility(8);
        this.mAdTemplate.mVideoPlayerStatus.setVideoPlayerBehavior(1);
        fE();
    }

    public void setAdClickListener(InterfaceC0737a interfaceC0737a) {
        this.alM = interfaceC0737a;
    }

    public void setCanControlPlay(boolean z) {
        this.aly = z;
    }

    public void setDataAutoStart(boolean z) {
        this.alx = z;
    }

    public void setDataFlowAutoStart(boolean z) {
        this.qr = z;
    }

    public void setHideEnd(boolean z) {
        this.alB = z;
    }

    public void setVideoPlayCallback(c cVar) {
        this.alL = cVar;
    }

    public void startPlay() {
        if (!this.aYK.isIdle()) {
            if (this.aYK.isPaused() || this.aYK.OE()) {
                xh();
                this.aYK.restart();
                return;
            }
            return;
        }
        com.kwad.components.core.video.a.a aVar = this.alN;
        if (aVar != null) {
            aVar.onStart();
        }
        if (!aq.isNetworkConnected(this.mContext)) {
            xd();
            return;
        }
        xe();
        if (this.aly) {
            xh();
            this.aYK.start();
            return;
        }
        if (this.alx && aq.isWifiConnected(this.mContext)) {
            xh();
            this.aYK.start();
        } else if (!this.alx || (!this.qr && !this.alw)) {
            xf();
        } else {
            xh();
            this.aYK.start();
        }
    }

    public void xc() {
    }

    public final void xd() {
        this.alG.setVisibility(0);
    }

    public final void xe() {
        this.alG.setVisibility(8);
    }

    public final void xf() {
        this.alD.setVisibility(0);
        this.alI.setVisibility(0);
        this.mAdTemplate.mVideoPlayerStatus.setVideoPlayerBehavior(2);
    }

    public final void xh() {
        this.aYK.setKsPlayLogParam(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate));
    }

    public void xi() {
        this.aYK.pause();
    }

    @Override // com.kwad.sdk.core.video.videoview.b
    public final void xj() {
        long currentPosition = this.aYK.getCurrentPosition();
        long duration = this.aYK.getDuration();
        this.qc.setSecondaryProgress(this.aYK.getBufferPercentage());
        this.mAdTemplate.setmCurPlayTime(currentPosition);
        this.qc.setProgress((int) ((currentPosition * 100.0f) / duration));
        c cVar = this.alL;
        if (cVar != null) {
            cVar.d(currentPosition);
        }
    }

    public final void xk() {
        this.alF = true;
        this.qc.setVisibility(8);
    }
}
