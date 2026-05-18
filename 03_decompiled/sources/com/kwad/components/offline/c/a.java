package com.kwad.components.offline.c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.adWaynePlayer.IAdWaynePlayerOfflineCompo;
import com.kwad.components.offline.api.core.adWaynePlayer.IAdWaynePlayerPlayModule;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a implements com.kwad.components.core.offline.a.b.a {
    private final IAdWaynePlayerOfflineCompo awQ;

    public a(@NonNull IAdWaynePlayerOfflineCompo iAdWaynePlayerOfflineCompo) {
        this.awQ = iAdWaynePlayerOfflineCompo;
    }

    @Override // com.kwad.components.core.offline.a.b.a
    public final IAdWaynePlayerPlayModule getAdWaynePlayerPlayModule(String str, boolean z) {
        if (!ts()) {
            return null;
        }
        try {
            return this.awQ.getAdWaynePlayerPlayModule(str, z);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return null;
        }
    }

    @Override // com.kwad.sdk.components.b
    public final Class<a> getComponentsType() {
        return a.class;
    }

    @Override // com.kwad.sdk.components.b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.b
    public final int priority() {
        return this.awQ.priority();
    }

    @Override // com.kwad.components.core.offline.a.b.a
    public final boolean ts() {
        return this.awQ.getState() == IAdWaynePlayerOfflineCompo.AdWaynePlayerState.READY;
    }
}
