package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentMultiImageBinding implements ViewBinding {

    @NonNull
    public final Button categoryBtn;

    @NonNull
    public final RelativeLayout footer;

    @NonNull
    public final GridView grid;

    @NonNull
    public final Button preview;

    @NonNull
    private final RelativeLayout rootView;

    private FragmentMultiImageBinding(@NonNull RelativeLayout rootView, @NonNull Button categoryBtn, @NonNull RelativeLayout footer, @NonNull GridView grid, @NonNull Button preview) {
        this.rootView = rootView;
        this.categoryBtn = categoryBtn;
        this.footer = footer;
        this.grid = grid;
        this.preview = preview;
    }

    @NonNull
    public static FragmentMultiImageBinding bind(@NonNull View rootView) {
        int i = R.id.category_btn;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            i = R.id.footer;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.grid;
                GridView gridView = (GridView) ViewBindings.findChildViewById(rootView, i);
                if (gridView != null) {
                    i = R.id.preview;
                    Button button2 = (Button) ViewBindings.findChildViewById(rootView, i);
                    if (button2 != null) {
                        return new FragmentMultiImageBinding((RelativeLayout) rootView, button, relativeLayout, gridView, button2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentMultiImageBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentMultiImageBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_multi_image, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
