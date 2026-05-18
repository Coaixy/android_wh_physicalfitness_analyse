package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.qrcode.ScanView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityScanKtBinding implements ViewBinding {

    @NonNull
    public final AppCompatImageView ivBack;

    @NonNull
    public final ImageView ivScan;

    @NonNull
    public final PreviewView preview;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ScanView scanView;

    @NonNull
    public final TextView title;

    @NonNull
    public final RelativeLayout titleBar;

    @NonNull
    public final View titleView;

    private ActivityScanKtBinding(@NonNull ConstraintLayout rootView, @NonNull AppCompatImageView ivBack, @NonNull ImageView ivScan, @NonNull PreviewView preview, @NonNull ScanView scanView, @NonNull TextView title, @NonNull RelativeLayout titleBar, @NonNull View titleView) {
        this.rootView = rootView;
        this.ivBack = ivBack;
        this.ivScan = ivScan;
        this.preview = preview;
        this.scanView = scanView;
        this.title = title;
        this.titleBar = titleBar;
        this.titleView = titleView;
    }

    @NonNull
    public static ActivityScanKtBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.iv_back;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatImageView != null) {
            i = R.id.iv_scan;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.preview;
                PreviewView previewView = (PreviewView) ViewBindings.findChildViewById(rootView, i);
                if (previewView != null) {
                    i = R.id.scan_view;
                    ScanView scanView = (ScanView) ViewBindings.findChildViewById(rootView, i);
                    if (scanView != null) {
                        i = R.id.title;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.title_bar;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                            if (relativeLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.title_view))) != null) {
                                return new ActivityScanKtBinding((ConstraintLayout) rootView, appCompatImageView, imageView, previewView, scanView, textView, relativeLayout, findChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityScanKtBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityScanKtBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_scan_kt, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
