package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SummaryICP extends TextView implements y7 {

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6970a;

        public a(z7 z7Var) {
            this.f6970a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f6970a.onClick(view, SummaryICP.this.getClickAreaType());
        }
    }

    public SummaryICP(Context context) {
        this(context, null);
    }

    public void a(CharSequence charSequence, z7 z7Var) {
        setText(charSequence);
        if (z7Var == null) {
            return;
        }
        setOnClickListener(new a(z7Var));
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_SUMMARY;
    }

    public void setStyle(int i) {
        float f;
        float f2;
        int i2 = Integer.MIN_VALUE;
        switch (i) {
            case 1:
                setMaxLines(3);
                setTextSize(1, 14.5f);
                i2 = -436207616;
                setTextColor(i2);
                break;
            case 2:
                setMaxLines(1);
                setTextSize(1, 11.6f);
                setTextColor(i2);
                break;
            case 3:
                setMaxLines(2);
                setTextSize(1, 11.6f);
                setTextColor(Integer.MIN_VALUE);
                setLineSpacing(1.7f, 1.0f);
                break;
            case 4:
                setMaxLines(1);
                setTextSize(1, 11.6f);
                i2 = -2130706433;
                setTextColor(i2);
                break;
            case 5:
            default:
                setMaxLines(2);
                setTextSize(1, 12.3f);
                i2 = -436207616;
                setTextColor(i2);
                break;
            case 6:
                setMaxLines(2);
                setTextSize(1, 14.5f);
                i2 = -13421773;
                setTextColor(i2);
                break;
            case 7:
                setMaxLines(3);
                setTextSize(1, 14.0f);
                i2 = -13421773;
                setTextColor(i2);
                break;
            case 8:
                setMaxLines(3);
                f = 20.0f;
                setTextSize(1, f);
                i2 = -13421773;
                setTextColor(i2);
                break;
            case 9:
                setMaxLines(1);
                setTextSize(1, 15.0f);
                i2 = -13421773;
                setTextColor(i2);
                break;
            case 10:
                setMaxLines(1);
                f = 18.0f;
                setTextSize(1, f);
                i2 = -13421773;
                setTextColor(i2);
                break;
            case 11:
                setMaxLines(2);
                setTextSize(1, 15.0f);
                i2 = -6856192;
                setTextColor(i2);
                break;
            case 12:
                setMaxLines(1);
                setTextSize(1, 11.6f);
                i2 = -1;
                setTextColor(i2);
                break;
            case 13:
                setMaxLines(1);
                setTextSize(1, 11.6f);
                i2 = -855641159;
                setTextColor(i2);
                break;
            case 14:
                setMaxLines(2);
                setTextSize(1, 14.5f);
                i2 = -1;
                setTextColor(i2);
                break;
            case 15:
                setMaxLines(1);
                f2 = 21.0f;
                setTextSize(1, f2);
                i2 = -1;
                setTextColor(i2);
                break;
            case 16:
                setMaxLines(2);
                setTextSize(1, 14.5f);
                i2 = -436207616;
                setTextColor(i2);
                break;
            case 17:
                setMaxLines(2);
                f2 = 12.5f;
                setTextSize(1, f2);
                i2 = -1;
                setTextColor(i2);
                break;
            case 18:
                setMaxLines(1);
                setTextSize(1, 14.0f);
                i2 = -1;
                setTextColor(i2);
                break;
            case 19:
                setMaxLines(1);
                setTextSize(1, 11.6f);
                i2 = -1711276033;
                setTextColor(i2);
                break;
            case 20:
                setMaxLines(1);
                setTextSize(1, 11.0f);
                setTextColor(i2);
                break;
        }
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public SummaryICP(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SummaryICP(Context context, @Nullable AttributeSet attributeSet, int i) {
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
