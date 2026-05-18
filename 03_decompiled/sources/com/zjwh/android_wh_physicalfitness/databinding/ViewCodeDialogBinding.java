package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.CountdownView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewCodeDialogBinding implements ViewBinding {

    @NonNull
    public final CountdownView cvSafeCountdown;

    @NonNull
    public final AppCompatEditText etSafeCode;

    @NonNull
    private final LinearLayout rootView;

    private ViewCodeDialogBinding(@NonNull LinearLayout rootView, @NonNull CountdownView cvSafeCountdown, @NonNull AppCompatEditText etSafeCode) {
        this.rootView = rootView;
        this.cvSafeCountdown = cvSafeCountdown;
        this.etSafeCode = etSafeCode;
    }

    @NonNull
    public static ViewCodeDialogBinding bind(@NonNull View rootView) {
        int i = R.id.cv_safe_countdown;
        CountdownView countdownView = (CountdownView) ViewBindings.findChildViewById(rootView, i);
        if (countdownView != null) {
            i = R.id.et_safe_code;
            AppCompatEditText appCompatEditText = (AppCompatEditText) ViewBindings.findChildViewById(rootView, i);
            if (appCompatEditText != null) {
                return new ViewCodeDialogBinding((LinearLayout) rootView, countdownView, appCompatEditText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewCodeDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewCodeDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_code_dialog, parent, false);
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
