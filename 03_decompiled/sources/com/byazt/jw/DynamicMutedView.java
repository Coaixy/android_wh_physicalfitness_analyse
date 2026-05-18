package com.byazt.jw;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.byazt.ft.dm;
import com.byazt.hd.i;
import com.byazt.qh.lg;

@com.byazt.od.st(st = {0, 1, 54, 1188})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicMutedView extends DynamicBaseWidgetImp implements com.byazt.ez.ix {
    public DynamicMutedView(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        ImageView imageView = new ImageView(context);
        this.ek = imageView;
        imageView.setTag(5);
        addView(this.ek, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().qj()) {
            return;
        }
        this.ek.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (com.byazt.xf.k.st()) {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.ek).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.ax.ix);
        if (!com.byazt.xf.k.st()) {
            ((ImageView) this.ek).setBackgroundDrawable(lg.st(0, Integer.valueOf(this.sl.qj()), new int[]{this.dm / 2}, null, null, null));
            return true;
        }
        Drawable st = com.byazt.qh.k.st(getContext(), this.sl);
        if (st == null) {
            return true;
        }
        ((ImageView) this.ek).setBackground(st);
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public boolean k() {
        return true;
    }

    @Override // com.byazt.ez.ix
    public void setSoundMute(boolean z) {
        ((ImageView) this.ek).setImageResource(com.byazt.xf.k.st() ? z ? i.eb(getContext(), "tt_reward_full_mute") : i.eb(getContext(), "tt_reward_full_unmute") : z ? i.eb(getContext(), "tt_mute") : i.eb(getContext(), "tt_unmute"));
        if (((ImageView) this.ek).getDrawable() != null) {
            ((ImageView) this.ek).getDrawable().setAutoMirrored(true);
        }
    }
}
