package com.kwad.framework.filedownloader;

import android.content.Context;
import com.kwad.framework.filedownloader.services.e;
import com.kwad.sdk.api.proxy.app.FileDownloadService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n implements u {
    private final u azt;

    public static final class a {
        private static final n azu = new n(0);
    }

    public /* synthetic */ n(byte b) {
        this();
    }

    public static n Bx() {
        return a.azu;
    }

    public static e.a By() {
        if (Bx().azt instanceof o) {
            return (e.a) Bx().azt;
        }
        return null;
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwad.framework.filedownloader.d.b bVar, boolean z3) {
        return this.azt.a(str, str2, z, i, i2, i3, z2, bVar, z3);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final void aV(Context context) {
        this.azt.aV(context);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean cl(int i) {
        return this.azt.cl(i);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final byte cm(int i) {
        return this.azt.cm(i);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean cn(int i) {
        return this.azt.cn(i);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean isConnected() {
        return this.azt.isConnected();
    }

    private n() {
        this.azt = com.kwad.framework.filedownloader.f.e.Dy().aCQ ? new o() : new p(FileDownloadService.SeparateProcessService.class);
    }
}
