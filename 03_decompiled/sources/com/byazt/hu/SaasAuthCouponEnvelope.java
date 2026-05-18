package com.byazt.hu;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.iv.tp;
import com.byazt.od.st;
import com.byazt.pv.l;
import com.byazt.tmb.uh;
import com.byazt.va.ix;

@st(st = {0, 1, 414, 2211})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SaasAuthCouponEnvelope extends BaseSaasEnvelope {
    public TextView st;

    public SaasAuthCouponEnvelope(@NonNull Context context, uh.ix ixVar) {
        super(context);
        st(context, ixVar);
    }

    private void st(Context context, uh.ix ixVar) {
        if (ixVar == null) {
            setVisibility(8);
            return;
        }
        RelativeLayout st = st(context);
        ImageView imageView = new ImageView(context);
        try {
            ix.st(l.st("saas_reward_coupon_bg.webp")).to(imageView);
        } catch (Error unused) {
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        st.addView(imageView, new RelativeLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(context);
        textView.setId(2114387802);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        textView.setLayoutParams(layoutParams);
        layoutParams.topMargin = tp.l(context, 20.0f);
        textView.setText("优惠券");
        textView.setTextColor(Color.parseColor("#A9512C"));
        textView.setTextSize(2, 16.0f);
        st.addView(textView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(2114387461);
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(3, textView.getId());
        linearLayout.setLayoutParams(layoutParams2);
        TextView textView2 = new TextView(context);
        this.st = textView2;
        textView2.setId(2114387460);
        this.st.setText(String.valueOf(ixVar.st()));
        this.st.setTextColor(Color.parseColor("#F93F3F"));
        this.st.setTextSize(2, 60.0f);
        linearLayout.addView(this.st, new RelativeLayout.LayoutParams(-2, -2));
        TextView textView3 = new TextView(context);
        textView3.setText("元");
        textView3.setTextColor(Color.parseColor("#F93F3F"));
        textView3.setTextSize(2, 20.0f);
        linearLayout.addView(textView3, new RelativeLayout.LayoutParams(-2, -2));
        st.addView(linearLayout);
        TextView textView4 = new TextView(context);
        textView4.setId(2114387459);
        textView4.setText("满" + ixVar.ix() + "元可用");
        textView4.setTextColor(Color.parseColor("#F93F3F"));
        textView4.setTextSize(2, 16.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, linearLayout.getId());
        layoutParams3.topMargin = tp.l(context, -4.0f);
        st.addView(textView4, layoutParams3);
        TextView textView5 = new TextView(context);
        textView5.setText("领取后30分钟内有效");
        textView5.setTextColor(Color.parseColor("#894200"));
        textView5.setTextSize(2, 14.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(14);
        layoutParams4.addRule(3, textView4.getId());
        layoutParams4.topMargin = tp.l(context, 8.0f);
        st.addView(textView5, layoutParams4);
        st(context, "一键关联抖音领取", st);
        addView(st);
    }

    @Override // com.byazt.hu.BaseSaasEnvelope
    public void ix() {
        setVisibility(8);
        super.ix();
    }

    @Override // com.byazt.hu.BaseSaasEnvelope
    public void st() {
        setVisibility(0);
    }
}
