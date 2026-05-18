package com.byazt.xb;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.aji.NativeExpressView;
import com.byazt.aji.v;
import com.byazt.hv.EmptyView;
import com.byazt.hv.mp;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.tmb.zw;
import com.byazt.ty.ax;
import com.byazt.wy.st;
import com.byazt.yt.FullRewardExpressView;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 223, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public ViewGroup dm;
    public final TTBaseVideoActivity eb;
    public FullRewardExpressView lg;
    public String mi;
    public zw re;
    public com.byazt.sv.l st;
    public boolean ix = false;
    public boolean l = false;
    public boolean k = false;

    public eb(TTBaseVideoActivity tTBaseVideoActivity) {
        this.eb = tTBaseVideoActivity;
    }

    public void ax() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null && fullRewardExpressView.getJsObject() != null) {
            this.lg.getJsObject().mi(true);
        }
        st("isVerifyReward", (JSONObject) null);
    }

    public void dm() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.e();
            this.lg.iy();
        }
    }

    public void eb() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.iy();
        }
    }

    public boolean ix() {
        return this.ix;
    }

    public void k() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.sl();
        }
    }

    public boolean l() {
        return this.l;
    }

    public int lg() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getDynamicShowType();
        }
        return 0;
    }

    public byte m() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getShowDLFactorsEventParams();
        }
        return (byte) -1;
    }

    public void mi() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.ek();
    }

    public boolean re() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        return (fullRewardExpressView == null || fullRewardExpressView.g()) ? false : true;
    }

    public ax sl() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView == null) {
            return null;
        }
        return fullRewardExpressView.getRenderResult();
    }

    public FullRewardExpressView t() {
        return this.lg;
    }

    public boolean v() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView == null) {
            return true;
        }
        return fullRewardExpressView.t();
    }

    public void ix(boolean z) {
        this.l = z;
    }

    public void l(boolean z) {
        ViewGroup viewGroup = this.dm;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        }
    }

    public void st(zw zwVar, com.byazt.cy.ix ixVar, String str, boolean z, String str2) {
        if (this.k) {
            return;
        }
        this.k = true;
        this.re = zwVar;
        this.mi = str;
        this.lg = new FullRewardExpressView(this.eb, zwVar, ixVar, str, z, str2);
        FrameLayout expressFrameContainer = this.eb.y().getExpressFrameContainer();
        this.dm = expressFrameContainer;
        expressFrameContainer.addView(this.lg, new FrameLayout.LayoutParams(-2, -1));
        this.lg.setEasyPlayableContainer(this.eb.y().getEasyPlayableContainer());
    }

    public void st(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.lg == null || !re()) {
            return;
        }
        this.lg.st(charSequence, i, i2, z);
    }

    public FrameLayout st() {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getVideoFrameLayout();
        }
        return null;
    }

    public void st(boolean z) {
        this.ix = z;
    }

    public void st(com.byazt.aji.re reVar, com.byazt.aji.eb ebVar) {
        zw zwVar;
        if (this.lg == null || (zwVar = this.re) == null) {
            return;
        }
        com.byazt.sv.l st = st(zwVar);
        this.st = st;
        if (st != null) {
            st.ix();
            if (this.lg.getContext() != null && (this.lg.getContext() instanceof Activity)) {
                this.st.st((Activity) this.lg.getContext());
            }
        }
        com.byazt.zc.k.st(this.re);
        EmptyView st2 = st((ViewGroup) this.lg);
        if (st2 == null) {
            zw zwVar2 = this.re;
            EmptyView emptyView = new EmptyView(this.eb, this.lg, zwVar2 != null ? zwVar2.pf() : 1000);
            emptyView.st(this.re, this.mi);
            this.lg.addView(emptyView);
            st2 = emptyView;
        }
        st2.setNeedCheckingShow(false);
        st2.setCallback(new EmptyView.st() { // from class: com.byazt.xb.eb.1
            @Override // com.byazt.hv.EmptyView.st
            public void ix() {
                com.byazt.sv.l lVar = eb.this.st;
                if (lVar != null) {
                    lVar.l();
                }
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(View view, Map<String, Object> map) {
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st(boolean z) {
                com.byazt.sv.l lVar = eb.this.st;
                if (lVar == null || !z) {
                    return;
                }
                lVar.ix();
            }

            @Override // com.byazt.hv.EmptyView.st
            public void st() {
                com.byazt.sv.l lVar = eb.this.st;
                if (lVar != null) {
                    lVar.st();
                }
            }
        });
        reVar.st(this.lg);
        ((com.byazt.sn.st) reVar.st(com.byazt.sn.st.class)).st(this.st);
        this.lg.setClickListener(reVar);
        ebVar.st(this.lg);
        ((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).st(this.st);
        this.lg.setClickCreativeListener(ebVar);
        st2.setNeedCheckingShow(false);
        st(this.st, this.lg);
    }

    private void st(com.byazt.sv.l lVar, NativeExpressView nativeExpressView) {
        final String str;
        if (lVar == null || nativeExpressView == null) {
            return;
        }
        zw zwVar = this.re;
        if (zwVar != null) {
            str = zwVar.yj();
        } else {
            str = "";
        }
        lVar.st(new com.byazt.sv.st() { // from class: com.byazt.xb.eb.2
            @Override // com.byazt.sv.st
            public void ix(long j, long j2, String str2, String str3) {
                eb.this.eb.st("下载暂停");
                com.byazt.ii.st.ix(str, j, j2);
            }

            @Override // com.byazt.sv.st
            public void l(long j, long j2, String str2, String str3) {
                eb.this.eb.st("下载失败");
                com.byazt.ii.st.l(str, j, j2);
            }

            @Override // com.byazt.sv.st
            public void st() {
                eb.this.eb.st("点击开始下载");
                com.byazt.ii.st.st(str);
            }

            @Override // com.byazt.sv.st
            public void st(long j, long j2, String str2, String str3) {
                if (j > 0) {
                    eb.this.eb.st("已下载" + ((int) ((100 * j2) / j)) + "%");
                }
                com.byazt.ii.st.st(str, j, j2);
            }

            @Override // com.byazt.sv.st
            public void st(long j, String str2, String str3) {
                eb.this.eb.st("点击安装");
                com.byazt.ii.st.ix(str);
            }

            @Override // com.byazt.sv.st
            public void st(String str2, String str3) {
                eb.this.eb.st("点击打开");
                com.byazt.ii.st.l(str);
            }
        });
    }

    private com.byazt.sv.l st(zw zwVar) {
        if (zwVar.hb() == 4) {
            return com.byazt.ln.dm.st(this.eb, zwVar, this.mi);
        }
        return null;
    }

    private EmptyView st(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    public void st(v vVar) {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressVideoListenerProxy(vVar);
    }

    public void st(com.byazt.aji.st stVar) {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressInteractionListener(stVar);
    }

    public void st(com.byazt.r.l lVar) {
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.setVideoController(lVar);
        }
    }

    public void st(String str, JSONObject jSONObject) {
        mp jsObject;
        FullRewardExpressView fullRewardExpressView = this.lg;
        if (fullRewardExpressView == null || (jsObject = fullRewardExpressView.getJsObject()) == null || this.eb.isFinishing()) {
            return;
        }
        jsObject.ix(str, jSONObject);
    }

    public void st(st.InterfaceC0307st interfaceC0307st) {
        com.byazt.sv.l lVar = this.st;
        if (lVar != null) {
            lVar.st(interfaceC0307st);
        }
    }

    public void st(com.byazt.uy.l lVar) {
        if (this.lg != null) {
            this.lg.st((int) (lVar.st() / 1000), lVar.eb(), lVar.ix(), lVar.k());
        }
    }
}
