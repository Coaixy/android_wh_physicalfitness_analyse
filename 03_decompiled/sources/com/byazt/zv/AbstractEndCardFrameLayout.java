package com.byazt.zv;

import android.widget.FrameLayout;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.od.st;
import com.byazt.qc.SSWebView;
import com.byazt.rv.ix;
import com.byazt.tmb.zw;

@st(st = {0, 1, 1261, 2083})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class AbstractEndCardFrameLayout extends FrameLayout {
    public final zw ix;
    public final TTBaseVideoActivity st;

    public AbstractEndCardFrameLayout(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity);
        this.st = tTBaseVideoActivity;
        this.ix = zwVar;
        st();
    }

    public abstract SSWebView getEndCardWebView();

    public abstract SSWebView getPlayableWebView();

    public abstract FrameLayout getVideoArea();

    public void ix() {
    }

    public abstract void setClickListener(ix ixVar);

    public abstract void st();
}
