package com.tianmu.biz.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.z;
import com.tianmu.c.g.j1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdTargetView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10416a;
    private ImageView b;
    private TextView c;
    private float d;
    private float e;

    public AdTargetView(@NonNull Context context) {
        super(context);
        this.d = z.a(36);
        this.e = z.a(15);
        b();
    }

    private void b() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(com.tianmu.c.g.d.f10576a, (ViewGroup) this, true);
        this.f10416a = inflate;
        this.b = (ImageView) inflate.findViewById(com.tianmu.c.g.d.b);
        this.c = (TextView) this.f10416a.findViewById(com.tianmu.c.g.d.c);
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.width = (int) this.d;
        layoutParams.height = (int) this.e;
        this.b.setLayoutParams(layoutParams);
        this.b.setVisibility(0);
        this.c.setVisibility(8);
    }

    public void a() {
        try {
            TextView textView = this.c;
            if (textView != null) {
                textView.setBackgroundColor(Color.parseColor("#00000000"));
            }
        } catch (Exception unused) {
        }
    }

    public void setRadio(int i) {
        ImageView imageView = this.b;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadRoundResImage(i, com.tianmu.c.g.b.A, this.b);
    }

    public void setText(int i) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public void setTextColor(String str) {
        try {
            TextView textView = this.c;
            if (textView != null) {
                textView.setTextColor(Color.parseColor(str));
            }
        } catch (Exception unused) {
        }
    }

    public AdTargetView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = z.a(36);
        this.e = z.a(15);
        a(attributeSet);
        b();
    }

    public void a(int i, int i2) {
        ImageView imageView = this.b;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i2;
            this.b.setLayoutParams(layoutParams);
        }
    }

    public void setText(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public AdTargetView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = z.a(36);
        this.e = z.a(15);
        a(attributeSet);
        b();
    }

    private void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, j1.d.f10600a);
        float dimension = obtainStyledAttributes.getDimension(j1.d.b, 0.0f);
        if (dimension > 0.0f) {
            this.d = dimension;
        }
        float dimension2 = obtainStyledAttributes.getDimension(j1.d.c, 0.0f);
        if (dimension2 > 0.0f) {
            this.e = dimension2;
        }
    }
}
