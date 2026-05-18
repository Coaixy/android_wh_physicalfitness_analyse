package com.kwad.components.ad.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DownloadProgressView extends FrameLayout {
    protected TextView Ns;

    @ColorInt
    private int Nt;

    @ColorInt
    private int Nu;

    @ColorInt
    private int Nv;
    private int Nw;
    protected Drawable Nx;
    protected Drawable Ny;
    private String Nz;
    private final KsAppDownloadListener ed;
    protected TextProgressBar fY;
    protected AdInfo mAdInfo;
    protected AdTemplate mAdTemplate;

    public DownloadProgressView(@NonNull Context context) {
        this(context, null);
    }

    @SuppressLint({"CustomViewStyleable"})
    private void initAttrs(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_DownloadProgressView);
        this.Nt = obtainStyledAttributes.getColor(R.styleable.ksad_DownloadProgressView_ksad_downloadTextColor, -117146);
        this.Nu = obtainStyledAttributes.getColor(R.styleable.ksad_DownloadProgressView_ksad_downloadLeftTextColor, -1);
        this.Nv = obtainStyledAttributes.getColor(R.styleable.ksad_DownloadProgressView_ksad_downloadRightTextColor, -117146);
        this.Nw = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ksad_DownloadProgressView_ksad_downloadTextSize, com.kwad.sdk.c.a.a.a(getContext(), 11.0f));
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.ksad_DownloadProgressView_ksad_progressDrawable);
        this.Nx = drawable;
        if (drawable == null) {
            of();
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R.styleable.ksad_DownloadProgressView_ksad_backgroundDrawable);
        this.Ny = drawable2;
        if (drawable2 == null) {
            og();
        }
        String string = obtainStyledAttributes.getString(R.styleable.ksad_DownloadProgressView_ksad_downloadingFormat);
        this.Nz = string;
        if (string == null) {
            this.Nz = "下载中  %s%%";
        }
        obtainStyledAttributes.recycle();
    }

    private void initView() {
        oe();
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(R.id.ksad_progress_bar);
        this.fY = textProgressBar;
        textProgressBar.setTextDimen(this.Nw);
        this.fY.setTextColor(this.Nu, this.Nv);
        this.fY.setProgressDrawable(this.Nx);
        TextView textView = (TextView) findViewById(R.id.ksad_normal_text);
        this.Ns = textView;
        textView.setTextColor(this.Nt);
        this.Ns.setTextSize(0, this.Nw);
        this.Ns.setVisibility(0);
        this.Ns.setBackground(this.Ny);
        findViewById(R.id.ksad_foreground_cover).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.widget.DownloadProgressView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadProgressView.this.performClick();
            }
        });
    }

    public final void aw(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        AdInfo eM = e.eM(adTemplate);
        this.mAdInfo = eM;
        this.Ns.setText(com.kwad.sdk.core.response.b.a.aI(eM));
        this.fY.setVisibility(8);
        this.Ns.setVisibility(0);
    }

    public KsAppDownloadListener getAppDownloadListener() {
        return this.ed;
    }

    public void oe() {
        m.inflate(getContext(), R.layout.ksad_download_progress_layout, this);
    }

    public void of() {
        this.Nx = getResources().getDrawable(R.drawable.ksad_feed_download_progress);
    }

    public void og() {
        this.Ny = getResources().getDrawable(R.drawable.ksad_feed_app_download_before_bg);
    }

    public DownloadProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DownloadProgressView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(m.wrapContextIfNeed(context), attributeSet, i);
        this.ed = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.ad.widget.DownloadProgressView.2
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.Ns.setText(com.kwad.sdk.core.response.b.a.aI(downloadProgressView.mAdInfo));
                DownloadProgressView.this.Ns.setVisibility(0);
                DownloadProgressView.this.fY.setVisibility(8);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                DownloadProgressView.this.Ns.setVisibility(8);
                DownloadProgressView.this.fY.setVisibility(0);
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.fY.e(com.kwad.sdk.core.response.b.a.cF(downloadProgressView.mAdTemplate), DownloadProgressView.this.fY.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.Ns.setText(com.kwad.sdk.core.response.b.a.aI(downloadProgressView.mAdInfo));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                DownloadProgressView.this.Ns.setVisibility(8);
                DownloadProgressView.this.fY.setVisibility(0);
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.fY.e(com.kwad.sdk.core.response.b.a.af(downloadProgressView.mAdInfo), DownloadProgressView.this.fY.getMax());
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i2) {
                DownloadProgressView.this.Ns.setVisibility(8);
                DownloadProgressView.this.fY.setVisibility(0);
                DownloadProgressView.this.fY.e(com.kwad.sdk.core.response.b.a.Nq(), i2);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i2) {
                DownloadProgressView.this.Ns.setVisibility(8);
                DownloadProgressView.this.fY.setVisibility(0);
                DownloadProgressView downloadProgressView = DownloadProgressView.this;
                downloadProgressView.fY.e(com.kwad.sdk.core.response.b.a.x(i2, downloadProgressView.Nz), i2);
            }
        };
        initAttrs(context, attributeSet);
        initView();
    }
}
