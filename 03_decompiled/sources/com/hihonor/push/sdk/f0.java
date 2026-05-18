package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.hihonor.push.framework.aidl.IPushInvoke;
import com.hihonor.push.sdk.b0;
import com.hihonor.push.sdk.bean.RemoteServiceBean;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.hihonor.push.sdk.z;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f0 implements ServiceConnection {
    public static final Object e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final RemoteServiceBean f5177a;
    public a b;
    public Handler c = null;
    public boolean d = false;

    public interface a {
    }

    public f0(RemoteServiceBean remoteServiceBean) {
        this.f5177a = remoteServiceBean;
    }

    public final void a(int i) {
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.f5171a.f5173a.set(i == HonorPushErrorEnum.ERROR_SERVICE_TIME_OUT.statusCode ? 2 : 1);
            c0Var.f5171a.a(i);
            c0Var.f5171a.b = null;
        }
    }

    public void b() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("trying to unbind service from ");
            sb.append(this);
            l.e.a().unbindService(this);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        if (this.d) {
            this.d = false;
            return;
        }
        b();
        a();
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.f5171a.f5173a.set(1);
            c0Var.f5171a.a(8002005);
            c0Var.f5171a.b = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a();
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.f5171a.b = IPushInvoke.Stub.asInterface(iBinder);
            if (c0Var.f5171a.b == null) {
                c0Var.f5171a.d.b();
                c0Var.f5171a.f5173a.set(1);
                c0Var.f5171a.a(8002001);
                return;
            }
            c0Var.f5171a.f5173a.set(3);
            b0.a aVar2 = c0Var.f5171a.c;
            if (aVar2 != null) {
                z.a aVar3 = (z.a) aVar2;
                if (Looper.myLooper() == z.this.f5217a.getLooper()) {
                    aVar3.b();
                } else {
                    z.this.f5217a.post(new x(aVar3));
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        a aVar = this.b;
        if (aVar != null) {
            c0 c0Var = (c0) aVar;
            c0Var.f5171a.f5173a.set(1);
            c0Var.f5171a.a(8002002);
            c0Var.f5171a.b = null;
        }
    }

    public final void a() {
        synchronized (e) {
            try {
                Handler handler = this.c;
                if (handler != null) {
                    handler.removeMessages(1001);
                    this.c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
