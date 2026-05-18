package com.kwad.components.core.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.cc;
import java.util.concurrent.atomic.AtomicBoolean;

@SuppressLint({"ViewConstructor"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends a implements cc.a {
    private View bU;
    private final cc bV;
    private final AtomicBoolean bW;
    private boolean bX;
    private boolean bY;
    private final KsAdVideoPlayConfig bZ;

    public e(Context context, AdTemplate adTemplate, @NonNull com.kwad.sdk.core.video.videoview.c cVar, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(context, adTemplate, cVar);
        this.bV = new cc(this);
        this.bW = new AtomicBoolean(true);
        this.bY = true;
        this.bU = this;
        this.bZ = ksAdVideoPlayConfig;
    }

    private void ac() {
        if (this.bW.getAndSet(false)) {
            com.kwad.sdk.core.d.c.i("FeedVideoPlayerController", "onViewAttached");
            this.bV.sendEmptyMessage(1);
        }
    }

    private boolean ae() {
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.bZ;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return aq.isNetworkConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return aq.isWifiConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                return kSAdVideoPlayConfigImpl.isDataFlowAutoStart() ? aq.isNetworkConnected(this.mContext) : aq.isWifiConnected(this.mContext);
            }
        }
        if (com.kwad.sdk.core.response.b.a.ch(this.mAdInfo)) {
            return aq.isNetworkConnected(this.mContext);
        }
        if (com.kwad.sdk.core.response.b.a.ci(this.mAdInfo)) {
            return aq.isWifiConnected(this.mContext);
        }
        return false;
    }

    private boolean xD() {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.type != 21) {
            return false;
        }
        int i = adTemplate.defaultType;
        return i == 1 || i == 2;
    }

    @Override // com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        if (!this.aly && message.what == 1) {
            if (!cb.r(this.bU, 30)) {
                xi();
            } else if (!this.bX) {
                startPlay();
            }
            this.bV.sendEmptyMessageDelayed(1, 500L);
        }
    }

    public final void ad() {
        if (this.bW.getAndSet(true)) {
            return;
        }
        com.kwad.sdk.core.d.c.i("FeedVideoPlayerController", "onViewDetached");
        this.bV.removeCallbacksAndMessages(null);
        if (this.bY) {
            release();
        } else {
            this.aYK.pause();
        }
    }

    @Override // com.kwad.components.core.video.a
    public final void fD() {
        try {
            View inflate = com.kwad.sdk.wrapper.m.inflate(this.mContext, R.layout.ksad_feed_video_palyer_controller, null);
            this.alO = inflate;
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.ksad_video_complete_app_container);
            this.Ed = (ImageView) this.alO.findViewById(R.id.ksad_video_complete_app_icon);
            this.Ee = (TextView) this.alO.findViewById(R.id.ksad_app_name);
            this.alK = (TextView) this.alO.findViewById(R.id.ksad_app_download);
            KSImageLoader.loadAppIcon(this.Ed, com.kwad.sdk.core.response.b.e.eR(this.mAdTemplate), this.mAdTemplate, 12);
            this.Ee.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
            this.alK.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
            this.alJ = linearLayout;
            this.Ed.setOnClickListener(this);
            this.Ee.setOnClickListener(this);
            this.alK.setOnClickListener(this);
            com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate);
            this.mApkDownloadHelper = dVar;
            dVar.b(this.alP);
            if (xD()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.Ed.getLayoutParams();
                layoutParams.width = com.kwad.sdk.c.a.a.a(this.mContext, 67.0f);
                layoutParams.height = com.kwad.sdk.c.a.a.a(this.mContext, 67.0f);
                this.Ed.setLayoutParams(layoutParams);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.Ee.getLayoutParams();
                layoutParams2.topMargin = com.kwad.sdk.c.a.a.a(this.mContext, 10.0f);
                this.Ee.setLayoutParams(layoutParams2);
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.alK.getLayoutParams();
                layoutParams3.topMargin = com.kwad.sdk.c.a.a.a(this.mContext, 26.0f);
                layoutParams3.height = com.kwad.sdk.c.a.a.a(this.mContext, 32.0f);
                layoutParams3.width = com.kwad.sdk.c.a.a.a(this.mContext, 72.0f);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#FE3666"));
                gradientDrawable.setCornerRadius(com.kwad.sdk.c.a.a.a(this.mContext, 8.0f));
                gradientDrawable.setShape(0);
                this.alK.setTextSize(2, 12.0f);
                this.alK.setLayoutParams(layoutParams3);
                this.alK.setBackground(gradientDrawable);
            }
            this.alJ.setOnClickListener(this);
            this.alJ.setVisibility(0);
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.kwad.sdk.core.d.c.i("FeedVideoPlayerController", "onAttachedToWindow");
        ac();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.kwad.sdk.core.d.c.i("FeedVideoPlayerController", "onDetachedFromWindow");
        ad();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.kwad.sdk.core.d.c.i("FeedVideoPlayerController", "onFinishTemporaryDetach");
        ac();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.kwad.sdk.core.d.c.i("FeedVideoPlayerController", "onStartTemporaryDetach");
        ad();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public final void setAutoRelease(boolean z) {
        this.bY = z;
    }

    @Override // com.kwad.components.core.video.a
    public final void startPlay() {
        if (!this.aYK.isIdle()) {
            if (this.aYK.isPaused() || this.aYK.OE()) {
                xh();
                this.aYK.restart();
                return;
            }
            return;
        }
        com.kwad.components.core.video.a.a aVar = this.alN;
        if (aVar != null) {
            aVar.onStart();
        }
        if (!aq.isNetworkConnected(this.mContext)) {
            xd();
            return;
        }
        xe();
        if (this.aly) {
            xh();
            this.aYK.start();
        } else if (ae()) {
            xh();
            this.aYK.start();
        } else if (!this.alw) {
            xf();
        } else {
            xh();
            this.aYK.start();
        }
    }

    public final void xC() {
        this.bV.removeCallbacksAndMessages(null);
        if (this.bY) {
            release();
        } else {
            this.aYK.pause();
        }
    }

    public final void xE() {
        this.aYK.pause();
        this.bX = true;
    }

    public final void xF() {
        startPlay();
        this.bX = false;
    }

    public final void xG() {
        this.bX = false;
    }
}
