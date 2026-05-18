package com.kwad.sdk.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.service.ServiceProvider;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class bk {
    private static volatile bk bpj;
    private final Map<String, a> bpk = new ConcurrentHashMap();
    private final Map<String, CopyOnWriteArraySet<SensorEventListener>> bpl = new ConcurrentHashMap();
    private boolean bpm = false;

    public static class a implements SensorEventListener {
        private final WeakReference<bk> aqU;
        private final String key;

        public a(String str, bk bkVar) {
            this.key = str;
            this.aqU = new WeakReference<>(bkVar);
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            bk bkVar = this.aqU.get();
            if (bkVar != null) {
                bkVar.a(this.key, sensorEvent);
            }
        }
    }

    public interface b {
        void onFailed();
    }

    private bk() {
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.sdk.utils.bk.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToBackground() {
                super.onBackToBackground();
                com.kwad.sdk.core.d.c.d("SensorDataManager", "onBackToBackground");
                SensorManager checkAndObtainSensorManager = bm.Wk().checkAndObtainSensorManager(ServiceProvider.getContext());
                for (String str : bk.this.bpk.keySet()) {
                    try {
                        checkAndObtainSensorManager.unregisterListener((a) bk.this.bpk.get(str));
                        com.kwad.sdk.core.d.c.d("SensorDataManager", "unregister successfully: " + str);
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            public final void onBackToForeground() {
                super.onBackToForeground();
                com.kwad.sdk.core.d.c.d("SensorDataManager", "onBackToForeground ");
                SensorManager checkAndObtainSensorManager = bm.Wk().checkAndObtainSensorManager(ServiceProvider.getContext());
                for (String str : bk.this.bpk.keySet()) {
                    a aVar = (a) bk.this.bpk.get(str);
                    if (aVar != null) {
                        checkAndObtainSensorManager.registerListener(aVar, bk.a(bk.this, Integer.parseInt(str.split(BundleUtil.UNDERLINE_TAG)[0])), bk.b(bk.this, Integer.parseInt(str.split(BundleUtil.UNDERLINE_TAG)[1])));
                        com.kwad.sdk.core.d.c.d("SensorDataManager", "register successfully: " + str);
                    }
                }
            }
        });
    }

    private static String I(int i, int i2) {
        return i + BundleUtil.UNDERLINE_TAG + i2;
    }

    @NonNull
    public static bk Wf() {
        if (bpj == null) {
            synchronized (bk.class) {
                try {
                    if (bpj == null) {
                        bpj = new bk();
                    }
                } finally {
                }
            }
        }
        return bpj;
    }

    public static /* synthetic */ Sensor a(bk bkVar, int i) {
        return fS(i);
    }

    public static /* synthetic */ int b(bk bkVar, int i) {
        return fT(i);
    }

    @Nullable
    private static Sensor fS(int i) {
        bm Wk = bm.Wk();
        Context context = ServiceProvider.getContext();
        if (i == 1) {
            return Wk.getDefaultSensor(context, 10);
        }
        if (i == 2) {
            return Wk.getDefaultSensor(context, 4);
        }
        if (i == 3) {
            return Wk.getDefaultSensor(context, 1);
        }
        if (i != 4) {
            return null;
        }
        return Wk.getDefaultSensor(context, 9);
    }

    private static int fT(int i) {
        if (i == -3) {
            return 2;
        }
        if (i != -2) {
            return i != -1 ? 3 : 0;
        }
        return 1;
    }

    private void ic(String str) {
        a aVar = this.bpk.get(str);
        if (aVar != null) {
            this.bpk.remove(str);
            try {
                bm.Wk().unregisterListener(aVar);
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
    }

    private a id(String str) {
        a aVar = this.bpk.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str, this);
        this.bpk.put(str, aVar2);
        return aVar2;
    }

    public final synchronized void a(int i, int i2, SensorEventListener sensorEventListener, b bVar) {
        Sensor fS = fS(i);
        if (fS == null) {
            if (bVar != null) {
                bVar.onFailed();
            }
            return;
        }
        String I = I(i, i2);
        CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet = this.bpl.get(I);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        }
        copyOnWriteArraySet.add(sensorEventListener);
        if (copyOnWriteArraySet.size() == 1) {
            this.bpl.put(I, copyOnWriteArraySet);
            a(I, i2, fS);
        }
    }

    public final synchronized void a(SensorEventListener sensorEventListener) {
        try {
            for (Map.Entry<String, CopyOnWriteArraySet<SensorEventListener>> entry : this.bpl.entrySet()) {
                CopyOnWriteArraySet<SensorEventListener> value = entry.getValue();
                Iterator<SensorEventListener> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SensorEventListener next = it.next();
                    if (next.equals(sensorEventListener)) {
                        value.remove(next);
                        break;
                    }
                }
                if (value.size() == 0) {
                    ic(entry.getKey());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(String str, int i, Sensor sensor) {
        boolean useSensorManagerDisable = be.useSensorManagerDisable();
        this.bpm = useSensorManagerDisable;
        if (useSensorManagerDisable) {
            return;
        }
        bm.Wk().registerListener(ServiceProvider.getContext(), id(str), sensor, fT(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, SensorEvent sensorEvent) {
        CopyOnWriteArraySet<SensorEventListener> copyOnWriteArraySet = this.bpl.get(str);
        if (copyOnWriteArraySet != null) {
            Iterator<SensorEventListener> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().onSensorChanged(sensorEvent);
            }
        }
    }
}
