package com.byazt.li;

import com.byazt.dl.k;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    public final com.byazt.dl.st<RecyclerView.p, st> st = new com.byazt.dl.st<>();
    public final com.byazt.dl.l<RecyclerView.p> ix = new com.byazt.dl.l<>();

    public interface ix {
        void ix(RecyclerView.p pVar, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2);

        void l(RecyclerView.p pVar, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2);

        void st(RecyclerView.p pVar);

        void st(RecyclerView.p pVar, RecyclerView.re.ix ixVar, RecyclerView.re.ix ixVar2);
    }

    public void dm(RecyclerView.p pVar) {
        re(pVar);
    }

    public void eb(RecyclerView.p pVar) {
        st stVar = this.st.get(pVar);
        if (stVar == null) {
            stVar = st.st();
            this.st.put(pVar, stVar);
        }
        stVar.st |= 1;
    }

    public RecyclerView.re.ix ix(RecyclerView.p pVar) {
        return st(pVar, 4);
    }

    public boolean k(RecyclerView.p pVar) {
        st stVar = this.st.get(pVar);
        return (stVar == null || (stVar.st & 4) == 0) ? false : true;
    }

    public RecyclerView.re.ix l(RecyclerView.p pVar) {
        return st(pVar, 8);
    }

    public void mi(RecyclerView.p pVar) {
        int ix2 = this.ix.ix() - 1;
        while (true) {
            if (ix2 < 0) {
                break;
            }
            if (pVar == this.ix.l(ix2)) {
                this.ix.st(ix2);
                break;
            }
            ix2--;
        }
        st remove = this.st.remove(pVar);
        if (remove != null) {
            st.st(remove);
        }
    }

    public void re(RecyclerView.p pVar) {
        st stVar = this.st.get(pVar);
        if (stVar != null) {
            stVar.st &= -2;
        }
    }

    public void st() {
        this.st.clear();
        this.ix.l();
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING})
    public static class st {
        public static k.st<st> k = new k.ix(20);
        public RecyclerView.re.ix ix;
        public RecyclerView.re.ix l;
        public int st;

        private st() {
        }

        public static void ix() {
            while (k.st() != null) {
            }
        }

        public static st st() {
            st st = k.st();
            return st == null ? new st() : st;
        }

        public static void st(st stVar) {
            stVar.st = 0;
            stVar.ix = null;
            stVar.l = null;
            k.st(stVar);
        }
    }

    public void ix(RecyclerView.p pVar, RecyclerView.re.ix ixVar) {
        st stVar = this.st.get(pVar);
        if (stVar == null) {
            stVar = st.st();
            this.st.put(pVar, stVar);
        }
        stVar.st |= 2;
        stVar.ix = ixVar;
    }

    public void l(RecyclerView.p pVar, RecyclerView.re.ix ixVar) {
        st stVar = this.st.get(pVar);
        if (stVar == null) {
            stVar = st.st();
            this.st.put(pVar, stVar);
        }
        stVar.l = ixVar;
        stVar.st |= 8;
    }

    public void st(RecyclerView.p pVar, RecyclerView.re.ix ixVar) {
        st stVar = this.st.get(pVar);
        if (stVar == null) {
            stVar = st.st();
            this.st.put(pVar, stVar);
        }
        stVar.ix = ixVar;
        stVar.st |= 4;
    }

    public void ix() {
        st.ix();
    }

    public boolean st(RecyclerView.p pVar) {
        st stVar = this.st.get(pVar);
        return (stVar == null || (stVar.st & 1) == 0) ? false : true;
    }

    private RecyclerView.re.ix st(RecyclerView.p pVar, int i) {
        st ix2;
        RecyclerView.re.ix ixVar;
        int st2 = this.st.st(pVar);
        if (st2 >= 0 && (ix2 = this.st.ix(st2)) != null) {
            int i2 = ix2.st;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                ix2.st = i3;
                if (i == 4) {
                    ixVar = ix2.ix;
                } else if (i == 8) {
                    ixVar = ix2.l;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.st.l(st2);
                    st.st(ix2);
                }
                return ixVar;
            }
        }
        return null;
    }

    public void st(long j, RecyclerView.p pVar) {
        this.ix.ix(j, pVar);
    }

    public RecyclerView.p st(long j) {
        return this.ix.st(j);
    }

    public void st(ix ixVar) {
        for (int size = this.st.size() - 1; size >= 0; size--) {
            RecyclerView.p st2 = this.st.st(size);
            st l = this.st.l(size);
            int i = l.st;
            if ((i & 3) == 3) {
                ixVar.st(st2);
            } else if ((i & 1) != 0) {
                RecyclerView.re.ix ixVar2 = l.ix;
                if (ixVar2 == null) {
                    ixVar.st(st2);
                } else {
                    ixVar.st(st2, ixVar2, l.l);
                }
            } else if ((i & 14) == 14) {
                ixVar.ix(st2, l.ix, l.l);
            } else if ((i & 12) == 12) {
                ixVar.l(st2, l.ix, l.l);
            } else if ((i & 4) != 0) {
                ixVar.st(st2, l.ix, null);
            } else if ((i & 8) != 0) {
                ixVar.ix(st2, l.ix, l.l);
            }
            st.st(l);
        }
    }
}
