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
public final class DialogBottomSelectBinding implements ViewBinding {

    @NonNull
    public final LinearLayout agreementOth;

    @NonNull
    public final ImageView dialogClose;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvContent;

    @NonNull
    public final TextView tvSecret;

    @NonNull
    public final TextView tvUiCancel;

    @NonNull
    public final TextView tvUiConfirm;

    private DialogBottomSelectBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout agreementOth, @NonNull ImageView dialogClose, @NonNull View dialogGrabber, @NonNull TextView tvContent, @NonNull TextView tvSecret, @NonNull TextView tvUiCancel, @NonNull TextView tvUiConfirm) {
        this.rootView = rootView;
        this.agreementOth = agreementOth;
        this.dialogClose = dialogClose;
        this.dialogGrabber = dialogGrabber;
        this.tvContent = tvContent;
        this.tvSecret = tvSecret;
        this.tvUiCancel = tvUiCancel;
        this.tvUiConfirm = tvUiConfirm;
    }

    @NonNull
    public static DialogBottomSelectBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.agreement_oth;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
                i = R.id.tv_content;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_secret;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_ui_cancel;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_ui_confirm;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                return new DialogBottomSelectBinding((ConstraintLayout) rootView, linearLayout, imageView, findChildViewById, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogBottomSelectBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogBottomSelectBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_bottom_select, parent, false);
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
