package com.uyumao;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static Context f11588a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final j f11589a = new j();
    }

    public synchronized i a() {
        i iVar;
        iVar = null;
        try {
            Intent registerReceiver = f11588a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i = 0;
            int intExtra = registerReceiver.getIntExtra("level", 0);
            int intExtra2 = registerReceiver.getIntExtra("voltage", 0);
            int intExtra3 = registerReceiver.getIntExtra("temperature", 0);
            int intExtra4 = registerReceiver.getIntExtra("status", 0);
            int i2 = -1;
            if (intExtra4 != 1) {
                if (intExtra4 == 2) {
                    i2 = 1;
                } else if (intExtra4 == 3 || intExtra4 == 4) {
                    i2 = 0;
                } else if (intExtra4 == 5) {
                    i2 = 2;
                }
            }
            int intExtra5 = registerReceiver.getIntExtra("plugged", 0);
            if (intExtra5 == 1) {
                i = 1;
            } else if (intExtra5 == 2) {
                i = 2;
            }
            i iVar2 = new i();
            try {
                iVar2.f11587a = intExtra;
                iVar2.b = intExtra2;
                iVar2.d = i2;
                iVar2.c = intExtra3;
                iVar2.e = i;
                iVar2.f = System.currentTimeMillis();
            } catch (Throwable unused) {
            }
            iVar = iVar2;
        } catch (Throwable unused2) {
        }
        return iVar;
    }
}
