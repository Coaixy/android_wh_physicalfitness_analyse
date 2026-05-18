package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentAiHistoryBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvContent;

    @NonNull
    public final SmartRefreshLayout smartRefresh;

    @NonNull
    public final TextView tvNoContent;

    @NonNull
    public final ImageView vNoContent;

    @NonNull
    public final View view01;

    private FragmentAiHistoryBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView rvContent, @NonNull SmartRefreshLayout smartRefresh, @NonNull TextView tvNoContent, @NonNull ImageView vNoContent, @NonNull View view01) {
        this.rootView = rootView;
        this.rvContent = rvContent;
        this.smartRefresh = smartRefresh;
        this.tvNoContent = tvNoContent;
        this.vNoContent = vNoContent;
        this.view01 = view01;
    }

    @NonNull
    public static FragmentAiHistoryBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.rvContent;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.smartRefresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
            if (smartRefreshLayout != null) {
                i = R.id.tvNoContent;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.vNoContent;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.view_01))) != null) {
                        return new FragmentAiHistoryBinding((ConstraintLayout) rootView, recyclerView, smartRefreshLayout, textView, imageView, findChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentAiHistoryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentAiHistoryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_ai_history, parent, false);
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
