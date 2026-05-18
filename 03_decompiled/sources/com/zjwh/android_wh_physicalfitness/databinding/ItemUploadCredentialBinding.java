package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemUploadCredentialBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout addPhotoView;

    @NonNull
    public final AppCompatImageView icon;

    @NonNull
    public final ImageView ivCover;

    @NonNull
    public final ImageView ivUploadStatus;

    @NonNull
    public final ProgressBar pbUploadProgress;

    @NonNull
    private final ConstraintLayout rootView;

    /* renamed from: tv, reason: collision with root package name */
    @NonNull
    public final TextView f12596tv;

    @NonNull
    public final TextView tvUploadStatus;

    @NonNull
    public final View vBorder;

    @NonNull
    public final View vDelete;

    @NonNull
    public final View vUploadMask;

    private ItemUploadCredentialBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout addPhotoView, @NonNull AppCompatImageView icon, @NonNull ImageView ivCover, @NonNull ImageView ivUploadStatus, @NonNull ProgressBar pbUploadProgress, @NonNull TextView tv2, @NonNull TextView tvUploadStatus, @NonNull View vBorder, @NonNull View vDelete, @NonNull View vUploadMask) {
        this.rootView = rootView;
        this.addPhotoView = addPhotoView;
        this.icon = icon;
        this.ivCover = ivCover;
        this.ivUploadStatus = ivUploadStatus;
        this.pbUploadProgress = pbUploadProgress;
        this.f12596tv = tv2;
        this.tvUploadStatus = tvUploadStatus;
        this.vBorder = vBorder;
        this.vDelete = vDelete;
        this.vUploadMask = vUploadMask;
    }

    @NonNull
    public static ItemUploadCredentialBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.addPhotoView;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatImageView != null) {
                i = R.id.ivCover;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.ivUploadStatus;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.pbUploadProgress;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                        if (progressBar != null) {
                            i = R.id.f12590tv;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tvUploadStatus;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vBorder))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vDelete))) != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.vUploadMask))) != null) {
                                    return new ItemUploadCredentialBinding((ConstraintLayout) rootView, constraintLayout, appCompatImageView, imageView, imageView2, progressBar, textView, textView2, findChildViewById, findChildViewById2, findChildViewById3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemUploadCredentialBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemUploadCredentialBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_upload_credential, parent, false);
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
