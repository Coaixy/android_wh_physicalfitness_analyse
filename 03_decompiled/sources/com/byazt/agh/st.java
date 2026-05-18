package com.byazt.agh;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.byazt.hv.jf;
import com.byazt.lra.st;
import com.byazt.nf.mi;
import com.byazt.pvb.lg;
import com.byazt.tmb.ez;
import com.byazt.tmb.f;
import com.byazt.tmb.gi;
import com.byazt.tmb.mp;
import com.byazt.tmb.oj;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.byazt.zg.UpieImageView;
import com.cdo.oaps.ad.OapsKey;
import com.life.humanaction.staisport.Constants;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 255, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static boolean dm(zw zwVar) {
        if (zwVar != null && !zw.ix(zwVar)) {
            if (k(zwVar)) {
                return true;
            }
            if (!jf.ix().dq() && (gi.ix(zwVar) || gi.l(zwVar) || oj.ix(zwVar))) {
                return true;
            }
        }
        return false;
    }

    public static boolean eb(zw zwVar) {
        return zwVar != null && zwVar.ik() == 17;
    }

    public static boolean k(zw zwVar) {
        return eb(zwVar) || re(zwVar);
    }

    public static boolean l(zw zwVar) {
        return zwVar != null && zwVar.ik() == 16;
    }

    public static com.byazt.lra.st lg(zw zwVar) {
        if (!k(zwVar) && !st(zwVar)) {
            return new st.C0209st().l(sl(zwVar)).st();
        }
        st.C0209st v = v(zwVar);
        JSONObject cb = zwVar.cb();
        if (cb != null) {
            try {
                cb.put("os", "android");
            } catch (JSONException unused) {
            }
        }
        v.st(cb);
        return v.st();
    }

    public static com.byazt.zg.st m(final zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return new com.byazt.zg.st() { // from class: com.byazt.agh.st.2
            @Override // com.byazt.zg.st
            public void st(Map<String, Object> map) {
                ax.st().st(zw.this, map.get("duration"));
            }

            @Override // com.byazt.zg.st
            public void st(int i, String str) {
                ax.st().st(zw.this, i, str);
            }
        };
    }

    public static boolean mi(zw zwVar) {
        int[] eb;
        if (zwVar == null || (eb = ez.eb(zwVar)) == null || eb.length < 2) {
            return true;
        }
        int i = eb[0];
        int i2 = eb[1];
        int k = ez.k(zwVar);
        int l = ez.l(zwVar);
        return (i >= i2 && k >= l) || (i <= i2 && k <= l);
    }

    public static boolean re(zw zwVar) {
        return zwVar != null && zwVar.ik() == 18;
    }

    private static String sl(zw zwVar) {
        List<mp> r;
        if (zwVar == null || (r = zwVar.r()) == null || r.size() <= 0) {
            return null;
        }
        return r.get(0).st();
    }

    public static boolean st(zw zwVar) {
        return ix(zwVar) || l(zwVar);
    }

    private static st.C0209st v(zw zwVar) {
        int[] eb = ez.eb(zwVar);
        f f = zwVar.f();
        String l = f != null ? f.l() : null;
        st.C0209st c0209st = new st.C0209st();
        if (TextUtils.isEmpty(l)) {
            l = "";
        }
        st.C0209st ix = c0209st.st(l).st((eb == null || eb.length < 2) ? 1280 : eb[0]).ix((eb == null || eb.length < 2) ? Constants.previewHeight : eb[1]);
        if (ix(zwVar)) {
            com.byazt.o.st iy = ez.iy(zwVar);
            ix.l(sl(zwVar)).ix(iy != null ? iy.eb() : "").st(((long) ez.mi(zwVar)) * 1000);
        }
        if (k(zwVar)) {
            ix.l(sl(zwVar));
        }
        return ix;
    }

    public static boolean ix(zw zwVar) {
        return zwVar != null && zwVar.ik() == 15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(ImageView imageView, UpieImageView upieImageView) {
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent = imageView.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int i = 0;
            while (true) {
                if (i >= viewGroup.getChildCount()) {
                    i = -1;
                    break;
                } else if (imageView == viewGroup.getChildAt(i)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams2.gravity = 17;
                    layoutParams = layoutParams2;
                } else if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams3.addRule(13);
                    layoutParams = layoutParams3;
                } else if (viewGroup instanceof LinearLayout) {
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams4.gravity = 17;
                    layoutParams = layoutParams4;
                } else {
                    layoutParams = new ViewGroup.LayoutParams(imageView.getWidth(), imageView.getHeight());
                }
                viewGroup.addView(upieImageView, i, layoutParams);
                viewGroup.removeView(imageView);
            }
        }
    }

    public static com.byazt.lra.st st(zw zwVar, JSONObject jSONObject) {
        st.C0209st v = v(zwVar);
        if (jSONObject != null) {
            try {
                jSONObject.put("os", "android");
            } catch (JSONException unused) {
            }
        }
        v.st(jSONObject);
        return v.st();
    }

    public static void st(JSONObject jSONObject, zw zwVar) {
        if (jSONObject != null) {
            if (st(zwVar) || k(zwVar)) {
                try {
                    jSONObject.put("dynamic_join_type", zwVar.ik());
                } catch (JSONException e) {
                    com.byazt.hd.ax.st(e);
                }
            }
        }
    }

    public static void st(boolean z, lg.st stVar) {
        JSONObject k;
        if (stVar == null || (k = stVar.k()) == null || !TextUtils.equals("${image[0].url}", k.optString(OapsKey.KEY_SRC))) {
            return;
        }
        try {
            if (z) {
                k.put("type", "UpieImage");
            } else {
                k.put("name", "UpieImage");
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        stVar.st("UpieImage");
    }

    public static void st(final ImageView imageView, final UpieImageView upieImageView) {
        mi.st(new Runnable() { // from class: com.byazt.agh.st.1
            @Override // java.lang.Runnable
            public void run() {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.agh.st.1.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        int width = imageView.getWidth();
                        int height = imageView.getHeight();
                        if (width <= 90 || height <= 90) {
                            return;
                        }
                        imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        st.l(imageView, upieImageView);
                    }
                };
                imageView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                imageView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.agh.st.1.2
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                        ImageView imageView2 = imageView;
                        if (imageView2 == view) {
                            imageView2.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                        }
                    }
                });
            }
        });
    }
}
