package com.byazt.li;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.byazt.li.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends sl {
    public dm ix;
    public dm l;

    private dm eb(RecyclerView.lg lgVar) {
        dm dmVar = this.l;
        if (dmVar == null || dmVar.st != lgVar) {
            this.l = dm.st(lgVar);
        }
        return this.l;
    }

    private dm k(RecyclerView.lg lgVar) {
        dm dmVar = this.ix;
        if (dmVar == null || dmVar.st != lgVar) {
            this.ix = dm.ix(lgVar);
        }
        return this.ix;
    }

    @Override // com.byazt.li.sl
    public re ix(RecyclerView.lg lgVar) {
        if (lgVar instanceof RecyclerView.q.ix) {
            return new re(this.st.getContext()) { // from class: com.byazt.li.lg.1
                @Override // com.byazt.li.re
                public int ix(int i) {
                    return Math.min(100, super.ix(i));
                }

                @Override // com.byazt.li.re, com.byazt.li.RecyclerView.q
                public void st(View view, RecyclerView.g gVar, RecyclerView.q.st stVar) {
                    lg lgVar2 = lg.this;
                    int[] st = lgVar2.st(lgVar2.st.getLayoutManager(), view);
                    int i = st[0];
                    int i2 = st[1];
                    int st2 = st(Math.max(Math.abs(i), Math.abs(i2)));
                    if (st2 > 0) {
                        stVar.update(i, i2, st2, ((re) this).ix);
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

    @Override // com.byazt.li.sl
    public int[] st(RecyclerView.lg lgVar, View view) {
        int[] iArr = new int[2];
        if (lgVar.l()) {
            iArr[0] = st(lgVar, view, eb(lgVar));
        } else {
            iArr[0] = 0;
        }
        if (lgVar.k()) {
            iArr[1] = st(lgVar, view, k(lgVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    private View ix(RecyclerView.lg lgVar, dm dmVar) {
        int q = lgVar.q();
        View view = null;
        if (q == 0) {
            return null;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < q; i2++) {
            View dm = lgVar.dm(i2);
            int st = dmVar.st(dm);
            if (st < i) {
                view = dm;
                i = st;
            }
        }
        return view;
    }

    @Override // com.byazt.li.sl
    public View st(RecyclerView.lg lgVar) {
        if (lgVar.k()) {
            return st(lgVar, k(lgVar));
        }
        if (lgVar.l()) {
            return st(lgVar, eb(lgVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.li.sl
    public int st(RecyclerView.lg lgVar, int i, int i2) {
        View ix;
        int k;
        PointF l;
        int z = lgVar.z();
        if (z == 0) {
            return -1;
        }
        if (lgVar.k()) {
            ix = ix(lgVar, k(lgVar));
        } else {
            ix = lgVar.l() ? ix(lgVar, eb(lgVar)) : null;
        }
        if (ix == null || (k = lgVar.k(ix)) == -1) {
            return -1;
        }
        boolean z2 = false;
        if (!lgVar.l() ? i2 > 0 : i > 0) {
            z2 = true;
        }
        return (!(lgVar instanceof RecyclerView.q.ix) || (l = ((RecyclerView.q.ix) lgVar).l(z - 1)) == null || (l.x >= 0.0f && l.y >= 0.0f)) ? z2 ? k + 1 : k : z2 ? k - 1 : k;
    }

    private int st(RecyclerView.lg lgVar, View view, dm dmVar) {
        int eb;
        int st = dmVar.st(view) + (dmVar.eb(view) / 2);
        if (lgVar.ek()) {
            eb = dmVar.l() + (dmVar.re() / 2);
        } else {
            eb = dmVar.eb() / 2;
        }
        return st - eb;
    }

    private View st(RecyclerView.lg lgVar, dm dmVar) {
        int eb;
        int q = lgVar.q();
        View view = null;
        if (q == 0) {
            return null;
        }
        if (lgVar.ek()) {
            eb = dmVar.l() + (dmVar.re() / 2);
        } else {
            eb = dmVar.eb() / 2;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < q; i2++) {
            View dm = lgVar.dm(i2);
            int abs = Math.abs((dmVar.st(dm) + (dmVar.eb(dm) / 2)) - eb);
            if (abs < i) {
                view = dm;
                i = abs;
            }
        }
        return view;
    }
}
