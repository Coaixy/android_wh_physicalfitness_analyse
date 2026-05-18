package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.zjwh.android_wh_physicalfitness.R;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class UpdateDialogJava {
    private WeakReference<Context> context;
    private Dialog dialog;
    private LinearLayout lLayout_bg;
    private LinearLayout linBtn;
    private ProgressBar pbPercent;
    private RelativeLayout relLoad;
    private TextView tvAppSize;
    private TextView tvMsg;
    private TextView tvNeg;
    private TextView tvPercent;
    private TextView tvPos;
    private TextView tvTitle;

    public UpdateDialogJava(Context context) {
        this.context = new WeakReference<>(context);
    }

    public UpdateDialogJava builder() {
        View inflate = LayoutInflater.from(this.context.get()).inflate(R.layout.view_update_dialog, (ViewGroup) null);
        this.lLayout_bg = (LinearLayout) inflate.findViewById(R.id.lLayout_bg);
        this.tvTitle = (TextView) inflate.findViewById(R.id.tv_title);
        this.tvMsg = (TextView) inflate.findViewById(R.id.tv_msg);
        this.tvAppSize = (TextView) inflate.findViewById(R.id.tv_size);
        this.tvPercent = (TextView) inflate.findViewById(R.id.tv_percent);
        this.pbPercent = (ProgressBar) inflate.findViewById(R.id.pb_percent);
        this.tvNeg = (TextView) inflate.findViewById(R.id.tv_neg);
        this.tvPos = (TextView) inflate.findViewById(R.id.tv_pos);
        this.relLoad = (RelativeLayout) inflate.findViewById(R.id.rel_load);
        this.linBtn = (LinearLayout) inflate.findViewById(R.id.lin_btn);
        Dialog dialog = new Dialog(this.context.get(), R.style.AlertDialogStyle);
        this.dialog = dialog;
        dialog.setContentView(inflate);
        this.dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialogJava.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog2) {
                if (UpdateDialogJava.this.lLayout_bg != null) {
                    UpdateDialogJava.this.lLayout_bg.removeAllViews();
                }
            }
        });
        return this;
    }

    public void cancel() {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public Dialog getDialog() {
        return this.dialog;
    }

    public UpdateDialogJava setCancelable(boolean cancel) {
        this.dialog.setCancelable(cancel);
        return this;
    }

    public UpdateDialogJava setCanceledOnTouchOutside(boolean cancel) {
        this.dialog.setCanceledOnTouchOutside(cancel);
        return this;
    }

    public UpdateDialogJava setLoad(String appSize) {
        this.relLoad.setVisibility(0);
        this.tvAppSize.setVisibility(0);
        this.tvPercent.setVisibility(0);
        this.tvAppSize.setText(String.format("%s %s", this.context.get().getString(R.string.app_name), appSize));
        this.tvPercent.setText(String.format(this.context.get().getString(R.string.loading), 0));
        return this;
    }

    public UpdateDialogJava setMsg(String msg) {
        this.tvMsg.setVisibility(0);
        this.tvMsg.setText(msg);
        return this;
    }

    public UpdateDialogJava setNegative(int resId, final View.OnClickListener listener) {
        this.linBtn.setVisibility(0);
        this.tvNeg.setVisibility(0);
        this.tvNeg.setText(resId);
        this.tvNeg.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialogJava.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                View.OnClickListener onClickListener = listener;
                if (onClickListener != null) {
                    onClickListener.onClick(v);
                }
                UpdateDialogJava.this.dialog.dismiss();
            }
        });
        return this;
    }

    public void setPercent(int percent) {
        this.pbPercent.setProgress(percent);
        if (percent < 100) {
            this.tvPercent.setText(String.format(this.context.get().getString(R.string.loading), Integer.valueOf(percent)));
        } else {
            this.tvPercent.setText(R.string.load_complete);
        }
    }

    public UpdateDialogJava setPositive(int resId, final View.OnClickListener listener) {
        this.tvPos.setVisibility(0);
        this.tvPos.setText(resId);
        this.tvPos.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialogJava.5
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                listener.onClick(v);
            }
        });
        return this;
    }

    public UpdateDialogJava setTitle(int resId) {
        this.tvTitle.setVisibility(0);
        this.tvTitle.setText(resId);
        return this;
    }

    public UpdateDialogJava setMsg(int resId) {
        this.tvMsg.setVisibility(0);
        this.tvMsg.setText(resId);
        return this;
    }

    public UpdateDialogJava setTitle(String title) {
        this.tvTitle.setVisibility(0);
        this.tvTitle.setText(title);
        return this;
    }

    public UpdateDialogJava setPositive(String content, final View.OnClickListener listener) {
        this.tvPos.setVisibility(0);
        this.tvPos.setText(content);
        this.tvPos.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialogJava.6
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                listener.onClick(v);
                UpdateDialogJava.this.dialog.dismiss();
            }
        });
        return this;
    }

    public UpdateDialogJava setNegative(int resId, int textColor, final View.OnClickListener listener) {
        this.linBtn.setVisibility(0);
        this.tvNeg.setTextColor(ContextCompat.getColor(this.context.get(), textColor));
        this.tvNeg.setVisibility(0);
        this.tvNeg.setText(resId);
        this.tvNeg.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialogJava.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                View.OnClickListener onClickListener = listener;
                if (onClickListener != null) {
                    onClickListener.onClick(v);
                }
                UpdateDialogJava.this.dialog.dismiss();
            }
        });
        return this;
    }

    public UpdateDialogJava setNegative(String resId, int textColor, final View.OnClickListener listener) {
        this.linBtn.setVisibility(0);
        this.tvNeg.setTextColor(ContextCompat.getColor(this.context.get(), textColor));
        this.tvNeg.setBackgroundResource(R.drawable.shape_dialog_detail_bg);
        this.tvNeg.setVisibility(0);
        this.tvNeg.setText(resId);
        this.tvNeg.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialogJava.4
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                listener.onClick(v);
            }
        });
        return this;
    }
}
