package com.kwad.components.core.pfmonitor.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private e ahM;
    private final List<d> ahN;
    private List<d> ahO;
    private final long ahP;
    private final int ahQ;
    private final int ahR;

    public c(List<d> list, List<d> list2) {
        this.ahN = new ArrayList(list);
        this.ahO = list2;
        this.ahP = t(list);
        this.ahQ = b(list, false);
        this.ahR = b(list, true);
    }

    private static int b(List<d> list, boolean z) {
        int i = 0;
        for (d dVar : list) {
            if ((z && dVar.isDirectory()) || (!z && !dVar.isDirectory())) {
                i++;
            }
        }
        return i;
    }

    private static long t(List<d> list) {
        long j = 0;
        for (d dVar : list) {
            if (!dVar.getFile().isDirectory()) {
                j += dVar.getFile().length();
            }
        }
        return j;
    }

    public final void a(e eVar) {
        this.ahM = eVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScanResult{targetPath='");
        sb.append(this.ahM.vu());
        sb.append('\'');
        sb.append(", totalSize=");
        sb.append(this.ahP);
        sb.append(", totalSizeFormat=");
        sb.append(com.kwad.components.core.pfmonitor.d.M(this.ahP));
        sb.append(", fileCount=");
        sb.append(this.ahQ);
        sb.append(", bigFilesCount=");
        List<d> list = this.ahO;
        sb.append(list == null ? 0 : list.size());
        sb.append(", directoryCount=");
        sb.append(this.ahR);
        sb.append('}');
        return sb.toString();
    }

    public final f vs() {
        f fVar = new f();
        fVar.ahI = this.ahM.vv();
        fVar.ahV = this.ahM.vu();
        fVar.ahW = this.ahP;
        return fVar;
    }

    public final List<f> vt() {
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.ahO) {
            try {
                f fVar = new f();
                fVar.ahI = dVar.getFileName();
                fVar.ahV = dVar.getFile().getAbsolutePath();
                fVar.ahW = dVar.getFile().length();
                arrayList.add(fVar);
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            }
        }
        return arrayList;
    }
}
