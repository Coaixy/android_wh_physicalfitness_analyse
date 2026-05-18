package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeWebView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityVipWebviewBinding implements ViewBinding {

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final LinearLayout nonVideoLayout;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final RelativeLayout videoLayout;

    @NonNull
    public final ProgressBar webProgress;

    @NonNull
    public final BridgeWebView webView;

    private ActivityVipWebviewBinding(@NonNull FrameLayout rootView, @NonNull StatusLayout loadingEmptyLayout, @NonNull LinearLayout nonVideoLayout, @NonNull TitleBar titleBar, @NonNull RelativeLayout videoLayout, @NonNull ProgressBar webProgress, @NonNull BridgeWebView webView) {
        this.rootView = rootView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.nonVideoLayout = nonVideoLayout;
        this.titleBar = titleBar;
        this.videoLayout = videoLayout;
        this.webProgress = webProgress;
        this.webView = webView;
    }

    @NonNull
    public static ActivityVipWebviewBinding bind(@NonNull View rootView) {
        int i = R.id.loading_empty_layout;
        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
        if (statusLayout != null) {
            i = R.id.nonVideoLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.title_bar;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.videoLayout;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.web_progress;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                        if (progressBar != null) {
                            i = R.id.webView;
                            BridgeWebView bridgeWebView = (BridgeWebView) ViewBindings.findChildViewById(rootView, i);
                            if (bridgeWebView != null) {
                                return new ActivityVipWebviewBinding((FrameLayout) rootView, statusLayout, linearLayout, titleBar, relativeLayout, progressBar, bridgeWebView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityVipWebviewBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityVipWebviewBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_vip_webview, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
