package com.kwad.components.ad.splashscreen.presenter.endcard;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.io.InputStream;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.splashscreen.presenter.e implements com.kwad.sdk.core.j.c {
    private ViewGroup Jn;
    private ImageView Jo;
    private SplashEndLandView Jp;

    /* JADX INFO: Access modifiers changed from: private */
    public void ad(String str) {
        SplashEndLandView splashEndLandView = this.Jp;
        if (splashEndLandView == null || str == null) {
            return;
        }
        splashEndLandView.ad(str);
    }

    private void initView() {
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_splash_endcard_view_stub);
        if (viewStub != null) {
            this.Jn = (ViewGroup) viewStub.inflate();
        } else {
            this.Jn = (ViewGroup) findViewById(R.id.ksad_splash_end_card_native_root);
        }
        boolean dt = com.kwad.sdk.core.response.b.a.dt(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate));
        if (dt) {
            this.Jn.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.Jn.getWidth();
                    d.this.Jp.a(d.this.Hc.mAdTemplate, d.this.Hc.mApkDownloadHelper, com.kwad.sdk.c.a.a.px2dip(d.this.getContext(), d.this.Jn.getHeight()) / 414.0f);
                }
            });
        }
        this.Jo = (ImageView) findViewById(R.id.ksad_splash_end_card_native_bg);
        SplashEndLandView splashEndLandView = (SplashEndLandView) findViewById(R.id.ksad_splash_end_card_native_dialog_root);
        this.Jp = splashEndLandView;
        splashEndLandView.t(dt);
        SplashEndLandView splashEndLandView2 = this.Jp;
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        splashEndLandView2.a(hVar.mAdTemplate, hVar.mApkDownloadHelper, 1.0f);
    }

    private void mX() {
        if (com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate))) {
            com.kwad.components.ad.splashscreen.e.a aVar = new com.kwad.components.ad.splashscreen.e.a(getContext(), this.Hc.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.d.1
                {
                    super(r3);
                }

                @Override // com.kwad.components.ad.splashscreen.e.a
                public final void j(int i, String str) {
                    d.this.ad(str);
                }
            };
            com.kwad.components.core.e.d.d dVar = this.Hc.mApkDownloadHelper;
            if (dVar != null) {
                dVar.b(aVar);
            }
        }
    }

    private void mY() {
        this.Jn.setVisibility(0);
        a(this.Jo, com.kwad.sdk.core.response.b.a.aY(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate)).materialUrl, this.Hc.mAdTemplate);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        initView();
        this.Hc.Gp.a(this);
        com.kwad.sdk.core.adlog.c.d(this.Hc.mAdTemplate, (JSONObject) null, new com.kwad.sdk.core.adlog.c.b().dU(87).eb(6));
        mX();
        mY();
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        SplashEndLandView splashEndLandView = this.Jp;
        if (splashEndLandView != null) {
            splashEndLandView.bt();
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        SplashEndLandView splashEndLandView = this.Jp;
        if (splashEndLandView != null) {
            splashEndLandView.bu();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        SplashEndLandView splashEndLandView = this.Jp;
        if (splashEndLandView != null) {
            splashEndLandView.mZ();
        }
        this.Hc.Gp.b(this);
    }

    private static void a(ImageView imageView, String str, AdTemplate adTemplate) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        KSImageLoader.loadImage(imageView, str, adTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(20).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.d.3
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 20, false);
                return true;
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
            }
        });
    }
}
