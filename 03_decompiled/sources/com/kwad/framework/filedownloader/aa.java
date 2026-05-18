package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.a;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.message.e;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class aa implements e.b {
    private static boolean a(List<a.InterfaceC0758a> list, MessageSnapshot messageSnapshot) {
        if (list.size() > 1 && messageSnapshot.AG() == -3) {
            Iterator<a.InterfaceC0758a> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().AP().c(messageSnapshot)) {
                    return true;
                }
            }
        }
        Iterator<a.InterfaceC0758a> it2 = list.iterator();
        while (it2.hasNext()) {
            if (it2.next().AP().b(messageSnapshot)) {
                return true;
            }
        }
        if (-4 == messageSnapshot.AG()) {
            Iterator<a.InterfaceC0758a> it3 = list.iterator();
            while (it3.hasNext()) {
                if (it3.next().AP().d(messageSnapshot)) {
                    return true;
                }
            }
        }
        if (list.size() == 1) {
            return list.get(0).AP().a(messageSnapshot);
        }
        return false;
    }

    @Override // com.kwad.framework.filedownloader.message.e.b
    public final void r(MessageSnapshot messageSnapshot) {
        synchronized (Integer.toString(messageSnapshot.getId()).intern()) {
            try {
                List<a.InterfaceC0758a> ci = h.Bm().ci(messageSnapshot.getId());
                if (ci.size() > 0) {
                    a AO = ci.get(0).AO();
                    if (com.kwad.framework.filedownloader.f.d.aCM) {
                        com.kwad.framework.filedownloader.f.d.c(this, "~~~callback %s old[%s] new[%s] %d", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(AO.AG()), Byte.valueOf(messageSnapshot.AG()), Integer.valueOf(ci.size()));
                    }
                    if (!a(ci, messageSnapshot)) {
                        StringBuilder sb = new StringBuilder("The event isn't consumed, id:" + messageSnapshot.getId() + " status:" + ((int) messageSnapshot.AG()) + " task-count:" + ci.size());
                        for (a.InterfaceC0758a interfaceC0758a : ci) {
                            sb.append(" | ");
                            sb.append((int) interfaceC0758a.AO().AG());
                        }
                        com.kwad.framework.filedownloader.f.d.b(this, sb.toString(), new Object[0]);
                    }
                } else {
                    com.kwad.framework.filedownloader.f.d.b(this, "Receive the event %d, but there isn't any running task in the upper layer", Byte.valueOf(messageSnapshot.AG()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
