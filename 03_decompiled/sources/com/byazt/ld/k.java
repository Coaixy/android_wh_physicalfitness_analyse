package com.byazt.ld;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.byazt.ka.TTDislikeLayout;
import com.byazt.ka.TTDislikeScrollListView;
import com.byazt.ld.eb;
import com.byazt.uj.re;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 879, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends Dialog {
    public TextView eb;
    public TTDislikeLayout ix;
    public boolean k;
    public final com.byazt.su.ix l;
    public final boolean mi;
    public st re;
    public com.byazt.mi.l st;

    public k(Context context, com.byazt.su.ix ixVar, st stVar) {
        super(context);
        this.k = false;
        getWindow().addFlags(1024);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.l = ixVar;
        this.mi = ixVar != null ? ixVar.ix() : false;
        this.re = stVar;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        com.byazt.mi.l lVar = this.st;
        if (lVar == null || this.k) {
            return;
        }
        lVar.l();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(com.byazt.jm.k.st(getContext(), this.mi), st());
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        ix();
        l();
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.k = false;
            com.byazt.mi.l lVar = this.st;
            if (lVar != null) {
                lVar.ix();
            }
        } catch (Exception unused) {
        }
    }

    private void ix() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setDimAmount(0.34f);
        }
    }

    private void l() {
        TTDislikeLayout tTDislikeLayout = (TTDislikeLayout) findViewById(2047279103);
        this.ix = tTDislikeLayout;
        st(tTDislikeLayout);
    }

    public void st(com.byazt.mi.l lVar) {
        this.st = lVar;
    }

    public ViewGroup.LayoutParams st() {
        return new ViewGroup.LayoutParams(com.byazt.pep.st.ix().st(getContext(), 345.0f), -2);
    }

    public void st(com.byazt.su.ix ixVar) {
        TTDislikeLayout tTDislikeLayout;
        if (ixVar == null || (tTDislikeLayout = this.ix) == null) {
            return;
        }
        TTDislikeScrollListView tTDislikeScrollListView = (TTDislikeScrollListView) tTDislikeLayout.findViewById(2047279097);
        eb ebVar = (eb) tTDislikeScrollListView.getAdapter();
        if (ebVar != null) {
            tTDislikeScrollListView.setDislikeController(new com.byazt.pep.ix(ixVar));
            ebVar.st(ixVar.st());
        }
    }

    private void st(View view) {
        if (view == null) {
            return;
        }
        if (!this.mi) {
            TextView textView = (TextView) view.findViewById(2047279095);
            this.eb = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ld.k.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (k.this.st != null) {
                        k.this.st.st();
                    }
                    k.this.dismiss();
                }
            });
        }
        TTDislikeScrollListView tTDislikeScrollListView = (TTDislikeScrollListView) view.findViewById(2047279097);
        tTDislikeScrollListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.byazt.ld.k.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                try {
                    re reVar = k.this.l.st().get(i);
                    if (k.this.mi && "99:1".equals(reVar.st())) {
                        return;
                    }
                    if (k.this.st != null) {
                        k.this.st.st(i, reVar);
                        k.this.k = true;
                    }
                    k.this.dismiss();
                } catch (Throwable unused) {
                }
            }
        });
        com.byazt.su.ix ixVar = this.l;
        eb ebVar = new eb(getContext(), ixVar == null ? new ArrayList<>(0) : ixVar.st(), this.mi, this.re);
        ebVar.st(new eb.st() { // from class: com.byazt.ld.k.3
            @Override // com.byazt.ld.eb.st
            public void st(int i, re reVar) {
                if (k.this.st != null) {
                    k.this.st.st(i, reVar);
                    k.this.k = true;
                }
                k.this.dismiss();
                com.byazt.pep.st.st().st(k.this.l, reVar);
            }
        });
        tTDislikeScrollListView.setAdapter((ListAdapter) ebVar);
        com.byazt.su.ix ixVar2 = this.l;
        if (ixVar2 != null) {
            tTDislikeScrollListView.setDislikeController(new com.byazt.pep.ix(ixVar2));
        }
    }

    public void st(String str) {
        TextView textView = this.eb;
        if (textView != null) {
            textView.setText(str);
        }
    }
}
