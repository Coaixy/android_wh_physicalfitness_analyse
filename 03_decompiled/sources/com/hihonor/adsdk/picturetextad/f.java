package com.hihonor.adsdk.picturetextad;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private static String f4986a = "PictureTextAdViewFactory";

    public static PictureTextAdView a(Context context, @NonNull BaseAd baseAd) {
        PictureTextAdView pictureTextAdView = new PictureTextAdView(context);
        pictureTextAdView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        pictureTextAdView.setAd(baseAd);
        return pictureTextAdView;
    }
}
