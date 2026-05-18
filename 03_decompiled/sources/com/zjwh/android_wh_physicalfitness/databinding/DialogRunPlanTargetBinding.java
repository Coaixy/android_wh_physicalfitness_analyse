package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogRunPlanTargetBinding implements ViewBinding {

    @NonNull
    public final TextView btnFriday;

    @NonNull
    public final TextView btnMonday;

    @NonNull
    public final TextView btnSaturday;

    @NonNull
    public final TextView btnSunday;

    @NonNull
    public final TextView btnThursday;

    @NonNull
    public final TextView btnTuesday;

    @NonNull
    public final TextView btnWednesday;

    @NonNull
    public final AppCompatImageView dialogClose;

    @NonNull
    public final TextView dialogConfirm;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    public final LinearLayout dialogTitleLayout;

    @NonNull
    public final LinearLayout layoutDailyDistance;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvDailyDistance;

    @NonNull
    public final TextView tvAvailableWeekdaysTip;

    private DialogRunPlanTargetBinding(@NonNull ConstraintLayout rootView, @NonNull TextView btnFriday, @NonNull TextView btnMonday, @NonNull TextView btnSaturday, @NonNull TextView btnSunday, @NonNull TextView btnThursday, @NonNull TextView btnTuesday, @NonNull TextView btnWednesday, @NonNull AppCompatImageView dialogClose, @NonNull TextView dialogConfirm, @NonNull View dialogGrabber, @NonNull TextView dialogTitle, @NonNull LinearLayout dialogTitleLayout, @NonNull LinearLayout layoutDailyDistance, @NonNull RecyclerView rvDailyDistance, @NonNull TextView tvAvailableWeekdaysTip) {
        this.rootView = rootView;
        this.btnFriday = btnFriday;
        this.btnMonday = btnMonday;
        this.btnSaturday = btnSaturday;
        this.btnSunday = btnSunday;
        this.btnThursday = btnThursday;
        this.btnTuesday = btnTuesday;
        this.btnWednesday = btnWednesday;
        this.dialogClose = dialogClose;
        this.dialogConfirm = dialogConfirm;
        this.dialogGrabber = dialogGrabber;
        this.dialogTitle = dialogTitle;
        this.dialogTitleLayout = dialogTitleLayout;
        this.layoutDailyDistance = layoutDailyDistance;
        this.rvDailyDistance = rvDailyDistance;
        this.tvAvailableWeekdaysTip = tvAvailableWeekdaysTip;
    }

    @NonNull
    public static DialogRunPlanTargetBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.btn_friday;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_monday;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.btn_saturday;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.btn_sunday;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.btn_thursday;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            i = R.id.btn_tuesday;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView6 != null) {
                                i = R.id.btn_wednesday;
                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView7 != null) {
                                    i = R.id.dialog_close;
                                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (appCompatImageView != null) {
                                        i = R.id.dialog_confirm;
                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView8 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
                                            i = R.id.dialog_title;
                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView9 != null) {
                                                i = R.id.dialog_title_layout;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout != null) {
                                                    i = R.id.layout_daily_distance;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.rv_daily_distance;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                                        if (recyclerView != null) {
                                                            i = R.id.tv_available_weekdays_tip;
                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView10 != null) {
                                                                return new DialogRunPlanTargetBinding((ConstraintLayout) rootView, textView, textView2, textView3, textView4, textView5, textView6, textView7, appCompatImageView, textView8, findChildViewById, textView9, linearLayout, linearLayout2, recyclerView, textView10);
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
    public static DialogRunPlanTargetBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogRunPlanTargetBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_run_plan_target, parent, false);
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
