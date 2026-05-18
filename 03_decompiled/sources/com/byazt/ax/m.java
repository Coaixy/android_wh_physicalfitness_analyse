package com.byazt.ax;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.iv.tp;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m extends AlertDialog {
    public String dm;
    public Context eb;
    public TextView ix;
    public Button k;
    public Button l;
    public String lg;
    public Drawable m;
    public String mi;
    public String re;
    public TextView st;
    public st v;

    public interface st {
        void onClickNo(Dialog dialog);

        void onClickYes(Dialog dialog);
    }

    public m(Context context) {
        super(context, i.mi(context, "tt_custom_dialog"));
        this.eb = context;
    }

    private void ix() {
        TextView textView = this.st;
        if (textView != null) {
            textView.setText(this.re);
            Drawable drawable = this.m;
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = this.m.getIntrinsicHeight();
                int l = tp.l(this.eb, 45.0f);
                if (intrinsicWidth > l || intrinsicWidth < l) {
                    intrinsicWidth = l;
                }
                if (intrinsicHeight > l || intrinsicHeight < l) {
                    intrinsicHeight = l;
                }
                this.m.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.st.setCompoundDrawables(this.m, null, null, null);
                this.st.setCompoundDrawablePadding(tp.l(this.eb, 10.0f));
            }
        }
        TextView textView2 = this.ix;
        if (textView2 != null) {
            textView2.setText(this.mi);
        }
        Button button = this.l;
        if (button != null) {
            button.setText(this.dm);
        }
        Button button2 = this.k;
        if (button2 != null) {
            button2.setText(this.lg);
        }
    }

    public m k(String str) {
        this.lg = str;
        return this;
    }

    public m l(String str) {
        this.dm = str;
        return this;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.byazt.jm.eb.sp(this.eb));
        setCanceledOnTouchOutside(true);
        st();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        ix();
    }

    private void st() {
        this.st = (TextView) findViewById(2114387852);
        this.ix = (TextView) findViewById(2114387654);
        this.l = (Button) findViewById(2114387751);
        this.k = (Button) findViewById(2114387889);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.m.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                m.this.dismiss();
                if (m.this.v != null) {
                    m.this.v.onClickYes(m.this);
                }
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.m.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                m.this.dismiss();
                if (m.this.v != null) {
                    m.this.v.onClickNo(m.this);
                }
            }
        });
    }

    public m st(String str) {
        this.re = str;
        return this;
    }

    public m st(Drawable drawable) {
        this.m = drawable;
        return this;
    }

    public m st(st stVar) {
        this.v = stVar;
        return this;
    }

    public m st(DialogInterface.OnCancelListener onCancelListener) {
        setOnCancelListener(onCancelListener);
        return this;
    }

    public m ix(String str) {
        this.mi = str;
        return this;
    }
}
