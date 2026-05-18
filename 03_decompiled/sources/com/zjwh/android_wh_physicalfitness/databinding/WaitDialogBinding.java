package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class WaitDialogBinding implements ViewBinding {

    @NonNull
    private final CardView rootView;

    @NonNull
    public final SmartTextView tvWaitMessage;

    private WaitDialogBinding(@NonNull CardView rootView, @NonNull SmartTextView tvWaitMessage) {
        this.rootView = rootView;
        this.tvWaitMessage = tvWaitMessage;
    }

    @NonNull
    public static WaitDialogBinding bind(@NonNull View rootView) {
        int i = R.id.tv_wait_message;
        SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
        if (smartTextView != null) {
            return new WaitDialogBinding((CardView) rootView, smartTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static WaitDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static WaitDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.wait_dialog, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public CardView getRoot() {
        return this.rootView;
    }
}
