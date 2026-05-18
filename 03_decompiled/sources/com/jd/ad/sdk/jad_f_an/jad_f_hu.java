package com.jd.ad.sdk.jad_f_an;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jd.ad.sdk.fdt.imageloader.OnImageLoadListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_f_hu implements OnImageLoadListener {
    public final /* synthetic */ ImageView jad_f_an;

    public jad_f_hu(com.jd.ad.sdk.feed.jad_f_bo jad_f_boVar, ImageView imageView) {
        this.jad_f_an = imageView;
    }

    @Override // com.jd.ad.sdk.fdt.imageloader.OnImageLoadListener
    public void onLoadFailed(int i, String str, @Nullable Drawable drawable) {
    }

    @Override // com.jd.ad.sdk.fdt.imageloader.OnImageLoadListener
    public void onLoadSuccess(@NonNull Drawable drawable) {
        ImageView imageView = this.jad_f_an;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }
}
