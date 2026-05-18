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
public final class ActivityQrCodeActivityBinding implements ViewBinding {

    @NonNull
    public final ShapeableImageView ivIcon;

    @NonNull
    public final ImageView ivQR1;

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
    public final TextView tvPhysical;

    @NonNull
    public final TextView tvSchoolNum;

    @NonNull
    public final AppCompatImageView tvSex;

    private ActivityQrCodeActivityBinding(@NonNull ConstraintLayout rootView, @NonNull ShapeableImageView ivIcon, @NonNull ImageView ivQR1, @NonNull LinearLayout ll, @NonNull LinearLayout rlInfo, @NonNull TextView tvDepart, @NonNull TextView tvName, @NonNull TextView tvPhysical, @NonNull TextView tvSchoolNum, @NonNull AppCompatImageView tvSex) {
        this.rootView = rootView;
        this.ivIcon = ivIcon;
        this.ivQR1 = ivQR1;
        this.ll = ll;
        this.rlInfo = rlInfo;
        this.tvDepart = tvDepart;
        this.tvName = tvName;
        this.tvPhysical = tvPhysical;
        this.tvSchoolNum = tvSchoolNum;
        this.tvSex = tvSex;
    }

    @NonNull
    public static ActivityQrCodeActivityBinding bind(@NonNull View rootView) {
        int i = R.id.ivIcon;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, i);
        if (shapeableImageView != null) {
            i = R.id.ivQR1;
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
                                i = R.id.tv_physical;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvSchoolNum;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tvSex;
                                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (appCompatImageView != null) {
                                            return new ActivityQrCodeActivityBinding((ConstraintLayout) rootView, shapeableImageView, imageView, linearLayout, linearLayout2, textView, textView2, textView3, textView4, appCompatImageView);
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
    public static ActivityQrCodeActivityBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityQrCodeActivityBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_qr_code_activity, parent, false);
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
