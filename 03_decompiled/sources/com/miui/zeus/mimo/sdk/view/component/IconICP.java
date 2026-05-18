package com.miui.zeus.mimo.sdk.view.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestListener;
import com.miui.zeus.mimo.sdk.a0;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.k6;
import com.miui.zeus.mimo.sdk.p8;
import com.miui.zeus.mimo.sdk.w8;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class IconICP extends ImageICP {
    public ClickAreaType c;
    public Transformation<Bitmap> d;

    public IconICP(Context context) {
        this(context, null);
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.ImageICP
    public void a(String str, RequestListener<Drawable> requestListener) {
        RequestManager with = Glide.with(p8.f6839a);
        int i = a0.U3;
        Glide.with(p8.f6839a).load(str).error((RequestBuilder<Drawable>) with.load(Integer.valueOf(i)).transform(this.d)).addListener(requestListener).placeholder(getResources().getDrawable(i)).transform(this.d).into(this);
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.ImageICP
    public ClickAreaType getClickAreaType() {
        return this.c;
    }

    @Override // com.miui.zeus.mimo.sdk.view.component.ImageICP
    public void setClickAreaType(ClickAreaType clickAreaType) {
        this.c = clickAreaType;
    }

    public void setStyle(int i) {
        Transformation<Bitmap> roundedCorners;
        switch (i) {
            case 0:
                roundedCorners = new RoundedCorners(w8.a(getContext(), 13.09f));
                this.d = roundedCorners;
                break;
            case 1:
                roundedCorners = new k6(56, 2, Color.parseColor(s.d(new byte[]{19, 84, 84, 15, 14, 0, 88, 92, 11}, "0bb679")));
                this.d = roundedCorners;
                break;
            case 2:
                roundedCorners = new RoundedCorners(w8.a(getContext(), 32.0f));
                this.d = roundedCorners;
                break;
            case 3:
                roundedCorners = new RoundedCorners(1);
                this.d = roundedCorners;
                break;
            case 4:
                this.d = new RoundedCorners(w8.a(getContext(), 6.0f));
            case 5:
                this.d = new RoundedCorners(w8.a(getContext(), 4.7f));
            case 6:
                roundedCorners = new RoundedCorners(w8.a(getContext(), 8.7f));
                this.d = roundedCorners;
                break;
        }
    }

    public IconICP(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconICP(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = ClickAreaType.TYPE_ICON;
        this.d = new RoundedCorners(w8.a(getContext(), 13.09f));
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
