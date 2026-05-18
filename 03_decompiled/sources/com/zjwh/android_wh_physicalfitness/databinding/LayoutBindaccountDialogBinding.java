package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutBindaccountDialogBinding implements ViewBinding {

    @NonNull
    public final Button btnDgSubmit;

    @NonNull
    public final LinearLayout classLayout;

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final ConstraintLayout llBg;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvDgClass;

    @NonNull
    public final TextView tvDgDepart;

    @NonNull
    public final TextView tvDgEnterYear;

    @NonNull
    public final TextView tvDgName;

    @NonNull
    public final TextView tvDgSchool;

    @NonNull
    public final TextView tvDgSchoolNum;

    @NonNull
    public final TextView tvDgSex;

    private LayoutBindaccountDialogBinding(@NonNull ConstraintLayout rootView, @NonNull Button btnDgSubmit, @NonNull LinearLayout classLayout, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull ConstraintLayout llBg, @NonNull TextView tvDgClass, @NonNull TextView tvDgDepart, @NonNull TextView tvDgEnterYear, @NonNull TextView tvDgName, @NonNull TextView tvDgSchool, @NonNull TextView tvDgSchoolNum, @NonNull TextView tvDgSex) {
        this.rootView = rootView;
        this.btnDgSubmit = btnDgSubmit;
        this.classLayout = classLayout;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.llBg = llBg;
        this.tvDgClass = tvDgClass;
        this.tvDgDepart = tvDgDepart;
        this.tvDgEnterYear = tvDgEnterYear;
        this.tvDgName = tvDgName;
        this.tvDgSchool = tvDgSchool;
        this.tvDgSchoolNum = tvDgSchoolNum;
        this.tvDgSex = tvDgSex;
    }

    @NonNull
    public static LayoutBindaccountDialogBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.btn_dg_submit;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.classLayout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.dialog_close;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                    i = R.id.tv_dg_class;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_dg_depart;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tv_dg_enter_year;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.tv_dg_name;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    i = R.id.tv_dg_school;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView5 != null) {
                                        i = R.id.tv_dg_school_num;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView6 != null) {
                                            i = R.id.tv_dg_sex;
                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView7 != null) {
                                                return new LayoutBindaccountDialogBinding(constraintLayout, button, linearLayout, imageView, findChildViewById, constraintLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
    public static LayoutBindaccountDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutBindaccountDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_bindaccount_dialog, parent, false);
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
