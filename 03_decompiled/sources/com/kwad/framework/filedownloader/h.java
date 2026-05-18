package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    private final ArrayList<a.InterfaceC0758a> azd;

    public static final class a {
        private static final h aze = new h(0);
    }

    public /* synthetic */ h(byte b) {
        this();
    }

    public static h Bm() {
        return a.aze;
    }

    public final boolean a(a.InterfaceC0758a interfaceC0758a) {
        return this.azd.isEmpty() || !this.azd.contains(interfaceC0758a);
    }

    public final void b(a.InterfaceC0758a interfaceC0758a) {
        if (!interfaceC0758a.AO().Ax()) {
            interfaceC0758a.AR();
        }
        if (interfaceC0758a.AP().Be().Br()) {
            c(interfaceC0758a);
        }
    }

    public final void c(a.InterfaceC0758a interfaceC0758a) {
        if (interfaceC0758a.AS()) {
            return;
        }
        synchronized (this.azd) {
            try {
                if (this.azd.contains(interfaceC0758a)) {
                    com.kwad.framework.filedownloader.f.d.d(this, "already has %s", interfaceC0758a);
                } else {
                    interfaceC0758a.AT();
                    this.azd.add(interfaceC0758a);
                    if (com.kwad.framework.filedownloader.f.d.aCM) {
                        com.kwad.framework.filedownloader.f.d.e(this, "add list in all %s %d %d", interfaceC0758a, Byte.valueOf(interfaceC0758a.AO().AG()), Integer.valueOf(this.azd.size()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int ch(int i) {
        int i2;
        synchronized (this.azd) {
            try {
                Iterator<a.InterfaceC0758a> it = this.azd.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (it.next().cg(i)) {
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public final List<a.InterfaceC0758a> ci(int i) {
        byte AG;
        ArrayList arrayList = new ArrayList();
        synchronized (this.azd) {
            try {
                Iterator<a.InterfaceC0758a> it = this.azd.iterator();
                while (it.hasNext()) {
                    a.InterfaceC0758a next = it.next();
                    if (next.cg(i) && !next.isOver() && (AG = next.AO().AG()) != 0 && AG != 10) {
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final List<a.InterfaceC0758a> cj(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.azd) {
            try {
                Iterator<a.InterfaceC0758a> it = this.azd.iterator();
                while (it.hasNext()) {
                    a.InterfaceC0758a next = it.next();
                    if (next.cg(i) && !next.isOver()) {
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final int size() {
        return this.azd.size();
    }

    public final void v(List<a.InterfaceC0758a> list) {
        synchronized (this.azd) {
            try {
                Iterator<a.InterfaceC0758a> it = this.azd.iterator();
                while (it.hasNext()) {
                    a.InterfaceC0758a next = it.next();
                    if (!list.contains(next)) {
                        list.add(next);
                    }
                }
                this.azd.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private h() {
        this.azd = new ArrayList<>();
    }

    public final boolean a(a.InterfaceC0758a interfaceC0758a, MessageSnapshot messageSnapshot) {
        boolean remove;
        byte AG = messageSnapshot.AG();
        synchronized (this.azd) {
            remove = this.azd.remove(interfaceC0758a);
        }
        if (com.kwad.framework.filedownloader.f.d.aCM && this.azd.size() == 0) {
            com.kwad.framework.filedownloader.f.d.e(this, "remove %s left %d %d", interfaceC0758a, Byte.valueOf(AG), Integer.valueOf(this.azd.size()));
        }
        if (remove) {
            t Be = interfaceC0758a.AP().Be();
            if (AG == -4) {
                Be.l(messageSnapshot);
            } else if (AG == -3) {
                Be.j(com.kwad.framework.filedownloader.message.f.t(messageSnapshot));
            } else if (AG == -2) {
                Be.n(messageSnapshot);
            } else if (AG == -1) {
                Be.m(messageSnapshot);
            }
        } else {
            com.kwad.framework.filedownloader.f.d.a(this, "remove error, not exist: %s %d", interfaceC0758a, Byte.valueOf(AG));
        }
        return remove;
    }
}
