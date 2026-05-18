package com.byazt.li;

import com.byazt.dl.k;
import com.byazt.li.RecyclerView;
import com.byazt.li.mi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements mi.st {
    public int dm;
    public final boolean eb;
    public final ArrayList<ix> ix;
    public Runnable k;
    public final InterfaceC0205st l;
    public k.st<ix> mi;
    public final mi re;
    public final ArrayList<ix> st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 100})
    public static class ix {
        public int ix;
        public int k;
        public Object l;
        public int st;

        public ix(int i, int i2, int i3, Object obj) {
            this.st = i;
            this.ix = i2;
            this.k = i3;
            this.l = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ix ixVar = (ix) obj;
            int i = this.st;
            if (i != ixVar.st) {
                return false;
            }
            if (i == 8 && Math.abs(this.k - this.ix) == 1 && this.k == ixVar.ix && this.ix == ixVar.k) {
                return true;
            }
            if (this.k != ixVar.k || this.ix != ixVar.ix) {
                return false;
            }
            Object obj2 = this.l;
            if (obj2 != null) {
                if (!obj2.equals(ixVar.l)) {
                    return false;
                }
            } else if (ixVar.l != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.st * 31) + this.ix) * 31) + this.k;
        }

        public String st() {
            int i = this.st;
            return i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : f.R : com.kuaishou.weapon.p0.t.w : "add";
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + st() + ",s:" + this.ix + "c:" + this.k + ",p:" + this.l + "]";
        }
    }

    /* renamed from: com.byazt.li.st$st, reason: collision with other inner class name */
    public interface InterfaceC0205st {
        void ix(int i, int i2);

        void k(int i, int i2);

        void l(int i, int i2);

        RecyclerView.p st(int i);

        void st(int i, int i2);

        void st(int i, int i2, Object obj);
    }

    public st(InterfaceC0205st interfaceC0205st) {
        this(interfaceC0205st, false);
    }

    private void eb(ix ixVar) {
        int i;
        int i2 = ixVar.st;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int ix2 = ix(ixVar.ix, i2);
        int i3 = ixVar.ix;
        int i4 = ixVar.st;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update.".concat(String.valueOf(ixVar)));
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < ixVar.k; i6++) {
            int ix3 = ix(ixVar.ix + (i * i6), ixVar.st);
            int i7 = ixVar.st;
            if (i7 == 2 ? ix3 != ix2 : !(i7 == 4 && ix3 == ix2 + 1)) {
                ix st = st(i7, ix2, i5, ixVar.l);
                st(st, i3);
                st(st);
                if (ixVar.st == 4) {
                    i3 += i5;
                }
                i5 = 1;
                ix2 = ix3;
            } else {
                i5++;
            }
        }
        Object obj = ixVar.l;
        st(ixVar);
        if (i5 > 0) {
            ix st2 = st(ixVar.st, ix2, i5, obj);
            st(st2, i3);
            st(st2);
        }
    }

    private void k(ix ixVar) {
        int i = ixVar.ix;
        int i2 = ixVar.k + i;
        int i3 = 0;
        boolean z = -1;
        int i4 = i;
        while (i < i2) {
            if (this.l.st(i) != null || k(i)) {
                if (!z) {
                    eb(st(4, i4, i3, ixVar.l));
                    i4 = i;
                    i3 = 0;
                }
                z = true;
            } else {
                if (z) {
                    mi(st(4, i4, i3, ixVar.l));
                    i4 = i;
                    i3 = 0;
                }
                z = false;
            }
            i3++;
            i++;
        }
        if (i3 != ixVar.k) {
            Object obj = ixVar.l;
            st(ixVar);
            ixVar = st(4, i4, i3, obj);
        }
        if (z) {
            mi(ixVar);
        } else {
            eb(ixVar);
        }
    }

    private void mi(ix ixVar) {
        this.ix.add(ixVar);
        int i = ixVar.st;
        if (i == 1) {
            this.l.l(ixVar.ix, ixVar.k);
            return;
        }
        if (i == 2) {
            this.l.ix(ixVar.ix, ixVar.k);
        } else if (i == 4) {
            this.l.st(ixVar.ix, ixVar.k, ixVar.l);
        } else {
            if (i != 8) {
                throw new IllegalArgumentException("Unknown update op type for ".concat(String.valueOf(ixVar)));
            }
            this.l.k(ixVar.ix, ixVar.k);
        }
    }

    private void re(ix ixVar) {
        mi(ixVar);
    }

    public void ix() {
        this.re.st(this.st);
        int size = this.st.size();
        for (int i = 0; i < size; i++) {
            ix ixVar = this.st.get(i);
            int i2 = ixVar.st;
            if (i2 == 1) {
                re(ixVar);
            } else if (i2 == 2) {
                l(ixVar);
            } else if (i2 == 4) {
                k(ixVar);
            } else if (i2 == 8) {
                ix(ixVar);
            }
            Runnable runnable = this.k;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.st.clear();
    }

    public void l() {
        int size = this.ix.size();
        for (int i = 0; i < size; i++) {
            this.ix.get(i);
        }
        st(this.ix);
        this.dm = 0;
    }

    public void st() {
        st(this.st);
        st(this.ix);
        this.dm = 0;
    }

    public st(InterfaceC0205st interfaceC0205st, boolean z) {
        this.mi = new k.ix(30);
        this.st = new ArrayList<>();
        this.ix = new ArrayList<>();
        this.dm = 0;
        this.l = interfaceC0205st;
        this.eb = z;
        this.re = new mi(this);
    }

    public boolean re() {
        return (this.ix.isEmpty() || this.st.isEmpty()) ? false : true;
    }

    public void st(ix ixVar, int i) {
        int i2 = ixVar.st;
        if (i2 == 2) {
            this.l.st(i, ixVar.k);
        } else {
            if (i2 == 4) {
                this.l.st(i, ixVar.k, ixVar.l);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    private void l(ix ixVar) {
        boolean z;
        char c;
        int i = ixVar.ix;
        int i2 = ixVar.k + i;
        char c2 = 65535;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.l.st(i3) != null || k(i3)) {
                if (c2 == 0) {
                    eb(st(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 1;
            } else {
                if (c2 == 1) {
                    mi(st(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                c = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            c2 = c;
        }
        if (i4 != ixVar.k) {
            st(ixVar);
            ixVar = st(2, i, i4, null);
        }
        if (c2 == 0) {
            eb(ixVar);
        } else {
            mi(ixVar);
        }
    }

    public boolean st(int i) {
        return (i & this.dm) != 0;
    }

    public int st(int i, int i2) {
        int size = this.ix.size();
        while (i2 < size) {
            ix ixVar = this.ix.get(i2);
            int i3 = ixVar.st;
            if (i3 == 8) {
                int i4 = ixVar.ix;
                if (i4 == i) {
                    i = ixVar.k;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (ixVar.k <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = ixVar.ix;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = ixVar.k;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += ixVar.k;
                }
            }
            i2++;
        }
        return i;
    }

    private void ix(ix ixVar) {
        mi(ixVar);
    }

    private int ix(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.ix.size() - 1; size >= 0; size--) {
            ix ixVar = this.ix.get(size);
            int i5 = ixVar.st;
            if (i5 == 8) {
                int i6 = ixVar.ix;
                int i7 = ixVar.k;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            ixVar.ix = i6 + 1;
                            ixVar.k = i7 + 1;
                        } else if (i2 == 2) {
                            ixVar.ix = i6 - 1;
                            ixVar.k = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        ixVar.k = i7 + 1;
                    } else if (i2 == 2) {
                        ixVar.k = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        ixVar.ix = i6 + 1;
                    } else if (i2 == 2) {
                        ixVar.ix = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = ixVar.ix;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= ixVar.k;
                    } else if (i5 == 2) {
                        i += ixVar.k;
                    }
                } else if (i2 == 1) {
                    ixVar.ix = i8 + 1;
                } else if (i2 == 2) {
                    ixVar.ix = i8 - 1;
                }
            }
        }
        for (int size2 = this.ix.size() - 1; size2 >= 0; size2--) {
            ix ixVar2 = this.ix.get(size2);
            if (ixVar2.st == 8) {
                int i9 = ixVar2.k;
                if (i9 == ixVar2.ix || i9 < 0) {
                    this.ix.remove(size2);
                    st(ixVar2);
                }
            } else if (ixVar2.k <= 0) {
                this.ix.remove(size2);
                st(ixVar2);
            }
        }
        return i;
    }

    private boolean k(int i) {
        int size = this.ix.size();
        for (int i2 = 0; i2 < size; i2++) {
            ix ixVar = this.ix.get(i2);
            int i3 = ixVar.st;
            if (i3 == 8) {
                if (st(ixVar.k, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = ixVar.ix;
                int i5 = ixVar.k + i4;
                while (i4 < i5) {
                    if (st(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public int l(int i) {
        int size = this.st.size();
        for (int i2 = 0; i2 < size; i2++) {
            ix ixVar = this.st.get(i2);
            int i3 = ixVar.st;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = ixVar.ix;
                    if (i4 <= i) {
                        int i5 = ixVar.k;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = ixVar.ix;
                    if (i6 == i) {
                        i = ixVar.k;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (ixVar.k <= i) {
                            i++;
                        }
                    }
                }
            } else if (ixVar.ix <= i) {
                i += ixVar.k;
            }
        }
        return i;
    }

    public boolean st(int i, int i2, Object obj) {
        if (i2 <= 0) {
            return false;
        }
        this.st.add(st(4, i, i2, obj));
        this.dm |= 4;
        return this.st.size() == 1;
    }

    public void eb() {
        l();
        int size = this.st.size();
        for (int i = 0; i < size; i++) {
            ix ixVar = this.st.get(i);
            int i2 = ixVar.st;
            if (i2 == 1) {
                this.l.l(ixVar.ix, ixVar.k);
            } else if (i2 == 2) {
                this.l.st(ixVar.ix, ixVar.k);
            } else if (i2 == 4) {
                this.l.st(ixVar.ix, ixVar.k, ixVar.l);
            } else if (i2 == 8) {
                this.l.k(ixVar.ix, ixVar.k);
            }
            Runnable runnable = this.k;
            if (runnable != null) {
                runnable.run();
            }
        }
        st(this.st);
        this.dm = 0;
    }

    public boolean k() {
        return this.st.size() > 0;
    }

    @Override // com.byazt.li.mi.st
    public ix st(int i, int i2, int i3, Object obj) {
        ix st = this.mi.st();
        if (st == null) {
            return new ix(i, i2, i3, obj);
        }
        st.st = i;
        st.ix = i2;
        st.k = i3;
        st.l = obj;
        return st;
    }

    @Override // com.byazt.li.mi.st
    public void st(ix ixVar) {
        if (this.eb) {
            return;
        }
        ixVar.l = null;
        this.mi.st(ixVar);
    }

    public void st(List<ix> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            st(list.get(i));
        }
        list.clear();
    }

    public int ix(int i) {
        return st(i, 0);
    }
}
