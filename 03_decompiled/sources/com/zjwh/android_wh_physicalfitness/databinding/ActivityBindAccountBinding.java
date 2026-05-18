package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityBindAccountBinding implements ViewBinding {

    @NonNull
    public final LeapInputField edtDepart;

    @NonNull
    public final LeapInputField edtName;

    @NonNull
    public final LeapInputField edtSchoolNum;

    @NonNull
    public final LinearLayout linInfo;

    @NonNull
    public final View mView;

    @NonNull
    public final RelativeLayout rlDepart;

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final TextView tvCampus;

    @NonNull
    public final TextViewDrawable tvClassName;

    @NonNull
    public final Button tvComplete;

    @NonNull
    public final TextViewDrawable tvEnterYear;

    @NonNull
    public final TextViewDrawable tvSex;

    private ActivityBindAccountBinding(@NonNull ScrollView rootView, @NonNull LeapInputField edtDepart, @NonNull LeapInputField edtName, @NonNull LeapInputField edtSchoolNum, @NonNull LinearLayout linInfo, @NonNull View mView, @NonNull RelativeLayout rlDepart, @NonNull TextView tvCampus, @NonNull TextViewDrawable tvClassName, @NonNull Button tvComplete, @NonNull TextViewDrawable tvEnterYear, @NonNull TextViewDrawable tvSex) {
        this.rootView = rootView;
        this.edtDepart = edtDepart;
        this.edtName = edtName;
        this.edtSchoolNum = edtSchoolNum;
        this.linInfo = linInfo;
        this.mView = mView;
        this.rlDepart = rlDepart;
        this.tvCampus = tvCampus;
        this.tvClassName = tvClassName;
        this.tvComplete = tvComplete;
        this.tvEnterYear = tvEnterYear;
        this.tvSex = tvSex;
    }

    @NonNull
    public static ActivityBindAccountBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.edt_depart;
        LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
        if (leapInputField != null) {
            i = R.id.edt_name;
            LeapInputField leapInputField2 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
            if (leapInputField2 != null) {
                i = R.id.edt_school_num;
                LeapInputField leapInputField3 = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                if (leapInputField3 != null) {
                    i = R.id.lin_info;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.mView))) != null) {
                        i = R.id.rl_depart;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                        if (relativeLayout != null) {
                            i = R.id.tv_campus;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tvClassName;
                                TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                if (textViewDrawable != null) {
                                    i = R.id.tv_complete;
                                    Button button = (Button) ViewBindings.findChildViewById(rootView, i);
                                    if (button != null) {
                                        i = R.id.tv_enter_year;
                                        TextViewDrawable textViewDrawable2 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                        if (textViewDrawable2 != null) {
                                            i = R.id.tv_sex;
                                            TextViewDrawable textViewDrawable3 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                            if (textViewDrawable3 != null) {
                                                return new ActivityBindAccountBinding((ScrollView) rootView, leapInputField, leapInputField2, leapInputField3, linearLayout, findChildViewById, relativeLayout, textView, textViewDrawable, button, textViewDrawable2, textViewDrawable3);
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
    public static ActivityBindAccountBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityBindAccountBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_bind_account, parent, false);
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
