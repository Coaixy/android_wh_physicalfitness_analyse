package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LayoutAggrementDialogBinding implements ViewBinding {

    @NonNull
    public final LinearLayout agreementOth;

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final NestedScrollView messageContainer;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvAgree;

    @NonNull
    public final TextView tvMessage;

    @NonNull
    public final TextView tvRefuse;

    @NonNull
    public final TextView tvTip;

    @NonNull
    public final TextView tvTip2;

    @NonNull
    public final TextView tvTitle;

    private LayoutAggrementDialogBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout agreementOth, @NonNull View dialogGrabber, @NonNull NestedScrollView messageContainer, @NonNull TextView tvAgree, @NonNull TextView tvMessage, @NonNull TextView tvRefuse, @NonNull TextView tvTip, @NonNull TextView tvTip2, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.agreementOth = agreementOth;
        this.dialogGrabber = dialogGrabber;
        this.messageContainer = messageContainer;
        this.tvAgree = tvAgree;
        this.tvMessage = tvMessage;
        this.tvRefuse = tvRefuse;
        this.tvTip = tvTip;
        this.tvTip2 = tvTip2;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static LayoutAggrementDialogBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.agreement_oth;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.dialog_grabber))) != null) {
            i = R.id.message_container;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
            if (nestedScrollView != null) {
                i = R.id.tvAgree;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_message;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tvRefuse;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.tv_tip;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.tv_tip2;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.tvTitle;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        return new LayoutAggrementDialogBinding((ConstraintLayout) rootView, linearLayout, findChildViewById, nestedScrollView, textView, textView2, textView3, textView4, textView5, textView6);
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
    public static LayoutAggrementDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LayoutAggrementDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_aggrement_dialog, parent, false);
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
