package com.byazt.hb;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.byazt.cl.RewardBrowserMixTopLayoutImpl;
import com.byazt.cl.TopLayoutImpl;
import com.byazt.hd.ax;
import com.byazt.il.UgenBanner;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.ka.TopProxyLayout;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1490, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb {
    public com.byazt.cl.k dm;
    public UgenBanner eb;
    public zw ix;
    public TextView k;
    public com.byazt.cl.st l;
    public com.byazt.cl.eb lg;
    public com.byazt.cl.re mi;
    public com.byazt.rv.ix re;
    public final TTBaseVideoActivity st;

    public eb(TTBaseVideoActivity tTBaseVideoActivity) {
        this.st = tTBaseVideoActivity;
    }

    private void dm() {
        TopProxyLayout topProxyLayout = (TopProxyLayout) this.st.findViewById(2114387721);
        if (topProxyLayout != null) {
            st(topProxyLayout);
        }
        this.k = (TextView) this.st.findViewById(2114387801);
        this.eb = (UgenBanner) this.st.findViewById(2114387901);
    }

    public void eb(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setShowSound(z);
        }
    }

    public void ix(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setShowDislike(z);
        }
    }

    public void k(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setSoundMute(z);
        }
    }

    public void l(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setDislikeLeft(z);
        }
    }

    public void mi(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setShowAgain(z);
        }
    }

    public void re(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setShowBack(z);
        }
    }

    public void st(zw zwVar, ix ixVar, boolean z, com.byazt.rv.ix ixVar2) {
        this.ix = zwVar;
        this.re = ixVar2;
        dm();
        this.mi = new com.byazt.cl.re(this.st, this.ix, ixVar, this, z);
        this.lg = new com.byazt.cl.eb(this.st, this.ix, ixVar, this, z);
        this.dm = new com.byazt.cl.k(this.st, this.ix, ixVar, this, z);
        st(1);
    }

    public boolean eb() {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            return stVar.getSkipOrCloseVisible();
        }
        return false;
    }

    public void ix() {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.ix();
        }
    }

    public View k() {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            return stVar.getCloseButton();
        }
        return null;
    }

    public void l() {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.l();
        }
    }

    public void mi() {
        UgenBanner ugenBanner = this.eb;
        if (ugenBanner == null) {
            return;
        }
        ugenBanner.st();
    }

    public void re() {
        UgenBanner ugenBanner = this.eb;
        if (ugenBanner == null) {
            return;
        }
        ugenBanner.st(this.ix, this.re);
    }

    public void ix(String str) {
        TextView textView = this.k;
        if (textView != null) {
            textView.setText(str);
            this.k.setVisibility(0);
            this.k.postDelayed(new Runnable() { // from class: com.byazt.hb.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    eb.this.k.setVisibility(8);
                }
            }, 3000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.byazt.cl.RewardBrowserMixTopLayoutImpl] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.byazt.hb.eb] */
    public void st(TopProxyLayout topProxyLayout) {
        TopLayoutImpl topLayoutImpl;
        if (q.t(this.ix)) {
            topLayoutImpl = new RewardBrowserMixTopLayoutImpl(topProxyLayout.getContext()).st(this.ix);
        } else {
            topLayoutImpl = new TopLayoutImpl(topProxyLayout.getContext()).st(this.ix);
        }
        if (topLayoutImpl != null) {
            this.l = topLayoutImpl;
        } else {
            ax.k("RewardFullTopProxyManager", "view not implements ITopLayout interface");
        }
        ViewParent parent = topProxyLayout.getParent();
        if (parent instanceof ViewGroup) {
            st(topProxyLayout, topLayoutImpl, (ViewGroup) parent);
        }
    }

    private void st(TopProxyLayout topProxyLayout, View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(topProxyLayout);
        viewGroup.removeViewInLayout(topProxyLayout);
        ViewGroup.LayoutParams layoutParams = topProxyLayout.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    public void st(boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setVisible(z);
        }
    }

    public void st(boolean z, String str, String str2, boolean z2, boolean z3) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.st(z, str, str2, z2, z3);
        }
    }

    public void st(String str, String str2, boolean z) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.st(str, str2, z);
        }
    }

    public void st() {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.st();
        }
    }

    public void st(int i) {
        if (i == 2) {
            st(this.dm);
        } else if (i != 4) {
            st(this.mi);
        } else {
            st(this.lg);
        }
    }

    public void st(com.byazt.cl.ix ixVar) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setListener(ixVar);
        }
    }

    public void st(String str) {
        com.byazt.cl.st stVar = this.l;
        if (stVar != null) {
            stVar.setPlayAgainEntranceText(str);
        }
    }

    public void st(zw zwVar) {
        com.byazt.cl.re reVar = this.mi;
        if (reVar != null) {
            reVar.st(zwVar);
        }
        com.byazt.cl.k kVar = this.dm;
        if (kVar != null) {
            kVar.st(zwVar);
        }
        com.byazt.cl.eb ebVar = this.lg;
        if (ebVar != null) {
            ebVar.st(zwVar);
        }
    }
}
