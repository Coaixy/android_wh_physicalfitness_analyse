package com.byazt.ax;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends AlertDialog {
    public String ix;
    public Context st;

    public st(Context context, String str) {
        super(context, i.mi(context, "tt_custom_dialog"));
        this.st = context == null ? jf.getContext() : context;
        this.ix = str;
    }

    private void st() {
        ((TextView) findViewById(2114387699)).setText(this.ix);
        findViewById(2114387755).setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ax.st.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                st.this.dismiss();
            }
        });
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.byazt.jm.eb.yq(getContext()));
        st();
    }
}
