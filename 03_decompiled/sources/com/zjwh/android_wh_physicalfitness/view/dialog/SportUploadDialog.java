package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AnimationUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SportUploadDialog {
    public static final int DIALOG_STYLE_ERROR = 2;
    public static final int DIALOG_STYLE_ERROR_UPLOAD = 1;
    public static final int DIALOG_STYLE_LOADING = 0;
    private Context context;
    private BottomSheetDialog dialog;
    private ViewStub errorStub;
    private ViewStub errorUploadStub;
    private View errorUploadView;
    private View errorView;
    private View.OnClickListener jumpClickListener;
    private View loadingView;
    private View.OnClickListener uploadClickListener;

    public SportUploadDialog(Context context) {
        this.context = context;
    }

    public SportUploadDialog builder() {
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.sport_loading_dialog, (ViewGroup) null);
        ViewStub viewStub = (ViewStub) inflate.findViewById(R.id.loadingView);
        this.errorStub = (ViewStub) inflate.findViewById(R.id.errorView);
        this.errorUploadStub = (ViewStub) inflate.findViewById(R.id.errorUploadView);
        this.loadingView = viewStub.inflate();
        this.loadingView.findViewById(R.id.ivLoading).startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.loading));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.context);
        this.dialog = bottomSheetDialog;
        bottomSheetDialog.setContentView(inflate);
        this.dialog.setCancelable(false);
        this.dialog.setCanceledOnTouchOutside(false);
        return this;
    }

    public void dismiss() {
        this.dialog.dismiss();
    }

    public boolean isShowing() {
        return this.dialog.isShowing();
    }

    public SportUploadDialog setJumpClickListener(View.OnClickListener jumpClickListener) {
        this.jumpClickListener = jumpClickListener;
        return this;
    }

    public SportUploadDialog setUploadClickListenter(View.OnClickListener uploadClickListener) {
        this.uploadClickListener = uploadClickListener;
        return this;
    }

    public void showErrorUploadView() {
        ViewStub viewStub;
        if (this.loadingView == null || (viewStub = this.errorUploadStub) == null) {
            throw new NullPointerException("must do builder() first!");
        }
        if (this.errorUploadView == null) {
            View inflate = viewStub.inflate();
            this.errorUploadView = inflate;
            inflate.findViewById(R.id.btnUpload).setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportUploadDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (SportUploadDialog.this.uploadClickListener != null) {
                        SportUploadDialog.this.uploadClickListener.onClick(v);
                    }
                    SportUploadDialog.this.dialog.dismiss();
                }
            });
        }
        this.errorUploadView.setVisibility(0);
        this.loadingView.setVisibility(8);
        View view = this.errorView;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.dialog.isShowing()) {
            return;
        }
        this.dialog.show();
    }

    public void showErrorView() {
        ViewStub viewStub;
        if (this.loadingView == null || (viewStub = this.errorStub) == null) {
            throw new NullPointerException("must do builder() first!");
        }
        if (this.errorView == null) {
            View inflate = viewStub.inflate();
            this.errorView = inflate;
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.SportUploadDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (SportUploadDialog.this.jumpClickListener != null) {
                        SportUploadDialog.this.jumpClickListener.onClick(v);
                    }
                    SportUploadDialog.this.dialog.dismiss();
                }
            });
        }
        this.errorView.setVisibility(0);
        this.loadingView.setVisibility(8);
        View view = this.errorUploadView;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.dialog.isShowing()) {
            return;
        }
        this.dialog.show();
    }

    public void showLoadingView() {
        View view = this.loadingView;
        if (view == null) {
            throw new NullPointerException("must do builder() first!");
        }
        view.setVisibility(0);
        View view2 = this.errorUploadView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.errorView;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (this.dialog.isShowing()) {
            return;
        }
        this.dialog.show();
    }
}
