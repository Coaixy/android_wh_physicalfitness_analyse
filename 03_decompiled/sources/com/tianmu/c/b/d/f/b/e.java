package com.tianmu.c.b.d.f.b;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.n0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends c {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final e f10537a;

        public a(e eVar) {
            this.f10537a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeExpressAdInfo nativeExpressAdInfo = this.f10537a.o;
            if (nativeExpressAdInfo == null || TextUtils.isEmpty(nativeExpressAdInfo.getDesc())) {
                return;
            }
            if (this.f10537a.i.getPaint().measureText(this.f10537a.o.getDesc()) > this.f10537a.i.getWidth()) {
                this.f10537a.i.setGravity(1);
            }
        }
    }

    public e(Context context, com.tianmu.c.b.d.f.a.a aVar, NativeExpressAdInfo nativeExpressAdInfo) {
        super(context, aVar, nativeExpressAdInfo);
    }

    @Override // com.tianmu.c.b.d.f.b.c, com.tianmu.c.b.d.f.b.a
    public void f() {
        View inflate = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(n0.f10608a, (ViewGroup) null);
        this.p = inflate;
        this.f = (AdTargetView) inflate.findViewById(n0.b);
        this.g = (TextView) this.p.findViewById(n0.c);
        this.f10528a = (RelativeLayout) this.p.findViewById(n0.d);
        this.f10528a.setBackground(a(this.n.g(), this.n.d()));
        RelativeLayout relativeLayout = (RelativeLayout) this.p.findViewById(n0.e);
        this.b = relativeLayout;
        relativeLayout.setPadding(this.n.f().b(), this.n.f().d(), this.n.f().c(), this.n.f().a());
        int a2 = a(this.n);
        int i = (a2 * 9) / 16;
        this.e = (ImageView) this.p.findViewById(n0.f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a2, i);
        layoutParams.addRule(11);
        this.e.setLayoutParams(layoutParams);
        this.e.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.e.setBackground(new ColorDrawable(-16777216));
        TextView textView = (TextView) this.p.findViewById(n0.g);
        this.h = textView;
        textView.setTextSize(this.n.o().e());
        this.h.setTextColor(Color.parseColor(this.n.o().c()));
        TextView textView2 = (TextView) this.p.findViewById(n0.h);
        this.i = textView2;
        textView2.setTextSize(this.n.k().e());
        this.i.setTextColor(Color.parseColor(this.n.k().c()));
        this.i.post(new a(this));
        i();
        a(i);
        h1.a(this, this.p, new ViewGroup.LayoutParams(-1, -2));
    }
}
