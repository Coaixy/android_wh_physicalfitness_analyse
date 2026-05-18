package com.opos.mobad.template.cmn;

import android.content.Context;
import android.widget.ScrollView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o extends ScrollView {

    /* renamed from: a, reason: collision with root package name */
    private a f8851a;

    public interface a {
        void a(int i, int i2, int i3, int i4);
    }

    public o(Context context) {
        super(context);
    }

    public void a(a aVar) {
        this.f8851a = aVar;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.f8851a;
        if (aVar != null) {
            aVar.a(i, i2, i3, i4);
        }
    }
}
