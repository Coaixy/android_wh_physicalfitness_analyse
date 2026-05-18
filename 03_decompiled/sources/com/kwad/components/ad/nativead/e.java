package com.kwad.components.ad.nativead;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.nativead.d;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.l.a;
import com.kwad.components.core.liveEnd.AdLiveEndCommonResultData;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveMessageListener;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveShopListener;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.af;
import com.kwad.components.core.webview.jshandler.ai;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.aq;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.ba;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.components.core.webview.jshandler.be;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.offline.api.core.adlive.IAdLiveEndRequest;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveMessageListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveShopListener;
import com.kwad.components.offline.api.core.adlive.model.AdLiveMessageInfo;
import com.kwad.components.offline.api.core.adlive.model.AdLiveShopInfo;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.internal.api.NativeAdExtraDataImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.widget.KSRelativeLayout;
import com.kwad.sdk.wrapper.m;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends KSRelativeLayout implements com.kwad.sdk.core.j.c {
    private OfflineOnAudioConflictListener cI;
    private List<Integer> cr;
    private boolean cw;
    private com.kwad.components.core.webview.a eW;
    private com.kwad.sdk.core.webview.b eX;
    private int eY;
    private final AdLivePlayStateListener eo;
    private a.b fK;
    private as.b fe;
    private com.kwad.components.core.widget.a.c fn;
    private IAdLiveOfflineView fx;
    private com.kwad.components.core.offline.a.c.a fy;
    private KSRelativeLayout hT;
    public IAdLivePlayModule hZ;
    private be iF;
    private az iG;
    private WebCardRegisterLiveMessageListener iH;
    private WebCardRegisterLiveShopListener iI;
    private ba.b iM;
    private ba.a iN;
    private IAdLiveEndRequest ja;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private KsAdWebView mAdWebView;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private Context mContext;
    private boolean mIsAudioEnable;
    private final l<com.kwad.components.core.liveEnd.a, AdLiveEndCommonResultData> mNetworking;
    private KsNativeAd.VideoPlayListener oW;
    private int oY;
    private int oZ;
    private d.a pf;
    private ImageView pr;
    private RelativeLayout ps;
    private AdBasePvFrameLayout pt;
    private KSAdVideoPlayConfigImpl pu;

    public e(@NonNull Context context) {
        super(context);
        this.oY = 0;
        this.oZ = 0;
        this.fe = new as.b() { // from class: com.kwad.components.ad.nativead.e.10
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar) {
                e.this.eY = aVar.status;
                if (e.this.eY != 1) {
                    e.this.mAdWebView.setVisibility(8);
                } else {
                    e.this.mAdWebView.setVisibility(0);
                }
            }
        };
        this.mNetworking = new l<com.kwad.components.core.liveEnd.a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.nativead.e.12
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: cM, reason: merged with bridge method [inline-methods] */
            public com.kwad.components.core.liveEnd.a createRequest() {
                return new com.kwad.components.core.liveEnd.a(e.this.ja);
            }

            @NonNull
            private static AdLiveEndCommonResultData u(String str) {
                AdLiveEndCommonResultData adLiveEndCommonResultData = new AdLiveEndCommonResultData();
                adLiveEndCommonResultData.parseJson(new JSONObject(str));
                return adLiveEndCommonResultData;
            }

            @Override // com.kwad.sdk.core.network.l
            public final boolean isPostByJson() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ AdLiveEndCommonResultData parseData(String str) {
                return u(str);
            }
        };
        this.eo = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.nativead.e.2
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayCompleted() {
                super.onLivePlayCompleted();
                if (e.this.oW != null) {
                    e.this.oW.onVideoPlayComplete();
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                if (e.this.oW != null) {
                    e.this.oW.onVideoPlayComplete();
                }
                String bl = com.kwad.sdk.core.response.b.a.bl(e.this.mAdInfo);
                if (TextUtils.isEmpty(bl)) {
                    return;
                }
                com.kwad.components.core.offline.a.c.a aVar = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
                if (aVar != null) {
                    e.this.ja = aVar.getAdLiveEndRequest(bl);
                }
                e.this.mNetworking.request(new o<com.kwad.components.core.liveEnd.a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.nativead.e.2.1
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onStartRequest(@NonNull com.kwad.components.core.liveEnd.a aVar2) {
                        super.onStartRequest(aVar2);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onSuccess(@NonNull com.kwad.components.core.liveEnd.a aVar2, @NonNull AdLiveEndCommonResultData adLiveEndCommonResultData) {
                        super.onSuccess(aVar2, adLiveEndCommonResultData);
                        ba.a aVar3 = new ba.a();
                        aVar3.status = 9;
                        aVar3.totalWatchingDuration = adLiveEndCommonResultData.totalWatchingDuration;
                        aVar3.watchingUserCount = adLiveEndCommonResultData.watchingUserCount;
                        aVar3.displayWatchingUserCount = adLiveEndCommonResultData.displayWatchingUserCount;
                        aVar3.likeUserCount = adLiveEndCommonResultData.likeUserCount;
                        aVar3.displayLikeUserCount = adLiveEndCommonResultData.displayLikeUserCount;
                        aVar3.liveDuration = adLiveEndCommonResultData.liveDuration;
                        if (e.this.iM != null) {
                            e.this.iM.a(aVar3);
                        } else {
                            e.this.iN = aVar3;
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onError(@NonNull com.kwad.components.core.liveEnd.a aVar2, int i, String str) {
                        super.onError(aVar2, i, str);
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayPause() {
                super.onLivePlayPause();
                try {
                    e.this.oW.onVideoPlayPause();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                e.this.c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                super.onLivePlayResume();
                com.kwad.components.core.l.a.tl().a(e.this.getCurrentVoiceItem());
                e eVar = e.this;
                eVar.hZ.setAudioEnabled(eVar.h(eVar.mIsAudioEnable), false);
                try {
                    e.this.oW.onVideoPlayResume();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                super.onLivePlayStart();
                com.kwad.components.core.l.a.tl().a(e.this.getCurrentVoiceItem());
                e eVar = e.this;
                eVar.hZ.setAudioEnabled(eVar.h(eVar.mIsAudioEnable), false);
                if (e.this.oW != null) {
                    e.this.oW.onVideoPlayStart();
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePrepared() {
                super.onLivePrepared();
                com.kwad.components.core.l.a.tl().a(e.this.getCurrentVoiceItem());
                try {
                    e.this.oW.onVideoPlayReady();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
                IAdLivePlayModule iAdLivePlayModule = e.this.hZ;
                if (iAdLivePlayModule != null) {
                    iAdLivePlayModule.setAudioEnabled(false, false);
                }
            }
        };
        this.cI = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.nativead.e.3
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                IAdLivePlayModule iAdLivePlayModule = e.this.hZ;
                if (iAdLivePlayModule != null) {
                    iAdLivePlayModule.setAudioEnabled(false, false);
                }
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }
        };
        initView();
    }

    private void bc() {
        com.kwad.sdk.core.webview.b bVar = new com.kwad.sdk.core.webview.b();
        this.eX = bVar;
        bVar.setAdTemplate(this.mAdTemplate);
        com.kwad.sdk.core.webview.b bVar2 = this.eX;
        bVar2.mScreenOrientation = 0;
        bVar2.baX = null;
        bVar2.ads = this.pt;
        bVar2.acz = this.mAdWebView;
        bVar2.mReportExtData = null;
        bVar2.baZ = false;
    }

    private void bd() {
        if (com.kwad.sdk.core.response.b.b.dC(this.mAdTemplate)) {
            fw();
        }
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    private boolean cH() {
        return this.eY == 1;
    }

    private void cI() {
        this.fx.registerLiveMessageListener(new AdLiveMessageListener() { // from class: com.kwad.components.ad.nativead.e.6
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveMessageListener
            public final void handleAdLiveMessage(List<AdLiveMessageInfo> list) {
                if (e.this.iH != null) {
                    e.this.iH.u(list);
                }
            }
        });
        this.fx.registerLiveShopListener(new AdLiveShopListener() { // from class: com.kwad.components.ad.nativead.e.7
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveShopListener
            public final void handleAdLiveShop(AdLiveShopInfo adLiveShopInfo) {
                if (e.this.iI != null) {
                    e.this.iI.a(adLiveShopInfo);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IAdLivePlayModule cu() {
        cv();
        IAdLiveOfflineView a2 = com.kwad.components.ad.j.c.a(this.fy, this.mContext, 3);
        this.fx = a2;
        if (a2 == null) {
            return null;
        }
        IAdLivePlayModule adLivePlayModule = this.fy.getAdLivePlayModule(a2, ServiceProvider.getSDKConfig().appId, String.valueOf(com.kwad.sdk.core.response.b.a.cu(this.mAdInfo)), com.kwad.sdk.core.response.b.a.cv(this.mAdInfo), com.kwad.sdk.core.response.b.a.cw(this.mAdInfo), com.kwad.sdk.core.response.b.e.eG(this.mAdTemplate));
        adLivePlayModule.setAudioEnabled(h(this.mIsAudioEnable), false);
        adLivePlayModule.registerAdLivePlayStateListener(this.eo);
        final View view = this.fx.getView();
        this.ps.removeAllViews();
        this.ps.addView(view);
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.nativead.e.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                e.this.d(view);
            }
        });
        cI();
        if (this.mIsAudioEnable) {
            com.kwad.components.core.t.a.aN(this.mContext).a(this.cI);
        }
        return adLivePlayModule;
    }

    private void cv() {
        String url = com.kwad.sdk.core.response.b.a.by(this.mAdInfo).getUrl();
        if (TextUtils.isEmpty(url)) {
            this.pr.setVisibility(8);
            return;
        }
        this.pr.setImageDrawable(null);
        KSImageLoader.loadImage(this.pr, url, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.nativead.e.5
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                return true;
            }
        });
        this.pr.setVisibility(0);
    }

    private void fr() {
        try {
            NativeAdExtraDataImpl nativeAdExtraDataImpl = this.mAdTemplate.mAdScene.nativeAdExtraData;
            this.oY = nativeAdExtraDataImpl.showLiveStatus;
            this.oZ = nativeAdExtraDataImpl.showLiveStyle;
        } catch (Throwable unused) {
        }
    }

    private void fv() {
        this.mAdWebView.setVisibility(8);
        bc();
        if (cH()) {
            this.mAdWebView.reload();
        } else {
            bd();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void fw() {
        bf();
        this.mAdWebView.setClientConfig(this.mAdWebView.getClientConfig().fm(this.mAdTemplate));
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.mAdWebView);
        this.eW = aVar;
        a(aVar);
        this.mAdWebView.addJavascriptInterface(this.eW, "KwaiAd");
        this.mAdWebView.loadUrl(com.kwad.sdk.core.response.b.b.dq(this.mAdTemplate));
    }

    @NonNull
    private com.kwad.sdk.core.webview.d.a.a getClickListener() {
        return new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.nativead.e.11
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                int i = aVar.aqv;
                if (aVar.PV) {
                    i = aVar.aqt ? 1 : 2;
                }
                boolean bg = com.kwad.sdk.core.response.b.a.bg(e.this.mAdInfo);
                com.kwad.sdk.core.webview.d.b.d dVar = aVar.aqw;
                String str = (dVar == null || TextUtils.isEmpty(dVar.Qk)) ? "" : aVar.aqw.Qk;
                a.C0705a aw = new a.C0705a(e.this.getContext()).aF(e.this.mAdTemplate).b(e.this.mApkDownloadHelper).as(false).aD(i).ay(aVar.PV).aw(bg);
                IAdLivePlayModule iAdLivePlayModule = e.this.hZ;
                com.kwad.components.core.e.d.a.a(aw.A(iAdLivePlayModule == null ? 0L : iAdLivePlayModule.getPlayDuration()).ao(str).au(true).a(new a.b() { // from class: com.kwad.components.ad.nativead.e.11.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        if (e.this.pf != null) {
                            e.this.pf.m(e.this.mAdWebView);
                        }
                    }
                }));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b getCurrentVoiceItem() {
        if (this.fK == null) {
            this.fK = new a.b(new a.c() { // from class: com.kwad.components.ad.nativead.e.4
                @Override // com.kwad.components.core.l.a.c
                public final void bF() {
                    e eVar = e.this;
                    if (eVar.hZ == null) {
                        eVar.hZ = eVar.cu();
                    }
                    e eVar2 = e.this;
                    IAdLivePlayModule iAdLivePlayModule = eVar2.hZ;
                    if (iAdLivePlayModule != null) {
                        iAdLivePlayModule.setAudioEnabled(eVar2.h(eVar2.mIsAudioEnable), false);
                    }
                }
            });
        }
        return this.fK;
    }

    private aq.a getOpenNewPageListener() {
        return new aq.a() { // from class: com.kwad.components.ad.nativead.e.9
            @Override // com.kwad.components.core.webview.jshandler.aq.a
            public final void a(com.kwad.components.core.webview.a.b bVar) {
                AdWebViewActivityProxy.launch(e.this.mContext, new AdWebViewActivityProxy.a.C0726a().aW(bVar.title).aX(bVar.url).aU(e.this.mAdTemplate).tZ());
            }
        };
    }

    private ba.c getRegisterLiveListener() {
        return new ba.c() { // from class: com.kwad.components.ad.nativead.e.8
            @Override // com.kwad.components.core.webview.jshandler.ba.c
            public final void a(ba.b bVar) {
                e.this.iM = bVar;
                if (e.this.iN != null) {
                    e.this.iM.a(e.this.iN);
                    e.this.iN = null;
                }
            }
        };
    }

    private void initView() {
        m.inflate(getContext(), R.layout.ksad_native_live_layout, this);
        AdBasePvFrameLayout adBasePvFrameLayout = (AdBasePvFrameLayout) findViewById(R.id.ksad_root_container);
        this.pt = adBasePvFrameLayout;
        this.pr = (ImageView) adBasePvFrameLayout.findViewById(R.id.ksad_live_bg_img);
        this.hT = (KSRelativeLayout) this.pt.findViewById(R.id.ksad_live_container);
        this.ps = (RelativeLayout) this.pt.findViewById(R.id.ksad_live_video_container);
        KsAdWebView ksAdWebView = (KsAdWebView) this.pt.findViewById(R.id.ksad_web_card_webView);
        this.mAdWebView = ksAdWebView;
        ksAdWebView.setBackgroundColor(0);
        this.fy = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
    }

    @Override // com.kwad.sdk.widget.KSRelativeLayout
    public final void ac() {
        super.ac();
        this.fn.zZ();
        this.fn.a(this);
    }

    @Override // com.kwad.sdk.widget.KSRelativeLayout
    public final void ad() {
        super.ad();
        this.fn.zZ();
        this.fn.b(this);
        IAdLivePlayModule iAdLivePlayModule = this.hZ;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onDestroy();
            this.hZ = null;
        }
        com.kwad.components.core.l.a.tl().c(this.fK);
        this.iN = null;
        this.iM = null;
        IAdLiveOfflineView iAdLiveOfflineView = this.fx;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.fx = null;
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        com.kwad.components.core.l.a.tl().a(getCurrentVoiceItem());
        IAdLivePlayModule iAdLivePlayModule = this.hZ;
        if (iAdLivePlayModule == null) {
            this.hZ = cu();
        } else {
            iAdLivePlayModule.onResume();
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        IAdLivePlayModule iAdLivePlayModule = this.hZ;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.onPause();
        }
        com.kwad.components.core.l.a.tl().c(this.fK);
    }

    public final void setInnerAdInteractionListener(d.a aVar) {
        this.pf = aVar;
    }

    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.oW = videoPlayListener;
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
                com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, ceil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(View view) {
        int width = this.hT.getWidth();
        int height = this.hT.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (height * 0.5625f), height);
        layoutParams.addRule(13, -1);
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(boolean z) {
        if (!z) {
            return false;
        }
        if (this.fK != null) {
            com.kwad.components.core.l.a.tl();
            if (!com.kwad.components.core.l.a.b(this.fK)) {
                return false;
            }
        }
        if (!com.kwad.sdk.core.config.e.hJ()) {
            return !com.kwad.components.core.t.a.aN(this.mContext).wD() ? com.kwad.components.core.t.a.aN(this.mContext).bd(false) : !com.kwad.components.core.t.a.aN(this.mContext).wC();
        }
        if (!this.cw) {
            this.cw = com.kwad.components.core.t.a.aN(this.mContext).bd(true);
        }
        return this.cw;
    }

    public final void a(Context context, AdTemplate adTemplate, @Nullable com.kwad.components.core.e.d.d dVar, @NonNull KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl) {
        this.mAdTemplate = adTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.mAdInfo = eM;
        this.mContext = context;
        this.pu = kSAdVideoPlayConfigImpl;
        this.mApkDownloadHelper = dVar;
        this.cr = com.kwad.sdk.core.response.b.a.bt(eM);
        this.fn = new g(getParent() == null ? this : (View) getParent());
        if (this.pu.getVideoSoundValue() != 0) {
            this.mIsAudioEnable = this.pu.isVideoSoundEnable();
        } else {
            this.mIsAudioEnable = com.kwad.sdk.core.response.b.a.cf(this.mAdInfo);
        }
        fr();
        fv();
    }

    private void a(com.kwad.components.core.webview.a aVar) {
        this.iF = new be();
        az azVar = new az();
        this.iG = azVar;
        aVar.a(azVar);
        aVar.a(new ac(this.eX, this.mApkDownloadHelper, getClickListener(), (byte) 0));
        aVar.a(new z(this.eX, this.mApkDownloadHelper, getClickListener()));
        aVar.a(new com.kwad.components.core.webview.tachikoma.b.f());
        aVar.a(new af(this.eX));
        aVar.a(new ai(this.eX));
        aVar.a(new ae(this.eX));
        aVar.a(new as(this.fe, com.kwad.sdk.core.response.b.b.dn(this.mAdTemplate)));
        aVar.a(new bc(this.eX, this.mApkDownloadHelper));
        aVar.a(new am(this.eX));
        aVar.b(new com.kwad.components.core.webview.jshandler.o(this.eX));
        aVar.b(new n(this.eX));
        aVar.a(this.iF);
        aVar.a(new aq(getOpenNewPageListener()));
        aVar.a(new com.kwad.components.core.webview.jshandler.g(this.oY, this.oZ));
        this.iI = new WebCardRegisterLiveShopListener();
        this.iH = new WebCardRegisterLiveMessageListener();
        aVar.a(this.iI);
        aVar.a(this.iH);
        aVar.a(new ba(getRegisterLiveListener()));
    }
}
