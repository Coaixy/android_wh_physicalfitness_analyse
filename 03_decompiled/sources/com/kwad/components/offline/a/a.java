package com.kwad.components.offline.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.adInnerEc.IAdInnerEcOfflineCompo;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcExternalModule;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements com.kwad.components.core.offline.a.a.a {
    private final IAdInnerEcOfflineCompo awc;

    public a(@NonNull IAdInnerEcOfflineCompo iAdInnerEcOfflineCompo) {
        this.awc = iAdInnerEcOfflineCompo;
    }

    @Override // com.kwad.sdk.components.b
    public final Class getComponentsType() {
        return a.class;
    }

    @Override // com.kwad.sdk.components.b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.b
    public final int priority() {
        return this.awc.priority();
    }

    @Override // com.kwad.components.core.offline.a.a.a
    public final boolean tq() {
        return this.awc.getState() == IAdInnerEcOfflineCompo.AdInnerEcState.READY;
    }

    @Override // com.kwad.components.core.offline.a.a.a
    public final IAdInnerEcExternalModule tr() {
        if (!tq()) {
            return null;
        }
        try {
            return this.awc.getAdInnerEcExternalModule();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return null;
        }
    }
}
