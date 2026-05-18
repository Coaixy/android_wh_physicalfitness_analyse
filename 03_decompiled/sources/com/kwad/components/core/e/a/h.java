package com.kwad.components.core.e.a;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h implements d {
    private static WeakReference<Window> PB;
    private final com.kwad.sdk.core.c.c<Activity> AR = new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.core.e.a.h.1
        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        /* renamed from: onActivityDestroyed */
        public final void b(Activity activity) {
            super.b(activity);
            com.kwad.sdk.core.c.b.LQ();
            com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            if (activity.equals((Activity) h.this.PA.get())) {
                h.this.gg();
            }
        }
    };
    private WeakReference<Activity> PA;
    private g Py;
    private b Pz;
    private ViewGroup rp;
    private boolean rq;

    /* JADX INFO: Access modifiers changed from: private */
    public void gg() {
        g gVar;
        if (this.rq) {
            return;
        }
        this.rq = true;
        this.Pz.gf();
        ViewGroup viewGroup = this.rp;
        if (viewGroup != null && (gVar = this.Py) != null) {
            viewGroup.removeView(gVar);
        }
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this.AR);
    }

    public static void pn() {
        WeakReference<Window> weakReference = PB;
        if (weakReference != null) {
            weakReference.clear();
        }
        PB = null;
    }

    @Override // com.kwad.components.core.e.a.d
    public final void pf() {
        gg();
    }

    public static void a(Window window) {
        PB = new WeakReference<>(window);
    }

    public final boolean b(AdTemplate adTemplate, b bVar) {
        try {
            this.Pz = bVar;
            com.kwad.sdk.core.c.b.LQ();
            Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
            if (currentActivity != null && !currentActivity.isFinishing()) {
                WeakReference<Window> weakReference = PB;
                View findViewById = (weakReference != null ? weakReference.get() : currentActivity.getWindow()).getDecorView().findViewById(R.id.content);
                if (!(findViewById instanceof ViewGroup)) {
                    return false;
                }
                this.PA = new WeakReference<>(currentActivity);
                this.Py = new g(m.wrapContextIfNeed(currentActivity), adTemplate, this);
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.a(this.AR);
                this.rp = (ViewGroup) findViewById;
                this.rp.addView(this.Py, new ViewGroup.LayoutParams(-1, -1));
                bVar.pe();
                return true;
            }
            com.kwad.sdk.core.d.c.d("InstalledActivateViewHelper", "showInWindow fail activity:" + currentActivity);
            return false;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.d("InstalledActivateViewHelper", "showInWindow fail error:" + th);
            com.kwad.sdk.core.d.c.printStackTrace(th);
            return false;
        }
    }
}
