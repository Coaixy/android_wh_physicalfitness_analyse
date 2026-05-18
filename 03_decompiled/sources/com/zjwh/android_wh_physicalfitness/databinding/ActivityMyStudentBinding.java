package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityMyStudentBinding implements ViewBinding {

    @NonNull
    public final Button btnChoose;

    @NonNull
    public final DrawerLayout drawerLayout;

    @NonNull
    public final ImageButton ivCancel;

    @NonNull
    public final LinearLayout llCampus;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    private final DrawerLayout rootView;

    @NonNull
    public final RecyclerView rv;

    @NonNull
    public final RecyclerView rvSchools;

    @NonNull
    public final RecyclerView rvSemesters;

    @NonNull
    public final TextView tvChooseRunCampus;

    private ActivityMyStudentBinding(@NonNull DrawerLayout rootView, @NonNull Button btnChoose, @NonNull DrawerLayout drawerLayout, @NonNull ImageButton ivCancel, @NonNull LinearLayout llCampus, @NonNull StatusLayout loadingEmptyLayout, @NonNull RecyclerView rv, @NonNull RecyclerView rvSchools, @NonNull RecyclerView rvSemesters, @NonNull TextView tvChooseRunCampus) {
        this.rootView = rootView;
        this.btnChoose = btnChoose;
        this.drawerLayout = drawerLayout;
        this.ivCancel = ivCancel;
        this.llCampus = llCampus;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.rv = rv;
        this.rvSchools = rvSchools;
        this.rvSemesters = rvSemesters;
        this.tvChooseRunCampus = tvChooseRunCampus;
    }

    @NonNull
    public static ActivityMyStudentBinding bind(@NonNull View rootView) {
        int i = R.id.btn_choose;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            DrawerLayout drawerLayout = (DrawerLayout) rootView;
            i = R.id.iv_cancel;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
            if (imageButton != null) {
                i = R.id.ll_campus;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.loading_empty_layout;
                    StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                    if (statusLayout != null) {
                        i = R.id.rv;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.rv_schools;
                            RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView2 != null) {
                                i = R.id.rv_semesters;
                                RecyclerView recyclerView3 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView3 != null) {
                                    i = R.id.tv_choose_run_campus;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        return new ActivityMyStudentBinding(drawerLayout, button, drawerLayout, imageButton, linearLayout, statusLayout, recyclerView, recyclerView2, recyclerView3, textView);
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
    public static ActivityMyStudentBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityMyStudentBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_my_student, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public DrawerLayout getRoot() {
        return this.rootView;
    }
}
