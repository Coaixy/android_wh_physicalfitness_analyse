package com.yfanads.android.adx.interact;

import android.hardware.SensorManager;
import android.os.Vibrator;
import com.yfanads.android.adx.interact.b;
import com.yfanads.android.adx.interact.d;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a implements b.a, d.a {

    /* renamed from: a, reason: collision with root package name */
    public SensorManager f12489a;
    public Vibrator b;
    public int c;
    public float d;
    public com.yfanads.android.adx.interact.b e;
    public d f;
    public final HashMap g = new HashMap();
    public boolean h = true;
    public long i;
    public boolean j;
    public volatile boolean k;
    public InterfaceC1180a l;

    /* renamed from: com.yfanads.android.adx.interact.a$a, reason: collision with other inner class name */
    public interface InterfaceC1180a {
        void a(int i, String[] strArr);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f12490a = new a();
    }

    public final void a(int i, int i2, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.i;
        com.yfanads.android.adx.utils.a.a("action shakeOrTwist tempLast = " + j);
        if (j <= 1200.0f) {
            HashMap hashMap = this.g;
            Integer valueOf = Integer.valueOf(i);
            Boolean bool = Boolean.TRUE;
            hashMap.put(valueOf, bool);
            if (!this.h && this.j && bool.equals(this.g.get(0)) && bool.equals(this.g.get(1))) {
                com.yfanads.android.adx.utils.a.a("action setAction ");
                Vibrator vibrator = this.b;
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                InterfaceC1180a interfaceC1180a = this.l;
                if (interfaceC1180a != null) {
                    interfaceC1180a.a(i2, strArr);
                }
                this.h = true;
                this.g.clear();
                return;
            }
            return;
        }
        this.g.clear();
        HashMap hashMap2 = this.g;
        Integer valueOf2 = Integer.valueOf(i);
        Boolean bool2 = Boolean.TRUE;
        hashMap2.put(valueOf2, bool2);
        com.yfanads.android.adx.utils.a.a("action shakeOrTwist " + this.g.get(0) + " , " + this.g.get(1));
        if (!this.j || (bool2.equals(this.g.get(0)) && bool2.equals(this.g.get(1)))) {
            com.yfanads.android.adx.utils.a.a("action setAction ");
            Vibrator vibrator2 = this.b;
            if (vibrator2 != null) {
                vibrator2.vibrate(200L);
            }
            InterfaceC1180a interfaceC1180a2 = this.l;
            if (interfaceC1180a2 != null) {
                interfaceC1180a2.a(i2, strArr);
            }
            this.g.clear();
        } else {
            this.h = false;
        }
        this.i = currentTimeMillis;
    }

    public static a a() {
        return b.f12490a;
    }

    public final void a(InterfaceC1180a interfaceC1180a) {
        this.l = interfaceC1180a;
    }
}
