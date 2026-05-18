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
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.suke.widget.SwitchButton;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogShareLayoutBinding implements ViewBinding {

    @NonNull
    public final ImageView ivTemplate1;

    @NonNull
    public final ImageView ivTemplate2;

    @NonNull
    public final ImageView ivTemplate3;

    @NonNull
    public final ImageView ivTemplate4;

    @NonNull
    public final ImageView ivTemplate5;

    @NonNull
    public final ImageView ivTemplate6;

    @NonNull
    public final ImageView ivTemplate7;

    @NonNull
    public final ImageView ivTemplate8;

    @NonNull
    public final ImageView ivTemplate9;

    @NonNull
    public final ConstraintLayout layoutShowCity;

    @NonNull
    public final LinearLayout llScrollHint;

    @NonNull
    public final LinearLayout llShareTypeFixed;

    @NonNull
    public final NestedScrollView posterPreviewContainer;

    @NonNull
    public final FrameLayout posterPreviewContainerWrapper;

    @NonNull
    public final CardView posterPreviewContent;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvShare;

    @NonNull
    public final NestedScrollView shareItem;

    @NonNull
    public final SwitchButton switchButtonCity;

    @NonNull
    public final SwitchButton switchButtonCode;

    @NonNull
    public final ImageView tvCancel;

    @NonNull
    public final TextView tvShareType;

    private DialogShareLayoutBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivTemplate1, @NonNull ImageView ivTemplate2, @NonNull ImageView ivTemplate3, @NonNull ImageView ivTemplate4, @NonNull ImageView ivTemplate5, @NonNull ImageView ivTemplate6, @NonNull ImageView ivTemplate7, @NonNull ImageView ivTemplate8, @NonNull ImageView ivTemplate9, @NonNull ConstraintLayout layoutShowCity, @NonNull LinearLayout llScrollHint, @NonNull LinearLayout llShareTypeFixed, @NonNull NestedScrollView posterPreviewContainer, @NonNull FrameLayout posterPreviewContainerWrapper, @NonNull CardView posterPreviewContent, @NonNull RecyclerView rvShare, @NonNull NestedScrollView shareItem, @NonNull SwitchButton switchButtonCity, @NonNull SwitchButton switchButtonCode, @NonNull ImageView tvCancel, @NonNull TextView tvShareType) {
        this.rootView = rootView;
        this.ivTemplate1 = ivTemplate1;
        this.ivTemplate2 = ivTemplate2;
        this.ivTemplate3 = ivTemplate3;
        this.ivTemplate4 = ivTemplate4;
        this.ivTemplate5 = ivTemplate5;
        this.ivTemplate6 = ivTemplate6;
        this.ivTemplate7 = ivTemplate7;
        this.ivTemplate8 = ivTemplate8;
        this.ivTemplate9 = ivTemplate9;
        this.layoutShowCity = layoutShowCity;
        this.llScrollHint = llScrollHint;
        this.llShareTypeFixed = llShareTypeFixed;
        this.posterPreviewContainer = posterPreviewContainer;
        this.posterPreviewContainerWrapper = posterPreviewContainerWrapper;
        this.posterPreviewContent = posterPreviewContent;
        this.rvShare = rvShare;
        this.shareItem = shareItem;
        this.switchButtonCity = switchButtonCity;
        this.switchButtonCode = switchButtonCode;
        this.tvCancel = tvCancel;
        this.tvShareType = tvShareType;
    }

    @NonNull
    public static DialogShareLayoutBinding bind(@NonNull View rootView) {
        int i = R.id.iv_template_1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.iv_template_2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.iv_template_3;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.iv_template_4;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView4 != null) {
                        i = R.id.iv_template_5;
                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView5 != null) {
                            i = R.id.iv_template_6;
                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView6 != null) {
                                i = R.id.iv_template_7;
                                ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView7 != null) {
                                    i = R.id.iv_template_8;
                                    ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView8 != null) {
                                        i = R.id.iv_template_9;
                                        ImageView imageView9 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView9 != null) {
                                            i = R.id.layout_show_city;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (constraintLayout != null) {
                                                i = R.id.ll_scroll_hint;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout != null) {
                                                    i = R.id.ll_share_type_fixed;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.poster_preview_container;
                                                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
                                                        if (nestedScrollView != null) {
                                                            i = R.id.poster_preview_container_wrapper;
                                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (frameLayout != null) {
                                                                i = R.id.poster_preview_content;
                                                                CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                if (cardView != null) {
                                                                    i = R.id.rv_share;
                                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (recyclerView != null) {
                                                                        i = R.id.share_item;
                                                                        NestedScrollView nestedScrollView2 = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (nestedScrollView2 != null) {
                                                                            i = R.id.switchButtonCity;
                                                                            SwitchButton switchButton = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                                                                            if (switchButton != null) {
                                                                                i = R.id.switchButtonCode;
                                                                                SwitchButton switchButton2 = (SwitchButton) ViewBindings.findChildViewById(rootView, i);
                                                                                if (switchButton2 != null) {
                                                                                    i = R.id.tv_cancel;
                                                                                    ImageView imageView10 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (imageView10 != null) {
                                                                                        i = R.id.tv_share_type;
                                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (textView != null) {
                                                                                            return new DialogShareLayoutBinding((ConstraintLayout) rootView, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, constraintLayout, linearLayout, linearLayout2, nestedScrollView, frameLayout, cardView, recyclerView, nestedScrollView2, switchButton, switchButton2, imageView10, textView);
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
    public static DialogShareLayoutBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogShareLayoutBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_share_layout, parent, false);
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
