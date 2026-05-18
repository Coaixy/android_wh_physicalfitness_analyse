package com.byazt.yt;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.byazt.hd.ab;
import com.byazt.hd.i;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.jm.eb;
import com.byazt.tmb.an;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 66, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends AlertDialog implements ab.st {
    public final st dm;
    public TextView eb;
    public final ab ix;
    public TextView k;
    public Context l;
    public long lg;
    public boolean m;
    public final String mi;
    public TextView re;
    public com.byazt.rv.ix st;

    public interface st {
        void ix(Dialog dialog);

        void st(Dialog dialog);
    }

    public ix(Context context, zw zwVar, st stVar) {
        super(context);
        this.ix = new ab(Looper.getMainLooper(), this);
        this.m = false;
        this.l = context;
        if (context == null) {
            this.l = jf.getContext();
        }
        this.mi = an.re(zwVar);
        this.dm = stVar;
        if (an.eb(zwVar) != 3) {
            this.lg = an.dm(zwVar);
        } else {
            this.m = true;
            this.lg = 5L;
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(eb.ut(this.l));
        setCanceledOnTouchOutside(false);
        st();
        this.ix.sendEmptyMessageDelayed(101, 1000L);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z) {
            this.ix.removeMessages(101);
        } else {
            this.ix.removeMessages(101);
            this.ix.sendEmptyMessageDelayed(101, 1000L);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        tp.st(this.k, this.mi);
    }

    private void st() {
        this.k = (TextView) findViewById(2114387826);
        this.eb = (TextView) findViewById(2114387638);
        this.re = (TextView) findViewById(2114387833);
        if (this.dm == null) {
            return;
        }
        tp.st((View) this.eb, (View.OnClickListener) this.st, "goLiveListener");
        tp.st(this.re, new View.OnClickListener() { // from class: com.byazt.yt.ix.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ix.this.dm.st(ix.this);
            }
        }, "cancelTv");
    }

    public void st(com.byazt.rv.ix ixVar) {
        this.st = ixVar;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        st stVar;
        if (message.what == 101) {
            long j = this.lg - 1;
            this.lg = j;
            if (j <= 0) {
                if (this.m && (stVar = this.dm) != null) {
                    stVar.ix(this);
                }
                st stVar2 = this.dm;
                if (stVar2 != null) {
                    stVar2.st(this);
                    return;
                }
                return;
            }
            if (this.m) {
                tp.st(this.re, i.st(this.l, "tt_reward_live_dialog_cancel_text"));
            } else {
                tp.st(this.re, String.format(i.st(this.l, "tt_reward_live_dialog_cancel_count_down_text"), String.valueOf(j)));
            }
            this.ix.sendEmptyMessageDelayed(101, 1000L);
        }
    }
}
