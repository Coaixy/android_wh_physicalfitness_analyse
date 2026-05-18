package com.miui.zeus.mimo.sdk.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MimoMarkView extends LinearLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6928a;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6929a;

        public a(z7 z7Var) {
            this.f6929a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6929a;
            if (z7Var != null) {
                z7Var.onClick(view, MimoMarkView.this.getClickAreaType());
            }
        }
    }

    public MimoMarkView(Context context) {
        super(context);
    }

    private GradientDrawable getGradientDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(w8.a(getContext(), 2.18f));
        gradientDrawable.setColor(Color.parseColor(s.d(new byte[]{Ascii.ETB, 8, 39, 3, 33, 8, 85, 35, 116}, "49f3e0")));
        return gradientDrawable;
    }

    public void a(List<String> list, z7 z7Var) {
        this.f6928a = true;
        if (list == null) {
            list = new ArrayList<>();
        }
        removeAllViews();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            if (!TextUtils.isEmpty(str)) {
                TextView textView = new TextView(getContext());
                textView.setTextSize(2, 10.18f);
                textView.setPadding(w8.a(getContext(), 5.45f), w8.a(getContext(), 1.45f), w8.a(getContext(), 5.45f), w8.a(getContext(), 1.45f));
                textView.setBackground(getGradientDrawable());
                textView.setText(str);
                textView.setTextColor(Color.parseColor(s.d(new byte[]{Ascii.ETB, 1, 116, 0, 0, 117, 39}, "410843")));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i == 0) {
                    layoutParams.leftMargin = 0;
                } else {
                    layoutParams.leftMargin = w8.a(getContext(), 5.45f);
                }
                textView.setLayoutParams(layoutParams);
                addView(textView);
                i++;
            }
        }
        setOnClickListener(new a(z7Var));
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_SCORE_TAG;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size;
        int childCount;
        super.onMeasure(i, i2);
        if (this.f6928a && (size = View.MeasureSpec.getSize(i)) > 0 && (childCount = getChildCount()) > 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= childCount) {
                    i3 = -1;
                    break;
                }
                View childAt = getChildAt(i3);
                if (childAt != null) {
                    i4 += childAt.getMeasuredWidth();
                    if (i3 != 0) {
                        i4 += w8.a(getContext(), 5.45f);
                    }
                    if (i4 >= size) {
                        break;
                    }
                }
                i3++;
            }
            if (i3 == -1) {
                return;
            }
            while (i3 < childCount) {
                View childAt2 = getChildAt(i3);
                if (childAt2 != null) {
                    childAt2.setVisibility(8);
                }
                i3++;
            }
            this.f6928a = false;
        }
    }

    public MimoMarkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MimoMarkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
