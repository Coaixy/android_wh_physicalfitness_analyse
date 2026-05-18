package com.byazt.qe;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.tmb.gi;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public re ix;
    public mi l;
    public zw st;

    public eb(zw zwVar, st stVar) {
        this.st = zwVar;
        this.ix = new re(zwVar, stVar);
        this.l = new mi(this.st, stVar);
    }

    private void ix(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if ("easy_play_tag".equals(childAt.getTag())) {
                    viewGroup.removeView(childAt);
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                View childAt2 = viewGroup2.getChildAt(i2);
                if ("easy_play_tag".equals(childAt2.getTag())) {
                    viewGroup2.removeView(childAt2);
                }
            }
        }
    }

    public void st(ViewGroup viewGroup, View view) {
        boolean z;
        ix(viewGroup, view);
        if (gi.ix(this.st)) {
            zw zwVar = this.st;
            l.st(zwVar, gi.dm(zwVar));
            z = gi.dm(this.st).k() == 0;
            re reVar = this.ix;
            if (z) {
                view = viewGroup;
            }
            reVar.ix(viewGroup, view);
            return;
        }
        if (gi.l(this.st)) {
            zw zwVar2 = this.st;
            l.st(zwVar2, gi.mi(zwVar2));
            z = gi.mi(this.st).k() == 0;
            mi miVar = this.l;
            if (z) {
                view = viewGroup;
            }
            miVar.ix(viewGroup, view);
        }
    }

    public eb(zw zwVar, st stVar, com.byazt.cy.ix ixVar, Context context) {
        this(zwVar, stVar);
        this.ix.st(ixVar);
        this.ix.st(context);
    }

    public dm st() {
        if (gi.ix(this.st)) {
            return this.ix.st();
        }
        if (gi.l(this.st)) {
            return this.l.st();
        }
        return new dm() { // from class: com.byazt.qe.eb.1
            @Override // com.byazt.qe.dm
            public void eb() {
            }

            @Override // com.byazt.qe.dm
            public void ix() {
            }

            @Override // com.byazt.qe.dm
            public void k() {
            }

            @Override // com.byazt.qe.dm
            public void l() {
            }

            @Override // com.byazt.qe.dm
            public void st() {
            }

            @Override // com.byazt.qe.dm
            public void st(int i) {
            }

            @Override // com.byazt.qe.dm
            public void st(boolean z) {
            }
        };
    }

    public void ix() {
        re reVar = this.ix;
        if (reVar != null) {
            reVar.k();
        }
        mi miVar = this.l;
        if (miVar != null) {
            miVar.l();
        }
    }

    public void st(com.byazt.xr.ix ixVar) {
        mi miVar = this.l;
        if (miVar != null) {
            miVar.st(ixVar);
        }
        re reVar = this.ix;
        if (reVar != null) {
            reVar.st(ixVar);
        }
    }
}
