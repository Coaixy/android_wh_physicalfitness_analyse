package com.tianmu.c.b.d.h.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.b1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends e {
    public d(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void a() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(b1.f10572a, (ViewGroup) this, false);
        this.f10555a = viewGroup;
        this.i = (RelativeLayout) viewGroup.findViewById(b1.b);
        this.j = (TextView) this.f10555a.findViewById(b1.c);
        AdTargetView adTargetView = (AdTargetView) this.f10555a.findViewById(b1.d);
        this.c = adTargetView;
        adTargetView.setRadio(3);
        this.d = (ImageView) this.f10555a.findViewById(b1.e);
    }

    @Override // com.tianmu.c.b.d.h.a.e
    public boolean c() {
        return false;
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void setContainerPadding(com.tianmu.c.b.d.f.c.e eVar) {
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout == null || eVar == null) {
            return;
        }
        relativeLayout.setPadding(eVar.b(), eVar.d(), eVar.c(), eVar.a());
    }

    @Override // com.tianmu.c.b.d.h.a.e, com.tianmu.c.b.d.h.a.b
    public void a(int i, int i2) {
        if (i > 0 || i2 > 0) {
            try {
                if (i > 0 && i2 == 0) {
                    int paddingLeft = this.i.getPaddingLeft();
                    int paddingRight = this.i.getPaddingRight();
                    ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
                    layoutParams.width = i - (paddingLeft + paddingRight);
                    this.j.setLayoutParams(layoutParams);
                    return;
                }
                int i3 = 1;
                if (i != 0 || i2 <= 0) {
                    int paddingLeft2 = this.i.getPaddingLeft();
                    int paddingRight2 = this.i.getPaddingRight();
                    int paddingTop = i2 - (this.i.getPaddingTop() + this.i.getPaddingBottom());
                    int paddingTop2 = this.j.getPaddingTop();
                    int paddingBottom = this.j.getPaddingBottom();
                    ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
                    layoutParams2.width = i - (paddingLeft2 + paddingRight2);
                    layoutParams2.height = paddingTop;
                    this.j.setLayoutParams(layoutParams2);
                    int lineHeight = (paddingTop - (paddingTop2 + paddingBottom)) / this.j.getLineHeight();
                    if (lineHeight > 0) {
                        i3 = lineHeight;
                    }
                } else {
                    int paddingTop3 = i2 - (this.i.getPaddingTop() + this.i.getPaddingBottom());
                    int paddingTop4 = this.j.getPaddingTop();
                    int paddingBottom2 = this.j.getPaddingBottom();
                    ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
                    layoutParams3.height = paddingTop3;
                    this.j.setLayoutParams(layoutParams3);
                    int lineHeight2 = (paddingTop3 - (paddingTop4 + paddingBottom2)) / this.j.getLineHeight();
                    if (lineHeight2 > 0) {
                        i3 = lineHeight2;
                    }
                }
                this.j.setMaxLines(i3);
            } catch (Exception unused) {
            }
        }
    }
}
