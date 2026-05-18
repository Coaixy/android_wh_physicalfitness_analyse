package com.kwad.sdk.utils;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.kwad.sdk.utils.bk;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bl implements SensorEventListener {
    private AtomicBoolean Si;
    private final b bpo;
    private final b bpp;
    private final b bpq;
    private AtomicBoolean bpr;
    private final bk.b bps;

    public static class a {
        private static final bl bpu = new bl(0);
    }

    public static class b {
        private SensorEvent bpv;
        private long timestamp;

        private b() {
        }

        public final void aa(List<com.kwad.sdk.k.a.e> list) {
            if (this.bpv == null) {
                return;
            }
            com.kwad.sdk.k.a.e eVar = new com.kwad.sdk.k.a.e();
            eVar.sensorType = this.bpv.sensor.getType();
            eVar.timestamp = this.timestamp / 1000;
            for (float f : this.bpv.values) {
                eVar.blF.add(Float.valueOf(f));
            }
            list.add(eVar);
        }

        public final void b(SensorEvent sensorEvent) {
            this.bpv = sensorEvent;
            this.timestamp = System.currentTimeMillis();
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public /* synthetic */ bl(byte b2) {
        this();
    }

    public static bl Wg() {
        return a.bpu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wi() {
        if (this.Si.get()) {
            i.execute(new bi() { // from class: com.kwad.sdk.utils.bl.3
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    bk.Wf().a(bl.this);
                    bl.this.Si.compareAndSet(true, false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void register() {
        if (this.bpr.get() || this.Si.get()) {
            return;
        }
        i.execute(new bi() { // from class: com.kwad.sdk.utils.bl.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                try {
                    bk Wf = bk.Wf();
                    bl blVar = bl.this;
                    Wf.a(3, 3, blVar, blVar.bps);
                    bk Wf2 = bk.Wf();
                    bl blVar2 = bl.this;
                    Wf2.a(2, 3, blVar2, blVar2.bps);
                    bk Wf3 = bk.Wf();
                    bl blVar3 = bl.this;
                    Wf3.a(4, 3, blVar3, blVar3.bps);
                    bl.this.Si.set(true);
                } catch (Throwable unused) {
                    bl.this.bpr.set(true);
                }
            }
        });
    }

    public final synchronized List<com.kwad.sdk.k.a.e> Wh() {
        try {
            if (!t.UA()) {
                return null;
            }
            com.kwad.sdk.core.c.b.LQ();
            if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
                register();
            }
            ArrayList arrayList = new ArrayList();
            this.bpo.aa(arrayList);
            this.bpp.aa(arrayList);
            this.bpq.aa(arrayList);
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            this.bpo.b(sensorEvent);
        } else if (type == 4) {
            this.bpp.b(sensorEvent);
        } else {
            if (type != 9) {
                return;
            }
            this.bpq.b(sensorEvent);
        }
    }

    private bl() {
        byte b2 = 0;
        this.bpo = new b(b2);
        this.bpp = new b(b2);
        this.bpq = new b(b2);
        this.bpr = new AtomicBoolean(false);
        this.Si = new AtomicBoolean(false);
        this.bps = new bk.b() { // from class: com.kwad.sdk.utils.bl.4
            @Override // com.kwad.sdk.utils.bk.b
            public final void onFailed() {
                bl.this.bpr.compareAndSet(false, true);
            }
        };
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.sdk.utils.bl.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToBackground() {
                super.onBackToBackground();
                bl.this.Wi();
            }

            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                super.onBackToForeground();
                if (t.UA()) {
                    bl.this.register();
                }
            }
        });
    }
}
