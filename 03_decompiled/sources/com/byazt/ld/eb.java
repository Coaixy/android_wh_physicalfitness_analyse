package com.byazt.ld;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ka.FlowLayout;
import com.byazt.uj.re;
import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 879, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends BaseAdapter {
    public boolean eb;
    public final List<re> ix;
    public st k;
    public final Context l;
    public com.byazt.ld.st st;

    @com.byazt.od.st(st = {0, 1, 879, 789})
    public class ix {
        public TextView ix;
        public FrameLayout k;
        public FlowLayout l;
        public ImageView st;

        private ix() {
        }
    }

    public interface st {
        void st(int i, re reVar);
    }

    public eb(Context context, List<re> list, boolean z, com.byazt.ld.st stVar) {
        this.eb = z;
        this.st = stVar;
        this.ix = list == null ? new ArrayList(0) : new ArrayList(list);
        this.l = context != null ? context.getApplicationContext() : context;
    }

    private TextView ix() {
        TextView textView = new TextView(this.l);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        com.byazt.pep.k ix2 = com.byazt.pep.st.ix();
        marginLayoutParams.setMargins(0, 0, ix2.st(this.l, 8.0f), ix2.st(this.l, 8.0f));
        textView.setLayoutParams(marginLayoutParams);
        int st2 = ix2.st(this.l, 21.0f);
        int st3 = ix2.st(this.l, 6.0f);
        textView.setPadding(st2, st3, st2, st3);
        GradientDrawable st4 = st(Color.parseColor("#0A161823"));
        st4.setCornerRadius(ix2.st(this.l, 4.0f));
        textView.setBackground(st4);
        textView.setTextColor(Color.parseColor("#BF161823"));
        textView.setTextSize(14.0f);
        textView.setAlpha(0.75f);
        return textView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<re> list = this.ix;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.ix.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        View view2;
        ix ixVar;
        FrameLayout frameLayout;
        com.byazt.ld.st stVar;
        String str;
        if (view == null) {
            ixVar = new ix();
            view2 = com.byazt.jm.k.ix(this.l, this.eb);
            ixVar.ix = (TextView) view2.findViewById(2047279094);
            ixVar.l = (FlowLayout) view2.findViewById(2047279092);
            if (this.eb) {
                ixVar.st = (ImageView) view2.findViewById(2047279093);
                ixVar.k = (FrameLayout) view2.findViewById(2047279091);
            }
            view2.setTag(ixVar);
        } else {
            view2 = view;
            ixVar = (ix) view.getTag();
        }
        re reVar = this.ix.get(i);
        String st2 = reVar.st();
        ImageView imageView = ixVar.st;
        if (imageView != null && st2 != null && (stVar = this.st) != null) {
            switch (st2) {
                case "4:1":
                    str = "bu_fd_no_interest";
                    break;
                case "6:0":
                    str = "bu_fd_report";
                    break;
                case "7:1":
                    str = "bu_fd_no_close";
                    break;
                default:
                    str = "bu_fd_other";
                    break;
            }
            stVar.st(imageView, "dislike/" + str + PictureMimeType.PNG);
        }
        FrameLayout frameLayout2 = ixVar.k;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        ixVar.ix.setText(reVar.ix());
        if (reVar.mi()) {
            ixVar.l.removeAllViews();
            List<re> k = reVar.k();
            for (int i2 = 0; i2 < k.size(); i2++) {
                final re reVar2 = k.get(i2);
                TextView ix2 = ix();
                ix2.setText(reVar2.ix());
                ix2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ld.eb.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        if (eb.this.k != null) {
                            eb.this.k.st(i, reVar2);
                        }
                    }
                });
                ixVar.l.addView(ix2);
            }
            ixVar.l.setVisibility(0);
        } else if ("99:1".equals(reVar.st()) && this.eb && (frameLayout = ixVar.k) != null) {
            frameLayout.removeAllViews();
            ixVar.k.setVisibility(0);
            ixVar.k.addView(st(i, reVar));
            ixVar.l.setVisibility(8);
        } else {
            ixVar.ix.setBackground(st());
            ixVar.l.setVisibility(8);
        }
        return view2;
    }

    private StateListDrawable st() {
        GradientDrawable st2 = st(Color.parseColor("#FDE6E6E6"));
        GradientDrawable st3 = st(Color.parseColor("#FDFFFFFF"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, st2);
        stateListDrawable.addState(new int[0], st3);
        return stateListDrawable;
    }

    private GradientDrawable st(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    private View st(final int i, final re reVar) {
        com.byazt.pep.k ix2 = com.byazt.pep.st.ix();
        LinearLayout linearLayout = new LinearLayout(this.l);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        TextView textView = new TextView(this.l);
        textView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        textView.setTextSize(14.0f);
        textView.setText("无法关闭、展示异常等问题，需复制广告ID，在应用内反馈上报问题");
        textView.setTextColor(Color.parseColor("#80161823"));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.l);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ld.eb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (eb.this.k != null) {
                    eb.this.k.st(i, reVar);
                }
            }
        });
        textView2.setText("点击复制广告ID");
        textView2.setTextColor(Color.parseColor("#161823"));
        textView2.setTextSize(14.0f);
        textView2.setGravity(17);
        GradientDrawable st2 = st(Color.parseColor("#0A161823"));
        st2.setCornerRadius(ix2.st(this.l, 4.0f));
        textView2.setBackground(st2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, ix2.st(this.l, 32.0f));
        layoutParams.setMargins(0, ix2.st(this.l, 12.0f), 0, ix2.st(this.l, 12.0f));
        linearLayout.addView(textView2, layoutParams);
        linearLayout.setClickable(false);
        return linearLayout;
    }

    public void st(st stVar) {
        this.k = stVar;
    }

    public void st(List<re> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.ix.clear();
        this.ix.addAll(list);
        notifyDataSetChanged();
    }
}
