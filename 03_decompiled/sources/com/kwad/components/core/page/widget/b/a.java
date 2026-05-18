package com.kwad.components.core.page.widget.b;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.constant.ba;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.f;
import com.kwad.components.core.proxy.j;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends j {
    private ExternalExitListener acY;
    private String ahA;
    private KSFrameLayout ahB;
    private View ahz;

    public static a bc(String str) {
        a aVar = new a();
        aVar.ahA = str;
        Bundle bundle = new Bundle();
        bundle.putString(ba.Z, str);
        aVar.setArguments(bundle);
        return aVar;
    }

    @Override // com.kwad.components.core.proxy.j
    public final View a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        if (this.ahB == null) {
            this.ahB = (KSFrameLayout) layoutInflater.inflate(R.layout.ksad_yoda_web_container, viewGroup, false);
        }
        this.ahA = getArguments().getString(ba.Z);
        if (getContext() != null) {
            AdWebViewActivityProxy.a tZ = new AdWebViewActivityProxy.a.C0726a().aW("").aX(this.ahA).tZ();
            f fVar = new f(getContext());
            fVar.c(getContext(), tZ);
            fVar.setExternalExitListener(this.acY);
            fVar.b(getActivity());
            this.ahz = fVar;
            this.ahB.addView(fVar);
        }
        return this.ahB;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onDestroyView() {
        try {
            super.onDestroyView();
        } catch (Throwable th) {
            c.e("KwaiYodaWebViewFragment", "destroy view failed:" + th);
        }
        KSFrameLayout kSFrameLayout = this.ahB;
        if (kSFrameLayout != null && (kSFrameLayout.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.ahB.getParent()).removeView(this.ahB);
            this.ahB = null;
        }
        this.acY = null;
    }

    public final void setExternalExitListener(ExternalExitListener externalExitListener) {
        this.acY = externalExitListener;
    }
}
