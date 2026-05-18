package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.config.Constant;
import com.zjwh.android_wh_physicalfitness.entity.request.QCompleteUserInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class BindAccountDialog {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Button btn_dg_submit;
    private Context context;
    private Dialog dialog;
    private ImageView iv_dg_cancel;
    private View mClassLayout;
    private TextView mTvClass;
    private TextView tv_dg_depart;
    private TextView tv_dg_enter_year;
    private TextView tv_dg_name;
    private TextView tv_dg_school;
    private TextView tv_dg_school_num;
    private TextView tv_dg_sex;
    private QCompleteUserInfo ui;

    public BindAccountDialog(Context context, QCompleteUserInfo ui) {
        this.context = context;
        this.ui = ui;
    }

    private void setLayout() {
        QCompleteUserInfo qCompleteUserInfo = this.ui;
        if (qCompleteUserInfo != null) {
            this.tv_dg_school.setText(qCompleteUserInfo.getCampusName());
            this.tv_dg_depart.setText(this.ui.getDepart());
            this.tv_dg_name.setText(this.ui.getName());
            this.tv_dg_sex.setText(this.ui.getGender() == Constant.getFemale() ? R.string.sex_female : R.string.sex_male);
            this.tv_dg_school_num.setText(this.ui.getCampusId());
            this.tv_dg_enter_year.setText(String.valueOf(this.ui.getEnrollmentYear()));
            if (TextUtils.isEmpty(this.ui.getGradeClass())) {
                this.mClassLayout.setVisibility(8);
            } else {
                this.mTvClass.setText(this.ui.getGradeClass());
                this.mClassLayout.setVisibility(0);
            }
        }
        this.iv_dg_cancel.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.BindAccountDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                BindAccountDialog.this.dismiss();
            }
        });
    }

    public BindAccountDialog builder() {
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.layout_bindaccount_dialog, (ViewGroup) null);
        this.tv_dg_school = (TextView) inflate.findViewById(R.id.tv_dg_school);
        this.tv_dg_school_num = (TextView) inflate.findViewById(R.id.tv_dg_school_num);
        this.tv_dg_depart = (TextView) inflate.findViewById(R.id.tv_dg_depart);
        this.tv_dg_name = (TextView) inflate.findViewById(R.id.tv_dg_name);
        this.tv_dg_sex = (TextView) inflate.findViewById(R.id.tv_dg_sex);
        this.tv_dg_enter_year = (TextView) inflate.findViewById(R.id.tv_dg_enter_year);
        this.btn_dg_submit = (Button) inflate.findViewById(R.id.btn_dg_submit);
        this.iv_dg_cancel = (ImageView) inflate.findViewById(R.id.dialog_close);
        this.mClassLayout = inflate.findViewById(R.id.classLayout);
        this.mTvClass = (TextView) inflate.findViewById(R.id.tv_dg_class);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.context, R.style.BaseDialogTheme);
        this.dialog = bottomSheetDialog;
        bottomSheetDialog.setContentView(inflate);
        Window window = this.dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        window.setGravity(attributes.gravity);
        window.setAttributes(attributes);
        this.dialog.setCancelable(false);
        this.dialog.setCanceledOnTouchOutside(false);
        return this;
    }

    public void dismiss() {
        Dialog dialog = this.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.dialog.cancel();
    }

    public void setEnable(boolean enable) {
        if (enable) {
            this.btn_dg_submit.setEnabled(true);
            this.btn_dg_submit.setText(R.string.finish_bind);
            this.iv_dg_cancel.setEnabled(true);
        } else {
            this.btn_dg_submit.setEnabled(false);
            this.btn_dg_submit.setText(R.string.optioning);
            this.iv_dg_cancel.setEnabled(false);
        }
    }

    public void setSubmitClick(View.OnClickListener listener) {
        if (listener != null) {
            this.btn_dg_submit.setOnClickListener(listener);
        }
    }

    public void show() {
        setLayout();
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.show();
        }
    }
}
