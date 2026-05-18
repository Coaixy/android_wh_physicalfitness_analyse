package com.byazt.syp;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.lkz.ix;
import com.byazt.qjk.DownloadModel;
import com.byazt.suh.t;

@com.byazt.od.st(st = {0, 1, 760, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements t {
    @Override // com.byazt.suh.t
    public Dialog ix(@NonNull com.byazt.lkz.ix ixVar) {
        return st(ixVar);
    }

    @Override // com.byazt.suh.t
    public void st(int i, @Nullable Context context, DownloadModel downloadModel, String str, Drawable drawable, int i2) {
        Toast.makeText(context, str, 0).show();
    }

    private static Dialog st(final com.byazt.lkz.ix ixVar) {
        if (ixVar == null) {
            return null;
        }
        AlertDialog show = new AlertDialog.Builder(ixVar.st).setTitle(ixVar.ix).setMessage(ixVar.l).setPositiveButton(ixVar.k, new DialogInterface.OnClickListener() { // from class: com.byazt.syp.st.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ix.InterfaceC0206ix interfaceC0206ix = com.byazt.lkz.ix.this.dm;
                if (interfaceC0206ix != null) {
                    interfaceC0206ix.st(dialogInterface);
                }
            }
        }).setNegativeButton(ixVar.eb, new DialogInterface.OnClickListener() { // from class: com.byazt.syp.st.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ix.InterfaceC0206ix interfaceC0206ix = com.byazt.lkz.ix.this.dm;
                if (interfaceC0206ix != null) {
                    interfaceC0206ix.ix(dialogInterface);
                }
            }
        }).show();
        show.setCanceledOnTouchOutside(ixVar.re);
        show.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byazt.syp.st.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                ix.InterfaceC0206ix interfaceC0206ix = com.byazt.lkz.ix.this.dm;
                if (interfaceC0206ix != null) {
                    interfaceC0206ix.l(dialogInterface);
                }
            }
        });
        Drawable drawable = ixVar.mi;
        if (drawable != null) {
            show.setIcon(drawable);
        }
        return show;
    }
}
