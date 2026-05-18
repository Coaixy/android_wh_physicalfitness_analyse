package com.byazt.qe;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.tmb.e;
import com.byazt.tmb.uj;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix {
    public st ix;
    public EasyPlayableContainer k;
    public com.byazt.pnh.st l;
    public zw st;

    public ix(zw zwVar, st stVar) {
        this.st = zwVar;
        this.ix = stVar;
    }

    public abstract com.byazt.tmb.t ix();

    public abstract dm st();

    public void st(com.byazt.xr.ix ixVar) {
        com.byazt.pnh.st stVar = this.l;
        if (stVar != null) {
            stVar.st(ixVar);
        }
    }

    public void st(final ViewGroup viewGroup, final View view, final View view2, final float[] fArr) {
        final HashMap hashMap = new HashMap();
        final com.byazt.tmb.t ix = ix();
        if (viewGroup == null || view == null) {
            l.ix(this.st, ix, false, 101, null);
        } else if (view2 == null) {
            l.ix(this.st, ix, false, 102, null);
        } else {
            view.post(new Runnable() { // from class: com.byazt.qe.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    e eVar;
                    com.byazt.tmb.t tVar = ix;
                    if (tVar == null || !tVar.ix()) {
                        eVar = null;
                    } else {
                        boolean[] zArr = {true};
                        ix ixVar = ix.this;
                        eVar = ixVar.st(zArr, fArr, ixVar.l, view.getWidth(), view.getHeight());
                        if (!zArr[0]) {
                            ix ixVar2 = ix.this;
                            ixVar2.st(ixVar2.l);
                            return;
                        }
                    }
                    if (view2.getParent() != null) {
                        ((ViewGroup) view2.getParent()).removeView(view2);
                    }
                    ix.this.k = new EasyPlayableContainer(jf.getContext(), ix.this.st(), eVar, ix.this.st, ix);
                    com.byazt.tmb.t tVar2 = ix;
                    if (tVar2 instanceof uj) {
                        ix.this.k.setIfStayTop(((uj) tVar2).re());
                    }
                    ix ixVar3 = ix.this;
                    if (ixVar3 instanceof sl) {
                        ixVar3.k.setTag("overlay_tag");
                    } else {
                        ixVar3.k.setTag("easy_play_tag");
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                    layoutParams.gravity = 17;
                    ix.this.k.addView(view2, layoutParams);
                    hashMap.put("container_name", viewGroup.getClass().getName());
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationInWindow(iArr2);
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 instanceof RelativeLayout) {
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(view.getWidth(), view.getHeight());
                        layoutParams2.setMargins(iArr[0] - iArr2[0], iArr[1] - iArr2[1], 0, 0);
                        ix.this.k.setLayoutParams(layoutParams2);
                    } else if (!(viewGroup2 instanceof FrameLayout)) {
                        l.ix(ix.this.st, ix, false, 202, new JSONObject());
                        return;
                    } else {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                        layoutParams3.setMargins(iArr[0] - iArr2[0], iArr[1] - iArr2[1], 0, 0);
                        ix.this.k.setLayoutParams(layoutParams3);
                    }
                    viewGroup.addView(ix.this.k);
                    EasyPlayableContainer.st(viewGroup);
                    com.byazt.tmb.t tVar3 = ix;
                    if (tVar3 != null && tVar3.st() == 1) {
                        ix ixVar4 = ix.this;
                        ixVar4.st(ixVar4.l, eVar);
                    }
                    l.st(ix.this.st, ix, true, new JSONObject(hashMap));
                }
            });
        }
    }

    public boolean st(boolean z) {
        int v = uh.v(this.st);
        if (v == 5 || v == 9) {
            return true;
        }
        return (v == 3 || v == 4) ? z : v == 7 || v == 8;
    }

    public boolean st(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        return (viewGroup instanceof FrameLayout) || (viewGroup instanceof RelativeLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e st(boolean[] zArr, float[] fArr, com.byazt.pnh.st stVar, float f, float f2) {
        e st = stVar != null ? e.st(stVar.ix()) : null;
        if (fArr == null) {
            if (st == null) {
                return new e(0.0d, 0.0d, tp.k(jf.getContext(), f), tp.k(jf.getContext(), f2));
            }
            return st;
        }
        final e st2 = st(fArr, f, f2);
        if (st == null) {
            return st2;
        }
        double st3 = e.st(st, st2);
        final double d = st2.l * st2.k;
        final double d2 = st.l * st.k;
        final e ix = e.ix(st, st2);
        final double d3 = ix != null ? ix.l * ix.k : 0.0d;
        if (stVar != null) {
            stVar.st(new com.byazt.pnh.ix() { // from class: com.byazt.qe.ix.2
                @Override // com.byazt.pnh.ix
                public JSONObject getActualRectJson() {
                    return e.st(st2);
                }

                @Override // com.byazt.pnh.ix
                public double getExceedAreaRate() {
                    double d4 = d2;
                    if (d4 <= 0.0d) {
                        return 1.0d;
                    }
                    if (d <= 0.0d) {
                        return -1.0d;
                    }
                    return (d3 - d4) / d4;
                }

                @Override // com.byazt.pnh.ix
                public JSONObject getMaxRectJson() {
                    return e.st(ix);
                }
            });
        }
        if (d2 <= 0.0d) {
            zArr[0] = false;
            return null;
        }
        if (d <= 0.0d) {
            zArr[0] = false;
            return null;
        }
        double d4 = st3 / d;
        boolean z = d4 >= 0.8d;
        com.byazt.hd.ax.st("xeasy", "A:" + d2 + " B:" + d + " o:" + st3 + " R:" + d4);
        if (z) {
            return ix;
        }
        zArr[0] = false;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.pnh.st stVar, e eVar) {
        if (stVar != null) {
            stVar.st(true, e.st(eVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.pnh.st stVar) {
        if (stVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", 1);
            } catch (JSONException e) {
                com.byazt.hd.ax.ix("xeasy", e.getMessage());
            }
            stVar.st(false, jSONObject);
        }
    }

    private e st(float[] fArr, float f, float f2) {
        int k = tp.k(jf.getContext(), f);
        int k2 = tp.k(jf.getContext(), f2);
        float f3 = fArr[1];
        float f4 = fArr[0];
        float f5 = (k - f3) - fArr[3];
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        return new e(f3, f4, f5, (k2 - f4) - fArr[2] >= 0.0f ? r15 : 0.0f);
    }
}
