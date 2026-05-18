package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.MyLetterListView;
import se.emilsjolander.stickylistheaders.StickyListHeadersListView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityChooseSchoolBinding implements ViewBinding {

    @NonNull
    public final LinearLayout headerLayout;

    @NonNull
    public final MyLetterListView letterListView;

    @NonNull
    public final LinearLayout rlSearchSchool;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final StickyListHeadersListView schoolList;

    private ActivityChooseSchoolBinding(@NonNull RelativeLayout rootView, @NonNull LinearLayout headerLayout, @NonNull MyLetterListView letterListView, @NonNull LinearLayout rlSearchSchool, @NonNull StickyListHeadersListView schoolList) {
        this.rootView = rootView;
        this.headerLayout = headerLayout;
        this.letterListView = letterListView;
        this.rlSearchSchool = rlSearchSchool;
        this.schoolList = schoolList;
    }

    @NonNull
    public static ActivityChooseSchoolBinding bind(@NonNull View rootView) {
        int i = R.id.headerLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.letterListView;
            MyLetterListView myLetterListView = (MyLetterListView) ViewBindings.findChildViewById(rootView, i);
            if (myLetterListView != null) {
                i = R.id.rl_search_school;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.school_list;
                    StickyListHeadersListView stickyListHeadersListView = (StickyListHeadersListView) ViewBindings.findChildViewById(rootView, i);
                    if (stickyListHeadersListView != null) {
                        return new ActivityChooseSchoolBinding((RelativeLayout) rootView, linearLayout, myLetterListView, linearLayout2, stickyListHeadersListView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityChooseSchoolBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityChooseSchoolBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_choose_school, parent, false);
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
