package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityCheckAttendanceBinding implements ViewBinding {

    @NonNull
    public final Button btnSaveAttendance;

    @NonNull
    public final View deliver;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final RelativeLayout rlBtn;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TabLayout tab;

    @NonNull
    public final ViewPager vpAttendance;

    private ActivityCheckAttendanceBinding(@NonNull LinearLayout rootView, @NonNull Button btnSaveAttendance, @NonNull View deliver, @NonNull StatusLayout loadingEmptyLayout, @NonNull RelativeLayout rlBtn, @NonNull TabLayout tab, @NonNull ViewPager vpAttendance) {
        this.rootView = rootView;
        this.btnSaveAttendance = btnSaveAttendance;
        this.deliver = deliver;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.rlBtn = rlBtn;
        this.tab = tab;
        this.vpAttendance = vpAttendance;
    }

    @NonNull
    public static ActivityCheckAttendanceBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.btn_save_attendance;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.deliver))) != null) {
            i = R.id.loading_empty_layout;
            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
            if (statusLayout != null) {
                i = R.id.rl_btn;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.tab;
                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(rootView, i);
                    if (tabLayout != null) {
                        i = R.id.vp_attendance;
                        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(rootView, i);
                        if (viewPager != null) {
                            return new ActivityCheckAttendanceBinding((LinearLayout) rootView, button, findChildViewById, statusLayout, relativeLayout, tabLayout, viewPager);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityCheckAttendanceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityCheckAttendanceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_check_attendance, parent, false);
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
