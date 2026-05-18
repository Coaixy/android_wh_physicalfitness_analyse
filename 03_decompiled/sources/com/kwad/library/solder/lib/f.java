package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.a.f;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.sdk.utils.an;
import com.kwad.sdk.utils.y;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class f implements com.kwad.library.solder.lib.a.f {
    private f.a aDR;
    private final Context mContext;

    public f(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private static void e(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.DW().DN().o(eVar);
    }

    private static void f(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.cW(0);
        eVar.DW().DN().n(eVar);
    }

    private static void l(com.kwad.library.solder.lib.a.e eVar) {
        eVar.getState();
        eVar.DW().DN().p(eVar);
    }

    @Override // com.kwad.library.solder.lib.a.f
    public final com.kwad.library.solder.lib.a.f a(f.a aVar) {
        this.aDR = aVar;
        return this;
    }

    @Override // com.kwad.library.solder.lib.a.f
    public final boolean k(@NonNull com.kwad.library.solder.lib.a.e eVar) {
        eVar.Ea();
        eVar.cC("Update");
        e(eVar);
        if (eVar.Eb()) {
            eVar.DW().DM().cu(eVar.Ea());
        }
        if (eVar.isCanceled()) {
            f(eVar);
            return false;
        }
        try {
            eVar.DW().DM().DH();
            if (eVar.Ef()) {
                try {
                    File e = eVar.DW().DM().e(eVar.Eg(), false);
                    if (eVar.isCanceled()) {
                        f(eVar);
                        return false;
                    }
                    try {
                        y.a(this.mContext, eVar.Eg(), e);
                        eVar.cD(e.getAbsolutePath());
                        eVar.cW(3);
                        l(eVar);
                    } catch (Throwable th) {
                        a.e("PluginUpdaterImpl", th);
                        a(eVar, new PluginError.UpdateError(th, 2004));
                    }
                } catch (Throwable th2) {
                    th2.getLocalizedMessage();
                    a(eVar, new PluginError.UpdateError(th2, 2003));
                    return false;
                }
            } else {
                eVar.Ea();
                eVar.getDownloadUrl();
                try {
                    File e2 = eVar.DW().DM().e(eVar.getDownloadUrl(), eVar.DW().DJ().Es());
                    if (eVar.Eh() != null && e2.exists() && TextUtils.equals(an.getFileMD5Digest(e2), eVar.Eh())) {
                        eVar.cD(e2.getAbsolutePath());
                        eVar.cW(4);
                        l(eVar);
                        return true;
                    }
                    try {
                        a(eVar, e2);
                        eVar.cD(e2.getAbsolutePath());
                        eVar.cW(4);
                        l(eVar);
                    } catch (PluginError.CancelError unused) {
                        f(eVar);
                        return false;
                    } catch (PluginError.UpdateError e3) {
                        a.e("PluginUpdaterImpl", "Download plugin fail, error = " + e3.getLocalizedMessage());
                        eVar.q(e3);
                        a(eVar, e3);
                        return false;
                    }
                } catch (Throwable th3) {
                    a.e("PluginUpdaterImpl", "Can not get temp file, error = " + th3.getLocalizedMessage());
                    a(eVar, new PluginError.UpdateError(th3, 2003));
                    return false;
                }
            }
            return true;
        } catch (Throwable th4) {
            a.e("PluginUpdaterImpl", th4);
            a(eVar, new PluginError.UpdateError(th4, 2005));
            return false;
        }
    }

    private static void a(com.kwad.library.solder.lib.a.e eVar, PluginError.UpdateError updateError) {
        eVar.getState();
        eVar.cW(1);
        eVar.q(updateError);
        eVar.DW().DN().c(eVar, updateError);
    }

    private void a(com.kwad.library.solder.lib.a.e eVar, File file) {
        long currentTimeMillis = System.currentTimeMillis();
        new StringBuilder("start download pluginId: ").append(eVar.Ea());
        f.a aVar = this.aDR;
        if (aVar != null) {
            aVar.a(eVar, file);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            StringBuilder sb = new StringBuilder("finish download pluginId: ");
            sb.append(eVar.Ea());
            sb.append(" cost:");
            sb.append(currentTimeMillis2);
            return;
        }
        throw new PluginError.UpdateError("update ", 2008);
    }
}
