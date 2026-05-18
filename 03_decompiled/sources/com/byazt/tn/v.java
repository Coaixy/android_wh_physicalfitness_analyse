package com.byazt.tn;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import com.byazt.ax.m;
import com.byazt.hd.i;
import com.byazt.iv.mi;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 290, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {

    @com.byazt.od.st(st = {0, 1, 290, 810})
    public static class st implements DialogInterface {
        private st() {
        }

        @Override // android.content.DialogInterface
        public void cancel() {
        }

        @Override // android.content.DialogInterface
        public void dismiss() {
        }
    }

    private static AlertDialog st(Activity activity, final com.byazt.tn.st stVar) {
        return new com.byazt.ax.m(activity).st(stVar.st).ix(stVar.ix).l(stVar.l).k(stVar.k).st(stVar.eb).st(new m.st() { // from class: com.byazt.tn.v.2
            @Override // com.byazt.ax.m.st
            public void onClickNo(Dialog dialog) {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.ix(dialog);
                }
            }

            @Override // com.byazt.ax.m.st
            public void onClickYes(Dialog dialog) {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.st(dialog);
                }
            }
        }).st(new DialogInterface.OnCancelListener() { // from class: com.byazt.tn.v.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.l(dialogInterface);
                }
            }
        });
    }

    public static void st(WeakReference<Context> weakReference, boolean z, final com.byazt.tn.st stVar) {
        mi.st stVar2 = new mi.st() { // from class: com.byazt.tn.v.3
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.ix(new st());
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.st(new st());
                }
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.l(new st());
                }
            }
        };
        if (z) {
            com.byazt.iv.mi.st(weakReference.get(), String.valueOf(stVar.hashCode()), stVar.st, stVar.ix, stVar.l, stVar.k, stVar2);
        } else {
            com.byazt.iv.mi.st(weakReference.get(), String.valueOf(stVar.hashCode()), stVar.st, stVar.ix, stVar2);
        }
    }

    public static AlertDialog st(Activity activity, boolean z, com.byazt.tn.st stVar) {
        if (z) {
            AlertDialog st2 = st(activity, stVar);
            if (activity != null && !activity.isFinishing()) {
                st2.show();
            }
            return st2;
        }
        return st(activity, i.mi(activity, "Theme.Dialog.TTDownload"), stVar);
    }

    private static AlertDialog st(Activity activity, int i, final com.byazt.tn.st stVar) {
        AlertDialog.Builder onCancelListener = new AlertDialog.Builder(activity, i).setTitle(stVar.st).setMessage(stVar.ix).setPositiveButton(stVar.l, new DialogInterface.OnClickListener() { // from class: com.byazt.tn.v.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.st(dialogInterface);
                }
            }
        }).setNegativeButton(stVar.k, new DialogInterface.OnClickListener() { // from class: com.byazt.tn.v.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.ix(dialogInterface);
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byazt.tn.v.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                ix ixVar = com.byazt.tn.st.this.re;
                if (ixVar != null) {
                    ixVar.l(dialogInterface);
                }
            }
        });
        Drawable drawable = stVar.eb;
        if (drawable != null) {
            onCancelListener.setIcon(drawable);
        }
        AlertDialog create = onCancelListener.create();
        if (activity != null && !activity.isFinishing()) {
            create.show();
        }
        return create;
    }
}
