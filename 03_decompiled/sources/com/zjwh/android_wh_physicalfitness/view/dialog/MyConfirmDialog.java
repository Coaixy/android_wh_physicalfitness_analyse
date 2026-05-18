package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import com.alipay.sdk.widget.d;
import com.huawei.openalliance.ad.constant.br;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.dialog.MyConfirmDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0000J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0017J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0017J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010#J\u0018\u0010$\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010%J \u0010$\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010&\u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010%J\u001a\u0010$\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010#2\b\u0010\u0019\u001a\u0004\u0018\u00010%J\"\u0010$\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010%J\u0018\u0010'\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\b\u0010\u0019\u001a\u0004\u0018\u00010%J\u001a\u0010'\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010#2\b\u0010\u0019\u001a\u0004\u0018\u00010%J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!J\u0010\u0010)\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010#J\u0006\u0010+\u001a\u00020\u0014R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/MyConfirmDialog;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "lLayout_bg", "Landroid/widget/LinearLayout;", "linBtn", "tvMsg", "Landroid/widget/TextView;", "tvNeg", "tvPos", "tvTitle", "v_line1", "Landroid/view/View;", "v_line2", "builder", CommonNetImpl.CANCEL, "", br.b.C, "isShowing", "", "setCancelListener", br.f.s, "Landroid/content/DialogInterface$OnCancelListener;", "setCancelable", "setCanceledOnTouchOutside", "setDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "setMsg", "resId", "", "msg", "", "setNegative", "Landroid/view/View$OnClickListener;", "textColor", "setPositive", "content", d.f, "title", br.b.V, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MyConfirmDialog {

    @Nullable
    private Context context;

    @Nullable
    private AlertDialog dialog;

    @Nullable
    private LinearLayout lLayout_bg;

    @Nullable
    private LinearLayout linBtn;

    @Nullable
    private TextView tvMsg;

    @Nullable
    private TextView tvNeg;

    @Nullable
    private TextView tvPos;

    @Nullable
    private TextView tvTitle;

    @Nullable
    private View v_line1;

    @Nullable
    private View v_line2;

    public MyConfirmDialog(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setNegative$lambda$0(MyConfirmDialog this$0, View.OnClickListener onClickListener, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlertDialog alertDialog = this$0.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.dismiss();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPositive$lambda$1(MyConfirmDialog this$0, View.OnClickListener onClickListener, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlertDialog alertDialog = this$0.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.dismiss();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @NotNull
    public final MyConfirmDialog builder() {
        Context context = this.context;
        if (context != null) {
            View inflate = LayoutInflater.from(context).inflate(R.layout.view_confirm_dialog, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            View findViewById = inflate.findViewById(R.id.tv_title);
            Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
            this.tvTitle = (TextView) findViewById;
            View findViewById2 = inflate.findViewById(R.id.tv_msg);
            Intrinsics.checkNotNull(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
            this.tvMsg = (TextView) findViewById2;
            View findViewById3 = inflate.findViewById(R.id.tv_neg);
            Intrinsics.checkNotNull(findViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.tvNeg = (TextView) findViewById3;
            View findViewById4 = inflate.findViewById(R.id.tv_pos);
            Intrinsics.checkNotNull(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.tvPos = (TextView) findViewById4;
            this.v_line1 = inflate.findViewById(R.id.v_line_1);
            this.v_line2 = inflate.findViewById(R.id.v_line_2);
            View findViewById5 = inflate.findViewById(R.id.lin_btn);
            Intrinsics.checkNotNull(findViewById5, "null cannot be cast to non-null type android.widget.LinearLayout");
            this.linBtn = (LinearLayout) findViewById5;
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2);
            AlertDialog create = new AlertDialog.Builder(context2).create();
            this.dialog = create;
            Intrinsics.checkNotNull(create);
            create.setView(inflate);
        }
        return this;
    }

    public final void cancel() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            alertDialog.cancel();
        }
    }

    public final void dismiss() {
        AlertDialog alertDialog = this.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.dismiss();
    }

    public final boolean isShowing() {
        AlertDialog alertDialog = this.dialog;
        Intrinsics.checkNotNull(alertDialog);
        return alertDialog.isShowing();
    }

    @NotNull
    public final MyConfirmDialog setCancelListener(@Nullable DialogInterface.OnCancelListener listener) {
        AlertDialog alertDialog = this.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.setOnCancelListener(listener);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setCancelable(boolean cancel) {
        AlertDialog alertDialog = this.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.setCancelable(cancel);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setCanceledOnTouchOutside(boolean cancel) {
        AlertDialog alertDialog = this.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.setCanceledOnTouchOutside(cancel);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setDismissListener(@Nullable DialogInterface.OnDismissListener listener) {
        AlertDialog alertDialog = this.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.setOnDismissListener(listener);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setMsg(@Nullable String msg) {
        if (TextUtils.isEmpty(msg)) {
            return this;
        }
        TextView textView = this.tvMsg;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.tvMsg;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(msg);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setNegative(@Nullable String resId, @Nullable View.OnClickListener listener) {
        return setNegative(resId, -1, listener);
    }

    @NotNull
    public final MyConfirmDialog setPositive(int resId, @Nullable View.OnClickListener listener) {
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        return setPositive(context.getString(resId), listener);
    }

    @NotNull
    public final MyConfirmDialog setTitle(int resId) {
        TextView textView = this.tvTitle;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.tvTitle;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(resId);
        return this;
    }

    public final void show() {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isFinishing()) {
                return;
            }
        }
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            alertDialog.show();
            AlertDialog alertDialog2 = this.dialog;
            Intrinsics.checkNotNull(alertDialog2);
            Window window = alertDialog2.getWindow();
            Intrinsics.checkNotNull(window);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (DensityUtil.getScreenWidth() * 0.83d);
            attributes.height = -2;
            AlertDialog alertDialog3 = this.dialog;
            Intrinsics.checkNotNull(alertDialog3);
            Window window2 = alertDialog3.getWindow();
            Intrinsics.checkNotNull(window2);
            window2.setAttributes(attributes);
        }
    }

    @NotNull
    public final MyConfirmDialog setNegative(int resId, @Nullable View.OnClickListener listener) {
        return setNegative(resId, -1, listener);
    }

    @NotNull
    public final MyConfirmDialog setPositive(@Nullable String content, @Nullable final View.OnClickListener listener) {
        View view = this.v_line2;
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        TextView textView = this.tvPos;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.tvPos;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(content);
        TextView textView3 = this.tvPos;
        Intrinsics.checkNotNull(textView3);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: od0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MyConfirmDialog.setPositive$lambda$1(MyConfirmDialog.this, listener, view2);
            }
        });
        return this;
    }

    @NotNull
    public final MyConfirmDialog setNegative(int resId, int textColor, @Nullable View.OnClickListener listener) {
        Context context = this.context;
        Intrinsics.checkNotNull(context);
        return setNegative(context.getString(resId), textColor, listener);
    }

    @NotNull
    public final MyConfirmDialog setTitle(@Nullable String title) {
        TextView textView = this.tvTitle;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.tvTitle;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(title);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setMsg(int resId) {
        TextView textView = this.tvMsg;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        TextView textView2 = this.tvMsg;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(resId);
        return this;
    }

    @NotNull
    public final MyConfirmDialog setNegative(@Nullable String resId, int textColor, @Nullable final View.OnClickListener listener) {
        LinearLayout linearLayout = this.linBtn;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(0);
        View view = this.v_line1;
        Intrinsics.checkNotNull(view);
        view.setVisibility(0);
        TextView textView = this.tvNeg;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        if (textColor != -1) {
            TextView textView2 = this.tvNeg;
            Intrinsics.checkNotNull(textView2);
            Context context = this.context;
            Intrinsics.checkNotNull(context);
            textView2.setTextColor(ContextCompat.getColor(context, textColor));
        }
        TextView textView3 = this.tvNeg;
        Intrinsics.checkNotNull(textView3);
        textView3.setText(resId);
        TextView textView4 = this.tvNeg;
        Intrinsics.checkNotNull(textView4);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: pd0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MyConfirmDialog.setNegative$lambda$0(MyConfirmDialog.this, listener, view2);
            }
        });
        return this;
    }
}
