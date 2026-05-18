package com.acse.ottn;

import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class w<T> extends u<T, x> {
    public w(List<T> list) {
        super(list);
    }

    @Override // com.acse.ottn.t1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x a(ViewGroup viewGroup, int i) {
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new x(imageView);
    }
}
