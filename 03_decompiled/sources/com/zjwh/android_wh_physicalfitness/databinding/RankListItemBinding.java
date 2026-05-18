package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RankListItemBinding implements ViewBinding {

    @NonNull
    public final ImageView imageView;

    @NonNull
    public final LinearLayout itemRankLayout;

    @NonNull
    public final ImageView ivNumber;

    @NonNull
    public final FrameLayout layoutIcon;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvDepartmentIcon;

    @NonNull
    public final TextView tvNumber;

    @NonNull
    public final TextView tvSubTitle;

    @NonNull
    public final TextView tvTagView;

    @NonNull
    public final TextView tvTitle;

    private RankListItemBinding(@NonNull LinearLayout rootView, @NonNull ImageView imageView, @NonNull LinearLayout itemRankLayout, @NonNull ImageView ivNumber, @NonNull FrameLayout layoutIcon, @NonNull TextView tvDepartmentIcon, @NonNull TextView tvNumber, @NonNull TextView tvSubTitle, @NonNull TextView tvTagView, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.imageView = imageView;
        this.itemRankLayout = itemRankLayout;
        this.ivNumber = ivNumber;
        this.layoutIcon = layoutIcon;
        this.tvDepartmentIcon = tvDepartmentIcon;
        this.tvNumber = tvNumber;
        this.tvSubTitle = tvSubTitle;
        this.tvTagView = tvTagView;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static RankListItemBinding bind(@NonNull View rootView) {
        int i = R.id.imageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.item_rank_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.ivNumber;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.layoutIcon;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.tvDepartmentIcon;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvNumber;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvSubTitle;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvTagView;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tvTitle;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            return new RankListItemBinding((LinearLayout) rootView, imageView, linearLayout, imageView2, frameLayout, textView, textView2, textView3, textView4, textView5);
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
    public static RankListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static RankListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.rank_list_item, parent, false);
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
