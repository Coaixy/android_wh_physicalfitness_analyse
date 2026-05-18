package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SportLoadingErrorUploadBinding implements ViewBinding {

    @NonNull
    public final Button btnUpload;

    @NonNull
    private final LinearLayout rootView;

    private SportLoadingErrorUploadBinding(@NonNull LinearLayout rootView, @NonNull Button btnUpload) {
        this.rootView = rootView;
        this.btnUpload = btnUpload;
    }

    @NonNull
    public static SportLoadingErrorUploadBinding bind(@NonNull View rootView) {
        int i = R.id.btnUpload;
        Button button = (Button) ViewBindings.findChildViewById(rootView, i);
        if (button != null) {
            return new SportLoadingErrorUploadBinding((LinearLayout) rootView, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static SportLoadingErrorUploadBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static SportLoadingErrorUploadBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.sport_loading_error_upload, parent, false);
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
