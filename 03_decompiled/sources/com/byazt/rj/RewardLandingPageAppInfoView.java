package com.byazt.rj;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.iv.mi;
import com.byazt.iv.tp;
import com.byazt.od.st;
import com.byazt.tmb.re;
import com.byazt.tmb.zw;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

@st(st = {0, 1, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 2346})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RewardLandingPageAppInfoView extends LinearLayout {
    public DownloadItemView st;

    public RewardLandingPageAppInfoView(Context context) {
        super(context);
    }

    private View ix(Context context, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(context);
        textView.setText("隐私");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i == -1) {
            layoutParams.addRule(11, -1);
        } else {
            layoutParams.addRule(0, i);
            layoutParams.rightMargin = tp.l(context, 6.0f);
        }
        relativeLayout.addView(textView, layoutParams);
        int l = tp.l(context, 6.0f);
        tp.st(textView, l, l, 0, 0);
        return textView;
    }

    private View k(Context context, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(context);
        textView.setText("权限");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        textView.setId(View.generateViewId());
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(0, i);
        layoutParams.rightMargin = tp.l(context, 6.0f);
        relativeLayout.addView(textView, layoutParams);
        int l = tp.l(context, 6.0f);
        tp.st(textView, l, l, 0, 0);
        return textView;
    }

    private View l(Context context, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(context);
        textView.setText("功能");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(0, i);
        layoutParams.rightMargin = tp.l(context, 6.0f);
        relativeLayout.addView(textView, layoutParams);
        int l = tp.l(context, 6.0f);
        tp.st(textView, l, l, 0, 0);
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public void setDownLoadClickListener(View.OnClickListener onClickListener) {
        DownloadItemView downloadItemView = this.st;
        if (downloadItemView == null || onClickListener == null) {
            return;
        }
        downloadItemView.setOnClickListener(onClickListener);
    }

    public void st(zw zwVar, String str) {
        if (zwVar == null) {
            return;
        }
        setBackgroundColor(-1);
        setOrientation(1);
        Context context = getContext();
        st(zwVar);
        re yx = zwVar.yx();
        if (yx == null) {
            return;
        }
        int l = tp.l(context, 12.0f);
        View st = st(context, yx);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = l;
        addView(st, layoutParams);
        View st2 = st(context, zwVar, yx, str);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = l;
        addView(st2, layoutParams2);
        int l2 = tp.l(context, 16.0f);
        setPadding(l2, l, l2, l);
    }

    private void st(zw zwVar) {
        DownloadItemView downloadItemView = new DownloadItemView(getContext());
        this.st = downloadItemView;
        downloadItemView.st(zwVar);
        addView(this.st);
    }

    private View st(Context context, re reVar) {
        TextView textView = new TextView(context);
        textView.setText(reVar.mi());
        textView.setTextColor(Color.parseColor("#888888"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        return textView;
    }

    private View st(final Context context, final zw zwVar, re reVar, final String str) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        TextView textView = new TextView(context);
        textView.setText(String.format("版本号：%s", reVar.eb()));
        textView.setTextColor(Color.parseColor("#888888"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int i = -1;
        layoutParams.addRule(9, -1);
        textView.setId(View.generateViewId());
        relativeLayout.addView(textView, layoutParams);
        if (!TextUtils.isEmpty(reVar.v())) {
            View st = st(context, relativeLayout);
            i = st(context, relativeLayout, st.getId()).getId();
            st.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.rj.RewardLandingPageAppInfoView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    mi.st(zwVar, context, str);
                }
            });
        }
        View ix = ix(context, relativeLayout, i);
        ix.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.rj.RewardLandingPageAppInfoView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mi.ix(zwVar, context, str);
            }
        });
        View k = k(context, relativeLayout, st(context, relativeLayout, ix.getId()).getId());
        k.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.rj.RewardLandingPageAppInfoView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mi.l(zwVar, context, str);
            }
        });
        l(context, relativeLayout, st(context, relativeLayout, k.getId()).getId()).setOnClickListener(new View.OnClickListener() { // from class: com.byazt.rj.RewardLandingPageAppInfoView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                mi.st(context, zwVar, str);
            }
        });
        return relativeLayout;
    }

    private View st(Context context, RelativeLayout relativeLayout, int i) {
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#22000000"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(tp.l(context, 1.5f), tp.l(context, 8.0f));
        layoutParams.rightMargin = tp.l(context, 6.0f);
        view.setId(View.generateViewId());
        layoutParams.addRule(0, i);
        layoutParams.addRule(15, -1);
        relativeLayout.addView(view, layoutParams);
        return view;
    }

    private View st(Context context, RelativeLayout relativeLayout) {
        TextView textView = new TextView(context);
        textView.setText("备案");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        relativeLayout.addView(textView, layoutParams);
        int l = tp.l(context, 6.0f);
        tp.st(textView, l, l, 0, 0);
        return textView;
    }
}
