package com.opos.mobad.template.h;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.baseview.BaseTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    private TextView f9454a;
    private View b;
    private BaseTextView c;
    private int d;
    private a.InterfaceC0977a e;

    public t(Context context, int i) {
        super(context);
        this.d = i;
        a();
    }

    public static t a(Context context) {
        return a(context, 0);
    }

    public static t a(Context context, int i) {
        return new t(context, i);
    }

    private void a() {
        setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(com.opos.cmn.an.h.f.a.a(getContext(), 14.0f));
        int a2 = com.opos.cmn.an.h.f.a.a(getContext(), 4.0f);
        int a3 = com.opos.cmn.an.h.f.a.a(getContext(), 12.0f);
        setPadding(a3, a2, a3, a2);
        TextView textView = new TextView(getContext());
        this.f9454a = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.f9454a;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f9454a.setSingleLine();
        addView(this.f9454a, new LinearLayout.LayoutParams(-2, -1));
        View view = new View(getContext());
        this.b = view;
        view.setBackgroundColor(Color.parseColor("#4DFFFFFF"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(getContext(), 1.0f), com.opos.cmn.an.h.f.a.a(getContext(), 12.0f));
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 8.0f);
        addView(this.b, layoutParams);
        BaseTextView baseTextView = new BaseTextView(getContext());
        this.c = baseTextView;
        baseTextView.setTextSize(1, 14.0f);
        this.c.setMaxLines(1);
        this.c.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = com.opos.cmn.an.h.f.a.a(getContext(), 8.0f);
        layoutParams2.weight = 1.0f;
        int i = this.d;
        if (i == 2 || i == 1) {
            gradientDrawable.setColor(-1305333198);
            this.f9454a.setTextColor(Color.parseColor("#E5FFFFFF"));
            this.c.setTextColor(Color.parseColor("#E5FFFFFF"));
        } else {
            gradientDrawable.setColor(-1288555982);
            this.f9454a.setTextColor(Color.parseColor("#FFFFFF"));
            this.c.setTextColor(Color.parseColor("#FFBB0E"));
            com.opos.mobad.template.cmn.p pVar = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.t.1
                @Override // com.opos.mobad.template.cmn.p
                public void b(View view2, int[] iArr) {
                    com.opos.cmn.an.f.a.b("RewardLeftBar", "onVIPClick");
                    if (t.this.e != null) {
                        t.this.e.l(view2, iArr);
                    }
                }
            };
            this.c.setOnClickListener(pVar);
            this.c.setOnTouchListener(pVar);
            this.c.a(new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.h.t.2
                @Override // com.opos.mobad.template.cmn.baseview.f
                public void a(View view2, int i2, boolean z) {
                    com.opos.cmn.an.f.a.a("RewardLeftBar", "onMockEventIntercepted->clickMockEvent:" + i2 + ";disAllowClick:" + z + ";view:" + view2.getClass().getName());
                    if (t.this.e != null) {
                        t.this.e.a(view2, i2, z);
                    }
                }
            });
        }
        addView(this.c, layoutParams2);
        setBackground(gradientDrawable);
    }

    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.e = interfaceC0977a;
    }

    public void a(String str, int i) {
        BaseTextView baseTextView;
        String str2;
        if (TextUtils.isEmpty(str) && i == 0) {
            setVisibility(8);
            return;
        }
        if (this.f9454a != null) {
            if (getVisibility() != 0) {
                setVisibility(0);
            }
            this.f9454a.setVisibility(0);
            this.f9454a.setText(str);
        }
        View view = this.b;
        if (i == 0) {
            view.setVisibility(8);
            this.c.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        this.c.setVisibility(0);
        if (i == 1) {
            baseTextView = this.c;
            str2 = "跳过广告";
        } else if (i != 2) {
            this.c.setVisibility(8);
            this.c.setVisibility(8);
            return;
        } else {
            baseTextView = this.c;
            str2 = "VIP免广告";
        }
        baseTextView.setText(str2);
        this.c.setVisibility(0);
    }
}
