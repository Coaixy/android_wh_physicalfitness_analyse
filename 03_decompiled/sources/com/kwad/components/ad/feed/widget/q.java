package com.kwad.components.ad.feed.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.components.ad.feed.d;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.l.a;
import com.kwad.components.core.liveEnd.AdLiveEndCommonResultData;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.video.a;
import com.kwad.components.core.webview.b;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveMessageListener;
import com.kwad.components.core.webview.jshandler.WebCardRegisterLiveShopListener;
import com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler;
import com.kwad.components.core.webview.jshandler.ad;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.al;
import com.kwad.components.core.webview.jshandler.aq;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.at;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.ba;
import com.kwad.components.core.webview.jshandler.bb;
import com.kwad.components.core.webview.jshandler.be;
import com.kwad.components.core.widget.b;
import com.kwad.components.model.FeedType;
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
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.adlog.a;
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
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.widget.KSRelativeLayout;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q extends com.kwad.components.core.widget.b<AdResultData, AdTemplate> implements View.OnClickListener, com.kwad.sdk.widget.d {
    private static final HashMap<Long, Double> iJ = new HashMap<>(8);
    private KsAdVideoPlayConfig bZ;
    private a.InterfaceC0796a cG;
    private OfflineOnAudioConflictListener cI;
    private List<Integer> cr;
    private boolean cw;
    private com.kwad.sdk.core.video.videoview.a cx;
    private int eY;
    private final AdLivePlayStateListener eo;
    private a.b fK;
    private View fM;
    private IAdLiveOfflineView fx;
    private com.kwad.components.core.offline.a.c.a fy;
    private long hB;
    private float hC;
    private float hD;
    private KSRelativeLayout hT;
    private ImageView hU;
    private com.kwad.components.core.video.e hV;
    private d hW;
    private final a.InterfaceC0737a hY;
    private IAdLivePlayModule hZ;
    private d.InterfaceC0643d ho;
    private RatioFrameLayout iB;
    private double iC;
    private LinearLayout iD;
    private TextView iE;
    private be iF;
    private az iG;
    private WebCardRegisterLiveMessageListener iH;
    private WebCardRegisterLiveShopListener iI;
    private boolean iK;
    private String iL;
    private ba.b iM;
    private ba.a iN;
    private com.kwad.components.core.widget.b iO;
    private boolean iP;
    private a iQ;
    private ViewGroup.MarginLayoutParams iR;
    private Handler iS;
    private e iT;
    private at iU;
    private boolean iV;
    private boolean iW;
    private com.kwad.components.core.webview.b iX;
    private com.kwad.components.core.webview.c iY;
    private b.a iZ;
    private boolean ia;
    private boolean isNative;
    private IAdLiveEndRequest ja;
    private KsAdWebView mAdWebView;

    @Nullable
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private boolean mIsAudioEnable;
    private final com.kwad.sdk.core.network.l<com.kwad.components.core.liveEnd.a, AdLiveEndCommonResultData> mNetworking;
    private int mWidth;

    public interface a {
        void d(int i, String str);
    }

    public q(@NonNull Context context) {
        super(context);
        this.eY = -1;
        this.mIsAudioEnable = false;
        this.isNative = false;
        this.iS = new Handler(Looper.getMainLooper());
        this.iV = false;
        this.iW = false;
        this.cI = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.feed.widget.q.1
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                q.a(q.this, false);
                if (q.this.cx != null) {
                    q.this.cx.setVideoSoundEnable(false);
                }
                if (q.this.hZ != null) {
                    q.this.hZ.setAudioEnabled(false, false);
                }
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }
        };
        this.iY = new AnonymousClass12();
        this.iZ = new b.a() { // from class: com.kwad.components.ad.feed.widget.q.14
            @Override // com.kwad.components.core.widget.b.a
            public final void onAdClicked() {
                if (q.this.auN != null) {
                    q.this.auN.onAdClicked();
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onAdShow() {
                if (q.this.auN != null && q.this.isNative) {
                    q.this.auN.onAdShow();
                }
                if (q.this.isNative) {
                    com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                    a.C0779a c0779a = new a.C0779a();
                    FeedType fromInt = FeedType.fromInt(q.this.mAdTemplate.type, q.this.mAdTemplate.defaultType);
                    if (fromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        fromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    c0779a.templateId = String.valueOf(fromInt.getType());
                    bVar.b(c0779a);
                    bVar.z((int) Math.ceil(q.this.iC), q.this.mWidth);
                    com.kwad.components.core.t.b.wE().a(q.this.mAdTemplate, null, bVar);
                    com.kwad.components.ad.feed.monitor.b.c(q.this.mAdTemplate, 1, 2);
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDislikeClicked() {
                if (q.this.auN != null) {
                    q.this.auN.onDislikeClicked();
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDownloadTipsDialogDismiss() {
                if (q.this.auN != null) {
                    q.this.auN.onDownloadTipsDialogDismiss();
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDownloadTipsDialogShow() {
                if (q.this.auN != null) {
                    q.this.auN.onDownloadTipsDialogShow();
                }
            }
        };
        this.mNetworking = new com.kwad.sdk.core.network.l<com.kwad.components.core.liveEnd.a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.feed.widget.q.16
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: cM, reason: merged with bridge method [inline-methods] */
            public com.kwad.components.core.liveEnd.a createRequest() {
                return new com.kwad.components.core.liveEnd.a(q.this.ja);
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
        this.eo = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.q.17
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                String bl = com.kwad.sdk.core.response.b.a.bl(q.this.mAdInfo);
                if (TextUtils.isEmpty(bl)) {
                    return;
                }
                com.kwad.components.core.offline.a.c.a aVar = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
                if (aVar != null) {
                    q.this.ja = aVar.getAdLiveEndRequest(bl);
                }
                q.this.mNetworking.request(new com.kwad.sdk.core.network.o<com.kwad.components.core.liveEnd.a, AdLiveEndCommonResultData>() { // from class: com.kwad.components.ad.feed.widget.q.17.1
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
                        if (q.this.iM != null) {
                            q.this.iM.a(aVar3);
                        } else {
                            q.this.iN = aVar3;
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
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                q.this.c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                com.kwad.components.core.l.a.tl().a(q.this.getCurrentVoiceItem());
                super.onLivePlayResume();
                IAdLivePlayModule iAdLivePlayModule = q.this.hZ;
                q qVar = q.this;
                iAdLivePlayModule.setAudioEnabled(qVar.h(qVar.mIsAudioEnable), false);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                com.kwad.components.core.l.a.tl().a(q.this.getCurrentVoiceItem());
                super.onLivePlayStart();
                IAdLivePlayModule iAdLivePlayModule = q.this.hZ;
                q qVar = q.this;
                iAdLivePlayModule.setAudioEnabled(qVar.h(qVar.mIsAudioEnable), false);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePrepared() {
                super.onLivePrepared();
                q.this.hZ.setAudioEnabled(false, false);
            }
        };
        this.hY = new a.InterfaceC0737a() { // from class: com.kwad.components.ad.feed.widget.q.11
            @Override // com.kwad.components.core.video.a.InterfaceC0737a
            public final void a(int i, al.a aVar) {
                int i2;
                int i3 = 2;
                boolean z = false;
                if (i == 1) {
                    i2 = 13;
                } else if (i == 2) {
                    i2 = 82;
                } else if (i != 3) {
                    i2 = 108;
                } else {
                    i2 = 83;
                    i3 = 1;
                    z = true;
                }
                q.this.cG();
                com.kwad.components.core.e.d.a.a(new a.C0705a(q.this.getContext()).aF(q.this.mAdTemplate).b(q.this.mApkDownloadHelper).aD(i3).as(z).au(true).aC(i2).d(aVar).aw(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.q.11.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        q.this.zM();
                    }
                }));
            }
        };
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface", "JavascriptInterface"})
    private void bd() {
        com.kwad.components.core.webview.b bVar = this.iX;
        if (bVar != null) {
            bVar.kQ();
        }
        this.mAdWebView.setVisibility(4);
        this.mAdWebView.setBackgroundColor(0);
        this.iX = new com.kwad.components.core.webview.b();
        this.iX.a(new b.a().be(this.mAdTemplate).bs(com.kwad.sdk.core.response.b.b.dn(this.mAdTemplate)).f(this.mAdWebView).m(this.iB).f(this.mApkDownloadHelper).a(this.iY));
        this.mAdWebView.loadUrl(com.kwad.sdk.core.response.b.b.dn(this.mAdTemplate));
        R r = this.mAdTemplate;
        com.kwad.components.ad.feed.monitor.b.a(r, com.kwad.sdk.core.response.b.b.dn(r));
        cE();
    }

    private void cE() {
        this.iS.postDelayed(new bi() { // from class: com.kwad.components.ad.feed.widget.q.13
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                q.this.mAdWebView.stopLoading();
                q.this.mAdWebView.setVisibility(8);
                q.this.a("0", 1, 6);
            }
        }, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cF() {
        float dt = com.kwad.sdk.core.response.b.b.dt(this.mAdTemplate);
        d.InterfaceC0643d interfaceC0643d = new d.InterfaceC0643d() { // from class: com.kwad.components.ad.feed.widget.q.18
            @Override // com.kwad.components.ad.feed.d.InterfaceC0643d
            public final boolean b(final double d) {
                if (!cb.r(q.this.iB, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !q.this.fs()) {
                    return false;
                }
                com.kwad.components.core.e.d.a.a(new a.C0705a(q.this.getContext()).aF(q.this.mAdTemplate).b(q.this.mApkDownloadHelper).aD(2).as(false).au(false).aC(157).aB(5).aw(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.q.18.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        com.kwad.sdk.core.d.c.d("FeedWebView", "convertEnable End" + com.kwad.sdk.core.response.b.e.eW(q.this.mAdTemplate));
                        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                        bVar.j(d);
                        bVar.dS(157);
                        q.this.c(bVar);
                    }
                }));
                return true;
            }
        };
        this.ho = interfaceC0643d;
        com.kwad.components.ad.feed.d.a(dt, this.mContext, interfaceC0643d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cG() {
        if (this.iP) {
            return;
        }
        this.iP = true;
        com.kwad.components.ad.feed.monitor.b.a(this.mAdTemplate, 2, getStayTime());
    }

    private boolean cH() {
        return this.eY == 1;
    }

    private void cI() {
        this.fx.registerLiveMessageListener(new AdLiveMessageListener() { // from class: com.kwad.components.ad.feed.widget.q.4
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveMessageListener
            public final void handleAdLiveMessage(List<AdLiveMessageInfo> list) {
                if (q.this.iH != null) {
                    q.this.iH.u(list);
                }
            }
        });
        this.fx.registerLiveShopListener(new AdLiveShopListener() { // from class: com.kwad.components.ad.feed.widget.q.5
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLiveShopListener
            public final void handleAdLiveShop(AdLiveShopInfo adLiveShopInfo) {
                if (q.this.iI != null) {
                    q.this.iI.a(adLiveShopInfo);
                }
            }
        });
    }

    private boolean ct() {
        IAdLiveOfflineView iAdLiveOfflineView = this.fx;
        if (iAdLiveOfflineView == null || iAdLiveOfflineView.getView() == null || this.hZ == null) {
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
            this.hZ.setAudioEnabled(h(this.mIsAudioEnable), false);
            IAdLivePlayModule adLivePlayModule = this.fy.getAdLivePlayModule(this.fx, ServiceProvider.getAppId(), String.valueOf(com.kwad.sdk.core.response.b.a.cu(this.mAdInfo)), com.kwad.sdk.core.response.b.a.cv(this.mAdInfo), com.kwad.sdk.core.response.b.a.cw(this.mAdInfo), com.kwad.sdk.core.response.b.e.eG(this.mAdTemplate));
            this.hZ = adLivePlayModule;
            adLivePlayModule.registerAdLivePlayStateListener(this.eo);
        }
        this.hZ.onResume();
        return true;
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
        if (this.hT.getTag() != null) {
            KSRelativeLayout kSRelativeLayout = this.hT;
            kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
            this.hT.setTag(null);
        }
        this.hT.addView(view);
        this.hT.setTag(view);
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.widget.q.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                q.this.d(view);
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
        this.hU.setVisibility(0);
        this.fM.setVisibility(0);
        if (TextUtils.isEmpty(url)) {
            this.hU.setImageResource(R.drawable.ksad_ad_live_end);
        } else {
            this.hU.setImageDrawable(null);
            KSImageLoader.loadImage(this.hU, url, this.mAdTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.feed.widget.q.6
                @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
                    decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                    return true;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b getCurrentVoiceItem() {
        if (this.fK == null) {
            this.fK = new a.b(new a.c() { // from class: com.kwad.components.ad.feed.widget.q.2
                @Override // com.kwad.components.core.l.a.c
                public final void bF() {
                    if (!q.this.ia) {
                        if (q.this.cx != null) {
                            com.kwad.sdk.core.video.videoview.a aVar = q.this.cx;
                            q qVar = q.this;
                            aVar.setVideoSoundEnable(qVar.h(qVar.mIsAudioEnable));
                            return;
                        }
                        return;
                    }
                    if (q.this.hZ == null) {
                        q qVar2 = q.this;
                        qVar2.hZ = qVar2.cu();
                    }
                    IAdLivePlayModule iAdLivePlayModule = q.this.hZ;
                    q qVar3 = q.this;
                    iAdLivePlayModule.setAudioEnabled(qVar3.h(qVar3.mIsAudioEnable), false);
                }
            });
        }
        return this.fK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public aq.a getOpenNewPageListener() {
        return new aq.a() { // from class: com.kwad.components.ad.feed.widget.q.19
            @Override // com.kwad.components.core.webview.jshandler.aq.a
            public final void a(com.kwad.components.core.webview.a.b bVar) {
                AdWebViewActivityProxy.launch(q.this.mContext, new AdWebViewActivityProxy.a.C0726a().aW(bVar.title).aX(bVar.url).aQ(true).aU(q.this.mAdTemplate).tZ());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ba.c getRegisterLiveListener() {
        return new ba.c() { // from class: com.kwad.components.ad.feed.widget.q.15
            @Override // com.kwad.components.core.webview.jshandler.ba.c
            public final void a(ba.b bVar) {
                q.this.iM = bVar;
                if (q.this.iN != null) {
                    q.this.iM.a(q.this.iN);
                    q.this.iN = null;
                }
            }
        };
    }

    private a.b getVideoPlayCallback() {
        return new a.b() { // from class: com.kwad.components.ad.feed.widget.q.8
            private boolean eL = false;

            @Override // com.kwad.components.core.video.a.c
            public final void aq() {
                if (!this.eL) {
                    this.eL = true;
                    com.kwad.components.core.p.a.vK().a(q.this.mAdTemplate, System.currentTimeMillis(), 1);
                }
                com.kwad.sdk.core.video.videoview.a aVar = q.this.cx;
                q qVar = q.this;
                aVar.setVideoSoundEnable(qVar.h(qVar.mIsAudioEnable));
            }

            @Override // com.kwad.components.core.video.a.c
            public final void ar() {
                com.kwad.sdk.core.adlog.c.cq(q.this.mAdTemplate);
                q.this.iF.bV(9);
                q.this.hT.setVisibility(8);
                if (com.kwad.components.ad.feed.a.b.cf() && q.this.hW == null && !q.this.iV) {
                    q.this.hW = new d(q.this.mContext);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    q qVar = q.this;
                    qVar.addView(qVar.hW, layoutParams);
                    q.this.hW.cy();
                }
            }

            @Override // com.kwad.components.core.video.a.c
            public final void d(long j) {
                q.this.c(j);
            }

            @Override // com.kwad.components.core.video.a.b
            public final void onVideoPlayError(int i, int i2) {
                com.kwad.components.ad.feed.monitor.b.a(q.this.mAdTemplate, 2, 1, com.kwad.sdk.core.response.b.a.M(q.this.mAdInfo), i + PPSLabelView.Code + i2, SystemClock.elapsedRealtime() - q.this.hB);
            }

            @Override // com.kwad.components.core.video.a.c
            public final void onVideoPlayStart() {
                com.kwad.components.core.l.a.tl().a(q.this.getCurrentVoiceItem());
                com.kwad.components.ad.feed.monitor.b.a(q.this.mAdTemplate, 1, 1, com.kwad.sdk.core.response.b.a.M(q.this.mAdInfo), null, SystemClock.elapsedRealtime() - q.this.hB);
                com.kwad.sdk.core.adlog.c.cp(q.this.mAdTemplate);
                q.this.iF.bV(3);
                if (q.this.hW != null && (q.this.hW.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) q.this.hW.getParent()).removeView(q.this.hW);
                    q.this.hW.cz();
                    q.this.hW = null;
                }
                if (q.this.iT == null && com.kwad.sdk.core.response.b.b.dr(q.this.mAdTemplate) && q.this.iV) {
                    q.this.iT = new e(q.this.mContext);
                    q.this.hT.addView(q.this.iT, new FrameLayout.LayoutParams(-1, -1));
                    q.this.iT.setOnViewEventListener(new com.kwad.sdk.widget.d() { // from class: com.kwad.components.ad.feed.widget.q.8.1
                        @Override // com.kwad.sdk.widget.d
                        public final void a(View view) {
                            if (com.kwad.sdk.core.response.b.b.ds(q.this.mAdTemplate)) {
                                return;
                            }
                            q.this.E(158);
                        }

                        @Override // com.kwad.sdk.widget.d
                        public final void b(View view) {
                            if (com.kwad.sdk.core.response.b.b.ds(q.this.mAdTemplate) || !com.kwad.sdk.core.response.b.d.eB(q.this.mAdTemplate)) {
                                return;
                            }
                            q.this.E(153);
                        }
                    });
                    q.this.iT.a(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.feed.widget.q.8.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            q.this.iU.bU(1);
                            q.this.hT.removeView(q.this.iT);
                        }
                    });
                }
            }
        };
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bt() {
        super.bt();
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
    public final void bw() {
        com.kwad.components.ad.feed.monitor.b.ci();
        this.iB = (RatioFrameLayout) findViewById(R.id.ksad_container);
        this.hT = (KSRelativeLayout) findViewById(R.id.ksad_feed_ad_video_container);
        this.iD = (LinearLayout) findViewById(R.id.ksad_video_immerse_text_container);
        this.iE = (TextView) findViewById(R.id.ksad_video_immerse_text);
        this.hU = (ImageView) findViewById(R.id.ksad_video_first_frame_container);
        this.fM = findViewById(R.id.ksad_live_end_bg_mantle);
    }

    @Override // com.kwad.components.core.widget.b
    public final void cq() {
        super.cq();
        if (this.eY == 1 || this.iK) {
            return;
        }
        this.mAdWebView.stopLoading();
        this.mAdWebView.setVisibility(8);
        a("0", 1, 3);
    }

    @Override // com.kwad.components.core.widget.b
    public final int getLayoutId() {
        return R.layout.ksad_feed_webview;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (!com.kwad.sdk.core.config.e.Kd() || !com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (com.kwad.sdk.core.response.b.b.cM(this.mAdTemplate) == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        b(motionEvent);
        if ((action == 2 || action == 3) && this.mAdWebView != null && !this.isNative && Math.abs(motionEvent.getX() - this.hC) > 0.0f) {
            this.mAdWebView.requestDisallowInterceptTouchEvent(true);
            double abs = Math.abs(motionEvent.getX() - this.hC);
            double abs2 = Math.abs(motionEvent.getY() - this.hD);
            if (Math.tan(r1.maxRange) * abs < abs2 || Math.tan(r1.minRange) * abs < abs2) {
                this.mAdWebView.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        IAdLivePlayModule iAdLivePlayModule;
        ViewGroup viewGroup;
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
            if (aVar != null && (viewGroup = (ViewGroup) aVar.getParent()) != this.hT) {
                viewGroup.removeView(this.cx);
                if (this.hT.getTag() != null) {
                    KSRelativeLayout kSRelativeLayout = this.hT;
                    kSRelativeLayout.removeView((View) kSRelativeLayout.getTag());
                    this.hT.setTag(null);
                }
                this.hT.addView(this.cx);
                this.hT.setTag(this.cx);
                this.cx.setVideoSoundEnable(this.mIsAudioEnable);
                this.hV.setVideoPlayCallback(getVideoPlayCallback());
                this.hV.setAdClickListener(this.hY);
                this.hV.getAdTemplate().mAdWebVideoPageShowing = false;
                this.hV.xG();
                this.hV.setAutoRelease(true);
            }
            AdInfo adInfo = this.mAdInfo;
            if (adInfo != null) {
                AdVideoPlayerViewCache.getInstance().remove(com.kwad.sdk.core.response.b.a.M(adInfo));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void setMargin(int i) {
    }

    public final void setPreloadListener(a aVar) {
        a aVar2 = this.iQ;
        if (aVar2 != null) {
            aVar2.d(this.eY == 1 ? 2 : 1, "");
        }
        this.iQ = aVar;
    }

    public final void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        com.kwad.components.core.video.e eVar;
        IAdLivePlayModule iAdLivePlayModule;
        this.bZ = ksAdVideoPlayConfig;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                boolean isVideoSoundEnable = kSAdVideoPlayConfigImpl.isVideoSoundEnable();
                this.mIsAudioEnable = isVideoSoundEnable;
                R r = this.mAdTemplate;
                if (r != 0) {
                    r.mIsAudioEnable = isVideoSoundEnable;
                }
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
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() == 0 || (eVar = this.hV) == null) {
                return;
            }
            eVar.setDataAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
        }
    }

    public final void setWidth(int i) {
        if (i <= 0) {
            i = getContext().getResources().getDisplayMetrics().widthPixels;
        }
        this.mWidth = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(final int i) {
        cG();
        com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aD(1).as(true).aC(i).aB(5).au(false).aw(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.q.9
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                q.this.bO(i);
            }
        }));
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

    private void p(AdTemplate adTemplate) {
        if (this.iW) {
            return;
        }
        if (com.kwad.sdk.core.response.b.a.cW(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            this.mAdWebView = (KsAdWebView) findViewById(R.id.ksad_web_bottom_card_webView);
        } else {
            this.mAdWebView = (KsAdWebView) findViewById(R.id.ksad_web_default_bottom_card_webView);
        }
        this.iW = true;
    }

    private static float q(AdTemplate adTemplate) {
        int i = adTemplate.type;
        if (i == 1) {
            return 0.6013f;
        }
        return (i == 2 || i == 3) ? 0.283f : 0.968f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(AdTemplate adTemplate) {
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate);
        this.mApkDownloadHelper = dVar;
        dVar.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (iJ.get(Long.valueOf(this.mAdTemplate.posId)) != null) {
            this.iB.setRatio(r5.floatValue());
        } else if (com.kwad.sdk.core.response.b.b.dw(this.mAdTemplate) > 0.0d) {
            this.iB.setRatio(com.kwad.sdk.core.response.b.b.dw(this.mAdTemplate));
        } else if (this.iB.getRatio() == 0.0d) {
            this.iB.setRatio(q(this.mAdTemplate));
        }
        com.kwad.components.core.offline.a.c.a aVar = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
        this.fy = aVar;
        if (aVar != null && aVar.tt() && com.kwad.sdk.core.response.b.a.cW(this.mAdInfo)) {
            this.ia = true;
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void Y() {
        az azVar;
        b.a aVar;
        if (!this.mAdTemplate.mPvReported && (aVar = this.auN) != null && this.isNative) {
            aVar.onAdShow();
            com.kwad.components.ad.feed.monitor.b.c(this.mAdTemplate, 1, 2);
        }
        if (this.isNative || (azVar = this.iG) == null) {
            return;
        }
        azVar.yx();
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
        if (this.ho != null) {
            com.kwad.components.ad.feed.d.a(com.kwad.sdk.core.response.b.b.dt(this.mAdTemplate), this.mContext, this.ho);
        }
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        this.iS.removeCallbacksAndMessages(null);
        com.kwad.sdk.utils.o.fn(this.mAdTemplate);
        d.InterfaceC0643d interfaceC0643d = this.ho;
        if (interfaceC0643d != null) {
            com.kwad.components.ad.feed.d.a(interfaceC0643d);
        }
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
        this.iM = null;
        this.iN = null;
    }

    public static /* synthetic */ boolean d(q qVar, boolean z) {
        qVar.iV = true;
        return true;
    }

    private void b(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return;
        }
        this.hC = motionEvent.getX();
        this.hD = motionEvent.getY();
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
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        p(r);
        r.realShowType = 2;
        super.d((q) adResultData);
        if (this.iK) {
            com.kwad.components.core.widget.b bVar = this.iO;
            if (bVar != null) {
                bVar.d((com.kwad.components.core.widget.b) adResultData);
                com.kwad.components.core.widget.b bVar2 = this.iO;
                if (bVar2 instanceof c) {
                    ((c) bVar2).b(this.bZ);
                    return;
                }
                return;
            }
            return;
        }
        if (!com.kwad.sdk.core.response.b.b.dx(this.mAdTemplate)) {
            a("0", 0, 1);
            return;
        }
        if (!cH()) {
            r(this.mAdTemplate);
        }
        try {
            String str = this.iL;
            if (str == null || !str.equals(r.mOriginJString)) {
                if (cH()) {
                    this.mAdWebView.reload();
                } else {
                    this.eY = -2;
                    bd();
                }
            }
        } catch (Throwable unused) {
            a("0", 0, 2);
        }
        this.iL = r.mOriginJString;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@androidx.annotation.NonNull com.kwad.sdk.api.KsAdVideoPlayConfig r11) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.feed.widget.q.b(com.kwad.sdk.api.KsAdVideoPlayConfig):void");
    }

    /* renamed from: com.kwad.components.ad.feed.widget.q$12, reason: invalid class name */
    public class AnonymousClass12 extends com.kwad.components.core.webview.c {
        public AnonymousClass12() {
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(com.kwad.components.core.webview.a aVar, com.kwad.sdk.core.webview.b bVar) {
            bVar.baZ = false;
            aVar.a(new com.kwad.components.core.webview.jshandler.h(q.this.mAdTemplate.loadType));
            q.this.iF = new be();
            aVar.a(q.this.iF);
            aVar.a(new aq(q.this.getOpenNewPageListener()));
            aVar.a(new WebCardVideoPositionHandler(new WebCardVideoPositionHandler.a() { // from class: com.kwad.components.ad.feed.widget.q.12.1
                @Override // com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler.a
                public final void a(WebCardVideoPositionHandler.VideoPosition videoPosition) {
                    if (q.this.mAdInfo != null) {
                        if (com.kwad.sdk.core.response.b.a.bg(q.this.mAdInfo) || q.this.ia) {
                            q qVar = q.this;
                            qVar.iR = (ViewGroup.MarginLayoutParams) qVar.hT.getLayoutParams();
                            int ceil = (int) Math.ceil(q.this.iC);
                            int i = q.this.mWidth;
                            if (videoPosition.widthRation == 0.0d) {
                                videoPosition.widthRation = 0.9200000166893005d;
                                videoPosition.leftMarginRation = 0.03999999910593033d;
                            }
                            q.this.iR.topMargin = (int) (videoPosition.topMarginRation * ceil);
                            double d = i;
                            q.this.iR.leftMargin = (int) (videoPosition.leftMarginRation * d);
                            q.this.iR.width = (int) (d * videoPosition.widthRation);
                            q.this.iR.height = (int) (q.this.iR.width * videoPosition.heightWidthRation);
                            q.this.hT.setRadius(videoPosition.borderRadius);
                            q.this.hT.setLayoutParams(q.this.iR);
                            q.this.hT.setVisibility(0);
                            if (!(q.this.bZ instanceof KSAdVideoPlayConfigImpl) || ((KSAdVideoPlayConfigImpl) q.this.bZ).getVideoSoundValue() == 0) {
                                q qVar2 = q.this;
                                qVar2.mIsAudioEnable = com.kwad.sdk.core.response.b.a.cf(qVar2.mAdInfo);
                            } else {
                                q qVar3 = q.this;
                                qVar3.mIsAudioEnable = qVar3.bZ.isVideoSoundEnable();
                            }
                            q.this.mAdTemplate.mIsAudioEnable = q.this.mIsAudioEnable;
                            q qVar4 = q.this;
                            qVar4.cr = com.kwad.sdk.core.response.b.a.bt(qVar4.mAdInfo);
                            if (!q.this.ia) {
                                q qVar5 = q.this;
                                qVar5.b(qVar5.bZ);
                            } else if (q.this.hZ != null) {
                                IAdLivePlayModule iAdLivePlayModule = q.this.hZ;
                                q qVar6 = q.this;
                                iAdLivePlayModule.setAudioEnabled(qVar6.h(qVar6.mIsAudioEnable), false);
                            }
                        }
                    }
                }
            }));
            aVar.a(new ad(bVar, new ad.a() { // from class: com.kwad.components.ad.feed.widget.q.12.2
                @Override // com.kwad.components.core.webview.jshandler.ad.a
                public final void cK() {
                    q.this.iS.post(new bi() { // from class: com.kwad.components.ad.feed.widget.q.12.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            q.this.zN();
                        }
                    });
                }
            }));
            aVar.a(new bb(new bb.a() { // from class: com.kwad.components.ad.feed.widget.q.12.3
                @Override // com.kwad.components.core.webview.jshandler.bb.a
                public final void cL() {
                    q.d(q.this, true);
                    q.this.cF();
                }
            }));
            q.this.iU = new at();
            aVar.a(q.this.iU);
            if (q.this.ia) {
                aVar.a(new com.kwad.components.core.webview.jshandler.g(1, 1));
                q.this.iI = new WebCardRegisterLiveShopListener();
                q.this.iH = new WebCardRegisterLiveMessageListener();
                aVar.a(q.this.iI);
                aVar.a(q.this.iH);
                aVar.a(new ba(q.this.getRegisterLiveListener()));
            }
        }

        @Override // com.kwad.components.core.webview.c
        public final void b(ae.a aVar) {
            aVar.height = 0;
            aVar.width = q.this.mWidth;
        }

        @Override // com.kwad.components.core.webview.c
        public final void onAdShow() {
            super.onAdShow();
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.widget.q.12.4
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (q.this.auN == null || q.this.isNative) {
                        return;
                    }
                    q.this.auN.onAdShow();
                    com.kwad.components.ad.feed.monitor.b.c(q.this.mAdTemplate, 2, 2);
                }
            });
        }

        @Override // com.kwad.components.core.webview.c
        public final void onPageFinished() {
            com.kwad.components.ad.feed.monitor.b.a(q.this.mAdTemplate, com.kwad.sdk.core.response.b.b.dn(q.this.mAdTemplate), System.currentTimeMillis() - q.this.mAdWebView.getLoadTime());
        }

        @Override // com.kwad.components.core.webview.c
        public final void onReceivedHttpError(int i, String str, String str2) {
            q.this.a("1", 2, 5);
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(az azVar) {
            q.this.iG = azVar;
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(al.a aVar) {
            if (q.this.isNative) {
                return;
            }
            q.this.mAdWebView.setVisibility(0);
            if (q.this.iC == 0.0d) {
                q.this.iC = aVar.height;
                q.this.iB.setRatio((float) r0);
                q.iJ.put(Long.valueOf(q.this.mAdTemplate.posId), Double.valueOf(aVar.height / q.this.mWidth));
            }
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            String str;
            q.this.cG();
            int i = aVar.aqv;
            if (aVar.PV) {
                i = aVar.aqt ? 1 : 2;
            }
            boolean bg = com.kwad.sdk.core.response.b.a.bg(q.this.mAdInfo);
            com.kwad.sdk.core.webview.d.b.d dVar = aVar.aqw;
            if (dVar != null && !TextUtils.isEmpty(dVar.Qk)) {
                str = aVar.aqw.Qk;
            } else {
                str = "";
            }
            com.kwad.components.core.e.d.a.a(new a.C0705a(q.this.getContext()).aF(q.this.mAdTemplate).b(q.this.mApkDownloadHelper).as(q.a(q.this, aVar)).aD(i).aC(aVar.mO).ao(str).aB(5).ay(aVar.PV).aw(bg).A(q.this.hZ == null ? 0L : q.this.hZ.getPlayDuration()).au(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.q.12.5
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    if (q.this.auN != null) {
                        q.this.auN.onAdClicked();
                    }
                }
            }));
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(as.a aVar) {
            if (q.this.iK) {
                return;
            }
            q.this.eY = aVar.status;
            if (q.this.eY != 1) {
                q.this.a("3", 3, 4);
                return;
            }
            q.this.iS.removeCallbacksAndMessages(null);
            if (q.this.iO != null) {
                q.this.iO.setVisibility(8);
            }
            q.this.mAdWebView.setVisibility(0);
            com.kwad.components.core.p.a.vK().aZ(q.this.mAdTemplate);
            if (q.this.iQ != null) {
                q.this.iQ.d(2, "");
            }
        }
    }

    public static /* synthetic */ boolean a(q qVar, com.kwad.sdk.core.webview.d.b.a aVar) {
        return b(aVar);
    }

    public static /* synthetic */ boolean a(q qVar, boolean z) {
        qVar.cw = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, int i2) {
        int i3;
        com.kwad.sdk.core.d.c.d("FeedWebView", "handleWebViewError " + str);
        this.iS.removeCallbacksAndMessages(null);
        if (this.iK) {
            return;
        }
        this.iK = true;
        if (this.mAdWebView != null) {
            R r = this.mAdTemplate;
            com.kwad.components.ad.feed.monitor.b.a(r, com.kwad.sdk.core.response.b.b.dn(r), System.currentTimeMillis() - this.mAdWebView.getLoadTime(), i);
        }
        com.kwad.components.core.p.a vK = com.kwad.components.core.p.a.vK();
        AdTemplate adTemplate = this.mAdTemplate;
        vK.b(adTemplate, com.kwad.sdk.core.response.b.b.dn(adTemplate), str);
        try {
            i3 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            com.kwad.sdk.core.d.c.d("FeedWebView", "handleWebViewError errorCode exception" + str);
            i3 = 0;
        }
        com.kwad.components.ad.feed.monitor.b.a(i3, com.kwad.sdk.core.response.b.a.bi(this.mAdInfo), this.mAdTemplate, i2);
        a aVar = this.iQ;
        if (aVar != null) {
            aVar.d(1, str);
        }
        this.iQ = null;
        if (this.iO == null) {
            this.isNative = true;
            com.kwad.components.core.widget.b.e(this);
            int bi = com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
            IAdLivePlayModule iAdLivePlayModule = this.hZ;
            if (iAdLivePlayModule != null) {
                iAdLivePlayModule.setAudioEnabled(false, false);
                this.hZ.onDestroy();
                this.hZ = null;
            }
            IAdLiveOfflineView iAdLiveOfflineView = this.fx;
            if (iAdLiveOfflineView != null) {
                iAdLiveOfflineView.onDestroy();
                this.fx = null;
            }
            Context context = this.mContext;
            R r2 = this.mAdTemplate;
            com.kwad.components.core.widget.b a2 = com.kwad.components.ad.feed.b.a(context, FeedType.fromInt(r2.type, r2.defaultType), bi);
            this.iO = a2;
            if (a2 != null) {
                this.iO.setMargin(com.kwad.sdk.c.a.a.a(this.mContext, 16.0f));
                this.iB.removeAllViews();
                this.iB.setRatio(0.0d);
                KsAdWebView ksAdWebView = this.mAdWebView;
                if (ksAdWebView != null) {
                    ksAdWebView.setVisibility(8);
                }
                this.hT.setVisibility(8);
                this.iO.setInnerAdInteractionListener(this.iZ);
                this.iB.addView(this.iO);
                this.iO.d((com.kwad.components.core.widget.b) this.mAdResultData);
                com.kwad.components.core.widget.b bVar = this.iO;
                if (bVar instanceof c) {
                    ((c) bVar).b(this.bZ);
                }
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

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            if (view == this.hT || view == this.iE) {
                a(this.cx, 153);
            }
        }
    }

    private static boolean b(com.kwad.sdk.core.webview.d.b.a aVar) {
        if (aVar.PV) {
            return aVar.aqt;
        }
        return aVar.aqv == 1;
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        if (view == this.hT) {
            if (this.cx.isIdle()) {
                com.kwad.sdk.utils.o.fo(this.mAdTemplate);
                this.cx.setKsPlayLogParam(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate));
                this.cx.start();
                return;
            }
            a(this.cx, 100);
            return;
        }
        if (view == this.iE) {
            a(this.cx, 25);
        }
    }

    private void a(com.kwad.sdk.core.video.videoview.a aVar, final int i) {
        if (aVar != null) {
            String M = com.kwad.sdk.core.response.b.a.M(this.mAdInfo);
            this.hV.setAutoRelease(false);
            AdVideoPlayerViewCache.getInstance().a(M, this.cx);
            R r = this.mAdTemplate;
            FeedType.fromInt(r.type, r.defaultType);
            cG();
            com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aD(2).aw(com.kwad.sdk.core.response.b.a.bg(this.mAdInfo)).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.q.10
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    q.this.bO(i);
                }
            }));
        }
    }
}
