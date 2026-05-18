package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySchoolNumBackBinding implements ViewBinding {

    @NonNull
    public final Button btnSubmit;

    @NonNull
    public final EditText etName;

    @NonNull
    public final EditText etPhoneNum;

    @NonNull
    public final EditText etSchoolNum;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final ImageView rightArrow9;

    @NonNull
    public final RelativeLayout rlSubmit;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvSchool;

    private ActivitySchoolNumBackBinding(@NonNull LinearLayout rootView, @NonNull Button btnSubmit, @NonNull EditText etName, @NonNull EditText etPhoneNum, @NonNull EditText etSchoolNum, @NonNull RecyclerView recyclerView, @NonNull ImageView rightArrow9, @NonNull RelativeLayout rlSubmit, @NonNull TextView tvSchool) {
        this.rootView = rootView;
        this.btnSubmit = btnSubmit;
        this.etName = etName;
        this.etPhoneNum = etPhoneNum;
        this.etSchoolNum = etSchoolNum;
        this.recyclerView = recyclerView;
        this.rightArrow9 = rightArrow9;
        this.rlSubmit = rlSubmit;
        this.tvSchool = tvSchool;
    }

    @NonNull
    public static ActivitySchoolNumBackBinding bind(@NonNull View rootView) {
        int i = R.id.btn_submit;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.et_name;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.et_phone_num;
                EditText editText2 = (EditText) ViewBindings.findChildViewById(rootView, i);
                if (editText2 != null) {
                    i = R.id.et_school_num;
                    EditText editText3 = (EditText) ViewBindings.findChildViewById(rootView, i);
                    if (editText3 != null) {
                        i = R.id.recyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.right_arrow9;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.rl_submit;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                if (relativeLayout != null) {
                                    i = R.id.tv_school;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        return new ActivitySchoolNumBackBinding((LinearLayout) rootView, button, editText, editText2, editText3, recyclerView, imageView, relativeLayout, textView);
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
    public static ActivitySchoolNumBackBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySchoolNumBackBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_school_num_back, parent, false);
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
