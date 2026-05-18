package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import com.autonavi.aps.amapapi.utils.b;
import com.autonavi.aps.amapapi.utils.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    e f2601a;
    Context b;
    Messenger c = null;

    public f(Context context) {
        this.f2601a = null;
        this.b = null;
        this.b = context.getApplicationContext();
        this.f2601a = new e(this.b);
    }

    public final IBinder a(Intent intent) {
        this.f2601a.b(intent);
        this.f2601a.a(intent);
        Messenger messenger = new Messenger(this.f2601a.b());
        this.c = messenger;
        return messenger.getBinder();
    }

    public final int b() {
        e eVar = this.f2601a;
        return (eVar == null || eVar.n.isSelfStartServiceEnable()) ? 3 : 2;
    }

    public final void c() {
        try {
            e eVar = this.f2601a;
            if (eVar != null) {
                eVar.b().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            b.a(th, "ApsServiceCore", "onDestroy");
        }
    }

    public final void a() {
        try {
            e.e();
            this.f2601a.j = j.b();
            this.f2601a.k = j.a();
            this.f2601a.a();
        } catch (Throwable th) {
            b.a(th, "ApsServiceCore", "onCreate");
        }
    }
}
