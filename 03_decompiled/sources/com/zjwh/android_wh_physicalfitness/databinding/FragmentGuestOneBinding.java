package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentGuestOneBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clHead;

    @NonNull
    public final ConstraintLayout clSport;

    @NonNull
    public final ImageView ivAvatar;

    @NonNull
    public final ImageView ivStart;

    @NonNull
    public final LinearLayout llList;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ItemCreditRunModuleBinding runModule;

    @NonNull
    public final ConstraintLayout tabLayout;

    @NonNull
    public final TextView tvCampus;

    @NonNull
    public final TextView tvCredit;

    @NonNull
    public final TextView tvExpandService;

    @NonNull
    public final TextView tvFree;

    @NonNull
    public final TextView tvIndoor;

    @NonNull
    public final TextView tvPrivacy;

    @NonNull
    public final TextView tvSport;

    @NonNull
    public final TextView tvTogether;

    @NonNull
    public final View vCredit;

    private FragmentGuestOneBinding(@NonNull LinearLayout rootView, @NonNull ConstraintLayout clHead, @NonNull ConstraintLayout clSport, @NonNull ImageView ivAvatar, @NonNull ImageView ivStart, @NonNull LinearLayout llList, @NonNull ItemCreditRunModuleBinding runModule, @NonNull ConstraintLayout tabLayout, @NonNull TextView tvCampus, @NonNull TextView tvCredit, @NonNull TextView tvExpandService, @NonNull TextView tvFree, @NonNull TextView tvIndoor, @NonNull TextView tvPrivacy, @NonNull TextView tvSport, @NonNull TextView tvTogether, @NonNull View vCredit) {
        this.rootView = rootView;
        this.clHead = clHead;
        this.clSport = clSport;
        this.ivAvatar = ivAvatar;
        this.ivStart = ivStart;
        this.llList = llList;
        this.runModule = runModule;
        this.tabLayout = tabLayout;
        this.tvCampus = tvCampus;
        this.tvCredit = tvCredit;
        this.tvExpandService = tvExpandService;
        this.tvFree = tvFree;
        this.tvIndoor = tvIndoor;
        this.tvPrivacy = tvPrivacy;
        this.tvSport = tvSport;
        this.tvTogether = tvTogether;
        this.vCredit = vCredit;
    }

    @NonNull
    public static FragmentGuestOneBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.cl_head;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.cl_sport;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout2 != null) {
                i = R.id.iv_avatar;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.ivStart;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ll_list;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.run_module))) != null) {
                            ItemCreditRunModuleBinding bind = ItemCreditRunModuleBinding.bind(findChildViewById);
                            i = R.id.tabLayout;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout3 != null) {
                                i = R.id.tvCampus;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tvCredit;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tvExpandService;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tvFree;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tvIndoor;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tvPrivacy;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tv_sport;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            i = R.id.tvTogether;
                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView8 != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vCredit))) != null) {
                                                                return new FragmentGuestOneBinding((LinearLayout) rootView, constraintLayout, constraintLayout2, imageView, imageView2, linearLayout, bind, constraintLayout3, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, findChildViewById2);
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
    public static FragmentGuestOneBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentGuestOneBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_guest_one, parent, false);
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
