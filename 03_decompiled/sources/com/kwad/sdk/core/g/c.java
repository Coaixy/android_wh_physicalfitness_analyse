package com.kwad.sdk.core.g;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.f;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.bk;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {

    @Nullable
    private com.kwad.sdk.core.g.a aXe;

    @Nullable
    private a aXf;
    private AdMatrixInfo.RotateInfo rotateInfo;
    private volatile boolean aWZ = true;
    private long aXa = 0;
    private double aXb = 9.999999717180685E-10d;
    private double[] aXc = {0.0d, 0.0d, 0.0d};
    private double[] aXd = {0.0d, 0.0d, 0.0d};
    private final bk.b aXg = new bk.b() { // from class: com.kwad.sdk.core.g.c.1
        @Override // com.kwad.sdk.utils.bk.b
        public final void onFailed() {
            if (c.this.aXe != null) {
                c.this.aXe.ce();
            }
        }
    };

    public class a implements SensorEventListener {
        private a() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            if (c.this.aXa != 0) {
                double d = (sensorEvent.timestamp - c.this.aXa) * c.this.aXb;
                double[] dArr = c.this.aXd;
                dArr[0] = dArr[0] + Math.toDegrees(f * d);
                double[] dArr2 = c.this.aXd;
                dArr2[1] = dArr2[1] + Math.toDegrees(f2 * d);
                double[] dArr3 = c.this.aXd;
                dArr3[2] = dArr3[2] + Math.toDegrees(f3 * d);
                c.this.NC();
                c.this.ND();
            }
            c.this.aXa = sensorEvent.timestamp;
        }

        public /* synthetic */ a(c cVar, byte b) {
            this();
        }
    }

    public c(AdMatrixInfo.RotateInfo rotateInfo) {
        this.rotateInfo = rotateInfo;
    }

    private void NA() {
        Arrays.fill(this.aXc, 0.0d);
        Arrays.fill(this.aXd, 0.0d);
        this.aXa = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NC() {
        if (this.aWZ) {
            if (Math.abs(this.aXd[0]) > Math.abs(this.aXc[0])) {
                this.aXc[0] = this.aXd[0];
            }
            if (Math.abs(this.aXd[1]) > Math.abs(this.aXc[1])) {
                this.aXc[1] = this.aXd[1];
            }
            if (Math.abs(this.aXd[2]) > Math.abs(this.aXc[2])) {
                this.aXc[2] = this.aXd[2];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ND() {
        AdMatrixInfo.RotateInfo rotateInfo;
        if (!this.aWZ || (rotateInfo = this.rotateInfo) == null || this.aXe == null) {
            return;
        }
        if (!a(0, r0.rotateDegree, rotateInfo.x.direction)) {
            if (!a(1, r0.rotateDegree, this.rotateInfo.y.direction)) {
                if (!a(2, r0.rotateDegree, this.rotateInfo.z.direction)) {
                    return;
                }
            }
        }
        this.aWZ = false;
        this.aXe.r(NE());
    }

    private String NE() {
        return "{\"x\": " + this.aXc[0] + ",\"y\":" + this.aXc[1] + ",\"z\":" + this.aXc[2] + f.d;
    }

    public final synchronized void NB() {
        NA();
        this.aWZ = true;
    }

    public final void ca(Context context) {
        if (context == null) {
            return;
        }
        NA();
        this.aWZ = true;
        if (this.aXf == null) {
            this.aXf = new a(this, (byte) 0);
        }
        bk.Wf().a(2, 2, this.aXf, this.aXg);
    }

    public final synchronized void cb(Context context) {
        if (context != null) {
            if (this.aXf != null) {
                bk.Wf().a(this.aXf);
                this.aXf = null;
            }
        }
    }

    public final void b(AdMatrixInfo.RotateInfo rotateInfo) {
        this.rotateInfo = rotateInfo;
    }

    public final void a(AdMatrixInfo.RotateInfo rotateInfo) {
        this.rotateInfo = rotateInfo;
    }

    public final void a(@Nullable com.kwad.sdk.core.g.a aVar) {
        this.aXe = aVar;
    }

    private boolean a(int i, double d, int i2) {
        if (d <= 0.0d || Math.abs(this.aXd[i]) < d) {
            return false;
        }
        double d2 = this.aXd[i];
        return (d2 <= 0.0d || i2 != 1) && (d2 >= 0.0d || i2 != 2);
    }
}
