package com.kwad.components.ad.l;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private KsAdWebView MV;
    private boolean MW;
    private boolean MX;
    protected AdBaseFrameLayout MY;
    private InterfaceC0658a MZ;
    private c.a Nd;
    private b Ne;

    @Nullable
    private com.kwad.sdk.core.webview.d.a.a fa;
    private FrameLayout fk;
    private AdBaseFrameLayout gA;
    private Activity mActivity;
    private AdTemplate mAdTemplate;
    private ImageView mBackIcon;
    private long mLastDown;
    private boolean MU = true;
    private Handler iS = new Handler(Looper.getMainLooper());
    private boolean Na = false;
    private boolean Nb = false;
    private boolean Nc = false;

    /* renamed from: com.kwad.components.ad.l.a$a, reason: collision with other inner class name */
    public interface InterfaceC0658a {
        void T(boolean z);
    }

    public interface b {
        void jN();
    }

    private static String K(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.a.aW(e.eM(adTemplate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cH() {
        return this.Nc ? !this.MU : (this.MU || this.Na || this.Nb) ? false : true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void gz() {
        this.fk.removeAllViews();
        this.fk.setVisibility(4);
        this.MY = (AdBaseFrameLayout) ((ViewGroup) com.kwad.sdk.c.a.a.a((ViewGroup) this.fk, R.layout.ksad_ad_landingpage_layout, true)).findViewById(R.id.ksad_web_card_frame);
        KsAdWebView ksAdWebView = (KsAdWebView) this.fk.findViewById(R.id.ksad_web_card_webView);
        this.MV = ksAdWebView;
        ksAdWebView.setBackgroundColor(-1);
        c.a b2 = this.MV.getClientConfig().bQ(false).bU(true).bT(false).bP(true).fm(this.mAdTemplate).a(ob()).b(jB());
        this.Nd = b2;
        this.MV.setClientConfig(b2);
        this.MV.setDownloadListener(new DownloadListener() { // from class: com.kwad.components.ad.l.a.1
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                a.a(a.this, true);
                if (a.this.MZ != null) {
                    a.this.MZ.T(a.this.cH());
                }
            }
        });
        ImageView imageView = (ImageView) this.MY.findViewById(R.id.ksad_end_close_btn);
        this.mBackIcon = imageView;
        imageView.setVisibility(8);
        this.mBackIcon.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.l.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (a.this.Ne != null) {
                    a.this.Ne.jN();
                }
            }
        });
    }

    private KsAdWebView.e jB() {
        return new KsAdWebView.e() { // from class: com.kwad.components.ad.l.a.3
            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageFinished() {
                if (a.this.MZ != null) {
                    a.this.MZ.T(a.this.cH());
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.e
            public final void onReceivedHttpError(int i, String str, String str2) {
                a.b(a.this, true);
                if (a.this.MZ != null) {
                    a.this.MZ.T(a.this.cH());
                }
            }
        };
    }

    private KsAdWebView.b ob() {
        return new KsAdWebView.b() { // from class: com.kwad.components.ad.l.a.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onFailed() {
                a.c(a.this, true);
                if (a.this.MZ != null) {
                    a.this.MZ.T(a.this.cH());
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.b
            public final void onSuccess() {
                a.c(a.this, true);
                if (a.this.MZ != null) {
                    a.this.MZ.T(a.this.cH());
                }
            }
        };
    }

    private boolean oc() {
        if (!cH()) {
            FrameLayout frameLayout = this.fk;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            return false;
        }
        FrameLayout frameLayout2 = this.fk;
        if (frameLayout2 == null) {
            return true;
        }
        frameLayout2.setVisibility(0);
        return true;
    }

    public final boolean aW() {
        boolean oc = oc();
        this.Nc = true;
        if (oc && this.mActivity != null) {
            if (this.MV.getClientConfig() != null) {
                this.MV.getClientConfig().bQ(true);
                this.MV.getClientConfig().bT(true);
            }
            this.MY.a(new View.OnTouchListener() { // from class: com.kwad.components.ad.l.a.5
                @Override // android.view.View.OnTouchListener
                @SuppressLint({"ClickableViewAccessibility"})
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getX() > a.this.mBackIcon.getX() && motionEvent.getX() - a.this.mBackIcon.getX() < a.this.mBackIcon.getWidth() && motionEvent.getY() > a.this.mBackIcon.getY() && motionEvent.getY() - a.this.mBackIcon.getY() < a.this.mBackIcon.getHeight()) {
                        com.kwad.sdk.core.d.c.d("LandingPageWebCard", "onClick backIcon");
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        a.this.mLastDown = SystemClock.elapsedRealtime();
                    } else if (motionEvent.getAction() == 1) {
                        long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.mLastDown;
                        if (a.this.mLastDown > 0 && elapsedRealtime > 30 && elapsedRealtime < 500) {
                            com.kwad.sdk.core.adlog.c.a(a.this.mAdTemplate, 155, a.this.gA.getTouchCoords());
                            if (!a.this.MW) {
                                a.d(a.this, true);
                                if (a.this.fa != null) {
                                    com.kwad.sdk.core.webview.d.b.a aVar = new com.kwad.sdk.core.webview.d.b.a();
                                    aVar.aqv = 3;
                                    a.this.fa.a(aVar);
                                }
                            }
                        }
                        a.this.mLastDown = 0L;
                    }
                    return false;
                }
            });
            long aq = com.kwad.sdk.core.response.b.a.aq(e.eM(this.mAdTemplate));
            if (aq == 0 || !this.MX) {
                this.mBackIcon.setVisibility(0);
            } else {
                this.iS.postDelayed(new Runnable() { // from class: com.kwad.components.ad.l.a.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (a.this.mActivity == null || a.this.mActivity.isFinishing()) {
                            return;
                        }
                        a.this.mBackIcon.setVisibility(0);
                        a.this.mBackIcon.setAlpha(0.0f);
                        a.this.mBackIcon.animate().alpha(1.0f).setDuration(500L).start();
                    }
                }, aq);
            }
            KsAdWebView ksAdWebView = this.MV;
            if (ksAdWebView != null) {
                ksAdWebView.onActivityCreate();
            }
        }
        return oc;
    }

    public final a ai(boolean z) {
        this.MX = true;
        return this;
    }

    public final void bd() {
        this.fk.setVisibility(4);
        String K = K(this.mAdTemplate);
        if (TextUtils.isEmpty(K)) {
            return;
        }
        this.MV.loadUrl(K);
    }

    public final void setActivity(Activity activity) {
        this.mActivity = activity;
    }

    public static /* synthetic */ boolean b(a aVar, boolean z) {
        aVar.MU = true;
        return true;
    }

    public static /* synthetic */ boolean c(a aVar, boolean z) {
        aVar.Na = true;
        return true;
    }

    public static /* synthetic */ boolean d(a aVar, boolean z) {
        aVar.MW = true;
        return true;
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.Nb = true;
        return true;
    }

    public final void a(InterfaceC0658a interfaceC0658a) {
        this.MZ = interfaceC0658a;
    }

    public final void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate) {
        this.fk = frameLayout;
        this.gA = adBaseFrameLayout;
        this.mAdTemplate = adTemplate;
        gz();
        this.MU = false;
    }

    public final void a(b bVar) {
        this.Ne = bVar;
    }

    public final void a(com.kwad.sdk.core.webview.d.a.a aVar) {
        this.fa = aVar;
    }
}
