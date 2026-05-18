package com.byazt.ce;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.gx.m;
import com.byazt.hv.dm;
import com.byazt.hv.g;
import com.byazt.hv.jf;
import com.byazt.pvb.i;
import com.byazt.qe.lg;
import com.byazt.qw.ix;
import com.byazt.qw.mi;
import com.byazt.tmb.qj;
import com.byazt.tmb.uj;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.byazt.ty.ax;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 408, 800})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class EffectView extends FrameLayout {
    public final g eb;
    public View ix;
    public boolean k;
    public zw l;
    public st re;
    public uj st;

    public interface st {
        void st();

        void st(String str);
    }

    public EffectView(@NonNull Context context, zw zwVar, g gVar) {
        super(context);
        this.k = false;
        this.l = zwVar;
        this.eb = gVar;
        this.st = qj.l(zwVar);
    }

    public void ix(final View view) {
        if (st(view)) {
            m.st(this.st.m(), this.st.lg(), new com.byazt.gx.l() { // from class: com.byazt.ce.EffectView.2
                @Override // com.byazt.gx.l
                public void st(String str) {
                    try {
                        EffectView.this.st(new JSONObject(str), view);
                    } catch (JSONException e) {
                        EffectView.this.st("getTplInfoAndRender JSONException:" + e.getMessage());
                    }
                }

                @Override // com.byazt.gx.l
                public void st() {
                    EffectView.this.st("getTplInfoAndRender onFailed");
                }
            });
        } else {
            st("meetRenderCondition not meet");
        }
    }

    public void st(st stVar) {
        this.re = stVar;
        addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.byazt.ce.EffectView.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = i3 - i;
                int i10 = i4 - i2;
                if (EffectView.this.k || i9 <= 0 || i10 <= 0) {
                    return;
                }
                EffectView.this.k = true;
                EffectView effectView = EffectView.this;
                effectView.ix((View) effectView);
                EffectView.this.removeOnLayoutChangeListener(this);
            }
        });
    }

    public boolean st(View view) {
        uj ujVar = this.st;
        return ujVar != null && view != null && ujVar.sl() && this.st.st(view.getWidth(), view.getHeight()) && this.st.dm() != 1 && this.st.l() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final JSONObject jSONObject, final View view) {
        post(new Runnable() { // from class: com.byazt.ce.EffectView.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject st2 = com.byazt.yj.ix.st(EffectView.this.l, com.byazt.yj.ix.st(view), jSONObject, true, null, false);
                ix.st stVar = new ix.st();
                stVar.st(st2);
                stVar.st((i) new com.byazt.aji.g());
                int height = view.getHeight();
                int width = view.getWidth();
                stVar.ix(height);
                stVar.st(width);
                stVar.st(dm.iy().eb());
                stVar.m(EffectView.this.l.dm());
                stVar.v(4);
                mi miVar = new mi(jf.getContext(), EffectView.this.l, stVar.st(), null);
                miVar.st(new com.byazt.ty.dm() { // from class: com.byazt.ce.EffectView.3.1
                    @Override // com.byazt.ty.dm
                    public void ix(View view2, int i, com.byazt.xf.l lVar, int i2) {
                        EffectView.this.st(view2, i, lVar);
                    }

                    @Override // com.byazt.ty.dm
                    public void st(View view2, int i, com.byazt.xf.l lVar, int i2) {
                        EffectView.this.st(view2, i, lVar);
                    }
                });
                miVar.st(new lg() { // from class: com.byazt.ce.EffectView.3.2
                    @Override // com.byazt.qe.lg
                    public void st() {
                        View view2 = EffectView.this.ix;
                        if (view2 != null) {
                            view2.setVisibility(8);
                            try {
                                if (EffectView.this.ix.getParent() != null) {
                                    ((ViewGroup) EffectView.this.ix.getParent()).removeView(EffectView.this.ix);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                });
                miVar.st(new com.byazt.ty.mi() { // from class: com.byazt.ce.EffectView.3.3
                    @Override // com.byazt.ty.mi
                    public void st(View view2, ax axVar) {
                        if (view2 == null) {
                            EffectView.this.st("renderView is null");
                            return;
                        }
                        EffectView.this.ix = view2;
                        if (view2.getParent() != null) {
                            ((ViewGroup) view2.getParent()).removeView(view2);
                        }
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 17;
                        EffectView.this.addView(view2, layoutParams);
                        EffectView.this.st();
                        EffectView.this.k = false;
                    }

                    @Override // com.byazt.ty.mi
                    public void st(int i, String str) {
                        EffectView.this.st(str);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(View view, int i, com.byazt.xf.l lVar) {
        com.byazt.tmb.m mVar;
        if (this.eb == null) {
            return;
        }
        if ((i == 1 || i == 2) && (lVar instanceof x)) {
            x xVar = (x) lVar;
            mVar = new com.byazt.tmb.m();
            mVar.st(xVar.st);
            mVar.ix(xVar.ix);
            mVar.l(xVar.l);
            mVar.k(xVar.k);
            mVar.st(xVar.eb);
            mVar.ix(xVar.re);
            mVar.ix(xVar.ek);
        } else {
            mVar = null;
        }
        if (i == 2) {
            this.eb.st(view, mVar);
        }
        if (i == 1) {
            this.eb.ix(view, mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        st stVar = this.re;
        if (stVar != null) {
            stVar.st();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str) {
        st stVar = this.re;
        if (stVar != null) {
            stVar.st(str);
        }
    }
}
