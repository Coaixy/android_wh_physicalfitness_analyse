package com.amap.api.navi.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;
import com.google.android.exoplayer2.ExoPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class LoadingView extends RelativeLayout {
    private ImageView imageView;
    private RelativeLayout loadingLayout;
    private RelativeLayout refreshLayout;
    private TextView refreshText;
    private Animation rotation;
    private boolean showing;

    public LoadingView(Context context) {
        super(context);
        this.showing = false;
        init();
    }

    private void init() {
        ib.a(getContext(), R.layout.amap_navi_lbs_loading, this);
        this.imageView = (ImageView) findViewById(R.id.navi_sdk_route_select_loading);
        this.loadingLayout = (RelativeLayout) findViewById(R.id.navi_sdk_route_select_loading_layout);
        this.refreshLayout = (RelativeLayout) findViewById(R.id.navi_sdk_route_select_loading_refresh_layout);
        this.refreshText = (TextView) findViewById(R.id.navi_sdk_route_select_loading_text);
    }

    public void hideLoading() {
        try {
            this.loadingLayout.setVisibility(8);
            this.refreshLayout.setVisibility(8);
            Animation animation = this.rotation;
            if (animation != null) {
                animation.cancel();
            }
            this.showing = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isShowing() {
        return this.showing;
    }

    public void showFailed(String str, View.OnClickListener onClickListener) {
        try {
            this.loadingLayout.setVisibility(8);
            this.refreshLayout.setVisibility(0);
            this.refreshLayout.setOnClickListener(onClickListener);
            this.refreshText.setText(str);
            this.showing = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showLoading() {
        try {
            this.refreshLayout.setVisibility(8);
            this.loadingLayout.setVisibility(0);
            if (this.rotation == null) {
                this.rotation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            }
            this.rotation.setRepeatCount(-1);
            this.rotation.setInterpolator(new LinearInterpolator());
            this.rotation.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            this.rotation.setRepeatCount(-1);
            this.imageView.startAnimation(this.rotation);
            this.showing = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.showing = false;
        init();
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.showing = false;
        init();
    }
}
