package com.kwad.library.solder.lib.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.i;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a {
    protected File aDZ;
    protected String aEa;
    protected String aEb;
    private final String aEe;
    protected com.kwad.library.solder.lib.c.b aEf;
    protected String mVersion;
    private final byte[] aEd = new byte[0];
    private boolean aEc = false;
    protected com.kwad.library.solder.lib.ext.c aDE = i.DP().DJ();

    public a(String str) {
        this.aEe = str;
        this.aEa = str;
    }

    private void DT() {
        if (this.aEc) {
            return;
        }
        synchronized (this.aEd) {
            this.aEc = true;
        }
    }

    public final String DU() {
        return this.aEe;
    }

    public final String DV() {
        com.kwad.library.solder.lib.c.b bVar = this.aEf;
        if (bVar != null) {
            return bVar.aEP;
        }
        return null;
    }

    public final a a(@NonNull com.kwad.library.solder.lib.c.b bVar) {
        this.aEf = bVar;
        return this;
    }

    public final void cA(String str) {
        this.aEb = str;
    }

    public final void cB(String str) {
        this.aEa = str;
    }

    public final void cz(String str) {
        this.mVersion = str;
    }

    public final String getId() {
        return this.aEb;
    }

    public final String getVersion() {
        return this.mVersion;
    }

    public final boolean isLoaded() {
        boolean z;
        if (this.aEc) {
            return true;
        }
        synchronized (this.aEd) {
            z = this.aEc;
        }
        return z;
    }

    public abstract void l(Context context, String str);

    public final void q(Context context, String str) {
        l(context, str);
        DT();
    }

    public String toString() {
        return "Plugin{, ApkPath = '" + this.aEe + "'}";
    }
}
