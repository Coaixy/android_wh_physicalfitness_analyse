package com.byazt.ax;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e extends AlertDialog {
    public String ix;
    public st k;
    public boolean l;
    public Context st;

    public interface st {
        void ix(String str);

        void st(String str);
    }

    public e(Context context, String str) {
        super(context, i.mi(context, "tt_dialog_full"));
        this.st = context;
        this.ix = str;
        this.l = TextUtils.isEmpty(str);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        st stVar = this.k;
        if (stVar == null) {
            return;
        }
        stVar.ix(this.ix);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        if (this.st == null) {
            this.st = jf.getContext();
        }
        st();
    }

    private View ix() {
        LinearLayout linearLayout = new LinearLayout(this.st);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-16777216);
        linearLayout.setGravity(17);
        TextView textView = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        textView.setLayoutParams(layoutParams2);
        textView.setText("您要访问的网站存在风险");
        textView.setTextColor(-1);
        textView.setTextSize(20.0f);
        linearLayout.addView(textView);
        int l = tp.l(this.st, 10.0f) * 2;
        TextView textView2 = new TextView(this.st);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = l;
        layoutParams3.gravity = 17;
        textView2.setLayoutParams(layoutParams3);
        textView2.setText("继续访问可能导致个人隐私泄漏、账号被盗用等危害");
        textView2.setTextColor(-1);
        textView2.setTextSize(15.0f);
        linearLayout.addView(textView2);
        int l2 = tp.l(this.st, 25.0f);
        int l3 = tp.l(this.st, 8.0f);
        if (!this.l) {
            Button button = new Button(this.st);
            button.setBackgroundColor(-7829368);
            button.setText("继续访问");
            button.setTextColor(-1);
            button.setPadding(l2, l3, l2, l3);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(tp.l(this.st, 230.0f), -2);
            layoutParams4.topMargin = l;
            layoutParams4.gravity = 17;
            button.setLayoutParams(layoutParams4);
            button.setTextSize(25.0f);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    e.this.dismiss();
                    if (e.this.k == null) {
                        return;
                    }
                    e.this.k.st(e.this.ix);
                }
            });
            linearLayout.addView(button);
        }
        Button button2 = new Button(this.st);
        button2.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(tp.l(this.st, 230.0f), -2);
        layoutParams5.topMargin = l;
        layoutParams5.gravity = 17;
        button2.setLayoutParams(layoutParams5);
        button2.setText("返回安全链接");
        button2.setTextColor(-1);
        button2.setTextSize(25.0f);
        button2.setTypeface(null, 1);
        button2.setPadding(l2, l3, l2, l3);
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                e.this.dismiss();
                if (e.this.k == null) {
                    return;
                }
                e.this.k.ix(e.this.ix);
            }
        });
        linearLayout.addView(button2);
        linearLayout.setLayoutParams(layoutParams);
        return linearLayout;
    }

    private void st() {
        setContentView(ix());
    }

    public void st(st stVar) {
        this.k = stVar;
    }
}
