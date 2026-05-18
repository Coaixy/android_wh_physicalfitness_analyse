package com.tianmu.c.b.d.f.b;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.NativeExpressAdInfo;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b extends com.tianmu.c.b.d.f.b.a {
    private int C;
    private int D;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final b f10534a;

        public a(b bVar) {
            this.f10534a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.f10534a;
            bVar.c(bVar.C, this.f10534a.D);
        }
    }

    public b(Context context, com.tianmu.c.b.d.f.a.a aVar, NativeExpressAdInfo nativeExpressAdInfo) {
        super(context, aVar, nativeExpressAdInfo);
    }

    private void i() {
        try {
            SpannableStringBuilder downloadInfoTextStyle = getDownloadInfoTextStyle();
            if (downloadInfoTextStyle == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(9);
            layoutParams.addRule(6, this.c.getId());
            TextView textView = new TextView(getContext());
            textView.setTextSize(8.0f);
            textView.setTextColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            textView.setPadding(z.a(3), z.a(1), z.a(23), z.a(5));
            textView.setLayoutParams(layoutParams);
            textView.setBackgroundResource(com.tianmu.c.g.a.f10567a);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(downloadInfoTextStyle);
            this.f10528a.addView(textView);
        } catch (Exception unused) {
        }
    }

    @Override // com.tianmu.c.b.d.f.b.a
    public void d() {
        super.d();
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            frameLayout.post(new a(this));
        }
    }

    @Override // com.tianmu.c.b.d.f.b.a
    public void e() {
        if (this.o.isVideo()) {
            h1.a(this.c, this.o.getMediaView(this.c));
            return;
        }
        this.v = new ImageView(this.c.getContext());
        this.v.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.v.setBackground(new ColorDrawable(-16777216));
        this.v.setScaleType(ImageView.ScaleType.FIT_CENTER);
        TianmuSDK.getInstance().getImageLoader().loadImage(this.m, this.o.getImageUrl(), this.v, getADImageLoaderCallback());
        h1.a(this.c, this.v);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0412  */
    @Override // com.tianmu.c.b.d.f.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f() {
        /*
            Method dump skipped, instructions count: 1073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.c.b.d.f.b.b.f():void");
    }

    @Override // com.tianmu.ad.model.INativeBase
    public View getNativeView() {
        return this;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.n.h() > 0 || this.n.e() > 0) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        int measuredWidth = getMeasuredWidth();
        layoutParams.width = measuredWidth;
        layoutParams.height = (((measuredWidth - this.n.f().b()) - this.n.f().c()) * 9) / 16;
        this.c.setLayoutParams(layoutParams);
    }

    @Override // com.tianmu.c.b.d.f.b.a
    public void a(TextView textView, String str, TextView textView2, String str2) {
        super.a(textView, str, textView2, str2);
        if (!TextUtils.isEmpty(str) || textView == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
