package com.byazt.pva;

import android.graphics.Path;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public final List<st<Integer, Integer>> ix;
    public final List<com.byazt.kx.dm> l;
    public final List<st<com.byazt.kx.ax, Path>> st;

    public dm(List<com.byazt.kx.dm> list) {
        this.l = list;
        this.st = new ArrayList(list.size());
        this.ix = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.st.add(list.get(i).ix().st());
            this.ix.add(list.get(i).l().st());
        }
    }

    public List<st<com.byazt.kx.ax, Path>> ix() {
        return this.st;
    }

    public List<st<Integer, Integer>> l() {
        return this.ix;
    }

    public List<com.byazt.kx.dm> st() {
        return this.l;
    }
}
