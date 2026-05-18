package com.byazt.frg;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.byazt.gxl.sl;
import com.byazt.gxl.t;

@com.byazt.od.st(st = {0, 1, 948, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends com.byazt.gxl.ix {
    public AlertDialog.Builder st;

    @com.byazt.od.st(st = {0, 1, 948, 230})
    /* renamed from: com.byazt.frg.st$st, reason: collision with other inner class name */
    public static class C0153st implements sl {
        public AlertDialog st;

        public C0153st(AlertDialog.Builder builder) {
            if (builder != null) {
                this.st = builder.show();
            }
        }

        @Override // com.byazt.gxl.sl
        public boolean ix() {
            AlertDialog alertDialog = this.st;
            if (alertDialog != null) {
                return alertDialog.isShowing();
            }
            return false;
        }

        @Override // com.byazt.gxl.sl
        public void st() {
            AlertDialog alertDialog = this.st;
            if (alertDialog != null) {
                alertDialog.show();
            }
        }
    }

    public st(Context context) {
        this.st = new AlertDialog.Builder(context);
    }

    @Override // com.byazt.gxl.t
    public t ix(int i, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.st;
        if (builder != null) {
            builder.setNegativeButton(i, onClickListener);
        }
        return this;
    }

    @Override // com.byazt.gxl.t
    public t st(int i) {
        AlertDialog.Builder builder = this.st;
        if (builder != null) {
            builder.setTitle(i);
        }
        return this;
    }

    @Override // com.byazt.gxl.t
    public t st(String str) {
        AlertDialog.Builder builder = this.st;
        if (builder != null) {
            builder.setMessage(str);
        }
        return this;
    }

    @Override // com.byazt.gxl.t
    public t st(int i, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = this.st;
        if (builder != null) {
            builder.setPositiveButton(i, onClickListener);
        }
        return this;
    }

    @Override // com.byazt.gxl.t
    public t st(DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog.Builder builder = this.st;
        if (builder != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        return this;
    }

    @Override // com.byazt.gxl.t
    public sl st() {
        return new C0153st(this.st);
    }
}
