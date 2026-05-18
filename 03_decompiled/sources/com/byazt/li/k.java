package com.byazt.li;

import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k implements Runnable {
    public long k;
    public long l;
    public static final ThreadLocal<k> st = new ThreadLocal<>();
    public static Comparator<ix> eb = new Comparator<ix>() { // from class: com.byazt.li.k.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(ix ixVar, ix ixVar2) {
            RecyclerView recyclerView = ixVar.k;
            if ((recyclerView == null) != (ixVar2.k == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = ixVar.st;
            if (z != ixVar2.st) {
                return z ? -1 : 1;
            }
            int i = ixVar2.ix - ixVar.ix;
            if (i != 0) {
                return i;
            }
            int i2 = ixVar.l - ixVar2.l;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    };
    public ArrayList<RecyclerView> ix = new ArrayList<>();
    public ArrayList<ix> re = new ArrayList<>();

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix {
        public int eb;
        public int ix;
        public RecyclerView k;
        public int l;
        public boolean st;

        public void st() {
            this.st = false;
            this.ix = 0;
            this.l = 0;
            this.k = null;
            this.eb = 0;
        }
    }

    public void ix(RecyclerView recyclerView) {
        this.ix.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.byazt.zb.st.st("RV Prefetch");
            if (!this.ix.isEmpty()) {
                int size = this.ix.size();
                long j = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.ix.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    st(TimeUnit.MILLISECONDS.toNanos(j) + this.k);
                }
            }
        } finally {
            this.l = 0L;
            com.byazt.zb.st.st();
        }
    }

    public void st(RecyclerView recyclerView) {
        this.ix.add(recyclerView);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st implements RecyclerView.lg.st {
        public int ix;
        public int k;
        public int[] l;
        public int st;

        @Override // com.byazt.li.RecyclerView.lg.st
        public void ix(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.k;
            int i4 = i3 * 2;
            int[] iArr = this.l;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.l = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.l = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.l;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.k++;
        }

        public void st(int i, int i2) {
            this.st = i;
            this.ix = i2;
        }

        public void st(RecyclerView recyclerView, boolean z) {
            this.k = 0;
            int[] iArr = this.l;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.lg lgVar = recyclerView.ax;
            if (recyclerView.t == null || lgVar == null || !lgVar.ax()) {
                return;
            }
            if (z) {
                if (!recyclerView.re.k()) {
                    lgVar.st(recyclerView.t.st(), this);
                }
            } else if (!recyclerView.jf()) {
                lgVar.st(this.st, this.ix, recyclerView.z, this);
            }
            int i = this.k;
            if (i > lgVar.e) {
                lgVar.e = i;
                lgVar.iy = z;
                recyclerView.eb.ix();
            }
        }

        public boolean st(int i) {
            if (this.l != null) {
                int i2 = this.k * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.l[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void st() {
            int[] iArr = this.l;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.k = 0;
        }
    }

    private void ix(long j) {
        for (int i = 0; i < this.re.size(); i++) {
            ix ixVar = this.re.get(i);
            if (ixVar.k == null) {
                return;
            }
            st(ixVar, j);
            ixVar.st();
        }
    }

    public void st(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.l == 0) {
            this.l = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.qj.st(i, i2);
    }

    private void st() {
        ix ixVar;
        int size = this.ix.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.ix.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.qj.st(recyclerView, false);
                i += recyclerView.qj.k;
            }
        }
        this.re.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.ix.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                st stVar = recyclerView2.qj;
                int abs = Math.abs(stVar.st) + Math.abs(stVar.ix);
                for (int i5 = 0; i5 < stVar.k * 2; i5 += 2) {
                    if (i3 >= this.re.size()) {
                        ixVar = new ix();
                        this.re.add(ixVar);
                    } else {
                        ixVar = this.re.get(i3);
                    }
                    int[] iArr = stVar.l;
                    int i6 = iArr[i5 + 1];
                    ixVar.st = i6 <= abs;
                    ixVar.ix = abs;
                    ixVar.l = i6;
                    ixVar.k = recyclerView2;
                    ixVar.eb = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.re, eb);
    }

    public static boolean st(RecyclerView recyclerView, int i) {
        int l = recyclerView.mi.l();
        for (int i2 = 0; i2 < l; i2++) {
            RecyclerView.p eb2 = RecyclerView.eb(recyclerView.mi.k(i2));
            if (eb2.l == i && !eb2.ax()) {
                return true;
            }
        }
        return false;
    }

    private RecyclerView.p st(RecyclerView recyclerView, int i, long j) {
        if (st(recyclerView, i)) {
            return null;
        }
        RecyclerView.e eVar = recyclerView.eb;
        try {
            recyclerView.sl();
            RecyclerView.p st2 = eVar.st(i, false, j);
            if (st2 != null) {
                if (st2.e() && !st2.ax()) {
                    eVar.st(st2.st);
                } else {
                    eVar.st(st2, false);
                }
            }
            recyclerView.ix(false);
            return st2;
        } catch (Throwable th) {
            recyclerView.ix(false);
            throw th;
        }
    }

    private void st(RecyclerView recyclerView, long j) {
        if (recyclerView != null) {
            if (recyclerView.p && recyclerView.mi.l() != 0) {
                recyclerView.l();
            }
            st stVar = recyclerView.qj;
            stVar.st(recyclerView, true);
            if (stVar.k != 0) {
                try {
                    com.byazt.zb.st.st("RV Nested Prefetch");
                    recyclerView.z.st(recyclerView.t);
                    for (int i = 0; i < stVar.k * 2; i += 2) {
                        st(recyclerView, stVar.l[i], j);
                    }
                } finally {
                    com.byazt.zb.st.st();
                }
            }
        }
    }

    private void st(ix ixVar, long j) {
        RecyclerView.p st2 = st(ixVar.k, ixVar.eb, ixVar.st ? Long.MAX_VALUE : j);
        if (st2 == null || st2.ix == null || !st2.e() || st2.ax()) {
            return;
        }
        st(st2.ix.get(), j);
    }

    public void st(long j) {
        st();
        ix(j);
    }
}
