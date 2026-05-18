package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogFaceDetailBinding implements ViewBinding {

    @NonNull
    public final RecyclerView dialogCaptureRecycler;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final StatusLayout loadingView;

    @NonNull
    private final LinearLayout rootView;

    private DialogFaceDetailBinding(@NonNull LinearLayout rootView, @NonNull RecyclerView dialogCaptureRecycler, @NonNull TextView dialogTitle, @NonNull ImageView ivClose, @NonNull StatusLayout loadingView) {
        this.rootView = rootView;
        this.dialogCaptureRecycler = dialogCaptureRecycler;
        this.dialogTitle = dialogTitle;
        this.ivClose = ivClose;
        this.loadingView = loadingView;
    }

    @NonNull
    public static DialogFaceDetailBinding bind(@NonNull View rootView) {
        int i = R.id.dialog_capture_recycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.dialog_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.ivClose;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.loadingView;
                    StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                    if (statusLayout != null) {
                        return new DialogFaceDetailBinding((LinearLayout) rootView, recyclerView, textView, imageView, statusLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogFaceDetailBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogFaceDetailBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_face_detail, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
