package com.igexin.push.core;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Pair;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.push.g.h;
import com.igexin.push.g.q;
import com.igexin.sdk.GTIntentService;
import com.igexin.sdk.IPushCore;
import com.igexin.sdk.PushConsts;
import com.igexin.sdk.PushService;
import com.igexin.sdk.main.PushCoreLoader;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ServiceManager {
    public static Context b = null;
    private static final String c = "ServiceManager";

    /* renamed from: a, reason: collision with root package name */
    public IPushCore f6056a;
    private final AtomicBoolean d;
    private String e;
    private Class f;
    private Class g;
    private AtomicBoolean h;
    private final ServiceConnection i;
    public Pair<Integer, String> initType;

    /* renamed from: com.igexin.push.core.ServiceManager$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f6060a;
        final /* synthetic */ long b;
        final /* synthetic */ Activity c;
        final /* synthetic */ String d;

        public AnonymousClass4(Intent intent, long j, Activity activity, String str) {
            this.f6060a = intent;
            this.b = j;
            this.c = activity;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!com.igexin.push.g.k.a(ServiceManager.b)) {
                    Intent intent = this.f6060a;
                    if (intent != null && intent.getExtras() != null) {
                        try {
                            Bundle extras = this.f6060a.getExtras();
                            IBinder binder = extras.getBinder(br.f.L);
                            if (binder != null) {
                                new com.igexin.a.b(binder).a(new Bundle());
                                extras.remove(br.f.L);
                            }
                        } catch (Throwable th) {
                            com.igexin.c.a.c.a.a(th);
                        }
                    }
                    long a2 = com.igexin.push.core.d.d.a().a(com.igexin.push.core.d.d.b, 0);
                    long a3 = com.igexin.push.core.d.d.a().a(com.igexin.push.core.d.d.c, 0);
                    boolean z = (a2 == 0 || a3 == 0 || a3 >= a2) ? false : true;
                    if (a2 != 0) {
                        long j = this.b;
                        if (j - a2 < 5000 || j - a3 < 5000) {
                            z = true;
                        }
                    }
                    Activity activity = this.c;
                    com.igexin.push.core.a.b.d();
                    Intent intent2 = new Intent(activity, (Class<?>) com.igexin.push.core.a.b.a((Context) this.c));
                    Intent intent3 = this.f6060a;
                    if (intent3 != null && intent3.hasExtra("action") && this.f6060a.hasExtra("isSlave")) {
                        intent2.putExtra("action", this.f6060a.getStringExtra("action"));
                        intent2.putExtra("isSlave", this.f6060a.getBooleanExtra("isSlave", false));
                        if (this.f6060a.hasExtra("op_app")) {
                            intent2.putExtra("op_app", this.f6060a.getStringExtra("op_app"));
                        }
                    }
                    Intent intent4 = this.f6060a;
                    if (intent4 != null && intent4.hasExtra("pkg")) {
                        intent2.putExtra("pkg", this.f6060a.getStringExtra("pkg"));
                    }
                    intent2.putExtra("isGuard", true);
                    intent2.putExtra("isGuardForce", z);
                    ServiceManager.this.b(this.c, intent2);
                    com.igexin.c.a.c.a.a("ServiceManager|start PushService from da " + this.d, new Object[0]);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final ServiceManager f6064a = new ServiceManager(0);

        private a() {
        }
    }

    private ServiceManager() {
        this.d = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.i = new ServiceConnection() { // from class: com.igexin.push.core.ServiceManager.7
            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(Service service) {
        com.igexin.c.a.c.a.a("ServiceManager|start by system ####", new Object[0]);
        if (!g(service)) {
            service.stopSelf();
            return 2;
        }
        com.igexin.c.a.c.a.a("ServiceManager|intent = null", new Object[0]);
        if (!this.d.getAndSet(true)) {
            a(service);
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(Service service, Intent intent, int i, int i2) {
        com.igexin.c.a.c.a.a("ServiceManager|start from guard...", new Object[0]);
        if (!g(service)) {
            this.d.set(false);
            service.stopSelf();
            return 2;
        }
        a(service);
        IPushCore iPushCore = this.f6056a;
        if (iPushCore != null) {
            return iPushCore.onServiceStartCommand(intent, i, i2);
        }
        return 2;
    }

    public static String d(Context context) {
        return (String) q.b(context, "ua", "");
    }

    public static String e(Context context) {
        return (String) q.b(context, q.f6303a, "");
    }

    private static boolean g(Context context) {
        return !com.igexin.push.g.k.a(context);
    }

    public static ServiceManager getInstance() {
        return a.f6064a;
    }

    public final int a(final Service service, final Intent intent, final int i, final int i2) {
        final Context applicationContext = service.getApplicationContext();
        com.igexin.b.a.a().a("pushservice").execute(new Runnable() { // from class: com.igexin.push.core.ServiceManager.1
            @Override // java.lang.Runnable
            public final void run() {
                ServiceManager serviceManager;
                Service service2;
                Intent intent2;
                int i3;
                int i4;
                try {
                    com.igexin.c.a.c.a.a(ServiceManager.c, "| PushService startCommand... time = " + System.currentTimeMillis() + " intent = " + intent);
                    Intent intent3 = intent;
                    if (intent3 == null) {
                        ServiceManager.this.initType = Pair.create(0, null);
                        ServiceManager.this.b(service);
                        return;
                    }
                    q.a(applicationContext, intent3);
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        for (String str : extras.keySet()) {
                            extras.get(str);
                            com.igexin.c.a.c.a.a("ServiceManager|key [" + str + "]: " + extras.get(str), new Object[0]);
                        }
                    } else {
                        com.igexin.c.a.c.a.a("ServiceManager|no extras", new Object[0]);
                    }
                    String stringExtra = intent.getStringExtra("action");
                    boolean booleanExtra = intent.getBooleanExtra("isGuard", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("isGuardForce", false);
                    if (ServiceManager.this.d.getAndSet(true)) {
                        if (((Integer) ServiceManager.this.initType.first).equals(0) && booleanExtra2) {
                            ServiceManager.this.initType = Pair.create(1, intent.getStringExtra("pkg"));
                            q.a(applicationContext, q.f, ServiceManager.this.initType.first);
                        }
                        ServiceManager.this.a(intent, i, i2);
                        return;
                    }
                    if (booleanExtra) {
                        ServiceManager.this.initType = Pair.create(1, intent.getStringExtra("pkg"));
                        ServiceManager.this.c(service, intent, i, i2);
                        q.a(applicationContext, q.f, ServiceManager.this.initType.first);
                        return;
                    }
                    ServiceManager.this.initType = Pair.create(0, null);
                    if (!com.igexin.push.g.k.a(applicationContext)) {
                        serviceManager = ServiceManager.this;
                        service2 = service;
                        intent2 = intent;
                        i3 = i;
                        i4 = i2;
                    } else if (!PushConsts.ACTION_SERVICE_INITIALIZE.equals(stringExtra)) {
                        ServiceManager.this.d.set(false);
                        service.stopSelf();
                        return;
                    } else {
                        serviceManager = ServiceManager.this;
                        service2 = service;
                        intent2 = intent;
                        i3 = i;
                        i4 = i2;
                    }
                    serviceManager.b(service2, intent2, i3, i4);
                    q.a(applicationContext, q.f, ServiceManager.this.initType.first);
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.a(th);
                }
            }
        });
        return 2;
    }

    public final void f(Context context) {
        b = context.getApplicationContext();
        final boolean isMainProcess = CommonUtil.isMainProcess();
        if (this.h.getAndSet(true)) {
            final long currentTimeMillis = System.currentTimeMillis();
            com.igexin.b.a.a().a("gd").execute(new Runnable() { // from class: com.igexin.push.core.ServiceManager.3
                @Override // java.lang.Runnable
                public final void run() {
                    com.igexin.push.core.d.d.a().a(isMainProcess ? com.igexin.push.core.d.d.b : com.igexin.push.core.d.d.c, Long.valueOf(currentTimeMillis));
                    StringBuilder sb = new StringBuilder("init in ");
                    sb.append(isMainProcess ? "main process " : "other process ");
                    sb.append(currentTimeMillis);
                    com.igexin.c.a.c.a.b(ServiceManager.c, sb.toString());
                }
            });
        }
    }

    public /* synthetic */ ServiceManager(byte b2) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(Intent intent, int i, int i2) {
        if (this.f6056a == null) {
            return 2;
        }
        com.igexin.c.a.c.a.a("ServiceManager|inInit = true, call onServiceStartCommand...", new Object[0]);
        return this.f6056a.onServiceStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(Service service, Intent intent, int i, int i2) {
        com.igexin.c.a.c.a.a("ServiceManager|start from initialize...", new Object[0]);
        com.igexin.c.a.c.a.d.a().a("[ServiceManager] ServiceManager start from initialize...");
        a(service);
        IPushCore iPushCore = this.f6056a;
        if (iPushCore != null) {
            return iPushCore.onServiceStartCommand(intent, i, i2);
        }
        return 2;
    }

    public final Class c(Context context) {
        Class cls = this.f;
        if (cls != null) {
            return cls;
        }
        Class cls2 = (Class) com.igexin.push.g.d.a(context, GTIntentService.class).second;
        this.f = cls2;
        if (cls2 != null) {
            return cls2;
        }
        try {
            String str = (String) q.b(context, q.c, "");
            if (!TextUtils.isEmpty(str)) {
                Class<?> cls3 = Class.forName(str);
                this.f = cls3;
                return cls3;
            }
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
        return this.f;
    }

    private boolean c(final Context context, final Intent intent) {
        com.igexin.b.a.a().a("pushservice").execute(new Runnable() { // from class: com.igexin.push.core.ServiceManager.6
            private void a() {
                try {
                    com.igexin.c.a.c.a.a("ServiceManager|startPService by bind", new Object[0]);
                    intent.setType("PB-" + System.nanoTime());
                    Intent intent2 = intent;
                    Context context2 = context;
                    intent2.setClass(context2, ServiceManager.this.b(context2));
                    context.getApplicationContext().bindService(intent, ServiceManager.this.i, 1);
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.b(ServiceManager.c, "startPService exception = " + th.toString());
                    com.igexin.c.a.c.a.a(th);
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (com.igexin.push.g.c.f()) {
                        a();
                    } else {
                        context.getApplicationContext().startService(intent);
                    }
                } catch (Throwable th) {
                    com.igexin.c.a.c.a.b(ServiceManager.c, "startPService exception = " + th.toString());
                    com.igexin.c.a.c.a.a(th);
                    if (th instanceof IllegalStateException) {
                        a();
                    }
                }
            }
        });
        return true;
    }

    public final Class b(Context context) {
        ComponentName componentName;
        try {
            if (this.g == null) {
                Class cls = (Class) com.igexin.push.g.d.a(context, PushService.class).second;
                this.g = cls;
                if (cls == null) {
                    String str = (String) q.b(context, q.b, "");
                    if (!TextUtils.isEmpty(str)) {
                        this.g = Class.forName(str);
                    }
                }
                if (this.g == null) {
                    this.g = PushService.class;
                }
            }
            componentName = new ComponentName(context, (Class<?>) this.g);
        } catch (Throwable th) {
            try {
                this.g = PushService.class;
                com.igexin.c.a.c.a.a(th);
                componentName = new ComponentName(context, (Class<?>) this.g);
            } catch (Throwable th2) {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) this.g), 1, 1);
                throw th2;
            }
        }
        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
        return this.g;
    }

    private void b() {
        com.igexin.c.a.c.a.a("ServiceManager|onDestroy...", new Object[0]);
        IPushCore iPushCore = this.f6056a;
        if (iPushCore != null) {
            iPushCore.onServiceDestroy();
        }
    }

    public final IBinder a(Service service, Intent intent) {
        com.igexin.c.a.c.a.a("ServiceManager|onBind...", new Object[0]);
        a(service, intent, 0, 0);
        IPushCore iPushCore = this.f6056a;
        if (iPushCore != null) {
            return iPushCore.onServiceBind(intent);
        }
        return null;
    }

    public final boolean b(Context context, Intent intent) {
        return c(context.getApplicationContext(), intent);
    }

    public static void a() {
        com.igexin.c.a.c.a.a("ServiceManager|onLowMemory...", new Object[0]);
    }

    private void a(Activity activity) {
        try {
            Context applicationContext = activity.getApplicationContext();
            b = applicationContext;
            GtcProvider.setContext(applicationContext);
            long currentTimeMillis = System.currentTimeMillis();
            String name = activity.getClass().getName();
            com.igexin.b.a.a().a("gd").execute(new AnonymousClass4(activity.getIntent(), currentTimeMillis, activity, name));
        } catch (Throwable th) {
            activity.finish();
            com.igexin.c.a.c.a.a(th);
        }
    }

    private void a(final Service service) {
        com.igexin.c.a.c.a.a("ServiceManager|startGTCore ++++", new Object[0]);
        if (!com.igexin.push.g.g.a()) {
            com.igexin.b.a.a().f5931a.execute(new h.AnonymousClass1(service, new h.a() { // from class: com.igexin.push.core.ServiceManager.2
                @Override // com.igexin.push.g.h.a
                public final void a(boolean z) {
                    com.igexin.c.a.c.a.a(ServiceManager.c, "load encrypt error, report bi result = " + z + " ###########");
                    com.igexin.c.a.c.a.a("ServiceManager|load encrypt error, report bi result = " + z + " ###########", new Object[0]);
                    service.stopSelf();
                }
            }));
            return;
        }
        PushCoreLoader.getInstance().init(service);
        this.f6056a = PushCoreLoader.getInstance().getPushCore();
        if (PushCoreLoader.getInstance().getGtcCore() != null) {
            PushCoreLoader.getInstance().getGtcCore().start(service);
        }
        IPushCore iPushCore = this.f6056a;
        if (iPushCore != null) {
            iPushCore.start(service);
        }
    }

    public static void a(Context context) {
        b = context.getApplicationContext();
    }

    public final void a(final Context context, final Intent intent) {
        try {
            Context applicationContext = context.getApplicationContext();
            b = applicationContext;
            GtcProvider.setContext(applicationContext);
            final long currentTimeMillis = System.currentTimeMillis();
            com.igexin.b.a.a().a("gd").execute(new Runnable() { // from class: com.igexin.push.core.ServiceManager.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.igexin.push.g.k.a(ServiceManager.b)) {
                        return;
                    }
                    Intent intent2 = intent;
                    if (intent2 != null && intent2.getExtras() != null) {
                        try {
                            Bundle extras = intent.getExtras();
                            IBinder binder = extras.getBinder(br.f.L);
                            if (binder != null) {
                                new com.igexin.a.b(binder).a(new Bundle());
                                extras.remove(br.f.L);
                            }
                        } catch (Throwable th) {
                            com.igexin.c.a.c.a.a(th);
                        }
                    }
                    long a2 = com.igexin.push.core.d.d.a().a(com.igexin.push.core.d.d.b, 0);
                    long a3 = com.igexin.push.core.d.d.a().a(com.igexin.push.core.d.d.c, 0);
                    boolean z = (a2 == 0 || a3 == 0 || a3 >= a2) ? false : true;
                    if (a2 != 0 && currentTimeMillis - a2 < 5000) {
                        z = true;
                    }
                    Context context2 = context;
                    com.igexin.push.core.a.b.d();
                    Intent intent3 = new Intent(context2, (Class<?>) com.igexin.push.core.a.b.a(context));
                    Intent intent4 = intent;
                    if (intent4 != null && intent4.hasExtra("action") && intent.hasExtra("isSlave")) {
                        intent3.putExtra("action", intent.getStringExtra("action"));
                        intent3.putExtra("isSlave", intent.getBooleanExtra("isSlave", false));
                        if (intent.hasExtra("op_app")) {
                            intent3.putExtra("op_app", intent.getStringExtra("op_app"));
                        }
                    }
                    Intent intent5 = intent;
                    if (intent5 != null && intent5.hasExtra("pkg")) {
                        intent3.putExtra("pkg", intent.getStringExtra("pkg"));
                    }
                    intent3.putExtra("isGuard", true);
                    intent3.putExtra("isGuardForce", z);
                    ServiceManager.this.b(context, intent3);
                    com.igexin.c.a.c.a.a("ServiceManager|start PushService from da", new Object[0]);
                }
            });
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(th);
        }
    }
}
