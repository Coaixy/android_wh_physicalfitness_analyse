package com.kwad.library.solder.lib;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.a.f;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.ext.b;
import com.kwad.library.solder.lib.ext.c;
import com.kwad.sdk.utils.by;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {
    private static volatile i aDS;
    private static Map<String, Integer> aDU = new ConcurrentHashMap(8);

    @Nullable
    private static a aDV;
    private e aDT;
    private volatile boolean mHasInit = false;

    public interface a {
        boolean DS();

        void b(String str, File file);

        void f(String str, Throwable th);

        int getCorePoolSize();

        int getMaxRetryCount();
    }

    private i() {
    }

    public static i DP() {
        if (aDS == null) {
            synchronized (i.class) {
                try {
                    if (aDS == null) {
                        aDS = new i();
                    }
                } finally {
                }
            }
        }
        return aDS;
    }

    private static ExecutorService cV(int i) {
        return new ThreadPoolExecutor(i, 3, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwad.library.solder.lib.i.1
            private final AtomicInteger poolNumber = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                try {
                    String name = thread.getName();
                    thread.setName(name + "-");
                    i.aDU.put(name, 1);
                } catch (Throwable th) {
                    com.kwad.library.solder.lib.a.e("Sodler", Log.getStackTraceString(th));
                }
                return thread;
            }
        });
    }

    public static boolean cy(String str) {
        try {
            Map<String, Integer> map = aDU;
            if (map != null) {
                return map.containsKey(str);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized void init(Context context) {
        try {
            if (this.mHasInit) {
                return;
            }
            c.a cG = new c.a().cG("sodler");
            a aVar = aDV;
            c.a bz = cG.cY(aVar != null ? aVar.getMaxRetryCount() : 1).bz(false);
            a aVar2 = aDV;
            c.a bA = bz.bA(aVar2 != null && aVar2.DS());
            a aVar3 = aDV;
            c.a a2 = bA.a(cV(aVar3 != null ? aVar3.getCorePoolSize() : 0));
            a aVar4 = aDV;
            com.kwad.library.solder.lib.ext.c Ev = a2.cZ(aVar4 != null ? aVar4.getCorePoolSize() : 0).Ev();
            d dVar = new d(context);
            c cVar = new c(context, Ev);
            f fVar = new f(context);
            fVar.a(new f.a() { // from class: com.kwad.library.solder.lib.i.2
                @Override // com.kwad.library.solder.lib.a.f.a
                public final void a(com.kwad.library.solder.lib.a.e eVar, File file) {
                    if (i.aDV != null) {
                        try {
                            eVar.getDownloadUrl();
                            file.getAbsolutePath();
                            i.aDV.b(eVar.getDownloadUrl(), file);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            i.aDV.f(eVar.getDownloadUrl(), th);
                            throw new PluginError.UpdateError(th.getMessage(), 2010);
                        }
                    }
                }
            });
            this.aDT = new e(dVar, fVar, cVar, Ev, new com.kwad.library.solder.lib.ext.a());
            this.mHasInit = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final com.kwad.library.solder.lib.ext.c DJ() {
        if (this.mHasInit) {
            return this.aDT.DJ();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    public final void o(Context context, final String str) {
        if (!this.mHasInit && context != null) {
            init(context);
        }
        if (DJ() == null || DJ().Et() == null) {
            return;
        }
        DJ().Et().execute(new Runnable() { // from class: com.kwad.library.solder.lib.i.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    i.this.aDT.DM().cu(str);
                } catch (Throwable th) {
                    Log.getStackTraceString(th);
                }
            }
        });
    }

    @Nullable
    public final com.kwad.library.solder.lib.a.a p(Context context, String str) {
        if (!this.mHasInit && context != null) {
            init(context);
        }
        e eVar = this.aDT;
        if (eVar != null) {
            return eVar.DK().cw(str);
        }
        return null;
    }

    public static void a(a aVar) {
        aDV = aVar;
    }

    public final <P extends com.kwad.library.solder.lib.a.a, R extends com.kwad.library.solder.lib.a.e<P>> void a(Context context, @NonNull R r, com.kwad.library.solder.lib.ext.b<P, R> bVar) {
        init(context);
        r.cX(this.aDT.DJ().getRetryCount());
        r.a(new b<P, R>(bVar, new b.C0770b()) { // from class: com.kwad.library.solder.lib.i.3
            /* JADX WARN: Incorrect types in method signature: (TR;Lcom/kwad/library/solder/lib/ext/PluginError;)V */
            @Override // com.kwad.library.solder.lib.b, com.kwad.library.solder.lib.ext.b
            public final void a(final com.kwad.library.solder.lib.a.e eVar, PluginError pluginError) {
                super.a((AnonymousClass3<P, R>) eVar, pluginError);
                com.kwad.library.solder.lib.a.e("Sodler", "load failed:" + pluginError.getCode() + ":" + pluginError.getMessage());
                i.this.aDT.i(eVar);
                by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.library.solder.lib.i.3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (eVar.DZ()) {
                            i.this.aDT.a(eVar, 16);
                        }
                    }
                }, eVar.DY() instanceof PluginError.UpdateError ? 1000L : 0L);
            }
        });
        this.aDT.a(r, 16);
    }
}
