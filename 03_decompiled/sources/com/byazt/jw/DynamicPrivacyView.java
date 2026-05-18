package com.byazt.jw;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.ft.mi;

@com.byazt.od.st(st = {0, 1, 54, 2013})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicPrivacyView extends DynamicBaseWidgetImp {
    public TextView g;
    public TextView i;
    public TextView ix;
    public TextView jf;
    public LinearLayout p;
    public TextView st;

    public DynamicPrivacyView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.st = new TextView(this.v);
        this.ix = new TextView(this.v);
        this.g = new TextView(this.v);
        this.p = new LinearLayout(this.v);
        this.jf = new TextView(this.v);
        this.i = new TextView(this.v);
        this.st.setTag(9);
        this.ix.setTag(10);
        this.g.setTag(12);
        this.p.addView(this.g);
        this.p.addView(this.i);
        this.p.addView(this.ix);
        this.p.addView(this.jf);
        this.p.addView(this.st);
        addView(this.p, getWidgetLayoutParams());
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        this.g.setText("功能");
        this.ix.setText("权限");
        this.jf.setText(" | ");
        this.i.setText(" | ");
        this.st.setText("隐私");
        mi miVar = this.sl;
        if (miVar != null) {
            this.g.setTextColor(miVar.mi());
            this.g.setTextSize(this.sl.eb());
            this.ix.setTextColor(this.sl.mi());
            this.ix.setTextSize(this.sl.eb());
            this.jf.setTextColor(this.sl.mi());
            this.i.setTextColor(this.sl.mi());
            this.st.setTextColor(this.sl.mi());
            this.st.setTextSize(this.sl.eb());
            return false;
        }
        this.g.setTextColor(-1);
        this.g.setTextSize(12.0f);
        this.ix.setTextColor(-1);
        this.ix.setTextSize(12.0f);
        this.jf.setTextColor(-1);
        this.i.setTextColor(-1);
        this.st.setTextColor(-1);
        this.st.setTextSize(12.0f);
        return false;
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.mi, this.dm);
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public boolean l() {
        this.st.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.st.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.ix.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.ix.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.g.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.g.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }
}
