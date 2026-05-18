package com.kwad.framework.filedownloader.message;

import com.kwad.framework.filedownloader.message.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    private final e.b aBU;
    private final List<a> aBW = new ArrayList();

    public class a {
        private final List<Integer> aBX = new ArrayList();
        private final Executor aBY;

        public a(int i) {
            this.aBY = com.kwad.framework.filedownloader.f.b.v(1, "Flow-" + i);
        }

        public final void cJ(int i) {
            this.aBX.add(Integer.valueOf(i));
        }

        public final void u(final MessageSnapshot messageSnapshot) {
            this.aBY.execute(new Runnable() { // from class: com.kwad.framework.filedownloader.message.g.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.aBU.r(messageSnapshot);
                    try {
                        a.this.aBX.remove(Integer.valueOf(messageSnapshot.getId()));
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    public g(int i, e.b bVar) {
        this.aBU = bVar;
        for (int i2 = 0; i2 < 5; i2++) {
            this.aBW.add(new a(i2));
        }
    }

    public final void u(MessageSnapshot messageSnapshot) {
        a aVar = null;
        try {
            synchronized (this.aBW) {
                try {
                    int id = messageSnapshot.getId();
                    Iterator<a> it = this.aBW.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a next = it.next();
                        if (next.aBX.contains(Integer.valueOf(id))) {
                            aVar = next;
                            break;
                        }
                    }
                    if (aVar == null) {
                        Iterator<a> it2 = this.aBW.iterator();
                        int i = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            a next2 = it2.next();
                            if (next2.aBX.size() <= 0) {
                                aVar = next2;
                                break;
                            } else if (i == 0 || next2.aBX.size() < i) {
                                i = next2.aBX.size();
                                aVar = next2;
                            }
                        }
                    }
                    if (aVar != null) {
                        aVar.cJ(id);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            if (aVar != null) {
                aVar.u(messageSnapshot);
            }
        }
    }
}
