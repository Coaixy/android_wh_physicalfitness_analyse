package com.hihonor.adsdk.base.widget.web;

import android.content.res.Configuration;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.widget.base.c;
import com.hihonor.adsdk.base.widget.base.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class WebCommonActivity extends c {
    private static final String j = "WebCommonActivity";
    private static final String k = "scene_source";
    private int i;

    public static class a {
        private static final int hnadsc = 0;
        private static final int hnadsd = -1001;
        private static final int hnadse = -1002;
        private static final int hnadsf = -1003;
        private static final int hnadsg = -1004;
        private static final int hnadsh = -1005;
        private static final int hnadsi = -1006;
        private static final int hnadsj = -1007;
        private final int hnadsa;
        private final String hnadsb;

        public a(int i, String str) {
            this.hnadsa = i;
            this.hnadsb = str;
        }
    }

    public static class b extends c.C0478c {
        public b(WebCommonActivity webCommonActivity) {
            super(webCommonActivity);
        }

        @Override // android.webkit.WebViewClient
        public native boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest);
    }

    public static native void hnadsa(BaseAd baseAd, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsd(View view) {
        hnadsf(view.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native a hnadsf(String str);

    private native boolean hnadsz();

    public native void a();

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsa(int i, String str, String str2);

    public void hnadsa(@NonNull Configuration configuration) {
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsb(String str);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsc(String str);

    @Override // com.hihonor.adsdk.base.widget.base.f
    public native void hnadsd(String str);

    @Override // com.hihonor.adsdk.base.widget.base.c, com.hihonor.adsdk.base.widget.base.f
    public native f.b hnadse();

    @Override // com.hihonor.adsdk.base.widget.base.b, com.hihonor.adsdk.base.widget.base.f
    public native void hnadsf();

    public native void hnadsf(int i);

    @Override // com.hihonor.adsdk.base.widget.base.c
    public native void hnadsu();

    @Override // com.hihonor.adsdk.base.widget.base.c
    @CallSuper
    public native void hnadsv();

    public native void hnadsw();

    @DrawableRes
    public int hnadsx() {
        return R.drawable.honor_ads_bg_shadow_top;
    }

    public native View hnadsy();

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final native void onConfigurationChanged(@NonNull Configuration configuration);

    @Override // com.hihonor.adsdk.base.widget.base.f, android.app.Activity
    public native void onPause();

    @Override // com.hihonor.adsdk.base.widget.base.f, android.app.Activity
    public native void onResume();
}
