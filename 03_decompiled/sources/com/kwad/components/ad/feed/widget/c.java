package com.kwad.components.ad.feed.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.components.ad.widget.DownloadProgressView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.l.a;
import com.kwad.components.core.video.a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.model.FeedType;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.videoview.AdVideoPlayerViewCache;
import com.kwad.sdk.core.video.videoview.a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.widget.KSRelativeLayout;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class c extends a implements View.OnClickListener, com.kwad.sdk.widget.d {
    private KsAdVideoPlayConfig bZ;
    private a.InterfaceC0796a cG;
    private a.b cH;
    private OfflineOnAudioConflictListener cI;
    private List<Integer> cr;
    private boolean cw;
    private com.kwad.sdk.core.video.videoview.a cx;
    private volatile boolean eL;
    private com.kwad.sdk.widget.l eM;
    private TextView el;
    private final AdLivePlayStateListener eo;
    private a.b fK;
    private View fM;
    private IAdLiveOfflineView fx;
    private com.kwad.components.core.offline.a.c.a fy;
    private ImageView gD;
    private TextView gK;
    private TextView hI;
    private ImageView hK;
    private TextView hM;
    private TextView hN;
    private View hO;
    private DownloadProgressView hP;
    private boolean hQ;
    private int hR;
    protected KSRelativeLayout hT;
    private ImageView hU;
    private com.kwad.components.core.video.e hV;
    private d hW;
    private TextView hX;
    private final a.InterfaceC0737a hY;
    private IAdLivePlayModule hZ;
    private boolean ia;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private boolean mIsAudioEnable;
    private KsLogoView mLogoView;

    public c(@NonNull Context context) {
        super(context);
        this.mIsAudioEnable = false;
        this.eL = false;
        this.hQ = true;
        this.hR = 8;
        this.eM = new com.kwad.sdk.widget.l() { // from class: com.kwad.components.ad.feed.widget.c.1
            @Override // com.kwad.sdk.widget.l
            public final void aT() {
                com.kwad.sdk.utils.o.fp(c.this.mAdTemplate);
            }
        };
        this.hY = new a.InterfaceC0737a() { // from class: com.kwad.components.ad.feed.widget.c.4
            @Override // com.kwad.components.core.video.a.InterfaceC0737a
            public final void a(int i, al.a aVar) {
                int i2;
                int i3 = 2;
                boolean z = false;
                if (i == 1) {
                    i2 = 15;
                } else if (i == 2) {
                    i2 = 16;
                } else if (i != 3) {
                    i2 = 35;
                } else {
                    i2 = 39;
                    i3 = 1;
                    z = true;
                }
                c.this.cj();
                com.kwad.components.core.e.d.a.a(new a.C0705a(c.this.getContext()).aF(c.this.mAdTemplate).b(c.this.mApkDownloadHelper).aD(i3).as(z).au(true).aB(5).aC(i2).d(aVar).aw(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.c.4.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        c.this.zM();
                    }
                }));
            }
        };
        this.eo = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.c.8
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                c.this.hX.setVisibility(0);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                c.this.c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                super.onLivePlayResume();
                if (c.this.hZ != null) {
                    com.kwad.components.core.l.a.tl().a(c.this.getCurrentVoiceItem());
                    IAdLivePlayModule iAdLivePlayModule = c.this.hZ;
                    c cVar = c.this;
                    iAdLivePlayModule.setAudioEnabled(cVar.h(cVar.mIsAudioEnable), false);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                super.onLivePlayStart();
                if (c.this.hZ != null) {
                    com.kwad.components.core.l.a.tl().a(c.this.getCurrentVoiceItem());
                    IAdLivePlayModule iAdLivePlayModule = c.this.hZ;
                    c cVar = c.this;
                    iAdLivePlayModule.setAudioEnabled(cVar.h(cVar.mIsAudioEnable), false);
                }
            }
        };
        this.cI = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.feed.widget.c.10
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                c.b(c.this, false);
                if (c.this.cx != null) {
                    c.this.cx.setVideoSoundEnable(false);
                }
                if (c.this.hZ != null) {
                    c.this.hZ.setAudioEnabled(false, false);
                }
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }
        };
        this.cH = new a.b() { // from class: com.kwad.components.ad.feed.widget.c.2
            @Override // com.kwad.components.core.video.a.c
            public final void aq() {
                com.kwad.sdk.core.video.videoview.a aVar = c.this.cx;
                c cVar = c.this;
                aVar.setVideoSoundEnable(cVar.h(cVar.mIsAudioEnable));
            }

            @Override // com.kwad.components.core.video.a.c
            public final void ar() {
                if (com.kwad.components.ad.feed.a.b.cf() && c.this.hW == null) {
                    c.this.hW = new d(c.this.getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    c cVar = c.this;
                    cVar.addView(cVar.hW, layoutParams);
                    c.this.hW.cy();
                }
                if (c.this.hV.alJ != null && c.this.cw()) {
                    ((ViewGroup) c.this.hV.alJ.getParent()).removeView(c.this.hV.alJ);
                    c cVar2 = c.this;
                    cVar2.hT.addView(cVar2.hV.alJ);
                }
                com.kwad.sdk.core.adlog.c.cq(c.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.video.a.c
            public final void d(long j) {
                c.this.c(j);
            }

            @Override // com.kwad.components.core.video.a.b
            public final void onVideoPlayError(int i, int i2) {
                com.kwad.components.ad.feed.monitor.b.a(c.this.mAdTemplate, 2, 1, com.kwad.sdk.core.response.b.a.M(c.this.mAdInfo), i + PPSLabelView.Code + i2, SystemClock.elapsedRealtime() - c.this.hB);
            }

            @Override // com.kwad.components.core.video.a.c
            public final void onVideoPlayStart() {
                com.kwad.components.core.l.a.tl().a(c.this.getCurrentVoiceItem());
                if (c.this.hW != null && (c.this.hW.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) c.this.hW.getParent()).removeView(c.this.hW);
                    c.this.hW.cz();
                    c.this.hW = null;
                }
                com.kwad.components.ad.feed.monitor.b.a(c.this.mAdTemplate, 1, 1, com.kwad.sdk.core.response.b.a.M(c.this.mAdInfo), null, SystemClock.elapsedRealtime() - c.this.hB);
                com.kwad.sdk.core.adlog.c.cp(c.this.mAdTemplate);
            }
        };
    }

    private void cm() {
        this.hN = (TextView) findViewById(R.id.ksad_h5_desc);
        this.gK = (TextView) findViewById(R.id.ksad_h5_open_btn);
        this.hO = findViewById(R.id.ksad_h5_open_cover);
        this.hN.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        this.gK.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        this.hO.setOnClickListener(this);
        this.hN.setOnClickListener(this);
        this.gK.setOnClickListener(this);
        new com.kwad.sdk.widget.h(getContext(), this.hO, this);
        new com.kwad.sdk.widget.h(getContext(), this.hN, this);
        new com.kwad.sdk.widget.h(getContext(), this.gK, this);
    }

    private void cn() {
        this.gD = (ImageView) findViewById(R.id.ksad_app_icon);
        this.el = (TextView) findViewById(R.id.ksad_app_title);
        TextView textView = (TextView) findViewById(R.id.ksad_app_desc);
        this.hM = textView;
        com.kwad.sdk.c.a.a.a(this, this.gD, this.el, textView);
        new com.kwad.sdk.widget.h(getContext(), this.gD, this);
        new com.kwad.sdk.widget.h(getContext(), this.el, this);
        new com.kwad.sdk.widget.h(getContext(), this.hM, this);
        if (cw()) {
            this.el.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
        } else {
            this.el.setText(com.kwad.sdk.core.response.b.a.az(this.mAdInfo));
        }
        this.gD.setImageResource(R.drawable.ksad_default_app_icon);
        KSImageLoader.loadAppIcon(this.gD, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), this.mAdTemplate, this.hR);
        this.hM.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        if (this.hQ) {
            ck();
        }
    }

    private void cs() {
        com.kwad.components.core.offline.a.c.a aVar = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
        this.fy = aVar;
        if (aVar != null && aVar.tt() && com.kwad.sdk.core.response.b.a.cW(this.mAdInfo)) {
            this.ia = true;
            cv();
        }
    }

    private boolean ct() {
        IAdLiveOfflineView iAdLiveOfflineView = this.fx;
        if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || !this.ia) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) this.fx.getView().getParent();
        if (viewGroup != this.hT) {
            viewGroup.removeView(this.fx.getView());
            if (this.hT.getTag() != null) {
                KSRelativeLayout kSRelativeLayout = this.hT;
                kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                this.hT.setTag(null);
            }
            this.hT.addView(this.fx.getView());
            this.hT.setTag(this.fx.getView());
            IAdLivePlayModule adLivePlayModule = this.fy.getAdLivePlayModule(this.fx, ServiceProvider.getAppId(), String.valueOf(com.kwad.sdk.core.response.b.a.cu(this.mAdInfo)), com.kwad.sdk.core.response.b.a.cv(this.mAdInfo), com.kwad.sdk.core.response.b.a.cw(this.mAdInfo), com.kwad.sdk.core.response.b.e.eG(this.mAdTemplate));
            this.hZ = adLivePlayModule;
            adLivePlayModule.setAudioEnabled(this.mIsAudioEnable, false);
            this.hZ.registerAdLivePlayStateListener(this.eo);
        }
        IAdLivePlayModule iAdLivePlayModule = this.hZ;
        if (iAdLivePlayModule == null) {
            return true;
        }
        iAdLivePlayModule.onResume();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IAdLivePlayModule cu() {
        IAdLiveOfflineView a2 = com.kwad.components.ad.j.c.a(this.fy, this.mContext, 3);
        this.fx = a2;
        if (a2 == null) {
            return null;
        }
        IAdLivePlayModule adLivePlayModule = this.fy.getAdLivePlayModule(a2, ServiceProvider.getSDKConfig().appId, String.valueOf(com.kwad.sdk.core.response.b.a.cu(this.mAdInfo)), com.kwad.sdk.core.response.b.a.cv(this.mAdInfo), com.kwad.sdk.core.response.b.a.cw(this.mAdInfo), com.kwad.sdk.core.response.b.e.eG(this.mAdTemplate));
        adLivePlayModule.setAudioEnabled(h(this.mIsAudioEnable), false);
        adLivePlayModule.registerAdLivePlayStateListener(this.eo);
        final View view = this.fx.getView();
        if (this.hT.getTag() != null) {
            KSRelativeLayout kSRelativeLayout = this.hT;
            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
            this.hT.setTag(null);
        }
        this.hT.addView(view);
        this.hT.setTag(view);
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.widget.c.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                c.this.d(view);
            }
        });
        if (this.mIsAudioEnable) {
            com.kwad.components.core.t.a.aN(this.mContext).a(this.cI);
        }
        return adLivePlayModule;
    }

    private void cv() {
        String url = com.kwad.sdk.core.response.b.a.by(this.mAdInfo).getUrl();
        this.hU.setVisibility(0);
        this.fM.setVisibility(0);
        if (TextUtils.isEmpty(url)) {
            this.hU.setImageResource(R.drawable.ksad_ad_live_end);
        } else {
            this.hU.setImageDrawable(null);
            KSImageLoader.loadImage(this.hU, url, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.feed.widget.c.6
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
        }
    }

    private void cx() {
        this.hP.aw(this.mAdTemplate);
        this.hP.setOnClickListener(this);
        new com.kwad.sdk.widget.h(getContext(), this.hP, this);
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate, null, this.hP.getAppDownloadListener());
        this.mApkDownloadHelper = dVar;
        dVar.d(this.hP.getAppDownloadListener());
        this.mApkDownloadHelper.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b getCurrentVoiceItem() {
        if (this.fK == null) {
            this.fK = new a.b(new a.c() { // from class: com.kwad.components.ad.feed.widget.c.3
                @Override // com.kwad.components.core.l.a.c
                public final void bF() {
                    if (!c.this.ia) {
                        if (c.this.cx != null) {
                            com.kwad.sdk.core.video.videoview.a aVar = c.this.cx;
                            c cVar = c.this;
                            aVar.setVideoSoundEnable(cVar.h(cVar.mIsAudioEnable));
                            return;
                        }
                        return;
                    }
                    if (c.this.hZ == null) {
                        c cVar2 = c.this;
                        cVar2.hZ = cVar2.cu();
                    }
                    if (c.this.hZ != null) {
                        IAdLivePlayModule iAdLivePlayModule = c.this.hZ;
                        c cVar3 = c.this;
                        iAdLivePlayModule.setAudioEnabled(cVar3.h(cVar3.mIsAudioEnable), false);
                    }
                }
            });
        }
        return this.fK;
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        DownloadProgressView downloadProgressView;
        super.ac();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar == null || (downloadProgressView = this.hP) == null) {
            return;
        }
        dVar.b(downloadProgressView.getAppDownloadListener());
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        com.kwad.sdk.utils.o.fn(this.mAdTemplate);
        IAdLivePlayModule iAdLivePlayModule = this.hZ;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onDestroy();
            this.hZ = null;
        }
        IAdLiveOfflineView iAdLiveOfflineView = this.fx;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.fx = null;
        }
        com.kwad.components.core.l.a.tl().c(this.fK);
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bt() {
        super.bt();
        com.kwad.components.core.video.e eVar = this.hV;
        if (eVar != null) {
            eVar.setVideoPlayCallback(this.cH);
        }
        com.kwad.components.core.l.a.tl().a(getCurrentVoiceItem());
        if (this.ia) {
            IAdLivePlayModule iAdLivePlayModule = this.hZ;
            if (iAdLivePlayModule == null) {
                this.hZ = cu();
            } else {
                iAdLivePlayModule.onResume();
            }
        }
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bu() {
        super.bu();
        IAdLivePlayModule iAdLivePlayModule = this.hZ;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onPause();
        }
        com.kwad.components.core.l.a.tl().c(this.fK);
    }

    @Override // com.kwad.components.core.widget.b
    public void bw() {
        this.hI = (TextView) findViewById(R.id.ksad_ad_desc);
        this.hT = (KSRelativeLayout) findViewById(R.id.ksad_feed_ad_video_container);
        cr();
        this.hK = (ImageView) findViewById(R.id.ksad_ad_dislike);
        this.hU = (ImageView) findViewById(R.id.ksad_video_first_frame_container);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_ad_dislike_logo);
        this.hP = (DownloadProgressView) findViewById(R.id.ksad_app_download_btn);
        this.hX = (TextView) findViewById(R.id.ksad_live_end_text);
        this.fM = findViewById(R.id.ksad_live_end_bg_mantle);
    }

    @Override // com.kwad.components.core.widget.b
    public final void cq() {
        super.cq();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.c(this.hP.getAppDownloadListener());
        }
        if (this.mIsAudioEnable) {
            com.kwad.components.core.t.a.aN(this.mContext).b(this.cI);
        }
    }

    public void cr() {
        this.hT.setRatio(0.56f);
    }

    public final boolean cw() {
        if (FeedType.isNewVerticalType(com.kwad.sdk.core.response.b.e.fh(this.mAdTemplate))) {
            return com.kwad.sdk.core.response.b.e.fi(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_NOVEL_DEFAULT.getDefaultType() || com.kwad.sdk.core.response.b.e.fi(this.mAdTemplate) == FeedType.FeedDefaultType.FEED_VERTICAL_BISERIAL_DEFAULT.getDefaultType();
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        com.kwad.sdk.core.video.videoview.a aVar;
        if (view == this.hK) {
            zN();
            return;
        }
        if (view == this.hT && (aVar = this.cx) != null && aVar.isIdle()) {
            com.kwad.sdk.utils.o.fo(this.mAdTemplate);
            this.cx.setKsPlayLogParam(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate));
            this.cx.start();
            return;
        }
        if (view == this.hI) {
            i = 25;
        } else {
            if (view != this.hT) {
                if (view == this.hP || view == this.gK || view == this.hO) {
                    i = 1;
                } else if (view == this.gD) {
                    i = 13;
                } else if (view == this.el) {
                    i = 14;
                } else if (view == this.hM || view == this.hN) {
                    i = 101;
                } else if (view != this.cx) {
                    i = 35;
                }
            }
            i = 100;
        }
        a(this.cx, view == this.hP, view, i);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public void onWindowFocusChanged(boolean z) {
        IAdLivePlayModule iAdLivePlayModule;
        try {
            if (this.mAdInfo == null) {
                return;
            }
            super.onWindowFocusChanged(z);
            if (!z) {
                IAdLiveOfflineView iAdLiveOfflineView = this.fx;
                if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || (iAdLivePlayModule = this.hZ) == null) {
                    return;
                }
                iAdLivePlayModule.onPause();
                return;
            }
            if (ct()) {
                return;
            }
            com.kwad.sdk.core.video.videoview.a aVar = this.cx;
            if (aVar != null && this.hV != null) {
                ViewGroup viewGroup = (ViewGroup) aVar.getParent();
                if (this.cx.getParent() != this.hT) {
                    viewGroup.removeView(this.cx);
                    if (this.hT.getTag() != null) {
                        KSRelativeLayout kSRelativeLayout = this.hT;
                        kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                        this.hT.setTag(null);
                    }
                    this.hT.addView(this.cx);
                    this.hT.setTag(this.cx);
                    this.cx.setVideoSoundEnable(this.mIsAudioEnable);
                    this.mAdTemplate.mIsAudioEnable = this.mIsAudioEnable;
                    this.hV.setAdClickListener(this.hY);
                    this.hV.getAdTemplate().mAdWebVideoPageShowing = false;
                    this.hV.xG();
                    this.hV.setAutoRelease(true);
                }
            }
            AdInfo adInfo = this.mAdInfo;
            if (adInfo != null) {
                AdVideoPlayerViewCache.getInstance().remove(com.kwad.sdk.core.response.b.a.M(adInfo));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public void setRadiusDp(int i) {
        this.hR = i;
    }

    public void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        com.kwad.components.core.video.e eVar;
        IAdLivePlayModule iAdLivePlayModule;
        this.bZ = ksAdVideoPlayConfig;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                this.mIsAudioEnable = kSAdVideoPlayConfigImpl.isVideoSoundEnable();
            } else {
                this.mIsAudioEnable = com.kwad.sdk.core.response.b.a.cf(this.mAdInfo);
            }
            this.mAdTemplate.mIsAudioEnable = this.mIsAudioEnable;
            IAdLiveOfflineView iAdLiveOfflineView = this.fx;
            if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || (iAdLivePlayModule = this.hZ) == null) {
                com.kwad.sdk.core.video.videoview.a aVar = this.cx;
                if (aVar != null) {
                    aVar.setVideoSoundEnable(h(this.mIsAudioEnable));
                }
            } else {
                iAdLivePlayModule.setAudioEnabled(h(this.mIsAudioEnable), false);
            }
            if (this.mIsAudioEnable) {
                com.kwad.components.core.t.a.aN(this.mContext).a(this.cI);
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() == 0 || (eVar = this.hV) == null) {
                return;
            }
            eVar.setDataAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
        }
    }

    public void setmIsShowComplianceView(boolean z) {
        this.hQ = z;
    }

    public static /* synthetic */ boolean b(c cVar, boolean z) {
        cVar.cw = false;
        return false;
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(boolean z) {
        if (!z) {
            return false;
        }
        if (!com.kwad.sdk.core.config.e.hJ()) {
            return !com.kwad.components.core.t.a.aN(this.mContext).wD() ? com.kwad.components.core.t.a.aN(this.mContext).bd(false) : !com.kwad.components.core.t.a.aN(this.mContext).wC();
        }
        if (!this.cw) {
            this.cw = com.kwad.components.core.t.a.aN(this.mContext).bd(true);
        }
        return this.cw;
    }

    @Override // com.kwad.components.core.widget.b
    public final void d(@NonNull AdResultData adResultData) {
        super.d((c) adResultData);
        this.hI.setText(com.kwad.components.ad.feed.f.l(this.mAdTemplate));
        this.mLogoView.bh(this.mAdTemplate);
        cs();
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            findViewById(R.id.ksad_ad_download_container).setVisibility(0);
            findViewById(R.id.ksad_ad_h5_container).setVisibility(8);
            cn();
            cx();
        } else {
            findViewById(R.id.ksad_ad_h5_container).setVisibility(0);
            findViewById(R.id.ksad_ad_download_container).setVisibility(8);
            if (cw()) {
                cn();
            }
            cm();
        }
        this.hI.setOnClickListener(this);
        this.hT.setOnClickListener(this);
        this.hK.setOnClickListener(this);
        new com.kwad.sdk.widget.h(getContext(), this.hI, this);
        new com.kwad.sdk.widget.h(getContext(), this.hT, this);
        new com.kwad.sdk.widget.h(getContext(), this.hK, this);
        setOnClickListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@androidx.annotation.NonNull com.kwad.sdk.api.KsAdVideoPlayConfig r10) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.feed.widget.c.b(com.kwad.sdk.api.KsAdVideoPlayConfig):void");
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        onClick(view);
    }

    private void a(com.kwad.sdk.core.video.videoview.a aVar, boolean z, View view, final int i) {
        com.kwad.components.core.video.e eVar;
        if (aVar != null || this.ia) {
            String M = com.kwad.sdk.core.response.b.a.M(this.mAdInfo);
            if (!this.ia && (eVar = this.hV) != null) {
                eVar.setAutoRelease(false);
            }
            int i2 = (z || view == this.hP || view == this.gK || view == this.hO) ? 1 : 2;
            if (!this.ia) {
                AdVideoPlayerViewCache.getInstance().a(M, this.cx);
            }
            cj();
            a.C0705a as = new a.C0705a(getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(z);
            IAdLivePlayModule iAdLivePlayModule = this.hZ;
            com.kwad.components.core.e.d.a.a(as.A(iAdLivePlayModule == null ? 0L : iAdLivePlayModule.getPlayDuration()).aD(i2).aw(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.c.11
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    c.this.bO(i);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final View view) {
        view.post(new bi() { // from class: com.kwad.components.ad.feed.widget.c.7
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                int width = c.this.hT.getWidth();
                int height = c.this.hT.getHeight();
                if (width == 0 || height == 0) {
                    return;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (height * 0.5625f), height);
                layoutParams.addRule(13, -1);
                view.setLayoutParams(layoutParams);
            }
        });
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            a(this.cx, view == this.hP, view, 153);
        }
    }
}
