package com.kwad.components.ad.splashscreen.presenter;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsRotateView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m extends i implements View.OnClickListener, com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.g.a {
    private TextView HE;
    private com.kwad.components.ad.splashscreen.d HJ;
    private View HY;
    private KsRotateView HZ;
    private TextView Ia;
    private com.kwad.sdk.core.g.c hg;
    private long mStartTime;

    @Nullable
    private Context mM() {
        Context context;
        View view;
        try {
            context = getContext();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
            context = null;
        }
        return (context != null || (view = this.HY) == null) ? context : view.getContext();
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void am(int i) {
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        View rootView = getRootView();
        if (rootView == null) {
            return;
        }
        rootView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.m.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.ad.splashscreen.h hVar = m.this.Hc;
                if (hVar != null) {
                    hVar.GE = SystemClock.elapsedRealtime() - m.this.mStartTime;
                }
            }
        });
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.a(this);
        }
    }

    @Override // com.kwad.sdk.core.g.a
    public final void ce() {
        com.kwad.sdk.core.adlog.c.cs(this.Hc.mAdTemplate);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void fT() {
        KsRotateView ksRotateView = this.HZ;
        if (ksRotateView == null) {
            return;
        }
        ksRotateView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.m.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                m.this.HZ.fT();
            }
        });
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void i(int i, String str) {
        TextView textView = this.HE;
        if (textView != null) {
            if (i == 2) {
                textView.setText(str);
                return;
            }
            textView.setText("或点击" + str);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void initView() {
        this.mStartTime = SystemClock.elapsedRealtime();
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_rotate_layout);
        if (viewStub != null) {
            this.HY = viewStub.inflate();
        } else {
            this.HY = findViewById(R.id.ksad_rotate_root);
        }
        this.Ia = (TextView) findViewById(R.id.ksad_rotate_text);
        this.HE = (TextView) findViewById(R.id.ksad_rotate_action);
        KsRotateView ksRotateView = (KsRotateView) findViewById(R.id.ksad_rotate_view);
        this.HZ = ksRotateView;
        ksRotateView.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void lX() {
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.cb(mM());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mE() {
        AdTemplate adTemplate = this.Hc.mAdTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.HJ = com.kwad.components.ad.splashscreen.d.a(adTemplate, eM, this.Hc.mApkDownloadHelper, 1);
        TextView textView = this.Ia;
        if (textView != null) {
            textView.setText(com.kwad.sdk.core.response.b.b.dM(eM));
        }
        TextView textView2 = this.HE;
        if (textView2 != null) {
            textView2.setText("或点击" + this.HJ.lR());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mF() {
        View view = this.HY;
        if (view == null || this.Hc == null) {
            return;
        }
        view.setVisibility(0);
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, 184, (JSONObject) null);
        com.kwad.components.core.webview.tachikoma.e.a.zz().cb(184);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mG() {
        AdMatrixInfo.RotateInfo dG = com.kwad.sdk.core.response.b.b.dG(this.Hc.mAdTemplate);
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.b(dG);
            return;
        }
        com.kwad.sdk.core.g.c cVar2 = new com.kwad.sdk.core.g.c(dG);
        this.hg = cVar2;
        cVar2.a(this);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mH() {
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.ca(mM());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i
    public final void mI() {
        com.kwad.sdk.core.g.c cVar = this.hg;
        if (cVar != null) {
            cVar.cb(mM());
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.Hc.c(1, mM(), 162, 1);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.i, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("SplashRotatePresenter", "onUnbind");
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.b(this);
        }
    }

    @Override // com.kwad.sdk.core.g.a
    public final void r(final String str) {
        boolean Ad = this.Hc.Gp.Ad();
        boolean ps = com.kwad.components.core.e.c.b.ps();
        if (!Ad || ps) {
            return;
        }
        this.HZ.nN();
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            hVar.a(1, mM(), 161, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.m.3
                @Override // com.kwad.components.ad.splashscreen.h.a
                public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                    bVar.ed(str);
                }
            });
        }
        mK();
        mI();
    }
}
