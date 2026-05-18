package com.byazt.li;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class sl extends RecyclerView.sl {
    public Scroller ix;
    public final RecyclerView.ax l = new RecyclerView.ax() { // from class: com.byazt.li.sl.1
        public boolean st = false;

        @Override // com.byazt.li.RecyclerView.ax
        public void st(RecyclerView recyclerView, int i) {
            super.st(recyclerView, i);
            if (i == 0 && this.st) {
                this.st = false;
                sl.this.st();
            }
        }

        @Override // com.byazt.li.RecyclerView.ax
        public void st(RecyclerView recyclerView, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            this.st = true;
        }
    };
    public RecyclerView st;

    private void ix() throws IllegalStateException {
        if (this.st.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.st.st(this.l);
        this.st.setOnFlingListener(this);
    }

    private void l() {
        this.st.ix(this.l);
        this.st.setOnFlingListener(null);
    }

    public abstract int st(RecyclerView.lg lgVar, int i, int i2);

    public abstract View st(RecyclerView.lg lgVar);

    @Override // com.byazt.li.RecyclerView.sl
    public boolean st(int i, int i2) {
        RecyclerView.lg layoutManager = this.st.getLayoutManager();
        if (layoutManager == null || this.st.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.st.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && ix(layoutManager, i, i2);
    }

    public abstract int[] st(RecyclerView.lg lgVar, View view);

    public RecyclerView.q l(RecyclerView.lg lgVar) {
        return ix(lgVar);
    }

    private boolean ix(RecyclerView.lg lgVar, int i, int i2) {
        RecyclerView.q l;
        int st;
        if (!(lgVar instanceof RecyclerView.q.ix) || (l = l(lgVar)) == null || (st = st(lgVar, i, i2)) == -1) {
            return false;
        }
        l.l(st);
        lgVar.st(l);
        return true;
    }

    public void st(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.st;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                l();
            }
            this.st = recyclerView;
            if (recyclerView != null) {
                ix();
                this.ix = new Scroller(this.st.getContext(), new DecelerateInterpolator());
                st();
            }
        }
    }

    @Deprecated
    public re ix(RecyclerView.lg lgVar) {
        if (lgVar instanceof RecyclerView.q.ix) {
            return new re(this.st.getContext()) { // from class: com.byazt.li.sl.2
                @Override // com.byazt.li.re, com.byazt.li.RecyclerView.q
                public void st(View view, RecyclerView.g gVar, RecyclerView.q.st stVar) {
                    sl slVar = sl.this;
                    RecyclerView recyclerView = slVar.st;
                    if (recyclerView != null) {
                        int[] st = slVar.st(recyclerView.getLayoutManager(), view);
                        int i = st[0];
                        int i2 = st[1];
                        int st2 = st(Math.max(Math.abs(i), Math.abs(i2)));
                        if (st2 > 0) {
                            stVar.update(i, i2, st2, ((re) this).ix);
                        }
                    }
                }

                @Override // com.byazt.li.re
                public float st(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }

    public void st() {
        RecyclerView.lg layoutManager;
        View st;
        RecyclerView recyclerView = this.st;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (st = st(layoutManager)) == null) {
            return;
        }
        int[] st2 = st(layoutManager, st);
        int i = st2[0];
        if (i == 0 && st2[1] == 0) {
            return;
        }
        this.st.st(i, st2[1]);
    }
}
