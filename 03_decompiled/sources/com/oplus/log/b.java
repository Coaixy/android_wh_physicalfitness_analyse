package com.oplus.log;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.oplus.log.c;
import com.oplus.log.core.c;
import com.oplus.log.d.i;
import com.oplus.log.g.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static boolean i = false;
    private static boolean k = false;

    /* renamed from: a, reason: collision with root package name */
    private com.oplus.log.g.c f7117a;
    private com.oplus.log.a.b b;
    private f c;
    private com.oplus.log.b.a d;
    private com.oplus.log.b.a.b e;
    private com.oplus.log.b.a.d f;
    private com.oplus.log.f.d g;
    private Context h;
    private com.oplus.log.core.c j;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private c f7118a = new c();

        public a a(int i) {
            this.f7118a.a(i);
            return this;
        }

        public a b(int i) {
            this.f7118a.b(i);
            return this;
        }

        public a c(int i) {
            this.f7118a.c(i);
            return this;
        }

        public a d(String str) {
            this.f7118a.e(str);
            return this;
        }

        public a e(String str) {
            com.oplus.log.d.b.f7146a = str;
            return this;
        }

        public a a(c.a aVar) {
            this.f7118a.a(aVar);
            return this;
        }

        public a b(String str) {
            this.f7118a.c(str);
            return this;
        }

        public a c(String str) {
            this.f7118a.b(str);
            this.f7118a.d(str);
            return this;
        }

        public a a(c.b bVar) {
            this.f7118a.a(bVar);
            return this;
        }

        public a a(com.oplus.log.g.a aVar) {
            this.f7118a.a(aVar);
            return this;
        }

        public a a(String str) {
            this.f7118a.a(str);
            return this;
        }

        public b a(Context context) {
            if (TextUtils.isEmpty(this.f7118a.e()) || context == null || context.getFilesDir() == null) {
                return null;
            }
            String d = this.f7118a.d();
            if (d == null || d.isEmpty()) {
                this.f7118a.c(a(context, context.getFilesDir().getAbsolutePath()));
            } else {
                this.f7118a.c(a(context, d));
            }
            b bVar = new b();
            bVar.a(context, this.f7118a);
            return bVar;
        }

        private String a(Context context, String str) {
            String str2;
            if (com.oplus.log.d.b.f7146a.isEmpty()) {
                if (TextUtils.isEmpty(i.f7152a)) {
                    int myPid = Process.myPid();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                    String str3 = null;
                    if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (next.pid == myPid) {
                                str3 = next.processName;
                                break;
                            }
                        }
                    }
                    i.f7152a = str3;
                }
                str2 = i.f7152a;
            } else {
                str2 = com.oplus.log.d.b.f7146a;
            }
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            return str + "/" + str2 + "/";
        }
    }

    private b() {
    }

    public static boolean c() {
        return i;
    }

    public static boolean d() {
        return k;
    }

    public static a e() {
        return new a();
    }

    private void f() {
        com.oplus.log.b.a aVar = new com.oplus.log.b.a();
        this.d = aVar;
        Context context = this.h;
        com.oplus.log.f.d dVar = this.g;
        if (context != null) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(aVar.b);
            ArrayList arrayList = new ArrayList();
            aVar.f7119a = arrayList;
            arrayList.add(new com.oplus.log.b.a.a(dVar));
        }
        if (this.e == null) {
            com.oplus.log.b.a.b bVar = new com.oplus.log.b.a.b(this.g);
            this.e = bVar;
            bVar.a(this.h);
        }
        com.oplus.log.b.a.d dVar2 = new com.oplus.log.b.a.d(this.g);
        this.f = dVar2;
        dVar2.a(this.h);
        new com.oplus.log.b.a.e(this.g).a(this.h);
    }

    private void g() {
        com.oplus.log.b.a.d dVar = this.f;
        if (dVar != null) {
            try {
                this.h.unregisterReceiver(dVar);
            } catch (Exception e) {
                if (c()) {
                    e.printStackTrace();
                }
            }
            this.f = null;
        }
        com.oplus.log.b.a aVar = this.d;
        if (aVar != null) {
            Context context = this.h;
            if (context != null) {
                ((Application) context.getApplicationContext()).unregisterActivityLifecycleCallbacks(aVar.b);
            }
            this.d = null;
        }
        this.h = null;
    }

    public final com.oplus.log.a a() {
        f fVar = this.c;
        return fVar != null ? fVar : new f(null);
    }

    public final void b() {
        this.f7117a = null;
        this.c = null;
        this.g = null;
        g();
        this.b = null;
    }

    public final void a(int i2) {
        f fVar = this.c;
        if (fVar != null) {
            fVar.a(i2);
        }
    }

    public final void b(int i2) {
        f fVar = this.c;
        if (fVar != null) {
            fVar.b(i2);
        }
    }

    public static void b(boolean z) {
        i = z;
    }

    public final void a(Context context, c cVar) {
        if (cVar == null) {
            cVar = new c();
        }
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            this.h = applicationContext;
            com.oplus.log.d.b.a(applicationContext);
        }
        c.a aVar = new c.a();
        aVar.f7133a = cVar.d();
        aVar.b = cVar.e();
        c.a a2 = aVar.a(cVar.j());
        a2.h = cVar.g();
        a2.e = "0123456789012345".getBytes();
        a2.f = "0123456789012345".getBytes();
        com.oplus.log.core.c a3 = a2.a();
        this.j = a3;
        com.oplus.log.a.b bVar = new com.oplus.log.a.b(a3);
        this.b = bVar;
        f fVar = new f(bVar);
        this.c = fVar;
        fVar.a(cVar.h());
        this.c.b(cVar.i());
        com.oplus.log.g.c cVar2 = new com.oplus.log.g.c(cVar);
        this.f7117a = cVar2;
        cVar2.a(this.b);
        this.g = new com.oplus.log.f.c(this.b);
        this.c.a("NearX-HLog", "sdk version : 4.0.6");
        f();
    }

    public final void a(c.g gVar) {
        com.oplus.log.g.c cVar = this.f7117a;
        if (cVar != null) {
            cVar.a(gVar);
        }
    }

    public final void a(String str, String str2, long j, long j2, boolean z, String str3) {
        if (this.f7117a != null) {
            this.f7117a.a(new c.C0839c(str, j, j2, z, str2, str3), 0);
        }
    }

    public final void a(String str, String str2, c.e eVar) {
        com.oplus.log.g.c cVar = this.f7117a;
        if (cVar != null) {
            cVar.a(str, str2, eVar);
        }
    }

    public final void a(boolean z) {
        com.oplus.log.a.b bVar = this.b;
        if (bVar != null) {
            if (z) {
                bVar.a();
            } else {
                bVar.a(null);
            }
        }
    }
}
