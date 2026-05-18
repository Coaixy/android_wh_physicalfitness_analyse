package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.CircleDoneSuccessView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutToastSuccessBinding implements ViewBinding {

    @NonNull
    public final LinearLayout linToastRoot;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final CircleDoneSuccessView toastSuccess;

    @NonNull
    public final TextView tvToast;

    private LayoutToastSuccessBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout linToastRoot, @NonNull CircleDoneSuccessView toastSuccess, @NonNull TextView tvToast) {
        this.rootView = rootView;
        this.linToastRoot = linToastRoot;
        this.toastSuccess = toastSuccess;
        this.tvToast = tvToast;
    }

    @NonNull
    public static LayoutToastSuccessBinding bind(@NonNull View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        int i = R.id.toast_success;
        CircleDoneSuccessView circleDoneSuccessView = (CircleDoneSuccessView) ViewBindings.findChildViewById(rootView, i);
        if (circleDoneSuccessView != null) {
            i = R.id.tv_toast;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new LayoutToastSuccessBinding(linearLayout, linearLayout, circleDoneSuccessView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutToastSuccessBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutToastSuccessBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_toast_success, parent, false);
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
