package com.kwad.components.core.proxy;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements a {
    private final WeakReference<Activity> aih;
    private com.kwad.components.core.proxy.launchdialog.d aii;
    private com.kwad.components.core.proxy.launchdialog.d aij;

    public c(Activity activity) {
        this.aih = new WeakReference<>(activity);
    }

    public final void a(Lifecycle.Event event) {
        this.aii = this.aij;
        this.aij = new com.kwad.components.core.proxy.launchdialog.d(event);
    }

    public final boolean d(Activity activity) {
        WeakReference<Activity> weakReference;
        if (activity == null || (weakReference = this.aih) == null || weakReference.get() == null) {
            return false;
        }
        return this.aih.get().equals(activity);
    }

    @Override // com.kwad.components.core.proxy.a
    public final String getPageName() {
        WeakReference<Activity> weakReference = this.aih;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.aih.get().toString();
    }

    @Override // com.kwad.components.core.proxy.a
    public final com.kwad.components.core.proxy.launchdialog.d vA() {
        return this.aij;
    }

    @Override // com.kwad.components.core.proxy.a
    public final com.kwad.components.core.proxy.launchdialog.d vz() {
        return this.aii;
    }
}
