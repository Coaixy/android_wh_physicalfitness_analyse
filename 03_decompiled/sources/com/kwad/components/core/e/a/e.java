package com.kwad.components.core.e.a;

import android.app.Activity;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private final List<b> Pm;
    private final Stack<AdTemplate> Pn;
    private final AtomicBoolean Po;
    private final Set<String> Pp;
    private final String TAG;
    private final AtomicBoolean ru;

    public static class a {
        private static final e Pt = new e(0);
    }

    public /* synthetic */ e(byte b) {
        this();
    }

    private void aB(final AdTemplate adTemplate) {
        if (!this.Po.get() && !this.ru.get()) {
            com.kwad.sdk.core.d.c.d("InstalledActivateManager", "showInstalledActivate");
            this.Po.set(true);
            by.runOnUiThreadDelay(new bi() { // from class: com.kwad.components.core.e.a.e.1
                /* JADX INFO: Access modifiers changed from: private */
                public void pi() {
                    com.kwad.sdk.core.c.b.LQ();
                    if (!com.kwad.sdk.core.c.b.isEnable()) {
                        e.this.Po.set(false);
                        return;
                    }
                    com.kwad.sdk.core.c.b.LQ();
                    if (com.kwad.sdk.core.c.b.getCurrentActivity() != null) {
                        com.kwad.sdk.core.c.b.LQ();
                        if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
                            pj();
                            return;
                        }
                    }
                    com.kwad.sdk.core.c.b.LQ();
                    com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.core.e.a.e.1.2
                        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
                        /* renamed from: onActivityResumed */
                        public final void d(Activity activity) {
                            super.d(activity);
                            com.kwad.sdk.core.c.b.LQ();
                            com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
                            com.kwad.sdk.core.d.c.d("InstalledActivateManager", "startShow onBackToForeground");
                            pj();
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void pj() {
                    com.kwad.sdk.core.d.c.d("InstalledActivateManager", "startShow");
                    e.this.aC(adTemplate);
                    e.this.Po.set(false);
                    e.this.Pp.remove(com.kwad.sdk.core.response.b.a.aC(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
                }

                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    final com.kwad.components.ad.b.a.a aVar = (com.kwad.components.ad.b.a.a) com.kwad.sdk.components.d.f(com.kwad.components.ad.b.a.a.class);
                    if (aVar == null || !aVar.V()) {
                        pi();
                    } else {
                        aVar.a(new com.kwad.components.ad.b.a.c() { // from class: com.kwad.components.core.e.a.e.1.1
                            @Override // com.kwad.components.ad.b.a.c, com.kwad.components.ad.b.a.b
                            public final void X() {
                                aVar.b(this);
                                pi();
                                com.kwad.sdk.core.d.c.d("InstalledActivateManager", "startShow onPushAdClose");
                            }
                        });
                    }
                }
            }, com.kwad.sdk.core.response.b.b.dZ(adTemplate));
        } else {
            com.kwad.sdk.core.d.c.d("InstalledActivateManager", "mLoadDisable: " + this.ru.get() + ", mLoadDisable: " + this.Po.get());
            this.Pn.add(adTemplate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aC(AdTemplate adTemplate) {
        if (a(adTemplate, new b() { // from class: com.kwad.components.core.e.a.e.2
            @Override // com.kwad.components.core.e.a.b
            public final void gf() {
                com.kwad.sdk.core.d.c.d("InstalledActivateManager", "onViewClose");
                e.this.eN();
                e.this.ph();
            }

            @Override // com.kwad.components.core.e.a.b
            public final void pe() {
                com.kwad.sdk.core.d.c.d("InstalledActivateManager", "onViewShow");
                e.this.fc();
            }
        })) {
            return;
        }
        ph();
    }

    public static e pg() {
        return a.Pt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ph() {
        if (this.Pn.isEmpty()) {
            return;
        }
        aB(this.Pn.pop());
    }

    public final synchronized void aA(AdTemplate adTemplate) {
        String aC = com.kwad.sdk.core.response.b.a.aC(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        if (com.kwad.sdk.core.response.b.b.dY(adTemplate) && !this.Pp.contains(aC)) {
            this.Pp.add(aC);
            aB(adTemplate);
        }
    }

    public final void eN() {
        this.ru.set(false);
        Iterator<b> it = this.Pm.iterator();
        while (it.hasNext()) {
            it.next().gf();
        }
    }

    public final void fc() {
        this.ru.set(true);
        Iterator<b> it = this.Pm.iterator();
        while (it.hasNext()) {
            it.next().pe();
        }
    }

    public final boolean isShowing() {
        return this.ru.get();
    }

    private e() {
        this.TAG = "InstalledActivateManager";
        this.Pm = new CopyOnWriteArrayList();
        this.Pn = new Stack<>();
        this.ru = new AtomicBoolean();
        this.Po = new AtomicBoolean();
        this.Pp = new HashSet();
    }

    public final void b(b bVar) {
        this.Pm.remove(bVar);
    }

    public final void a(b bVar) {
        this.Pm.add(bVar);
    }

    private static boolean a(AdTemplate adTemplate, b bVar) {
        com.kwad.sdk.core.d.c.d("InstalledActivateManager", "showToActivityWindow");
        return new h().b(adTemplate, bVar);
    }
}
