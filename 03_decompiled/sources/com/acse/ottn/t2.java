package com.acse.ottn;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t2 extends ScrollView {

    /* renamed from: a, reason: collision with root package name */
    public a f2237a;

    public interface a {
        void a(int i);
    }

    public t2(Context context) {
        super(context);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        a aVar = this.f2237a;
        if (aVar != null) {
            aVar.a(getScrollY());
        }
    }

    public void setOnScrollListener(a aVar) {
        this.f2237a = aVar;
    }

    public t2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public t2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
