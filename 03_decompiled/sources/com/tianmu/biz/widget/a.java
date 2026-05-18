package com.tianmu.biz.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tianmu.biz.utils.b1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    protected View f10418a;
    private LinearLayout b;
    private TextView c;

    public a(@NonNull Context context) {
        super(context);
        a();
    }

    private void a() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(com.tianmu.c.g.e.f10579a, (ViewGroup) this, true);
        this.f10418a = inflate;
        this.b = (LinearLayout) inflate.findViewById(com.tianmu.c.g.e.b);
        this.c = (TextView) this.f10418a.findViewById(com.tianmu.c.g.e.c);
    }

    public void setWidth(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.width = i;
        this.b.setLayoutParams(layoutParams);
    }

    public void a(com.tianmu.c.j.a aVar, boolean z, boolean z2) {
        if (aVar == null || this.c == null) {
            return;
        }
        SpannableStringBuilder a2 = b1.a(getContext(), aVar, !z, (b1.e) null, z2);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        this.c.setVisibility(0);
        this.c.setMovementMethod(LinkMovementMethod.getInstance());
        this.c.setText(a2);
    }
}
