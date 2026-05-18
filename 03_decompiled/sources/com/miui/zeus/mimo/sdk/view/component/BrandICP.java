package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BrandICP extends TextView implements y7 {

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6951a;

        public a(z7 z7Var) {
            this.f6951a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f6951a.onClick(view, BrandICP.this.getClickAreaType());
        }
    }

    public BrandICP(Context context) {
        this(context, null);
    }

    public void a(String str, z7 z7Var) {
        if (b.g(str)) {
            setVisibility(8);
            return;
        }
        setText(str);
        if (z7Var == null) {
            return;
        }
        setOnClickListener(new a(z7Var));
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_BRAND;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0006. Please report as an issue. */
    public void setStyle(int i) {
        float f;
        int i2;
        switch (i) {
            case 1:
                f = 16.3f;
                setTextSize(1, f);
                setTextColor(-16777216);
                break;
            case 2:
                setTextSize(1, 15.3f);
                i2 = -1;
                setTextColor(i2);
                break;
            case 3:
                setTextSize(1, 22.0f);
                i2 = -436207616;
                setTextColor(i2);
                break;
            case 4:
                setTextSize(1, 15.3f);
                i2 = -419433543;
                setTextColor(i2);
                break;
            case 5:
                f = 9.0f;
                setTextSize(1, f);
                setTextColor(-16777216);
                break;
            case 6:
                f = 18.0f;
                setTextSize(1, f);
                setTextColor(-16777216);
                break;
            case 7:
                f = 13.0f;
                setTextSize(1, f);
                setTextColor(-16777216);
                break;
            case 8:
                f = 12.3f;
                setTextSize(1, f);
                setTextColor(-16777216);
                break;
            case 9:
                setTextSize(1, 21.0f);
                i2 = -13421773;
                setTextColor(i2);
                break;
            default:
                setTextSize(1, 15.3f);
                setTextColor(-16777216);
                break;
        }
        setTypeface(null, 1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public BrandICP(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BrandICP(Context context, @Nullable AttributeSet attributeSet, int i) {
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
