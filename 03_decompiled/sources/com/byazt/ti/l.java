package com.byazt.ti;

import android.content.Context;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.li.RecyclerView;
import com.byazt.li.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends com.byazt.li.eb {
    public final RecyclerView.v c;
    public boolean f;
    public int g;
    public boolean i;
    public int jf;
    public int p;
    public final lg q;
    public st x;

    public interface st {
        void st();

        void st(boolean z, int i);

        void st(boolean z, int i, boolean z2);
    }

    public l(Context context, int i, boolean z) {
        super(context, i, z);
        this.i = false;
        this.f = true;
        this.c = new RecyclerView.v() { // from class: com.byazt.ti.l.1
            @Override // com.byazt.li.RecyclerView.v
            public void ix(View view) {
                if (l.this.x != null) {
                    l.this.x.st(l.this.g >= 0, l.this.k(view));
                }
            }

            @Override // com.byazt.li.RecyclerView.v
            public void st(View view) {
                if (l.this.x == null || l.this.q() != 1) {
                    return;
                }
                l.this.x.st();
            }
        };
        this.q = new lg();
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void l(RecyclerView recyclerView) {
        super.l(recyclerView);
        this.q.st(recyclerView);
        recyclerView.st(this.c);
    }

    @Override // com.byazt.li.RecyclerView.lg
    public void v(int i) {
        boolean z;
        st stVar;
        this.jf = i;
        if (i == 0) {
            View st2 = this.q.st(this);
            if (st2 != null) {
                int k = k(st2);
                z = this.p == k;
                this.p = k;
            } else {
                z = true;
            }
            if (this.i) {
                this.i = false;
                if (!z && (stVar = this.x) != null) {
                    boolean z2 = this.g >= 0;
                    int i2 = this.p;
                    stVar.st(z2, i2, i2 == z() - 1);
                }
            }
        }
        if (i == 2) {
            this.i = true;
        }
    }

    public void ix(boolean z) {
        this.f = z;
    }

    @Override // com.byazt.li.eb, com.byazt.li.RecyclerView.lg
    public void st(RecyclerView recyclerView, RecyclerView.e eVar) {
        super.st(recyclerView, eVar);
        try {
            eb ebVar = (eb) recyclerView.l(this.p);
            if (ebVar != null) {
                ebVar.z();
            }
        } catch (Exception e) {
            ax.l("cubic detached exception:" + e.getMessage());
        }
    }

    @Override // com.byazt.li.eb, com.byazt.li.RecyclerView.lg
    public int ix(int i, RecyclerView.e eVar, RecyclerView.g gVar) {
        this.g = i;
        return super.ix(i, eVar, gVar);
    }

    @Override // com.byazt.li.eb, com.byazt.li.RecyclerView.lg
    public int st(int i, RecyclerView.e eVar, RecyclerView.g gVar) {
        this.g = i;
        return super.st(i, eVar, gVar);
    }

    public void st(st stVar) {
        this.x = stVar;
    }
}
