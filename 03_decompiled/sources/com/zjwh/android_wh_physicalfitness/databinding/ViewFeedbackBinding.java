package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewFeedbackBinding implements ViewBinding {

    @NonNull
    public final Button btnSubmit;

    @NonNull
    public final EditText edtFeedback;

    @NonNull
    public final RadioButton rBtnComplex;

    @NonNull
    public final RadioButton rBtnHard;

    @NonNull
    public final RadioButton rBtnOther;

    @NonNull
    public final RadioGroup rGroup;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvEdtNum;

    private ViewFeedbackBinding(@NonNull LinearLayout rootView, @NonNull Button btnSubmit, @NonNull EditText edtFeedback, @NonNull RadioButton rBtnComplex, @NonNull RadioButton rBtnHard, @NonNull RadioButton rBtnOther, @NonNull RadioGroup rGroup, @NonNull TextView tvEdtNum) {
        this.rootView = rootView;
        this.btnSubmit = btnSubmit;
        this.edtFeedback = edtFeedback;
        this.rBtnComplex = rBtnComplex;
        this.rBtnHard = rBtnHard;
        this.rBtnOther = rBtnOther;
        this.rGroup = rGroup;
        this.tvEdtNum = tvEdtNum;
    }

    @NonNull
    public static ViewFeedbackBinding bind(@NonNull View rootView) {
        int i = R.id.btnSubmit;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.edtFeedback;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.rBtnComplex;
                RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                if (radioButton != null) {
                    i = R.id.rBtnHard;
                    RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                    if (radioButton2 != null) {
                        i = R.id.rBtnOther;
                        RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(rootView, i);
                        if (radioButton3 != null) {
                            i = R.id.rGroup;
                            RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(rootView, i);
                            if (radioGroup != null) {
                                i = R.id.tvEdtNum;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    return new ViewFeedbackBinding((LinearLayout) rootView, button, editText, radioButton, radioButton2, radioButton3, radioGroup, textView);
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
    public static ViewFeedbackBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewFeedbackBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_feedback, parent, false);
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
