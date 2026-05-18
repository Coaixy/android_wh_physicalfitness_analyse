package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public final class DialogBottomTipBinding implements ViewBinding {

    @NonNull
    public final LinearLayout agreementOth;

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final TextView dialogMessage;

    @NonNull
    public final TextView dialogTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView titleIcon;

    @NonNull
    public final TextView tvUiCancel;

    @NonNull
    public final TextView tvUiConfirm;

    private DialogBottomTipBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout agreementOth, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull TextView dialogMessage, @NonNull TextView dialogTitle, @NonNull TextView titleIcon, @NonNull TextView tvUiCancel, @NonNull TextView tvUiConfirm) {
        this.rootView = rootView;
        this.agreementOth = agreementOth;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.dialogMessage = dialogMessage;
        this.dialogTitle = dialogTitle;
        this.titleIcon = titleIcon;
        this.tvUiCancel = tvUiCancel;
        this.tvUiConfirm = tvUiConfirm;
    }

    @NonNull
    public static DialogBottomTipBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.agreement_oth;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
                i = R.id.dialog_message;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.dialog_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.title_icon;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_ui_cancel;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_ui_confirm;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    return new DialogBottomTipBinding((ConstraintLayout) rootView, linearLayout, imageView, findChildViewById, textView, textView2, textView3, textView4, textView5);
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
    public static DialogBottomTipBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogBottomTipBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_bottom_tip, parent, false);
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
