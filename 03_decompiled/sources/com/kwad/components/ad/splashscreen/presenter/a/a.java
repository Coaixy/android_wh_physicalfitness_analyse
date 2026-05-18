package com.kwad.components.ad.splashscreen.presenter.a;

import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.ad.splashscreen.f;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.j;
import com.kwad.components.core.webview.jshandler.p;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.m;
import com.kwad.components.core.webview.tachikoma.b.u;
import com.kwad.sdk.R;
import com.kwad.sdk.components.t;
import com.kwad.sdk.utils.bi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends c implements com.kwad.sdk.core.j.c {
    private m JW;
    private boolean JZ = false;
    f Js = new f() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.4
        @Override // com.kwad.components.ad.splashscreen.f
        public final void lT() {
            a.this.dc.postDelayed(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.4.1
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.dc.setVisibility(8);
                }
            }, 500L);
            if (a.this.de != null) {
                a.this.de.yy();
                a.this.de.yz();
            }
        }
    };
    private FrameLayout dc;
    private az de;

    @NonNull
    private m nx() {
        m mVar = new m();
        this.JW = mVar;
        return mVar;
    }

    private void ny() {
        com.kwad.components.ad.splashscreen.d.a aVar = this.Hc.Gn;
        if (aVar != null) {
            aVar.nB();
        }
    }

    @NonNull
    private u nz() {
        u uVar = new u();
        uVar.a(new u.a() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3
            @Override // com.kwad.components.core.webview.tachikoma.b.u.a
            public final void a(final u.b bVar) {
                int i = bVar.status;
                if (i == 1) {
                    a.this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (com.kwad.components.core.e.c.b.ps()) {
                                a.this.Hc.mRootContainer.postDelayed(this, 1000L);
                            } else {
                                a.this.Hc.mh();
                            }
                        }
                    });
                    return;
                }
                if (i == 2) {
                    a.this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            com.kwad.components.ad.splashscreen.monitor.a.mo().ak(a.this.Hc.mAdTemplate);
                            a.this.Hc.mj();
                        }
                    });
                } else if (i == 3) {
                    a.this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.3
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            a.this.Hc.lY();
                        }
                    });
                } else if (i == 4) {
                    a.this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.3.4
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            h hVar = a.this.Hc;
                            u.b bVar2 = bVar;
                            hVar.c(bVar2.errorCode, bVar2.errorMsg);
                        }
                    });
                }
            }
        });
        return uVar;
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        h hVar = this.Hc;
        com.kwad.components.ad.splashscreen.monitor.b.b(hVar.mAdTemplate, hVar.Go);
        this.Hc.Gp.a(this);
        this.Hc.a(this.Js);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        az azVar;
        if (this.Hc.bT) {
            return;
        }
        az azVar2 = this.de;
        if (azVar2 != null) {
            azVar2.yw();
            this.de.yx();
        }
        if (this.JZ && (azVar = this.de) != null) {
            azVar.yA();
        }
        this.dc.setVisibility(0);
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        if (this.Hc.bT) {
            return;
        }
        az azVar = this.de;
        if (azVar != null) {
            azVar.yA();
        } else {
            this.JZ = true;
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        az azVar;
        if (this.Hc.bT || (azVar = this.de) == null) {
            return;
        }
        azVar.yB();
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final FrameLayout getTKContainer() {
        return this.dc;
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_splash";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.cL(this.Hc.mAdTemplate).splashPlayCardTKInfo.templateId;
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c
    public final int nw() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        h hVar = this.Hc;
        return (int) (com.kwad.sdk.core.response.b.b.dS(hVar.mAdTemplate) - (elapsedRealtime - hVar.Gw));
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dc = (FrameLayout) findViewById(R.id.splash_full_tk_play_card_view);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        super.onUnbind();
        this.Hc.Gp.b(this);
        this.Hc.b(this.Js);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        this.dc.setVisibility(8);
        ny();
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        aVar.width = com.kwad.sdk.c.a.a.px2dip(getContext(), this.Hc.mRootContainer.getWidth());
        aVar.height = com.kwad.sdk.c.a.a.px2dip(getContext(), this.Hc.mRootContainer.getHeight());
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        super.a(azVar);
        this.de = azVar;
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.a.c, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        tVar.c(a(bVar));
        tVar.c(nx());
        tVar.c(nz());
        tVar.c(new j(new p() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.1
            @Override // com.kwad.components.core.webview.jshandler.p
            public final void a(j jVar, String str) {
                if (TextUtils.equals(str, "getSplashShowStartTime")) {
                    jVar.S(a.this.Hc.mAdTemplate.showTime);
                }
            }
        }));
    }

    @NonNull
    private z a(com.kwad.sdk.core.webview.b bVar) {
        return new z(bVar, this.Hc.mApkDownloadHelper, new com.kwad.sdk.core.webview.d.a.a() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.2
            @Override // com.kwad.sdk.core.webview.d.a.a
            public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
                if (aVar != null) {
                    a.this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.a.a.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            a.this.Hc.Z();
                        }
                    });
                }
            }
        });
    }
}
