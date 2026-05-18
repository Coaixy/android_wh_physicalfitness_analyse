package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.sdk.utils.an;
import com.kwad.sdk.utils.y;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c implements com.kwad.library.solder.lib.a.b {
    private final File aDC;
    private final File aDD;
    private final com.kwad.library.solder.lib.ext.c aDE;
    private final Context mContext;

    public c(Context context, com.kwad.library.solder.lib.ext.c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.aDE = cVar;
        this.aDC = applicationContext.getDir(cVar.El(), 0);
        this.aDD = applicationContext.getCacheDir();
    }

    private String DI() {
        return this.aDC.getAbsolutePath();
    }

    private String G(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(DI());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(str2);
        return sb.toString();
    }

    @Nullable
    private String a(com.kwad.library.solder.lib.a.a aVar) {
        return H(aVar.getId(), aVar.getVersion());
    }

    private static void delete(String str) {
        y.delete(str);
    }

    private boolean i(String str, String str2, boolean z) {
        if (!y.hG(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.equals(str2, an.getFileMD5Digest(str))) {
            return true;
        }
        delete(str);
        return false;
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final void DH() {
        if (this.aDC.getFreeSpace() < 10000000) {
            throw new IOException("No enough capacity.");
        }
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final void F(String str, String str2) {
        File file = new File(G(str, str2));
        if (file.exists()) {
            y.V(file);
        }
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final String H(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(DI());
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(this.aDE.Eq());
        return sb.toString();
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final String b(com.kwad.library.solder.lib.a.a aVar) {
        String a2 = a(aVar);
        if (TextUtils.isEmpty(a2)) {
            throw new PluginError.InstallError("Can not get install path.", 3006);
        }
        aVar.getId();
        File file = new File(a2);
        if (file.exists() && !this.aDE.Er() && i(file.getAbsolutePath(), aVar.DV(), true)) {
            return a2;
        }
        String DU = aVar.DU();
        aVar.getId();
        File file2 = new File(DU);
        if (!file2.exists()) {
            throw new PluginError.InstallError("Plugin file not exist.", 3001);
        }
        aVar.getId();
        if (!i(DU, aVar.DV(), true)) {
            aVar.DV();
            throw new PluginError.InstallError("check plugin md5 fail:" + aVar.DV() + PPSLabelView.Code + DU, 3003);
        }
        if (file2.renameTo(file)) {
            aVar.getId();
            return a2;
        }
        try {
            DH();
            try {
                y.h(file2, file);
                y.V(file2);
                return a2;
            } catch (Throwable th) {
                a.e("PluginInstallerImpl", th);
                throw new PluginError.InstallError(th, 3004);
            }
        } catch (Throwable th2) {
            a.e("PluginInstallerImpl", th2);
            throw new PluginError.InstallError(th2, 3005);
        }
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final void cu(String str) {
        File file = new File(cv(str));
        if (file.exists()) {
            y.V(file);
        }
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final String cv(@NonNull String str) {
        return DI() + File.separator + str;
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final File e(String str, boolean z) {
        String md5;
        if (str == null || (md5 = com.kwad.library.solder.lib.d.b.getMD5(str)) == null) {
            return null;
        }
        if (!z) {
            return File.createTempFile(md5 + System.currentTimeMillis(), this.aDE.Ep(), this.aDD);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(md5);
        if (this.aDE.Ep() != null) {
            sb.append(this.aDE.Ep());
        }
        File file = new File(this.aDD, sb.toString());
        if (file.exists() || file.createNewFile()) {
            return file;
        }
        return null;
    }

    @Override // com.kwad.library.solder.lib.a.b
    public final boolean a(String str, String str2, String str3) {
        if (this.aDE.Er()) {
            return false;
        }
        return i(H(str, str2), str3, true);
    }
}
