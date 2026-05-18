package com.kwad.framework.filedownloader;

import android.content.Context;
import android.content.Intent;
import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.kwad.framework.filedownloader.services.e;
import com.kwad.sdk.api.proxy.app.FileDownloadService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class o implements e.a, u {
    private static Class<?> azv;
    private final ArrayList<Runnable> azw = new ArrayList<>();
    private com.kwad.framework.filedownloader.services.e azx;

    private static Class<?> BA() {
        if (azv == null) {
            azv = FileDownloadService.SharedMainProcessService.class;
        }
        return azv;
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwad.framework.filedownloader.d.b bVar, boolean z3) {
        if (!isConnected()) {
            return com.kwad.framework.filedownloader.f.a.h(str, str2, z);
        }
        this.azx.b(str, str2, z, i, i2, i3, z2, bVar, z3);
        return true;
    }

    @Override // com.kwad.framework.filedownloader.u
    public final void aV(Context context) {
        a(context, null);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean cl(int i) {
        return !isConnected() ? com.kwad.framework.filedownloader.f.a.cl(i) : this.azx.cl(i);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final byte cm(int i) {
        return !isConnected() ? com.kwad.framework.filedownloader.f.a.cm(i) : this.azx.cm(i);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean cn(int i) {
        return !isConnected() ? com.kwad.framework.filedownloader.f.a.cn(i) : this.azx.cn(i);
    }

    @Override // com.kwad.framework.filedownloader.u
    public final boolean isConnected() {
        return this.azx != null;
    }

    @Override // com.kwad.framework.filedownloader.services.e.a
    public final void onDisconnected() {
        this.azx = null;
        f.Bk().c(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.disconnected, BA()));
    }

    private void a(Context context, Runnable runnable) {
        context.startService(new Intent(context, BA()));
    }

    @Override // com.kwad.framework.filedownloader.services.e.a
    public final void a(com.kwad.framework.filedownloader.services.e eVar) {
        this.azx = eVar;
        List list = (List) this.azw.clone();
        this.azw.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        f.Bk().c(new DownloadServiceConnectChangedEvent(DownloadServiceConnectChangedEvent.ConnectStatus.connected, BA()));
    }
}
