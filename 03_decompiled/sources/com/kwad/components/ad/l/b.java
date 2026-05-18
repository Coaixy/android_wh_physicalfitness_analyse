package com.kwad.components.ad.l;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.webview.b;
import com.kwad.components.core.webview.c;
import com.kwad.components.core.webview.jshandler.ac;
import com.kwad.components.core.webview.jshandler.ak;
import com.kwad.components.core.webview.jshandler.ao;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.jshandler.bf;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.wrapper.m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    private bf CL;
    protected View Ni;
    private String Nk;
    private a Nl;

    @Nullable
    private InterfaceC0660b Nm;
    protected KsAdWebView eU;
    protected com.kwad.sdk.core.webview.b eX;
    protected az eZ;

    @Nullable
    private com.kwad.sdk.core.webview.d.a.a fa;
    private FrameLayout fk;
    private AdBaseFrameLayout gA;
    private com.kwad.components.core.webview.b iX;
    protected AdTemplate mAdTemplate;

    @Nullable
    private JSONObject mReportExtData;
    private List<AdTemplate> Ng = new ArrayList();

    @NonNull
    private List<d> Nh = new ArrayList();
    private int eY = -1;
    protected boolean Nj = false;
    private c iY = new c() { // from class: com.kwad.components.ad.l.b.1
        @Override // com.kwad.components.core.webview.c
        public final void a(com.kwad.components.core.webview.a aVar, com.kwad.sdk.core.webview.b bVar) {
            b bVar2 = b.this;
            bVar2.eX = bVar;
            bVar2.b(bVar);
            b.this.a(aVar);
        }

        @Override // com.kwad.components.core.webview.c
        public final void onPageFinished() {
            b bVar = b.this;
            bVar.Nj = true;
            bVar.gE();
        }

        @Override // com.kwad.components.core.webview.c
        public final void onReceivedHttpError(int i, String str, String str2) {
            b.this.Nj = false;
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(WebCloseStatus webCloseStatus) {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.l.b.1.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (b.this.Nl != null) {
                        b.this.Nl.jS();
                    }
                }
            });
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(as.a aVar) {
            b.this.eY = aVar.status;
            com.kwad.sdk.core.d.c.i("PlayEndWebCard", b.this.getName() + "updatePageStatus mPageState: " + aVar + "，targetUrl: " + b.this.Nk);
            if (!aVar.isSuccess() || b.this.Nm == null) {
                return;
            }
            b.this.Nm.jb();
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(az azVar) {
            b.this.eZ = azVar;
        }

        @Override // com.kwad.components.core.webview.c
        public final void a(com.kwad.sdk.core.webview.d.b.a aVar) {
            if (b.this.fa != null) {
                b.this.fa.a(aVar);
            }
        }
    };
    private ak.b fc = new ak.b() { // from class: com.kwad.components.ad.l.b.2
        @Override // com.kwad.components.core.webview.jshandler.ak.b
        public final void a(ak.a aVar) {
            b.this.od();
        }
    };

    public interface a {
        void jS();
    }

    /* renamed from: com.kwad.components.ad.l.b$b, reason: collision with other inner class name */
    public interface InterfaceC0660b {
        void jb();
    }

    public b() {
    }

    private void bm() {
        int i = this.eY;
        com.kwad.sdk.core.d.c.w("PlayEndWebCard", "show webCard fail, reason: " + (i == -1 ? "timeout" : i != 1 ? "h5error" : "others"));
    }

    private static int getLayoutId() {
        return R.layout.ksad_ad_web_card_layout;
    }

    public String K(AdTemplate adTemplate) {
        String str = this.Nk;
        return str == null ? com.kwad.sdk.core.response.b.b.de(this.mAdTemplate) : str;
    }

    public final boolean aW() {
        if (!cH()) {
            FrameLayout frameLayout = this.fk;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
            bm();
            return false;
        }
        az azVar = this.eZ;
        if (azVar != null) {
            azVar.yw();
        }
        FrameLayout frameLayout2 = this.fk;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (this.eZ == null || !gA()) {
            return true;
        }
        this.eZ.yx();
        return true;
    }

    public final void aj(boolean z) {
        this.CL.aj(true);
    }

    public boolean cH() {
        return this.eY == 1;
    }

    public boolean gA() {
        return true;
    }

    public void gC() {
    }

    public void gD() {
    }

    public void gE() {
    }

    public final long getLoadTime() {
        KsAdWebView ksAdWebView = this.eU;
        if (ksAdWebView != null) {
            return ksAdWebView.getLoadTime();
        }
        return -1L;
    }

    public String getName() {
        return "PlayEndWebCard";
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void gz() {
        this.fk.removeAllViews();
        this.fk.setVisibility(4);
        this.Ni = m.inflate(this.fk.getContext(), getLayoutId(), this.fk);
        KsAdWebView ksAdWebView = (KsAdWebView) this.fk.findViewById(R.id.ksad_web_card_webView);
        this.eU = ksAdWebView;
        if (ksAdWebView != null) {
            boolean z = false;
            ksAdWebView.setBackgroundColor(0);
            this.eU.getBackground().setAlpha(0);
            this.iX = new com.kwad.components.core.webview.b();
            b.a f = new b.a().be(this.mAdTemplate).bs(K(this.mAdTemplate)).f(this.eU).f(this.mReportExtData).m(this.gA).f(this.Nh.get(0));
            if (this.Nh.size() > 1 && this.Ng.size() > 1) {
                z = true;
            }
            this.iX.a(f.bj(z).a(this.iY));
            this.eU.loadUrl(K(this.mAdTemplate));
            gC();
        }
    }

    public final void nP() {
        com.kwad.components.core.webview.b bVar = this.iX;
        if (bVar != null) {
            bVar.kQ();
        }
    }

    public final void od() {
        if (cb.a(this.eU, 50, false)) {
            az azVar = this.eZ;
            if (azVar != null) {
                azVar.yy();
            }
            this.fk.setVisibility(4);
            az azVar2 = this.eZ;
            if (azVar2 != null) {
                azVar2.yz();
            }
        }
    }

    public final void release() {
        this.Nm = null;
    }

    public void b(com.kwad.sdk.core.webview.b bVar) {
        bVar.setAdTemplate(this.mAdTemplate);
    }

    public final void a(com.kwad.sdk.core.webview.d.a.a aVar) {
        this.fa = aVar;
    }

    public final void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, @Nullable d dVar) {
        a(frameLayout, adBaseFrameLayout, adTemplate, dVar, 0);
    }

    @Deprecated
    public void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, d dVar, int i) {
        this.Nh.add(dVar);
        this.gA = adBaseFrameLayout;
        this.fk = frameLayout;
        this.mAdTemplate = adTemplate;
        gz();
    }

    public b(@Nullable JSONObject jSONObject, @Nullable String str) {
        this.mReportExtData = jSONObject;
        this.Nk = str;
    }

    public final void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, List<AdTemplate> list, List<d> list2) {
        this.Nh = list2;
        this.gA = adBaseFrameLayout;
        this.fk = frameLayout;
        if (list != null && list.size() > 0) {
            this.Ng = list;
            this.mAdTemplate = list.get(0);
        }
        gz();
    }

    public final void a(@Nullable InterfaceC0660b interfaceC0660b) {
        this.Nm = interfaceC0660b;
        this.fk.setVisibility(4);
        this.eY = -1;
        String K = K(this.mAdTemplate);
        com.kwad.sdk.core.d.c.d("PlayEndWebCard", "startPreloadWebView url : " + K);
        if (TextUtils.isEmpty(K) || this.eU == null) {
            return;
        }
        gD();
        this.eU.loadUrl(K);
    }

    public final void a(a aVar) {
        this.Nl = aVar;
    }

    public void a(com.kwad.components.core.webview.a aVar) {
        if (this.Nh.size() > 1 && this.Ng.size() > 1) {
            aVar.a(new ac(this.eX, this.Nh.get(0), this.fa, (byte) 0));
            aVar.a(new z(this.eX, this.Nh, this.fa));
            aVar.a(new ao(this.Ng, this.Nh));
        }
        bf bfVar = new bf();
        this.CL = bfVar;
        aVar.a(bfVar);
        aVar.a(new ak(this.fc));
    }
}
