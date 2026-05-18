package com.kwad.components.core.offline.b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.ext.b;
import com.kwad.library.solder.lib.i;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a<T extends IOfflineCompo<?>> {
    private long JD;
    private String aaQ = "";

    private void aA(final Context context) {
        if (com.kwad.components.core.a.NT.booleanValue()) {
            c.d(getTag(), "init start disableOffline");
            a(context, false, getClass().getClassLoader());
            return;
        }
        com.kwad.library.solder.lib.c.b tu = tu();
        c.d(getTag(), "load component start pluginInfo: " + tu);
        com.kwad.library.solder.a.a.a(context, tu, new b.a() { // from class: com.kwad.components.core.offline.b.a.1
            long aaR;

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            public void b(com.kwad.library.solder.lib.b.a aVar) {
                super.b((AnonymousClass1) aVar);
                c.d(a.this.getTag(), "install component resource start");
                com.kwad.components.core.offline.moitor.a.b(a.this.tx(), a.this.getDuration(), a.this.aaQ);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void a(com.kwad.library.solder.lib.b.a aVar) {
                super.a((AnonymousClass1) aVar);
                c.d(a.this.getTag(), "install component resource success");
                com.kwad.components.core.offline.moitor.a.c(a.this.tx(), a.this.getDuration(), a.this.aaQ);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void e(com.kwad.library.solder.lib.b.a aVar) {
                super.e((AnonymousClass1) aVar);
                this.aaR = SystemClock.elapsedRealtime();
                a.this.aaQ = aVar.Ef() ? "ASSETS" : "NETWORK";
                c.d(a.this.getTag(), "update component resource start");
                com.kwad.components.core.offline.moitor.c.d(a.this.tx(), a.this.getDuration(), a.this.aaQ);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public void c(com.kwad.library.solder.lib.b.a aVar) {
                super.c((AnonymousClass1) aVar);
                c.d(a.this.getTag(), "load component resource start");
                a.this.aaQ = "LOCAL";
                com.kwad.components.core.offline.moitor.a.b(a.this.tx(), a.this.getDuration(), aVar.DW().DJ().Ek());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            public void a(com.kwad.library.solder.lib.b.a aVar, com.kwad.library.b.a aVar2) {
                super.a((AnonymousClass1) aVar, (com.kwad.library.solder.lib.b.a) aVar2);
                c.d(a.this.getTag(), "load component resource success");
                com.kwad.components.core.offline.moitor.a.a(a.this.tx(), a.this.getDuration(), a.this.aaQ);
                a.this.a(context, !"LOCAL".equals(r4.aaQ), aVar2.DF());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void d(com.kwad.library.solder.lib.b.a aVar) {
                super.d((AnonymousClass1) aVar);
                c.d(a.this.getTag(), "update component resource success");
                com.kwad.components.core.offline.moitor.c.a(a.this.tx(), a.this.getDuration(), SystemClock.elapsedRealtime() - this.aaR, a.this.aaQ);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.b.C0770b, com.kwad.library.solder.lib.ext.b
            public void a(com.kwad.library.solder.lib.b.a aVar, PluginError pluginError) {
                super.a((AnonymousClass1) aVar, pluginError);
                if (aVar.getState() == 1) {
                    com.kwad.components.core.offline.moitor.c.b(a.this.tx(), a.this.getDuration(), pluginError.getCode(), a.this.aaQ, pluginError.getMessage());
                }
                com.kwad.components.core.offline.moitor.a.a(a.this.tx(), a.this.getDuration(), pluginError.getCode(), "cmp_load_error " + pluginError.getMessage(), a.this.aaQ);
                c.d(a.this.getTag(), "load component resource failed error: " + pluginError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getDuration() {
        return SystemClock.elapsedRealtime() - this.JD;
    }

    private com.kwad.library.solder.lib.c.b tu() {
        com.kwad.library.solder.lib.c.b bVar = new com.kwad.library.solder.lib.c.b();
        bVar.aEM = ty();
        bVar.enable = true;
        bVar.aEQ = false;
        bVar.aEN = com.kwad.sdk.core.network.idc.a.Mh().eO(tA());
        bVar.version = tz();
        bVar.aEP = tB();
        if (com.kwad.components.core.a.NW.booleanValue()) {
            bVar.aEp = tC();
            bVar.aEq = true;
        }
        if (TextUtils.isEmpty(tB()) || TextUtils.isEmpty(ty()) || TextUtils.isEmpty(tz()) || TextUtils.isEmpty(tA())) {
            com.kwad.components.core.offline.moitor.a.a(tx(), getDuration(), 6001, "buildRemotePlugInfo error", this.aaQ);
        }
        return bVar;
    }

    private void tv() {
        c.d(getTag(), "init component start cost: " + getDuration());
        com.kwad.components.core.offline.moitor.a.d(tx(), getDuration());
    }

    public abstract void a(Context context, boolean z, T t);

    public final void bg(int i) {
        c.d(getTag(), "init component error time: " + getDuration());
        com.kwad.components.core.offline.moitor.a.a(tx(), getDuration(), 5001, "cmp_init_error, errorCode:" + i, this.aaQ);
    }

    public abstract String getTag();

    public final void init(Context context) {
        try {
            if (!isEnabled()) {
                try {
                    c.d(getTag(), "del start");
                    com.kwad.library.solder.a.a.o(context, ty());
                } catch (Throwable unused) {
                }
            } else {
                this.JD = SystemClock.elapsedRealtime();
                com.kwad.components.core.offline.moitor.a.c(tx(), getDuration());
                c.d(getTag(), "init start");
                aA(context);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public abstract boolean isEnabled();

    public abstract String tA();

    public abstract String tB();

    public abstract String tC();

    public abstract String tD();

    public final void tw() {
        c.d(getTag(), "init component success cost: " + getDuration());
        com.kwad.components.core.offline.moitor.a.c(tx(), getDuration(), i.DP().DJ().Ek());
    }

    public abstract String tx();

    public abstract String ty();

    public abstract String tz();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(Context context, boolean z, ClassLoader classLoader) {
        tv();
        String tD = tD();
        try {
            IOfflineCompo iOfflineCompo = (IOfflineCompo) classLoader.loadClass(tD).newInstance();
            c.d(getTag(), "load component instance success: " + iOfflineCompo.getClass().getName() + ", loadFromNet:" + z + ", classLoader:" + classLoader);
            a(context, z, (boolean) iOfflineCompo);
        } catch (Throwable th) {
            com.kwad.components.core.offline.moitor.a.a(tx(), getDuration(), 4005, "loadClass error", this.aaQ);
            c.e(getTag(), "loadClass or instance failed: " + tD, th);
        }
    }
}
