package com.miui.zeus.mimo.sdk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.miui.zeus.mimo.sdk.a0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DeepLinkTipsView extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public TextView f6923a;
    public TextView b;

    public DeepLinkTipsView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f6923a = (TextView) findViewById(a0.R4);
        this.b = (TextView) findViewById(a0.v4);
    }

    public void setClickCancelBtn(View.OnClickListener onClickListener) {
        this.f6923a.setOnClickListener(onClickListener);
    }

    public void setClickOkBtn(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    public DeepLinkTipsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeepLinkTipsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
