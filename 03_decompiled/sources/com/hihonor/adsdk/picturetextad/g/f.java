package com.hihonor.adsdk.picturetextad.g;

import android.view.View;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.picturetextad.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f extends b<com.hihonor.adsdk.picturetextad.h.f> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f4987a = "ThreePictureAdapter";

    public f(@NonNull BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.picturetextad.g.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.hihonor.adsdk.picturetextad.h.f a(@NonNull View view) {
        return new com.hihonor.adsdk.picturetextad.h.f(view);
    }

    @Override // com.hihonor.adsdk.picturetextad.g.b
    public int a() {
        return R.layout.honor_ads_picture_three_002_download;
    }

    @Override // com.hihonor.adsdk.picturetextad.g.b
    public int b() {
        return R.layout.honor_ads_picture_three_002;
    }
}
