package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityRollCallBinding implements ViewBinding {

    @NonNull
    public final AppBarLayout appBar;

    @NonNull
    public final RelativeLayout bottomLayout;

    @NonNull
    public final View bottomLine;

    @NonNull
    public final Button btnRollCall;

    @NonNull
    public final CoordinatorLayout coordinatorLayout;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    public final View line;

    @NonNull
    public final StatusLayout loadingEmptyLayout;

    @NonNull
    public final TextView rankLabel;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RollCallRankItemBinding selfRankLayout;

    @NonNull
    public final CollapsingToolbarLayout toolbarLayout;

    @NonNull
    public final ConstraintLayout topLayout;

    @NonNull
    public final TextView tvClassName;

    @NonNull
    public final TextView tvStatus;

    @NonNull
    public final TextView tvStudentCount;

    @NonNull
    public final TextView tvTeacherName;

    private ActivityRollCallBinding(@NonNull RelativeLayout rootView, @NonNull AppBarLayout appBar, @NonNull RelativeLayout bottomLayout, @NonNull View bottomLine, @NonNull Button btnRollCall, @NonNull CoordinatorLayout coordinatorLayout, @NonNull TitleBar layoutTitle, @NonNull View line, @NonNull StatusLayout loadingEmptyLayout, @NonNull TextView rankLabel, @NonNull RecyclerView recyclerView, @NonNull RollCallRankItemBinding selfRankLayout, @NonNull CollapsingToolbarLayout toolbarLayout, @NonNull ConstraintLayout topLayout, @NonNull TextView tvClassName, @NonNull TextView tvStatus, @NonNull TextView tvStudentCount, @NonNull TextView tvTeacherName) {
        this.rootView = rootView;
        this.appBar = appBar;
        this.bottomLayout = bottomLayout;
        this.bottomLine = bottomLine;
        this.btnRollCall = btnRollCall;
        this.coordinatorLayout = coordinatorLayout;
        this.layoutTitle = layoutTitle;
        this.line = line;
        this.loadingEmptyLayout = loadingEmptyLayout;
        this.rankLabel = rankLabel;
        this.recyclerView = recyclerView;
        this.selfRankLayout = selfRankLayout;
        this.toolbarLayout = toolbarLayout;
        this.topLayout = topLayout;
        this.tvClassName = tvClassName;
        this.tvStatus = tvStatus;
        this.tvStudentCount = tvStudentCount;
        this.tvTeacherName = tvTeacherName;
    }

    @NonNull
    public static ActivityRollCallBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.findChildViewById(rootView, i);
        if (appBarLayout != null) {
            i = R.id.bottomLayout;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.bottomLine))) != null) {
                i = R.id.btnRollCall;
                Button button = (Button) ViewBindings.findChildViewById(rootView, i);
                if (button != null) {
                    i = R.id.coordinatorLayout;
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(rootView, i);
                    if (coordinatorLayout != null) {
                        i = R.id.layout_title;
                        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                        if (titleBar != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
                            i = R.id.loadingEmptyLayout;
                            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                            if (statusLayout != null) {
                                i = R.id.rankLabel;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.recyclerView;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                    if (recyclerView != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.selfRankLayout))) != null) {
                                        RollCallRankItemBinding bind = RollCallRankItemBinding.bind(findChildViewById3);
                                        i = R.id.toolbarLayout;
                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (collapsingToolbarLayout != null) {
                                            i = R.id.topLayout;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (constraintLayout != null) {
                                                i = R.id.tvClassName;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.tvStatus;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tvStudentCount;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tvTeacherName;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView5 != null) {
                                                                return new ActivityRollCallBinding((RelativeLayout) rootView, appBarLayout, relativeLayout, findChildViewById, button, coordinatorLayout, titleBar, findChildViewById2, statusLayout, textView, recyclerView, bind, collapsingToolbarLayout, constraintLayout, textView2, textView3, textView4, textView5);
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
    public static ActivityRollCallBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityRollCallBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_roll_call, parent, false);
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
