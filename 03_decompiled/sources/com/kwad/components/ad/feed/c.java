package com.kwad.components.ad.feed;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.feed.widget.q;
import com.kwad.components.ad.feed.widget.r;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.widget.b;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.core.AbstractKsFeedAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.n;
import com.kwad.sdk.wrapper.m;
import com.yfanads.ads.chanel.ks.utils.KSUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends AbstractKsFeedAd implements com.kwad.components.core.internal.api.a {
    private final KsAdVideoPlayConfig bZ;
    private KsFeedAd.AdInteractionListener gP;
    private com.kwad.components.core.widget.b gQ;
    private r gR;
    private boolean gS;
    private final AdInfo mAdInfo;

    @NonNull
    private final AdResultData mAdResultData;

    @NonNull
    private final AdTemplate mAdTemplate;
    private AtomicBoolean gT = new AtomicBoolean(false);
    private AtomicBoolean gU = new AtomicBoolean(false);
    private AtomicInteger gV = new AtomicInteger(2);
    private com.kwad.components.core.internal.api.c bz = new com.kwad.components.core.internal.api.c();
    private com.kwad.sdk.core.j.b du = new com.kwad.sdk.core.j.b() { // from class: com.kwad.components.ad.feed.c.1
        @Override // com.kwad.sdk.core.j.b
        public final void aK() {
            c.this.bz.h(c.this);
        }

        @Override // com.kwad.sdk.core.j.b
        public final void aL() {
            c.this.bz.i(c.this);
        }
    };

    public interface a {
        void d(int i, String str);
    }

    public c(@NonNull AdResultData adResultData, boolean z) {
        this.mAdResultData = adResultData;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        this.mAdTemplate = r;
        r.mInitVoiceStatus = 1;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(r);
        this.gS = z;
        this.bZ = new KSAdVideoPlayConfigImpl();
        com.kwad.components.ad.i.b.fY().a(this);
    }

    @Nullable
    private com.kwad.components.core.widget.b<?, ?> C(Context context) {
        com.kwad.components.core.widget.b<?, ?> a2;
        int width = this.mAdTemplate.mAdScene.getWidth();
        if (width < com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOX) * n.getScreenWidth(context)) {
            int bi = com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
            AdTemplate adTemplate = this.mAdTemplate;
            com.kwad.components.ad.feed.monitor.b.a(width, bi, adTemplate.type, adTemplate);
        }
        if (com.kwad.sdk.core.response.b.b.dy(this.mAdTemplate)) {
            r rVar = new r(m.wrapContextIfNeed(context));
            this.gR = rVar;
            rVar.setWidth(width);
            this.gR.setVideoPlayConfig(this.bZ);
            a2 = this.gR;
        } else if (this.gS && com.kwad.sdk.core.response.b.b.dx(this.mAdTemplate)) {
            try {
                context = m.wrapContextIfNeed(context);
                q qVar = new q(context);
                qVar.setWidth(width);
                qVar.setVideoPlayConfig(this.bZ);
                a2 = qVar;
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                a2 = null;
            }
        } else {
            int bi2 = com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
            AdTemplate adTemplate2 = this.mAdTemplate;
            a2 = b.a(context, FeedType.fromInt(adTemplate2.type, adTemplate2.defaultType), bi2);
        }
        if (a2 != null) {
            if (!(a2 instanceof r)) {
                a2.setMargin(com.kwad.sdk.c.a.a.a(context, 16.0f));
            }
            a2.setPageExitListener(this.du);
        }
        return a2;
    }

    private void bX() {
        if (this.mAdTemplate != null) {
            com.kwad.sdk.core.diskcache.b.a.Lr().remove("feed_ad_cache_" + this.mAdTemplate.posId);
        }
    }

    private boolean isVideoSoundEnable() {
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.bZ;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                return kSAdVideoPlayConfigImpl.isVideoSoundEnable();
            }
        }
        return com.kwad.sdk.core.response.b.a.cf(this.mAdInfo);
    }

    @Override // com.kwad.components.core.internal.api.a
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.b.a.aV(this.mAdInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    @Override // com.kwad.sdk.api.core.AbstractKsFeedAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getFeedView2(android.content.Context r6) {
        /*
            r5 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 0
            if (r6 == 0) goto La4
            com.kwad.sdk.l r3 = com.kwad.sdk.l.Gq()
            boolean r3 = r3.Fw()
            if (r3 != 0) goto L13
            goto La4
        L13:
            android.content.Context r6 = com.kwad.sdk.wrapper.m.wrapContextIfNeed(r6)     // Catch: java.lang.Throwable -> L36
            com.kwad.sdk.core.response.model.AdTemplate r3 = r5.mAdTemplate     // Catch: java.lang.Throwable -> L36
            com.kwad.sdk.commercial.convert.c.cc(r3)     // Catch: java.lang.Throwable -> L36
            com.kwad.components.core.widget.b r3 = r5.gQ     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L4e
            android.view.ViewParent r6 = r3.getParent()     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            boolean r6 = r6 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            if (r6 == 0) goto L38
            com.kwad.components.core.widget.b r6 = r5.gQ     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            android.view.ViewParent r6 = r6.getParent()     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            com.kwad.components.core.widget.b r3 = r5.gQ     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            r6.removeView(r3)     // Catch: java.lang.Throwable -> L36 java.lang.NullPointerException -> L38
            goto L38
        L36:
            r6 = move-exception
            goto L95
        L38:
            com.kwad.sdk.core.response.model.AdTemplate r6 = r5.mAdTemplate     // Catch: java.lang.Throwable -> L47
            int r6 = com.kwad.sdk.core.response.b.e.eG(r6)     // Catch: java.lang.Throwable -> L47
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L47
            long r3 = r3 - r0
            com.kwad.sdk.commercial.convert.d.f(r6, r3)     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r6 = move-exception
            com.kwad.sdk.service.ServiceProvider.reportSdkCaughtException(r6)     // Catch: java.lang.Throwable -> L36
        L4b:
            com.kwad.components.core.widget.b r6 = r5.gQ     // Catch: java.lang.Throwable -> L36
            return r6
        L4e:
            r5.bX()     // Catch: java.lang.Throwable -> L36
            com.kwad.sdk.core.response.model.AdTemplate r3 = r5.mAdTemplate     // Catch: java.lang.Throwable -> L36
            r4 = 1
            r3.loadType = r4     // Catch: java.lang.Throwable -> L36
            com.kwad.components.core.widget.b r6 = r5.C(r6)     // Catch: java.lang.Throwable -> L36
            r5.gQ = r6     // Catch: java.lang.Throwable -> L36
            if (r6 != 0) goto L5f
            return r2
        L5f:
            com.kwad.sdk.core.response.model.AdResultData r3 = r5.mAdResultData     // Catch: java.lang.Throwable -> L36
            r6.d(r3)     // Catch: java.lang.Throwable -> L36
            com.kwad.components.core.widget.b r6 = r5.gQ     // Catch: java.lang.Throwable -> L36
            boolean r3 = r6 instanceof com.kwad.components.ad.feed.widget.c     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L71
            com.kwad.components.ad.feed.widget.c r6 = (com.kwad.components.ad.feed.widget.c) r6     // Catch: java.lang.Throwable -> L36
            com.kwad.sdk.api.KsAdVideoPlayConfig r3 = r5.bZ     // Catch: java.lang.Throwable -> L36
            r6.b(r3)     // Catch: java.lang.Throwable -> L36
        L71:
            com.kwad.components.core.widget.b r6 = r5.gQ     // Catch: java.lang.Throwable -> L36
            boolean r3 = r6 instanceof com.kwad.components.ad.feed.widget.q     // Catch: java.lang.Throwable -> L36
            if (r3 == 0) goto L7c
            r3 = 0
            r5.a(r6, r3)     // Catch: java.lang.Throwable -> L36
            goto L7f
        L7c:
            r5.a(r6, r4)     // Catch: java.lang.Throwable -> L36
        L7f:
            com.kwad.sdk.core.response.model.AdTemplate r6 = r5.mAdTemplate     // Catch: java.lang.Throwable -> L8e
            int r6 = com.kwad.sdk.core.response.b.e.eG(r6)     // Catch: java.lang.Throwable -> L8e
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L8e
            long r3 = r3 - r0
            com.kwad.sdk.commercial.convert.d.f(r6, r3)     // Catch: java.lang.Throwable -> L8e
            goto L92
        L8e:
            r6 = move-exception
            com.kwad.sdk.service.ServiceProvider.reportSdkCaughtException(r6)     // Catch: java.lang.Throwable -> L36
        L92:
            com.kwad.components.core.widget.b r6 = r5.gQ     // Catch: java.lang.Throwable -> L36
            return r6
        L95:
            com.kwad.sdk.l r0 = com.kwad.sdk.l.Gq()
            boolean r0 = r0.Ft()
            if (r0 == 0) goto La3
            com.kwad.sdk.service.ServiceProvider.reportSdkCaughtException(r6)
            return r2
        La3:
            throw r6
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.feed.c.getFeedView2(android.content.Context):android.view.View");
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.b.a.aU(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.b.a.bi(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public final Map<String, Object> getMediaExtraInfo() {
        HashMap hashMap = new HashMap();
        if (com.kwad.sdk.core.config.e.JK()) {
            hashMap.put(KSUtil.REQUEST_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return hashMap;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void render(final KsFeedAd.AdRenderListener adRenderListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.kwad.components.ad.feed.monitor.b.n(this.mAdTemplate);
        if (!this.gU.get()) {
            if (this.gT.get()) {
                return;
            }
            final long elapsedRealtime2 = SystemClock.elapsedRealtime();
            final int i = com.kwad.sdk.core.response.b.b.dy(this.mAdTemplate) ? 3 : 2;
            this.gT.set(true);
            a(new a() { // from class: com.kwad.components.ad.feed.c.3
                @Override // com.kwad.components.ad.feed.c.a
                public final void d(int i2, String str) {
                    com.kwad.components.ad.feed.monitor.b.a(c.this.getAdTemplate(), i2, i, SystemClock.elapsedRealtime() - elapsedRealtime2, str);
                    c.this.gV.set(i2);
                    c.this.gU.set(true);
                    try {
                        if (adRenderListener != null) {
                            if (c.this.gQ == null) {
                                KsFeedAd.AdRenderListener adRenderListener2 = adRenderListener;
                                com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSv;
                                adRenderListener2.onAdRenderFailed(eVar.errorCode, eVar.msg);
                            } else {
                                by.runOnUiThread(new Runnable() { // from class: com.kwad.components.ad.feed.c.3.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            com.kwad.sdk.commercial.convert.d.e(com.kwad.sdk.core.response.b.e.eG(c.this.mAdTemplate), SystemClock.elapsedRealtime() - elapsedRealtime);
                                        } catch (Throwable th) {
                                            ServiceProvider.reportSdkCaughtException(th);
                                        }
                                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                        adRenderListener.onAdRenderSuccess(c.this.gQ);
                                        com.kwad.components.ad.feed.monitor.b.a(2, c.this.mAdTemplate, com.kwad.sdk.core.response.b.a.bf(c.this.mAdInfo), c.this.gV.get());
                                    }
                                });
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            return;
        }
        if (this.gQ != null) {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.c.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    try {
                        com.kwad.sdk.commercial.convert.d.e(com.kwad.sdk.core.response.b.e.eG(c.this.mAdTemplate), SystemClock.elapsedRealtime() - elapsedRealtime);
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    adRenderListener.onAdRenderSuccess(c.this.gQ);
                    com.kwad.components.ad.feed.monitor.b.a(2, c.this.mAdTemplate, com.kwad.sdk.core.response.b.a.bf(c.this.mAdInfo), c.this.gV.get());
                }
            });
            return;
        }
        com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSv;
        adRenderListener.onAdRenderFailed(eVar.errorCode, eVar.msg);
        this.gU.set(false);
        this.gT.set(false);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setAdInteractionListener(KsFeedAd.AdInteractionListener adInteractionListener) {
        this.gP = adInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    @SuppressLint({"WrongConstant"})
    public final void setVideoPlayConfig(@Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                this.bZ.setVideoSoundEnable(kSAdVideoPlayConfigImpl.isVideoSoundEnable());
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() != 0) {
                this.bZ.setVideoAutoPlayType(kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
            } else if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                this.bZ.setDataFlowAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
            } else {
                this.bZ.setDataFlowAutoStart(com.kwad.sdk.core.config.e.JR());
                try {
                    this.bZ.setVideoAutoPlayType(0);
                } catch (NoSuchMethodError unused) {
                } catch (Throwable th) {
                    com.kwad.components.core.d.a.reportSdkCaughtException(th);
                }
            }
            com.kwad.components.core.widget.b bVar = this.gQ;
            if (bVar instanceof q) {
                ((q) bVar).setVideoPlayConfig(this.bZ);
            }
            com.kwad.components.core.widget.b bVar2 = this.gQ;
            if (bVar2 instanceof r) {
                ((r) bVar2).setVideoPlayConfig(this.bZ);
            }
            com.kwad.components.core.widget.b bVar3 = this.gQ;
            if (bVar3 instanceof com.kwad.components.ad.feed.widget.c) {
                ((com.kwad.components.ad.feed.widget.c) bVar3).setVideoPlayConfig(this.bZ);
            }
        }
        if (isVideoSoundEnable()) {
            this.mAdTemplate.mInitVoiceStatus = 2;
        } else {
            this.mAdTemplate.mInitVoiceStatus = 1;
        }
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setVideoSoundEnable(boolean z) {
        this.bZ.setVideoSoundEnable(z);
        if (this.bZ.isVideoSoundEnable()) {
            this.mAdTemplate.mInitVoiceStatus = 2;
        } else {
            this.mAdTemplate.mInitVoiceStatus = 1;
        }
    }

    @Override // com.kwad.components.core.internal.api.a
    public final boolean supportPushAd() {
        return true;
    }

    @Override // com.kwad.components.core.internal.api.a
    public final void b(com.kwad.components.core.internal.api.b bVar) {
        this.bz.b(bVar);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        com.kwad.sdk.core.adlog.c.m(adTemplate, j2);
    }

    @Override // com.kwad.components.core.internal.api.a
    public final void a(com.kwad.components.core.internal.api.b bVar) {
        this.bz.a(bVar);
    }

    public final void a(@NonNull final a aVar) {
        Context context = ServiceProvider.getContext();
        this.mAdTemplate.loadType = 2;
        this.gT.set(true);
        com.kwad.components.core.widget.b<?, ?> C = C(context);
        this.gQ = C;
        if (C != null) {
            if (C instanceof q) {
                q qVar = (q) C;
                qVar.setPreloadListener(new q.a() { // from class: com.kwad.components.ad.feed.c.4
                    @Override // com.kwad.components.ad.feed.widget.q.a
                    public final void d(int i, String str) {
                        c cVar = c.this;
                        cVar.a(cVar.gQ, false);
                        c.this.gU.set(true);
                        aVar.d(i, str);
                    }
                });
                qVar.d(this.mAdResultData);
                return;
            } else {
                if (C instanceof r) {
                    r rVar = (r) C;
                    rVar.setTKLoadListener(new r.a() { // from class: com.kwad.components.ad.feed.c.5
                        @Override // com.kwad.components.ad.feed.widget.r.a
                        public final void d(int i, String str) {
                            c cVar = c.this;
                            cVar.a(cVar.gQ, false);
                            c.this.gU.set(true);
                            aVar.d(i, str);
                        }
                    });
                    rVar.d(this.mAdResultData);
                    return;
                }
                C.d((com.kwad.components.core.widget.b<?, ?>) this.mAdResultData);
                com.kwad.components.core.widget.b bVar = this.gQ;
                if (bVar instanceof com.kwad.components.ad.feed.widget.c) {
                    ((com.kwad.components.ad.feed.widget.c) bVar).b(this.bZ);
                }
                a(this.gQ, true);
                this.gU.set(true);
                aVar.d(1, "");
                return;
            }
        }
        this.gU.set(false);
        this.gT.set(false);
        aVar.d(1, "render Failed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.kwad.components.core.widget.b bVar, final boolean z) {
        if (bVar == null) {
            return;
        }
        bVar.setInnerAdInteractionListener(new b.a() { // from class: com.kwad.components.ad.feed.c.6
            @Override // com.kwad.components.core.widget.b.a
            public final void onAdClicked() {
                if (c.this.gP != null) {
                    c.this.gP.onAdClicked();
                }
                com.kwad.components.ad.feed.monitor.b.a(4, c.this.mAdTemplate, com.kwad.sdk.core.response.b.a.bf(c.this.mAdInfo), z ? 1 : 2);
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onAdShow() {
                com.kwad.components.ad.feed.monitor.b.o(c.this.mAdTemplate);
                com.kwad.sdk.commercial.convert.c.cd(c.this.mAdTemplate);
                if (c.this.gP != null) {
                    c.this.gP.onAdShow();
                }
                com.kwad.components.ad.feed.monitor.b.a(3, c.this.mAdTemplate, com.kwad.sdk.core.response.b.a.bf(c.this.mAdInfo), z ? 1 : 2);
                if (z) {
                    com.kwad.sdk.core.adlog.c.b bVar2 = new com.kwad.sdk.core.adlog.c.b();
                    a.C0779a c0779a = new a.C0779a();
                    FeedType fromInt = FeedType.fromInt(c.this.mAdTemplate.type, c.this.mAdTemplate.defaultType);
                    if (fromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        fromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    c0779a.templateId = String.valueOf(fromInt.getType());
                    c0779a.aKw = String.valueOf(fromInt.getFeedDefaultType() == null ? 0 : fromInt.getFeedDefaultType().getDefaultType());
                    bVar2.b(c0779a);
                    bVar2.z(c.this.gQ.getHeight(), c.this.gQ.getWidth());
                    com.kwad.components.core.t.b.wE().a(c.this.mAdTemplate, null, bVar2);
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDislikeClicked() {
                if (c.this.gP != null) {
                    c.this.gP.onDislikeClicked();
                    try {
                        if (bVar.getParent() instanceof ViewGroup) {
                            ((ViewGroup) bVar.getParent()).removeView(bVar);
                        }
                    } catch (Exception e) {
                        com.kwad.sdk.core.d.c.printStackTrace(e);
                    }
                }
                com.kwad.components.ad.feed.monitor.b.a(5, c.this.mAdTemplate, com.kwad.sdk.core.response.b.a.bf(c.this.mAdInfo), z ? 1 : 2);
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDownloadTipsDialogDismiss() {
                if (c.this.gP != null) {
                    try {
                        c.this.gP.onDownloadTipsDialogDismiss();
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.kwad.components.core.widget.b.a
            public final void onDownloadTipsDialogShow() {
                if (c.this.gP != null) {
                    try {
                        c.this.gP.onDownloadTipsDialogShow();
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }
}
