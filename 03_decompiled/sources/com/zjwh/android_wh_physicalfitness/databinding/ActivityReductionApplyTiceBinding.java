package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityReductionApplyTiceBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout applyReductionParent;

    @NonNull
    public final LinearLayout bottomView;

    @NonNull
    public final StatusLayout emptyView;

    @NonNull
    public final EditText etInput;

    @NonNull
    public final ConstraintLayout lel;

    @NonNull
    public final TextView noData;

    @NonNull
    public final RecyclerView projectRecyclerView;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final Space space;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvCommit;

    @NonNull
    public final TextView tvGview2;

    @NonNull
    public final TextView tvGview3;

    @NonNull
    public final TextView tvLength;

    private ActivityReductionApplyTiceBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout applyReductionParent, @NonNull LinearLayout bottomView, @NonNull StatusLayout emptyView, @NonNull EditText etInput, @NonNull ConstraintLayout lel, @NonNull TextView noData, @NonNull RecyclerView projectRecyclerView, @NonNull RecyclerView rvCredential, @NonNull Space space, @NonNull TitleBar toolBar, @NonNull TextView tvCommit, @NonNull TextView tvGview2, @NonNull TextView tvGview3, @NonNull TextView tvLength) {
        this.rootView = rootView;
        this.applyReductionParent = applyReductionParent;
        this.bottomView = bottomView;
        this.emptyView = emptyView;
        this.etInput = etInput;
        this.lel = lel;
        this.noData = noData;
        this.projectRecyclerView = projectRecyclerView;
        this.rvCredential = rvCredential;
        this.space = space;
        this.toolBar = toolBar;
        this.tvCommit = tvCommit;
        this.tvGview2 = tvGview2;
        this.tvGview3 = tvGview3;
        this.tvLength = tvLength;
    }

    @NonNull
    public static ActivityReductionApplyTiceBinding bind(@NonNull View rootView) {
        int i = R.id.applyReductionParent;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.bottomView;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.emptyView;
                StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
                if (statusLayout != null) {
                    i = R.id.etInput;
                    EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                    if (editText != null) {
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) rootView;
                        i = R.id.no_data;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.project_recyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.rvCredential;
                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView2 != null) {
                                    i = R.id.space;
                                    Space space = (Space) ViewBindings.findChildViewById(rootView, i);
                                    if (space != null) {
                                        i = R.id.tool_bar;
                                        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                        if (titleBar != null) {
                                            i = R.id.tvCommit;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvGview2;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tvGview3;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tvLength;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            return new ActivityReductionApplyTiceBinding(constraintLayout2, constraintLayout, linearLayout, statusLayout, editText, constraintLayout2, textView, recyclerView, recyclerView2, space, titleBar, textView2, textView3, textView4, textView5);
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
    public static ActivityReductionApplyTiceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityReductionApplyTiceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_reduction_apply_tice, parent, false);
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
