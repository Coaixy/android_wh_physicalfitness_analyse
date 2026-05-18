package com.tianmu.c.b.d.h.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.a1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends b {
    private RelativeLayout i;
    protected int j;

    public c(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(a1.f10569a, (ViewGroup) this, false);
        this.f10555a = viewGroup;
        this.i = (RelativeLayout) viewGroup.findViewById(a1.b);
        this.b = (ImageView) this.f10555a.findViewById(a1.c);
        this.c = (AdTargetView) this.f10555a.findViewById(a1.d);
        this.d = (ImageView) this.f10555a.findViewById(a1.e);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void b(int i, int i2, boolean z) {
        AdTargetView adTargetView;
        if (z && this.d != null) {
            this.c.setVisibility(8);
            return;
        }
        if (i <= 0 || i2 <= 0 || (adTargetView = this.c) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = adTargetView.getLayoutParams();
        layoutParams.width = z.a(i);
        layoutParams.height = z.a(i2);
        this.c.setLayoutParams(layoutParams);
        this.c.a(layoutParams.width, layoutParams.height);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public View getClickView() {
        return this.f10555a;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public View getView() {
        return this.f10555a;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void setImagePadding(int i) {
        this.j = i;
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (i <= 0 && i2 <= 0) {
            int a2 = z.a(80);
            i2 = z.a(80);
            i = a2;
        }
        if (i <= 0 || i2 != 0) {
            if (i != 0 || i2 <= 0) {
                layoutParams.width = i;
            } else {
                layoutParams.width = i2;
            }
            layoutParams.height = i2;
        } else {
            layoutParams.width = i;
            layoutParams.height = i;
        }
        int a3 = z.a(this.j);
        this.b.setPadding(a3, a3, a3, a3);
        this.b.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.i.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = i2;
        this.i.setLayoutParams(layoutParams2);
    }

    @Override // com.tianmu.c.b.d.h.a.b
    public void a(int i, int i2, boolean z) {
        ImageView imageView;
        ImageView imageView2;
        if (z && (imageView2 = this.d) != null) {
            imageView2.setVisibility(8);
            return;
        }
        if (i <= 0 || i2 <= 0 || (imageView = this.d) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = z.a(i);
        layoutParams.height = z.a(i2);
        this.d.setLayoutParams(layoutParams);
    }
}
