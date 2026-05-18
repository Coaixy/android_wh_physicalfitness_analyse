package com.miui.zeus.mimo.sdk.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoBookmarkView extends RelativeLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public RelativeLayout f6925a;
    public RelativeLayout b;
    public ImageView c;
    public TextView d;
    public int e;
    public int f;
    public float g;
    public float h;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MimoBookmarkView.this.f6925a.getHeight();
            MimoBookmarkView.this.f6925a.getWidth();
            MimoBookmarkView mimoBookmarkView = MimoBookmarkView.this;
            mimoBookmarkView.c.setX((mimoBookmarkView.f6925a.getX() - w8.a(MimoBookmarkView.this.getContext(), 3.6f)) + MimoBookmarkView.this.e);
            MimoBookmarkView mimoBookmarkView2 = MimoBookmarkView.this;
            mimoBookmarkView2.c.setY((mimoBookmarkView2.f6925a.getY() - w8.a(MimoBookmarkView.this.getContext(), 194.0f)) + w8.a(MimoBookmarkView.this.getContext(), 11.2f) + MimoBookmarkView.this.f);
            MimoBookmarkView mimoBookmarkView3 = MimoBookmarkView.this;
            mimoBookmarkView3.addView(mimoBookmarkView3.c, mimoBookmarkView3.b());
        }
    }

    public MimoBookmarkView(Context context) {
        this(context, null);
    }

    public final RelativeLayout.LayoutParams a() {
        RelativeLayout.LayoutParams layoutParams;
        int d = w8.d(getContext());
        if (w8.c(getContext()) < d) {
            w8.d(getContext());
            d = w8.c(getContext());
        }
        if (getResources().getConfiguration().orientation == 2) {
            int a2 = (int) ((d - w8.a(getContext(), 112.7f)) * 0.854d);
            int a3 = w8.a(getContext(), 42.7f);
            layoutParams = new RelativeLayout.LayoutParams((int) (a2 * 1.78d), a2);
            layoutParams.setMargins(0, 0, 0, a3);
        } else {
            int a4 = w8.a(getContext(), 9.0f);
            int d2 = w8.d(getContext()) - (w8.a(getContext(), 35.0f) * 2);
            layoutParams = new RelativeLayout.LayoutParams(d2, (int) (d2 * 1.78f));
            layoutParams.setMargins(0, 0, 0, a4);
        }
        layoutParams.addRule(13);
        return layoutParams;
    }

    @NonNull
    public final RelativeLayout.LayoutParams b() {
        Context context;
        float f;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 123.0f), w8.a(getContext(), 192.0f));
        if (getResources().getConfiguration().orientation == 2) {
            this.e = w8.a(getContext(), 8.3f);
            context = getContext();
            f = 29.0f;
        } else {
            this.e = w8.a(getContext(), 18.3f);
            context = getContext();
            f = 32.0f;
        }
        this.f = w8.a(context, f);
        this.g = this.e + w8.a(getContext(), 12.7f);
        this.h = this.f - w8.a(getContext(), 18.0f);
        return layoutParams;
    }

    public final void c() {
        int a2;
        int a3;
        setClipChildren(false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.f6925a = relativeLayout;
        relativeLayout.setId(View.generateViewId());
        this.f6925a.post(new a());
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        this.b = relativeLayout2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(s.d(new byte[]{Ascii.SYN, 37, 117, 38, 115, 32, 88}, "5c3c6d")));
        gradientDrawable.setCornerRadius(w8.a(getContext(), 14.5f));
        relativeLayout2.setBackground(gradientDrawable);
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setImageResource(a0.F4);
        this.c.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.c.setLayoutParams(b());
        TextView textView = new TextView(getContext());
        this.d = textView;
        textView.setId(View.generateViewId());
        this.d.setEms(1);
        this.d.setGravity(17);
        this.d.setText(s.d(new byte[]{-48, -119, -71, -46, -15, -64, -121, -21, -102, -40, -70, -10}, "4234fe"));
        this.d.setTextColor(Color.parseColor(s.d(new byte[]{Ascii.NAK, 6, 95, 6, 113, 2, 32}, "61f542")));
        this.d.setTypeface(Typeface.defaultFromStyle(1));
        this.d.setLineSpacing(0.0f, 0.9f);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(a0.Q4);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 13.0f), w8.a(getContext(), 13.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(21);
        if (getResources().getConfiguration().orientation == 2) {
            a2 = w8.a(getContext(), 10.0f);
            a3 = w8.a(getContext(), 11.0f);
        } else {
            a2 = w8.a(getContext(), 20.0f);
            a3 = w8.a(getContext(), 20.0f);
        }
        layoutParams.setMargins(0, 0, a2, a3);
        imageView2.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(21);
        layoutParams2.addRule(2, imageView2.getId());
        if (getResources().getConfiguration().orientation == 2) {
            layoutParams2.setMargins(0, 0, w8.a(getContext(), 10.0f), w8.a(getContext(), 2.0f));
            this.d.setTextSize(1, 11.0f);
        } else {
            layoutParams2.setMargins(0, 0, w8.a(getContext(), 20.0f), w8.a(getContext(), 2.0f));
            this.d.setTextSize(1, 13.0f);
        }
        this.d.setLayoutParams(layoutParams2);
        this.b.addView(this.d);
        this.b.addView(imageView2);
        addView(this.b, a());
        addView(this.f6925a, a());
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_OTHER;
    }

    public void setRecommendText(String str) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public MimoBookmarkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(View view) {
        RelativeLayout relativeLayout = this.f6925a;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.removeAllViews();
        this.f6925a.addView(view, new RelativeLayout.LayoutParams(-1, -1));
    }

    public MimoBookmarkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0;
        this.f = 0;
        this.g = 0.0f;
        this.h = 0.0f;
        c();
    }
}
