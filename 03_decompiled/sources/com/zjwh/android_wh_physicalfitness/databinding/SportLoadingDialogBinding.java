package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportLoadingDialogBinding implements ViewBinding {

    @NonNull
    public final ViewStub errorUploadView;

    @NonNull
    public final ViewStub errorView;

    @NonNull
    public final ViewStub loadingView;

    @NonNull
    private final FrameLayout rootView;

    private SportLoadingDialogBinding(@NonNull FrameLayout rootView, @NonNull ViewStub errorUploadView, @NonNull ViewStub errorView, @NonNull ViewStub loadingView) {
        this.rootView = rootView;
        this.errorUploadView = errorUploadView;
        this.errorView = errorView;
        this.loadingView = loadingView;
    }

    @NonNull
    public static SportLoadingDialogBinding bind(@NonNull View rootView) {
        int i = R.id.errorUploadView;
        ViewStub viewStub = (ViewStub) ViewBindings.findChildViewById(rootView, i);
        if (viewStub != null) {
            i = R.id.errorView;
            ViewStub viewStub2 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
            if (viewStub2 != null) {
                i = R.id.loadingView;
                ViewStub viewStub3 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
                if (viewStub3 != null) {
                    return new SportLoadingDialogBinding((FrameLayout) rootView, viewStub, viewStub2, viewStub3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static SportLoadingDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static SportLoadingDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.sport_loading_dialog, parent, false);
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
