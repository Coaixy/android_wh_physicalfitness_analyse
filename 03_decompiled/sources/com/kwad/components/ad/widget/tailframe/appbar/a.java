package com.kwad.components.ad.widget.tailframe.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.ad.widget.KsAppTagsView;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.d;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a extends LinearLayout {
    protected KsAppTagsView CA;
    protected com.kwad.components.ad.j.a CD;
    private Runnable CE;
    protected View Cs;
    protected Button Ct;
    protected Button Cu;
    protected TextProgressBar FC;
    protected AppScoreView Fm;
    protected View HA;
    protected TextView NQ;
    protected TextView gF;
    protected ValueAnimator lP;
    protected ImageView nw;
    protected TextView nx;

    public a(Context context) {
        this(context, null);
    }

    private void initView() {
        this.HA = m.inflate(getContext(), getLayoutId(), this);
        this.nw = (ImageView) findViewById(R.id.ksad_app_icon);
        this.nx = (TextView) findViewById(R.id.ksad_app_name);
        this.Fm = (AppScoreView) findViewById(R.id.ksad_app_score);
        this.gF = (TextView) findViewById(R.id.ksad_app_download_count);
        this.NQ = (TextView) findViewById(R.id.ksad_app_introduce);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(R.id.ksad_download_bar);
        this.FC = textProgressBar;
        textProgressBar.setTextDimen(com.kwad.sdk.c.a.a.a(getContext(), 16.0f));
        this.FC.setTextColor(-1);
        this.CA = (KsAppTagsView) findViewById(R.id.ksad_reward_apk_info_tags);
        this.Ct = (Button) findViewById(R.id.ksad_reward_apk_info_install_action);
        this.Cu = (Button) findViewById(R.id.ksad_reward_apk_info_install_start);
        this.Cs = findViewById(R.id.ksad_reward_apk_info_install_container);
        this.CD = new com.kwad.components.ad.j.a(this.HA);
    }

    private void on() {
        ValueAnimator valueAnimator = this.lP;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.2f, 1.0f);
            this.lP = ofFloat;
            ofFloat.setDuration(1200L);
            this.lP.setRepeatCount(-1);
            this.lP.setRepeatMode(1);
            this.lP.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.widget.tailframe.appbar.a.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    a.this.FC.setScaleY(floatValue);
                    a.this.FC.setScaleX(floatValue);
                }
            });
            this.lP.start();
        }
    }

    public final void E(@NonNull AdInfo adInfo) {
        int i = adInfo.status;
        if (i == 1 || i == 2 || i == 3) {
            lM();
        } else {
            on();
        }
    }

    public View getBtnInstallContainer() {
        return this.Cs;
    }

    @LayoutRes
    public abstract int getLayoutId();

    public TextProgressBar getTextProgressBar() {
        return this.FC;
    }

    public void j(@NonNull AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        if (e.O(adTemplate)) {
            KSImageLoader.loadAppIcon(this.nw, com.kwad.sdk.core.response.b.a.cT(eM), adTemplate, 12);
        } else {
            KSImageLoader.loadAppIcon(this.nw, com.kwad.sdk.core.response.b.a.ct(eM), adTemplate, 12);
        }
        this.nx.setText(com.kwad.sdk.core.response.b.a.cq(eM));
        if (!e.O(adTemplate)) {
            float aE = com.kwad.sdk.core.response.b.a.aE(eM);
            if (aE >= 3.0f) {
                this.Fm.setScore(aE);
                this.Fm.setVisibility(0);
            } else {
                this.Fm.setVisibility(8);
            }
            String aD = com.kwad.sdk.core.response.b.a.aD(eM);
            if (TextUtils.isEmpty(aD)) {
                this.gF.setVisibility(8);
            } else {
                this.gF.setText(aD);
                this.gF.setVisibility(0);
            }
        }
        this.NQ.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        if (e.O(adTemplate)) {
            this.FC.setVisibility(8);
            this.Cs.setVisibility(0);
            this.Cu.setText("查看详情");
            Button button = this.Ct;
            StringBuilder sb = new StringBuilder();
            sb.append(com.kwad.sdk.core.config.e.JT());
            button.setText(String.format("浏览详情页%s秒，领取奖励", sb.toString()));
            if (!adTemplate.mRewardVerifyCalled) {
                if (this.CE == null) {
                    this.CE = new Runnable() { // from class: com.kwad.components.ad.widget.tailframe.appbar.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.CD.jl();
                        }
                    };
                }
                this.Cs.postDelayed(this.CE, 1600L);
            }
        } else {
            this.FC.setVisibility(0);
            this.Cs.setVisibility(8);
            Runnable runnable = this.CE;
            if (runnable != null) {
                this.Cs.removeCallbacks(runnable);
                this.CE = null;
            }
            E(e.eM(adTemplate));
        }
        if (e.O(adTemplate)) {
            List<String> eD = d.eD(adTemplate);
            if (eD.size() > 0) {
                this.CA.setVisibility(0);
            } else {
                this.CA.setVisibility(8);
            }
            this.CA.setAppTags(eD);
        }
    }

    public final void lM() {
        ValueAnimator valueAnimator = this.lP;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.lP.cancel();
            this.lP.end();
        }
        Runnable runnable = this.CE;
        if (runnable != null) {
            this.Cs.removeCallbacks(runnable);
            this.CE = null;
        }
        this.CD.nV();
    }

    public a(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(m.wrapContextIfNeed(context), attributeSet, i);
        initView();
    }
}
