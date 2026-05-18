package com.byazt.qd;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.i;
import com.byazt.hv.mp;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.ww.eb;
import com.byazt.zc.k;
import com.byazt.zc.re;

@com.byazt.od.st(st = {0, 1, 897, 2344})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class EcMallWebView extends SSWebView {
    public mp eb;
    public eb mi;
    public final zw re;

    public EcMallWebView(final Context context, zw zwVar, final int i) {
        super(context);
        this.re = zwVar;
        mi.st(new Runnable() { // from class: com.byazt.qd.EcMallWebView.1
            @Override // java.lang.Runnable
            public void run() {
                EcMallWebView.this.st(context, i);
            }
        });
    }

    @Override // com.byazt.ea.BizWebView, android.view.View, com.byazt.pn.l
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        mp mpVar = this.eb;
        if (mpVar != null) {
            mpVar.v(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Context context, int i) {
        this.eb = new mp(context);
        final String st = uh.st(i);
        this.mi = new eb() { // from class: com.byazt.qd.EcMallWebView.2
            @Override // com.byazt.ww.eb
            public void ix() {
            }

            @Override // com.byazt.ww.eb
            public void st() {
            }

            @Override // com.byazt.ww.eb
            public void st(int i2) {
                if (EcMallWebView.this.re != null) {
                    com.byazt.pll.ix ixVar = (com.byazt.pll.ix) i.st(EcMallWebView.this.re.db(), com.byazt.pll.ix.class);
                    if (ixVar != null) {
                        ixVar.st(2, null);
                    }
                } else {
                    ax.st("EcMallWebView", "onSendReward failed meta null");
                }
                k.st(st, EcMallWebView.this.re);
            }
        };
        this.eb.ix(this).st(this.re).ix(this.re.yj()).k(this.re.oe()).l(i).eb(uh.q(this.re)).st((SSWebView) this).st(st).st(this.mi).st(true);
        setWebViewClient(new com.byazt.uq.k(context, this.eb, this.re.yj(), new re(this.re, this).ix(true)));
        setWebChromeClient(new com.byazt.uq.l(this.eb));
        String dm = q.dm(this.re);
        if (TextUtils.isEmpty(dm)) {
            dm = this.re.oc();
        }
        if (TextUtils.isEmpty(dm)) {
            return;
        }
        loadUrl(dm);
    }
}
