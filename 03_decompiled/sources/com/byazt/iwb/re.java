package com.byazt.iwb;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public List<st> ix;
    public com.byazt.lr.l k;
    public Context l;
    public List<l> st;

    public re(Context context, com.byazt.lr.l lVar, List<l> list) {
        this.k = lVar;
        this.l = context;
        this.st = list;
        k();
    }

    private void k() {
        this.ix = new ArrayList();
        List<l> list = this.st;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.st.size(); i++) {
            l lVar = this.st.get(i);
            if (lVar != null) {
                this.ix.add(new st(this.l, this.k, lVar));
            }
        }
    }

    public void ix() {
        List<st> list = this.ix;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (st stVar : this.ix) {
            if (stVar != null) {
                stVar.st();
            }
        }
    }

    public void l() {
        List<st> list = this.ix;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (st stVar : this.ix) {
            if (stVar != null) {
                stVar.l();
            }
        }
    }

    public void st() {
        List<st> list = this.ix;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (st stVar : this.ix) {
            if (stVar != null) {
                stVar.k();
            }
        }
    }

    public void ix(Canvas canvas) {
        List<st> list = this.ix;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (st stVar : this.ix) {
            if (stVar != null) {
                stVar.ix(canvas);
            }
        }
    }

    public void st(Canvas canvas) {
        List<st> list = this.ix;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (st stVar : this.ix) {
            if (stVar != null) {
                stVar.st(canvas);
            }
        }
    }

    public void st(int i, int i2) {
        List<st> list = this.ix;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (st stVar : this.ix) {
            if (stVar != null) {
                stVar.st(i, i2);
            }
        }
    }

    public st st(String str) {
        List<st> list = this.ix;
        if (list != null && !list.isEmpty()) {
            for (st stVar : this.ix) {
                if (stVar != null && TextUtils.equals(stVar.eb(), str)) {
                    return stVar;
                }
            }
        }
        return null;
    }
}
