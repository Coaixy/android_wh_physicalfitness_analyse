package com.kwad.components.ad.splashscreen;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.core.e.d.a;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bx;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends com.kwad.sdk.mvp.a {
    public long GA;
    public long GB;
    public long GC;
    public long GD;
    public long GE;
    public long GF;
    private KsSplashScreenAd.SplashScreenAdInteractionListener Gb;

    @Nullable
    public com.kwad.components.ad.splashscreen.d.a Gn;
    public StyleTemplate Go;
    public com.kwad.sdk.core.j.a Gp;
    public int Gx;
    public int Gy;
    public long Gz;
    public AdResultData mAdResultData;

    @NonNull
    public SceneImpl mAdScene;
    public com.kwad.components.core.e.d.d mApkDownloadHelper;

    @NonNull
    public AdBaseFrameLayout mRootContainer;
    public long mStartRenderTime;
    public bx mTimerHelper;

    @NonNull
    public KsVideoPlayConfig mVideoPlayConfig;
    private List<g> Gq = new CopyOnWriteArrayList();
    private List<f> Gr = new CopyOnWriteArrayList();
    public boolean Gs = false;
    private boolean Gt = false;
    public boolean Gu = false;
    public boolean Gv = false;
    public boolean bT = false;
    public long Gw = SystemClock.elapsedRealtime();
    public boolean isWebTimeout = false;

    public interface a {
        void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar);
    }

    public static boolean af(AdTemplate adTemplate) {
        AdMatrixInfo.SplashPlayCardTKInfo dR;
        return com.kwad.sdk.core.config.e.JH() && (dR = com.kwad.sdk.core.response.b.b.dR(adTemplate)) != null && !TextUtils.isEmpty(dR.templateId) && dR.renderType == 1;
    }

    private void mk() {
        ml();
        Iterator<g> it = this.Gq.iterator();
        while (it.hasNext()) {
            it.next().lX();
        }
    }

    private void ml() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        SplashMonitorInfo elementTypes = new SplashMonitorInfo().setLoadType(this.mAdTemplate.splashAdLoadType).setStatus(8).setElementTypes(com.kwad.components.core.webview.tachikoma.e.a.zz().zA());
        bx bxVar = this.mTimerHelper;
        com.kwad.sdk.commercial.c.m(elementTypes.setShowEndTime(bxVar != null ? bxVar.getTime() : -1L).setRotateComposeTimeout(this.bT).setTkDefaultTimeout(af(this.mAdTemplate) ? com.kwad.sdk.core.response.b.b.dS(this.mAdTemplate) : com.kwad.sdk.core.response.b.b.dO(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate))).setSoSource(this.Gx).setSoLoadTime(this.Gz).setOfflineSource(this.Gy).setOfflineLoadTime(this.GA).setTkFileLoadTime(this.GB).setTkInitTime(this.GC).setTkRenderTime(this.GD).setNativeLoadTime(this.GE).setWebTimeout(this.isWebTimeout).setWebLoadTime(this.GF).setInteractiveStyle(com.kwad.sdk.core.response.b.b.dV(eM)).setInteractivityDefaultStyle(com.kwad.sdk.core.response.b.b.dW(eM)).setCreativeId(com.kwad.sdk.core.response.b.a.L(eM)).setAdTemplate(this.mAdTemplate));
        com.kwad.components.core.webview.tachikoma.e.a.zz().zB();
    }

    private void mm() {
        Iterator<f> it = this.Gr.iterator();
        while (it.hasNext()) {
            it.next().lT();
        }
    }

    public static boolean o(@NonNull AdInfo adInfo) {
        return adInfo.adSplashInfo.fullScreenClickSwitch == 1;
    }

    public static boolean s(AdInfo adInfo) {
        return com.kwad.sdk.core.response.b.b.dG(adInfo) && com.kwad.sdk.core.response.b.a.bh(adInfo);
    }

    public final void U(Context context) {
        if (this.mAdTemplate.mPvReported) {
            return;
        }
        com.kwad.components.ad.splashscreen.local.a.V(context);
        if (!com.kwad.sdk.core.config.e.KF()) {
            com.kwad.components.core.t.b.wE().a(this.mAdTemplate, null, null);
        }
        com.kwad.sdk.commercial.convert.c.cd(this.mAdTemplate);
        ag(true);
    }

    @MainThread
    public final void Z() {
        this.mAdTemplate.converted = true;
        com.kwad.components.ad.splashscreen.monitor.a.mo().aj(this.mAdTemplate);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdClicked();
        }
        com.kwad.components.ad.splashscreen.monitor.a.mo().ah(this.mAdTemplate);
    }

    public final void a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
    }

    @MainThread
    public final void ag(boolean z) {
        if (this.Gt) {
            return;
        }
        this.Gt = true;
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowStart();
        }
        if (z && com.kwad.sdk.core.config.e.KF()) {
            com.kwad.components.core.t.b.wE().a(this.mAdTemplate, null, null);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.mAdTemplate.showTime = elapsedRealtime;
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        AdTemplate adTemplate = this.mAdTemplate;
        com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, elapsedRealtime - adTemplate.showStartTime, elapsedRealtime - adTemplate.addStartTime, elapsedRealtime - adTemplate.requestStartTime);
        com.kwad.components.ad.splashscreen.monitor.c.at(this.mAdTemplate);
        com.kwad.components.ad.splashscreen.monitor.a.mo().v(this.mAdTemplate);
        com.kwad.sdk.a.a.c.Hh().bB(true);
        bx bxVar = this.mTimerHelper;
        if (bxVar != null) {
            bxVar.startTiming();
        }
    }

    public final void an(int i) {
        Iterator<g> it = this.Gq.iterator();
        while (it.hasNext()) {
            it.next().am(i);
        }
    }

    public final void c(int i, Context context, int i2, int i3) {
        a(i, context, i2, i3, null);
    }

    @MainThread
    public final void lY() {
        com.kwad.components.ad.splashscreen.monitor.a.mo().ak(this.mAdTemplate);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
        com.kwad.components.ad.splashscreen.monitor.a.mo().w(this.mAdTemplate);
    }

    public final void lZ() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowError(0, "onMediaPlayError");
        }
    }

    public final void ma() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowStart();
        }
    }

    public final void mb() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
    }

    public final void mc() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onSkippedAd();
        }
    }

    public final void md() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdClicked();
        }
    }

    public final void me() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            try {
                splashScreenAdInteractionListener.onDownloadTipsDialogShow();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
    }

    public final void mf() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            try {
                splashScreenAdInteractionListener.onDownloadTipsDialogCancel();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
    }

    public final void mg() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            try {
                splashScreenAdInteractionListener.onDownloadTipsDialogDismiss();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
    }

    @MainThread
    public final void mh() {
        if (this.Gs) {
            return;
        }
        this.Gs = true;
        if (!s(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)) || this.mAdTemplate.converted) {
            a.C0779a c0779a = new a.C0779a();
            bx bxVar = this.mTimerHelper;
            if (bxVar != null) {
                c0779a.duration = bxVar.getTime();
            }
            com.kwad.sdk.core.adlog.c.b(this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dT(14).eb(22).b(c0779a), (JSONObject) null);
            com.kwad.components.ad.splashscreen.monitor.a.mo().ak(this.mAdTemplate);
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
            if (splashScreenAdInteractionListener != null) {
                splashScreenAdInteractionListener.onAdShowEnd();
            }
            com.kwad.components.ad.splashscreen.monitor.a.mo().w(this.mAdTemplate);
        } else {
            mm();
        }
        mk();
    }

    @MainThread
    public final void mi() {
        com.kwad.components.ad.splashscreen.monitor.a.mo().ak(this.mAdTemplate);
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowEnd();
        }
        com.kwad.components.ad.splashscreen.monitor.a.mo().w(this.mAdTemplate);
    }

    @MainThread
    public final void mj() {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onSkippedAd();
        }
        com.kwad.components.ad.splashscreen.monitor.a.mo().w(this.mAdTemplate);
        mk();
    }

    public final void mn() {
        this.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.h.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (com.kwad.components.core.e.c.b.ps()) {
                    h.this.mRootContainer.postDelayed(this, 1000L);
                } else {
                    h.this.mi();
                }
            }
        });
    }

    @Override // com.kwad.sdk.mvp.a
    public final void release() {
        com.kwad.components.ad.splashscreen.d.a aVar = this.Gn;
        if (aVar != null) {
            aVar.release();
        }
        com.kwad.sdk.core.j.a aVar2 = this.Gp;
        if (aVar2 != null) {
            aVar2.release();
        }
    }

    public final void setSplashScreenAdListener(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.Gb = splashScreenAdInteractionListener;
    }

    public final void b(g gVar) {
        this.Gq.remove(gVar);
    }

    @MainThread
    public final void c(int i, String str) {
        KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
        if (splashScreenAdInteractionListener != null) {
            splashScreenAdInteractionListener.onAdShowError(i, str);
        }
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.e(this.mAdTemplate, i, String.valueOf(str));
        mk();
    }

    public final void a(final int i, Context context, final int i2, int i3, final a aVar) {
        com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        com.kwad.components.core.e.d.a.a(new a.C0705a(context).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aD(i3).as(i3 == 1).aC(i2).aB(i).a(new a.b() { // from class: com.kwad.components.ad.splashscreen.h.1
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.components.ad.splashscreen.monitor.a.mo().aj(h.this.mAdTemplate);
                if (h.this.Gb != null) {
                    h.this.Gb.onAdClicked();
                }
                com.kwad.components.ad.splashscreen.monitor.a.mo().ah(h.this.mAdTemplate);
                JSONObject jSONObject = new JSONObject();
                try {
                    com.kwad.components.ad.splashscreen.d.a aVar2 = h.this.Gn;
                    if (aVar2 != null) {
                        jSONObject.put("duration", aVar2.getCurrentPosition());
                    }
                } catch (JSONException e) {
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                }
                com.kwad.sdk.core.adlog.c.b f = new com.kwad.sdk.core.adlog.c.b().dS(i2).f(h.this.mRootContainer.getTouchCoords());
                if (i == 2) {
                    f.eb(6);
                }
                com.kwad.sdk.core.adlog.c.a(h.this.mAdTemplate, f, jSONObject);
                a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.b(f);
                }
            }
        }));
    }

    public final void b(f fVar) {
        if (fVar == null) {
            return;
        }
        this.Gr.remove(fVar);
    }

    public final void a(g gVar) {
        this.Gq.add(gVar);
    }

    public final void a(f fVar) {
        if (fVar == null) {
            return;
        }
        this.Gr.add(fVar);
    }
}
