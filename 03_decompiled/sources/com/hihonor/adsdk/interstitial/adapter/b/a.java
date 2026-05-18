package com.hihonor.adsdk.interstitial.adapter.b;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.bean.TrackUrl;
import com.hihonor.adsdk.base.net.glide.GlideLoadBuild;
import com.hihonor.adsdk.common.f.j;
import com.hihonor.adsdk.interstitial.R;
import com.hihonor.adsdk.interstitial.adapter.b.a;
import java.util.List;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class a extends com.hihonor.adsdk.interstitial.adapter.a {
    private static final String i = "InterstitialImageBaseAdapter";
    protected ImageView h;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(View view) {
        com.hihonor.adsdk.common.b.b.hnadsc(i, "initCloseViewTwo closeFlagClose onClick", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        com.hihonor.adsdk.common.b.b.hnadsc(i, "displayPictureTextView adCloseLayout setOnClickListener", new Object[0]);
        b();
    }

    private int i() {
        if (!Objects.isNull(this.b)) {
            return j.hnadsa((Context) this.b, 12.0f);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(i, "getCornerRadius mContext is null", new Object[0]);
        return 0;
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.a
    public void a(BaseAd baseAd, Activity activity) {
        super.a(baseAd, activity);
        m();
    }

    @Override // com.hihonor.adsdk.interstitial.adapter.a
    public void f() {
        super.f();
        n();
    }

    public abstract Boolean[] j();

    public void k() {
        if (Objects.isNull(this.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "initCloseViewOne mContext is null", new Object[0]);
            return;
        }
        if (Objects.isNull(this.f4967a)) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "initCloseViewOne mBaseAd is null", new Object[0]);
            return;
        }
        ImageView imageView = (ImageView) this.b.findViewById(R.id.ad_close);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: fc1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        this.b.findViewById(R.id.ad_close_view).setVisibility(this.f4967a.getCloseFlag() == 0 ? 4 : 0);
        ((LinearLayout) this.b.findViewById(R.id.ad_view_interstitial_close)).setBackgroundResource(R.drawable.shape_honor_ads_close_bg);
        imageView.setVisibility(0);
    }

    public void l() {
        if (Objects.isNull(this.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "initCloseViewOne mContext is null", new Object[0]);
            return;
        }
        if (Objects.isNull(this.f4967a)) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "initCloseViewOne mBaseAd is null", new Object[0]);
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.b.findViewById(R.id.ad_flag_close_view);
        ImageView imageView = (ImageView) this.b.findViewById(R.id.ad_close);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: ua1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.b(view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: xb1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.c(view);
            }
        });
    }

    public void m() {
        if (Objects.isNull(this.b)) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "initView mContext is null", new Object[0]);
        } else if (Objects.isNull(this.f4967a)) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "initView mBaseAd is null", new Object[0]);
        } else {
            this.h = (ImageView) this.b.findViewById(R.id.ad_img_container);
            n();
        }
    }

    public void n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        com.hihonor.adsdk.common.b.b.hnadsc(i, "displayPictureTextView adCloseImage setOnClickListener", new Object[0]);
        b();
    }

    public void a(Context context, List<String> list, int i2, ImageView imageView, @NonNull TrackUrl trackUrl) {
        com.hihonor.adsdk.common.b.b.hnadsc(i, "Call load image.", new Object[0]);
        if (this.f4967a != null && imageView != null) {
            com.hihonor.adsdk.common.b.b.hnadsc(i, "###### Call load adImageView height  " + imageView.getLayoutParams().height, new Object[0]);
            GlideLoadBuild.Builder imageView2 = new GlideLoadBuild.Builder().setContext(context).setNeedReport(true).setUrl((list == null || list.size() <= i2) ? null : list.get(i2)).setBaseEventBean(com.hihonor.adsdk.base.g.j.g.b.hnadsa(this.f4967a)).setAdUnitId(this.f4967a.getAdUnitId()).setPartCornerRadiuss(j()).setCornerRadius(i()).setDefaultDrawableColorId(R.color.honor_ads_magic_card_bg).setImageView(imageView);
            imageView2.setCommonTrackUrls(trackUrl.getCommons());
            imageView2.build().loadImage();
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadse(i, "baseAd or adImageView is null!", new Object[0]);
    }
}
