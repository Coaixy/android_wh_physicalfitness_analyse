package com.kwad.components.core.a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.sdk.core.c.b;
import com.kwad.sdk.core.c.d;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.report.g;
import com.kwad.sdk.core.report.n;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private String Oa;
    private String Ob;
    private long Oc;
    private long Od;
    private Timer Oe;
    private boolean Of = false;
    private final long period;

    /* renamed from: com.kwad.components.core.a.a$a, reason: collision with other inner class name */
    public static final class C0693a {
        private static final a Oh = new a();
    }

    public a() {
        this.Oc = -1L;
        try {
            this.Oc = SystemClock.elapsedRealtime();
        } catch (Throwable th) {
            this.Oc = System.currentTimeMillis();
            c.printStackTraceOnly(th);
        }
        this.period = TimeUnit.MINUTES.toMillis(e.Jr());
        d dVar = new d() { // from class: com.kwad.components.core.a.a.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToBackground() {
                super.onBackToBackground();
                a.this.av();
            }

            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                super.onBackToForeground();
                a.this.au();
            }
        };
        b.LQ();
        b.a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        this.Of = false;
        if (this.period <= 0) {
            return;
        }
        Timer timer = this.Oe;
        if (timer != null) {
            timer.cancel();
        }
        ax(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(int i) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.Oc;
        this.Oc = elapsedRealtime;
        if (i == 1) {
            this.Od = 0L;
            this.Ob = UUID.randomUUID().toString();
            if (TextUtils.isEmpty(this.Oa)) {
                this.Oa = this.Ob;
            }
        }
        this.Od++;
        n nVar = new n(10220L);
        nVar.aRb = this.Od;
        if (j > 0) {
            nVar.aVK = j;
        }
        nVar.aVL = i;
        nVar.Oa = this.Oa;
        nVar.Ob = this.Ob;
        g.a2(nVar);
    }

    public static a oo() {
        return C0693a.Oh;
    }

    public final void au() {
        if (this.Of) {
            return;
        }
        this.Of = true;
        if (this.period <= 0) {
            return;
        }
        this.Oe = new Timer();
        ax(1);
        TimerTask timerTask = new TimerTask() { // from class: com.kwad.components.core.a.a.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                a.this.ax(2);
            }
        };
        try {
            Timer timer = this.Oe;
            long j = this.period;
            timer.schedule(timerTask, j, j);
        } catch (Throwable unused) {
        }
    }
}
