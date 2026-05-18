package com.gtups.sdk.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.gtups.sdk.a.c;
import com.gtups.sdk.aidl.IAIDLCallback;
import com.gtups.sdk.aidl.ICallbackResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static String f4789a;
    public static String b;
    public static Context c;
    private static b d;
    private static final List<String> n;
    private volatile com.gtups.sdk.core.a f;
    private IAIDLCallback i;
    private Handler j;
    private com.gtups.sdk.aidl.a l;
    private final ExecutorService e = Executors.newSingleThreadExecutor();
    private volatile boolean g = false;
    private final Object h = new Object();
    private final Map<String, List<ICallbackResult>> k = new HashMap();
    private ServiceConnection o = new ServiceConnection() { // from class: com.gtups.sdk.core.b.4
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Message.obtain(b.this.m.f4795a, 1, iBinder).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Message.obtain(b.this.m.f4795a, 2, 0, 0, b.c).sendToTarget();
        }
    };
    private IBinder.DeathRecipient p = new IBinder.DeathRecipient() { // from class: com.gtups.sdk.core.b.5
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Message.obtain(b.this.m.f4795a, 2, 0, 0, b.c).sendToTarget();
        }
    };
    private a m = new a();

    public final class a {

        /* renamed from: a, reason: collision with root package name */
        Handler f4795a;

        public a() {
            HandlerThread handlerThread = new HandlerThread("UPS-SERVICE-HANDLER");
            handlerThread.start();
            this.f4795a = new Handler(handlerThread.getLooper()) { // from class: com.gtups.sdk.core.b.a.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        int i = message.what;
                        boolean z = true;
                        if (i != 1) {
                            if (i == 2) {
                                b bVar = b.this;
                                Context context = (Context) message.obj;
                                if (message.arg1 != 0) {
                                    z = false;
                                }
                                b.a(bVar, context, z);
                            }
                        } else if (b.this.a((IBinder) message.obj)) {
                            removeMessages(2);
                            removeMessages(1);
                        }
                    } catch (Throwable unused) {
                    }
                }
            };
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        n = arrayList;
        arrayList.add("com.getui.vendor.action.payload");
        arrayList.add("com.getui.vendor.action.heartbeat");
        arrayList.add("com.getui.vendor.action.onlineState");
        arrayList.add("com.getui.vendor.action.chcidChanged");
        arrayList.add("com.getui.vendor.action.notification");
    }

    private b() {
    }

    public static /* synthetic */ IAIDLCallback d(b bVar) {
        IAIDLCallback iAIDLCallback = bVar.i;
        if (iAIDLCallback != null) {
            return iAIDLCallback;
        }
        bVar.j = new Handler(Looper.getMainLooper()) { // from class: com.gtups.sdk.core.b.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intent intent = (Intent) message.obj;
                String string = message.getData().getString("action");
                synchronized (b.class) {
                    try {
                        List list = (List) b.this.k.get(string);
                        if (list == null) {
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            try {
                                ((ICallbackResult) it.next()).onResult(b.c, intent);
                            } catch (Throwable unused) {
                            }
                        }
                        if (!b.n.contains(string)) {
                            list.clear();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        IAIDLCallback.Stub stub = new IAIDLCallback.Stub() { // from class: com.gtups.sdk.core.b.3
            @Override // com.gtups.sdk.aidl.IAIDLCallback
            public final void call(Intent intent) throws RemoteException {
                String stringExtra = intent.getStringExtra("action");
                if (stringExtra == null) {
                    return;
                }
                switch (stringExtra) {
                    case "serviceStop":
                        stringExtra = "com.getui.vendor.action.stop";
                        break;
                    case "turnOff":
                        stringExtra = "ups.turnOff";
                        break;
                    case "turnOn":
                        stringExtra = "ups.turnOn";
                        break;
                    case "payload":
                        stringExtra = "com.getui.vendor.action.payload";
                        break;
                    case "heartbeatSetting":
                        stringExtra = "com.getui.vendor.action.setheartbeat";
                        break;
                    case "notification_arrived":
                    case "notification_clicked":
                        stringExtra = "com.getui.vendor.action.notification";
                        break;
                    case "chcidChanged":
                        stringExtra = "com.getui.vendor.action.chcidChanged";
                        break;
                    case "isOnline":
                        stringExtra = "com.getui.vendor.action.onlineState";
                        break;
                    case "token":
                        stringExtra = "ups.register";
                        break;
                    case "heartbeat":
                        stringExtra = "com.getui.vendor.action.heartbeat";
                        break;
                    case "serviceStart":
                        stringExtra = "com.getui.vendor.action.start";
                        break;
                    case "unRegister":
                        stringExtra = "ups.unregister";
                        break;
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    return;
                }
                Message obtain = Message.obtain(b.this.j, 0, intent);
                Bundle bundle = new Bundle();
                bundle.putString("action", stringExtra);
                obtain.setData(bundle);
                obtain.sendToTarget();
            }
        };
        bVar.i = stub;
        return stub;
    }

    public static b a() {
        if (d == null) {
            d = new b();
        }
        return d;
    }

    private boolean a(Context context) {
        if (c == null) {
            c = context.getApplicationContext();
        }
        if ((TextUtils.isEmpty(f4789a) || TextUtils.isEmpty(b)) && !c.a(context)) {
            return false;
        }
        Message.obtain(this.m.f4795a, 2, 1, 0, context).sendToTarget();
        return true;
    }

    public final void a(final Context context, final String str, Bundle bundle, final ICallbackResult iCallbackResult) {
        if (!a(context)) {
            a(iCallbackResult, 1, "ups service is not installed! ");
            return;
        }
        final Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("token", context.getSharedPreferences("push", 0).getString("token", ""));
        intent.putExtra("pkg", context.getPackageName());
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        this.e.execute(new Runnable() { // from class: com.gtups.sdk.core.b.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (b.this.f == null) {
                        synchronized (b.this.h) {
                            try {
                                if (b.this.f == null) {
                                    b.this.h.wait();
                                }
                            } finally {
                            }
                        }
                    }
                    if (iCallbackResult != null) {
                        synchronized (b.class) {
                            try {
                                if (!b.this.k.containsKey(str)) {
                                    b.this.k.put(str, new CopyOnWriteArrayList());
                                }
                                List list = (List) b.this.k.get(str);
                                if (!list.contains(iCallbackResult)) {
                                    list.add(iCallbackResult);
                                }
                            } finally {
                            }
                        }
                    }
                    com.gtups.sdk.core.a aVar = b.this.f;
                    Intent intent2 = intent;
                    IAIDLCallback d2 = b.d(b.this);
                    Parcel obtain = Parcel.obtain();
                    Parcel obtain2 = Parcel.obtain();
                    try {
                        obtain.writeInterfaceToken("com.getui.vendor.push.core.IAIDLInvoke");
                        obtain.writeInt(1);
                        intent2.writeToParcel(obtain, 0);
                        obtain.writeStrongBinder(d2 != null ? d2.asBinder() : null);
                        aVar.f4788a.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                    } catch (Throwable th) {
                        obtain2.recycle();
                        obtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    if (th2 instanceof DeadObjectException) {
                        Message.obtain(b.this.m.f4795a, 2, 0, 0, context).sendToTarget();
                    }
                }
            }
        });
    }

    public static void a(ICallbackResult iCallbackResult, int i, String str) {
        if (iCallbackResult == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(ErrorCode.RESULT_CODE, i);
        intent.putExtra("reason", str);
        iCallbackResult.onResult(c, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(IBinder iBinder) {
        if (iBinder == null || this.f != null) {
            return false;
        }
        try {
            synchronized (this.h) {
                this.f = new com.gtups.sdk.core.a(iBinder);
                this.h.notifyAll();
            }
            iBinder.linkToDeath(this.p, 0);
        } catch (Throwable unused) {
        }
        if (this.k.containsKey("com.getui.vendor.action.chcidChanged")) {
            return true;
        }
        if (this.l == null) {
            this.l = new com.gtups.sdk.aidl.a();
        }
        Bundle bundle = new Bundle();
        bundle.putString("pkg", c.getPackageName());
        a(c, "com.getui.vendor.action.chcidChanged", bundle, this.l);
        return true;
    }

    public static /* synthetic */ void a(b bVar, Context context, boolean z) {
        if (z && bVar.f != null) {
            try {
                bVar.f.f4788a.unlinkToDeath(bVar.p, 0);
            } catch (Throwable unused) {
            }
            bVar.f = null;
            bVar.g = false;
        }
        if (bVar.g) {
            return;
        }
        Intent intent = new Intent();
        intent.setType(context.getPackageName());
        intent.setClassName(f4789a, b);
        context.bindService(intent, bVar.o, 1);
        bVar.g = true;
    }
}
