package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.c8;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.d8;
import com.miui.zeus.mimo.sdk.e8;
import com.miui.zeus.mimo.sdk.f8;
import com.miui.zeus.mimo.sdk.g8;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import ijiami_1011.s.s.s;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SixElementsView extends LinearLayout implements y7 {
    public static final /* synthetic */ int m = 0;

    /* renamed from: a, reason: collision with root package name */
    public String f6963a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public int h;
    public e i;
    public int j;
    public int k;
    public int l;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int width = SixElementsView.this.getWidth();
            int height = SixElementsView.this.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            SixElementsView.a(SixElementsView.this);
            SixElementsView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SixElementsView sixElementsView = SixElementsView.this;
            e eVar = sixElementsView.i;
            if (eVar != null) {
                eVar.a(sixElementsView.d);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SixElementsView sixElementsView = SixElementsView.this;
            e eVar = sixElementsView.i;
            if (eVar != null) {
                eVar.a(sixElementsView.e);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SixElementsView sixElementsView = SixElementsView.this;
            e eVar = sixElementsView.i;
            if (eVar != null) {
                eVar.a(sixElementsView.f);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    public SixElementsView(Context context) {
        this(context, null);
    }

    private LinearLayout getSixElementDiverView() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(w8.a(getContext(), 0.73f), w8.a(getContext(), 8.73f));
        layoutParams.leftMargin = w8.a(getContext(), 3.64f);
        layoutParams.rightMargin = w8.a(getContext(), 3.64f);
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(this.k);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(view);
        return linearLayout;
    }

    public final float a(TextView textView) {
        TextPaint paint;
        if (textView == null) {
            return 0.0f;
        }
        String charSequence = textView.getText().toString();
        if (TextUtils.isEmpty(charSequence) || (paint = textView.getPaint()) == null) {
            return 0.0f;
        }
        return paint.measureText(charSequence);
    }

    public ClickAreaType getClickAreaType() {
        return null;
    }

    public int getLines() {
        return this.l;
    }

    public int getTextColor() {
        return this.j;
    }

    public void setOnItemClickListener(e eVar) {
        this.i = eVar;
    }

    public void setShowGravity(int i) {
        this.h = i;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.j = i;
        this.k = i;
        invalidate();
    }

    public SixElementsView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final int a(List<TextView> list) {
        int i = -1;
        if (list.isEmpty()) {
            return -1;
        }
        float f = 2.1474836E9f;
        for (int i2 = 0; i2 < list.size(); i2++) {
            float a2 = a(list.get(i2));
            if (a2 < f) {
                i = i2;
                f = a2;
            }
        }
        return i;
    }

    public SixElementsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 16;
        this.j = Color.parseColor(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 1, 32, 35, 39, 114, 39, 35, 116}, "c5dea4"));
        this.k = Color.parseColor(s.d(new byte[]{71, 82, 82, 116, 34, 126, 39, 35, 116}, "daa2d8"));
        a(context, attributeSet);
    }

    public final TextView a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 9.45f);
        if (i == 3) {
            str = s.d(new byte[]{-40, -94, -90, -122, -107, -80}, "186a21");
        } else if (i == 4) {
            str = s.d(new byte[]{-45, -86, -80, -120, -87, -91}, "573a05");
        } else if (i == 5) {
            str = s.d(new byte[]{-45, -39, -19, -43, -118, -67}, "7bf210");
        }
        textView.setText(str);
        textView.setTag(a0.p, Integer.valueOf(i));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setTextColor(this.j);
        return textView;
    }

    public final void a() {
        TextView a2 = a(this.f6963a, 0);
        TextView a3 = a(this.b, 1);
        TextView a4 = a(this.c, 2);
        TextView a5 = a(this.d, 3);
        TextView a6 = a(this.e, 4);
        TextView a7 = a(this.f, 5);
        LinearLayout sixElementDiverView = getSixElementDiverView();
        if (a2 != null) {
            addView(a2);
            if (a3 != null || a4 != null || a5 != null || a6 != null || a7 != null) {
                addView(sixElementDiverView);
            }
            a2.setVisibility(4);
            sixElementDiverView.setVisibility(4);
        }
        LinearLayout sixElementDiverView2 = getSixElementDiverView();
        if (a3 != null) {
            addView(a3);
            if (a4 != null || a5 != null || a6 != null || a7 != null) {
                addView(sixElementDiverView2);
            }
            a3.setVisibility(4);
            sixElementDiverView2.setVisibility(4);
        }
        LinearLayout sixElementDiverView3 = getSixElementDiverView();
        if (a4 != null) {
            addView(a4);
            if (a5 != null || a6 != null || a7 != null) {
                addView(sixElementDiverView3);
            }
            a4.setVisibility(4);
            sixElementDiverView3.setVisibility(4);
        }
        LinearLayout sixElementDiverView4 = getSixElementDiverView();
        if (a5 != null) {
            addView(a5);
            if (a6 != null || a7 != null) {
                addView(sixElementDiverView4);
            }
            a5.setOnClickListener(new b());
            a5.setVisibility(4);
            sixElementDiverView4.setVisibility(4);
        }
        LinearLayout sixElementDiverView5 = getSixElementDiverView();
        if (a6 != null) {
            addView(a6);
            if (a7 != null) {
                addView(sixElementDiverView5);
            }
            a6.setOnClickListener(new c());
            a6.setVisibility(4);
            sixElementDiverView5.setVisibility(4);
        }
        if (a7 != null) {
            a7.setOnClickListener(new d());
            addView(a7);
            a7.setVisibility(4);
        }
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.g);
            this.j = obtainStyledAttributes.getColor(a0.E4, this.j);
            this.k = obtainStyledAttributes.getColor(a0.V3, this.k);
            obtainStyledAttributes.recycle();
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.f6963a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        removeAllViews();
        setOrientation(0);
        setGravity(this.h);
        a();
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    public static void a(SixElementsView sixElementsView) {
        int childCount = sixElementsView.getChildCount();
        if (childCount <= 0) {
            ViewGroup.LayoutParams layoutParams = sixElementsView.getLayoutParams();
            layoutParams.width = 0;
            sixElementsView.setLayoutParams(layoutParams);
            return;
        }
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = sixElementsView.getChildAt(i);
            if (childAt != null) {
                f += childAt instanceof TextView ? sixElementsView.a((TextView) childAt) : childAt.getWidth();
            }
        }
        if (f <= sixElementsView.getWidth()) {
            sixElementsView.l = 1;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = sixElementsView.getChildAt(i2);
                if (childAt2 != null) {
                    childAt2.setVisibility(0);
                }
            }
            ViewGroup.LayoutParams layoutParams2 = sixElementsView.getLayoutParams();
            layoutParams2.width = (int) f;
            sixElementsView.setLayoutParams(layoutParams2);
            return;
        }
        if (sixElementsView.g) {
            sixElementsView.l = 1;
            sixElementsView.removeAllViews();
            sixElementsView.setOrientation(0);
            sixElementsView.setGravity(sixElementsView.h);
            sixElementsView.a();
            sixElementsView.getViewTreeObserver().addOnGlobalLayoutListener(new c8(sixElementsView));
            return;
        }
        sixElementsView.l = 2;
        sixElementsView.removeAllViews();
        sixElementsView.setOrientation(1);
        TextView a2 = sixElementsView.a(sixElementsView.f6963a, 0);
        TextView a3 = sixElementsView.a(sixElementsView.b, 1);
        TextView a4 = sixElementsView.a(sixElementsView.c, 2);
        TextView a5 = sixElementsView.a(sixElementsView.d, 3);
        TextView a6 = sixElementsView.a(sixElementsView.e, 4);
        TextView a7 = sixElementsView.a(sixElementsView.f, 5);
        LinearLayout linearLayout = new LinearLayout(sixElementsView.getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(sixElementsView.h);
        LinearLayout sixElementDiverView = sixElementsView.getSixElementDiverView();
        if (a2 != null) {
            linearLayout.addView(a2);
            if (a3 != null) {
                linearLayout.addView(sixElementDiverView);
            }
            a2.setVisibility(4);
            sixElementDiverView.setVisibility(4);
        }
        if (a3 != null) {
            linearLayout.addView(a3);
            a3.setVisibility(4);
        }
        sixElementsView.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(sixElementsView.getContext());
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(sixElementsView.h);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = w8.a(sixElementsView.getContext(), 2.0f);
        linearLayout2.setLayoutParams(layoutParams3);
        LinearLayout sixElementDiverView2 = sixElementsView.getSixElementDiverView();
        if (a4 != null) {
            linearLayout2.addView(a4);
            if (a5 != null || a6 != null || a7 != null) {
                linearLayout2.addView(sixElementDiverView2);
            }
            a4.setVisibility(4);
            sixElementDiverView2.setVisibility(4);
        }
        LinearLayout sixElementDiverView3 = sixElementsView.getSixElementDiverView();
        if (a5 != null) {
            a5.setOnClickListener(new d8(sixElementsView));
            linearLayout2.addView(a5);
            if (a6 != null || a7 != null) {
                linearLayout2.addView(sixElementDiverView3);
            }
            a5.setVisibility(4);
            sixElementDiverView3.setVisibility(4);
        }
        LinearLayout sixElementDiverView4 = sixElementsView.getSixElementDiverView();
        if (a6 != null) {
            a6.setOnClickListener(new e8(sixElementsView));
            linearLayout2.addView(a6);
            if (a7 != null) {
                linearLayout2.addView(sixElementDiverView4);
            }
            a6.setVisibility(4);
            sixElementDiverView4.setVisibility(4);
        }
        if (a7 != null) {
            a7.setOnClickListener(new f8(sixElementsView));
            linearLayout2.addView(a7);
            a7.setVisibility(4);
        }
        sixElementsView.addView(linearLayout2);
        sixElementsView.getViewTreeObserver().addOnGlobalLayoutListener(new g8(sixElementsView, linearLayout, a2, a3, linearLayout2, a4));
    }
}
