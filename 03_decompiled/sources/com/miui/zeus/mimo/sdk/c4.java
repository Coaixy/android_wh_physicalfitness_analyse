package com.miui.zeus.mimo.sdk;

import android.location.Location;
import com.miui.zeus.mimo.sdk.b4;
import com.miui.zeus.mimo.sdk.server.clientinfo.DeviceSignature;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Location f6655a;
    public final /* synthetic */ b4 b;

    public c4(b4 b4Var, Location location) {
        this.b = b4Var;
        this.f6655a = location;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4.d dVar = this.b.b;
        if (dVar != null) {
            Location location = this.f6655a;
            if (location == null) {
                ((DeviceSignature.a) dVar).a(null);
            } else {
                ((DeviceSignature.a) dVar).a(new MimoLocation(location.getLatitude(), this.f6655a.getLongitude()));
            }
        }
        b4 b4Var = this.b;
        if (b4Var.f6635a == null) {
            return;
        }
        b4Var.a(b4Var.c);
        b4Var.a(b4Var.d);
        b4Var.a(b4Var.e);
    }
}
