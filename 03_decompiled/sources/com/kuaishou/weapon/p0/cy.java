package com.kuaishou.weapon.p0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cy {
    private static volatile cy b;

    /* renamed from: a, reason: collision with root package name */
    private Context f6391a;
    private Application.ActivityLifecycleCallbacks c;
    private boolean d;

    private cy(Context context) {
        this.f6391a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            Context context = this.f6391a;
            if (context == null) {
                return;
            }
            h a2 = h.a(context, "re_po_rt");
            if (a2.b(dd.w, 0) == 0) {
                return;
            }
            final int[] iArr = {0};
            final int[] iArr2 = {a2.b(dd.k, 1)};
            if (this.f6391a instanceof Application) {
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.kuaishou.weapon.p0.cy.2
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        try {
                            int[] iArr3 = iArr;
                            iArr3[0] = iArr3[0] + 1;
                            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cy.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    if (iArr[0] < 20 && iArr2[0] <= 0) {
                                        ((Application) cy.this.f6391a).unregisterActivityLifecycleCallbacks(cy.this.c);
                                        return;
                                    }
                                    iArr2[0] = r1[0] - 1;
                                    cv.a(cy.this.f6391a).a(106);
                                    db.a(cy.this.f6391a).a(106);
                                    cz.a(cy.this.f6391a).a(106, 0);
                                    cx.a(cy.this.f6391a).a(106);
                                    dc.a(cy.this.f6391a).a(106);
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }
                };
                this.c = activityLifecycleCallbacks;
                ((Application) this.f6391a).registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            }
        } catch (Throwable unused) {
        }
    }

    public static cy a(Context context) {
        if (b == null) {
            synchronized (cy.class) {
                try {
                    if (b == null) {
                        b = new cy(context);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a() {
        try {
            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.cy.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        h a2 = h.a(cy.this.f6391a, "re_po_rt");
                        boolean e = a2.e("a1_p_s_p_s");
                        boolean e2 = a2.e("a1_p_s_p_s_c_b");
                        if ((e || e2) && !cy.this.d) {
                            cy.this.d = true;
                            cy.this.b();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
