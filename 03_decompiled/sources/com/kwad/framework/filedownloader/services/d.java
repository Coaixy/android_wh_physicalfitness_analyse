package com.kwad.framework.filedownloader.services;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.kwad.framework.filedownloader.c.b;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.message.e;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends b.a implements e.b, i {
    private final WeakReference<FileDownloadServiceProxy> aCA;
    private final RemoteCallbackList<com.kwad.framework.filedownloader.c.a> aCy = new RemoteCallbackList<>();
    private final g aCz;

    public d(WeakReference<FileDownloadServiceProxy> weakReference, g gVar) {
        this.aCA = weakReference;
        this.aCz = gVar;
        com.kwad.framework.filedownloader.message.e.CQ().a(this);
    }

    private synchronized int v(MessageSnapshot messageSnapshot) {
        int beginBroadcast;
        RemoteCallbackList<com.kwad.framework.filedownloader.c.a> remoteCallbackList;
        try {
            beginBroadcast = this.aCy.beginBroadcast();
            for (int i = 0; i < beginBroadcast; i++) {
                try {
                    try {
                        this.aCy.getBroadcastItem(i).q(messageSnapshot);
                    } catch (Throwable th) {
                        this.aCy.finishBroadcast();
                        throw th;
                    }
                } catch (RemoteException e) {
                    com.kwad.framework.filedownloader.f.d.a(this, e, "callback error", new Object[0]);
                    remoteCallbackList = this.aCy;
                }
            }
            remoteCallbackList = this.aCy;
            remoteCallbackList.finishBroadcast();
        } catch (Throwable th2) {
            throw th2;
        }
        return beginBroadcast;
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void CG() {
        this.aCz.CG();
    }

    @Override // com.kwad.framework.filedownloader.services.i
    public final void Dm() {
    }

    @Override // com.kwad.framework.filedownloader.services.i
    public final IBinder Dn() {
        return this;
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void a(com.kwad.framework.filedownloader.c.a aVar) {
        this.aCy.register(aVar);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void b(com.kwad.framework.filedownloader.c.a aVar) {
        this.aCy.unregister(aVar);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final boolean cF(int i) {
        return this.aCz.cF(i);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final long cG(int i) {
        return this.aCz.cR(i);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final long cH(int i) {
        return this.aCz.cH(i);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final boolean cl(int i) {
        return this.aCz.cl(i);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final byte cm(int i) {
        return this.aCz.cm(i);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final boolean cn(int i) {
        return this.aCz.cn(i);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final boolean isIdle() {
        return this.aCz.isIdle();
    }

    @Override // com.kwad.framework.filedownloader.services.i
    public final void onDestroy() {
        com.kwad.framework.filedownloader.message.e.CQ().a(null);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void pauseAllTasks() {
        this.aCz.Dp();
    }

    @Override // com.kwad.framework.filedownloader.message.e.b
    public final void r(MessageSnapshot messageSnapshot) {
        v(messageSnapshot);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void startForeground(int i, Notification notification) {
        WeakReference<FileDownloadServiceProxy> weakReference = this.aCA;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.aCA.get().context.startForeground(i, notification);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void stopForeground(boolean z) {
        WeakReference<FileDownloadServiceProxy> weakReference = this.aCA;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.aCA.get().context.stopForeground(z);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final boolean y(String str, String str2) {
        return this.aCz.A(str, str2);
    }

    @Override // com.kwad.framework.filedownloader.c.b
    public final void b(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwad.framework.filedownloader.d.b bVar, boolean z3) {
        this.aCz.b(str, str2, z, i, i2, i3, z2, bVar, z3);
    }
}
