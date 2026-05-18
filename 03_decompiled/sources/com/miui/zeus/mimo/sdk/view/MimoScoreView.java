package com.miui.zeus.mimo.sdk.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import java.math.BigDecimal;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoScoreView extends LinearLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public LinearLayout f6931a;
    public TextView b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public LinearLayout h;
    public z7 i;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MimoScoreView mimoScoreView = MimoScoreView.this;
            z7 z7Var = mimoScoreView.i;
            if (z7Var != null) {
                z7Var.onClick(mimoScoreView, mimoScoreView.getClickAreaType());
            }
        }
    }

    public MimoScoreView(Context context) {
        this(context, null);
    }

    public final int a(double d, double d2) {
        return new BigDecimal(d).compareTo(new BigDecimal(d2));
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_SCORE_TAG;
    }

    public void setTextColor(int i) {
        this.b.setTextColor(i);
    }

    public void setTextSize(float f) {
        this.b.setTextSize(1, f);
    }

    public MimoScoreView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final ImageView a(int i, int i2) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.e, this.f);
        layoutParams.leftMargin = i2 == 0 ? 0 : this.g;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(i == 0 ? a0.t : i == 1 ? a0.w3 : a0.U0);
        return imageView;
    }

    public MimoScoreView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = true;
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(a0.A0, (ViewGroup) null, false);
        this.h = linearLayout;
        addView(linearLayout);
        a(this.h);
    }

    public final void a(View view) {
        this.f6931a = (LinearLayout) view.findViewById(a0.V1);
        this.b = (TextView) view.findViewById(a0.q);
        this.e = w8.a(getContext(), 9.4f);
        this.f = w8.a(getContext(), 9.21f);
        this.g = w8.a(getContext(), 3.69f);
    }

    public void a(double d, String str, z7 z7Var) {
        int i;
        this.i = z7Var;
        if (!this.c) {
            this.h.setOrientation(1);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.topMargin = this.d;
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            this.b.setLayoutParams(layoutParams);
        }
        this.f6931a.removeAllViews();
        double floor = Math.floor(d);
        double d2 = 0.5d + floor;
        if (a(d, floor) != 0) {
            d = (a(d, floor) <= 0 || a(d, d2) > 0) ? Math.ceil(d) : d2;
        }
        double floor2 = Math.floor(d);
        if (a(d, floor2) == 0) {
            i = ((int) floor2) - 1;
        } else {
            int i2 = (int) floor2;
            int i3 = i2 - 1;
            r8 = i3 < 4 ? i2 : -1;
            i = i3;
        }
        int i4 = 0;
        while (i4 < 5) {
            this.f6931a.addView(i4 <= i ? a(2, i4) : i4 <= r8 ? a(1, i4) : a(0, i4));
            i4++;
        }
        if (TextUtils.isEmpty(str)) {
            this.b.setText("");
        } else {
            this.b.setText(str);
        }
        setOnClickListener(new a());
    }
}
