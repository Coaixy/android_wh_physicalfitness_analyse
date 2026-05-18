package com.kwad.components.ad.splashscreen.presenter.playcard;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.presenter.e;
import com.kwad.components.ad.splashscreen.presenter.j;
import com.kwad.components.core.webview.tachikoma.f.g;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends e {
    private com.kwad.components.core.offline.a.f.b JC;
    private long JD;
    private volatile boolean JE = false;
    private g mw = new g() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.1
        @Override // com.kwad.components.core.webview.tachikoma.f.g
        public final void a(String str, long j, long j2, long j3) {
            try {
                if (a.this.Hc.mStartRenderTime > 0 && !TextUtils.isEmpty(str) && str.equals(com.kwad.sdk.core.response.b.b.eh(a.this.Hc.mAdTemplate))) {
                    com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(a.this.Hc.mAdTemplate), 2, SystemClock.elapsedRealtime() - a.this.Hc.mStartRenderTime);
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
            if (TextUtils.isEmpty(str) || !str.equals(com.kwad.sdk.core.response.b.b.eh(a.this.Hc.mAdTemplate))) {
                return;
            }
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.a(a.this.Hc.mAdTemplate, a.this.Hc.Go, a.this.Hc.Gx, a.this.Hc.Gz, a.this.Hc.Gy, a.this.Hc.GA, j, j2, j3, SystemClock.elapsedRealtime() - a.this.JD);
            a.this.Hc.GB = j;
            a.this.Hc.GC = j2;
            a.this.Hc.GD = j3;
            by.c(a.this.JF);
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.b
        public final void v(String str) {
            a.this.Hc.bT = true;
            if ("tk_splash".equals(str)) {
                a.this.aV();
            }
        }
    };
    private final Runnable JF = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.2
        @Override // java.lang.Runnable
        public final void run() {
            if (!a.this.JE) {
                a.this.nq();
                return;
            }
            a.this.Hc.bT = true;
            a.this.aV();
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.c(a.this.Hc.mAdTemplate, a.this.Hc.Go);
        }
    };
    private com.kwad.components.core.offline.a.f.a JG = new com.kwad.components.core.offline.a.f.a() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.3
        @Override // com.kwad.components.core.offline.a.f.a
        public final void a(int i, int i2, long j, long j2) {
            a.this.Hc.Gx = i;
            a.this.Hc.Gy = i2;
            a.this.Hc.Gz = j;
            a.this.Hc.GA = j2;
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.g(a.this.Hc.mAdTemplate, SystemClock.elapsedRealtime() - a.this.JD);
            a.this.nq();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void aV() {
        h hVar = this.Hc;
        if (hVar.Gv) {
            return;
        }
        hVar.Gv = true;
        hVar.Gu = true;
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.this.a(new j(), true);
            }
        });
    }

    private void np() {
        com.kwad.components.core.offline.a.f.b bVar = (com.kwad.components.core.offline.a.f.b) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.f.b.class);
        this.JC = bVar;
        if (bVar != null) {
            bVar.a(this.JG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nq() {
        if (this.JE) {
            return;
        }
        this.JE = true;
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.a.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.this.a(new com.kwad.components.ad.splashscreen.presenter.a.a(), true);
            }
        });
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.JD = SystemClock.elapsedRealtime();
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        h hVar = this.Hc;
        com.kwad.components.ad.splashscreen.monitor.b.a(hVar.mAdTemplate, hVar.Go);
        h hVar2 = this.Hc;
        hVar2.Gw = this.JD;
        by.runOnUiThreadDelay(this.JF, com.kwad.sdk.core.response.b.b.dS(hVar2.mAdTemplate));
        com.kwad.components.core.webview.tachikoma.e.c.zF().a(this.mw);
        np();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.core.offline.a.f.b bVar = this.JC;
        if (bVar != null) {
            bVar.b(this.JG);
        }
        by.c(this.JF);
        com.kwad.components.core.webview.tachikoma.e.c.zF().b(this.mw);
    }
}
