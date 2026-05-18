package com.kwad.library.solder.lib.c;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements Comparable<b> {
    public String aEM;
    public String aEN;
    public long aEO;
    public String aEP;
    public boolean aEQ = false;
    public boolean aER = true;
    public HashMap<String, String> aES = new HashMap<>(10);
    public List<String> aET;
    public List<String> aEU;
    public ClassLoader aEV;
    public String aEp;
    public boolean aEq;
    public boolean enable;
    public String version;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull b bVar) {
        return -this.version.compareTo(bVar.version);
    }

    public final String toString() {
        return "RemotePluginInfo{pluginId='" + this.aEM + "', version='" + this.version + "', downloadUrl='" + this.aEN + "', fileSize=" + this.aEO + ", enable=" + this.enable + ", md5sum='" + this.aEP + "', onlyWifiDownload=" + this.aEQ + ", onlyWifiRetryDownload=" + this.aER + ", soMd5s=" + this.aES + ", hostPackages=" + this.aET + ", hostInterfaces=" + this.aEU + '}';
    }
}
