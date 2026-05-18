package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.FabScrollLayout;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RankMonthFragmentBinding implements ViewBinding {

    @NonNull
    public final FabScrollLayout floatingView;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final ImageView tvHeadMe;

    @NonNull
    public final TextView tvNumberMe;

    @NonNull
    public final TextView tvTagView;

    @NonNull
    public final TextView tvTagViewUnit;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextView tvTypeBoy;

    @NonNull
    public final TextView tvTypeClass;

    @NonNull
    public final TextView tvTypeDepart;

    @NonNull
    public final TextView tvTypeGirl;

    private RankMonthFragmentBinding(@NonNull RelativeLayout rootView, @NonNull FabScrollLayout floatingView, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView recyclerView, @NonNull ImageView tvHeadMe, @NonNull TextView tvNumberMe, @NonNull TextView tvTagView, @NonNull TextView tvTagViewUnit, @NonNull TextView tvTitle, @NonNull TextView tvTypeBoy, @NonNull TextView tvTypeClass, @NonNull TextView tvTypeDepart, @NonNull TextView tvTypeGirl) {
        this.rootView = rootView;
        this.floatingView = floatingView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.recyclerView = recyclerView;
        this.tvHeadMe = tvHeadMe;
        this.tvNumberMe = tvNumberMe;
        this.tvTagView = tvTagView;
        this.tvTagViewUnit = tvTagViewUnit;
        this.tvTitle = tvTitle;
        this.tvTypeBoy = tvTypeBoy;
        this.tvTypeClass = tvTypeClass;
        this.tvTypeDepart = tvTypeDepart;
        this.tvTypeGirl = tvTypeGirl;
    }

    @NonNull
    public static RankMonthFragmentBinding bind(@NonNull View rootView) {
        int i = R.id.floatingView;
        FabScrollLayout fabScrollLayout = (FabScrollLayout) ViewBindings.findChildViewById(rootView, i);
        if (fabScrollLayout != null) {
            i = R.id.loadingEmptyLayout;
            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
            if (statusLayout != null) {
                i = R.id.recyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.tv_head_me;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.tvNumberMe;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tvTagView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tvTagViewUnit;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tvTitle;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tvTypeBoy;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.tvTypeClass;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView6 != null) {
                                                i = R.id.tvTypeDepart;
                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView7 != null) {
                                                    i = R.id.tvTypeGirl;
                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView8 != null) {
                                                        return new RankMonthFragmentBinding((RelativeLayout) rootView, fabScrollLayout, statusLayout, recyclerView, imageView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static RankMonthFragmentBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static RankMonthFragmentBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.rank_month_fragment, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
