package com.heytap.mspsdk.core;

import android.app.Application;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.IMspCoreBinder;
import com.heytap.mspsdk.log.MspLog;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static Context f4901a;
    private static AtomicBoolean e = new AtomicBoolean(false);
    private volatile IMspCoreBinder b;
    private volatile com.heytap.mspsdk.guide.b c;
    private IBinder.DeathRecipient d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final e f4902a = new e(null);
    }

    private e() {
        this.b = null;
        this.c = null;
        this.d = new IBinder.DeathRecipient() { // from class: com.heytap.mspsdk.core.OooO00o
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                e.this.e();
            }
        };
    }

    public static e a() {
        return a.f4902a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        MspLog.iIgnore("SdkRunTime", "binderDied");
        this.b = null;
        d.a();
    }

    public Context b() {
        return f4901a;
    }

    public synchronized IMspCoreBinder c() {
        return this.b;
    }

    public void d() {
        this.c = null;
    }

    public /* synthetic */ e(SdkRunTime$1 sdkRunTime$1) {
        this();
    }

    private synchronized IMspCoreBinder b(ArrayList<String> arrayList) {
        try {
            IMspCoreBinder asInterface = IMspCoreBinder.Stub.asInterface(new com.heytap.mspsdk.core.a(f4901a).a());
            a(asInterface);
            asInterface.call("getMspCoreBinder", null, null);
            MspLog.iIgnore("SdkRunTime", "connect success by provider");
            return asInterface;
        } catch (RemoteException | BridgeDispatchException | BridgeExecuteException | IllegalArgumentException e2) {
            if (arrayList != null) {
                arrayList.add(e2.getMessage());
            }
            e2.printStackTrace();
            MspLog.w("SdkRunTime", e2);
            return null;
        }
    }

    public void a(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        f4901a = context;
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(com.heytap.mspsdk.common.a.a());
        } else {
            MspLog.e("SdkRunTime", "context is not Application");
        }
        e.set(true);
    }

    public synchronized void a(IMspCoreBinder iMspCoreBinder) {
        if (this.b == null) {
            this.b = iMspCoreBinder;
            try {
                this.b.asBinder().linkToDeath(this.d, 0);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(com.heytap.mspsdk.guide.b bVar) {
        if (!e.get()) {
            throw new RuntimeException("MspSdk.init() must be invoked at first!");
        }
        this.c = bVar;
    }

    public synchronized boolean a(ArrayList<String> arrayList) {
        if (this.b == null || !this.b.asBinder().pingBinder()) {
            return b(arrayList) != null;
        }
        MspLog.iIgnore("SdkRunTime", "ping OK");
        return true;
    }
}
