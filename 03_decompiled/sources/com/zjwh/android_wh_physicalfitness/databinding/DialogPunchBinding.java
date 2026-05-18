package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogPunchBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout addPicLayout;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final ImageView ivClose;

    @NonNull
    public final ImageView layoutUploadImg;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextViewDrawable tvLocationLabel;

    @NonNull
    public final TextView tvPunch;

    @NonNull
    public final TextView tvRetry;

    @NonNull
    public final TextView tvSetting;

    @NonNull
    public final TextViewDrawable tvStartTime;

    @NonNull
    public final TextView tvStep;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final TextView txtTip;

    private DialogPunchBinding(@NonNull FrameLayout rootView, @NonNull ConstraintLayout addPicLayout, @NonNull View dialogGrabber, @NonNull ImageView ivClose, @NonNull ImageView layoutUploadImg, @NonNull TextViewDrawable tvLocationLabel, @NonNull TextView tvPunch, @NonNull TextView tvRetry, @NonNull TextView tvSetting, @NonNull TextViewDrawable tvStartTime, @NonNull TextView tvStep, @NonNull TextView tvTime, @NonNull TextView txtTip) {
        this.rootView = rootView;
        this.addPicLayout = addPicLayout;
        this.dialogGrabber = dialogGrabber;
        this.ivClose = ivClose;
        this.layoutUploadImg = layoutUploadImg;
        this.tvLocationLabel = tvLocationLabel;
        this.tvPunch = tvPunch;
        this.tvRetry = tvRetry;
        this.tvSetting = tvSetting;
        this.tvStartTime = tvStartTime;
        this.tvStep = tvStep;
        this.tvTime = tvTime;
        this.txtTip = txtTip;
    }

    @NonNull
    public static DialogPunchBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.add_pic_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
            i = R.id.ivClose;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.layoutUploadImg;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.tvLocationLabel;
                    TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                    if (textViewDrawable != null) {
                        i = R.id.tvPunch;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvRetry;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvSetting;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvStartTime;
                                    TextViewDrawable textViewDrawable2 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                    if (textViewDrawable2 != null) {
                                        i = R.id.tvStep;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tvTime;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.txtTip;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    return new DialogPunchBinding((FrameLayout) rootView, constraintLayout, findChildViewById, imageView, imageView2, textViewDrawable, textView, textView2, textView3, textViewDrawable2, textView4, textView5, textView6);
                                                }
                                            }
                                        }
                                    }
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
    public static DialogPunchBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogPunchBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_punch, parent, false);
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
