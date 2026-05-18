package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.DownloadProgressView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CommonDialogCompressionLoadingBinding implements ViewBinding {

    @NonNull
    public final TextView TvDialog;

    @NonNull
    public final FrameLayout dialogLayout;

    @NonNull
    public final DownloadProgressView downLoading;

    @NonNull
    private final FrameLayout rootView;

    private CommonDialogCompressionLoadingBinding(@NonNull FrameLayout rootView, @NonNull TextView TvDialog, @NonNull FrameLayout dialogLayout, @NonNull DownloadProgressView downLoading) {
        this.rootView = rootView;
        this.TvDialog = TvDialog;
        this.dialogLayout = dialogLayout;
        this.downLoading = downLoading;
    }

    @NonNull
    public static CommonDialogCompressionLoadingBinding bind(@NonNull View rootView) {
        int i = R.id.TvDialog;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            FrameLayout frameLayout = (FrameLayout) rootView;
            int i2 = R.id.downLoading;
            DownloadProgressView downloadProgressView = (DownloadProgressView) ViewBindings.findChildViewById(rootView, i2);
            if (downloadProgressView != null) {
                return new CommonDialogCompressionLoadingBinding(frameLayout, textView, frameLayout, downloadProgressView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static CommonDialogCompressionLoadingBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static CommonDialogCompressionLoadingBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.common_dialog_compression_loading, parent, false);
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
