package com.kwad.components.ad.feed.widget;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.inter.data.AdEventType;
import com.kwad.components.ad.feed.d;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.l.a;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.ax;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bb;
import com.kwad.components.core.webview.jshandler.x;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.y;
import com.kwad.components.core.widget.b;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.widget.KSFrameLayout;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class r extends com.kwad.components.core.widget.b<AdResultData, AdTemplate> implements com.kwad.sdk.widget.d {
    private KsAdVideoPlayConfig bZ;
    private com.kwad.components.core.webview.tachikoma.b.o df;
    private a.b fK;
    private com.kwad.components.core.webview.tachikoma.i gb;
    private long hB;
    private float hC;
    private float hD;
    private d.b hn;
    private d.InterfaceC0643d ho;
    private com.kwad.components.core.widget.b iO;
    private boolean iP;
    private b.a iZ;
    private KSFrameLayout jj;
    private az jk;
    private com.kwad.sdk.core.webview.c.c jl;
    private a jm;
    private FrameLayout.LayoutParams jn;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private int mHeight;
    private boolean mIsNative;
    private int mWidth;

    public interface a {
        void d(int i, String str);
    }

    public r(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bN() {
        com.kwad.components.core.webview.tachikoma.c.n nVar = new com.kwad.components.core.webview.tachikoma.c.n();
        nVar.atO = getMuteStatus();
        this.gb.a("setVideoMuteStateListener", nVar.toJson().toString(), (com.kwad.sdk.components.m) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cF() {
        float dt = com.kwad.sdk.core.response.b.b.dt(this.mAdTemplate);
        if (this.ho == null) {
            this.ho = new d.InterfaceC0643d() { // from class: com.kwad.components.ad.feed.widget.r.11
                @Override // com.kwad.components.ad.feed.d.InterfaceC0643d
                public final boolean b(final double d) {
                    if (!cb.r(r.this.jj, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !r.this.fs() || !com.kwad.components.ad.feed.d.bY()) {
                        return false;
                    }
                    com.kwad.components.core.e.d.a.a(new a.C0705a(r.this.getContext()).aF(r.this.mAdTemplate).b(r.this.mApkDownloadHelper).aD(2).as(false).au(false).aC(157).aB(5).aw(true).a(new a.b() { // from class: com.kwad.components.ad.feed.widget.r.11.1
                        @Override // com.kwad.components.core.e.d.a.b
                        public final void onAdClicked() {
                            com.kwad.sdk.core.d.c.d("TKFeedView", "convertEnable End" + com.kwad.sdk.core.response.b.e.eW(r.this.mAdTemplate));
                            com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                            bVar.j(d);
                            bVar.dS(157);
                            r.this.c(bVar);
                        }
                    }));
                    return true;
                }
            };
        }
        com.kwad.components.ad.feed.d.a(dt, this.mContext, this.ho);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cG() {
        if (this.iP) {
            return;
        }
        this.iP = true;
        com.kwad.components.ad.feed.monitor.b.a(this.mAdTemplate, 3, getStayTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cN() {
        if (this.jj != null) {
            this.jn = new FrameLayout.LayoutParams(this.jj.getLayoutParams());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cO() {
        this.gb.a("setVideoPlayStatusCallback", (String) null, new com.kwad.components.core.webview.tachikoma.a.g() { // from class: com.kwad.components.ad.feed.widget.r.6
            @Override // com.kwad.components.core.webview.tachikoma.a.g
            public final void a(y yVar) {
                com.kwad.components.ad.feed.monitor.b.a(r.this.mAdTemplate, 2, 1, com.kwad.sdk.core.response.b.a.M(r.this.mAdInfo), yVar.errorReason, SystemClock.elapsedRealtime() - r.this.hB);
                com.kwad.components.core.p.a.vK().g(r.this.mAdTemplate, yVar.errorCode, yVar.zv());
            }

            @Override // com.kwad.components.core.webview.tachikoma.a.g
            public final void bP() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.a.g
            public final void bQ() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.a.g
            public final void bR() {
                com.kwad.components.core.l.a.tl().c(r.this.fK);
            }

            @Override // com.kwad.components.core.webview.tachikoma.a.g
            public final void bS() {
                if (com.kwad.components.core.t.a.aN(r.this.mContext).wC() && r.this.gb != null) {
                    com.kwad.components.core.webview.tachikoma.c.n nVar = new com.kwad.components.core.webview.tachikoma.c.n();
                    nVar.atO = r.this.getMuteStatus();
                    r.this.gb.a("setVideoMuteStateListener", nVar.toJson().toString(), (com.kwad.sdk.components.m) null);
                }
                com.kwad.components.core.l.a.tl().a(r.this.getCurrentVoiceItem());
                com.kwad.components.ad.feed.monitor.b.a(r.this.mAdTemplate, 1, 1, com.kwad.sdk.core.response.b.a.M(r.this.mAdInfo), null, SystemClock.elapsedRealtime() - r.this.hB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cP() {
        if (this.jl == null) {
            return;
        }
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.widget.r.7
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.core.webview.tachikoma.c.d dVar = new com.kwad.components.core.webview.tachikoma.c.d();
                boolean isNetworkConnected = aq.isNetworkConnected(r.this.mContext);
                boolean isWifiConnected = aq.isWifiConnected(r.this.mContext);
                if (r.this.bZ instanceof KSAdVideoPlayConfigImpl) {
                    KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) r.this.bZ;
                    dVar.atF = r.this.a(isNetworkConnected, isWifiConnected, kSAdVideoPlayConfigImpl, kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
                } else {
                    dVar.atF = r.this.b(isNetworkConnected, isWifiConnected);
                }
                r.this.jl.b(dVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cQ() {
        com.kwad.components.core.webview.tachikoma.i iVar = this.gb;
        if (iVar == null || iVar.zk() == null) {
            return;
        }
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.widget.r.8
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.core.webview.tachikoma.c.d dVar = new com.kwad.components.core.webview.tachikoma.c.d();
                boolean isNetworkConnected = aq.isNetworkConnected(r.this.mContext);
                boolean isWifiConnected = aq.isWifiConnected(r.this.mContext);
                if (r.this.bZ instanceof KSAdVideoPlayConfigImpl) {
                    KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) r.this.bZ;
                    dVar.atF = r.this.a(isNetworkConnected, isWifiConnected, kSAdVideoPlayConfigImpl, kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
                } else {
                    dVar.atF = r.this.b(isNetworkConnected, isWifiConnected);
                }
                if (r.this.gb != null) {
                    r.this.gb.a("setVideoAutoPlayListener", dVar.toJson().toString(), (com.kwad.sdk.components.m) null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cR() {
        if (this.iO == null) {
            this.mIsNative = true;
            int bi = com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
            Context context = this.mContext;
            R r = this.mAdTemplate;
            com.kwad.components.core.widget.b a2 = com.kwad.components.ad.feed.b.a(context, FeedType.fromInt(r.type, r.defaultType), bi);
            this.iO = a2;
            if (a2 != null) {
                int a3 = com.kwad.sdk.c.a.a.a(this.mContext, 16.0f);
                FrameLayout.LayoutParams layoutParams = this.jn;
                if (layoutParams != null) {
                    this.jj.setLayoutParams(layoutParams);
                }
                this.iO.setMargin(a3);
                this.jj.removeAllViews();
                this.iO.setInnerAdInteractionListener(this.iZ);
                this.jj.addView(this.iO);
                a aVar = this.jm;
                if (aVar != null) {
                    aVar.d(1, "");
                }
                this.iO.d((com.kwad.components.core.widget.b) this.mAdResultData);
                com.kwad.components.core.widget.b bVar = this.iO;
                if (bVar instanceof c) {
                    ((c) bVar).b(this.bZ);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cS() {
        AdMatrixInfo.RotateInfo dH = com.kwad.sdk.core.response.b.b.dH(this.mAdTemplate);
        if (this.hn == null) {
            this.hn = new d.b() { // from class: com.kwad.components.ad.feed.widget.r.12
                @Override // com.kwad.components.ad.feed.d.b
                public final boolean s(String str) {
                    if (!cb.r(r.this.jj, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !r.this.fs() || !com.kwad.components.ad.feed.d.bY()) {
                        return false;
                    }
                    r.this.gb.a("setSensorParams", new com.kwad.components.core.webview.tachikoma.c.i(1, str).toJson().toString(), (com.kwad.sdk.components.m) null);
                    return true;
                }
            };
        }
        com.kwad.components.ad.feed.d.a(dH, this.mContext, this.hn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cT() {
        float dt = com.kwad.sdk.core.response.b.b.dt(this.mAdTemplate);
        if (this.ho == null) {
            this.ho = new d.InterfaceC0643d() { // from class: com.kwad.components.ad.feed.widget.r.2
                @Override // com.kwad.components.ad.feed.d.InterfaceC0643d
                public final boolean b(double d) {
                    if (!cb.r(r.this.jj, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !r.this.fs() || !com.kwad.components.ad.feed.d.bY()) {
                        return false;
                    }
                    r.this.gb.a("setSensorParams", new com.kwad.components.core.webview.tachikoma.c.i(2, Double.toString(d)).toJson().toString(), (com.kwad.sdk.components.m) null);
                    return true;
                }
            };
        }
        com.kwad.components.ad.feed.d.a(dt, this.mContext, this.ho);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b getCurrentVoiceItem() {
        if (this.fK == null) {
            this.fK = new a.b(new a.c() { // from class: com.kwad.components.ad.feed.widget.r.10
                @Override // com.kwad.components.core.l.a.c
                public final void bF() {
                }
            });
        }
        return this.fK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (com.kwad.components.core.l.a.b(r3.fK) == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getMuteStatus() {
        /*
            r3 = this;
            boolean r0 = com.kwad.sdk.core.config.e.hJ()
            r1 = 1
            if (r0 != 0) goto L14
            android.content.Context r0 = r3.mContext
            com.kwad.components.core.t.a r0 = com.kwad.components.core.t.a.aN(r0)
            boolean r0 = r0.wC()
            if (r0 == 0) goto L14
            goto L44
        L14:
            com.kwad.components.core.l.a$b r0 = r3.fK
            if (r0 == 0) goto L24
            com.kwad.components.core.l.a.tl()
            com.kwad.components.core.l.a$b r0 = r3.fK
            boolean r0 = com.kwad.components.core.l.a.b(r0)
            if (r0 != 0) goto L24
            goto L44
        L24:
            com.kwad.sdk.api.KsAdVideoPlayConfig r0 = r3.bZ
            boolean r2 = r0 instanceof com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl
            if (r2 == 0) goto L3a
            com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl r0 = (com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl) r0
            int r0 = r0.getVideoSoundValue()
            if (r0 == 0) goto L3a
            com.kwad.sdk.api.KsAdVideoPlayConfig r0 = r3.bZ
            boolean r0 = r0.isVideoSoundEnable()
            r0 = r0 ^ r1
            goto L45
        L3a:
            com.kwad.sdk.core.response.model.AdInfo r0 = r3.mAdInfo
            boolean r0 = com.kwad.sdk.core.response.b.a.cf(r0)
            if (r0 != 0) goto L43
            goto L44
        L43:
            r1 = 0
        L44:
            r0 = r1
        L45:
            R extends com.kwad.sdk.core.response.model.AdTemplate r1 = r3.mAdTemplate
            if (r1 == 0) goto L4d
            r2 = r0 ^ 1
            r1.mIsAudioEnable = r2
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.feed.widget.r.getMuteStatus():boolean");
    }

    private void init(Context context) {
        int a2 = com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOJ);
        final WeakReference weakReference = new WeakReference(com.kwad.sdk.wrapper.m.getActivityFromContext(context));
        this.gb = new com.kwad.components.core.webview.tachikoma.i(context, a2, a2);
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.ad.feed.widget.r.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                r.this.onRelease();
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRelease() {
        com.kwad.components.core.webview.tachikoma.i iVar = this.gb;
        if (iVar != null) {
            iVar.kQ();
        }
        az azVar = this.jk;
        if (azVar != null) {
            azVar.onDestroy();
        }
        d.InterfaceC0643d interfaceC0643d = this.ho;
        if (interfaceC0643d != null) {
            com.kwad.components.ad.feed.d.a(interfaceC0643d);
        }
        d.b bVar = this.hn;
        if (bVar != null) {
            com.kwad.components.ad.feed.d.a(bVar);
        }
        com.kwad.components.ad.feed.d.D(this.mContext);
        com.kwad.components.ad.feed.d.E(this.mContext);
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bt() {
        super.bt();
        com.kwad.components.core.l.a.tl().a(getCurrentVoiceItem());
        az azVar = this.jk;
        if (azVar != null) {
            azVar.yA();
        }
        setLifeStatue("pageVisiable");
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.core.j.c
    public final void bu() {
        super.bu();
        az azVar = this.jk;
        if (azVar != null) {
            azVar.yB();
            com.kwad.components.core.l.a.tl().c(this.fK);
        }
        setLifeStatue("pageInvisiable");
    }

    @Override // com.kwad.components.core.widget.b
    public final void bw() {
        this.jj = (KSFrameLayout) findViewById(R.id.ksad_container);
    }

    @Override // com.kwad.components.core.widget.b
    public final int getLayoutId() {
        return R.layout.ksad_feed_tkview;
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
        if ((action == 2 || action == 3) && this.jj != null && !this.mIsNative && Math.abs(motionEvent.getX() - this.hC) > 0.0f) {
            this.jj.requestDisallowInterceptTouchEvent(true);
            double abs = Math.abs(motionEvent.getX() - this.hC);
            double abs2 = Math.abs(motionEvent.getY() - this.hD);
            if (Math.tan(r1.maxRange) * abs < abs2 || Math.tan(r1.minRange) * abs < abs2) {
                this.jj.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setLifeStatue(String str) {
        com.kwad.components.core.webview.tachikoma.i iVar = this.gb;
        if (iVar != null) {
            iVar.a("setLifeStatus", str, (com.kwad.sdk.components.m) null);
        }
    }

    public final void setTKLoadListener(a aVar) {
        a aVar2 = this.jm;
        if (aVar2 != null) {
            aVar2.d(this.mIsNative ? 1 : 3, "");
        }
        this.jm = aVar;
    }

    public final void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.bZ = ksAdVideoPlayConfig;
        cP();
        cQ();
    }

    public final void setWidth(int i) {
        if (i <= 0) {
            i = getContext().getResources().getDisplayMetrics().widthPixels;
        }
        this.mWidth = i;
    }

    private r(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    @Override // com.kwad.components.core.widget.b
    public final void Y() {
        if (this.mAdTemplate.mPvReported || this.mAdTemplate.mHasAdShow) {
            return;
        }
        az azVar = this.jk;
        if (azVar != null) {
            azVar.yw();
            this.jk.yx();
            com.kwad.components.ad.feed.monitor.b.c(this.mAdTemplate, 3, 3);
        }
        if (this.gb.zk() != null) {
            setLifeStatue(AdEventType.SHOW_START);
            setLifeStatue("showEnd");
            com.kwad.components.ad.feed.monitor.b.c(this.mAdTemplate, 3, 3);
        }
        b.a aVar = this.auN;
        if (aVar != null) {
            aVar.onAdShow();
            this.mAdTemplate.mHasAdShow = true;
        }
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
    }

    @Override // com.kwad.components.core.widget.b, com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
    }

    @Override // com.kwad.components.core.widget.b
    public final void d(@NonNull AdResultData adResultData) {
        super.d((r) adResultData);
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate);
        this.mApkDownloadHelper = dVar;
        dVar.setOnShowListener(this);
        this.mApkDownloadHelper.setOnDismissListener(this);
        this.hB = SystemClock.elapsedRealtime();
        if (com.kwad.sdk.core.response.b.b.dw(this.mAdTemplate) > 0.0d) {
            this.mHeight = (int) (this.mWidth * com.kwad.sdk.core.response.b.b.dw(this.mAdTemplate));
        } else {
            this.mHeight = this.jj.getHeight();
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.gb.a(com.kwad.sdk.wrapper.m.getActivityFromContext(this.mContext), adResultData, new com.kwad.components.core.webview.tachikoma.j() { // from class: com.kwad.components.ad.feed.widget.r.5
            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(com.kwad.components.core.webview.tachikoma.b.p pVar) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void aA() {
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void aB() {
                r.this.gb.a("setSensorMotionType", (String) null, new com.kwad.sdk.components.m() { // from class: com.kwad.components.ad.feed.widget.r.5.7
                    @Override // com.kwad.sdk.components.m
                    public final Object call(@Nullable Object... objArr) {
                        if (objArr != null && objArr.length != 0) {
                            try {
                                Object obj = objArr[0];
                                if (obj instanceof Integer) {
                                    int intValue = ((Integer) obj).intValue();
                                    if (intValue == 1) {
                                        r.this.cS();
                                    } else if (intValue == 2) {
                                        r.this.cT();
                                    } else if (intValue == 3) {
                                        r.this.cS();
                                        r.this.cT();
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        return null;
                    }
                });
                r.this.cQ();
                r.this.cO();
                r.this.bN();
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void az() {
                if (r.this.jm != null) {
                    r.this.jm.d(3, "");
                }
                com.kwad.sdk.core.d.c.d("TKFeedView", "TK load success, cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime));
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void f(AdTemplate adTemplate) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final String getRegisterViewKey() {
                return "ksad-feed-card";
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final FrameLayout getTKContainer() {
                r.this.cN();
                return r.this.jj;
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final String getTKReaderScene() {
                return "tk_feed_tk_card";
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final String getTkTemplateId() {
                return com.kwad.sdk.core.response.b.b.er(r.this.mAdTemplate);
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final com.kwad.sdk.widget.g getTouchCoordsView() {
                return null;
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(com.kwad.components.core.webview.tachikoma.c.n nVar) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(u uVar) {
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(TKRenderFailReason tKRenderFailReason) {
                r.this.cR();
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
                if (r.this.gb.yU()) {
                    return;
                }
                tVar.c(new com.kwad.components.core.webview.tachikoma.b.n() { // from class: com.kwad.components.ad.feed.widget.r.5.1
                    @Override // com.kwad.components.core.webview.tachikoma.b.w, com.kwad.sdk.core.webview.c.a
                    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
                        super.a(str, cVar);
                        r.this.jl = cVar;
                        r.this.cP();
                    }
                });
                tVar.c(new x() { // from class: com.kwad.components.ad.feed.widget.r.5.2
                    @Override // com.kwad.components.core.webview.jshandler.x
                    public final void a(y yVar) {
                        super.a(yVar);
                        com.kwad.components.ad.feed.monitor.b.a(r.this.mAdTemplate, 2, 1, com.kwad.sdk.core.response.b.a.M(r.this.mAdInfo), yVar.errorReason, SystemClock.elapsedRealtime() - r.this.hB);
                        com.kwad.components.core.p.a.vK().g(r.this.mAdTemplate, yVar.errorCode, yVar.zv());
                    }

                    @Override // com.kwad.components.core.webview.jshandler.x
                    public final void b(y yVar) {
                        super.b(yVar);
                        if (com.kwad.components.core.t.a.aN(r.this.mContext).wC() && r.this.df != null) {
                            com.kwad.components.core.webview.tachikoma.c.n nVar = new com.kwad.components.core.webview.tachikoma.c.n();
                            nVar.atO = true;
                            r.this.df.c(nVar);
                        }
                        com.kwad.components.core.l.a.tl().a(r.this.getCurrentVoiceItem());
                        com.kwad.components.ad.feed.monitor.b.a(r.this.mAdTemplate, 1, 1, com.kwad.sdk.core.response.b.a.M(r.this.mAdInfo), null, SystemClock.elapsedRealtime() - r.this.hB);
                    }

                    @Override // com.kwad.components.core.webview.jshandler.x
                    public final void c(y yVar) {
                        super.c(yVar);
                        com.kwad.components.core.l.a.tl().c(r.this.fK);
                    }
                });
                bb bbVar = new bb(new bb.a() { // from class: com.kwad.components.ad.feed.widget.r.5.3
                    @Override // com.kwad.components.core.webview.jshandler.bb.a
                    public final void cL() {
                        r.this.cF();
                    }
                });
                ax axVar = new ax(new ax.a() { // from class: com.kwad.components.ad.feed.widget.r.5.4
                    @Override // com.kwad.components.core.webview.jshandler.ax.a
                    public final void c(com.kwad.components.core.webview.tachikoma.f.d dVar2) {
                        r.this.a(dVar2);
                    }

                    @Override // com.kwad.components.core.webview.jshandler.ax.a
                    public final void d(com.kwad.components.core.webview.tachikoma.f.d dVar2) {
                        r.this.b(dVar2);
                    }

                    @Override // com.kwad.components.core.webview.jshandler.ax.a
                    public final void e(com.kwad.components.core.webview.tachikoma.f.d dVar2) {
                        r.this.a(dVar2);
                        r.this.b(dVar2);
                    }
                });
                tVar.c(bbVar);
                tVar.c(axVar);
                tVar.c(new z(bVar, r.this.mApkDownloadHelper, (com.kwad.sdk.core.webview.d.a.a) r.this.gb, true));
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
                if (r.this.auN != null) {
                    r.this.auN.onAdClicked();
                }
                r.this.cG();
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(ae.a aVar) {
                aVar.width = com.kwad.sdk.c.a.a.px2dip(r.this.mContext, r.this.mWidth);
                aVar.height = com.kwad.sdk.c.a.a.px2dip(r.this.mContext, r.this.mHeight);
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(com.kwad.components.core.webview.tachikoma.b.o oVar) {
                r.this.df = oVar;
                r.this.df.a(new o.a() { // from class: com.kwad.components.ad.feed.widget.r.5.5
                    @Override // com.kwad.components.core.webview.tachikoma.b.o.a
                    public final boolean isMuted() {
                        return r.this.getMuteStatus();
                    }
                });
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(WebCloseStatus webCloseStatus) {
                if (r.this.jk != null) {
                    r.this.jk.yy();
                    r.this.jk.yz();
                }
                r.this.setLifeStatue("hideStart");
                r.this.setLifeStatue("hideEnd");
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.widget.r.5.6
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        r.this.zN();
                    }
                });
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(az azVar) {
                r.this.jk = azVar;
            }

            @Override // com.kwad.components.core.webview.tachikoma.j
            public final void a(a.C0741a c0741a) {
                if (r.this.auN != null) {
                    String str = c0741a.aoN;
                    str.hashCode();
                    switch (str) {
                        case "adShowCallback":
                            r.this.auN.onAdShow();
                            break;
                        case "adDownloadConfirmTipCancel":
                        case "adDownloadConfirmTipDismiss":
                            r.this.auN.onDownloadTipsDialogDismiss();
                            break;
                        case "adCloseCallback":
                            r.this.auN.onDislikeClicked();
                            break;
                        case "adDownloadConfirmTipShow":
                            r.this.auN.onDownloadTipsDialogShow();
                            break;
                        case "adClickCallback":
                            r.this.auN.onAdClicked();
                            break;
                    }
                }
            }
        });
    }

    private r(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.mWidth = getContext().getResources().getDisplayMetrics().widthPixels;
        this.mIsNative = false;
        this.iZ = new b.a() { // from class: com.kwad.components.ad.feed.widget.r.9
            @Override // com.kwad.components.core.widget.b.a
            public final void onAdClicked() {
                if (r.this.auN != null) {
                    r.this.auN.onAdClicked();
                }
                com.kwad.components.ad.feed.monitor.b.a(r.this.mAdTemplate, 1, r.this.getStayTime());
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onAdShow() {
                if (r.this.mIsNative) {
                    if (r.this.auN != null) {
                        r.this.auN.onAdShow();
                    }
                    com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                    a.C0779a c0779a = new a.C0779a();
                    FeedType fromInt = FeedType.fromInt(r.this.mAdTemplate.type, r.this.mAdTemplate.defaultType);
                    if (fromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        fromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    c0779a.templateId = String.valueOf(fromInt.getType());
                    c0779a.aKw = String.valueOf(fromInt.getFeedDefaultType() == null ? 0 : fromInt.getFeedDefaultType().getDefaultType());
                    bVar.b(c0779a);
                    bVar.z(r.this.getHeight(), r.this.mWidth);
                    com.kwad.components.core.t.b.wE().a(r.this.mAdTemplate, null, bVar);
                    com.kwad.components.ad.feed.monitor.b.c(r.this.mAdTemplate, 1, 3);
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDislikeClicked() {
                if (r.this.auN != null) {
                    r.this.auN.onDislikeClicked();
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDownloadTipsDialogDismiss() {
                if (r.this.auN != null) {
                    r.this.auN.onDownloadTipsDialogDismiss();
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDownloadTipsDialogShow() {
                if (r.this.auN != null) {
                    r.this.auN.onDownloadTipsDialogShow();
                }
            }
        };
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(boolean z, boolean z2) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        if (com.kwad.sdk.core.response.b.a.ch(eM)) {
            return z;
        }
        if (com.kwad.sdk.core.response.b.a.ci(eM)) {
            return z2;
        }
        if (com.kwad.sdk.core.response.b.a.cj(eM)) {
            return false;
        }
        return com.kwad.sdk.core.config.e.JR() ? z : z2;
    }

    private void b(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.hC = motionEvent.getX();
            this.hD = motionEvent.getY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, boolean z2, KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl, int i) {
        if (i == 1) {
            return z;
        }
        if (i == 2) {
            return z2;
        }
        if (i == 3) {
            return false;
        }
        if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
            return kSAdVideoPlayConfigImpl.isDataFlowAutoStart() ? z : z2;
        }
        return b(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final com.kwad.components.core.webview.tachikoma.f.d dVar) {
        AdMatrixInfo.RotateInfo dH = com.kwad.sdk.core.response.b.b.dH(this.mAdTemplate);
        if (this.hn == null) {
            this.hn = new d.b() { // from class: com.kwad.components.ad.feed.widget.r.4
                @Override // com.kwad.components.ad.feed.d.b
                public final boolean s(String str) {
                    if (!cb.r(r.this.jj, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !r.this.fs() || !com.kwad.components.ad.feed.d.bY()) {
                        return false;
                    }
                    dVar.t(1, str);
                    return true;
                }
            };
        }
        com.kwad.components.ad.feed.d.a(dH, this.mContext, this.hn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.kwad.components.core.webview.tachikoma.f.d dVar) {
        float dt = com.kwad.sdk.core.response.b.b.dt(this.mAdTemplate);
        if (this.ho == null) {
            this.ho = new d.InterfaceC0643d() { // from class: com.kwad.components.ad.feed.widget.r.3
                @Override // com.kwad.components.ad.feed.d.InterfaceC0643d
                public final boolean b(double d) {
                    if (!cb.r(r.this.jj, (int) (com.kwad.sdk.core.config.e.JY() * 100.0f)) || !r.this.fs() || !com.kwad.components.ad.feed.d.bY()) {
                        return false;
                    }
                    dVar.t(2, Double.toString(d));
                    return true;
                }
            };
        }
        com.kwad.components.ad.feed.d.a(dt, this.mContext, this.ho);
    }
}
