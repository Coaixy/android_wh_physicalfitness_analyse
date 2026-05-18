package com.byazt.sts;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.byazt.ka.TTProgressBar;

@com.byazt.od.st(st = {0, 1, 21, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    @Override // com.byazt.tz.st
    public View ix(Context context) {
        RelativeLayout st = st(context, 2114387616);
        st.addView(ix(context, 159));
        st.setVisibility(8);
        TextView textView = new TextView(context);
        textView.setId(2114387742);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, 2114387911);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, tp.l(context, 13.0f), 0, 0);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(context.getResources().getColor(R.color.white));
        textView.setTextSize(2, 16.0f);
        st.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setId(2114387807);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, 2114387742);
        layoutParams2.addRule(14);
        layoutParams2.setMargins(0, tp.l(context, 8.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setTextColor(context.getResources().getColor(R.color.white));
        textView2.setTextSize(2, 12.0f);
        textView2.setText(i.st(context, "tt_live_loading_text"));
        st.addView(textView2);
        TTProgressBar tTProgressBar = new TTProgressBar(context, null, i.mi(context, "tt_Widget_ProgressBar_Horizontal"));
        tTProgressBar.setId(2114387683);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(tp.l(context, 32.0f), tp.l(context, 32.0f));
        layoutParams3.addRule(3, 2114387807);
        layoutParams3.addRule(14);
        layoutParams3.setMargins(0, tp.l(context, 32.0f), 0, 0);
        tTProgressBar.setLayoutParams(layoutParams3);
        tTProgressBar.setIndeterminateDrawable(i.l(context, "tt_live_video_loading_progress"));
        st.addView(tTProgressBar);
        st.addView(st(context, 158, 6));
        return st;
    }
}
