package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CloseICP extends ImageView {

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6952a;

        public a(CloseICP closeICP, z7 z7Var) {
            this.f6952a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6952a;
            if (z7Var != null) {
                z7Var.onClick(view, ClickAreaType.TYPE_CLOSE);
            }
        }
    }

    public CloseICP(Context context) {
        this(context, null);
    }

    public void setClickAreaListener(z7 z7Var) {
        setOnClickListener(new a(this, z7Var));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void setStyle(int i) {
        Context context;
        int i2;
        float f = 7.3f;
        int i3 = 0;
        switch (i) {
            case 1:
                context = getContext();
                f = 14.6f;
                i3 = w8.a(context, f);
                i2 = a0.e2;
                break;
            case 2:
                context = getContext();
                i3 = w8.a(context, f);
                i2 = a0.e2;
                break;
            case 3:
            case 8:
                i2 = a0.N1;
                break;
            case 4:
                context = getContext();
                f = 21.8f;
                i3 = w8.a(context, f);
                i2 = a0.e2;
                break;
            case 5:
                i2 = a0.e2;
                break;
            case 6:
                context = getContext();
                f = 13.8f;
                i3 = w8.a(context, f);
                i2 = a0.e2;
                break;
            case 7:
                context = getContext();
                f = 21.1f;
                i3 = w8.a(context, f);
                i2 = a0.e2;
                break;
            case 9:
                i2 = a0.q1;
                break;
            case 10:
                i2 = a0.S0;
                break;
            case 11:
                i2 = a0.F3;
                i3 = w8.a(getContext(), 7.3f);
                break;
            default:
                i3 = w8.a(getContext(), 3.64f);
                i2 = a0.N1;
                break;
        }
        setScaleType(ImageView.ScaleType.FIT_XY);
        setPadding(i3, i3, i3, i3);
        setImageResource(i2);
    }

    public CloseICP(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloseICP(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2 = 0;
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.w1);
                i2 = obtainStyledAttributes.getInt(a0.l2, 0);
                obtainStyledAttributes.recycle();
            } catch (Exception unused) {
            }
        }
        setStyle(i2);
    }
}
