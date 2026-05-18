package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ProgressDrag;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AiActivityAiSportExplainChild2Binding implements ViewBinding {

    @NonNull
    public final ImageView ivCutterLeft;

    @NonNull
    public final ImageView ivCutterRight;

    @NonNull
    public final ConstraintLayout menuParent;

    @NonNull
    public final ProgressDrag pdCount;

    @NonNull
    public final ProgressDrag pdTime;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvCount;

    @NonNull
    public final TextView tvMin;

    @NonNull
    public final TextView tvMode1;

    @NonNull
    public final TextView tvMode2;

    @NonNull
    public final TextView tvMode3;

    @NonNull
    public final TextView tvUnlimited;

    @NonNull
    public final View vMode1;

    @NonNull
    public final View vMode2;

    @NonNull
    public final View vMode3;

    private AiActivityAiSportExplainChild2Binding(@NonNull ConstraintLayout rootView, @NonNull ImageView ivCutterLeft, @NonNull ImageView ivCutterRight, @NonNull ConstraintLayout menuParent, @NonNull ProgressDrag pdCount, @NonNull ProgressDrag pdTime, @NonNull TextView tvCount, @NonNull TextView tvMin, @NonNull TextView tvMode1, @NonNull TextView tvMode2, @NonNull TextView tvMode3, @NonNull TextView tvUnlimited, @NonNull View vMode1, @NonNull View vMode2, @NonNull View vMode3) {
        this.rootView = rootView;
        this.ivCutterLeft = ivCutterLeft;
        this.ivCutterRight = ivCutterRight;
        this.menuParent = menuParent;
        this.pdCount = pdCount;
        this.pdTime = pdTime;
        this.tvCount = tvCount;
        this.tvMin = tvMin;
        this.tvMode1 = tvMode1;
        this.tvMode2 = tvMode2;
        this.tvMode3 = tvMode3;
        this.tvUnlimited = tvUnlimited;
        this.vMode1 = vMode1;
        this.vMode2 = vMode2;
        this.vMode3 = vMode3;
    }

    @NonNull
    public static AiActivityAiSportExplainChild2Binding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        int i = R.id.ivCutterLeft;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ivCutterRight;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.menuParent;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                if (constraintLayout != null) {
                    i = R.id.pdCount;
                    ProgressDrag progressDrag = (ProgressDrag) ViewBindings.findChildViewById(rootView, i);
                    if (progressDrag != null) {
                        i = R.id.pdTime;
                        ProgressDrag progressDrag2 = (ProgressDrag) ViewBindings.findChildViewById(rootView, i);
                        if (progressDrag2 != null) {
                            i = R.id.tvCount;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tvMin;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tvMode1;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tvMode2;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tvMode3;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tvUnlimited;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.vMode1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.vMode2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(rootView, (i = R.id.vMode3))) != null) {
                                                    return new AiActivityAiSportExplainChild2Binding((ConstraintLayout) rootView, imageView, imageView2, constraintLayout, progressDrag, progressDrag2, textView, textView2, textView3, textView4, textView5, textView6, findChildViewById, findChildViewById2, findChildViewById3);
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
    public static AiActivityAiSportExplainChild2Binding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AiActivityAiSportExplainChild2Binding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.ai_activity_ai_sport_explain_child2, parent, false);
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
