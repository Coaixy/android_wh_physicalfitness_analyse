package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.i;
import com.byazt.pl.v;

@com.byazt.od.st(st = {0, 1, 54, 1375})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicLogoAd extends DynamicBaseWidgetImp {
    public DynamicLogoAd(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        TextView textView = new TextView(context);
        this.ek = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.ek, getWidgetLayoutParams());
    }

    private boolean lg() {
        if (com.byazt.xf.k.st()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.sl.ix) && this.sl.ix.contains("adx:")) || v.ix();
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        this.ek.setTextAlignment(this.sl.dm());
        ((TextView) this.ek).setTextColor(this.sl.mi());
        ((TextView) this.ek).setTextSize(this.sl.eb());
        if (com.byazt.xf.k.st()) {
            ((TextView) this.ek).setIncludeFontPadding(false);
            ((TextView) this.ek).setTextSize(Math.min(((com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), this.dm) - this.sl.ix()) - this.sl.st()) - 0.5f, this.sl.eb()));
            ((TextView) this.ek).setText(i.st(getContext(), "tt_logo_en"));
            return true;
        }
        if (!lg()) {
            ((TextView) this.ek).setText(i.ix(getContext(), "tt_logo_cn"));
            return true;
        }
        if (v.ix()) {
            ((TextView) this.ek).setText(v.st());
            return true;
        }
        ((TextView) this.ek).setText(v.st(this.sl.ix));
        return true;
    }
}
