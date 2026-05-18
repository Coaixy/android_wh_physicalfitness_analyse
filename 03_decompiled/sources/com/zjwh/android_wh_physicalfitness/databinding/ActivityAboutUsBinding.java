package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAboutUsBinding implements ViewBinding {

    @NonNull
    public final Button btnLog;

    @NonNull
    public final LinearLayout debugView;

    @NonNull
    public final ImageView ivAboutUsLogo;

    @NonNull
    public final Button jumpBtn;

    @NonNull
    public final EditText jumpEdt;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvVersion;

    private ActivityAboutUsBinding(@NonNull LinearLayout rootView, @NonNull Button btnLog, @NonNull LinearLayout debugView, @NonNull ImageView ivAboutUsLogo, @NonNull Button jumpBtn, @NonNull EditText jumpEdt, @NonNull TextView tvVersion) {
        this.rootView = rootView;
        this.btnLog = btnLog;
        this.debugView = debugView;
        this.ivAboutUsLogo = ivAboutUsLogo;
        this.jumpBtn = jumpBtn;
        this.jumpEdt = jumpEdt;
        this.tvVersion = tvVersion;
    }

    @NonNull
    public static ActivityAboutUsBinding bind(@NonNull View rootView) {
        int i = R.id.btnLog;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.debug_view;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.iv_aboutUsLogo;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.jump_btn;
                    Button button2 = (Button) ViewBindings.findChildViewById(rootView, i);
                    if (button2 != null) {
                        i = R.id.jump_edt;
                        EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                        if (editText != null) {
                            i = R.id.tv_version;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                return new ActivityAboutUsBinding((LinearLayout) rootView, button, linearLayout, imageView, button2, editText, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAboutUsBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAboutUsBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_about_us, parent, false);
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
