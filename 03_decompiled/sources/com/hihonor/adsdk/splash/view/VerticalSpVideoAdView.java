package com.hihonor.adsdk.splash.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.splash.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class VerticalSpVideoAdView extends BaseSplashAdView {
    public VerticalSpVideoAdView(Context context) {
        super(context);
    }

    @Override // com.hihonor.adsdk.splash.view.BaseSplashAdView
    public int getContentView() {
        return R.layout.honor_ads_view_splash_video_ad;
    }

    @Override // com.hihonor.adsdk.splash.view.BaseSplashAdView
    public void m() {
        setVideoView(2);
        setBackgroundColor(-16777216);
    }

    public VerticalSpVideoAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VerticalSpVideoAdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
