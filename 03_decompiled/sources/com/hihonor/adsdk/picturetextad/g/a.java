package com.hihonor.adsdk.picturetextad.g;

import android.view.View;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.picturetextad.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a extends b<com.hihonor.adsdk.picturetextad.h.d> {
    public a(@NonNull BaseAd baseAd) {
        super(baseAd);
    }

    @Override // com.hihonor.adsdk.picturetextad.g.b
    public com.hihonor.adsdk.picturetextad.h.d a(@NonNull View view) {
        return new com.hihonor.adsdk.picturetextad.h.a(view);
    }

    @Override // com.hihonor.adsdk.picturetextad.g.b
    public int b() {
        return R.layout.honor_ads_picture_app_001;
    }

    @Override // com.hihonor.adsdk.picturetextad.g.b
    public int a() {
        return R.layout.honor_ads_picture_app_001_download;
    }
}
