package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class LoadMoreFooterBinding implements ViewBinding {

    @NonNull
    public final ViewStub endViewstub;

    @NonNull
    public final ViewStub loadingViewstub;

    @NonNull
    public final ViewStub networkErrorViewstub;

    @NonNull
    public final ViewStub normalViewstub;

    @NonNull
    private final LinearLayout rootView;

    private LoadMoreFooterBinding(@NonNull LinearLayout rootView, @NonNull ViewStub endViewstub, @NonNull ViewStub loadingViewstub, @NonNull ViewStub networkErrorViewstub, @NonNull ViewStub normalViewstub) {
        this.rootView = rootView;
        this.endViewstub = endViewstub;
        this.loadingViewstub = loadingViewstub;
        this.networkErrorViewstub = networkErrorViewstub;
        this.normalViewstub = normalViewstub;
    }

    @NonNull
    public static LoadMoreFooterBinding bind(@NonNull View rootView) {
        int i = R.id.end_viewstub;
        ViewStub viewStub = (ViewStub) ViewBindings.findChildViewById(rootView, i);
        if (viewStub != null) {
            i = R.id.loading_viewstub;
            ViewStub viewStub2 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
            if (viewStub2 != null) {
                i = R.id.network_error_viewstub;
                ViewStub viewStub3 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
                if (viewStub3 != null) {
                    i = R.id.normal_viewstub;
                    ViewStub viewStub4 = (ViewStub) ViewBindings.findChildViewById(rootView, i);
                    if (viewStub4 != null) {
                        return new LoadMoreFooterBinding((LinearLayout) rootView, viewStub, viewStub2, viewStub3, viewStub4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static LoadMoreFooterBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static LoadMoreFooterBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.load_more_footer, parent, false);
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
