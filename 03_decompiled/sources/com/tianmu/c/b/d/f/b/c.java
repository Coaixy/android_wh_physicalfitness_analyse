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
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.e0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.tianmu.c.b.d.f.b.a {

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final c f10535a;

        public a(c cVar) {
            this.f10535a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeExpressAdInfo nativeExpressAdInfo = this.f10535a.o;
            if (nativeExpressAdInfo == null || TextUtils.isEmpty(nativeExpressAdInfo.getDesc())) {
                return;
            }
            if (this.f10535a.i.getPaint().measureText(this.f10535a.o.getDesc()) > this.f10535a.i.getWidth()) {
                this.f10535a.i.setGravity(1);
            }
        }
    }

    public c(Context context, com.tianmu.c.b.d.f.a.a aVar, NativeExpressAdInfo nativeExpressAdInfo) {
        super(context, aVar, nativeExpressAdInfo);
    }

    public int a(com.tianmu.c.b.d.f.a.a aVar) {
        return aVar.h() <= 0 ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE : (int) (((aVar.h() - (aVar.f().b() + aVar.f().c())) - (aVar.l().b() + aVar.l().b())) * 0.35d);
    }

    @Override // com.tianmu.c.b.d.f.b.a
    public void e() {
    }

    @Override // com.tianmu.c.b.d.f.b.a
    public void f() {
        View inflate = ((LayoutInflater) this.m.getSystemService("layout_inflater")).inflate(e0.f10580a, (ViewGroup) null);
        this.p = inflate;
        this.f = (AdTargetView) inflate.findViewById(e0.b);
        this.g = (TextView) this.p.findViewById(e0.c);
        this.f10528a = (RelativeLayout) this.p.findViewById(e0.d);
        this.f10528a.setBackground(a(this.n.g(), this.n.d()));
        RelativeLayout relativeLayout = (RelativeLayout) this.p.findViewById(e0.e);
        this.b = relativeLayout;
        relativeLayout.setPadding(this.n.f().b(), this.n.f().d(), this.n.f().c(), this.n.f().a());
        int a2 = a(this.n);
        int i = (a2 * 9) / 16;
        ImageView imageView = (ImageView) this.p.findViewById(e0.f);
        this.e = imageView;
        imageView.setBackground(new ColorDrawable(-16777216));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(a2, i);
        layoutParams.addRule(9);
        this.e.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.e.setLayoutParams(layoutParams);
        TextView textView = (TextView) this.p.findViewById(e0.g);
        this.h = textView;
        textView.setTextSize(this.n.o().e());
        this.h.setTextColor(Color.parseColor(this.n.o().c()));
        TextView textView2 = (TextView) this.p.findViewById(e0.h);
        this.i = textView2;
        textView2.setTextSize(this.n.k().e());
        this.i.setTextColor(Color.parseColor(this.n.k().c()));
        this.i.post(new a(this));
        i();
        a(i);
        h1.a(this, this.p, new ViewGroup.LayoutParams(-1, -2));
    }

    @Override // com.tianmu.ad.model.INativeBase
    public View getNativeView() {
        return this;
    }

    public void i() {
        ImageView imageView = (ImageView) this.p.findViewById(e0.i);
        this.k = imageView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.setMargins(this.n.b().b(), this.n.b().d(), this.n.b().c(), this.n.b().a());
        this.k.setLayoutParams(layoutParams);
    }

    public void a(int i) {
        TextView textView = this.i;
        if (textView == null || this.h == null) {
            return;
        }
        int lineHeight = (i - textView.getLineHeight()) / this.h.getLineHeight();
        if (lineHeight <= 0) {
            lineHeight = 1;
        } else if (lineHeight > 2) {
            lineHeight = 2;
        }
        this.h.setMaxLines(lineHeight);
    }

    @Override // com.tianmu.c.b.d.f.b.a
    public void a(int i, int i2) {
        if (i2 > 0 && i2 <= z.a(90)) {
            int d = (i2 - this.n.f().d()) - this.n.f().a();
            ImageView imageView = this.e;
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.height = d;
                layoutParams.width = (d * 16) / 9;
                this.e.setLayoutParams(layoutParams);
            }
            a(d);
        }
    }
}
