package com.byazt.qe;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.tmb.oj;
import com.byazt.tmb.uj;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public List<sl> eb;
    public com.byazt.cy.ix ix;
    public Context k;
    public st l;
    public zw st;

    public v(zw zwVar, st stVar) {
        this.st = zwVar;
        this.l = stVar;
        this.eb = new ArrayList();
    }

    private void ix(ViewGroup viewGroup, View view) {
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if ("overlay_tag".equals(childAt.getTag())) {
                    viewGroup.removeView(childAt);
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
                View childAt2 = viewGroup2.getChildAt(i2);
                if ("overlay_tag".equals(childAt2.getTag())) {
                    viewGroup2.removeView(childAt2);
                }
            }
        }
    }

    public void st(ViewGroup viewGroup, View view) {
        List<uj> st;
        ix(viewGroup, view);
        if (!oj.ix(this.st) || (st = oj.st(this.st)) == null || st.isEmpty()) {
            return;
        }
        for (uj ujVar : st) {
            if (ujVar != null) {
                l.st(this.st, ujVar);
                sl slVar = new sl(this.st, this.l, ujVar);
                slVar.st(this.ix);
                slVar.st(this.k);
                slVar.ix(viewGroup, ujVar.k() == 0 ? viewGroup : view);
                this.eb.add(slVar);
            }
        }
    }

    public v(zw zwVar, st stVar, com.byazt.cy.ix ixVar, Context context) {
        this(zwVar, stVar);
        this.ix = ixVar;
        this.k = context;
    }

    public void st() {
        for (sl slVar : this.eb) {
            if (slVar != null) {
                slVar.st((com.byazt.cy.ix) null);
                slVar.st((Context) null);
                slVar.k();
            }
        }
        this.eb.clear();
    }
}
