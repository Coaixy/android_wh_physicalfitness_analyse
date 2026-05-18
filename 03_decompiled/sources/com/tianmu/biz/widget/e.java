package com.tianmu.biz.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.gravityrotation.GravityRotationView;
import com.tianmu.c.g.q;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    private View f10424a;
    private LinearLayout b;
    private TextView c;

    public e(@NonNull Context context, String str) {
        super(context);
        f();
        setActionText(str);
    }

    private void d() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        int a2 = z.a(4);
        this.b.setPadding(a2, 0, a2, 0);
        this.b.setLayoutParams(layoutParams);
    }

    private void e() {
        TextView textView = this.c;
        if (textView != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            this.c.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], null, compoundDrawables[3]);
        }
    }

    private void f() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(q.f10613a, (ViewGroup) this, true);
        this.f10424a = inflate;
        this.b = (LinearLayout) this.f10424a.findViewById(q.c);
        this.c = (TextView) this.f10424a.findViewById(q.d);
        a((int) (z.d() * 0.9d), -2);
    }

    public void a() {
        this.c.setCompoundDrawables(null, null, this.c.getCompoundDrawables()[2], null);
    }

    public void b() {
    }

    public void c() {
        e();
        d();
    }

    public View getClickArea() {
        return this.b;
    }

    public GravityRotationView getGravityFront() {
        return (GravityRotationView) this.f10424a.findViewById(q.e);
    }

    public void setActionText(String str) {
        TextView textView = this.c;
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                str = "点击跳转至详情页或第三方应用";
            }
            textView.setText(str);
        }
    }

    public void setBg(int i) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(i);
        }
    }

    public void setFontSize(float f) {
        TextView textView = (TextView) this.f10424a.findViewById(q.d);
        this.c = textView;
        textView.setTextSize(f);
    }

    public void setGravityRotationViewHeight(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getGravityFront().getLayoutParams();
        layoutParams.height = z.a(i);
        getGravityFront().setLayoutParams(layoutParams);
    }

    public void setLeftLogo(int i) {
        if (i <= 0 || this.c == null) {
            return;
        }
        Drawable drawable = getResources().getDrawable(i);
        drawable.setBounds(0, 0, z.a(20), z.a(20));
        Drawable drawable2 = getResources().getDrawable(com.tianmu.c.g.b.x);
        drawable2.setBounds(0, 0, z.a(10), z.a(18));
        this.c.setCompoundDrawables(drawable, null, drawable2, null);
        this.c.setCompoundDrawablePadding(z.a(10));
    }

    public void setMinHeight(int i) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            linearLayout.setMinimumHeight(i);
        }
    }

    public void a(int i, int i2) {
        if (i <= 0) {
            i = -1;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        int a2 = z.a(5);
        int a3 = z.a(5);
        this.b.setPadding(a2, a3, a2, a3);
        this.b.setLayoutParams(layoutParams);
    }
}
