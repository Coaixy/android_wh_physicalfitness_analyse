package com.byazt.qe;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.aji.g;
import com.byazt.hv.jf;
import com.byazt.pvb.i;
import com.byazt.qw.ix;
import com.byazt.tmb.a;
import com.byazt.tmb.gi;
import com.byazt.tmb.uj;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends ix {
    public com.byazt.cy.ix dm;
    public View eb;
    public uj k;
    public Context lg;
    public final dm m;
    public com.byazt.qw.eb mi;
    public boolean re;

    public k(zw zwVar, st stVar, uj ujVar) {
        super(zwVar, stVar);
        this.re = false;
        this.m = new dm() { // from class: com.byazt.qe.k.1
            @Override // com.byazt.qe.dm
            public void eb() {
                k.this.l();
                com.byazt.pnh.st stVar2 = k.this.l;
                if (stVar2 != null) {
                    stVar2.l();
                }
            }

            @Override // com.byazt.qe.dm
            public void ix() {
                k.this.re = true;
                k.this.eb();
            }

            @Override // com.byazt.qe.dm
            public void k() {
                k kVar;
                com.byazt.pnh.st stVar2;
                if (gi.st() && (stVar2 = (kVar = k.this).l) != null) {
                    stVar2.st(kVar.st);
                }
            }

            @Override // com.byazt.qe.dm
            public void l() {
                k.this.re = false;
                View view = k.this.eb;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // com.byazt.qe.dm
            public void st() {
            }

            @Override // com.byazt.qe.dm
            public void st(boolean z) {
            }

            @Override // com.byazt.qe.dm
            public void st(int i) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("second_page_type", i);
                } catch (JSONException unused) {
                }
                k kVar = k.this;
                l.ix(kVar.st, (com.byazt.tmb.t) kVar.k, false, jSONObject);
                k.this.st(i);
            }
        };
        this.k = ujVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean re() {
        return a.st(this.st) == 1;
    }

    public void eb() {
        View view = this.eb;
        if (view == null || !this.re) {
            return;
        }
        view.setVisibility(0);
    }

    public void ix(final ViewGroup viewGroup, final View view) {
        if (st(viewGroup, view)) {
            com.byazt.gx.m.st(this.k.m(), this.k.lg(), new com.byazt.gx.l() { // from class: com.byazt.qe.k.2
                @Override // com.byazt.gx.l
                public void st(String str) {
                    try {
                        k kVar = k.this;
                        l.st(kVar.st, (com.byazt.tmb.t) kVar.k, true);
                        k.this.st(new JSONObject(str), viewGroup, view);
                    } catch (JSONException unused) {
                        k kVar2 = k.this;
                        l.st(kVar2.st, (com.byazt.tmb.t) kVar2.k, false, 3);
                    }
                }

                @Override // com.byazt.gx.l
                public void st() {
                    k kVar = k.this;
                    l.st(kVar.st, (com.byazt.tmb.t) kVar.k, false, 4);
                }
            });
        }
    }

    public void k() {
        l();
        this.eb = null;
        com.byazt.qw.eb ebVar = this.mi;
        if (ebVar != null) {
            ebVar.st((dm) null);
            this.mi.st((com.byazt.ty.dm) null);
            this.mi.st((lg) null);
            this.mi.v();
            this.mi = null;
        }
    }

    public void l() {
        View view = this.eb;
        if (view != null) {
            view.setVisibility(4);
            this.eb.post(new Runnable() { // from class: com.byazt.qe.k.4
                @Override // java.lang.Runnable
                public void run() {
                    View view2 = k.this.eb;
                    if (view2 == null) {
                        return;
                    }
                    if (view2 instanceof ViewGroup) {
                        ((ViewGroup) view2).removeAllViews();
                    }
                    ViewParent parent = k.this.eb.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(k.this.eb);
                    }
                }
            });
        }
    }

    @Override // com.byazt.qe.ix
    public com.byazt.tmb.t ix() {
        return this.k;
    }

    public boolean st(ViewGroup viewGroup, View view) {
        uj ujVar = this.k;
        if (ujVar == null || view == null) {
            return false;
        }
        if (!ujVar.sl()) {
            l.st(this.st, (com.byazt.tmb.t) this.k, false, 6);
            return false;
        }
        if (!st(viewGroup)) {
            l.st(this.st, (com.byazt.tmb.t) this.k, false, 1);
            return false;
        }
        if (!st(true)) {
            l.st(this.st, (com.byazt.tmb.t) this.k, false, 2);
            return false;
        }
        jf.ix().m();
        if (this.k.dm() == 1) {
            l.st(this.st, (com.byazt.tmb.t) this.k, false, 11);
            return false;
        }
        if (this.k.st(view.getWidth(), view.getHeight())) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("view_width", view.getWidth());
            jSONObject.put("view_height", view.getHeight());
        } catch (JSONException unused) {
        }
        l.st(this.st, (com.byazt.tmb.t) this.k, false, 10, jSONObject);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final JSONObject jSONObject, final ViewGroup viewGroup, final View view) {
        viewGroup.post(new Runnable() { // from class: com.byazt.qe.k.3
            @Override // java.lang.Runnable
            public void run() {
                uj ujVar;
                JSONObject jSONObject2;
                k kVar = k.this;
                zw zwVar = kVar.st;
                if (zwVar == null || (ujVar = kVar.k) == null) {
                    l.ix(zwVar, (com.byazt.tmb.t) kVar.k, false, 100);
                    return;
                }
                int l = ujVar.l();
                if (l == 3) {
                    JSONObject st = com.byazt.yj.ix.st(view);
                    k kVar2 = k.this;
                    jSONObject2 = com.byazt.yj.ix.st(kVar2.st, st, jSONObject, kVar2.re(), null, false);
                } else {
                    jSONObject2 = jSONObject;
                }
                ix.st stVar = new ix.st();
                k kVar3 = k.this;
                stVar.eb(com.byazt.gx.m.st(kVar3.st, view, kVar3.re()));
                stVar.st(jSONObject2);
                stVar.st((i) new g());
                int height = view.getHeight();
                int width = view.getWidth();
                stVar.ix(height);
                stVar.st(width);
                stVar.st(com.byazt.hv.dm.iy().eb());
                stVar.m(k.this.st.dm());
                stVar.v(2);
                com.byazt.qw.ix st2 = stVar.st();
                if (l == 3) {
                    k.this.mi = new com.byazt.qw.mi(jf.getContext(), k.this.st, st2, viewGroup);
                } else {
                    k.this.mi = new com.byazt.qw.eb(jf.getContext(), k.this.st, st2, viewGroup);
                }
                k.this.mi.st(k.this.m);
                k.this.mi.st(new com.byazt.ty.dm() { // from class: com.byazt.qe.k.3.1
                    @Override // com.byazt.ty.dm
                    public void ix(View view2, int i, com.byazt.xf.l lVar, int i2) {
                        k kVar4 = k.this;
                        kVar4.ix.st(view2, i, lVar, kVar4.k);
                    }

                    @Override // com.byazt.ty.dm
                    public void st(View view2, int i, com.byazt.xf.l lVar, int i2) {
                        k kVar4 = k.this;
                        kVar4.ix.st(view2, i, lVar, kVar4.k);
                    }
                });
                k.this.mi.st(new lg() { // from class: com.byazt.qe.k.3.2
                    @Override // com.byazt.qe.lg
                    public void st() {
                        View view2 = k.this.eb;
                        if (view2 != null) {
                            view2.setVisibility(8);
                            try {
                                if (k.this.eb.getParent() != null) {
                                    ((ViewGroup) k.this.eb.getParent()).removeView(k.this.eb);
                                }
                            } catch (Exception unused) {
                            }
                        }
                        com.byazt.pnh.st stVar2 = k.this.l;
                        if (stVar2 != null) {
                            stVar2.l();
                        }
                    }
                });
                k kVar4 = k.this;
                l.ix(kVar4.st, kVar4.k);
                k.this.mi.st(new com.byazt.ty.mi() { // from class: com.byazt.qe.k.3.3
                    @Override // com.byazt.ty.mi
                    public void st(View view2, com.byazt.ty.ax axVar) {
                        if (view2 == null) {
                            k kVar5 = k.this;
                            l.ix(kVar5.st, (com.byazt.tmb.t) kVar5.k, false, 101);
                            return;
                        }
                        k kVar6 = k.this;
                        l.ix(kVar6.st, kVar6.k, true);
                        k.this.eb = view2;
                        view2.setVisibility(8);
                        if (!k.this.st(view2)) {
                            k kVar7 = k.this;
                            l.ix(kVar7.st, kVar7.k, false, 103, new JSONObject());
                        } else {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            k kVar8 = k.this;
                            kVar8.st(viewGroup, view, kVar8.eb, kVar8.mi.k());
                            k.this.eb();
                        }
                    }

                    @Override // com.byazt.ty.mi
                    public void st(int i, String str) {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        k.this.ix.st(viewGroup);
                        k kVar5 = k.this;
                        l.ix(kVar5.st, (com.byazt.tmb.t) kVar5.k, false, i);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean st(View view) {
        View childAt;
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() <= 0) {
            return false;
        }
        View childAt2 = viewGroup.getChildAt(0);
        if ((this.mi instanceof com.byazt.qw.mi) && childAt2 != null) {
            ViewGroup viewGroup2 = (ViewGroup) childAt2;
            if (viewGroup2.getChildCount() <= 0 || (childAt = viewGroup2.getChildAt(0)) == null || childAt.getVisibility() != 0) {
                return false;
            }
        } else if (childAt2 == null || childAt2.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.byazt.qe.ix
    public dm st() {
        return this.m;
    }

    public void st(com.byazt.cy.ix ixVar) {
        this.dm = ixVar;
    }

    public void st(Context context) {
        this.lg = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i) {
        new com.byazt.dnq.ix(new com.byazt.dnq.st() { // from class: com.byazt.qe.k.5
            @Override // com.byazt.dnq.st
            public Context getContext() {
                return k.this.lg;
            }

            @Override // com.byazt.dnq.st
            public void ix() {
                x st = new x.st().st();
                k kVar = k.this;
                kVar.ix.st((View) null, 2, st, kVar.k);
            }

            @Override // com.byazt.dnq.st
            public zw st() {
                return k.this.st;
            }
        }).st(i, this.dm);
    }
}
