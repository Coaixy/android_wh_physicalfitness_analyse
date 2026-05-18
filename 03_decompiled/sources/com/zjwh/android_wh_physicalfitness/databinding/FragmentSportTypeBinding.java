package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.viewpage.NoScrollViewPager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentSportTypeBinding implements ViewBinding {

    @NonNull
    public final FrameLayout flSportTypeTabContainer;

    @NonNull
    public final LinearLayout llSportTypeTabs;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final NoScrollViewPager sportType;

    @NonNull
    public final TextView tvTabCredit;

    @NonNull
    public final TextView tvTabFree;

    @NonNull
    public final View vSportTypeIndicator;

    private FragmentSportTypeBinding(@NonNull ConstraintLayout rootView, @NonNull FrameLayout flSportTypeTabContainer, @NonNull LinearLayout llSportTypeTabs, @NonNull NoScrollViewPager sportType, @NonNull TextView tvTabCredit, @NonNull TextView tvTabFree, @NonNull View vSportTypeIndicator) {
        this.rootView = rootView;
        this.flSportTypeTabContainer = flSportTypeTabContainer;
        this.llSportTypeTabs = llSportTypeTabs;
        this.sportType = sportType;
        this.tvTabCredit = tvTabCredit;
        this.tvTabFree = tvTabFree;
        this.vSportTypeIndicator = vSportTypeIndicator;
    }

    @NonNull
    public static FragmentSportTypeBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.fl_sport_type_tab_container;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.ll_sport_type_tabs;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.sport_type;
                NoScrollViewPager noScrollViewPager = (NoScrollViewPager) ViewBindings.findChildViewById(rootView, i);
                if (noScrollViewPager != null) {
                    i = R.id.tv_tab_credit;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_tab_free;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_sport_type_indicator))) != null) {
                            return new FragmentSportTypeBinding((ConstraintLayout) rootView, frameLayout, linearLayout, noScrollViewPager, textView, textView2, findChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentSportTypeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentSportTypeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_sport_type, parent, false);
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
