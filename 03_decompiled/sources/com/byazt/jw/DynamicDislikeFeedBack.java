package com.byazt.jw;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.ft.dm;
import com.byazt.hd.i;

@com.byazt.od.st(st = {0, 1, 54, 902})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicDislikeFeedBack extends DynamicBaseWidgetImp {
    public DynamicDislikeFeedBack(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        if (com.byazt.xf.k.st()) {
            ImageView imageView = new ImageView(context);
            this.ek = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.mi = this.dm;
        } else {
            this.ek = new TextView(context);
        }
        this.ek.setTag(3);
        addView(this.ek, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.ek);
        if (dynamicRootView.getRenderRequest() != null) {
            if (dynamicRootView.getRenderRequest().v() && dynamicRootView.getRenderRequest().qj()) {
                return;
            }
            this.ek.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (com.byazt.xf.k.st()) {
            Drawable st = com.byazt.qh.k.st(getContext(), this.sl);
            if (st != null) {
                ((ImageView) this.ek).setBackground(st);
            }
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int eb = i.eb(getContext(), "tt_reward_full_feedback");
            if (eb > 0) {
                ((ImageView) this.ek).setImageResource(eb);
            }
            return true;
        }
        ((TextView) this.ek).setText(getText());
        this.ek.setTextAlignment(this.sl.dm());
        ((TextView) this.ek).setTextColor(this.sl.mi());
        ((TextView) this.ek).setTextSize(this.sl.eb());
        this.ek.setBackground(getBackgroundDrawable());
        if (this.sl.i()) {
            int p = this.sl.p();
            if (p > 0) {
                ((TextView) this.ek).setLines(p);
                ((TextView) this.ek).setEllipsize(TextUtils.TruncateAt.END);
            }
        } else {
            ((TextView) this.ek).setMaxLines(1);
            ((TextView) this.ek).setGravity(17);
            ((TextView) this.ek).setEllipsize(TextUtils.TruncateAt.END);
        }
        this.ek.setPadding((int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.l()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.ix()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.k()), (int) com.byazt.qh.dm.st(com.byazt.xf.k.getContext(), this.sl.st()));
        ((TextView) this.ek).setGravity(17);
        return true;
    }

    public String getText() {
        return i.st(com.byazt.xf.k.getContext(), "tt_reward_feedback");
    }
}
