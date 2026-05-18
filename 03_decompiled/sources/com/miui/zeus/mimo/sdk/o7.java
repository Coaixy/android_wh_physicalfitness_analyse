package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.miui.zeus.mimo.sdk.view.component.ImageICP;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class o7 extends n7 {
    public ImageICP d;
    public ImageICP e;
    public ImageICP f;
    public ImageICP g;

    public o7(@NonNull Context context) {
        super(context, 1);
    }

    @Override // com.miui.zeus.mimo.sdk.n7
    public void a(float f) {
        float f2 = 100.0f * f;
        this.d.setTranslationY(f2);
        this.e.setTranslationY(f2);
        float f3 = 20.0f * f;
        this.e.setTranslationX(f3);
        this.f.setTranslationY(f3);
        this.g.setTranslationY(f * 40.0f);
    }

    @Override // com.miui.zeus.mimo.sdk.n7
    public void a(List<ImageICP> list) {
        this.d = new ImageICP(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(w8.a(getContext(), 56.0f), w8.a(getContext(), 56.0f));
        layoutParams.topMargin = w8.a(getContext(), 1.0f);
        layoutParams.leftMargin = w8.a(getContext(), 6.0f);
        addView(this.d, layoutParams);
        View imageICP = new ImageICP(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, 5);
        layoutParams2.addRule(15);
        imageICP.setId(a0.C4);
        addView(imageICP, layoutParams2);
        this.e = new ImageICP(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(w8.a(getContext(), 72.0f), w8.a(getContext(), 72.0f));
        layoutParams3.leftMargin = w8.a(getContext(), 3.0f);
        layoutParams3.topMargin = w8.a(getContext(), 12.5f);
        layoutParams3.addRule(3, imageICP.getId());
        addView(this.e, layoutParams3);
        this.f = new ImageICP(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(w8.a(getContext(), 72.0f), w8.a(getContext(), 72.0f));
        layoutParams4.rightMargin = w8.a(getContext(), 13.0f);
        layoutParams4.bottomMargin = w8.a(getContext(), 5.0f);
        layoutParams4.addRule(12);
        layoutParams4.addRule(11);
        addView(this.f, layoutParams4);
        this.g = new ImageICP(getContext());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(w8.a(getContext(), 56.0f), w8.a(getContext(), 56.0f));
        layoutParams5.topMargin = w8.a(getContext(), 12.0f);
        layoutParams5.rightMargin = w8.a(getContext(), 13.0f);
        layoutParams5.addRule(11);
        addView(this.g, layoutParams5);
        list.add(this.d);
        list.add(this.e);
        list.add(this.f);
        list.add(this.g);
    }
}
