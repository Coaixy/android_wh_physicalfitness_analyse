package com.kwad.components.ad.splashscreen.presenter.playcard;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.presenter.e;
import com.kwad.components.ad.splashscreen.presenter.s;
import com.kwad.components.core.webview.tachikoma.f.g;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends e {
    private com.kwad.components.core.offline.a.f.b JC;
    private long JD;
    private volatile boolean JE = false;
    private g mw = new g() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.1
        @Override // com.kwad.components.core.webview.tachikoma.f.g
        public final void a(String str, long j, long j2, long j3) {
            if (TextUtils.isEmpty(str) || !str.equals(com.kwad.sdk.core.response.b.b.eh(b.this.Hc.mAdTemplate))) {
                return;
            }
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.a(b.this.Hc.mAdTemplate, b.this.Hc.Go, b.this.Hc.Gx, b.this.Hc.Gz, b.this.Hc.Gy, b.this.Hc.GA, j, j2, j3, SystemClock.elapsedRealtime() - b.this.JD);
            b.this.Hc.GB = j;
            b.this.Hc.GC = j2;
            b.this.Hc.GD = j3;
            by.c(b.this.JF);
        }

        @Override // com.kwad.components.core.webview.tachikoma.f.b
        public final void v(String str) {
            b.this.Hc.bT = true;
            if ("tk_splash".equals(str)) {
                b.this.nr();
            }
        }
    };
    private final Runnable JF = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.2
        @Override // java.lang.Runnable
        public final void run() {
            if (!b.this.JE) {
                b.this.nq();
                return;
            }
            b.this.Hc.bT = true;
            b.this.nr();
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.c(b.this.Hc.mAdTemplate, b.this.Hc.Go);
        }
    };
    private com.kwad.components.core.offline.a.f.a JG = new com.kwad.components.core.offline.a.f.a() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.3
        @Override // com.kwad.components.core.offline.a.f.a
        public final void a(int i, int i2, long j, long j2) {
            b.this.Hc.Gx = i;
            b.this.Hc.Gy = i2;
            b.this.Hc.Gz = j;
            b.this.Hc.GA = j2;
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.g(b.this.Hc.mAdTemplate, SystemClock.elapsedRealtime() - b.this.JD);
            b.this.nq();
        }
    };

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
        if (ns()) {
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.4
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(new d(), true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nr() {
        if (com.kwad.sdk.core.response.b.b.eb(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate))) {
            h hVar = this.Hc;
            if (hVar.Gu) {
                return;
            }
            hVar.Gu = true;
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.playcard.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(new s(), true);
                }
            });
        }
    }

    private boolean ns() {
        if (com.kwad.sdk.core.config.e.JH()) {
            return com.kwad.sdk.core.response.b.b.dJ(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate));
        }
        return false;
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.JD = SystemClock.elapsedRealtime();
        if (ns()) {
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            h hVar = this.Hc;
            com.kwad.components.ad.splashscreen.monitor.b.a(hVar.mAdTemplate, hVar.Go);
            h hVar2 = this.Hc;
            hVar2.Gw = this.JD;
            by.runOnUiThreadDelay(this.JF, com.kwad.sdk.core.response.b.b.dO(com.kwad.sdk.core.response.b.e.eM(hVar2.mAdTemplate)));
            com.kwad.components.core.webview.tachikoma.e.c.zF().a(this.mw);
        }
        if (com.kwad.sdk.core.config.e.JH()) {
            np();
        } else {
            nr();
        }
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
        if (ns()) {
            by.c(this.JF);
            com.kwad.components.core.webview.tachikoma.e.c.zF().b(this.mw);
        }
    }
}
