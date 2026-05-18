package com.byazt.xb;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.as.DoubleColorBallAnimationView;
import com.byazt.hd.i;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.tmb.ez;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 223, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends ix {
    public LinearLayout ax;
    public DoubleColorBallAnimationView e;
    public ImageView ek;

    public lg(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, z);
    }

    public void ix() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.ix();
            this.ax.setVisibility(0);
        }
    }

    public void l() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.e;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.l();
            this.ax.setVisibility(8);
        }
    }

    @Override // com.byazt.xb.ix
    public void st() {
        super.st();
        this.ek = new ImageView(this.ix);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.ek.setAdjustViewBounds(true);
        this.ek.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.ek.setLayoutParams(layoutParams);
        this.mi.addView(this.ek);
        View view = new View(this.ix);
        view.setBackgroundColor(Color.parseColor("#A6000000"));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mi.addView(view);
        LinearLayout linearLayout = new LinearLayout(this.ix);
        this.ax = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(this.ix);
        textView.setTextColor(-1);
        textView.setTextSize(14.0f);
        textView.setText(i.st(this.ix, "tt_reward_live_grant"));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = 24;
        textView.setLayoutParams(layoutParams2);
        this.e = new DoubleColorBallAnimationView(this.ix);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(tp.l(this.ix, 60.0f), tp.l(this.ix, 60.0f));
        layoutParams3.gravity = 17;
        this.e.setLayoutParams(layoutParams3);
        this.ax.addView(this.e);
        this.ax.addView(textView);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 17;
        this.ax.setLayoutParams(layoutParams4);
        this.mi.addView(this.ax);
        this.ax.setVisibility(8);
        String ix = ez.ix(this.l);
        if (TextUtils.isEmpty(ix)) {
            return;
        }
        com.byazt.va.ix.st(ix).width(this.mi.getWidth()).height(this.mi.getHeight()).to(this.ek);
    }
}
