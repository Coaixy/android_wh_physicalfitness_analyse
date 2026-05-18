package com.kwad.framework.filedownloader.services;

import android.text.TextUtils;
import com.kwad.framework.filedownloader.download.DownloadLaunchRunnable;
import com.kwad.framework.filedownloader.y;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class g implements y {
    private final h aCB = new h(com.kwad.framework.filedownloader.download.b.BZ().Cc());

    private static com.kwad.framework.filedownloader.b.a Do() {
        return com.kwad.framework.filedownloader.download.b.BZ().Cb();
    }

    private boolean cQ(int i) {
        return a(Do().cs(i));
    }

    public final boolean A(String str, String str2) {
        return cQ(com.kwad.framework.filedownloader.f.f.C(str, str2));
    }

    public final void CG() {
        Do().clear();
    }

    public final void Dp() {
        List<Integer> Ds = this.aCB.Ds();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "pause all tasks %d", Integer.valueOf(Ds.size()));
        }
        Iterator<Integer> it = Ds.iterator();
        while (it.hasNext()) {
            cl(it.next().intValue());
        }
    }

    @Override // com.kwad.framework.filedownloader.y
    public final boolean a(com.kwad.framework.filedownloader.d.c cVar) {
        if (cVar == null) {
            return false;
        }
        boolean cS = this.aCB.cS(cVar.getId());
        if (com.kwad.framework.filedownloader.d.d.cN(cVar.AG())) {
            if (!cS) {
                return false;
            }
        } else if (!cS) {
            com.kwad.framework.filedownloader.f.d.a(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(cVar.getId()), Byte.valueOf(cVar.AG()));
            return false;
        }
        return true;
    }

    public final synchronized void b(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, com.kwad.framework.filedownloader.d.b bVar, boolean z3) {
        com.kwad.framework.filedownloader.d.c cVar;
        List<com.kwad.framework.filedownloader.d.a> list;
        try {
            if (com.kwad.framework.filedownloader.f.d.aCM) {
                com.kwad.framework.filedownloader.f.d.c(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z));
            }
            int g = com.kwad.framework.filedownloader.f.f.g(str, str2, z);
            com.kwad.framework.filedownloader.b.a Do = Do();
            com.kwad.framework.filedownloader.d.c cs = Do.cs(g);
            boolean z4 = true;
            if (z || cs != null) {
                cVar = cs;
                list = null;
            } else {
                int g2 = com.kwad.framework.filedownloader.f.f.g(str, com.kwad.framework.filedownloader.f.f.cm(str2), true);
                com.kwad.framework.filedownloader.d.c cs2 = Do.cs(g2);
                if (cs2 == null || !str2.equals(cs2.getTargetFilePath())) {
                    list = null;
                } else {
                    if (com.kwad.framework.filedownloader.f.d.aCM) {
                        com.kwad.framework.filedownloader.f.d.c(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(g), Integer.valueOf(g2));
                    }
                    list = Do.ct(g2);
                }
                cVar = cs2;
            }
            if (com.kwad.framework.filedownloader.f.c.a(g, cVar, (y) this, true)) {
                if (com.kwad.framework.filedownloader.f.d.aCM) {
                    com.kwad.framework.filedownloader.f.d.c(this, "has already started download %d", Integer.valueOf(g));
                }
                return;
            }
            String targetFilePath = cVar != null ? cVar.getTargetFilePath() : com.kwad.framework.filedownloader.f.f.a(str2, z, (String) null);
            if (com.kwad.framework.filedownloader.f.c.a(g, targetFilePath, z2, true)) {
                if (com.kwad.framework.filedownloader.f.d.aCM) {
                    com.kwad.framework.filedownloader.f.d.c(this, "has already completed downloading %d", Integer.valueOf(g));
                }
                return;
            }
            if (com.kwad.framework.filedownloader.f.c.a(g, cVar != null ? cVar.CW() : 0L, cVar != null ? cVar.Co() : com.kwad.framework.filedownloader.f.f.ck(targetFilePath), targetFilePath, this)) {
                if (com.kwad.framework.filedownloader.f.d.aCM) {
                    com.kwad.framework.filedownloader.f.d.c(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(g), targetFilePath);
                    if (cVar != null) {
                        Do.cv(g);
                        Do.cu(g);
                    }
                }
                return;
            }
            if (cVar == null || !(cVar.AG() == -2 || cVar.AG() == -1 || cVar.AG() == 1 || cVar.AG() == 6 || cVar.AG() == 2)) {
                if (cVar == null) {
                    cVar = new com.kwad.framework.filedownloader.d.c();
                }
                cVar.setUrl(str);
                cVar.d(str2, z);
                cVar.setId(g);
                cVar.ac(0L);
                cVar.ae(0L);
                cVar.d((byte) 1);
                cVar.cL(1);
            } else if (cVar.getId() != g) {
                Do.cv(cVar.getId());
                Do.cu(cVar.getId());
                cVar.setId(g);
                cVar.d(str2, z);
                if (list != null) {
                    for (com.kwad.framework.filedownloader.d.a aVar : list) {
                        aVar.setId(g);
                        Do.a(aVar);
                    }
                }
            } else if (TextUtils.equals(str, cVar.getUrl())) {
                z4 = false;
            } else {
                cVar.setUrl(str);
            }
            if (z4) {
                Do.b(cVar);
            }
            this.aCB.a(new DownloadLaunchRunnable.a().e(cVar).b(bVar).a(this).f(Integer.valueOf(i2)).g(Integer.valueOf(i)).a(Boolean.valueOf(z2)).b(Boolean.valueOf(z3)).h(Integer.valueOf(i3)).Cp());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean cF(int i) {
        return this.aCB.cF(i);
    }

    public final long cH(int i) {
        com.kwad.framework.filedownloader.d.c cs = Do().cs(i);
        if (cs == null) {
            return 0L;
        }
        return cs.getTotal();
    }

    public final long cR(int i) {
        com.kwad.framework.filedownloader.b.a Do = Do();
        com.kwad.framework.filedownloader.d.c cs = Do.cs(i);
        if (cs == null) {
            return 0L;
        }
        int CZ = cs.CZ();
        if (CZ <= 1) {
            return cs.CW();
        }
        List<com.kwad.framework.filedownloader.d.a> ct = Do.ct(i);
        if (ct == null || ct.size() != CZ) {
            return 0L;
        }
        return com.kwad.framework.filedownloader.d.a.y(ct);
    }

    public final boolean cl(int i) {
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "request pause the task %d", Integer.valueOf(i));
        }
        com.kwad.framework.filedownloader.d.c cs = Do().cs(i);
        if (cs == null) {
            return false;
        }
        cs.d((byte) -2);
        this.aCB.cancel(i);
        return true;
    }

    public final byte cm(int i) {
        com.kwad.framework.filedownloader.d.c cs = Do().cs(i);
        if (cs == null) {
            return (byte) 0;
        }
        return cs.AG();
    }

    public final boolean cn(int i) {
        if (i == 0) {
            com.kwad.framework.filedownloader.f.d.d(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        }
        if (cQ(i)) {
            com.kwad.framework.filedownloader.f.d.d(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        }
        com.kwad.framework.filedownloader.b.a Do = Do();
        Do.cv(i);
        Do.cu(i);
        return true;
    }

    public final boolean isIdle() {
        return this.aCB.Dr() <= 0;
    }

    @Override // com.kwad.framework.filedownloader.y
    public final int p(String str, int i) {
        return this.aCB.p(str, i);
    }
}
