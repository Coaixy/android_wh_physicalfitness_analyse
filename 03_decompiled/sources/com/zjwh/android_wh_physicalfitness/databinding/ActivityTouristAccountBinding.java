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
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.LeapInputField;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityTouristAccountBinding implements ViewBinding {

    @NonNull
    public final TitleBar bindingTouristAccountTitle;

    @NonNull
    public final LinearLayout femaleSelection;

    @NonNull
    public final TextView femaleText;

    @NonNull
    public final LinearLayout genderSelectionLayout;

    @NonNull
    public final ImageView icFemale;

    @NonNull
    public final ImageView icMale;

    @NonNull
    public final LeapInputField inputUserName;

    @NonNull
    public final LinearLayout maleSelection;

    @NonNull
    public final TextView maleText;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final Button touristChangeTv;

    @NonNull
    public final ImageView touristUserIv;

    @NonNull
    public final Button tvComplete;

    private ActivityTouristAccountBinding(@NonNull ConstraintLayout rootView, @NonNull TitleBar bindingTouristAccountTitle, @NonNull LinearLayout femaleSelection, @NonNull TextView femaleText, @NonNull LinearLayout genderSelectionLayout, @NonNull ImageView icFemale, @NonNull ImageView icMale, @NonNull LeapInputField inputUserName, @NonNull LinearLayout maleSelection, @NonNull TextView maleText, @NonNull Button touristChangeTv, @NonNull ImageView touristUserIv, @NonNull Button tvComplete) {
        this.rootView = rootView;
        this.bindingTouristAccountTitle = bindingTouristAccountTitle;
        this.femaleSelection = femaleSelection;
        this.femaleText = femaleText;
        this.genderSelectionLayout = genderSelectionLayout;
        this.icFemale = icFemale;
        this.icMale = icMale;
        this.inputUserName = inputUserName;
        this.maleSelection = maleSelection;
        this.maleText = maleText;
        this.touristChangeTv = touristChangeTv;
        this.touristUserIv = touristUserIv;
        this.tvComplete = tvComplete;
    }

    @NonNull
    public static ActivityTouristAccountBinding bind(@NonNull View rootView) {
        int i = R.id.binding_tourist_account_title;
        TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
        if (titleBar != null) {
            i = R.id.female_selection;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.female_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.gender_selection_layout;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout2 != null) {
                        i = R.id.ic_female;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView != null) {
                            i = R.id.ic_male;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView2 != null) {
                                i = R.id.input_user_name;
                                LeapInputField leapInputField = (LeapInputField) ViewBindings.findChildViewById(rootView, i);
                                if (leapInputField != null) {
                                    i = R.id.male_selection;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.male_text;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.tourist_change_tv;
                                            Button button = (Button) ViewBindings.findChildViewById(rootView, i);
                                            if (button != null) {
                                                i = R.id.tourist_user_iv;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView3 != null) {
                                                    i = R.id.tv_complete;
                                                    Button button2 = (Button) ViewBindings.findChildViewById(rootView, i);
                                                    if (button2 != null) {
                                                        return new ActivityTouristAccountBinding((ConstraintLayout) rootView, titleBar, linearLayout, textView, linearLayout2, imageView, imageView2, leapInputField, linearLayout3, textView2, button, imageView3, button2);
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
    public static ActivityTouristAccountBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityTouristAccountBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_tourist_account, parent, false);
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
