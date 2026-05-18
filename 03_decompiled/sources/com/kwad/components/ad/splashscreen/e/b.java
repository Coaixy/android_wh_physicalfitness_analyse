package com.kwad.components.ad.splashscreen.e;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.splashscreen.e;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.kwad.sdk.widget.d {
    private a Hv;
    private ViewStub Kl;
    private ViewGroup Km;
    private View Kn;
    private TextView Ko;
    private boolean Kp;

    @Nullable
    private e Kq;
    private h Kr;

    @Nullable
    private AdInfo mAdInfo;

    @Nullable
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    @NonNull
    private ViewGroup mRootContainer;

    public b(@NonNull ViewGroup viewGroup, ViewStub viewStub, boolean z, com.kwad.components.core.e.d.d dVar) {
        this.mRootContainer = viewGroup;
        this.Kl = viewStub;
        this.mApkDownloadHelper = dVar;
        this.Kp = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ad(String str) {
        TextView textView = this.Ko;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    private void i(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        this.Kn = viewGroup.findViewById(R.id.ksad_splash_actionbar_native);
        this.Ko = (TextView) viewGroup.findViewById(R.id.ksad_splash_actionbar_text);
        this.Kr = new h(this.Kn.getContext(), this.Kn, this);
        a(com.kwad.components.ad.splashscreen.d.a(this.mAdTemplate, this.mAdInfo, this.mApkDownloadHelper, 4));
    }

    private void j(boolean z, boolean z2) {
        e eVar = this.Kq;
        if (eVar != null) {
            eVar.i(z, z2);
        }
    }

    public final void av(AdTemplate adTemplate) {
        a aVar;
        this.mAdTemplate = adTemplate;
        a aVar2 = this.Hv;
        if (aVar2 == null) {
            this.Hv = new a(this.mRootContainer.getContext(), this.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.e.b.1
                {
                    super(r3);
                }

                @Override // com.kwad.components.ad.splashscreen.e.a
                public final void j(int i, String str) {
                    b.this.ad(str);
                }
            };
        } else {
            aVar2.setAdTemplate(adTemplate);
        }
        if (adTemplate != null) {
            this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        }
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar == null || (aVar = this.Hv) == null) {
            return;
        }
        dVar.b(aVar);
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (this.Kp) {
            j(false, view.equals(this.Kn));
        }
    }

    public final void mR() {
        com.kwad.sdk.core.d.c.d("SplashActionBarNativeHelper", "rollBackToNative mRootViewStub: " + this.Kl);
        if (this.Km == null) {
            ViewStub viewStub = this.Kl;
            if (viewStub == null || viewStub.getParent() == null) {
                this.Km = (ViewGroup) this.mRootContainer.findViewById(R.id.ksad_splash_actionbar_native_root);
            } else {
                this.Km = (ViewGroup) this.Kl.inflate();
            }
            i(this.Km);
        }
        ViewGroup viewGroup = this.Km;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    public final void onUnbind() {
        a aVar;
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar == null || (aVar = this.Hv) == null) {
            return;
        }
        dVar.c(aVar);
    }

    public final void a(@Nullable e eVar) {
        this.Kq = eVar;
    }

    private void a(com.kwad.components.ad.splashscreen.d dVar) {
        if (dVar == null) {
            return;
        }
        ad(dVar.lR());
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        j(true, view.equals(this.Kn));
    }
}
