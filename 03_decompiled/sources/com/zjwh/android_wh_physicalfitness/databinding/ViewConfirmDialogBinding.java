package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewConfirmDialogBinding implements ViewBinding {

    @NonNull
    public final LinearLayout linBtn;

    @NonNull
    public final LinearLayout llUiContainer;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final TextView tvMsg;

    @NonNull
    public final SmartTextView tvNeg;

    @NonNull
    public final AppCompatTextView tvPos;

    @NonNull
    public final SmartTextView tvTitle;

    @NonNull
    public final View vLine1;

    @NonNull
    public final View vLine2;

    private ViewConfirmDialogBinding(@NonNull CardView rootView, @NonNull LinearLayout linBtn, @NonNull LinearLayout llUiContainer, @NonNull TextView tvMsg, @NonNull SmartTextView tvNeg, @NonNull AppCompatTextView tvPos, @NonNull SmartTextView tvTitle, @NonNull View vLine1, @NonNull View vLine2) {
        this.rootView = rootView;
        this.linBtn = linBtn;
        this.llUiContainer = llUiContainer;
        this.tvMsg = tvMsg;
        this.tvNeg = tvNeg;
        this.tvPos = tvPos;
        this.tvTitle = tvTitle;
        this.vLine1 = vLine1;
        this.vLine2 = vLine2;
    }

    @NonNull
    public static ViewConfirmDialogBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.lin_btn;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.ll_ui_container;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.tv_msg;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_neg;
                    SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                    if (smartTextView != null) {
                        i = R.id.tv_pos;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView != null) {
                            i = R.id.tv_title;
                            SmartTextView smartTextView2 = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
                            if (smartTextView2 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_line_1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.v_line_2))) != null) {
                                return new ViewConfirmDialogBinding((CardView) rootView, linearLayout, linearLayout2, textView, smartTextView, appCompatTextView, smartTextView2, findChildViewById, findChildViewById2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewConfirmDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewConfirmDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_confirm_dialog, parent, false);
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
