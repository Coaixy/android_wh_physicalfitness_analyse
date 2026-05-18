package com.kwad.sdk.f.a;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.core.c.b;
import com.kwad.sdk.core.c.d;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.ai;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    private static volatile a bfx;
    private Activity mActivity;
    private int bfy = 3;
    private int bfz = 3;
    private int bfA = 3;
    private int bfB = 3;
    private AtomicBoolean bfC = new AtomicBoolean(false);
    private boolean bfD = false;
    private AtomicBoolean bfE = new AtomicBoolean(false);
    private AtomicBoolean mHasInit = new AtomicBoolean(false);

    private static int F(int i, int i2) {
        return (Build.VERSION.SDK_INT >= 34 && eQ(i) && eQ(i2)) ? 1 : 2;
    }

    public static a QQ() {
        if (bfx == null) {
            synchronized (a.class) {
                try {
                    if (bfx == null) {
                        bfx = new a();
                    }
                } finally {
                }
            }
        }
        return bfx;
    }

    private void QR() {
        this.bfy = Build.VERSION.SDK_INT;
        b.LQ();
        b.a(new d() { // from class: com.kwad.sdk.f.a.a.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityCreated */
            public final void a(Activity activity, Bundle bundle) {
                super.a(activity, bundle);
                try {
                    a.this.mActivity = activity;
                    if (a.this.bfE.get()) {
                        return;
                    }
                    a aVar = a.this;
                    aVar.bfA = a.b(aVar, activity);
                    a aVar2 = a.this;
                    aVar2.bfz = a.c(aVar2, activity);
                    a.this.QS();
                } catch (Throwable th) {
                    c.e("HdrHelper", "collectHdrAbility error", th);
                }
            }

            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(Activity activity) {
                a.this.mActivity = null;
                b.LQ();
                b.b((com.kwad.sdk.core.c.c) this);
                super.b(activity);
            }
        });
    }

    private boolean QT() {
        if (this.bfE.get()) {
            return true;
        }
        this.bfE.set(ai.m("ksadsdk_pref", "hdr_has_reported", false));
        return this.bfE.get();
    }

    public static /* synthetic */ int c(a aVar, Activity activity) {
        return o(activity);
    }

    private static boolean eO(int i) {
        return (i & 1) != 0;
    }

    private static boolean eP(int i) {
        return (i & 2) != 0;
    }

    private static boolean eQ(int i) {
        return i == 1;
    }

    private static int o(Activity activity) {
        try {
            int colorMode = activity.getWindow().getColorMode();
            activity.getWindow().setColorMode(2);
            int colorMode2 = activity.getWindow().getColorMode();
            activity.getWindow().setColorMode(colorMode);
            return colorMode2 == 2 ? 1 : 2;
        } catch (Throwable th) {
            c.e("HdrHelper", "getColorModeSupport error", th);
            return 3;
        }
    }

    private static int p(Activity activity) {
        Display display;
        try {
            if (Build.VERSION.SDK_INT < 34) {
                return 3;
            }
            display = activity.getDisplay();
            return display != null ? ((Boolean) ab.f(display, "isHdrSdrRatioAvailable", new Object[0])).booleanValue() : false ? 1 : 2;
        } catch (Throwable th) {
            c.e("HdrHelper", "getScreenHdrAvailable error", th);
            return 3;
        }
    }

    private void report() {
        this.bfB = F(this.bfz, this.bfA);
        this.bfy = Build.VERSION.SDK_INT;
        com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(1.0d).P("ad_sdk_hdr", "stats_ranger").A(new com.kwad.sdk.f.a.a.a(this.bfy, this.bfz, this.bfA, this.bfB)).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
    }

    public final void QS() {
        if (!this.bfD || QT()) {
            return;
        }
        report();
        ai.l("ksadsdk_pref", "hdr_has_reported", true);
        this.bfE.set(true);
    }

    public final void init(int i) {
        if (this.mHasInit.get() || i == 0) {
            return;
        }
        QR();
        if (eO(i)) {
            this.bfD = true;
        }
        if (eP(i)) {
            this.bfC.set(true);
        }
        this.mHasInit.set(true);
    }

    public static /* synthetic */ int b(a aVar, Activity activity) {
        return p(activity);
    }
}
