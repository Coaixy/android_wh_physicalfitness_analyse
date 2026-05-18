package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityPrizeListBinding implements ViewBinding {

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvGift;

    @NonNull
    public final SwipeRefreshLayout srlRefresh;

    private ActivityPrizeListBinding(@NonNull LinearLayout rootView, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView rvGift, @NonNull SwipeRefreshLayout srlRefresh) {
        this.rootView = rootView;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.rvGift = rvGift;
        this.srlRefresh = srlRefresh;
    }

    @NonNull
    public static ActivityPrizeListBinding bind(@NonNull View rootView) {
        int i = R.id.loading_empty_layout;
        StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
        if (statusLayout != null) {
            i = R.id.rv_gift;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.srl_refresh;
                SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(rootView, i);
                if (swipeRefreshLayout != null) {
                    return new ActivityPrizeListBinding((LinearLayout) rootView, statusLayout, recyclerView, swipeRefreshLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityPrizeListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityPrizeListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_prize_list, parent, false);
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
