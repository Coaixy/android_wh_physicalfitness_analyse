package com.kwad.components.core.proxy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements Application.ActivityLifecycleCallbacks {
    private k aif;
    private Set<c> aig = new HashSet();

    public b(k kVar) {
        this.aif = kVar;
    }

    private c c(Activity activity) {
        for (c cVar : this.aig) {
            if (cVar.d(activity)) {
                return cVar;
            }
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        c c = c(activity);
        if (c != null) {
            c.a(Lifecycle.Event.ON_CREATE);
            k kVar = this.aif;
            if (kVar != null) {
                kVar.a(c);
            }
        }
        com.kwad.sdk.core.d.c.d("ActivityLifecycleAdapter", "onActivityCreated : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
        c c = c(activity);
        if (c != null) {
            k kVar = this.aif;
            if (kVar != null) {
                kVar.f(c);
            }
            this.aig.remove(c);
        }
        com.kwad.sdk.core.d.c.d("ActivityLifecycleAdapter", "onActivityDestroyed : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
        c c = c(activity);
        if (c != null) {
            c.a(Lifecycle.Event.ON_PAUSE);
            k kVar = this.aif;
            if (kVar != null) {
                kVar.d(c);
            }
        }
        com.kwad.sdk.core.d.c.d("ActivityLifecycleAdapter", "onActivityPaused : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        this.aig.add(new c(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        c c = c(activity);
        if (c != null) {
            c.a(Lifecycle.Event.ON_RESUME);
            k kVar = this.aif;
            if (kVar != null) {
                kVar.c(c);
            }
        }
        com.kwad.sdk.core.d.c.d("ActivityLifecycleAdapter", "onActivityResumed : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
        c c = c(activity);
        if (c != null) {
            c.a(Lifecycle.Event.ON_START);
            k kVar = this.aif;
            if (kVar != null) {
                kVar.b(c);
            }
        }
        com.kwad.sdk.core.d.c.d("ActivityLifecycleAdapter", "onActivityStarted : " + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
        c c = c(activity);
        if (c != null) {
            c.a(Lifecycle.Event.ON_STOP);
            k kVar = this.aif;
            if (kVar != null) {
                kVar.e(c);
            }
        }
        com.kwad.sdk.core.d.c.d("ActivityLifecycleAdapter", "onActivityStopped : " + activity);
    }
}
