package com.kwad.components.ad.splashscreen.presenter;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.ad.splashscreen.SplashPreloadManager;
import com.kwad.components.ad.splashscreen.presenter.playcard.SplashPlayDefaultInfoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.io.File;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends e {
    private ImageView He;
    private ImageView Hf;
    private int Hi;
    private long Hk;
    private View Hl;
    private ViewGroup Hm;
    private SplashPlayDefaultInfoView Hn;
    private AdInfo mAdInfo;
    private boolean Hg = false;
    private boolean Hh = false;
    private int Hj = 1;
    Runnable Ho = new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.h.5
        @Override // java.lang.Runnable
        public final void run() {
            h.this.mC();
        }
    };

    /* renamed from: com.kwad.components.ad.splashscreen.presenter.h$1, reason: invalid class name */
    public class AnonymousClass1 implements ImageLoadingListener {
        public AnonymousClass1() {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final boolean onDecode(String str, InputStream inputStream, DecodedResult decodedResult) {
            return false;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingCancelled(String str, View view) {
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingComplete(String str, View view, final DecodedResult decodedResult) {
            if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN)) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                com.kwad.components.ad.splashscreen.monitor.b.mq();
                h hVar = h.this;
                com.kwad.components.ad.splashscreen.monitor.b.a(hVar.Hc.mAdTemplate, 2, hVar.Hi, h.this.Hj, elapsedRealtime - h.this.Hk, elapsedRealtime - h.this.Hc.mAdTemplate.showTime);
            }
            h.this.mD();
            h.this.Hf.setVisibility(0);
            GlobalThreadPools.NO().submit(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.h.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    final Bitmap stackBlur = BlurUtils.stackBlur(decodedResult.mBitmap, 20, false);
                    h.this.Hf.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.h.1.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            h.this.Hf.setImageDrawable(new BitmapDrawable(h.this.getContext().getResources(), stackBlur));
                        }
                    });
                }
            });
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingFailed(String str, View view, FailReason failReason) {
            h.this.mC();
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingStarted(String str, View view) {
        }
    }

    private void l(String str, int i) {
        if (i == 0) {
            this.He.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.He.setVisibility(0);
            KSImageLoader.loadImage(this.He, str, this.Hc.mAdTemplate, new AnonymousClass1());
        } else {
            this.Hf.setVisibility(0);
            if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GM)) {
                a(this.Hf, this.mAdInfo);
            } else {
                a(this.Hf);
            }
            KSImageLoader.loadImage(this.Hf, str, this.Hc.mAdTemplate, new ImageLoadingListener() { // from class: com.kwad.components.ad.splashscreen.presenter.h.2
                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                    return false;
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingCancelled(String str2, View view) {
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
                    if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                        h hVar = h.this;
                        com.kwad.components.ad.splashscreen.monitor.b.a(hVar.Hc.mAdTemplate, 2, hVar.Hi, h.this.Hj, elapsedRealtime - h.this.Hk, elapsedRealtime - h.this.Hc.mAdTemplate.showTime);
                    }
                    h.this.mD();
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingFailed(String str2, View view, FailReason failReason) {
                    h.this.mC();
                }

                @Override // com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
                public final void onLoadingStarted(String str2, View view) {
                }
            });
        }
    }

    private void mB() {
        if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN)) {
            this.Hk = SystemClock.elapsedRealtime();
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.e(this.Hc.mAdTemplate, 2, this.Hi);
            by.runOnUiThreadDelay(this.Ho, com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GO));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mC() {
        if (this.Hg) {
            return;
        }
        if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN)) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            AdTemplate adTemplate = this.Hc.mAdTemplate;
            com.kwad.components.ad.splashscreen.monitor.b.b(adTemplate, 2, this.Hi, this.Hj, elapsedRealtime - this.Hk, elapsedRealtime - adTemplate.showTime);
        }
        this.Hg = true;
        this.Hl.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.h.6
            @Override // java.lang.Runnable
            public final void run() {
                h.this.Hm.setVisibility(0);
                h.this.Hn.a(h.this.Hc.mAdTemplate, com.kwad.sdk.c.a.a.px2dip(h.this.getContext(), h.this.Hl.getHeight()) / 414.0f);
            }
        });
        this.He.setVisibility(8);
        this.Hf.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mD() {
        if (this.Hh) {
            return;
        }
        this.Hh = true;
        if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN)) {
            by.c(this.Ho);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.Hl = findViewById(R.id.ksad_splash_root_container);
        this.Hf = (ImageView) findViewById(R.id.ksad_splash_background);
        this.He = (ImageView) findViewById(R.id.ksad_splash_foreground);
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        this.Hm = (ViewGroup) findViewById(R.id.ksad_splash_default_image_view_container);
        this.Hn = (SplashPlayDefaultInfoView) findViewById(R.id.ksad_splash_default_image_view);
        this.Hi = com.kwad.components.ad.splashscreen.h.af(this.Hc.mAdTemplate) ? 2 : 1;
        String str = com.kwad.sdk.core.response.b.a.aY(this.mAdInfo).materialUrl;
        this.Hf.setVisibility(0);
        int i = com.kwad.sdk.core.response.b.a.aY(this.mAdInfo).source;
        mB();
        if (getContext() != null) {
            SplashPreloadManager.lU();
            File ac = SplashPreloadManager.ac(this.mAdInfo.adPreloadInfo.preloadId);
            if (ac != null && ac.exists() && ac.length() > 0) {
                this.Hj = 2;
                str = Uri.fromFile(ac).toString();
            }
            l(str, i);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        mD();
    }

    private void a(final ImageView imageView, final AdInfo adInfo) {
        ((FrameLayout) this.Hc.mRootContainer.findViewById(R.id.splash_play_card_view)).setClipChildren(false);
        final AdInfo.CutRuleInfo cy = com.kwad.sdk.core.response.b.a.cy(adInfo);
        imageView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.h.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                int height = imageView.getHeight();
                int width = imageView.getWidth();
                double d = com.kwad.sdk.core.response.b.a.aY(adInfo).width;
                AdInfo.CutRuleInfo cutRuleInfo = cy;
                double d2 = cutRuleInfo.picHeight;
                double d3 = cutRuleInfo.viewTopMargin;
                double d4 = cutRuleInfo.safeAreaHeight;
                if (d2 <= 0.0d || d4 <= 0.0d) {
                    return;
                }
                double d5 = width / d;
                double d6 = d3 / (d2 - d4);
                double d7 = d3 * d5;
                double d8 = (d2 * d5) - height;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                marginLayoutParams.topMargin = (int) (((d8 / 2.0d) - (d7 - (d7 - (d6 * d8)))) * 2.0d);
                imageView.setLayoutParams(marginLayoutParams);
            }
        });
    }

    private void a(final ImageView imageView) {
        ((FrameLayout) this.Hc.mRootContainer.findViewById(R.id.splash_play_card_view)).setClipChildren(false);
        imageView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.h.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                float width = imageView.getWidth() / 1080.0f;
                float f = ((width * 880.0f) * 1152.0f) / 880.0f;
                float f2 = width * 2340.0f;
                float height = imageView.getHeight();
                float f3 = (f2 - height) / 2.0f;
                float f4 = f2 - f;
                float f5 = (0.44107744f * f4) - f3;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                marginLayoutParams.topMargin = (int) (((((f4 * 0.5589225f) - f3) - f5) / 2.0f) - (height * 0.03f));
                imageView.setLayoutParams(marginLayoutParams);
            }
        });
    }
}
