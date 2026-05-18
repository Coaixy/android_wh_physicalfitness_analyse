package com.byazt.jw;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.ft.dm;
import com.byazt.nw.AnimationButton;

@com.byazt.od.st(st = {0, 1, 54, GLMapStaticValue.AM_PARAMETERNAME_TEXT_GL_UNIT})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicButton extends DynamicBaseWidgetImp {
    public DynamicButton(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        AnimationButton animationButton = new AnimationButton(context);
        this.ek = animationButton;
        animationButton.setTag(Integer.valueOf(getClickArea()));
        addView(this.ek, getWidgetLayoutParams());
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        super.dm();
        if (TextUtils.equals("download-progress-button", this.t.m().getType()) && TextUtils.isEmpty(this.sl.m())) {
            this.ek.setVisibility(4);
            return true;
        }
        this.ek.setTextAlignment(this.sl.dm());
        ((TextView) this.ek).setText(this.sl.m());
        ((TextView) this.ek).setTextColor(this.sl.mi());
        ((TextView) this.ek).setTextSize(this.sl.eb());
        ((TextView) this.ek).setGravity(17);
        ((TextView) this.ek).setIncludeFontPadding(false);
        if ("fillButton".equals(this.t.m().getType())) {
            this.ek.setPadding(0, 0, 0, 0);
        } else {
            this.ek.setPadding(this.sl.l(), this.sl.ix(), this.sl.k(), this.sl.st());
        }
        return true;
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (!com.byazt.xf.k.st() || !"fillButton".equals(this.t.m().getType())) {
            return super.getWidgetLayoutParams();
        }
        ((TextView) this.ek).setEllipsize(TextUtils.TruncateAt.END);
        ((TextView) this.ek).setMaxLines(1);
        FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
        widgetLayoutParams.width -= this.sl.f() * 2;
        widgetLayoutParams.height -= this.sl.f() * 2;
        widgetLayoutParams.topMargin += this.sl.f();
        int f = widgetLayoutParams.leftMargin + this.sl.f();
        widgetLayoutParams.leftMargin = f;
        widgetLayoutParams.setMarginStart(f);
        widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
        return widgetLayoutParams;
    }
}
