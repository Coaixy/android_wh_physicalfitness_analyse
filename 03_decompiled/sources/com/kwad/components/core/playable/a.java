package com.kwad.components.core.playable;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.webview.jshandler.ag;
import com.kwad.components.core.webview.jshandler.ah;
import com.kwad.components.core.webview.jshandler.am;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bj;
import com.kwad.components.core.webview.jshandler.j;
import com.kwad.components.core.webview.jshandler.n;
import com.kwad.components.core.webview.jshandler.o;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.tachikoma.b.f;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.b;
import com.kwad.sdk.utils.by;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements p {
    private final KsAdWebView ahX;
    private long ahY;
    private int ahZ;
    private PlayableSource aia = PlayableSource.UNKNOWN_TRYPLAY_ENTRY_SOURCE;
    private List<as.b> aib = new CopyOnWriteArrayList();
    private List<KsAdWebView.e> aic = new CopyOnWriteArrayList();

    @Nullable
    private com.kwad.components.core.webview.a eW;
    private az eZ;

    @Nullable
    private AdTemplate mAdTemplate;
    private d mApkDownloadHelper;
    private Context mContext;
    private AdBaseFrameLayout mRootContainer;

    /* renamed from: com.kwad.components.core.playable.a$a, reason: collision with other inner class name */
    public static class C0734a implements bj.b {
        private final WeakReference<a> aie;

        public C0734a(a aVar) {
            this.aie = new WeakReference<>(aVar);
        }

        @Override // com.kwad.components.core.webview.jshandler.bj.b
        public final void ae(int i) {
            a aVar = this.aie.get();
            if (aVar != null) {
                aVar.bF(i);
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public a(KsAdWebView ksAdWebView) {
        this.ahX = ksAdWebView;
        ksAdWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.playable.a.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                a.this.ahY = SystemClock.elapsedRealtime();
                a.this.ahX.getClientConfig().bQ(true);
                return false;
            }
        });
        ksAdWebView.setClientConfig(ksAdWebView.getClientConfig().fm(this.mAdTemplate).b(jB()));
        a(ksAdWebView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bF(int i) {
        if (getAdTemplate() == null) {
            return;
        }
        long Kf = e.Kf();
        if (Kf <= 0 || SystemClock.elapsedRealtime() - this.ahY <= Kf) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(this.mContext).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(false).aC(i).d(this.mRootContainer.getTouchCoords()).au(true));
        }
    }

    private void bf() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    @Nullable
    private AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    private String getUrl() {
        AdTemplate adTemplate = this.mAdTemplate;
        return adTemplate == null ? "" : com.kwad.sdk.core.response.b.a.bV(com.kwad.sdk.core.response.b.e.eM(adTemplate));
    }

    private KsAdWebView.e jB() {
        return new KsAdWebView.e() { // from class: com.kwad.components.core.playable.a.2
            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
                Iterator it = a.this.aic.iterator();
                while (it.hasNext()) {
                    ((KsAdWebView.e) it.next()).onPageFinished();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageStart() {
                Iterator it = a.this.aic.iterator();
                while (it.hasNext()) {
                    ((KsAdWebView.e) it.next()).onPageStart();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str, String str2) {
                Iterator it = a.this.aic.iterator();
                while (it.hasNext()) {
                    ((KsAdWebView.e) it.next()).onReceivedHttpError(i, str, str2);
                }
            }
        };
    }

    private void uu() {
        if (com.kwad.sdk.core.response.b.a.bR(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)) > 0) {
            by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.playable.a.4
                @Override // java.lang.Runnable
                @SuppressLint({"SetTextI18n"})
                public final void run() {
                    a.this.ahX.getClientConfig().bQ(true);
                }
            }, com.kwad.sdk.core.response.b.a.bR(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)));
        }
        if (com.kwad.sdk.core.response.b.a.bR(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate)) == 0) {
            this.ahX.getClientConfig().bQ(true);
        }
    }

    public final void e(PlayableSource playableSource) {
        if (playableSource != null) {
            this.aia = playableSource;
        }
        if (this.ahX == null) {
            return;
        }
        uu();
        c.d("PlayableViewHelper", "showPlayable");
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yw();
        }
        this.ahX.setVisibility(0);
        az azVar2 = this.eZ;
        if (azVar2 != null) {
            azVar2.yx();
        }
    }

    public final long getLoadTime() {
        KsAdWebView ksAdWebView = this.ahX;
        if (ksAdWebView != null) {
            return ksAdWebView.getLoadTime();
        }
        return -1L;
    }

    public final void iR() {
        c.d("PlayableViewHelper", "showPlayable");
        if (this.ahX == null) {
            return;
        }
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yy();
        }
        this.ahX.setVisibility(8);
        az azVar2 = this.eZ;
        if (azVar2 != null) {
            azVar2.yz();
        }
        this.ahX.reload();
    }

    public final void vw() {
        com.kwad.components.core.webview.a aVar = this.eW;
        if (aVar != null) {
            aVar.destroy();
            this.eW = null;
        }
    }

    public final void vx() {
        KsAdWebView ksAdWebView;
        if (this.mAdTemplate == null || (ksAdWebView = this.ahX) == null) {
            return;
        }
        ksAdWebView.getClientConfig().bQ(false);
        String url = getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.ahX.loadUrl(url);
        }
        com.kwad.sdk.core.adlog.c.cv(this.mAdTemplate);
    }

    public final boolean vy() {
        return this.ahX != null && this.ahZ == 1;
    }

    public final void b(@Nullable as.b bVar) {
        this.aib.remove(bVar);
    }

    private static void a(KsAdWebView ksAdWebView) {
        if (e.Ke()) {
            ksAdWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final void a(AdTemplate adTemplate, AdBaseFrameLayout adBaseFrameLayout, d dVar) {
        if (this.ahX == null) {
            c.w("PlayableViewHelper", "registerJsBridge mPlayableView is null");
            return;
        }
        this.mContext = adBaseFrameLayout.getContext();
        this.mRootContainer = adBaseFrameLayout;
        this.mAdTemplate = adTemplate;
        this.mApkDownloadHelper = dVar;
        this.ahZ = -1;
        b bVar = new b();
        bVar.setAdTemplate(adTemplate);
        bVar.mScreenOrientation = 0;
        AdBaseFrameLayout adBaseFrameLayout2 = this.mRootContainer;
        bVar.baX = adBaseFrameLayout2;
        bVar.ads = adBaseFrameLayout2;
        bVar.acz = this.ahX;
        bf();
        com.kwad.components.core.webview.a aVar = new com.kwad.components.core.webview.a(this.ahX);
        this.eW = aVar;
        a(bVar, aVar, dVar);
        this.ahX.addJavascriptInterface(this.eW, "KwaiAd");
    }

    public final void a(@Nullable as.b bVar) {
        this.aib.add(bVar);
    }

    public final void a(@Nullable KsAdWebView.e eVar) {
        this.aic.add(eVar);
    }

    private void a(b bVar, com.kwad.components.core.webview.a aVar, d dVar) {
        aVar.a(new bj(bVar, dVar, new C0734a(this)));
        aVar.a(new as(new as.b() { // from class: com.kwad.components.core.playable.a.3
            @Override // com.kwad.components.core.webview.jshandler.as.b
            public final void a(as.a aVar2) {
                a.this.ahZ = aVar2.status;
                if (aVar2.status == 1 && a.this.mAdTemplate != null) {
                    com.kwad.sdk.core.adlog.c.cu(a.this.mAdTemplate);
                }
                Iterator it = a.this.aib.iterator();
                while (it.hasNext()) {
                    ((as.b) it.next()).a(aVar2);
                }
            }
        }, getUrl()));
        aVar.a(new am(bVar));
        aVar.b(new o(bVar));
        aVar.b(new n(bVar));
        this.eZ = new az();
        aVar.a(new ah());
        aVar.a(new ag(bVar));
        aVar.a(new f());
        aVar.a(this.eZ);
        aVar.a(new j(this));
    }

    @Override // com.kwad.components.core.webview.jshandler.p
    public final void a(j jVar, String str) {
        AdTemplate adTemplate;
        if ("playableSrc".equals(str)) {
            jVar.f(this.aia);
        }
        if (!"getAdType".equals(str) || (adTemplate = this.mAdTemplate) == null) {
            return;
        }
        jVar.bS(adTemplate.adStyle);
    }
}
