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
public final class FragmentAiRecorderListBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvSportRecord;

    @NonNull
    public final SmartRefreshLayout smartRefresh;

    @NonNull
    public final TextView vEmptyDes;

    @NonNull
    public final ImageView vEmptyIcon;

    private FragmentAiRecorderListBinding(@NonNull ConstraintLayout rootView, @NonNull RecyclerView rvSportRecord, @NonNull SmartRefreshLayout smartRefresh, @NonNull TextView vEmptyDes, @NonNull ImageView vEmptyIcon) {
        this.rootView = rootView;
        this.rvSportRecord = rvSportRecord;
        this.smartRefresh = smartRefresh;
        this.vEmptyDes = vEmptyDes;
        this.vEmptyIcon = vEmptyIcon;
    }

    @NonNull
    public static FragmentAiRecorderListBinding bind(@NonNull View rootView) {
        int i = R.id.rv_sport_record;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.smart_refresh;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) ViewBindings.findChildViewById(rootView, i);
            if (smartRefreshLayout != null) {
                i = R.id.vEmptyDes;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.vEmptyIcon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        return new FragmentAiRecorderListBinding((ConstraintLayout) rootView, recyclerView, smartRefreshLayout, textView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentAiRecorderListBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentAiRecorderListBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_ai_recorder_list, parent, false);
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
