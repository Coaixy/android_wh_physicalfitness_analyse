package com.kwad.components.ad.interstitial.f;

import android.text.TextUtils;
import android.view.OrientationEventListener;
import android.view.View;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.core.widget.KsAutoCloseView;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private ComplianceTextView mk;
    private OrientationEventListener ml;
    private KsAutoCloseView mm;

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c cVar) {
        i(this.mk);
        if (as.isOrientationPortrait()) {
            com.kwad.sdk.c.a.a.c(this.mm, 0, com.kwad.sdk.c.a.a.a(getContext(), 25.0f), 0, 0);
        } else {
            com.kwad.sdk.c.a.a.c(this.mm, 0, 0, 0, 0);
        }
        if (c(cVar)) {
            this.mk.setVisibility(0);
            this.mk.setAdTemplate(cVar.mAdTemplate);
        }
    }

    private static boolean c(c cVar) {
        try {
            return !TextUtils.isEmpty(com.kwad.sdk.core.response.b.e.eM(cVar.mAdTemplate).downloadSafeInfo.appName);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
            return false;
        }
    }

    private void i(View view) {
        int a2 = com.kwad.sdk.c.a.a.a(getContext(), 4.0f);
        int a3 = com.kwad.sdk.c.a.a.a(getContext(), 4.0f);
        com.kwad.sdk.c.a.a.c(view, a3, a2, a3, 0);
    }

    @Override // com.kwad.components.ad.interstitial.f.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        c cVar = (c) Sr();
        b(cVar);
        a(cVar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mk = (ComplianceTextView) findViewById(R.id.ksad_compliance_view);
        this.mm = (KsAutoCloseView) findViewById(R.id.ksad_interstitial_auto_close);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        OrientationEventListener orientationEventListener = this.ml;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
    }

    private void a(final c cVar) {
        OrientationEventListener orientationEventListener = new OrientationEventListener(cVar.lc.getContext()) { // from class: com.kwad.components.ad.interstitial.f.a.1
            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                a.this.b(cVar);
            }
        };
        this.ml = orientationEventListener;
        if (orientationEventListener.canDetectOrientation()) {
            this.ml.enable();
        } else {
            this.ml.disable();
        }
    }
}
