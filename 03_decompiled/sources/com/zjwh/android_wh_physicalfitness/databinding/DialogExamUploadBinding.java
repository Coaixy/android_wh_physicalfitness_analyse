package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogExamUploadBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout clContent;

    @NonNull
    public final ImageView ivTitle;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView tv02;

    @NonNull
    public final TextView tvLeft;

    @NonNull
    public final View tvLine;

    @NonNull
    public final View tvLine2;

    @NonNull
    public final TextView tvRight;

    @NonNull
    public final TextView tvScore;

    @NonNull
    public final TextView tvState;

    @NonNull
    public final TextView tvTitle;

    private DialogExamUploadBinding(@NonNull RelativeLayout rootView, @NonNull ConstraintLayout clContent, @NonNull ImageView ivTitle, @NonNull TextView tv02, @NonNull TextView tvLeft, @NonNull View tvLine, @NonNull View tvLine2, @NonNull TextView tvRight, @NonNull TextView tvScore, @NonNull TextView tvState, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.clContent = clContent;
        this.ivTitle = ivTitle;
        this.tv02 = tv02;
        this.tvLeft = tvLeft;
        this.tvLine = tvLine;
        this.tvLine2 = tvLine2;
        this.tvRight = tvRight;
        this.tvScore = tvScore;
        this.tvState = tvState;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static DialogExamUploadBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.cl_content;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.iv_title;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tv_02;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_left;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.tv_line))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.tv_line2))) != null) {
                        i = R.id.tv_right;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_score;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_state;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tv_title;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        return new DialogExamUploadBinding((RelativeLayout) rootView, constraintLayout, imageView, textView, textView2, findChildViewById, findChildViewById2, textView3, textView4, textView5, textView6);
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
    public static DialogExamUploadBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogExamUploadBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_exam_upload, parent, false);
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
