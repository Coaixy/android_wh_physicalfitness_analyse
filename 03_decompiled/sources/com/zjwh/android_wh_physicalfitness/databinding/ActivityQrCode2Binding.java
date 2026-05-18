package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityQrCode2Binding implements ViewBinding {

    @NonNull
    public final ShapeableImageView ivIcon;

    @NonNull
    public final ImageView ivQR;

    @NonNull
    public final LinearLayout ll;

    @NonNull
    public final LinearLayout rlInfo;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvDepart;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvSchoolNum;

    @NonNull
    public final AppCompatImageView tvSex;

    private ActivityQrCode2Binding(@NonNull ConstraintLayout rootView, @NonNull ShapeableImageView ivIcon, @NonNull ImageView ivQR, @NonNull LinearLayout ll, @NonNull LinearLayout rlInfo, @NonNull TextView tvDepart, @NonNull TextView tvName, @NonNull TextView tvSchoolNum, @NonNull AppCompatImageView tvSex) {
        this.rootView = rootView;
        this.ivIcon = ivIcon;
        this.ivQR = ivQR;
        this.ll = ll;
        this.rlInfo = rlInfo;
        this.tvDepart = tvDepart;
        this.tvName = tvName;
        this.tvSchoolNum = tvSchoolNum;
        this.tvSex = tvSex;
    }

    @NonNull
    public static ActivityQrCode2Binding bind(@NonNull View rootView) {
        int i = R.id.ivIcon;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, i);
        if (shapeableImageView != null) {
            i = R.id.ivQR;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.ll;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.rl_info;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.tvDepart;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvName;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvSchoolNum;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvSex;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (appCompatImageView != null) {
                                        return new ActivityQrCode2Binding((ConstraintLayout) rootView, shapeableImageView, imageView, linearLayout, linearLayout2, textView, textView2, textView3, appCompatImageView);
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
    public static ActivityQrCode2Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityQrCode2Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_qr_code2, parent, false);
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
