package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.y;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class d implements com.kwad.library.solder.lib.a.c {
    private final ConcurrentHashMap<String, com.kwad.library.solder.lib.a.a> aDF = new ConcurrentHashMap<>();
    private final Context mContext;

    public d(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private synchronized void a(String str, com.kwad.library.solder.lib.a.a aVar) {
        if (aVar != null) {
            if (aVar.isLoaded()) {
                this.aDF.put(str, aVar);
            }
        }
    }

    private static void b(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.cW(7);
        eVar.DW().DN().r(eVar);
    }

    private static void c(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.DW().DN().q(eVar);
    }

    private static void f(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.cW(0);
        eVar.DW().DN().n(eVar);
    }

    private com.kwad.library.solder.lib.a.a h(com.kwad.library.solder.lib.a.e eVar) {
        b(eVar);
        com.kwad.library.solder.lib.a.a a2 = eVar.cF(eVar.Ed()).a(eVar.Ei());
        String DU = a2.DU();
        File file = new File(DU);
        eVar.Ea();
        com.kwad.library.solder.lib.a.d DW = eVar.DW();
        if (!file.exists()) {
            throw new PluginError.LoadError("Apk file not exist.", 3001);
        }
        String Ea = eVar.Ea();
        String version = eVar.getVersion();
        com.kwad.library.solder.lib.a.a cw = cw(Ea);
        if (cw != null) {
            a(eVar);
            return cw;
        }
        a2.cA(Ea);
        a2.cz(version);
        if (DW.DM().a(Ea, version, eVar.Eh())) {
            String H = DW.DM().H(Ea, version);
            if (y.hF(H)) {
                a2.cB(H);
                a2.q(this.mContext, H);
                a(Ea, a2);
                a(eVar);
                return a2;
            }
        }
        String b = DW.DM().b(a2);
        a2.cB(b);
        a2.q(this.mContext, b);
        a(Ea, a2);
        if (DU.endsWith(DW.DJ().Ep())) {
            y.delete(DU);
        }
        a(eVar);
        return a2;
    }

    @Override // com.kwad.library.solder.lib.a.c
    public final synchronized com.kwad.library.solder.lib.a.a cw(String str) {
        com.kwad.library.solder.lib.a.a aVar = this.aDF.get(str);
        if (aVar != null) {
            if (!aVar.isLoaded()) {
                return null;
            }
        }
        return aVar;
    }

    @Override // com.kwad.library.solder.lib.a.c
    public final void g(@NonNull com.kwad.library.solder.lib.a.e eVar) {
        eVar.Ea();
        eVar.cC("Load");
        c(eVar);
        if (eVar.isCanceled()) {
            f(eVar);
            return;
        }
        com.kwad.library.solder.lib.a.a aVar = this.aDF.get(eVar.Ea());
        if (aVar != null && aVar.isLoaded()) {
            eVar.c(aVar);
            eVar.Ea();
            aVar.DU();
            a(eVar, aVar);
            return;
        }
        com.kwad.library.solder.lib.c.b Ei = eVar.Ei();
        if (Ei == null) {
            b(eVar, new PluginError.LoadError("not pluginInfo", 2006));
            return;
        }
        List<com.kwad.library.solder.lib.c.a> Ej = eVar.Ej();
        com.kwad.library.solder.lib.c.a aVar2 = null;
        if (Ej != null && !Ej.isEmpty()) {
            for (com.kwad.library.solder.lib.c.a aVar3 : Ej) {
                if (eVar.getVersion().equals(aVar3.version)) {
                    aVar2 = aVar3;
                } else {
                    eVar.DW().DM().F(eVar.Ea(), aVar3.version);
                }
            }
        }
        if (aVar2 != null) {
            String H = eVar.DW().DM().H(aVar2.aEM, aVar2.version);
            eVar.cD(H);
            eVar.cE(H);
            eVar.cW(2);
            eVar.cz(aVar2.version);
        } else {
            if (!aq.isWifiConnected(this.mContext) && (Ei.aEQ || (Ei.aER && eVar.Ec() > 0))) {
                b(eVar, new PluginError.NotWifiDownloadError("It can be downloaded only on WiFi", 2007));
                return;
            }
            try {
                if (!eVar.DW().DL().k(eVar)) {
                    return;
                }
            } catch (Throwable th) {
                b(eVar, new PluginError.UpdateError(th, 2006));
                return;
            }
        }
        if (eVar.getState() != 2 && eVar.getState() != 3 && eVar.getState() != 4) {
            b(eVar, new PluginError.InstallError("state exception", 2002));
            return;
        }
        String Ed = eVar.Ed();
        eVar.Ea();
        if (TextUtils.isEmpty(Ed)) {
            b(eVar, new PluginError.LoadError("path not found", 2009));
            return;
        }
        if (eVar.isCanceled()) {
            f(eVar);
            return;
        }
        try {
            com.kwad.library.solder.lib.a.a h = h(eVar);
            eVar.c(h);
            eVar.Ea();
            a(eVar, h);
        } catch (PluginError.InstallError e) {
            e = e;
            b(eVar, e);
        } catch (PluginError.LoadError e2) {
            e = e2;
            b(eVar, e);
        } catch (Throwable th2) {
            a.e("PluginLoaderImpl", "load plugin failed, path = " + Ed, th2);
            b(eVar, new PluginError.InstallError("load or install plugin failed:" + th2.getMessage(), 4004));
        }
    }

    private static void b(com.kwad.library.solder.lib.a.e eVar, PluginError pluginError) {
        eVar.getState();
        eVar.cW(6);
        eVar.q(pluginError);
        eVar.DW().DN().c(eVar, pluginError);
    }

    private static void a(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.cW(8);
        eVar.DW().DN().a(eVar);
    }

    private static void a(com.kwad.library.solder.lib.a.e eVar, com.kwad.library.solder.lib.a.a aVar) {
        eVar.getState();
        eVar.cW(5);
        eVar.DW().DN().b(eVar, aVar);
    }
}
