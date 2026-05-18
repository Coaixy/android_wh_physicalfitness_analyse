package com.byazt.li;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final st ix = new st();
    public final List<View> l = new ArrayList();
    public final InterfaceC0204ix st;

    /* renamed from: com.byazt.li.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0204ix {
        View ix(int i);

        RecyclerView.p ix(View view);

        void ix();

        void k(View view);

        void l(int i);

        void l(View view);

        int st();

        int st(View view);

        void st(int i);

        void st(View view, int i);

        void st(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    public ix(InterfaceC0204ix interfaceC0204ix) {
        this.st = interfaceC0204ix;
    }

    private boolean dm(View view) {
        if (!this.l.remove(view)) {
            return false;
        }
        this.st.k(view);
        return true;
    }

    private void mi(View view) {
        this.l.add(view);
        this.st.l(view);
    }

    private int re(int i) {
        if (i < 0) {
            return -1;
        }
        int st2 = this.st.st();
        int i2 = i;
        while (i2 < st2) {
            int eb = i - (i2 - this.ix.eb(i2));
            if (eb == 0) {
                while (this.ix.l(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += eb;
        }
        return -1;
    }

    public void eb(int i) {
        int re = re(i);
        this.ix.k(re);
        this.st.l(re);
    }

    public View ix(int i) {
        return this.st.ix(re(i));
    }

    public View k(int i) {
        return this.st.ix(i);
    }

    public View l(int i) {
        int size = this.l.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.l.get(i2);
            RecyclerView.p ix = this.st.ix(view);
            if (ix.k() == i && !ix.ax() && !ix.iy()) {
                return view;
            }
        }
        return null;
    }

    public void st(View view, boolean z) {
        st(view, -1, z);
    }

    public String toString() {
        return this.ix.toString() + ", hidden list:" + this.l.size();
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 29})
    public static class st {
        public st ix;
        public long st = 0;

        private void ix() {
            if (this.ix == null) {
                this.ix = new st();
            }
        }

        public int eb(int i) {
            st stVar = this.ix;
            return stVar == null ? i >= 64 ? Long.bitCount(this.st) : Long.bitCount(this.st & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.st & ((1 << i) - 1)) : stVar.eb(i - 64) + Long.bitCount(this.st);
        }

        public void insert(int i, boolean z) {
            if (i >= 64) {
                ix();
                this.ix.insert(i - 64, z);
                return;
            }
            long j = this.st;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.st = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                st(i);
            } else {
                ix(i);
            }
            if (z2 || this.ix != null) {
                ix();
                this.ix.insert(0, z2);
            }
        }

        public boolean k(int i) {
            if (i >= 64) {
                ix();
                return this.ix.k(i - 64);
            }
            long j = 1 << i;
            long j2 = this.st;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.st = j3;
            long j4 = j - 1;
            this.st = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            st stVar = this.ix;
            if (stVar != null) {
                if (stVar.l(0)) {
                    st(63);
                }
                this.ix.k(0);
            }
            return z;
        }

        public boolean l(int i) {
            if (i < 64) {
                return (this.st & (1 << i)) != 0;
            }
            ix();
            return this.ix.l(i - 64);
        }

        public void st(int i) {
            if (i < 64) {
                this.st |= 1 << i;
            } else {
                ix();
                this.ix.st(i - 64);
            }
        }

        public String toString() {
            if (this.ix == null) {
                return Long.toBinaryString(this.st);
            }
            return this.ix.toString() + "xx" + Long.toBinaryString(this.st);
        }

        public void ix(int i) {
            if (i >= 64) {
                st stVar = this.ix;
                if (stVar != null) {
                    stVar.ix(i - 64);
                    return;
                }
                return;
            }
            this.st &= ~(1 << i);
        }

        public void st() {
            this.st = 0L;
            st stVar = this.ix;
            if (stVar != null) {
                stVar.st();
            }
        }
    }

    public void k(View view) {
        int st2 = this.st.st(view);
        if (st2 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide ".concat(String.valueOf(view)));
        }
        this.ix.st(st2);
        mi(view);
    }

    public void st(View view, int i, boolean z) {
        int st2 = i < 0 ? this.st.st() : re(i);
        this.ix.insert(st2, z);
        if (z) {
            mi(view);
        }
        this.st.st(view, st2);
    }

    public int ix() {
        return this.st.st() - this.l.size();
    }

    public void eb(View view) {
        int st2 = this.st.st(view);
        if (st2 >= 0) {
            if (this.ix.l(st2)) {
                this.ix.ix(st2);
                dm(view);
                return;
            }
            throw new RuntimeException("trying to unhide a view that was not hidden".concat(String.valueOf(view)));
        }
        throw new IllegalArgumentException("view is not a child, cannot hide ".concat(String.valueOf(view)));
    }

    public int ix(View view) {
        int st2 = this.st.st(view);
        if (st2 == -1 || this.ix.l(st2)) {
            return -1;
        }
        return st2 - this.ix.eb(st2);
    }

    public boolean re(View view) {
        int st2 = this.st.st(view);
        if (st2 == -1) {
            dm(view);
            return true;
        }
        if (!this.ix.l(st2)) {
            return false;
        }
        this.ix.k(st2);
        dm(view);
        this.st.st(st2);
        return true;
    }

    public int l() {
        return this.st.st();
    }

    public boolean l(View view) {
        return this.l.contains(view);
    }

    public void st(View view) {
        int st2 = this.st.st(view);
        if (st2 >= 0) {
            if (this.ix.k(st2)) {
                dm(view);
            }
            this.st.st(st2);
        }
    }

    public void st(int i) {
        int re = re(i);
        View ix = this.st.ix(re);
        if (ix != null) {
            if (this.ix.k(re)) {
                dm(ix);
            }
            this.st.st(re);
        }
    }

    public void st() {
        this.ix.st();
        for (int size = this.l.size() - 1; size >= 0; size--) {
            this.st.k(this.l.get(size));
            this.l.remove(size);
        }
        this.st.ix();
    }

    public void st(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int re;
        if (i < 0) {
            re = this.st.st();
        } else {
            re = re(i);
        }
        this.ix.insert(re, z);
        if (z) {
            mi(view);
        }
        this.st.st(view, re, layoutParams);
    }
}
