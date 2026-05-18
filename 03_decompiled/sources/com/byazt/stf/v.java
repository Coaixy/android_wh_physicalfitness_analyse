package com.byazt.stf;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.oqj.DownloadStatus;
import com.byazt.yon.DownloadInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 314, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements com.byazt.juy.m {
    public final SparseArray<DownloadInfo> st = new SparseArray<>();
    public final SparseArray<List<com.byazt.yon.ix>> ix = new SparseArray<>();
    public final SparseArray<Map<Long, com.byazt.kwm.lg>> l = new SparseArray<>();

    @Override // com.byazt.juy.m
    public synchronized List<com.byazt.kwm.lg> ax(int i) {
        Map<Long, com.byazt.kwm.lg> map = this.l.get(i);
        if (map != null && !map.isEmpty()) {
            return new ArrayList(map.values());
        }
        return null;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo dm(int i) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setStatus(5);
            ix.setFirstDownload(false);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public boolean eb() {
        return false;
    }

    @Override // com.byazt.juy.m
    public void ix(int i, List<com.byazt.yon.ix> list) {
    }

    @Override // com.byazt.juy.m
    public boolean k() {
        return false;
    }

    @Override // com.byazt.juy.m
    public synchronized List<DownloadInfo> l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.st.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.st.size(); i++) {
            DownloadInfo downloadInfo = this.st.get(this.st.keyAt(i));
            if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(str) && downloadInfo.getStatus() == -3) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo lg(int i) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setStatus(1);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo m(int i) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setStatus(-7);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo mi(int i) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setStatus(2);
        }
        return ix;
    }

    public SparseArray<List<com.byazt.yon.ix>> re() {
        return this.ix;
    }

    @Override // com.byazt.juy.m
    public synchronized Map<Long, com.byazt.kwm.lg> sl(int i) {
        return this.l.get(i);
    }

    @Override // com.byazt.juy.m
    public void st(int i, int i2, int i3, int i4) {
    }

    @Override // com.byazt.juy.m
    public synchronized void t(int i) {
        this.l.remove(i);
    }

    @Override // com.byazt.juy.m
    public synchronized boolean eb(int i) {
        this.st.remove(i);
        return true;
    }

    @Override // com.byazt.juy.m
    public void ix(com.byazt.yon.ix ixVar) {
    }

    @Override // com.byazt.juy.m
    public synchronized List<DownloadInfo> k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.st.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.st.size(); i++) {
            DownloadInfo downloadInfo = this.st.get(this.st.keyAt(i));
            if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(str) && DownloadStatus.isUnCompletedStatus(downloadInfo.getStatus())) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.juy.m
    public boolean re(int i) {
        eb(i);
        k(i);
        t(i);
        return true;
    }

    public SparseArray<DownloadInfo> st() {
        return this.st;
    }

    @Override // com.byazt.juy.m
    public synchronized DownloadInfo ix(int i) {
        DownloadInfo downloadInfo;
        try {
            downloadInfo = this.st.get(i);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            downloadInfo = null;
        }
        return downloadInfo;
    }

    @Override // com.byazt.juy.m
    public synchronized List<DownloadInfo> st(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            int size = this.st.size();
            for (int i = 0; i < size; i++) {
                DownloadInfo valueAt = this.st.valueAt(i);
                if (str != null && str.equals(valueAt.getUrl())) {
                    arrayList.add(valueAt);
                }
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return arrayList;
    }

    @Override // com.byazt.juy.m
    public synchronized List<DownloadInfo> ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.st.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.st.size(); i++) {
            DownloadInfo downloadInfo = this.st.get(this.st.keyAt(i));
            if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(str) && DownloadStatus.isFailedStatus(downloadInfo.getStatus())) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.juy.m
    public void st(com.byazt.yon.ix ixVar) {
        int v = ixVar.v();
        List<com.byazt.yon.ix> list = this.ix.get(v);
        if (list == null) {
            list = new ArrayList<>();
            this.ix.put(v, list);
        }
        list.add(ixVar);
    }

    @Override // com.byazt.juy.m
    public synchronized List<com.byazt.yon.ix> l(int i) {
        return this.ix.get(i);
    }

    @Override // com.byazt.juy.m
    public synchronized void k(int i) {
        this.ix.remove(i);
    }

    @Override // com.byazt.juy.m
    public synchronized void l() {
        this.st.clear();
        this.ix.clear();
    }

    @Override // com.byazt.juy.m
    public synchronized void st(int i, int i2, long j) {
        List<com.byazt.yon.ix> l = l(i);
        if (l == null) {
            return;
        }
        for (com.byazt.yon.ix ixVar : l) {
            if (ixVar != null && ixVar.q() == i2) {
                ixVar.ix(j);
                return;
            }
        }
    }

    @Override // com.byazt.juy.m
    public DownloadInfo k(int i, long j) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setCurBytes(j, false);
            ix.setStatus(-2);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo l(int i, long j) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setCurBytes(j, false);
            ix.setStatus(-3);
            ix.setFirstDownload(false);
            ix.setFirstSuccess(false);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public synchronized List<DownloadInfo> ix() {
        if (this.st.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.st.size());
        for (int i = 0; i < this.st.size(); i++) {
            DownloadInfo valueAt = this.st.valueAt(i);
            if (valueAt != null) {
                arrayList.add(valueAt);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002b, code lost:
    
        if (r0.mi() == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        r3 = r0.mi().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r3.hasNext() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        r5 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0041, code lost:
    
        if (r5 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0047, code lost:
    
        if (r5.q() != r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        r5.ix(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0051, code lost:
    
        return;
     */
    @Override // com.byazt.juy.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void st(int r3, int r4, int r5, long r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.List r3 = r2.l(r3)     // Catch: java.lang.Throwable -> L4e
            if (r3 != 0) goto L9
            monitor-exit(r2)
            return
        L9:
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L4e
        Ld:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto L52
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L4e
            com.byazt.yon.ix r0 = (com.byazt.yon.ix) r0     // Catch: java.lang.Throwable -> L4e
            if (r0 == 0) goto Ld
            int r1 = r0.q()     // Catch: java.lang.Throwable -> L4e
            if (r1 != r5) goto Ld
            boolean r1 = r0.re()     // Catch: java.lang.Throwable -> L4e
            if (r1 != 0) goto Ld
            java.util.List r3 = r0.mi()     // Catch: java.lang.Throwable -> L4e
            if (r3 == 0) goto L52
            java.util.List r3 = r0.mi()     // Catch: java.lang.Throwable -> L4e
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L4e
        L35:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L50
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L4e
            com.byazt.yon.ix r5 = (com.byazt.yon.ix) r5     // Catch: java.lang.Throwable -> L4e
            if (r5 == 0) goto L35
            int r0 = r5.q()     // Catch: java.lang.Throwable -> L4e
            if (r0 != r4) goto L35
            r5.ix(r6)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r2)
            return
        L4e:
            r3 = move-exception
            goto L54
        L50:
            monitor-exit(r2)
            return
        L52:
            monitor-exit(r2)
            return
        L54:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.stf.v.st(int, int, int, long):void");
    }

    @Override // com.byazt.juy.m
    public DownloadInfo ix(int i, long j) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setCurBytes(j, false);
            ix.setStatus(-1);
            ix.setFirstDownload(false);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public void ix(DownloadInfo downloadInfo) {
        st(downloadInfo);
    }

    @Override // com.byazt.juy.m
    public synchronized DownloadInfo st(int i, int i2) {
        DownloadInfo ix;
        ix = ix(i);
        if (ix != null) {
            ix.setChunkCount(i2);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public synchronized boolean st(DownloadInfo downloadInfo) {
        boolean z = true;
        if (downloadInfo == null) {
            return true;
        }
        if (this.st.get(downloadInfo.getId()) == null) {
            z = false;
        }
        this.st.put(downloadInfo.getId(), downloadInfo);
        return z;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, long j, String str, String str2) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setTotalBytes(j);
            ix.seteTag(str);
            if (TextUtils.isEmpty(ix.getName()) && !TextUtils.isEmpty(str2)) {
                ix.setName(str2);
            }
            ix.setStatus(3);
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public DownloadInfo st(int i, long j) {
        DownloadInfo ix = ix(i);
        if (ix != null) {
            ix.setCurBytes(j, false);
            if (ix.getStatus() != -3 && ix.getStatus() != -2 && !DownloadStatus.isFailedStatus(ix.getStatus()) && ix.getStatus() != -4) {
                ix.setStatus(4);
            }
        }
        return ix;
    }

    @Override // com.byazt.juy.m
    public synchronized void st(int i, List<com.byazt.yon.ix> list) {
        if (list == null) {
            return;
        }
        k(i);
        for (com.byazt.yon.ix ixVar : list) {
            if (ixVar != null) {
                st(ixVar);
                if (ixVar.re()) {
                    Iterator<com.byazt.yon.ix> it = ixVar.mi().iterator();
                    while (it.hasNext()) {
                        st(it.next());
                    }
                }
            }
        }
    }

    @Override // com.byazt.juy.m
    public synchronized boolean st(int i, Map<Long, com.byazt.kwm.lg> map) {
        this.l.put(i, map);
        return false;
    }
}
