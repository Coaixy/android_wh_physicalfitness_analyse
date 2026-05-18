package com.tianmu.c.b.d.d.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends c {
    public a(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.d.d.c.c
    public void a(int i, int i2, AdSize adSize) {
        if (adSize != null && this.f10507a != null) {
            int min = adSize.getHeight() != 260 ? Math.min((i2 * 16) / 9, i / 2) : i / 2;
            ViewGroup.LayoutParams layoutParams = this.f10507a.getLayoutParams();
            layoutParams.width = min;
            layoutParams.height = i2;
            this.f10507a.setLayoutParams(layoutParams);
        }
        TextView textView = this.b;
        if (textView != null) {
            int lineHeight = i2 / (textView.getLineHeight() + z.a(3));
            if (lineHeight <= 0) {
                lineHeight = 1;
            }
            this.b.setMaxLines(lineHeight);
        }
    }

    @Override // com.tianmu.c.b.d.d.c.c
    public void b() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(h.f10588a, (ViewGroup) this, false);
        this.f = viewGroup;
        this.f10507a = (ImageView) viewGroup.findViewById(h.b);
        this.b = (TextView) this.f.findViewById(h.c);
        this.d = (AdTargetView) this.f.findViewById(h.e);
        this.c = (TextView) this.f.findViewById(h.f);
        this.e = (ImageView) this.f.findViewById(h.g);
    }

    @Override // com.tianmu.c.b.d.d.c.c
    public View getClickView() {
        return this.f;
    }

    @Override // com.tianmu.c.b.d.d.c.c
    public View getView() {
        return this.f;
    }
}
