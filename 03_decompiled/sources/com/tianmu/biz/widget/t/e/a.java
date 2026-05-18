package com.tianmu.biz.widget.t.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.tianmu.c.g.i1;
import com.tianmu.c.g.t0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends c {
    public static int u = 1;
    private ImageView s;
    private TranslateAnimation t;

    public a(Context context, String str) {
        super(context, false, false, str);
        new HashMap();
    }

    @Override // com.tianmu.biz.widget.t.e.c, com.tianmu.biz.widget.t.a
    public void a() {
        super.a();
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.clearAnimation();
            this.s = null;
        }
        TranslateAnimation translateAnimation = this.t;
        if (translateAnimation != null) {
            translateAnimation.cancel();
            this.t = null;
        }
    }

    @Override // com.tianmu.biz.widget.t.e.c, com.tianmu.biz.widget.t.a
    public void c() {
        TranslateAnimation translateAnimation = this.t;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
        ImageView imageView = this.s;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    @Override // com.tianmu.biz.widget.t.e.c
    public void d() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(t0.f10620a, (ViewGroup) this, true);
        this.f10473a = inflate;
        this.s = (ImageView) inflate.findViewById(t0.b);
        setInteractionTips(a(2, 21, this.g, i1.b));
    }

    @Override // com.tianmu.biz.widget.t.e.c
    public void f() {
        if (this.t == null) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 15.0f, 0, -15.0f);
            this.t = translateAnimation;
            translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
            this.t.setDuration(1000L);
            this.t.setRepeatCount(-1);
            this.t.setRepeatMode(2);
        }
        this.s.startAnimation(this.t);
    }

    @Override // com.tianmu.biz.widget.t.e.c, com.tianmu.biz.widget.t.a
    public void setShowActionBarUi(boolean z) {
        this.f = z ? 150 : 32;
    }
}
