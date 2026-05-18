package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ActionPickerDialog {
    private Context context;
    private Dialog dialog;
    private int dialogHeight;
    private Display display;
    private OnItemSelectedListener itemSelectedListener;
    private ScrollerNumberPicker snpYear;
    private TextView tvCancel;
    private TextView tvSure;
    private TextView tvTitle;
    private ArrayList<String> yearData = null;
    private int firstPos = 0;
    private int firstIndex = 0;

    public interface OnItemSelectedListener {
        void onItemSelected(int firstPos);
    }

    public ActionPickerDialog(Context context) {
        this.dialogHeight = 500;
        this.context = context;
        this.display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        this.dialogHeight = (int) (r5.getHeight() * 0.32d);
    }

    public ActionPickerDialog builder() {
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.view_action_picker, (ViewGroup) null);
        inflate.setMinimumWidth(this.display.getWidth());
        this.tvTitle = (TextView) inflate.findViewById(R.id.txt_title);
        this.snpYear = (ScrollerNumberPicker) inflate.findViewById(R.id.snp_year);
        this.tvSure = (TextView) inflate.findViewById(R.id.tv_sure);
        this.tvCancel = (TextView) inflate.findViewById(R.id.tv_cancel);
        this.tvTitle.setHeight((int) (this.dialogHeight * 0.19d));
        Dialog dialog = new Dialog(this.context, R.style.ActionSheetDialogStyle2);
        this.dialog = dialog;
        dialog.setContentView(inflate);
        Window window = this.dialog.getWindow();
        window.setGravity(83);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = this.dialogHeight;
        window.setAttributes(attributes);
        this.snpYear.setOnSelectListener(new ScrollerNumberPicker.OnSelectListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionPickerDialog.1
            @Override // com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.OnSelectListener
            public void endSelect(int id, String text) {
                ActionPickerDialog.this.firstPos = id;
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.OnSelectListener
            public void selecting(int id, String text) {
            }
        });
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionPickerDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ActionPickerDialog.this.dialog.dismiss();
            }
        });
        return this;
    }

    public ActionPickerDialog setCancelable(boolean cancel) {
        this.dialog.setCancelable(cancel);
        return this;
    }

    public ActionPickerDialog setCanceledOnTouchOutside(boolean cancel) {
        this.dialog.setCanceledOnTouchOutside(cancel);
        return this;
    }

    public ActionPickerDialog setData(ArrayList<String> yearData) {
        this.yearData = yearData;
        return this;
    }

    public ActionPickerDialog setDefaultIndex(String firstData) {
        if (this.yearData != null && !TextUtils.isEmpty(firstData)) {
            int indexOf = this.yearData.indexOf(firstData);
            this.firstIndex = indexOf;
            this.firstPos = indexOf;
            if (indexOf < 0) {
                this.firstIndex = 0;
            }
        }
        return this;
    }

    public ActionPickerDialog setOnItemSelectedListener(OnItemSelectedListener itemSelectedListener) {
        this.itemSelectedListener = itemSelectedListener;
        return this;
    }

    public ActionPickerDialog setTitle(int resId) {
        this.tvTitle.setVisibility(0);
        this.tvTitle.setText(resId);
        return this;
    }

    public void show() {
        this.snpYear.setData(this.yearData);
        this.snpYear.setDefault(this.firstIndex);
        if (this.itemSelectedListener != null) {
            this.tvSure.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionPickerDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ActionPickerDialog.this.itemSelectedListener.onItemSelected(ActionPickerDialog.this.firstPos);
                    ActionPickerDialog.this.dialog.dismiss();
                }
            });
        }
        this.dialog.show();
    }
}
