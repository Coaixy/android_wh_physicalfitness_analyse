package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutShareDialogBinding implements ViewBinding {

    @NonNull
    public final View dialogGrabber;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvShare;

    @NonNull
    public final ImageView tvCancel;

    private LayoutShareDialogBinding(@NonNull ConstraintLayout rootView, @NonNull View dialogGrabber, @NonNull RecyclerView rvShare, @NonNull ImageView tvCancel) {
        this.rootView = rootView;
        this.dialogGrabber = dialogGrabber;
        this.rvShare = rvShare;
        this.tvCancel = tvCancel;
    }

    @NonNull
    public static LayoutShareDialogBinding bind(@NonNull View rootView) {
        int i = R.id.dialog_grabber;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.rv_share;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.tv_cancel;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    return new LayoutShareDialogBinding((ConstraintLayout) rootView, findChildViewById, recyclerView, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutShareDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutShareDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_share_dialog, parent, false);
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
