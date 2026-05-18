package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.common.util.DensityUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ActionItemDialog {
    private Context context;
    private BottomSheetDialog dialog;
    private int height;
    private LinearLayout lLayout_content;
    private View.OnClickListener onCancelListener;
    private DialogInterface.OnDismissListener onDismissListener;
    private View.OnClickListener onListenerCancel;
    private ScrollView sLayout_content;
    private List<SheetItem> sheetItemList;
    private TextView tvCancel;
    private TextView tvTitle;
    private boolean useCustomWidth = false;
    private float widthRatio = 0.8f;

    public interface OnSheetItemClickListener {
        void onClick(int which);
    }

    public class SheetItem {
        SheetItemColor color;
        OnSheetItemClickListener itemClickListener;
        String name;

        public SheetItem(String name, SheetItemColor color, OnSheetItemClickListener itemClickListener) {
            this.name = name;
            this.color = color;
            this.itemClickListener = itemClickListener;
        }
    }

    public enum SheetItemColor {
        Blue(R.color.color_module_3),
        Red(R.color.color_warning),
        Green(R.color.color_primary),
        Black(R.color.color_primary);

        private int name;

        SheetItemColor(int name) {
            this.name = name;
        }

        public int getName() {
            return this.name;
        }

        public void setName(int name) {
            this.name = name;
        }
    }

    public ActionItemDialog(Context context) {
        this.context = context;
        this.height = (int) context.getResources().getDimension(R.dimen.dp_56);
    }

    private void cacheAd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissCall() {
        View.OnClickListener onClickListener = this.onListenerCancel;
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnFinishClickListener$1(View.OnClickListener onClickListener, View view) {
        cacheAd();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        this.dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnListenerCancel$0(DialogInterface dialogInterface) {
        dismissCall();
    }

    private void setSheetItems() {
        List<SheetItem> list = this.sheetItemList;
        if (list == null || list.size() <= 0) {
            return;
        }
        int size = this.sheetItemList.size();
        if (size >= 7) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.sLayout_content.getLayoutParams();
            layoutParams.height = DensityUtil.getScreenHeight() / 2;
            this.sLayout_content.setLayoutParams(layoutParams);
        }
        for (final int i = 1; i <= size; i++) {
            SheetItem sheetItem = this.sheetItemList.get(i - 1);
            String str = sheetItem.name;
            SheetItemColor sheetItemColor = sheetItem.color;
            final OnSheetItemClickListener onSheetItemClickListener = sheetItem.itemClickListener;
            TextView textView = new TextView(this.context);
            textView.setText(str);
            textView.setTextSize(16.0f);
            textView.setGravity(17);
            if (sheetItemColor == null) {
                textView.setTextColor(ContextCompat.getColor(this.context, R.color.color_primary));
            } else {
                textView.setTextColor(ContextCompat.getColor(this.context, sheetItemColor.getName()));
            }
            textView.setLayoutParams(new LinearLayout.LayoutParams(-1, this.height));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.6
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    OnSheetItemClickListener onSheetItemClickListener2 = onSheetItemClickListener;
                    if (onSheetItemClickListener2 != null) {
                        onSheetItemClickListener2.onClick(i);
                    }
                    ActionItemDialog.this.dialog.dismiss();
                }
            });
            View view = new View(this.context);
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            view.setBackgroundColor(ContextCompat.getColor(this.context, R.color.color_card_2));
            this.lLayout_content.addView(view);
            this.lLayout_content.addView(textView);
        }
    }

    public ActionItemDialog addSheetItem(String strItem, SheetItemColor color, OnSheetItemClickListener listener) {
        if (this.sheetItemList == null) {
            this.sheetItemList = new ArrayList();
        }
        this.sheetItemList.add(new SheetItem(strItem, color, listener));
        return this;
    }

    public ActionItemDialog builder() {
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.view_action_item, (ViewGroup) null);
        inflate.setMinimumWidth((int) (DensityUtil.getScreenWidth() * this.widthRatio));
        this.sLayout_content = (ScrollView) inflate.findViewById(R.id.sLayout_content);
        this.lLayout_content = (LinearLayout) inflate.findViewById(R.id.lLayout_content);
        this.tvTitle = (TextView) inflate.findViewById(R.id.tv_title);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_cancel);
        this.tvCancel = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ActionItemDialog.this.dialog.dismiss();
                ActionItemDialog.this.dismissCall();
                if (ActionItemDialog.this.onCancelListener != null) {
                    ActionItemDialog.this.onCancelListener.onClick(v);
                }
            }
        });
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this.context, R.style.BaseDialog);
        this.dialog = bottomSheetDialog;
        bottomSheetDialog.setContentView(inflate);
        Window window = this.dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            if (this.useCustomWidth) {
                int screenWidth = (int) (DensityUtil.getScreenWidth() * this.widthRatio);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = screenWidth;
                window.setAttributes(attributes);
            }
        }
        if (window != null) {
            window.getDecorView().getViewTreeObserver().addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.2
                @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                public void onWindowAttached() {
                }

                @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                public void onWindowDetached() {
                    ActionItemDialog.this.onCancelListener = null;
                    ActionItemDialog.this.onDismissListener = null;
                    ActionItemDialog.this.dialog = null;
                    if (ActionItemDialog.this.sheetItemList != null) {
                        Iterator it = ActionItemDialog.this.sheetItemList.iterator();
                        while (it.hasNext()) {
                            ((SheetItem) it.next()).itemClickListener = null;
                        }
                        ActionItemDialog.this.sheetItemList.clear();
                    }
                }
            });
        }
        return this;
    }

    public void dismiss() {
        this.dialog.dismiss();
    }

    public ActionItemDialog setCancelable(boolean cancel) {
        this.dialog.setCancelable(cancel);
        return this;
    }

    public ActionItemDialog setCanceledOnTouchOutside(boolean cancel) {
        this.dialog.setCanceledOnTouchOutside(cancel);
        return this;
    }

    public ActionItemDialog setCustomWidth(float widthRatio) {
        this.useCustomWidth = true;
        this.widthRatio = Math.max(0.1f, Math.min(1.0f, widthRatio));
        return this;
    }

    public ActionItemDialog setOnCancelListener(View.OnClickListener onCancelListener) {
        this.onCancelListener = onCancelListener;
        this.dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                if (ActionItemDialog.this.onCancelListener != null) {
                    ActionItemDialog.this.onCancelListener.onClick(null);
                }
            }
        });
        return this;
    }

    public ActionItemDialog setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
        this.dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.5
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                if (ActionItemDialog.this.onDismissListener != null) {
                    ActionItemDialog.this.onDismissListener.onDismiss(dialog);
                }
            }
        });
        return this;
    }

    public ActionItemDialog setOnFinishClickListener(final View.OnClickListener onCancelListener) {
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: o0000O0O
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionItemDialog.this.lambda$setOnFinishClickListener$1(onCancelListener, view);
            }
        });
        this.tvCancel.setText("结束运动");
        return this;
    }

    public void setOnListenerCancel(View.OnClickListener onListenerCancel) {
        this.onListenerCancel = onListenerCancel;
        this.dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o0000O0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ActionItemDialog.this.lambda$setOnListenerCancel$0(dialogInterface);
            }
        });
    }

    public ActionItemDialog setTitle(String title) {
        this.tvTitle.setText(title);
        this.tvTitle.setVisibility(0);
        return this;
    }

    public void show() {
        setSheetItems();
        this.dialog.show();
    }

    public ActionItemDialog useLayoutMargins() {
        this.useCustomWidth = false;
        return this;
    }

    public ActionItemDialog setTitle(int resId) {
        this.tvTitle.setText(this.context.getText(resId));
        this.tvTitle.setVisibility(0);
        return this;
    }

    public ActionItemDialog setTitle(SpannableString sp) {
        if (sp.length() - 8 >= 0 && sp.toString().contains("隐私政策")) {
            sp.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.3
                @Override // android.text.style.ClickableSpan
                public void onClick(@NonNull View widget) {
                    WebViewActivity.INSTANCE.start(Utils.scanForActivity(ActionItemDialog.this.context), ActionItemDialog.this.context.getString(R.string.secret_url));
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NonNull TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setColor(ContextCompat.getColor(ActionItemDialog.this.context, R.color.sport_green_cyan));
                    ds.setUnderlineText(false);
                    ds.clearShadowLayer();
                }
            }, sp.length() - 8, sp.length(), 34);
        }
        this.tvTitle.setText(sp);
        this.tvTitle.setVisibility(0);
        this.tvTitle.setMovementMethod(LinkMovementMethod.getInstance());
        return this;
    }
}
