package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.DashLineView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemGymTrainingImageBinding implements ViewBinding {

    @NonNull
    public final ImageView ivPreview;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvGymName;

    @NonNull
    public final TextView tvPointNumber;

    @NonNull
    public final TextView tvTimestamp;

    @NonNull
    public final DashLineView viewBottomDashLine;

    @NonNull
    public final View viewStatus;

    @NonNull
    public final DashLineView viewTopDashLine;

    private ItemGymTrainingImageBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivPreview, @NonNull TextView tvGymName, @NonNull TextView tvPointNumber, @NonNull TextView tvTimestamp, @NonNull DashLineView viewBottomDashLine, @NonNull View viewStatus, @NonNull DashLineView viewTopDashLine) {
        this.rootView = rootView;
        this.ivPreview = ivPreview;
        this.tvGymName = tvGymName;
        this.tvPointNumber = tvPointNumber;
        this.tvTimestamp = tvTimestamp;
        this.viewBottomDashLine = viewBottomDashLine;
        this.viewStatus = viewStatus;
        this.viewTopDashLine = viewTopDashLine;
    }

    @NonNull
    public static ItemGymTrainingImageBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.ivPreview;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tvGymName;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tvPointNumber;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tvTimestamp;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.viewBottomDashLine;
                        DashLineView dashLineView = (DashLineView) ViewBindings.findChildViewById(rootView, i);
                        if (dashLineView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.viewStatus))) != null) {
                            i = R.id.viewTopDashLine;
                            DashLineView dashLineView2 = (DashLineView) ViewBindings.findChildViewById(rootView, i);
                            if (dashLineView2 != null) {
                                return new ItemGymTrainingImageBinding((ConstraintLayout) rootView, imageView, textView, textView2, textView3, dashLineView, findChildViewById, dashLineView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemGymTrainingImageBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemGymTrainingImageBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_gym_training_image, parent, false);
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
