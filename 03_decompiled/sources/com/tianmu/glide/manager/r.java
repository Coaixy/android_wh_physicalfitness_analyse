package com.tianmu.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.igexin.sdk.PushConsts;
import com.tianmu.e.w.f;
import com.tianmu.glide.manager.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class r {
    private static volatile r d;

    /* renamed from: a, reason: collision with root package name */
    private final c f11142a;

    @GuardedBy("this")
    final Set<b.a> b = new HashSet();

    @GuardedBy("this")
    private boolean c;

    public class a implements f.b<ConnectivityManager> {

        /* renamed from: a, reason: collision with root package name */
        final Context f11143a;

        public a(r rVar, Context context) {
            this.f11143a = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.w.f.b
        public ConnectivityManager a() {
            return (ConnectivityManager) this.f11143a.getSystemService("connectivity");
        }
    }

    public class b implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final r f11144a;

        public b(r rVar) {
            this.f11144a = rVar;
        }

        @Override // com.tianmu.glide.manager.b.a
        public void a(boolean z) {
            ArrayList arrayList;
            com.tianmu.e.w.l.a();
            synchronized (this.f11144a) {
                arrayList = new ArrayList(this.f11144a.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b.a) it.next()).a(z);
            }
        }
    }

    public interface c {
        void a();

        boolean b();
    }

    @RequiresApi(24)
    public static final class d implements c {

        /* renamed from: a, reason: collision with root package name */
        boolean f11145a;
        final b.a b;
        private final f.b<ConnectivityManager> c;
        private final ConnectivityManager.NetworkCallback d = new a(this);

        public class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: a, reason: collision with root package name */
            final d f11146a;

            /* renamed from: com.tianmu.glide.manager.r$d$a$a, reason: collision with other inner class name */
            public class RunnableC1134a implements Runnable {

                /* renamed from: a, reason: collision with root package name */
                final boolean f11147a;
                final a b;

                public RunnableC1134a(a aVar, boolean z) {
                    this.b = aVar;
                    this.f11147a = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.b.a(this.f11147a);
                }
            }

            public a(d dVar) {
                this.f11146a = dVar;
            }

            private void b(boolean z) {
                com.tianmu.e.w.l.a(new RunnableC1134a(this, z));
            }

            public void a(boolean z) {
                com.tianmu.e.w.l.a();
                d dVar = this.f11146a;
                boolean z2 = dVar.f11145a;
                dVar.f11145a = z;
                if (z2 != z) {
                    dVar.b.a(z);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                b(false);
            }
        }

        public d(f.b<ConnectivityManager> bVar, b.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // com.tianmu.glide.manager.r.c
        public void a() {
            this.c.a().unregisterNetworkCallback(this.d);
        }

        @Override // com.tianmu.glide.manager.r.c
        @SuppressLint({"MissingPermission"})
        public boolean b() {
            this.f11145a = this.c.a().getActiveNetwork() != null;
            try {
                this.c.a().registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException unused) {
                return false;
            }
        }
    }

    public static final class e implements c {
        static final Executor g = AsyncTask.SERIAL_EXECUTOR;

        /* renamed from: a, reason: collision with root package name */
        final Context f11148a;
        final b.a b;
        private final f.b<ConnectivityManager> c;
        volatile boolean d;
        volatile boolean e;
        final BroadcastReceiver f = new a(this);

        public class a extends BroadcastReceiver {

            /* renamed from: a, reason: collision with root package name */
            final e f11149a;

            public a(e eVar) {
                this.f11149a = eVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NonNull Context context, Intent intent) {
                this.f11149a.d();
            }
        }

        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final e f11150a;

            public b(e eVar) {
                this.f11150a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = this.f11150a;
                eVar.d = eVar.c();
                try {
                    e eVar2 = this.f11150a;
                    eVar2.f11148a.registerReceiver(eVar2.f, new IntentFilter(PushConsts.ACTION_BROADCAST_NETWORK_CHANGE));
                    this.f11150a.e = true;
                } catch (SecurityException unused) {
                    this.f11150a.e = false;
                }
            }
        }

        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final e f11151a;

            public c(e eVar) {
                this.f11151a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f11151a.e) {
                    e eVar = this.f11151a;
                    eVar.e = false;
                    eVar.f11148a.unregisterReceiver(eVar.f);
                }
            }
        }

        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final e f11152a;

            public d(e eVar) {
                this.f11152a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z = this.f11152a.d;
                e eVar = this.f11152a;
                eVar.d = eVar.c();
                if (z != this.f11152a.d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("connectivity changed, isConnected: ");
                        sb.append(this.f11152a.d);
                    }
                    e eVar2 = this.f11152a;
                    eVar2.a(eVar2.d);
                }
            }
        }

        /* renamed from: com.tianmu.glide.manager.r$e$e, reason: collision with other inner class name */
        public class RunnableC1135e implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final boolean f11153a;
            final e b;

            public RunnableC1135e(e eVar, boolean z) {
                this.b = eVar;
                this.f11153a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.b.a(this.f11153a);
            }
        }

        public e(Context context, f.b<ConnectivityManager> bVar, b.a aVar) {
            this.f11148a = context.getApplicationContext();
            this.c = bVar;
            this.b = aVar;
        }

        @Override // com.tianmu.glide.manager.r.c
        public void a() {
            g.execute(new c(this));
        }

        @Override // com.tianmu.glide.manager.r.c
        public boolean b() {
            g.execute(new b(this));
            return true;
        }

        @SuppressLint({"MissingPermission"})
        public boolean c() {
            try {
                NetworkInfo activeNetworkInfo = this.c.a().getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    if (activeNetworkInfo.isConnected()) {
                        return true;
                    }
                }
                return false;
            } catch (RuntimeException unused) {
                return true;
            }
        }

        public void d() {
            g.execute(new d(this));
        }

        public void a(boolean z) {
            com.tianmu.e.w.l.a(new RunnableC1135e(this, z));
        }
    }

    private r(@NonNull Context context) {
        this.f11142a = new d(com.tianmu.e.w.f.a(new a(this, context)), new b(this));
    }

    public static r a(@NonNull Context context) {
        if (d == null) {
            synchronized (r.class) {
                try {
                    if (d == null) {
                        d = new r(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    @GuardedBy("this")
    private void b() {
        if (this.c && this.b.isEmpty()) {
            this.f11142a.a();
            this.c = false;
        }
    }

    @GuardedBy("this")
    private void a() {
        if (this.c || this.b.isEmpty()) {
            return;
        }
        this.c = this.f11142a.b();
    }

    public void b(b.a aVar) {
        synchronized (this) {
            this.b.remove(aVar);
            b();
        }
    }

    public void a(b.a aVar) {
        synchronized (this) {
            this.b.add(aVar);
            a();
        }
    }
}
