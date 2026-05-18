package com.hihonor.adsdk.base.widget.base;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.widget.base.c;
import com.hihonor.adsdk.base.widget.base.f;
import com.hihonor.adsdk.common.f.u;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class c extends com.hihonor.adsdk.base.widget.base.b {
    private static final String h = "BaseAdWebActivity";

    /* renamed from: a, reason: collision with root package name */
    protected ImageView f4951a;
    protected ImageView b;
    protected ProgressBar c;
    protected ScrollView d;
    protected FrameLayout e;
    protected FrameLayout f;
    protected FrameLayout g;

    public class a extends AnimatorListenerAdapter {
        final /* synthetic */ ObjectAnimator hnadsa;

        public a(ObjectAnimator objectAnimator) {
            this.hnadsa = objectAnimator;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            this.hnadsa.cancel();
        }
    }

    public class b extends AnimatorListenerAdapter {
        final /* synthetic */ ValueAnimator hnadsa;
        final /* synthetic */ int hnadsb;

        public b(ValueAnimator valueAnimator, int i) {
            this.hnadsa = valueAnimator;
            this.hnadsb = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            this.hnadsa.cancel();
            c.this.hnadsd(this.hnadsb);
        }
    }

    /* renamed from: com.hihonor.adsdk.base.widget.base.c$c, reason: collision with other inner class name */
    public static class C0478c extends f.b {
        public C0478c(c cVar) {
            super(cVar);
        }

        @Override // com.hihonor.adsdk.base.widget.base.f.b, android.webkit.WebViewClient
        @CallSuper
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            c cVar = (c) hnadsa(this.hnadsa);
            if (cVar != null) {
                cVar.c.setVisibility(8);
                cVar.c.setProgress(0);
            }
        }

        @Override // com.hihonor.adsdk.base.widget.base.f.b, android.webkit.WebViewClient
        @CallSuper
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            c cVar = (c) hnadsa(this.hnadsa);
            if (cVar != null) {
                cVar.c.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsb(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", 360.0f, 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new a(ofFloat));
        ofFloat.start();
        hnadse(this.hnadsf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsc(View view) {
        hnadse(this.hnadsf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hnadsd(int i) {
        this.e.setVisibility(0);
        ImageView imageView = (ImageView) findViewById(R.id.ad_ad_common_retry_image_wlan);
        TextView textView = (TextView) findViewById(R.id.ad_ad_common_retry_text);
        if (i == 31005) {
            this.e.setClickable(false);
            imageView.setVisibility(8);
            textView.setText(getText(R.string.ads_web_unable_open));
        } else {
            this.e.setClickable(true);
            imageView.setVisibility(0);
            textView.setText(getText(R.string.ads_web_unable_get_info));
        }
        this.c.setVisibility(8);
        this.b.setVisibility(8);
    }

    public void hnadse(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ((u.hnadsd() - u.hnadsa(56.0f)) - i) + u.hnadsa(22.0f));
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setLayoutParams(layoutParams);
        }
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 != null) {
            frameLayout2.setLayoutParams(layoutParams);
        }
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public String hnadsg() {
        T t = this.hnadsg;
        return t != 0 ? ((BaseAd) t).getLandingPageUrl() : "";
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public int hnadsh() {
        return R.layout.activity_honor_ads_web_common;
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public FrameLayout hnadsi() {
        return this.f;
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public void hnadsp() {
        com.hihonor.adsdk.common.b.b.hnadsc(h, "initWidget", new Object[0]);
        ImageView imageView = (ImageView) findViewById(R.id.ad_common_web_close);
        this.f4951a = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: bj1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.hnadsa(view);
            }
        });
        ImageView imageView2 = (ImageView) findViewById(R.id.ad_common_refresh);
        this.b = imageView2;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: ej1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.hnadsb(view);
            }
        });
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.ad_common_web_progress_bar);
        this.c = progressBar;
        progressBar.setProgress(10);
        hnadsu();
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: ij1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.this.hnadsc(view);
                }
            });
        }
        this.g = (FrameLayout) findViewById(R.id.ad_common_web_bottom_layout);
        hnadsv();
    }

    public abstract void hnadsu();

    public abstract void hnadsv();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(View view) {
        finish();
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public void hnadsc(int i) {
        super.hnadsc(i);
        this.c.setProgress(i);
        if (i == 100) {
            this.c.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(ValueAnimator valueAnimator) {
        this.c.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public void hnadsb(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("setLoadLayoutVisibility isVisibility = ");
        sb.append(i != 0);
        com.hihonor.adsdk.common.b.b.hnadsc(h, sb.toString(), new Object[0]);
        this.e.setVisibility(8);
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        if (i != 0) {
            ValueAnimator ofInt = ValueAnimator.ofInt(0, 95);
            ofInt.setDuration(400L);
            ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
            ofInt.addListener(new b(ofInt, i));
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wi1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c.this.hnadsa(valueAnimator);
                }
            });
            ofInt.start();
        }
    }

    @Override // com.hihonor.adsdk.base.widget.base.f
    public f.b hnadse() {
        return new C0478c(this);
    }
}
