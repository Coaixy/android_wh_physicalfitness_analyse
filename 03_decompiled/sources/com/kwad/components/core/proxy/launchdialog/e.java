package com.kwad.components.core.proxy.launchdialog;

import android.app.Application;
import android.content.Context;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static e aiE = new e();
    private List<b> aiF = new CopyOnWriteArrayList();
    private a aiG;
    private com.kwad.components.core.proxy.b aiH;

    public e() {
        a aVar = new a();
        this.aiG = aVar;
        this.aiH = new com.kwad.components.core.proxy.b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aX(AdTemplate adTemplate) {
        com.kwad.sdk.core.adlog.c.e(adTemplate, null, new com.kwad.sdk.core.adlog.c.b().dU(230).eb(25));
        long eW = com.kwad.sdk.core.response.b.e.eW(adTemplate);
        Iterator<b> it = this.aiF.iterator();
        while (it.hasNext()) {
            it.next().b(eW, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aY(AdTemplate adTemplate) {
        com.kwad.sdk.core.adlog.c.e(adTemplate, null, new com.kwad.sdk.core.adlog.c.b().dU(231).eb(25));
        long eW = com.kwad.sdk.core.response.b.e.eW(adTemplate);
        Iterator<b> it = this.aiF.iterator();
        while (it.hasNext()) {
            it.next().b(eW, 3);
        }
    }

    public static e vI() {
        return aiE;
    }

    public final void aW(final AdTemplate adTemplate) {
        n(this.aiG.vC());
        vI().a(DetectEventType.USER_CANCEL, new f() { // from class: com.kwad.components.core.proxy.launchdialog.e.1
            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void j(com.kwad.components.core.proxy.a aVar) {
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onContinue");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void k(com.kwad.components.core.proxy.a aVar) {
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onComplete");
                e.this.aY(adTemplate);
                e.this.n(aVar);
            }

            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void l(com.kwad.components.core.proxy.a aVar) {
                e.this.n(aVar);
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onTimeout");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void m(com.kwad.components.core.proxy.a aVar) {
                e.this.n(aVar);
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CANCEL PageLaunchDialogManager onNotMatch");
            }
        });
        vI().a(DetectEventType.USER_CONFIRM, new f() { // from class: com.kwad.components.core.proxy.launchdialog.e.2
            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void j(com.kwad.components.core.proxy.a aVar) {
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onContinue");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void k(com.kwad.components.core.proxy.a aVar) {
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onComplete");
                e.this.aX(adTemplate);
                e.this.n(aVar);
            }

            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void l(com.kwad.components.core.proxy.a aVar) {
                e.this.n(aVar);
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onTimeout");
            }

            @Override // com.kwad.components.core.proxy.launchdialog.f
            public final void m(com.kwad.components.core.proxy.a aVar) {
                e.this.n(aVar);
                com.kwad.sdk.core.d.c.d("PageLaunchDialogManager", "USER_CONFIRM PageLaunchDialogManager onNotMatch");
            }
        });
        long eW = com.kwad.sdk.core.response.b.e.eW(adTemplate);
        Iterator<b> it = this.aiF.iterator();
        while (it.hasNext()) {
            it.next().b(eW, 1);
        }
    }

    public final void init(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this.aiH);
        }
    }

    public final void n(com.kwad.components.core.proxy.a aVar) {
        this.aiG.i(aVar);
        this.aiG.h(aVar);
    }

    public final void a(b bVar) {
        if (bVar != null) {
            this.aiF.add(bVar);
        }
    }

    public final void b(b bVar) {
        if (bVar != null) {
            this.aiF.remove(bVar);
        }
    }

    private void a(DetectEventType detectEventType, f fVar) {
        c a2 = this.aiG.a(detectEventType);
        if (a2 != null) {
            a2.a(fVar);
            a2.start();
        }
    }
}
