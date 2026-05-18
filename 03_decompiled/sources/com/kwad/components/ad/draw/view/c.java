package com.kwad.components.ad.draw.view;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.inter.data.AdEventType;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.ad.draw.c;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.n;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.c.y;
import com.kwad.components.core.webview.tachikoma.i;
import com.kwad.components.core.webview.tachikoma.j;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.c.d;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.widget.g;
import com.kwad.sdk.wrapper.m;
import com.opos.mobad.activity.VideoActivity;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends KSFrameLayout {
    private boolean dH;

    /* renamed from: do, reason: not valid java name */
    private KsDrawAd.AdInteractionListener f5do;
    private boolean ds;
    private com.kwad.sdk.core.j.b du;
    private long fN;
    private com.kwad.components.core.widget.a.c fn;
    private boolean fq;
    private final com.kwad.sdk.core.j.c fv;
    private i gb;
    private KSFrameLayout gc;
    private c.a gd;
    private boolean ge;
    private int gf;
    private boolean gg;
    private AdInfo mAdInfo;

    @NonNull
    private AdResultData mAdResultData;

    @NonNull
    private AdTemplate mAdTemplate;
    private Context mContext;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public boolean gi;
        public int status;
    }

    public c(@NonNull Context context) {
        super(context);
        this.fv = new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.draw.view.c.2
            @Override // com.kwad.sdk.core.j.c
            public final void bt() {
                if (!c.this.mAdTemplate.mPvReported && c.this.f5do != null && !c.this.mAdTemplate.mHasAdShow) {
                    c.this.f5do.onAdShow();
                    com.kwad.components.ad.draw.a.c.a(c.this.mAdTemplate, 2, 2);
                    c.this.mAdTemplate.mHasAdShow = true;
                }
                if (!c.this.gg) {
                    c.this.setLifeStatue(AdEventType.SHOW_START);
                    c.this.setLifeStatue("showEnd");
                    c.this.gg = true;
                }
                c.this.setLifeStatue("pageVisiable");
            }

            @Override // com.kwad.sdk.core.j.c
            public final void bu() {
                c.this.setLifeStatue("pageInvisiable");
            }
        };
        B(context);
    }

    private void B(Context context) {
        this.mContext = context;
        m.inflate(context, R.layout.ksad_draw_tk_layout, this);
        this.gc = (KSFrameLayout) findViewById(R.id.ksad_draw_tk_container);
        int a2 = e.a(com.kwad.sdk.core.config.c.aOK);
        this.gb = new i(context, a2, a2);
        final WeakReference weakReference = new WeakReference(m.getActivityFromContext(context));
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new d() { // from class: com.kwad.components.ad.draw.view.c.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                if (c.this.gb != null) {
                    c.this.setLifeStatue("hideStart");
                    c.this.setLifeStatue("hideEnd");
                    c.this.gg = false;
                    c.this.gb.kQ();
                }
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            }
        });
    }

    private void bL() {
        this.fn.a(this.du);
        this.fn.a(this.fv);
        this.fn.zZ();
        if (this.gb != null) {
            this.fN = SystemClock.elapsedRealtime();
            com.kwad.components.ad.draw.a.b.g(this.mAdTemplate);
            this.gb.a(m.getActivityFromContext(this.mContext), this.mAdResultData, new j() { // from class: com.kwad.components.ad.draw.view.c.3
                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(az azVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void aA() {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void aB() {
                    c.this.bM();
                    c.this.bN();
                    c cVar = c.this;
                    cVar.A(cVar.gf);
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void az() {
                    if (c.this.gd != null) {
                        c.this.gd.aI();
                    }
                    c.this.gc.setVisibility(0);
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void f(AdTemplate adTemplate) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final String getRegisterViewKey() {
                    return "ksad-draw-card";
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final FrameLayout getTKContainer() {
                    return c.this.gc;
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final String getTKReaderScene() {
                    return "tk_draw_card";
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final String getTkTemplateId() {
                    return com.kwad.sdk.core.response.b.b.es(c.this.mAdTemplate);
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final g getTouchCoordsView() {
                    return null;
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(o oVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(p pVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(n nVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(u uVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(WebCloseStatus webCloseStatus) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(TKRenderFailReason tKRenderFailReason) {
                    if (c.this.gd != null) {
                        c.this.gd.aJ();
                    }
                    c.this.gc.setVisibility(8);
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
                    if (c.this.f5do != null) {
                        c.this.f5do.onAdClicked();
                    }
                    if (c.this.dH) {
                        return;
                    }
                    c.b(c.this, true);
                    com.kwad.components.ad.draw.a.c.b(c.this.mAdTemplate, 2, 2);
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(ae.a aVar) {
                    aVar.width = com.kwad.sdk.c.a.a.px2dip(c.this.getContext(), c.this.gc.getWidth());
                    aVar.height = com.kwad.sdk.c.a.a.px2dip(c.this.getContext(), c.this.gc.getHeight());
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(a.C0741a c0741a) {
                    if (c.this.f5do != null) {
                        String str = c0741a.aoN;
                        str.hashCode();
                        if (str.equals(VideoActivity.EXTRA_KEY_SHOW_CALLBACK)) {
                            c.this.f5do.onAdShow();
                            if (c.this.mAdTemplate == null || c.this.mAdTemplate.mHasAdShow) {
                                return;
                            }
                            com.kwad.components.ad.draw.a.c.a(c.this.mAdTemplate, 2, 2);
                            c.this.mAdTemplate.mHasAdShow = true;
                            return;
                        }
                        if (str.equals("adClickCallback")) {
                            c.this.f5do.onAdClicked();
                            if (c.this.dH) {
                                return;
                            }
                            c.b(c.this, true);
                            com.kwad.components.ad.draw.a.c.b(c.this.mAdTemplate, 2, 2);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bM() {
        i iVar = this.gb;
        if (iVar != null) {
            iVar.a("setVideoPlayStatusCallback", (String) null, new com.kwad.components.core.webview.tachikoma.a.g() { // from class: com.kwad.components.ad.draw.view.c.4
                @Override // com.kwad.components.core.webview.tachikoma.a.g
                public final void a(y yVar) {
                    if (c.this.f5do != null) {
                        c.this.f5do.onVideoPlayError();
                        com.kwad.components.ad.draw.a.b.a(c.this.mAdTemplate, SystemClock.elapsedRealtime() - c.this.fN, "video play error");
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.a.g
                public final void bP() {
                    if (c.this.f5do != null) {
                        c.this.f5do.onVideoPlayResume();
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.a.g
                public final void bQ() {
                    if (c.this.f5do != null) {
                        c.this.f5do.onVideoPlayPause();
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.a.g
                public final void bR() {
                    if (c.this.f5do != null) {
                        c.this.f5do.onVideoPlayEnd();
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.a.g
                public final void bS() {
                    if (c.this.f5do != null) {
                        c.this.f5do.onVideoPlayStart();
                        com.kwad.components.ad.draw.a.b.a(c.this.mAdTemplate, SystemClock.elapsedRealtime() - c.this.fN);
                        c.this.bN();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bN() {
        if (this.gb != null) {
            n nVar = new n();
            nVar.atO = bO();
            this.gb.a("setVideoMuteStateListener", nVar.toJson().toString(), (com.kwad.sdk.components.m) null);
        }
    }

    private boolean bO() {
        return this.ge ? this.fq : com.kwad.sdk.core.response.b.a.cg(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate));
    }

    public final void A(int i) {
        this.gf = i;
        if (this.gb == null) {
            return;
        }
        a aVar = new a();
        aVar.status = this.gf;
        aVar.gi = this.ds;
        this.gb.a("setVideoPlayerStatus", aVar.toJson().toString(), (com.kwad.sdk.components.m) null);
    }

    public final void bK() {
        this.ds = true;
        A(0);
    }

    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f5do = adInteractionListener;
    }

    public final void setLifeStatue(String str) {
        i iVar = this.gb;
        if (iVar != null) {
            iVar.a("setLifeStatus", str, (com.kwad.sdk.components.m) null);
        }
    }

    public final void setPageExitListener(com.kwad.sdk.core.j.b bVar) {
        this.du = bVar;
    }

    public final void setTKLoadStateListener(c.a aVar) {
        this.gd = aVar;
    }

    public final void setVideoSound(boolean z) {
        this.fq = !z;
        this.ge = true;
        bN();
    }

    public static /* synthetic */ boolean b(c cVar, boolean z) {
        cVar.dH = true;
        return true;
    }

    public final void c(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        this.mAdTemplate = r;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(r);
        this.fn = new com.kwad.components.ad.draw.b(this.gc);
        bL();
    }
}
