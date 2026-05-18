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

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogAlipayFaceCertifyQueryBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvAlipayQueryBodyNormal;

    @NonNull
    public final TextView tvAlipayQueryCountdown;

    @NonNull
    public final TextView tvAlipayQuerySubHint;

    @NonNull
    public final TextView tvAlipayQuerySubRed;

    @NonNull
    public final TextView tvAlipayQueryUrgentLine;

    private DialogAlipayFaceCertifyQueryBinding(@NonNull LinearLayout rootView, @NonNull TextView tvAlipayQueryBodyNormal, @NonNull TextView tvAlipayQueryCountdown, @NonNull TextView tvAlipayQuerySubHint, @NonNull TextView tvAlipayQuerySubRed, @NonNull TextView tvAlipayQueryUrgentLine) {
        this.rootView = rootView;
        this.tvAlipayQueryBodyNormal = tvAlipayQueryBodyNormal;
        this.tvAlipayQueryCountdown = tvAlipayQueryCountdown;
        this.tvAlipayQuerySubHint = tvAlipayQuerySubHint;
        this.tvAlipayQuerySubRed = tvAlipayQuerySubRed;
        this.tvAlipayQueryUrgentLine = tvAlipayQueryUrgentLine;
    }

    @NonNull
    public static DialogAlipayFaceCertifyQueryBinding bind(@NonNull View rootView) {
        int i = R.id.tv_alipay_query_body_normal;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.tv_alipay_query_countdown;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.tv_alipay_query_sub_hint;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.tv_alipay_query_sub_red;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView4 != null) {
                        i = R.id.tv_alipay_query_urgent_line;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView5 != null) {
                            return new DialogAlipayFaceCertifyQueryBinding((LinearLayout) rootView, textView, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogAlipayFaceCertifyQueryBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogAlipayFaceCertifyQueryBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_alipay_face_certify_query, parent, false);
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
