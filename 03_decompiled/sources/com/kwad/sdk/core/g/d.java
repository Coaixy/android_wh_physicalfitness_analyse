package com.kwad.sdk.core.g;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.annotation.Nullable;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.utils.bk;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private static float aXj = 9.81f;
    private static double aXk = 0.01d;
    private volatile boolean aWZ = true;
    private final bk.b aXg = new bk.b() { // from class: com.kwad.sdk.core.g.d.1
        @Override // com.kwad.sdk.utils.bk.b
        public final void onFailed() {
            if (d.this.aXl != null) {
                d.this.aXl.cd();
            }
        }
    };
    private float aXi;

    @Nullable
    private b aXl;

    @Nullable
    private a aXm;

    public class a implements SensorEventListener {
        private Random aTu;
        private boolean aXp;
        private final float[] aXo = {0.0f, 0.0f, 9.8f};
        private final float[] aXq = {0.0f, 0.0f, 0.0f};

        public a() {
            this.aXp = false;
            if (((DevelopMangerComponents) com.kwad.sdk.components.d.f(DevelopMangerComponents.class)) != null) {
                this.aXp = false;
            }
        }

        private void NH() {
            if (this.aTu == null) {
                this.aTu = new Random();
            }
            if (this.aTu.nextInt(100) == 1) {
                a(this.aXo);
            }
        }

        private void a(float[] fArr) {
            c(fArr);
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            double abs = Math.abs(Math.sqrt((f * f) + (f2 * f2) + (f3 * f3)));
            if (b(fArr)) {
                abs = Math.abs(abs - d.aXj);
            }
            if (!d.this.aWZ || abs < d.this.aXi || d.this.aXl == null) {
                return;
            }
            d.a(d.this, false);
            d.this.aXl.a(abs);
        }

        private static boolean b(float[] fArr) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            return Math.abs(Math.abs(Math.sqrt((double) (((f * f) + (f2 * f2)) + (f3 * f3)))) - ((double) d.aXj)) <= d.aXk;
        }

        private void c(float[] fArr) {
            float[] fArr2 = this.aXq;
            float f = fArr2[0];
            float f2 = (f == 0.0f && fArr2[1] == 0.0f && fArr2[2] == 0.0f) ? 1.0f : 0.6f;
            float f3 = 1.0f - f2;
            fArr[0] = (fArr[0] * f2) + (f * f3);
            fArr[1] = (fArr[1] * f2) + (fArr2[1] * f3);
            fArr[2] = (f2 * fArr[2]) + (f3 * fArr2[2]);
            System.arraycopy(fArr, 0, fArr2, 0, 3);
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            a(sensorEvent.values);
            if (this.aXp) {
                NH();
            }
        }
    }

    public d(float f) {
        if (f <= 0.0f) {
            this.aXi = 5.0f;
        } else {
            this.aXi = f;
        }
    }

    public final synchronized void NB() {
        this.aWZ = true;
    }

    public final void ca(Context context) {
        if (context == null) {
            com.kwad.sdk.core.d.c.d("ShakeDetector", "startDetect context is null");
            return;
        }
        this.aWZ = true;
        if (this.aXm == null) {
            this.aXm = new a();
        }
        bk.Wf().a(1, 2, this.aXm, this.aXg);
    }

    public final synchronized void cb(Context context) {
        if (context != null) {
            if (this.aXm != null) {
                bk.Wf().a(this.aXm);
                this.aXm = null;
            }
        }
    }

    public final void m(float f) {
        this.aXi = f;
    }

    public static /* synthetic */ boolean a(d dVar, boolean z) {
        dVar.aWZ = false;
        return false;
    }

    public final void a(@Nullable b bVar) {
        this.aXl = bVar;
    }
}
