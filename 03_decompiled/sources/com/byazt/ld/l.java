package com.byazt.ld;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.ka.TTDislikeCommentLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 879, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends Dialog {
    public EditText eb;
    public final List<com.byazt.mi.st> ix;
    public com.byazt.mi.ix k;
    public com.byazt.su.ix l;
    public TTDislikeCommentLayout st;

    public l(Context context, com.byazt.su.ix ixVar) {
        super(context);
        this.ix = new ArrayList();
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.l = ixVar;
    }

    private void eb() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setAttributes(attributes);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        l();
        super.dismiss();
        com.byazt.mi.ix ixVar = this.k;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.byazt.jm.k.st(getContext()));
        TTDislikeCommentLayout tTDislikeCommentLayout = (TTDislikeCommentLayout) findViewById(2047279090);
        this.st = tTDislikeCommentLayout;
        st(tTDislikeCommentLayout);
        eb();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        ix();
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 80;
        window.setAttributes(attributes);
    }

    private void st(View view) {
        EditText editText = (EditText) view.findViewById(2047279085);
        this.eb = editText;
        st(editText);
        final TextView textView = (TextView) view.findViewById(2047279086);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ld.l.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String obj = l.this.eb.getText().toString();
                if (obj.length() <= 0 || obj.isEmpty()) {
                    return;
                }
                Iterator it = l.this.ix.iterator();
                while (it.hasNext()) {
                    if (((com.byazt.mi.st) it.next()).st(obj, l.this)) {
                        return;
                    }
                }
                com.byazt.su.l lVar = new com.byazt.su.l("0:00", obj);
                com.byazt.pep.st.st().st(l.this.l, lVar);
                l.this.k.st(0, lVar);
                l.this.dismiss();
            }
        });
        ((ImageView) view.findViewById(2047279088)).setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ld.l.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                l.this.dismiss();
            }
        });
        final TextView textView2 = (TextView) findViewById(2047279084);
        this.eb.addTextChangedListener(new TextWatcher() { // from class: com.byazt.ld.l.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int round = Math.round(charSequence.length());
                textView2.setText(String.valueOf(round));
                if (round > 0) {
                    textView.setTextColor(-16777216);
                    textView.setClickable(true);
                } else {
                    textView.setTextColor(-7829368);
                    textView.setClickable(false);
                }
            }
        });
    }

    public void ix() {
        EditText editText;
        TTDislikeCommentLayout tTDislikeCommentLayout = this.st;
        if (tTDislikeCommentLayout == null || (editText = (EditText) tTDislikeCommentLayout.findViewById(2047279085)) == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.st.getWindowToken(), 0);
        }
        editText.clearFocus();
    }

    public String k() {
        EditText editText = this.eb;
        return editText != null ? editText.getText().toString() : "";
    }

    public void l() {
        EditText editText;
        InputMethodManager inputMethodManager;
        TTDislikeCommentLayout tTDislikeCommentLayout = this.st;
        if (tTDislikeCommentLayout == null || (editText = (EditText) tTDislikeCommentLayout.findViewById(2047279085)) == null || (inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.st.getWindowToken(), 0);
    }

    public static void st(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.byazt.ld.l.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    int type = Character.getType(charSequence.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(500)});
    }

    public void st(com.byazt.mi.st stVar) {
        this.ix.add(stVar);
    }

    public void st(com.byazt.su.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        this.l = ixVar;
    }

    public void st() {
        EditText editText;
        TTDislikeCommentLayout tTDislikeCommentLayout = this.st;
        if (tTDislikeCommentLayout == null || (editText = (EditText) tTDislikeCommentLayout.findViewById(2047279085)) == null) {
            return;
        }
        editText.setText((CharSequence) null);
    }

    public void st(com.byazt.mi.ix ixVar) {
        this.k = ixVar;
    }
}
