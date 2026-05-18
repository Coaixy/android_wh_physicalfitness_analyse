package com.kwad.components.ad.reward.presenter;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.as;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends b {
    private ImageView vX;
    private AdInfo vY;

    public c(AdInfo adInfo) {
        this.vY = adInfo;
    }

    private static void a(ImageView imageView, String str, AdTemplate adTemplate) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        KSImageLoader.loadImage(imageView, str, adTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(50).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.reward.presenter.c.1
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 50, false);
                return true;
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
            }
        });
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdTemplate adTemplate = this.tM.mAdTemplate;
        if (iI() || adTemplate.adInfoList.size() <= 0) {
            return;
        }
        String aa = com.kwad.sdk.core.response.b.a.aa(adTemplate.adInfoList.get(0));
        this.vX.setVisibility(iK());
        try {
            a(this.vX, aa, adTemplate);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTrace(th);
        }
    }

    public int iJ() {
        return R.id.ksad_blur_video_cover;
    }

    public int iK() {
        getContext();
        if (com.kwad.components.ad.reward.g.O(this.tM.mAdTemplate) && !as.VD()) {
            return 0;
        }
        if (com.kwad.components.ad.reward.g.N(this.tM.mAdTemplate) && !as.VD()) {
            return 0;
        }
        if ((!com.kwad.sdk.core.response.b.e.eY(this.tM.mAdTemplate) || as.VD()) && !com.kwad.components.ad.reward.g.g(this.vY)) {
            return (com.kwad.sdk.core.response.b.a.cO(this.vY) && com.kwad.components.ad.reward.a.b.hT() && !as.VD()) ? 0 : 8;
        }
        return 0;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.vX = (ImageView) findViewById(iJ());
    }
}
