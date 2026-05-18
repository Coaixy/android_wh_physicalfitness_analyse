package com.kwad.library.solder.lib.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.library.solder.lib.a.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class e<P extends a> {
    protected d aDO;
    protected String aDo;
    protected int aEh;
    protected String aEj;
    protected String aEk;
    protected boolean aEl;
    protected P aEm;
    protected com.kwad.library.solder.lib.ext.b aEn;
    protected Throwable aEo;
    protected String aEp;
    protected boolean aEq;
    protected long aEr;
    protected String aEs;
    protected List<com.kwad.library.solder.lib.c.a> aEt;
    protected com.kwad.library.solder.lib.c.b aEu;
    protected String mDownloadUrl;
    protected String mVersion;
    protected int mState = -1;
    protected int aEg = 0;
    private final byte[] aEd = new byte[0];
    protected StringBuffer aEi = new StringBuffer(String.valueOf(-1));

    public e(com.kwad.library.solder.lib.c.b bVar) {
        this.aEu = bVar;
        this.aDo = bVar.aEM;
        this.mVersion = bVar.version;
        this.aEs = bVar.aEP;
        this.aEq = bVar.aEq;
        this.aEp = bVar.aEp;
        this.aEr = bVar.aEO;
        this.mDownloadUrl = bVar.aEN;
    }

    private List<com.kwad.library.solder.lib.c.a> b(String str, String str2, String str3) {
        String[] list;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(this.aDO.DM().cv(str));
            if (file.exists() && (list = file.list()) != null && list.length != 0) {
                for (String str4 : list) {
                    if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str2) || !str2.equals(str4)) {
                        this.aDO.DM().F(str, str4);
                    } else if (this.aDO.DM().a(str, str4, str3)) {
                        com.kwad.library.solder.lib.c.a aVar = new com.kwad.library.solder.lib.c.a();
                        aVar.aEM = str;
                        aVar.version = str4;
                        aVar.tQ = true;
                        arrayList.add(aVar);
                    } else {
                        this.aDO.DM().F(str, str4);
                    }
                }
                Collections.sort(arrayList);
            }
        }
        return arrayList;
    }

    public final d DW() {
        return this.aDO;
    }

    public final String DX() {
        return this.aEi.toString();
    }

    @Nullable
    public final Throwable DY() {
        return this.aEo;
    }

    public final boolean DZ() {
        cW(-1);
        this.aEt = null;
        int i = this.aEg + 1;
        this.aEg = i;
        return i <= this.aEh;
    }

    @Nullable
    public final String Ea() {
        return this.aDo;
    }

    public final boolean Eb() {
        return this.aEl;
    }

    public final int Ec() {
        return this.aEg;
    }

    @Nullable
    public final String Ed() {
        return !TextUtils.isEmpty(this.aEj) ? this.aEj : this.aEk;
    }

    @Nullable
    public final com.kwad.library.solder.lib.ext.b Ee() {
        return this.aEn;
    }

    public final boolean Ef() {
        return this.aEq;
    }

    public final String Eg() {
        return this.aEp;
    }

    public final String Eh() {
        return this.aEs;
    }

    public final com.kwad.library.solder.lib.c.b Ei() {
        return this.aEu;
    }

    public final List<com.kwad.library.solder.lib.c.a> Ej() {
        String Ea = Ea();
        if (!TextUtils.isEmpty(Ea) && this.aEt == null) {
            this.aEt = b(Ea, getVersion(), Eh());
        }
        return this.aEt;
    }

    public final e a(d dVar) {
        this.aDO = dVar;
        return this;
    }

    public final void c(P p) {
        this.aEm = p;
    }

    public final e cC(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.aEi;
            stringBuffer.append(" --> ");
            stringBuffer.append(str);
        }
        return this;
    }

    public final void cD(String str) {
        this.aEj = str;
    }

    public final void cE(String str) {
        this.aEk = str;
    }

    public abstract P cF(String str);

    public final e cW(int i) {
        synchronized (this.aEd) {
            this.mState = i;
        }
        return cC(String.valueOf(i));
    }

    public final void cX(int i) {
        if (i > 0) {
            this.aEh = i;
        }
    }

    public final void cancel() {
        synchronized (this.aEd) {
            cW(0);
        }
    }

    public final void cz(String str) {
        this.mVersion = str;
    }

    @Nullable
    public final String getDownloadUrl() {
        return this.mDownloadUrl;
    }

    public final int getState() {
        int i;
        synchronized (this.aEd) {
            i = this.mState;
        }
        return i;
    }

    public final String getVersion() {
        return this.mVersion;
    }

    public final boolean isCanceled() {
        return this.mState == 0;
    }

    public final e q(@NonNull Throwable th) {
        this.aEo = th;
        return cC(th.getLocalizedMessage());
    }

    @NonNull
    public String toString() {
        return "PluginRequest{mId='" + this.aDo + "'}";
    }

    public final void a(com.kwad.library.solder.lib.ext.b bVar) {
        this.aEn = bVar;
    }
}
