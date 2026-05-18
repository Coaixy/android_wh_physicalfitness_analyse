package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogSportProgressBinding implements ViewBinding {

    @NonNull
    public final Guideline guideline2;

    @NonNull
    private final CardView rootView;

    @NonNull
    public final TextView tvNumber1;

    @NonNull
    public final TextView tvNumber2;

    @NonNull
    public final TextView tvNumberTitle1;

    @NonNull
    public final TextView tvNumberTitle2;

    @NonNull
    public final AppCompatTextView tvUiConfirm;

    @NonNull
    public final View vUiLine;

    @NonNull
    public final View viewLineH;

    private DialogSportProgressBinding(@NonNull CardView rootView, @NonNull Guideline guideline2, @NonNull TextView tvNumber1, @NonNull TextView tvNumber2, @NonNull TextView tvNumberTitle1, @NonNull TextView tvNumberTitle2, @NonNull AppCompatTextView tvUiConfirm, @NonNull View vUiLine, @NonNull View viewLineH) {
        this.rootView = rootView;
        this.guideline2 = guideline2;
        this.tvNumber1 = tvNumber1;
        this.tvNumber2 = tvNumber2;
        this.tvNumberTitle1 = tvNumberTitle1;
        this.tvNumberTitle2 = tvNumberTitle2;
        this.tvUiConfirm = tvUiConfirm;
        this.vUiLine = vUiLine;
        this.viewLineH = viewLineH;
    }

    @NonNull
    public static DialogSportProgressBinding bind(@NonNull View rootView) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.guideline2;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
        if (guideline != null) {
            i = R.id.tv_number_1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_number_2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_number_title1;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_number_title2;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv_ui_confirm;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                            if (appCompatTextView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_ui_line))) != null && (findChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.view_line_h))) != null) {
                                return new DialogSportProgressBinding((CardView) rootView, guideline, textView, textView2, textView3, textView4, appCompatTextView, findChildViewById, findChildViewById2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogSportProgressBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogSportProgressBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_sport_progress, parent, false);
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
