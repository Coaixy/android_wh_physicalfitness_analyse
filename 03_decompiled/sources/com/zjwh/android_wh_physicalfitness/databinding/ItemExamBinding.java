package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemExamBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clAnswer;

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final RecyclerView rvContent;

    @NonNull
    public final TextView tv01;

    @NonNull
    public final TextView tv02;

    @NonNull
    public final TextView tvAnswer;

    @NonNull
    public final TextView tvComplete;

    @NonNull
    public final TextView tvHint;

    @NonNull
    public final TextView tvTopic;

    @NonNull
    public final TextView tvType;

    @NonNull
    public final TextView tvUserAnswer;

    private ItemExamBinding(@NonNull ScrollView rootView, @NonNull ConstraintLayout clAnswer, @NonNull RecyclerView rvContent, @NonNull TextView tv01, @NonNull TextView tv02, @NonNull TextView tvAnswer, @NonNull TextView tvComplete, @NonNull TextView tvHint, @NonNull TextView tvTopic, @NonNull TextView tvType, @NonNull TextView tvUserAnswer) {
        this.rootView = rootView;
        this.clAnswer = clAnswer;
        this.rvContent = rvContent;
        this.tv01 = tv01;
        this.tv02 = tv02;
        this.tvAnswer = tvAnswer;
        this.tvComplete = tvComplete;
        this.tvHint = tvHint;
        this.tvTopic = tvTopic;
        this.tvType = tvType;
        this.tvUserAnswer = tvUserAnswer;
    }

    @NonNull
    public static ItemExamBinding bind(@NonNull View rootView) {
        int i = R.id.cl_answer;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.rv_content;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
            if (recyclerView != null) {
                i = R.id.tv_01;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_02;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_answer;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_complete;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_hint;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tv_topic;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        i = R.id.tv_type;
                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView7 != null) {
                                            i = R.id.tv_user_answer;
                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView8 != null) {
                                                return new ItemExamBinding((ScrollView) rootView, constraintLayout, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static ItemExamBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemExamBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_exam, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
