package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AiSportPermissionDialogBinding implements ViewBinding {

    @NonNull
    public final LinearLayout llUiContainer;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final AppCompatTextView tvMessageMessage;

    @NonNull
    public final SmartTextView tvUiCancel;

    @NonNull
    public final AppCompatTextView tvUiConfirm;

    @NonNull
    public final SmartTextView tvUiTitle;

    @NonNull
    public final View vUiLine;

    private AiSportPermissionDialogBinding(@NonNull CardView rootView, @NonNull LinearLayout llUiContainer, @NonNull AppCompatTextView tvMessageMessage, @NonNull SmartTextView tvUiCancel, @NonNull AppCompatTextView tvUiConfirm, @NonNull SmartTextView tvUiTitle, @NonNull View vUiLine) {
        this.rootView = rootView;
        this.llUiContainer = llUiContainer;
        this.tvMessageMessage = tvMessageMessage;
        this.tvUiCancel = tvUiCancel;
        this.tvUiConfirm = tvUiConfirm;
        this.tvUiTitle = tvUiTitle;
        this.vUiLine = vUiLine;
    }

    @NonNull
    public static AiSportPermissionDialogBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.ll_ui_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.tv_message_message;
            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
            if (appCompatTextView != null) {
                i = R.id.tv_ui_cancel;
                SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                if (smartTextView != null) {
                    i = R.id.tv_ui_confirm;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                    if (appCompatTextView2 != null) {
                        i = R.id.tv_ui_title;
                        SmartTextView smartTextView2 = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                        if (smartTextView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_ui_line))) != null) {
                            return new AiSportPermissionDialogBinding((CardView) rootView, linearLayout, appCompatTextView, smartTextView, appCompatTextView2, smartTextView2, findChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static AiSportPermissionDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static AiSportPermissionDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.ai_sport_permission_dialog, parent, false);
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
