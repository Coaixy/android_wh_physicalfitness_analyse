package com.byazt.sq;

import android.view.View;
import android.widget.TextView;
import com.byazt.ax.ek;
import com.byazt.hd.ax;
import com.byazt.ka.RoundImageView;

@com.byazt.od.st(st = {0, 1, 509, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public re st;

    public mi(re reVar) {
        this.st = reVar;
    }

    public boolean ix() {
        View view;
        RoundImageView roundImageView;
        TextView textView;
        if (com.byazt.sqp.st.st(this.st.c)) {
            return true;
        }
        View view2 = this.st.dm;
        return (view2 != null && view2.getVisibility() == 0) || ((view = this.st.m) != null && view.getVisibility() == 0) || (((roundImageView = this.st.v) != null && roundImageView.getVisibility() == 0) || ((textView = this.st.sl) != null && textView.getVisibility() == 0));
    }

    public boolean st() {
        ek ekVar = this.st.gi;
        boolean st = ekVar != null ? ekVar.st() : false;
        StringBuilder sb = new StringBuilder("isVisible=");
        sb.append(st);
        sb.append(",mPlayBtn.getVisibility() == VISIBLE->");
        sb.append(this.st.l.getVisibility() == 0);
        ax.st("ClickCreativeListener", sb.toString());
        return st || this.st.l.getVisibility() == 0;
    }
}
