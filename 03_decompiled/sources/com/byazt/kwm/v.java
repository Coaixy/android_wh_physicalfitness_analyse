package com.byazt.kwm;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.bk.l;
import com.byazt.leu.BaseException;
import com.byazt.yon.DownloadInfo;
import com.byazt.zrc.eb;
import com.google.android.exoplayer2.ExoPlayer;
import com.huawei.openalliance.ad.constant.x;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1858, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements l.st, re {
    public long c;
    public float dw;
    public int e;
    public final mi eb;
    public volatile boolean f;
    public final com.byazt.eox.eb g;
    public int gi;
    public final ax ix;
    public BaseException iy;
    public final com.byazt.zrc.eb jf;
    public final com.byazt.zrc.re k;
    public final ix l;
    public com.byazt.yon.k m;
    public long p;
    public final boolean qj;
    public final DownloadInfo st;
    public long t;
    public com.byazt.yon.k v;
    public long x;
    public volatile boolean re = false;
    public volatile boolean mi = false;
    public final List<t> dm = new ArrayList();
    public final List<iy> lg = new ArrayList();
    public volatile boolean sl = true;
    public final LinkedList<lg> ax = new LinkedList<>();
    public final List<lg> ek = new ArrayList();
    public final Object q = new Object();
    public volatile boolean i = false;
    public final eb.ix z = new eb.ix() { // from class: com.byazt.kwm.v.1
        public int ix;

        @Override // com.byazt.zrc.eb.ix
        public long st() {
            if (v.this.re || v.this.mi) {
                return -1L;
            }
            synchronized (v.this) {
                try {
                    if (v.this.m == null && v.this.v == null) {
                        long j = v.this.p;
                        if (j <= 0) {
                            return -1L;
                        }
                        this.ix++;
                        t st = v.this.st(false, System.currentTimeMillis(), j);
                        if (st == null) {
                            return j;
                        }
                        com.byazt.hd.ax.st("SegmentDispatcher", "connectWatcher: switchUrl and reconnect");
                        v.this.l(st);
                        st.re();
                        return ((this.ix / v.this.lg.size()) + 1) * j;
                    }
                    return -1L;
                } finally {
                }
            }
        }
    };
    public final eb.ix ab = new eb.ix() { // from class: com.byazt.kwm.v.2
        @Override // com.byazt.zrc.eb.ix
        public long st() {
            return v.this.f();
        }
    };

    public v(@NonNull DownloadInfo downloadInfo, @NonNull ax axVar, com.byazt.zrc.re reVar) {
        this.st = downloadInfo;
        this.ix = axVar;
        ix ixVar = new ix(axVar.k(), axVar.eb());
        this.l = ixVar;
        this.k = reVar;
        this.eb = new mi(downloadInfo, reVar, ixVar);
        this.jf = new com.byazt.zrc.eb();
        this.g = new com.byazt.eox.eb();
        this.qj = com.byazt.ytr.st.st(downloadInfo.getId()).ix("debug") == 1;
    }

    private boolean ax() {
        long j = this.t;
        if (j <= 0) {
            this.f = false;
            return false;
        }
        synchronized (this) {
            try {
                long st = ek.st(this.ek);
                com.byazt.vej.st.l("SegmentDispatcher", "isAllContentDownloaded: firstOffset = ".concat(String.valueOf(st)));
                if (st >= j) {
                    this.f = true;
                    return true;
                }
                this.f = false;
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void dm() {
        if (this.x > 0) {
            this.c = System.currentTimeMillis();
            this.jf.st(this.ab, 0L);
        }
    }

    private lg e() {
        int i = 0;
        while (true) {
            lg iy = iy();
            if (iy == null) {
                return null;
            }
            t tVar = iy.st;
            if (tVar == null) {
                return iy;
            }
            if (iy.m() >= 2) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ix(currentTimeMillis);
            if (currentTimeMillis - tVar.re > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS && st(tVar, currentTimeMillis - ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, currentTimeMillis, 500L, 1.0d)) {
                if (this.qj) {
                    com.byazt.hd.ax.st("SegmentDispatcher", "obtainSegmentWhenNoNewSegment: isDownloadSpeedPoor segment = " + iy + ", owner.threadIndex = " + tVar.l);
                }
                return iy;
            }
            int i2 = i + 1;
            if (i > 2) {
                if (this.qj) {
                    com.byazt.hd.ax.st("SegmentDispatcher", "obtainSegmentWhenNoNewSegment: waitCount > 2, return segment = ".concat(String.valueOf(iy)));
                }
                return iy;
            }
            try {
                synchronized (this) {
                    wait(500L);
                }
                i = i2;
            } catch (InterruptedException unused) {
                return null;
            }
        }
    }

    private long ek() {
        Iterator<t> it = this.dm.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().ix();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long f() {
        if (this.re || this.mi) {
            return -1L;
        }
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            try {
                ix(currentTimeMillis);
                long v = this.ix.v();
                if (v > 0) {
                    long j = this.c;
                    if (j > 0 && currentTimeMillis - j > v && st(currentTimeMillis, v)) {
                        this.c = currentTimeMillis;
                        this.gi++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
    }

    private lg iy() {
        int m;
        lg lgVar = null;
        int i = Integer.MAX_VALUE;
        for (lg lgVar2 : this.ek) {
            if (st(lgVar2) > 0 && (m = lgVar2.m()) < i) {
                lgVar = lgVar2;
                i = m;
            }
        }
        return lgVar;
    }

    private void lg() {
        List<String> backUpUrls;
        int sl = this.ix.sl();
        if (sl <= 0) {
            this.sl = false;
            eb();
            return;
        }
        com.byazt.bk.l st = com.byazt.bk.l.st();
        st.st(this.st.getUrl(), this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        if (sl <= 2 || (backUpUrls = this.st.getBackUpUrls()) == null) {
            return;
        }
        for (String str : backUpUrls) {
            if (!TextUtils.isEmpty(str)) {
                st.st(str, this, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            }
        }
    }

    private iy m() {
        iy iyVar;
        synchronized (this) {
            try {
                int size = this.e % this.lg.size();
                if (this.ix.ix()) {
                    this.e++;
                }
                iyVar = this.lg.get(size);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iyVar;
    }

    private boolean sl() {
        Iterator<t> it = this.dm.iterator();
        while (it.hasNext()) {
            if (!it.next().mi()) {
                return false;
            }
        }
        return true;
    }

    private void t() {
        int size;
        if (this.t > 0 && (size = this.ek.size()) > 1) {
            ArrayList<lg> arrayList = null;
            int i = 0;
            for (int i2 = 1; i2 < size; i2++) {
                lg lgVar = this.ek.get(i);
                lg lgVar2 = this.ek.get(i2);
                if (lgVar.eb() > lgVar2.l() && lgVar2.st() <= 0 && lgVar2.st == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(lgVar2);
                    if (this.qj) {
                        com.byazt.hd.ax.ix("SegmentDispatcher", "clearCovered, covered = " + lgVar2 + ", prev = " + lgVar);
                    }
                } else if (lgVar2.eb() > lgVar.eb()) {
                    i++;
                }
            }
            if (arrayList != null) {
                for (lg lgVar3 : arrayList) {
                    this.ek.remove(lgVar3);
                    for (t tVar : this.dm) {
                        if (tVar.st == lgVar3) {
                            if (this.qj) {
                                com.byazt.hd.ax.ix("SegmentDispatcher", "clearCoveredSegmentLocked: reconnect, segment = " + lgVar3 + ", threadIndex = " + tVar.l);
                            }
                            tVar.st(true);
                        }
                    }
                }
            }
        }
    }

    private void v() {
        com.byazt.vej.st.l("SegmentDispatcher", "onComplete");
        this.l.l();
        synchronized (this.q) {
            this.q.notify();
        }
    }

    private void eb() {
        int i;
        if (this.t <= 0 || this.sl) {
            i = 1;
        } else {
            i = this.ix.st();
            int dm = (int) (this.t / this.ix.dm());
            if (i > dm) {
                i = dm;
            }
        }
        com.byazt.vej.st.l("SegmentDispatcher", "dispatchReadThread: totalLength = " + this.t + ", threadCount = " + i);
        int i2 = i > 0 ? i : 1;
        synchronized (this) {
            do {
                try {
                    if (this.dm.size() >= i2) {
                        break;
                    }
                    if (!this.mi && !this.re) {
                        st(m());
                    }
                    return;
                } finally {
                }
            } while (!this.ix.re());
        }
    }

    private void ix(List<lg> list) {
        long totalBytes = this.st.getTotalBytes();
        this.t = totalBytes;
        if (totalBytes <= 0) {
            this.t = this.st.getExpectFileLength();
            com.byazt.vej.st.l("SegmentDispatcher", "initSegments: getExpectFileLength = " + this.t);
        }
        synchronized (this) {
            try {
                this.ax.clear();
                if (list != null && !list.isEmpty()) {
                    Iterator<lg> it = list.iterator();
                    while (it.hasNext()) {
                        st((List<lg>) this.ax, new lg(it.next()), false);
                    }
                    k(this.ax);
                    l(this.ax);
                    com.byazt.vej.st.l("SegmentDispatcher", "initSegments: totalLength = " + this.t);
                }
                st((List<lg>) this.ax, new lg(0L, -1L), false);
                com.byazt.vej.st.l("SegmentDispatcher", "initSegments: totalLength = " + this.t);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k() throws BaseException {
        try {
            this.eb.st((k) this.l);
        } catch (e unused) {
        } catch (BaseException e) {
            com.byazt.vej.st.eb("SegmentDispatcher", "dispatchSegments: loopAndWrite e = ".concat(String.valueOf(e)));
            st(e);
            throw e;
        }
        if (this.mi || this.re) {
            return;
        }
        try {
            synchronized (this) {
                while (!this.ax.isEmpty()) {
                    try {
                        lg poll = this.ax.poll();
                        if (poll != null) {
                            st(this.ek, poll, true);
                        }
                    } finally {
                    }
                }
                l(this.ek);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        if (!this.i || this.iy == null) {
            if (this.st.getCurBytes() != this.st.getTotalBytes()) {
                com.byazt.eid.st.st(this.st, this.ek);
            }
            com.byazt.vej.st.l("SegmentDispatcher", "dispatchSegments::download finished");
        } else {
            com.byazt.vej.st.eb("SegmentDispatcher", "dispatchSegments: loopAndWrite  failedException = " + this.iy);
            throw this.iy;
        }
    }

    private void l() throws BaseException, InterruptedException {
        BaseException baseException;
        synchronized (this.q) {
            try {
                if (this.m == null && this.v == null) {
                    this.q.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.m == null && this.v == null && (baseException = this.iy) != null) {
            throw baseException;
        }
    }

    private void mi() {
        ax axVar = this.ix;
        this.p = axVar.m();
        this.x = axVar.v();
        this.dw = axVar.ek();
        int i = this.gi;
        if (i > 0) {
            this.jf.st(this.z, i);
        }
    }

    private void re() {
        this.lg.add(new iy(this.st.getUrl(), true));
        List<String> backUpUrls = this.st.getBackUpUrls();
        if (backUpUrls != null) {
            for (String str : backUpUrls) {
                if (!TextUtils.isEmpty(str)) {
                    this.lg.add(new iy(str, false));
                }
            }
        }
        this.ix.st(this.lg.size());
    }

    public boolean st(List<lg> list) throws BaseException, InterruptedException {
        try {
            re();
            ix(list);
            eb();
            mi();
            lg();
            long currentTimeMillis = System.currentTimeMillis();
            try {
                l();
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                this.st.increaseAllConnectTime(currentTimeMillis2);
                this.st.setFirstSpeedTime(currentTimeMillis2);
                if (!this.mi && !this.re) {
                    this.k.st(this.t);
                    dm();
                    k();
                    return true;
                }
                if (!this.mi && !this.re) {
                    com.byazt.vej.st.l("SegmentDispatcher", "finally pause");
                    ix();
                }
                this.jf.ix();
                return true;
            } catch (Throwable th) {
                long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis;
                this.st.increaseAllConnectTime(currentTimeMillis3);
                this.st.setFirstSpeedTime(currentTimeMillis3);
                throw th;
            }
        } finally {
            if (!this.mi && !this.re) {
                com.byazt.vej.st.l("SegmentDispatcher", "finally pause");
                ix();
            }
            this.jf.ix();
        }
    }

    private void l(List<lg> list) {
        long ix = ek.ix(list);
        com.byazt.vej.st.l("SegmentDispatcher", "checkDownloadBytes: getCurBytes = " + this.st.getCurBytes() + ", totalBytes = " + this.st.getTotalBytes() + ", downloadedBytes = " + ix);
        if (ix > this.st.getTotalBytes() && this.st.getTotalBytes() > 0) {
            ix = this.st.getTotalBytes();
        }
        if (this.st.getCurBytes() == this.st.getTotalBytes() || this.st.getCurBytes() == ix) {
            return;
        }
        this.st.setCurBytes(ix);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if ((r10.eb() - r24.eb()) < (r13 / 2)) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void eb(com.byazt.kwm.t r23, com.byazt.kwm.lg r24) throws com.byazt.kwm.m {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.kwm.v.eb(com.byazt.kwm.t, com.byazt.kwm.lg):void");
    }

    private void ix(String str, List<iy> list) {
        int st;
        if (this.qj) {
            Iterator<iy> it = list.iterator();
            while (it.hasNext()) {
                com.byazt.hd.ax.st("SegmentDispatcher", "addIpListLocked: urlRecord = ".concat(String.valueOf(it.next())));
            }
        }
        int sl = this.ix.sl();
        if ((sl == 1 || sl == 3) && (st = st(str)) >= 0 && st < this.lg.size()) {
            this.lg.addAll(st + 1, list);
        } else {
            this.lg.addAll(list);
        }
    }

    private List<iy> l(String str, List<InetAddress> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (InetAddress inetAddress : list) {
                if (inetAddress != null) {
                    String hostAddress = inetAddress.getHostAddress();
                    if (!TextUtils.isEmpty(hostAddress)) {
                        if (this.qj) {
                            com.byazt.hd.ax.st("SegmentDispatcher", "onDnsResolved: ip = ".concat(String.valueOf(hostAddress)));
                        }
                        iy iyVar = new iy(str, hostAddress);
                        LinkedList linkedList = (LinkedList) linkedHashMap.get(iyVar.l);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            linkedHashMap.put(iyVar.l, linkedList);
                        }
                        linkedList.add(iyVar);
                        i++;
                    }
                }
            }
            if (i > 0) {
                ArrayList arrayList = new ArrayList();
                do {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    z = false;
                    while (it.hasNext()) {
                        LinkedList linkedList2 = (LinkedList) ((Map.Entry) it.next()).getValue();
                        if (linkedList2 != null && !linkedList2.isEmpty()) {
                            arrayList.add((iy) linkedList2.pollFirst());
                            i--;
                            z = true;
                        }
                    }
                    if (i <= 0) {
                        break;
                    }
                } while (z);
                return arrayList;
            }
        }
        return null;
    }

    private void k(List<lg> list) {
        lg lgVar = list.get(0);
        long l = lgVar.l();
        if (l > 0) {
            lg lgVar2 = new lg(0L, l - 1);
            com.byazt.hd.ax.ix("SegmentDispatcher", "fixSegmentsLocked: first = " + lgVar + ", add new first = " + lgVar2);
            st(list, lgVar2, true);
        }
        Iterator<lg> it = list.iterator();
        if (it.hasNext()) {
            lg next = it.next();
            while (it.hasNext()) {
                lg next2 = it.next();
                if (next.re() < next2.l() - 1) {
                    com.byazt.vej.st.k("SegmentDispatcher", "fixSegment: segment = " + next + ", new end = " + (next2.l() - 1));
                    next.l(next2.l() - 1);
                }
                next = next2;
            }
        }
        lg lgVar3 = list.get(list.size() - 1);
        long totalBytes = this.st.getTotalBytes();
        if (totalBytes <= 0 || (lgVar3.re() != -1 && lgVar3.re() < totalBytes - 1)) {
            com.byazt.vej.st.k("SegmentDispatcher", "fixSegment: last segment = " + lgVar3 + ", new end=-1");
            lgVar3.l(-1L);
        }
    }

    private lg ix(t tVar, iy iyVar) {
        while (!this.ax.isEmpty()) {
            lg poll = this.ax.poll();
            if (poll != null) {
                st(this.ek, poll, true);
                if (st(poll) > 0 || this.t <= 0) {
                    return poll;
                }
            }
        }
        t();
        lg l = l(tVar, iyVar);
        if (l != null && st(l) > 0) {
            st(this.ek, l, true);
            return l;
        }
        lg e = e();
        if (e != null) {
            return e;
        }
        return null;
    }

    @Override // com.byazt.kwm.re
    public void ix(t tVar, lg lgVar) throws BaseException {
        synchronized (this) {
            eb(tVar, lgVar);
        }
    }

    @Override // com.byazt.bk.l.st
    public void st(String str, List<InetAddress> list) {
        List<iy> list2;
        if (this.mi || this.re) {
            return;
        }
        try {
            list2 = l(str, list);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            list2 = null;
        }
        synchronized (this) {
            if (list2 != null) {
                try {
                    ix(str, list2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.sl = false;
            this.ix.st(this.lg.size());
            com.byazt.hd.ax.st("SegmentDispatcher", "onDnsResolved: dispatchReadThread");
            eb();
        }
    }

    @Override // com.byazt.kwm.re
    public void ix(t tVar) {
        com.byazt.vej.st.l("SegmentDispatcher", "onReaderExit: threadIndex = " + tVar.l);
        synchronized (this) {
            try {
                tVar.l(true);
                this.dm.remove(tVar);
                t();
                if (!this.dm.isEmpty()) {
                    if (ax()) {
                        com.byazt.hd.ax.st("SegmentDispatcher", "onReaderExit: allContentDownloaded");
                        Iterator<t> it = this.dm.iterator();
                        while (it.hasNext()) {
                            it.next().eb();
                        }
                    }
                }
                v();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.kwm.re
    public void l(t tVar, lg lgVar) {
        synchronized (this) {
            try {
                if (lgVar.st == tVar) {
                    com.byazt.vej.st.l("SegmentDispatcher", "unApplySegment ".concat(String.valueOf(lgVar)));
                    lgVar.k(tVar.k());
                    lgVar.st = null;
                    tVar.st();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.kwm.re
    public eb k(t tVar, lg lgVar) throws BaseException {
        eb st;
        synchronized (this) {
            sl slVar = new sl(this.st, this.l, lgVar);
            this.eb.st(slVar);
            st = slVar.st();
        }
        return st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(t tVar) {
        synchronized (this) {
            try {
                iy k = k(tVar);
                if (k == null) {
                    return false;
                }
                return tVar.st(k);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int st(String str) {
        int size = this.lg.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(this.lg.get(i).st, str)) {
                return i;
            }
        }
        return -1;
    }

    private iy k(t tVar) {
        iy iyVar;
        Iterator<iy> it = this.lg.iterator();
        iy iyVar2 = null;
        while (true) {
            if (!it.hasNext()) {
                iyVar = null;
                break;
            }
            iyVar = it.next();
            if (iyVar != tVar.ix && !iyVar.k()) {
                if (iyVar2 == null) {
                    iyVar2 = iyVar;
                }
                if (iyVar.st() <= 0) {
                    break;
                }
            }
        }
        if (this.ix.ix()) {
            if (iyVar != null) {
                return iyVar;
            }
            if (this.ix.l()) {
                return null;
            }
        }
        return iyVar2;
    }

    private void st(List<lg> list, lg lgVar, boolean z) {
        long l = lgVar.l();
        int size = list.size();
        int i = 0;
        while (i < size && l >= list.get(i).l()) {
            i++;
        }
        list.add(i, lgVar);
        if (z) {
            lgVar.st(size);
        }
    }

    private void ix(t tVar, lg lgVar, iy iyVar, com.byazt.yon.k kVar) throws BaseException, com.byazt.leu.lg {
        t tVar2 = lgVar.st;
        if (tVar2 != null && tVar2 != tVar) {
            throw new m(1, "segment already has an owner");
        }
        if (tVar.dm() == lgVar.eb()) {
            if (!kVar.ix()) {
                if (lgVar.eb() <= 0) {
                    com.byazt.vej.st.eb("SegmentDispatcher", "parseHttpResponse: segment.getCurrentOffsetRead = " + lgVar.eb());
                    if (!kVar.st()) {
                        throw new com.byazt.leu.ix(1004, kVar.l, "2: response code error : " + kVar.l + " segment=" + lgVar);
                    }
                } else {
                    throw new com.byazt.leu.ix(1004, kVar.l, "1: response code error : " + kVar.l + " segment=" + lgVar);
                }
            }
            if (iyVar.k) {
                if (this.m == null) {
                    this.m = kVar;
                    synchronized (this.q) {
                        this.q.notify();
                    }
                    com.byazt.zrc.re reVar = this.k;
                    if (reVar != null) {
                        reVar.st(iyVar.st, kVar.ix, lgVar.eb());
                    }
                    long m = kVar.m();
                    if (m > 0) {
                        for (lg lgVar2 : this.ek) {
                            if (lgVar2.re() <= 0 || lgVar2.re() > m - 1) {
                                lgVar2.l(m - 1);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            st(kVar);
            if (this.v == null) {
                this.v = kVar;
                if (this.st.getTotalBytes() <= 0) {
                    long m2 = kVar.m();
                    com.byazt.vej.st.l("SegmentDispatcher", "checkSegmentHttpResponse:len=" + m2 + ",url=" + iyVar.st);
                    this.st.setTotalBytes(m2);
                }
                synchronized (this.q) {
                    this.q.notify();
                }
                return;
            }
            return;
        }
        throw new m(5, "applySegment");
    }

    private lg l(t tVar, iy iyVar) {
        String str;
        int size = this.ek.size();
        long j = -1;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            long st = st(i2, size);
            if (st > j) {
                i = i2;
                j = st;
            }
        }
        long mi = this.ix.mi();
        long lg = this.ix.lg();
        if (i < 0 || j <= mi) {
            return null;
        }
        lg lgVar = this.ek.get(i);
        int ax = this.ek.size() < this.dm.size() ? 2 : this.ix.ax();
        if (ax == 1) {
            t tVar2 = lgVar.st;
            if (tVar2 != null) {
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - 4000;
                long st2 = tVar2.st(j2, currentTimeMillis);
                long st3 = tVar.st(j2, currentTimeMillis);
                float f = (st2 <= 0 || st3 <= 0) ? -1.0f : st3 / (st2 + st3);
                if (f == -1.0f) {
                    long ix = tVar2.ix();
                    long ix2 = tVar.ix();
                    if (ix > 0 && ix2 > 0) {
                        f = ix2 / (ix + ix2);
                    }
                }
                if (f > 0.0f) {
                    float f2 = f * 0.9f;
                    long j3 = (long) (j * f2);
                    if (j3 < mi) {
                        j3 = mi;
                    }
                    if (lg <= 0 || j3 <= lg) {
                        lg = j3;
                    }
                    long j4 = mi / 2;
                    long j5 = j - j4;
                    if (lg > j5) {
                        lg = j5;
                    } else if (lg < j4) {
                        lg = j4;
                    }
                    lg lgVar2 = new lg(lgVar.eb() + (j - lg), lgVar.re());
                    com.byazt.vej.st.l("SegmentDispatcher", "obtainSegment: parent = " + lgVar + ", child = " + lgVar2 + ", maxRemainBytes = " + j + ", childLength = " + lg + ", ratio = " + f2 + ", threadIndex = " + tVar.l);
                    return lgVar2;
                }
            }
            str = "SegmentDispatcher";
        } else {
            if (ax == 2) {
                long curBytes = this.t - this.st.getCurBytes();
                float k = k(tVar, iyVar);
                long j6 = (long) (curBytes * k);
                if (j6 < mi) {
                    j6 = mi;
                }
                if (lg <= 0 || j6 <= lg) {
                    lg = j6;
                }
                long j7 = mi / 2;
                long j8 = j - j7;
                if (lg > j8) {
                    lg = j8;
                } else if (lg < j7) {
                    lg = j7;
                }
                lg lgVar3 = new lg(lgVar.eb() + (j - lg), lgVar.re());
                com.byazt.vej.st.l("SegmentDispatcher", "obtainSegment: parent = " + lgVar + ", child = " + lgVar3 + ", maxRemainBytes = " + j + ", childLength = " + lg + ", ratio = " + k + ", threadIndex = " + tVar.l);
                return lgVar3;
            }
            str = "SegmentDispatcher";
        }
        lg lgVar4 = new lg(lgVar.eb() + (j / 2), lgVar.re());
        com.byazt.vej.st.l(str, "obtainSegment: parent = " + lgVar + ",child = " + lgVar4);
        return lgVar4;
    }

    private float k(t tVar, iy iyVar) {
        long ix = tVar.ix();
        int size = this.dm.size();
        if (size <= 1) {
            size = this.ix.st();
        }
        float f = 1.0f;
        if (ix <= 0) {
            float t = this.ix.t();
            if (t <= 0.0f || t >= 1.0f) {
                t = 1.0f / size;
            }
            if (tVar.l == 0) {
                return t;
            }
            if (size > 1) {
                f = 1.0f - t;
                size--;
            }
        } else {
            long ek = ek();
            if (ek > ix) {
                return ix / ek;
            }
        }
        return f / size;
    }

    private void st(iy iyVar) {
        t tVar = new t(this.st, this, this.l, iyVar, this.dm.size());
        this.dm.add(tVar);
        tVar.st(com.byazt.juy.l.iy().submit(tVar));
    }

    @Override // com.byazt.kwm.re
    public void st(t tVar) {
        if (this.qj) {
            com.byazt.vej.st.l("SegmentDispatcher", "onReaderRun, threadIndex = " + tVar.l);
        }
    }

    @Override // com.byazt.kwm.re
    public lg st(t tVar, iy iyVar) {
        if (this.re || this.mi) {
            return null;
        }
        synchronized (this) {
            try {
                lg ix = ix(tVar, iyVar);
                if (ix != null) {
                    ix.dm();
                    if (ix.m() > 1) {
                        return new lg(ix);
                    }
                }
                return ix;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.kwm.re
    public void st(t tVar, lg lgVar) {
        synchronized (this) {
            lgVar.lg();
        }
    }

    @Override // com.byazt.kwm.re
    public void st(t tVar, lg lgVar, iy iyVar, com.byazt.yon.k kVar) throws BaseException, com.byazt.leu.lg {
        synchronized (this) {
            try {
                if (!this.re && !this.mi) {
                    ix(tVar, lgVar, iyVar, kVar);
                    tVar.ix(false);
                    if (this.t <= 0) {
                        long totalBytes = this.st.getTotalBytes();
                        this.t = totalBytes;
                        if (totalBytes <= 0) {
                            this.t = kVar.m();
                        }
                        eb();
                    } else if (this.ix.re()) {
                        eb();
                    }
                } else {
                    throw new e(x.bs);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ix() {
        com.byazt.vej.st.l("SegmentDispatcher", "pause1");
        this.mi = true;
        synchronized (this) {
            try {
                Iterator<t> it = this.dm.iterator();
                while (it.hasNext()) {
                    it.next().eb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.eb.ix();
        this.l.l();
    }

    @Override // com.byazt.kwm.re
    public void st(t tVar, iy iyVar, lg lgVar, BaseException baseException, int i, int i2) {
        boolean ix = com.byazt.eox.re.ix(baseException);
        int errorCode = baseException.getErrorCode();
        if (errorCode == 1047 || errorCode == 1074 || errorCode == 1055) {
            ix = true;
        }
        if (ix || i >= i2) {
            l(tVar);
        }
    }

    @Override // com.byazt.kwm.re
    public void st(t tVar, iy iyVar, lg lgVar, BaseException baseException) {
        synchronized (this) {
            try {
                com.byazt.vej.st.eb("SegmentDispatcher", "onSegmentFailed: segment = " + lgVar + ", e = " + baseException);
                tVar.ix(true);
                if (tVar.l == 0) {
                    this.iy = baseException;
                }
                if (sl()) {
                    if (this.iy == null) {
                        this.iy = baseException;
                    }
                    this.i = true;
                    st(this.iy);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void ix(long j) {
        this.g.st(this.st.getCurBytes(), j);
        Iterator<t> it = this.dm.iterator();
        while (it.hasNext()) {
            it.next().ix(j);
        }
    }

    private void st(BaseException baseException) {
        com.byazt.vej.st.eb("SegmentDispatcher", "onError, e = ".concat(String.valueOf(baseException)));
        this.iy = baseException;
        this.l.l();
        synchronized (this) {
            try {
                Iterator<t> it = this.dm.iterator();
                while (it.hasNext()) {
                    it.next().eb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void st(com.byazt.yon.k kVar) throws BaseException {
        com.byazt.yon.k kVar2 = this.m;
        if (kVar2 == null && (kVar2 = this.v) == null) {
            return;
        }
        long m = kVar.m();
        long m2 = kVar2.m();
        if (m != m2) {
            String str = "total len not equals,len=" + m + ",sLen=" + m2 + ",code=" + kVar.l + ",sCode=" + kVar2.l + ",range=" + kVar.eb() + ",sRange = " + kVar2.eb() + ",url = " + kVar.st + ",sUrl=" + kVar2.st;
            com.byazt.vej.st.eb("SegmentDispatcher", str);
            if (m > 0 && m2 > 0) {
                throw new BaseException(1074, str);
            }
        }
        String l = kVar.l();
        String l2 = kVar2.l();
        if (TextUtils.equals(l, l2)) {
            return;
        }
        String str2 = "etag not equals with main url, etag = " + l + ", mainEtag = " + l2;
        com.byazt.vej.st.eb("SegmentDispatcher", str2);
        if (!TextUtils.isEmpty(l) && !TextUtils.isEmpty(l2) && !l.equalsIgnoreCase(l2)) {
            throw new BaseException(1074, str2);
        }
    }

    public void st() {
        com.byazt.vej.st.l("SegmentDispatcher", CommonNetImpl.CANCEL);
        this.re = true;
        synchronized (this) {
            try {
                Iterator<t> it = this.dm.iterator();
                while (it.hasNext()) {
                    it.next().eb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.eb.st();
        this.l.l();
    }

    private int st(long j) {
        int size = this.ek.size();
        for (int i = 0; i < size; i++) {
            lg lgVar = this.ek.get(i);
            if (lgVar.l() == j) {
                return i;
            }
            if (lgVar.l() > j) {
                return -1;
            }
        }
        return -1;
    }

    private long st(int i, int i2) {
        lg lgVar = this.ek.get(i);
        long st = st(lgVar);
        int i3 = i + 1;
        lg lgVar2 = i3 < i2 ? this.ek.get(i3) : null;
        if (lgVar2 == null) {
            return st;
        }
        long l = lgVar2.l() - lgVar.eb();
        return st == -1 ? l : Math.min(st, l);
    }

    private long st(lg lgVar) {
        long ix = lgVar.ix();
        if (ix != -1) {
            return ix;
        }
        long j = this.t;
        return j > 0 ? j - lgVar.eb() : ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t st(boolean z, long j, long j2) {
        t tVar = null;
        for (t tVar2 : this.dm) {
            if (tVar2.l != 0 || z) {
                if (tVar2.k > 0 && tVar2.eb <= 0 && j - tVar2.k > j2 && (tVar == null || tVar2.k < tVar.k)) {
                    tVar = tVar2;
                }
            }
        }
        return tVar;
    }

    private boolean st(t tVar, long j, long j2, long j3, double d) {
        if (tVar.re <= 0) {
            return false;
        }
        long ix = this.g.ix(j, j2);
        int size = this.dm.size();
        long j4 = size > 0 ? ix / size : ix;
        long st = tVar.st(j, j2);
        if (st >= j3 && st >= j4 * d) {
            return false;
        }
        com.byazt.hd.ax.st("SegmentDispatcher", "isDownloadSpeedPoor: totalSpeed = " + ix + ", threadAvgSpeed = " + j4 + ", poorSpeed = " + j3 + ", speed = " + st + ",threadIndex = " + tVar.l);
        return true;
    }

    private boolean st(long j, long j2) {
        long j3 = j - j2;
        long ix = this.g.ix(j3, j);
        int size = this.dm.size();
        if (size > 0) {
            ix /= size;
        }
        t st = st(j3, j, (long) Math.max(10.0f, ix * this.dw), size / 2);
        if (st != null) {
            l(st);
            com.byazt.vej.st.k("SegmentDispatcher", "handlePoorReadThread: reconnect for poor speed, threadIndex = " + st.l);
            st.re();
            return true;
        }
        t st2 = st(true, j, j2);
        if (st2 == null) {
            return false;
        }
        l(st2);
        com.byazt.vej.st.k("SegmentDispatcher", "handlePoorReadThread: reconnect for connect timeout, threadIndex = " + st2.l);
        st2.re();
        return true;
    }

    private t st(long j, long j2, long j3, int i) {
        int i2;
        long j4 = Long.MAX_VALUE;
        int i3 = 0;
        t tVar = null;
        for (t tVar2 : this.dm) {
            if (tVar2.re > 0) {
                int i4 = i3 + 1;
                if (tVar2.re < j) {
                    i2 = i4;
                    long st = tVar2.st(j, j2);
                    if (this.qj) {
                        com.byazt.hd.ax.st("SegmentDispatcher", "findPoorReadThread: speed = " + st + ", threadIndex = " + tVar2.l);
                    }
                    if (st >= 0 && st < j4) {
                        j4 = st;
                        tVar = tVar2;
                    }
                } else {
                    i2 = i4;
                }
                i3 = i2;
            }
        }
        if (tVar == null || i3 < i || j4 >= j3) {
            return null;
        }
        com.byazt.vej.st.l("SegmentDispatcher", "findPoorReadThread: ----------- minSpeed = " + j4 + ", threadIndex = " + tVar.l);
        return tVar;
    }
}
