package com.byazt.gnh;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.byazt.cvx.v;
import com.byazt.gxl.sl;
import com.byazt.gxl.t;
import com.byazt.lkz.ix;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 1007, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends com.byazt.gxl.st {
    public static String st = "mi";

    @com.byazt.od.st(st = {0, 1, 1007, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st implements sl {
        public Dialog st;

        public st(Dialog dialog) {
            if (dialog != null) {
                this.st = dialog;
                st();
            }
        }

        @Override // com.byazt.gxl.sl
        public boolean ix() {
            Dialog dialog = this.st;
            if (dialog != null) {
                return dialog.isShowing();
            }
            return false;
        }

        @Override // com.byazt.gxl.sl
        public void st() {
            Dialog dialog = this.st;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    @Override // com.byazt.gxl.st, com.byazt.gxl.k
    public t st(Context context) {
        return new t(context) { // from class: com.byazt.gnh.mi.1
            public DialogInterface.OnClickListener eb;
            public DialogInterface.OnClickListener k;
            public ix.st l;
            public DialogInterface.OnCancelListener re;
            public final /* synthetic */ Context st;

            {
                this.st = context;
                this.l = new ix.st(context);
            }

            @Override // com.byazt.gxl.t
            public t ix(int i, DialogInterface.OnClickListener onClickListener) {
                this.l.k(this.st.getResources().getString(i));
                this.eb = onClickListener;
                return this;
            }

            @Override // com.byazt.gxl.t
            public t st(int i) {
                this.l.st(this.st.getResources().getString(i));
                return this;
            }

            @Override // com.byazt.gxl.t
            public t st(String str) {
                this.l.ix(str);
                return this;
            }

            @Override // com.byazt.gxl.t
            public t st(int i, DialogInterface.OnClickListener onClickListener) {
                this.l.l(this.st.getResources().getString(i));
                this.k = onClickListener;
                return this;
            }

            @Override // com.byazt.gxl.t
            public t st(DialogInterface.OnCancelListener onCancelListener) {
                this.re = onCancelListener;
                return this;
            }

            @Override // com.byazt.gxl.t
            public t st(boolean z) {
                this.l.st(z);
                return this;
            }

            @Override // com.byazt.gxl.t
            public sl st() {
                this.l.st(new ix.InterfaceC0206ix() { // from class: com.byazt.gnh.mi.1.1
                    @Override // com.byazt.lkz.ix.InterfaceC0206ix
                    public void ix(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.eb != null) {
                            AnonymousClass1.this.eb.onClick(dialogInterface, -2);
                        }
                    }

                    @Override // com.byazt.lkz.ix.InterfaceC0206ix
                    public void l(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.re == null || dialogInterface == null) {
                            return;
                        }
                        AnonymousClass1.this.re.onCancel(dialogInterface);
                    }

                    @Override // com.byazt.lkz.ix.InterfaceC0206ix
                    public void st(DialogInterface dialogInterface) {
                        if (AnonymousClass1.this.k != null) {
                            AnonymousClass1.this.k.onClick(dialogInterface, -1);
                        }
                    }
                });
                v.st(mi.st, "getThemedAlertDlgBuilder", null);
                this.l.st(3);
                return new st(com.byazt.yyx.sl.l().ix(this.l.st()));
            }
        };
    }
}
