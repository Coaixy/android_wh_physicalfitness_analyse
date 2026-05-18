package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.feedback.DislikeManagerV2;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import com.xiaomi.ad.feedback.IAdFeedbackListener;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AdMarkICP extends LinearLayout implements y7 {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a, reason: collision with root package name */
    public TextView f6948a;
    public ImageICP b;
    public int c;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MimoAdInfo f6950a;
        public final /* synthetic */ z7 b;

        public a(MimoAdInfo mimoAdInfo, z7 z7Var) {
            this.f6950a = mimoAdInfo;
            this.b = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AdMarkICP adMarkICP = AdMarkICP.this;
            int i = AdMarkICP.d;
            if (!adMarkICP.a()) {
                z7 z7Var = this.b;
                if (z7Var != null) {
                    z7Var.onClick(AdMarkICP.this, ClickAreaType.TYPE_ADMARK);
                    return;
                }
                return;
            }
            final AdMarkICP adMarkICP2 = AdMarkICP.this;
            MimoAdInfo mimoAdInfo = this.f6950a;
            String str = mimoAdInfo.C;
            String str2 = mimoAdInfo.c;
            final z7 z7Var2 = this.b;
            adMarkICP2.getClass();
            DislikeManagerV2.getInstance().showDislikeWindow(p8.f6839a, new IAdFeedbackListener.Stub() { // from class: com.miui.zeus.mimo.sdk.view.component.AdMarkICP.2

                /* renamed from: com.miui.zeus.mimo.sdk.view.component.AdMarkICP$2$a */
                public class a implements Runnable {

                    /* renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f6949a;

                    public a(int i) {
                        this.f6949a = i;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2 anonymousClass2;
                        z7 z7Var;
                        StringBuilder sb = new StringBuilder();
                        sb.append(s.d(new byte[]{91, 88, 37, 93, 12, 80, Ascii.DC2, 13, 87, 84, 13, 70}, "46c4b9"));
                        sb.append(this.f6949a);
                        s.d(new byte[]{116, 84, 91, 87, 13, 122, 49}, "8592a9");
                        if (this.f6949a == -1 || (z7Var = z7Var2) == null) {
                            return;
                        }
                        z7Var.onClick(AdMarkICP.this, ClickAreaType.TYPE_ADMARK);
                    }
                }

                @Override // com.xiaomi.ad.feedback.IAdFeedbackListener
                public void onFinished(int i2) {
                    o8.d(new a(i2));
                }
            }, str, s.d(new byte[]{84, 89, 15, 92, 110, 80, 14, 8, 95, 95, 89, 7, 93, 85, Ascii.DC4, 86, 95, 71, Ascii.DC2, Ascii.SYN, 70, 81, 80, 15, 87, 87}, "90b313"), str2);
            b.a(this.f6950a, s.d(new byte[]{81, 93, 103, 77, 8, 11, 14, 11, 109, 94, 82, 1, 81, 77, 81, 78, 3}, "0988fb"), s.d(new byte[]{86, 84, 95, 7, 93}, "586d6b"), System.currentTimeMillis(), (String) null, (String) null);
        }
    }

    public AdMarkICP(Context context) {
        this(context, null);
    }

    public int a(String str) {
        if (this.f6948a == null) {
            return 0;
        }
        float f = a() ? 11.3f : 0.0f;
        if (b.g(str)) {
            str = s.d(new byte[]{19, -3, -64, 67, -122, -119, -34, Byte.MIN_VALUE, -93, -70}, "33ccc0");
            if (b.h(this.f6948a.getText().toString())) {
                str = this.f6948a.getText().toString();
            }
        }
        return ((int) (this.f6948a.getPaint().measureText(str) + this.f6948a.getPaddingLeft() + this.f6948a.getPaddingRight())) + w8.a(getContext(), f);
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_ADMARK;
    }

    public void setStyle(int i) {
        setBackgroundResource(a0.v0);
        this.f6948a.setTextColor(-1);
        this.f6948a.setTextSize(1, 9.5f);
        if (i == 1) {
            setPadding(w8.a(getContext(), 2.5f), w8.a(getContext(), 1.0f), w8.a(getContext(), 2.5f), w8.a(getContext(), 1.0f));
        } else {
            this.f6948a.setPadding(w8.a(getContext(), 2.5f), w8.a(getContext(), 1.0f), 0, w8.a(getContext(), 1.0f));
            setPadding(0, 0, w8.a(getContext(), 2.5f), 0);
        }
    }

    public AdMarkICP(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.c = 0;
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.w1);
                this.c = obtainStyledAttributes.getInt(a0.l2, 0);
                obtainStyledAttributes.recycle();
            } catch (Exception unused) {
            }
        }
        TextView textView = new TextView(context);
        this.f6948a = textView;
        textView.setSingleLine();
        this.f6948a.setIncludeFontPadding(false);
        addView(this.f6948a, new LinearLayout.LayoutParams(-2, -2));
        if (this.c == 0) {
            this.b = new ImageICP(context);
            this.b.setLayoutParams(new LinearLayout.LayoutParams(w8.a(getContext(), 8.8f), w8.a(getContext(), 5.5f)));
            this.b.setScaleType(ImageView.ScaleType.FIT_XY);
            this.b.setImageResource(a0.K);
            addView(this.b);
        }
        setStyle(this.c);
        setGravity(16);
    }

    public AdMarkICP(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
    }

    public void a(MimoAdInfo mimoAdInfo, z7 z7Var) {
        this.f6948a.setText(mimoAdInfo.a());
        setOnClickListener(new a(mimoAdInfo, z7Var));
    }

    public final boolean a() {
        return this.c == 0;
    }

    public static boolean a(View view) {
        if (view != null && (view instanceof AdMarkICP)) {
            return ((AdMarkICP) view).a();
        }
        return false;
    }
}
