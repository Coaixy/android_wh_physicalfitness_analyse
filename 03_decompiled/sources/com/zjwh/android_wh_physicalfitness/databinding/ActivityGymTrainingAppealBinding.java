package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityGymTrainingAppealBinding implements ViewBinding {

    @NonNull
    public final TextView btnSubmit;

    @NonNull
    public final EditText etReason;

    @NonNull
    public final LinearLayout llReason;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvImages;

    @NonNull
    public final ScrollView scrollView;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView tvAppealReasonTitle;

    @NonNull
    public final TextView tvUnqualifiedReason;

    @NonNull
    public final TextView tvUploadTitle;

    @NonNull
    public final TextView tvWordCount;

    private ActivityGymTrainingAppealBinding(@NonNull ConstraintLayout rootView, @NonNull TextView btnSubmit, @NonNull EditText etReason, @NonNull LinearLayout llReason, @NonNull RecyclerView rvImages, @NonNull ScrollView scrollView, @NonNull TitleBar titleBar, @NonNull TextView tvAppealReasonTitle, @NonNull TextView tvUnqualifiedReason, @NonNull TextView tvUploadTitle, @NonNull TextView tvWordCount) {
        this.rootView = rootView;
        this.btnSubmit = btnSubmit;
        this.etReason = etReason;
        this.llReason = llReason;
        this.rvImages = rvImages;
        this.scrollView = scrollView;
        this.titleBar = titleBar;
        this.tvAppealReasonTitle = tvAppealReasonTitle;
        this.tvUnqualifiedReason = tvUnqualifiedReason;
        this.tvUploadTitle = tvUploadTitle;
        this.tvWordCount = tvWordCount;
    }

    @NonNull
    public static ActivityGymTrainingAppealBinding bind(@NonNull View rootView) {
        int i = R.id.btnSubmit;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.etReason;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.llReason;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.rvImages;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                    if (recyclerView != null) {
                        i = R.id.scrollView;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(rootView, i);
                        if (scrollView != null) {
                            i = R.id.titleBar;
                            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                            if (titleBar != null) {
                                i = R.id.tvAppealReasonTitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tvUnqualifiedReason;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tvUploadTitle;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tvWordCount;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                return new ActivityGymTrainingAppealBinding((ConstraintLayout) rootView, textView, editText, linearLayout, recyclerView, scrollView, titleBar, textView2, textView3, textView4, textView5);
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
    public static ActivityGymTrainingAppealBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityGymTrainingAppealBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_gym_training_appeal, parent, false);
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
