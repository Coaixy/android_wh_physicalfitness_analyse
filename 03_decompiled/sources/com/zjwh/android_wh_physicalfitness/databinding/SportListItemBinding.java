package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportListItemBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout bottomView;

    @NonNull
    public final View guideView;

    @NonNull
    public final ConstraintLayout itemParentView;

    @NonNull
    public final View itemTopView;

    @NonNull
    public final AppCompatImageView ivNode;

    @NonNull
    public final View line;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView sportName;

    @NonNull
    public final ShapeTextView stvState;

    @NonNull
    public final TextView tvDay;

    @NonNull
    public final TextView tvMin;

    @NonNull
    public final ShapeTextView tvReUpload;

    @NonNull
    public final TextView tvScore;

    @NonNull
    public final ShapeTextView tvSending;

    @NonNull
    public final TextView tvSportCount;

    private SportListItemBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout bottomView, @NonNull View guideView, @NonNull ConstraintLayout itemParentView, @NonNull View itemTopView, @NonNull AppCompatImageView ivNode, @NonNull View line, @NonNull TextView sportName, @NonNull ShapeTextView stvState, @NonNull TextView tvDay, @NonNull TextView tvMin, @NonNull ShapeTextView tvReUpload, @NonNull TextView tvScore, @NonNull ShapeTextView tvSending, @NonNull TextView tvSportCount) {
        this.rootView = rootView;
        this.bottomView = bottomView;
        this.guideView = guideView;
        this.itemParentView = itemParentView;
        this.itemTopView = itemTopView;
        this.ivNode = ivNode;
        this.line = line;
        this.sportName = sportName;
        this.stvState = stvState;
        this.tvDay = tvDay;
        this.tvMin = tvMin;
        this.tvReUpload = tvReUpload;
        this.tvScore = tvScore;
        this.tvSending = tvSending;
        this.tvSportCount = tvSportCount;
    }

    @NonNull
    public static SportListItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.bottom_view;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.guideView))) != null) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) rootView;
            i = R.id.item_top_view;
            View findChildViewById3 = ViewBindings.findChildViewById(rootView, i);
            if (findChildViewById3 != null) {
                i = R.id.iv_node;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                    i = R.id.sportName;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.stvState;
                        ShapeTextView shapeTextView = (ShapeTextView) ViewBindings.findChildViewById(rootView, i);
                        if (shapeTextView != null) {
                            i = R.id.tvDay;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvMin;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvReUpload;
                                    ShapeTextView shapeTextView2 = (ShapeTextView) ViewBindings.findChildViewById(rootView, i);
                                    if (shapeTextView2 != null) {
                                        i = R.id.tvScore;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tvSending;
                                            ShapeTextView shapeTextView3 = (ShapeTextView) ViewBindings.findChildViewById(rootView, i);
                                            if (shapeTextView3 != null) {
                                                i = R.id.tvSportCount;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    return new SportListItemBinding(constraintLayout2, constraintLayout, findChildViewById, constraintLayout2, findChildViewById3, appCompatImageView, findChildViewById2, textView, shapeTextView, textView2, textView3, shapeTextView2, textView4, shapeTextView3, textView5);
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
    public static SportListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static SportListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.sport_list_item, parent, false);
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
