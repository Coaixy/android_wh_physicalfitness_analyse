package com.yfanads.android.adx.interact;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.Arrays;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public float f12491a = 11.0f;
    public final C1181b b = new C1181b();
    public final a c;
    public SensorManager d;
    public Sensor e;

    public interface a {
    }

    /* renamed from: com.yfanads.android.adx.interact.b$b, reason: collision with other inner class name */
    public static class C1181b {

        /* renamed from: a, reason: collision with root package name */
        public final C1182b f12492a = new C1182b();
        public a b;
        public a c;
        public int d;
        public int e;

        /* renamed from: com.yfanads.android.adx.interact.b$b$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public long f12493a;
            public boolean b;
            public a c;
        }

        /* renamed from: com.yfanads.android.adx.interact.b$b$b, reason: collision with other inner class name */
        public static class C1182b {

            /* renamed from: a, reason: collision with root package name */
            public a f12494a;
        }
    }

    public b(com.yfanads.android.adx.interact.a aVar) {
        this.c = aVar;
    }

    public final void a(SensorManager sensorManager) {
        if (this.e != null) {
            return;
        }
        Sensor defaultSensor = sensorManager.getDefaultSensor(1);
        this.e = defaultSensor;
        if (defaultSensor != null) {
            this.d = sensorManager;
            sensorManager.registerListener(this, defaultSensor, 1);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        C1181b.a aVar;
        C1181b.a aVar2;
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        double d = (f3 * f3) + (f2 * f2) + (f * f);
        float f4 = this.f12491a;
        boolean z = d > ((double) (f4 * f4));
        long j = sensorEvent.timestamp;
        C1181b c1181b = this.b;
        long j2 = j - 500000000;
        while (true) {
            i = c1181b.d;
            if (i < 4 || (aVar2 = c1181b.b) == null || j2 - aVar2.f12493a <= 0) {
                break;
            }
            if (aVar2.b) {
                c1181b.e--;
            }
            c1181b.d = i - 1;
            C1181b.a aVar3 = aVar2.c;
            c1181b.b = aVar3;
            if (aVar3 == null) {
                c1181b.c = null;
            }
            C1181b.C1182b c1182b = c1181b.f12492a;
            aVar2.c = c1182b.f12494a;
            c1182b.f12494a = aVar2;
        }
        C1181b.C1182b c1182b2 = c1181b.f12492a;
        C1181b.a aVar4 = c1182b2.f12494a;
        if (aVar4 == null) {
            aVar4 = new C1181b.a();
        } else {
            c1182b2.f12494a = aVar4.c;
        }
        aVar4.f12493a = j;
        aVar4.b = z;
        aVar4.c = null;
        C1181b.a aVar5 = c1181b.c;
        if (aVar5 != null) {
            aVar5.c = aVar4;
        }
        c1181b.c = aVar4;
        if (c1181b.b == null) {
            c1181b.b = aVar4;
        }
        c1181b.d = i + 1;
        if (z) {
            c1181b.e++;
        }
        C1181b c1181b2 = this.b;
        C1181b.a aVar6 = c1181b2.c;
        if (aVar6 == null || (aVar = c1181b2.b) == null || aVar6.f12493a - aVar.f12493a < 250000000 || c1181b2.e < (c1181b2.d >> 1)) {
            return;
        }
        float f5 = sensorEvent.values[0];
        a aVar7 = this.c;
        int i2 = f5 > 0.0f ? 0 : 1;
        ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
        String[] strArr = new String[5];
        try {
            strArr[0] = String.valueOf(((int) f5) * 100);
            strArr[1] = String.valueOf(((int) sensorEvent.values[1]) * 100);
            strArr[2] = String.valueOf(((int) sensorEvent.values[2]) * 100);
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.yfanads.android.adx.interact.a aVar8 = (com.yfanads.android.adx.interact.a) aVar7;
        aVar8.getClass();
        com.yfanads.android.adx.utils.a.a("action hearShake " + i2 + PPSLabelView.Code + Arrays.toString(strArr));
        aVar8.a(i2, 1, strArr);
        C1181b c1181b3 = this.b;
        while (true) {
            C1181b.a aVar9 = c1181b3.b;
            if (aVar9 == null) {
                c1181b3.c = null;
                c1181b3.d = 0;
                c1181b3.e = 0;
                return;
            } else {
                c1181b3.b = aVar9.c;
                C1181b.C1182b c1182b3 = c1181b3.f12492a;
                aVar9.c = c1182b3.f12494a;
                c1182b3.f12494a = aVar9;
            }
        }
    }

    public final void a() {
        if (this.e != null) {
            C1181b c1181b = this.b;
            while (true) {
                C1181b.a aVar = c1181b.b;
                if (aVar == null) {
                    break;
                }
                c1181b.b = aVar.c;
                C1181b.C1182b c1182b = c1181b.f12492a;
                aVar.c = c1182b.f12494a;
                c1182b.f12494a = aVar;
            }
            c1181b.c = null;
            c1181b.d = 0;
            c1181b.e = 0;
            SensorManager sensorManager = this.d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this, this.e);
            }
            this.d = null;
            this.e = null;
        }
    }
}
