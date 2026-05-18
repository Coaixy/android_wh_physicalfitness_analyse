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
public final class ActivityReductionApplyBinding implements ViewBinding {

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
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final Space space;

    @NonNull
    public final Space space1;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvCommit;

    @NonNull
    public final TextView tvGview2;

    @NonNull
    public final TextView tvGview3;

    @NonNull
    public final TextView tvIndoorRun;

    @NonNull
    public final TextView tvKewaiRun;

    @NonNull
    public final TextView tvLength;

    @NonNull
    public final TextView tvMorningRun;

    @NonNull
    public final TextView tvSemester;

    @NonNull
    public final View vBg1;

    @NonNull
    public final View vLine;

    @NonNull
    public final View vReductionIcon;

    private ActivityReductionApplyBinding(@NonNull ConstraintLayout rootView, @NonNull ConstraintLayout applyReductionParent, @NonNull LinearLayout bottomView, @NonNull StatusLayout emptyView, @NonNull EditText etInput, @NonNull ConstraintLayout lel, @NonNull RecyclerView rvCredential, @NonNull Space space, @NonNull Space space1, @NonNull TitleBar toolBar, @NonNull TextView tvCommit, @NonNull TextView tvGview2, @NonNull TextView tvGview3, @NonNull TextView tvIndoorRun, @NonNull TextView tvKewaiRun, @NonNull TextView tvLength, @NonNull TextView tvMorningRun, @NonNull TextView tvSemester, @NonNull View vBg1, @NonNull View vLine, @NonNull View vReductionIcon) {
        this.rootView = rootView;
        this.applyReductionParent = applyReductionParent;
        this.bottomView = bottomView;
        this.emptyView = emptyView;
        this.etInput = etInput;
        this.lel = lel;
        this.rvCredential = rvCredential;
        this.space = space;
        this.space1 = space1;
        this.toolBar = toolBar;
        this.tvCommit = tvCommit;
        this.tvGview2 = tvGview2;
        this.tvGview3 = tvGview3;
        this.tvIndoorRun = tvIndoorRun;
        this.tvKewaiRun = tvKewaiRun;
        this.tvLength = tvLength;
        this.tvMorningRun = tvMorningRun;
        this.tvSemester = tvSemester;
        this.vBg1 = vBg1;
        this.vLine = vLine;
        this.vReductionIcon = vReductionIcon;
    }

    @NonNull
    public static ActivityReductionApplyBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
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
                        i = R.id.rvCredential;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.space;
                            Space space = (Space) ViewBindings.findChildViewById(rootView, i);
                            if (space != null) {
                                i = R.id.space1;
                                Space space2 = (Space) ViewBindings.findChildViewById(rootView, i);
                                if (space2 != null) {
                                    i = R.id.tool_bar;
                                    TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                    if (titleBar != null) {
                                        i = R.id.tvCommit;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.tvGview2;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tvGview3;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tvIndoorRun;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tvKewaiRun;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            i = R.id.tvLength;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView6 != null) {
                                                                i = R.id.tvMorningRun;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.tvSemester;
                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textView8 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vBg1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vLine))) != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.vReductionIcon))) != null) {
                                                                        return new ActivityReductionApplyBinding(constraintLayout2, constraintLayout, linearLayout, statusLayout, editText, constraintLayout2, recyclerView, space, space2, titleBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, findChildViewById, findChildViewById2, findChildViewById3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityReductionApplyBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityReductionApplyBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_reduction_apply, parent, false);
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
