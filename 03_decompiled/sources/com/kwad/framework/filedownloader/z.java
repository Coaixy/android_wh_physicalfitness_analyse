package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.event.DownloadServiceConnectChangedEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class z extends e implements v {
    private final ArrayList<a.InterfaceC0758a> azJ = new ArrayList<>();

    @Override // com.kwad.framework.filedownloader.e
    public final void Bh() {
        w BI = r.BF().BI();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.azJ) {
            try {
                List<a.InterfaceC0758a> list = (List) this.azJ.clone();
                this.azJ.clear();
                ArrayList arrayList = new ArrayList(BI.BM());
                for (a.InterfaceC0758a interfaceC0758a : list) {
                    int AQ = interfaceC0758a.AQ();
                    if (BI.cp(AQ)) {
                        interfaceC0758a.AO().Av().AW();
                        if (!arrayList.contains(Integer.valueOf(AQ))) {
                            arrayList.add(Integer.valueOf(AQ));
                        }
                    } else {
                        interfaceC0758a.AU();
                    }
                }
                BI.w(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.e
    public final void Bi() {
        if (Bj() != DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            if (h.Bm().size() > 0) {
                com.kwad.framework.filedownloader.f.d.d(this, "file download service has be unbound but the size of active tasks are not empty %d ", Integer.valueOf(h.Bm().size()));
                return;
            }
            return;
        }
        w BI = r.BF().BI();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "lost the connection to the file download service, and current active task size is %d", Integer.valueOf(h.Bm().size()));
        }
        if (h.Bm().size() > 0) {
            synchronized (this.azJ) {
                try {
                    h.Bm().v(this.azJ);
                    Iterator<a.InterfaceC0758a> it = this.azJ.iterator();
                    while (it.hasNext()) {
                        it.next().free();
                    }
                    BI.BL();
                } catch (Throwable th) {
                    throw th;
                }
            }
            r.BF().BG();
        }
    }

    @Override // com.kwad.framework.filedownloader.v
    public final boolean d(a.InterfaceC0758a interfaceC0758a) {
        return !this.azJ.isEmpty() && this.azJ.contains(interfaceC0758a);
    }

    @Override // com.kwad.framework.filedownloader.v
    public final void e(a.InterfaceC0758a interfaceC0758a) {
        if (this.azJ.isEmpty()) {
            return;
        }
        synchronized (this.azJ) {
            this.azJ.remove(interfaceC0758a);
        }
    }

    @Override // com.kwad.framework.filedownloader.v
    public final boolean f(a.InterfaceC0758a interfaceC0758a) {
        r.BF();
        if (!r.BH()) {
            synchronized (this.azJ) {
                try {
                    r.BF();
                    if (!r.BH()) {
                        if (com.kwad.framework.filedownloader.f.d.aCM) {
                            com.kwad.framework.filedownloader.f.d.c(this, "Waiting for connecting with the downloader service... %d", Integer.valueOf(interfaceC0758a.AO().getId()));
                        }
                        n.Bx().aV(com.kwad.framework.filedownloader.f.c.Dw());
                        if (!this.azJ.contains(interfaceC0758a)) {
                            interfaceC0758a.free();
                            this.azJ.add(interfaceC0758a);
                        }
                        return true;
                    }
                } finally {
                }
            }
        }
        e(interfaceC0758a);
        return false;
    }
}
