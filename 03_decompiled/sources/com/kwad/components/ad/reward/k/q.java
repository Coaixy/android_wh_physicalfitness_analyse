package com.kwad.components.ad.reward.k;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.webview.jshandler.z;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q extends z {
    private WeakReference<com.kwad.components.ad.reward.g> BG;
    private long zw;

    public q(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.components.ad.reward.g gVar, long j, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        super(bVar, dVar, aVar, onDismissListener);
        this.zw = j;
        if (gVar != null) {
            this.BG = new WeakReference<>(gVar);
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.z
    public final a.C0705a a(a.C0705a c0705a, com.kwad.sdk.core.webview.d.b.a aVar, AdTemplate adTemplate) {
        long j;
        WeakReference<com.kwad.components.ad.reward.g> weakReference = this.BG;
        if (weakReference == null || weakReference.get() == null) {
            j = this.zw;
            if (j <= 0) {
                j = 0;
            }
        } else {
            j = this.BG.get().sc.getPlayDuration();
        }
        return super.a(c0705a, aVar, adTemplate).B(j);
    }

    @Override // com.kwad.components.core.webview.jshandler.z
    public final void kI() {
        super.kI();
        if (this.ape != null) {
            com.kwad.components.ad.reward.c.a.ic().c(this.ape.getAdTemplate(), com.kwad.components.ad.reward.c.b.STATUS_NONE);
        }
    }
}
