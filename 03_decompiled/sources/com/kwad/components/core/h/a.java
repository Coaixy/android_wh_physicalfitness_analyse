package com.kwad.components.core.h;

import android.os.Handler;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements Runnable {
    private InterfaceC0706a RK;

    @Nullable
    private volatile Handler iS;
    private long RH = 1000;
    private boolean RI = true;
    private long RJ = 0;
    private float mSpeed = 1.0f;

    /* renamed from: com.kwad.components.core.h.a$a, reason: collision with other inner class name */
    public interface InterfaceC0706a {
        void D(long j);
    }

    public a(Handler handler) {
        this.iS = handler;
    }

    public final void a(InterfaceC0706a interfaceC0706a) {
        this.RK = interfaceC0706a;
    }

    public final void destroy() {
        stop();
        this.iS = null;
    }

    public final void pause() {
        this.RI = true;
    }

    public final void resume() {
        this.RI = false;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        InterfaceC0706a interfaceC0706a;
        try {
            if (this.iS != null) {
                if (!this.RI && (interfaceC0706a = this.RK) != null) {
                    interfaceC0706a.D(this.RJ);
                    this.RJ += this.RH;
                }
                if (this.iS != null) {
                    this.iS.postDelayed(this, (long) (this.RH / this.mSpeed));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void setSpeed(float f) {
        if (f > 0.0f) {
            this.mSpeed = f;
        }
    }

    public final void start() {
        this.RI = false;
        if (this.iS != null) {
            this.iS.post(this);
        }
    }

    public final void stop() {
        if (this.iS != null) {
            this.iS.removeCallbacks(this);
        }
    }
}
