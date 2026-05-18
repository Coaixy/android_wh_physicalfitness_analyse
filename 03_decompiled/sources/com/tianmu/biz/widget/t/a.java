package com.tianmu.biz.widget.t;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.biz.utils.c0;
import com.tianmu.biz.utils.z;
import com.tianmu.c.g.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    protected View f10473a;
    private String b;
    protected InterfaceC1059a c;
    protected TextView d;
    protected boolean e;
    protected int f;
    protected String g;
    protected int h;

    /* renamed from: com.tianmu.biz.widget.t.a$a, reason: collision with other inner class name */
    public interface InterfaceC1059a {
        void a(ViewGroup viewGroup, int i, com.tianmu.c.q.e.a aVar);
    }

    public a(@NonNull Context context, boolean z) {
        super(context);
        this.e = z;
    }

    public String a(int i, int i2, String str, int i3) {
        return c0.a(getContext(), i, i2, str, i3);
    }

    public void b() {
    }

    public void c() {
    }

    public int getBottomMargin() {
        return this.f;
    }

    public String getTipsString() {
        return this.b;
    }

    public void setBottomMargin(int i) {
        this.f = i;
    }

    public void setConfigRaft(double d) {
    }

    public void setInteractionListener(InterfaceC1059a interfaceC1059a) {
        this.c = interfaceC1059a;
    }

    public void setInteractionTips(String str) {
        if (this.e) {
            this.b = str;
            View view = this.f10473a;
            if (view != null) {
                TextView textView = (TextView) view.findViewById(k.f10601a);
                this.d = textView;
                if (textView != null) {
                    textView.setText(str);
                    this.d.setVisibility(0);
                }
            }
        }
    }

    public void setInteractionTipsShowBg(boolean z) {
        TextView textView;
        View view = this.f10473a;
        if (view == null || (textView = (TextView) view.findViewById(k.f10601a)) == null || z) {
            return;
        }
        textView.setBackground(null);
    }

    public void setShowActionBarUi(boolean z) {
    }

    public void a() {
        this.c = null;
    }

    public void a(float f, int i, boolean z, int i2, Typeface typeface) {
        TextView textView;
        View view = this.f10473a;
        if (view == null || (textView = (TextView) view.findViewById(k.f10601a)) == null) {
            return;
        }
        textView.setTextSize(f);
        textView.setTextColor(i);
        textView.setTypeface(typeface);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.topMargin = i2;
        textView.setLayoutParams(layoutParams);
        if (z) {
            return;
        }
        textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public void a(int i, int i2, int i3, int i4, int i5) {
        TextView textView;
        View view = this.f10473a;
        if (view == null || (textView = (TextView) view.findViewById(k.f10601a)) == null) {
            return;
        }
        textView.setBackgroundResource(i);
        textView.setPadding(z.a(i2), z.a(i3), z.a(i4), z.a(i5));
    }

    public void a(String str, int i, int i2, String str2) {
        TextView textView;
        if (this.f10473a == null || TextUtils.isEmpty(str) || (textView = (TextView) this.f10473a.findViewById(k.b)) == null) {
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
        textView.setPadding(0, z.a(i), 0, 0);
        textView.setTextSize(i2);
        textView.setTextColor(Color.parseColor(str2));
    }
}
