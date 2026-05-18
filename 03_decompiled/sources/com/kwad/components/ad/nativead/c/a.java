package com.kwad.components.ad.nativead.c;

import android.app.Activity;
import android.content.Context;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.nativead.b;
import com.kwad.components.ad.nativead.d;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.webview.jshandler.a;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.ax;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.o;
import com.kwad.components.core.webview.tachikoma.b.p;
import com.kwad.components.core.webview.tachikoma.c.n;
import com.kwad.components.core.webview.tachikoma.c.u;
import com.kwad.components.core.webview.tachikoma.i;
import com.kwad.components.core.webview.tachikoma.j;
import com.kwad.components.core.widget.a.c;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.widget.g;
import com.kwad.sdk.wrapper.m;
import com.opos.mobad.activity.VideoActivity;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends KSFrameLayout {
    private c fn;
    private com.kwad.sdk.core.j.c fv;
    private i gb;

    @Nullable
    private KSFrameLayout gc;
    private az iG;
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;
    private d mApkDownloadHelper;
    private Context mContext;
    private b.c oM;
    private b.e oN;
    private d.a qe;
    private ViewTreeObserver qf;
    private ViewTreeObserver.OnGlobalLayoutListener qg;
    private ae.d qh;
    private int qi;
    private int qj;
    private boolean qk;
    private boolean ql;
    private boolean qm;
    private boolean qn;

    public a(@NonNull Context context) {
        super(context);
        this.qi = 0;
        this.qj = 0;
        this.qk = false;
        B(context);
    }

    private void B(Context context) {
        this.mContext = context;
        m.inflate(context, R.layout.ksad_native_tk_card_layout, this);
        this.gc = (KSFrameLayout) findViewById(R.id.ksad_native_tk_container);
        int a2 = e.a(com.kwad.sdk.core.config.c.aOL);
        this.gb = new i(context, a2, a2);
        final WeakReference weakReference = new WeakReference(m.getActivityFromContext(context));
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.ad.nativead.c.a.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
                a.this.release();
            }
        });
    }

    private void bL() {
        i iVar = this.gb;
        if (iVar != null) {
            iVar.a(m.getActivityFromContext(this.mContext), this.mAdResultData, new j() { // from class: com.kwad.components.ad.nativead.c.a.4
                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(o oVar) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void aA() {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void aB() {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void az() {
                    if (a.this.gc != null) {
                        a.this.gc.setVisibility(0);
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void f(AdTemplate adTemplate) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final String getRegisterViewKey() {
                    return null;
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final FrameLayout getTKContainer() {
                    return a.this.gc;
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final String getTKReaderScene() {
                    return "tk_native_interact_card";
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final String getTkTemplateId() {
                    return com.kwad.sdk.core.response.b.b.dp(a.this.mAdTemplate).templateId;
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final g getTouchCoordsView() {
                    return null;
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
                public final void a(TKRenderFailReason tKRenderFailReason) {
                    if (a.this.gc != null) {
                        a.this.gc.setVisibility(8);
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
                    tVar.c(new ax(new ax.b() { // from class: com.kwad.components.ad.nativead.c.a.4.1
                        @Override // com.kwad.components.core.webview.jshandler.ax.b
                        public final void a(com.kwad.components.core.webview.tachikoma.f.d dVar, AdMatrixInfo.ShakeInfo shakeInfo, AdMatrixInfo.RotateInfo rotateInfo) {
                            a.this.a(dVar, shakeInfo);
                            a.this.a(dVar, rotateInfo);
                        }

                        @Override // com.kwad.components.core.webview.jshandler.ax.b
                        public final void b(com.kwad.components.core.webview.tachikoma.f.d dVar, AdMatrixInfo.ShakeInfo shakeInfo) {
                            a.this.a(dVar, shakeInfo);
                        }

                        @Override // com.kwad.components.core.webview.jshandler.ax.b
                        public final void b(com.kwad.components.core.webview.tachikoma.f.d dVar, AdMatrixInfo.RotateInfo rotateInfo) {
                            a.this.a(dVar, rotateInfo);
                        }
                    }));
                    tVar.c(new z(bVar, a.this.mApkDownloadHelper, (com.kwad.sdk.core.webview.d.a.a) a.this.gb, true));
                    tVar.c(new com.kwad.components.core.webview.jshandler.j(new com.kwad.components.core.webview.jshandler.p() { // from class: com.kwad.components.ad.nativead.c.a.4.2
                        @Override // com.kwad.components.core.webview.jshandler.p
                        public final void a(com.kwad.components.core.webview.jshandler.j jVar, String str) {
                            if (str.equals("getConvertCount")) {
                                jVar.bT(a.this.mAdInfo.convertCount);
                            }
                        }
                    }));
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(@Nullable com.kwad.sdk.core.webview.d.b.a aVar) {
                    if (a.this.qe != null) {
                        a.this.qe.m(new FrameLayout(a.this.mContext));
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(ae.a aVar) {
                    if (a.this.gc != null) {
                        aVar.width = com.kwad.sdk.c.a.a.px2dip(a.this.mContext, a.this.gc.getWidth());
                        aVar.height = com.kwad.sdk.c.a.a.px2dip(a.this.mContext, a.this.gc.getHeight());
                    }
                    if (aVar instanceof ae.b) {
                        a.this.qh = ((ae.b) aVar).apK;
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(WebCloseStatus webCloseStatus) {
                    a.this.release();
                }

                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(az azVar) {
                    a.this.iG = azVar;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // com.kwad.components.core.webview.tachikoma.j
                public final void a(a.C0741a c0741a) {
                    char c;
                    if (a.this.qe == null || c0741a == null) {
                        return;
                    }
                    String str = c0741a.aoN;
                    switch (str.hashCode()) {
                        case -1929947611:
                            if (str.equals(VideoActivity.EXTRA_KEY_SHOW_CALLBACK)) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -532703741:
                            if (str.equals("adDownloadConfirmTipShow")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -268512828:
                            if (str.equals("adDownloadConfirmTipDismiss")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1844215864:
                            if (str.equals("handleDownloadDialog")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1852274314:
                            if (str.equals("adClickCallback")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c == 0) {
                        a.this.qe.m(new FrameLayout(a.this.mContext));
                        return;
                    }
                    if (c == 1) {
                        a.this.qe.ft();
                    } else if (c == 2) {
                        a.this.qe.onDownloadTipsDialogShow();
                    } else {
                        if (c != 3) {
                            return;
                        }
                        a.this.qe.onDownloadTipsDialogDismiss();
                    }
                }
            });
        }
    }

    private void fL() {
        if (this.fn == null) {
            this.fn = new com.kwad.components.ad.nativead.g(this.gc);
        }
        if (this.fv == null) {
            this.fv = new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.nativead.c.a.2
                @Override // com.kwad.sdk.core.j.c
                public final void bt() {
                    if (a.this.iG != null) {
                        if (!a.this.qk) {
                            a.this.iG.yw();
                            a.this.iG.yx();
                            a.a(a.this, true);
                        }
                        a.this.iG.yA();
                    }
                }

                @Override // com.kwad.sdk.core.j.c
                public final void bu() {
                    if (a.this.iG != null) {
                        a.this.iG.yB();
                    }
                }
            };
        }
        this.fn.a(this.fv);
        this.fn.zZ();
        this.qg = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.ad.nativead.c.a.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (a.this.gc == null) {
                    return;
                }
                int px2dip = com.kwad.sdk.c.a.a.px2dip(a.this.mContext, a.this.gc.getWidth());
                int px2dip2 = com.kwad.sdk.c.a.a.px2dip(a.this.mContext, a.this.gc.getHeight());
                if (px2dip == a.this.qi && px2dip2 == a.this.qj) {
                    return;
                }
                com.kwad.sdk.core.d.c.d("NativeTKView", "监听器1 - 尺寸: " + px2dip + "x" + px2dip2 + " old: " + a.this.qi + "x" + a.this.qj);
                a.this.qi = px2dip;
                a.this.qj = px2dip2;
                if (a.this.qh != null) {
                    a.this.qh.u(px2dip, px2dip2);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fs() {
        int i = this.mAdInfo.status;
        return i == 2 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        try {
            az azVar = this.iG;
            if (azVar != null) {
                azVar.yy();
                this.iG.yz();
                this.iG = null;
            }
            c cVar = this.fn;
            if (cVar != null) {
                cVar.b(this.fv);
                this.fn.Aa();
            }
            i iVar = this.gb;
            if (iVar != null) {
                iVar.kQ();
            }
            ViewTreeObserver viewTreeObserver = this.qf;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.qf.removeOnGlobalLayoutListener(this.qg);
                }
                this.qf = null;
            }
            if (this.oN != null) {
                b.fo().a(this.oN);
            }
            if (this.oM != null) {
                b.fo().a(this.oM);
            }
            KSFrameLayout kSFrameLayout = this.gc;
            if (kSFrameLayout != null) {
                kSFrameLayout.removeAllViews();
                this.gc.setVisibility(8);
                this.gc = null;
            }
            this.ql = true;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
        KSFrameLayout kSFrameLayout = this.gc;
        if (kSFrameLayout == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = kSFrameLayout.getViewTreeObserver();
        this.qf = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this.qg);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        ViewTreeObserver viewTreeObserver = this.qf;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.qf.removeOnGlobalLayoutListener(this.qg);
            }
            this.qf = null;
        }
    }

    public final boolean fM() {
        return this.ql;
    }

    public final boolean fN() {
        return this.qm;
    }

    public final boolean fO() {
        return this.qn;
    }

    public final void setAdInteractionListener(d.a aVar) {
        this.qe = aVar;
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.qk = true;
        return true;
    }

    public final void a(@NonNull AdResultData adResultData, com.kwad.components.core.e.d.d dVar) {
        this.mAdResultData = adResultData;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        this.mAdTemplate = r;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(r);
        this.mApkDownloadHelper = dVar;
        fL();
        bL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.kwad.components.core.webview.tachikoma.f.d dVar, AdMatrixInfo.ShakeInfo shakeInfo) {
        if (shakeInfo == null) {
            return;
        }
        float f = shakeInfo.acceleration;
        if (f <= 0.0f) {
            return;
        }
        this.oN = new b.e() { // from class: com.kwad.components.ad.nativead.c.a.5
            @Override // com.kwad.components.ad.nativead.b.e
            public final boolean b(double d) {
                if (!cb.r(a.this.gc, (int) (e.JY() * 100.0f)) || a.this.fs() || !b.bY()) {
                    return false;
                }
                dVar.t(2, Double.toString(d));
                return true;
            }
        };
        b.fo().a(f, this.gc, this.oN);
        this.qm = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.kwad.components.core.webview.tachikoma.f.d dVar, AdMatrixInfo.RotateInfo rotateInfo) {
        if (rotateInfo == null) {
            return;
        }
        this.oM = new b.c() { // from class: com.kwad.components.ad.nativead.c.a.6
            @Override // com.kwad.components.ad.nativead.b.c
            public final boolean s(String str) {
                if (!cb.r(a.this.gc, (int) (e.JY() * 100.0f)) || a.this.fs() || !b.bY()) {
                    return false;
                }
                dVar.t(1, str);
                return true;
            }
        };
        b.fo().a(rotateInfo, this.mContext, this.oM);
        this.qn = true;
    }
}
