package com.miui.zeus.mimo.sdk;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.miui.zeus.mimo.sdk.view.component.AdMarkICP;
import com.miui.zeus.mimo.sdk.view.component.BrandICP;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class p6 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f6838a;
    public final /* synthetic */ AdMarkICP b;
    public final /* synthetic */ BrandICP c;

    public p6(LinearLayout linearLayout, AdMarkICP adMarkICP, BrandICP brandICP) {
        this.f6838a = linearLayout;
        this.b = adMarkICP;
        this.c = brandICP;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f6838a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.c.setMaxWidth((this.f6838a.getWidth() - this.b.a((String) null)) - ((LinearLayout.LayoutParams) this.b.getLayoutParams()).getMarginStart());
        this.f6838a.requestLayout();
    }
}
