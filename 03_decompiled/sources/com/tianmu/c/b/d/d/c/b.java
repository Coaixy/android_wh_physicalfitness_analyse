package com.tianmu.c.b.d.d.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends c {
    public b(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.d.d.c.c
    public void a(int i, int i2, AdSize adSize) {
    }

    @Override // com.tianmu.c.b.d.d.c.c
    public void b() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(i.f10591a, (ViewGroup) this, false);
        this.f = viewGroup;
        this.f10507a = (ImageView) viewGroup.findViewById(i.b);
        this.d = (AdTargetView) this.f.findViewById(i.c);
        this.c = (TextView) this.f.findViewById(i.d);
        this.e = (ImageView) this.f.findViewById(i.e);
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
