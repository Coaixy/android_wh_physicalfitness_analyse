package com.byazt.acd;

import com.byazt.gxl.m;
import com.byazt.gxl.v;
import com.byazt.yon.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1214, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements v {
    public static volatile l st;
    public List<v> ix;

    private l() {
        ArrayList arrayList = new ArrayList();
        this.ix = arrayList;
        arrayList.add(new ix());
        this.ix.add(new st());
    }

    public static l st() {
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new l();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.gxl.v
    public void st(DownloadInfo downloadInfo, m mVar) {
        if (downloadInfo != null && this.ix.size() != 0) {
            st(downloadInfo, 0, mVar);
        } else if (mVar != null) {
            mVar.st();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final DownloadInfo downloadInfo, final int i, final m mVar) {
        if (i != this.ix.size() && i >= 0) {
            this.ix.get(i).st(downloadInfo, new m() { // from class: com.byazt.acd.l.1
                @Override // com.byazt.gxl.m
                public void st() {
                    l.this.st(downloadInfo, i + 1, mVar);
                }
            });
        } else {
            mVar.st();
        }
    }
}
