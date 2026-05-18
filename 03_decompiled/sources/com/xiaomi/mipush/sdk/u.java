package com.xiaomi.mipush.sdk;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.av;
import com.xiaomi.push.ax;
import com.xiaomi.push.bb;
import com.xiaomi.push.ct;
import com.xiaomi.push.du;
import com.xiaomi.push.gg;
import com.xiaomi.push.gh;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import com.xiaomi.push.gq;
import com.xiaomi.push.gt;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hg;
import com.xiaomi.push.hm;
import com.xiaomi.push.hq;
import com.xiaomi.push.hr;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.ap;
import com.xiaomi.push.service.g;
import com.yfanads.android.qapp.Val;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static u f11833a = null;

    /* renamed from: a, reason: collision with other field name */
    private static final ArrayList<a> f107a = new ArrayList<>();
    private static boolean b = false;

    /* renamed from: a, reason: collision with other field name */
    private long f108a;

    /* renamed from: a, reason: collision with other field name */
    private Context f109a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f111a;

    /* renamed from: a, reason: collision with other field name */
    private Messenger f112a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f116a;

    /* renamed from: a, reason: collision with other field name */
    private List<Message> f115a = new ArrayList();
    private boolean c = false;

    /* renamed from: b, reason: collision with other field name */
    private String f117b = null;

    /* renamed from: a, reason: collision with other field name */
    private Intent f110a = null;

    /* renamed from: a, reason: collision with other field name */
    private Integer f113a = null;

    /* renamed from: a, reason: collision with other field name */
    private String f114a = null;

    /* renamed from: com.xiaomi.mipush.sdk.u$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11838a;

        static {
            int[] iArr = new int[v.values().length];
            f11838a = iArr;
            try {
                iArr[v.DISABLE_PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11838a[v.ENABLE_PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11838a[v.UPLOAD_HUAWEI_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11838a[v.UPLOAD_FCM_TOKEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11838a[v.UPLOAD_COS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11838a[v.UPLOAD_FTOS_TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class a<T extends hr<T, ?>> {

        /* renamed from: a, reason: collision with root package name */
        gg f11839a;

        /* renamed from: a, reason: collision with other field name */
        T f118a;

        /* renamed from: a, reason: collision with other field name */
        boolean f119a;
    }

    private u(Context context) {
        this.f116a = false;
        this.f111a = null;
        this.f109a = context.getApplicationContext();
        this.f116a = m196c();
        b = m197d();
        this.f111a = new Handler(Looper.getMainLooper()) { // from class: com.xiaomi.mipush.sdk.u.1
            @Override // android.os.Handler
            public void dispatchMessage(Message message) {
                HashMap<String, String> m177a;
                u uVar;
                u uVar2;
                if (message.what != 19) {
                    return;
                }
                String str = (String) message.obj;
                int i = message.arg1;
                synchronized (p.class) {
                    try {
                        if (p.a(u.this.f109a).m188a(str)) {
                            if (p.a(u.this.f109a).a(str) < 10) {
                                String string = message.getData() != null ? message.getData().getString("third_sync_reason") : "";
                                v vVar = v.DISABLE_PUSH;
                                if (vVar.ordinal() == i && "syncing".equals(p.a(u.this.f109a).a(vVar))) {
                                    uVar2 = u.this;
                                } else {
                                    vVar = v.ENABLE_PUSH;
                                    if (vVar.ordinal() == i && "syncing".equals(p.a(u.this.f109a).a(vVar))) {
                                        uVar2 = u.this;
                                    } else {
                                        v vVar2 = v.UPLOAD_HUAWEI_TOKEN;
                                        if (vVar2.ordinal() == i && "syncing".equals(p.a(u.this.f109a).a(vVar2))) {
                                            m177a = f.m177a(u.this.f109a, d.ASSEMBLE_PUSH_HUAWEI);
                                            m177a.put("third_sync_reason", string);
                                            uVar = u.this;
                                        } else {
                                            v vVar3 = v.UPLOAD_FCM_TOKEN;
                                            if (vVar3.ordinal() == i && "syncing".equals(p.a(u.this.f109a).a(vVar3))) {
                                                u uVar3 = u.this;
                                                uVar3.a(str, vVar3, false, f.m177a(uVar3.f109a, d.ASSEMBLE_PUSH_FCM));
                                            } else {
                                                vVar2 = v.UPLOAD_COS_TOKEN;
                                                if (vVar2.ordinal() == i && "syncing".equals(p.a(u.this.f109a).a(vVar2))) {
                                                    m177a = f.m177a(u.this.f109a, d.ASSEMBLE_PUSH_COS);
                                                    m177a.put("third_sync_reason", string);
                                                    uVar = u.this;
                                                } else {
                                                    vVar2 = v.UPLOAD_FTOS_TOKEN;
                                                    if (vVar2.ordinal() == i && "syncing".equals(p.a(u.this.f109a).a(vVar2))) {
                                                        m177a = f.m177a(u.this.f109a, d.ASSEMBLE_PUSH_FTOS);
                                                        m177a.put("third_sync_reason", string);
                                                        uVar = u.this;
                                                    }
                                                }
                                            }
                                            p.a(u.this.f109a).b(str);
                                        }
                                        uVar.a(str, vVar2, false, m177a);
                                        p.a(u.this.f109a).b(str);
                                    }
                                }
                                uVar2.a(str, vVar, true, (HashMap<String, String>) null);
                                p.a(u.this.f109a).b(str);
                            } else {
                                p.a(u.this.f109a).c(str);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        if (com.xiaomi.push.j.m708a(context)) {
            com.xiaomi.push.service.g.a(new g.b() { // from class: com.xiaomi.mipush.sdk.u.2
            });
        }
        Intent b2 = b();
        if (b2 != null) {
            b(b2);
        }
    }

    private synchronized int a() {
        return this.f109a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f109a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private Intent c() {
        if (m203a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui china channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f109a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m194a());
        intent.putExtra("mipush_app_package", packageName);
        h();
        return intent;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f109a.getPackageName();
        i();
        intent.setComponent(new ComponentName(this.f109a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    private void g() {
        this.f108a = SystemClock.elapsedRealtime();
    }

    private void h() {
        try {
            PackageManager packageManager = this.f109a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f109a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void i() {
        try {
            PackageManager packageManager = this.f109a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f109a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    public void f() {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        m191a.putExtra(an.G, this.f109a.getPackageName());
        m191a.putExtra(an.L, bb.b(this.f109a.getPackageName()));
        c(m191a);
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m199a() {
        return this.f108a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m205b() {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        c(m191a);
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m207c() {
        if (this.f110a != null) {
            g();
            c(this.f110a);
            this.f110a = null;
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m208d() {
        ArrayList<a> arrayList = f107a;
        synchronized (arrayList) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                a next = it.next();
                a(next.f118a, next.f11839a, next.f119a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f107a.clear();
        }
    }

    /* renamed from: e, reason: collision with other method in class */
    public void m209e() {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.CLEAR_HEADSUPNOTIFICATION");
        Application application = (Application) ax.a(Val.AT, "currentApplication", new Object[0]);
        String packageName = (application == null || application.getApplicationContext() == null) ? null : application.getApplicationContext().getPackageName();
        String packageName2 = this.f109a.getPackageName();
        if (TextUtils.isEmpty(packageName) || packageName.equals(packageName2)) {
            packageName = packageName2;
        } else {
            com.xiaomi.channel.commonutils.logger.b.m131a("application package name: " + packageName + ", not equals context package name: " + packageName2);
        }
        m191a.putExtra(an.G, packageName);
        c(m191a);
    }

    private synchronized void c(int i) {
        this.f109a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private synchronized void d(Intent intent) {
        try {
            if (this.c) {
                Message a2 = a(intent);
                if (this.f115a.size() >= 50) {
                    this.f115a.remove(0);
                }
                this.f115a.add(a2);
                return;
            }
            if (this.f112a == null) {
                this.f109a.bindService(intent, new ServiceConnection() { // from class: com.xiaomi.mipush.sdk.u.4
                    @Override // android.content.ServiceConnection
                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        synchronized (u.this) {
                            u.this.f112a = new Messenger(iBinder);
                            u.this.c = false;
                            Iterator it = u.this.f115a.iterator();
                            while (it.hasNext()) {
                                try {
                                    u.this.f112a.send((Message) it.next());
                                } catch (RemoteException e) {
                                    com.xiaomi.channel.commonutils.logger.b.a(e);
                                }
                            }
                            u.this.f115a.clear();
                        }
                    }

                    @Override // android.content.ServiceConnection
                    public void onServiceDisconnected(ComponentName componentName) {
                        u.this.f112a = null;
                        u.this.c = false;
                    }
                }, 1);
                this.c = true;
                this.f115a.clear();
                this.f115a.add(a(intent));
                return;
            }
            try {
                this.f112a.send(a(intent));
            } catch (RemoteException unused) {
                this.f112a = null;
                this.c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: e, reason: collision with other method in class */
    private boolean m198e() {
        String packageName = this.f109a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f109a.getApplicationInfo().flags & 1) != 0;
    }

    public void b(int i) {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        m191a.putExtra(an.G, this.f109a.getPackageName());
        m191a.putExtra(an.J, i);
        m191a.putExtra(an.L, bb.b(this.f109a.getPackageName() + i));
        c(m191a);
    }

    /* renamed from: a, reason: collision with other method in class */
    private Intent m191a() {
        return (!m203a() || "com.xiaomi.xmsf".equals(this.f109a.getPackageName())) ? e() : d();
    }

    private void b(Intent intent) {
        try {
            if (com.xiaomi.push.j.m707a()) {
                this.f109a.startService(intent);
            } else {
                d(intent);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    private void c(Intent intent) {
        ah a2 = ah.a(this.f109a);
        int a3 = gl.ServiceBootMode.a();
        gh ghVar = gh.START;
        int a4 = a2.a(a3, ghVar.a());
        int a5 = a();
        gh ghVar2 = gh.BIND;
        boolean z = a4 == ghVar2.a() && b;
        int a6 = z ? ghVar2.a() : ghVar.a();
        if (a6 != a5) {
            m204a(a6);
        }
        if (z) {
            d(intent);
        } else {
            b(intent);
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    private boolean m197d() {
        if (m203a()) {
            try {
                return this.f109a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private Message a(Intent intent) {
        Message obtain = Message.obtain();
        obtain.what = 17;
        obtain.obj = intent;
        return obtain;
    }

    /* renamed from: c, reason: collision with other method in class */
    private boolean m196c() {
        try {
            PackageInfo packageInfo = this.f109a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m206b() {
        if (!m203a() || !m198e()) {
            return true;
        }
        if (this.f113a == null) {
            Integer valueOf = Integer.valueOf(ap.a(this.f109a).a());
            this.f113a = valueOf;
            if (valueOf.intValue() == 0) {
                this.f109a.getContentResolver().registerContentObserver(ap.a(this.f109a).m784a(), false, new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.xiaomi.mipush.sdk.u.3
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        u uVar = u.this;
                        uVar.f113a = Integer.valueOf(ap.a(uVar.f109a).a());
                        if (u.this.f113a.intValue() != 0) {
                            u.this.f109a.getContentResolver().unregisterContentObserver(this);
                            if (av.m234a(u.this.f109a)) {
                                u.this.m207c();
                            }
                        }
                    }
                });
            }
        }
        return this.f113a.intValue() != 0;
    }

    public static synchronized u a(Context context) {
        u uVar;
        synchronized (u.class) {
            try {
                if (f11833a == null) {
                    f11833a = new u(context);
                }
                uVar = f11833a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    private String m194a() {
        String str = this.f117b;
        if (str != null) {
            return str;
        }
        try {
            if (this.f109a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106) {
                this.f117b = "com.xiaomi.push.service.XMPushService";
                return "com.xiaomi.push.service.XMPushService";
            }
        } catch (Exception unused) {
        }
        this.f117b = "com.xiaomi.xmsf.push.service.XMPushService";
        return "com.xiaomi.xmsf.push.service.XMPushService";
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m200a() {
        b(m191a());
    }

    public void a(int i) {
        a(i, 0);
    }

    public void a(int i, int i2) {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        m191a.putExtra(an.G, this.f109a.getPackageName());
        m191a.putExtra(an.H, i);
        m191a.putExtra(an.I, i2);
        c(m191a);
    }

    public void a(int i, String str) {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.thirdparty");
        m191a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        m191a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        b(m191a);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m201a(Context context) {
        if (com.xiaomi.push.j.m707a()) {
            return;
        }
        q a2 = h.a(context);
        if (q.HUAWEI.equals(a2)) {
            a((String) null, v.UPLOAD_HUAWEI_TOKEN, d.ASSEMBLE_PUSH_HUAWEI, "update");
        }
        if (q.OPPO.equals(a2)) {
            a((String) null, v.UPLOAD_COS_TOKEN, d.ASSEMBLE_PUSH_COS, "update");
        }
        if (q.VIVO.equals(a2)) {
            a((String) null, v.UPLOAD_FTOS_TOKEN, d.ASSEMBLE_PUSH_FTOS, "update");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m202a(Intent intent) {
        intent.fillIn(m191a(), 24);
        c(intent);
    }

    public final void a(gk gkVar) {
        Intent m191a = m191a();
        byte[] a2 = hq.a(gkVar);
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        m191a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        m191a.putExtra("mipush_payload", a2);
        b(m191a);
    }

    public final void a(hg hgVar, boolean z) {
        du.a(this.f109a.getApplicationContext()).a(this.f109a.getPackageName(), "E100003", hgVar.a(), 6001, null);
        this.f110a = null;
        b.m158a(this.f109a).f82a = hgVar.a();
        Intent m191a = m191a();
        byte[] a2 = hq.a(r.a(this.f109a, hgVar, gg.Registration));
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("register fail, because msgBytes is null.");
            return;
        }
        m191a.setAction("com.xiaomi.mipush.REGISTER_APP");
        m191a.putExtra("mipush_app_id", b.m158a(this.f109a).m159a());
        m191a.putExtra("mipush_payload", a2);
        m191a.putExtra("mipush_session", this.f114a);
        m191a.putExtra("mipush_env_chanage", z);
        m191a.putExtra("mipush_env_type", b.m158a(this.f109a).a());
        if (!av.m234a(this.f109a) || !m206b()) {
            this.f110a = m191a;
        } else {
            g();
            c(m191a);
        }
    }

    public final void a(hm hmVar) {
        byte[] a2 = hq.a(r.a(this.f109a, hmVar, gg.UnRegistration));
        if (a2 == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        m191a.putExtra("mipush_app_id", b.m158a(this.f109a).m159a());
        m191a.putExtra("mipush_payload", a2);
        c(m191a);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, gt gtVar) {
        a((u) t, ggVar, !ggVar.equals(gg.Registration), gtVar);
    }

    public <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z) {
        a aVar = new a();
        aVar.f118a = t;
        aVar.f11839a = ggVar;
        aVar.f119a = z;
        ArrayList<a> arrayList = f107a;
        synchronized (arrayList) {
            try {
                arrayList.add(aVar);
                if (arrayList.size() > 10) {
                    arrayList.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, gt gtVar) {
        a(t, ggVar, z, true, gtVar, true);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, gt gtVar, boolean z2) {
        a(t, ggVar, z, true, gtVar, z2);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3) {
        a(t, ggVar, z, z2, gtVar, z3, this.f109a.getPackageName(), b.m158a(this.f109a).m159a());
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2) {
        a(t, ggVar, z, z2, gtVar, z3, str, str2, true);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2, boolean z4) {
        a(t, ggVar, z, z2, gtVar, z3, str, str2, z4, true);
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2, boolean z4, boolean z5) {
        a(t, ggVar, z, z2, gtVar, z3, str, str2, z4, z5, "com.xiaomi.mipush.SEND_MESSAGE");
    }

    public final <T extends hr<T, ?>> void a(T t, gg ggVar, boolean z, boolean z2, gt gtVar, boolean z3, String str, String str2, boolean z4, boolean z5, String str3) {
        if (z5 && !b.m158a(this.f109a).m167c()) {
            if (z2) {
                a((u) t, ggVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m131a("drop the message before initialization.");
                return;
            }
        }
        hc a2 = z4 ? r.a(this.f109a, t, ggVar, z, str, str2) : r.b(this.f109a, t, ggVar, z, str, str2);
        if (gtVar != null) {
            a2.a(gtVar);
        }
        byte[] a3 = hq.a(a2);
        if (a3 == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("send message fail, because msgBytes is null.");
            return;
        }
        ct.a(this.f109a.getPackageName(), this.f109a, t, ggVar, a3.length);
        Intent m191a = m191a();
        m191a.setAction(str3);
        m191a.putExtra("mipush_payload", a3);
        m191a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        c(m191a);
    }

    public final void a(String str, v vVar, d dVar, String str2) {
        p.a(this.f109a).a(vVar, "syncing");
        HashMap<String, String> m177a = f.m177a(this.f109a, dVar);
        m177a.put("third_sync_reason", str2);
        a(str, vVar, false, m177a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, v vVar, boolean z, HashMap<String, String> hashMap) {
        hf hfVar;
        String str2;
        String str3 = str;
        if (b.m158a(this.f109a).m165b() && av.m234a(this.f109a)) {
            hf hfVar2 = new hf();
            hfVar2.a(true);
            Intent m191a = m191a();
            if (TextUtils.isEmpty(str)) {
                str3 = aj.a();
                hfVar2.a(str3);
                hfVar = z ? new hf(str3, true) : null;
                synchronized (p.class) {
                    p.a(this.f109a).m187a(str3);
                }
            } else {
                hfVar2.a(str3);
                hfVar = z ? new hf(str3, true) : null;
            }
            switch (AnonymousClass5.f11838a[vVar.ordinal()]) {
                case 1:
                    gq gqVar = gq.DisablePushMessage;
                    hfVar2.c(gqVar.f569a);
                    hfVar.c(gqVar.f569a);
                    if (hashMap != null) {
                        hfVar2.a(hashMap);
                        hfVar.a(hashMap);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    m191a.setAction(str2);
                    break;
                case 2:
                    gq gqVar2 = gq.EnablePushMessage;
                    hfVar2.c(gqVar2.f569a);
                    hfVar.c(gqVar2.f569a);
                    if (hashMap != null) {
                        hfVar2.a(hashMap);
                        hfVar.a(hashMap);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    m191a.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    hfVar2.c(gq.ThirdPartyRegUpdate.f569a);
                    if (hashMap != null) {
                        hfVar2.a(hashMap);
                        break;
                    }
                    break;
            }
            com.xiaomi.channel.commonutils.logger.b.e("type:" + vVar + ", " + str3);
            hfVar2.b(b.m158a(this.f109a).m159a());
            hfVar2.d(this.f109a.getPackageName());
            gg ggVar = gg.Notification;
            a((u) hfVar2, ggVar, false, (gt) null);
            if (z) {
                hfVar.b(b.m158a(this.f109a).m159a());
                hfVar.d(this.f109a.getPackageName());
                Context context = this.f109a;
                byte[] a2 = hq.a(r.a(context, hfVar, ggVar, false, context.getPackageName(), b.m158a(this.f109a).m159a()));
                if (a2 != null) {
                    ct.a(this.f109a.getPackageName(), this.f109a, hfVar, ggVar, a2.length);
                    m191a.putExtra("mipush_payload", a2);
                    m191a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    m191a.putExtra("mipush_app_id", b.m158a(this.f109a).m159a());
                    m191a.putExtra("mipush_app_token", b.m158a(this.f109a).b());
                    c(m191a);
                }
            }
            Message obtain = Message.obtain();
            obtain.what = 19;
            int ordinal = vVar.ordinal();
            obtain.obj = str3;
            obtain.arg1 = ordinal;
            if (hashMap != null && hashMap.get("third_sync_reason") != null) {
                Bundle bundle = new Bundle();
                bundle.putString("third_sync_reason", hashMap.get("third_sync_reason"));
                obtain.setData(bundle);
            }
            this.f111a.sendMessageDelayed(obtain, 5000L);
        }
    }

    public void a(String str, String str2) {
        Intent m191a = m191a();
        m191a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        m191a.putExtra(an.G, this.f109a.getPackageName());
        m191a.putExtra(an.M, str);
        m191a.putExtra(an.N, str2);
        c(m191a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        v vVar;
        p a2;
        v vVar2;
        if (z) {
            p a3 = p.a(this.f109a);
            vVar = v.DISABLE_PUSH;
            a3.a(vVar, "syncing");
            a2 = p.a(this.f109a);
            vVar2 = v.ENABLE_PUSH;
        } else {
            p a4 = p.a(this.f109a);
            vVar = v.ENABLE_PUSH;
            a4.a(vVar, "syncing");
            a2 = p.a(this.f109a);
            vVar2 = v.DISABLE_PUSH;
        }
        a2.a(vVar2, "");
        a(str, vVar, true, (HashMap<String, String>) null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m203a() {
        return this.f116a && 1 == b.m158a(this.f109a).a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m204a(int i) {
        if (!b.m158a(this.f109a).m165b()) {
            return false;
        }
        c(i);
        hf hfVar = new hf();
        hfVar.a(aj.a());
        hfVar.b(b.m158a(this.f109a).m159a());
        hfVar.d(this.f109a.getPackageName());
        hfVar.c(gq.ClientABTest.f569a);
        HashMap hashMap = new HashMap();
        hfVar.f708a = hashMap;
        hashMap.put("boot_mode", String.valueOf(i));
        a(this.f109a).a((u) hfVar, gg.Notification, false, (gt) null);
        return true;
    }
}
