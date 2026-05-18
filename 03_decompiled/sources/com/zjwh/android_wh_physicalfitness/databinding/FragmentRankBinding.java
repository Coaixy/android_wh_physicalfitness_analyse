package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.FabScrollLayout;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentRankBinding implements ViewBinding {

    @NonNull
    public final FabScrollLayout floatingView;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final SmartRefreshLayout rankSmart;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final FrameLayout rootView;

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

    private FragmentRankBinding(@NonNull FrameLayout rootView, @NonNull FabScrollLayout floatingView, @NonNull StatusLayout loadingEmptyLayout, @NonNull SmartRefreshLayout rankSmart, @NonNull RecyclerView recyclerView, @NonNull ImageView tvHeadMe, @NonNull TextView tvNumberMe, @NonNull TextView tvTagView, @NonNull TextView tvTagViewUnit, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.floatingView = floatingView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.rankSmart = rankSmart;
        this.recyclerView = recyclerView;
        this.tvHeadMe = tvHeadMe;
        this.tvNumberMe = tvNumberMe;
        this.tvTagView = tvTagView;
        this.tvTagViewUnit = tvTagViewUnit;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static FragmentRankBinding bind(@NonNull View rootView) {
        int i = R.id.floatingView;
        FabScrollLayout fabScrollLayout = (FabScrollLayout) ViewBindings.findChildViewById(rootView, i);
        if (fabScrollLayout != null) {
            i = R.id.loadingEmptyLayout;
            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
            if (statusLayout != null) {
                i = R.id.rank_smart;
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                if (smartRefreshLayout != null) {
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
                                            return new FragmentRankBinding((FrameLayout) rootView, fabScrollLayout, statusLayout, smartRefreshLayout, recyclerView, imageView, textView, textView2, textView3, textView4);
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
    public static FragmentRankBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentRankBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_rank, parent, false);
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
