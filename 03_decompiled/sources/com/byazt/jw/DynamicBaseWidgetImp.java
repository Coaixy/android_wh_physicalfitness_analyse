package com.byazt.jw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.fg.InteractViewContainer;
import com.byazt.ft.dm;
import com.byazt.ft.mi;
import com.byazt.hd.dw;
import com.byazt.mr.ax;
import com.byazt.mr.e;
import com.byazt.mr.m;
import com.byazt.mr.x;
import com.byazt.pl.lg;
import com.byazt.qh.re;
import com.byazt.ty.t;
import com.byazt.zp.GifView;
import com.huawei.hms.ads.ClickAreaSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 54, 1006})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicBaseWidgetImp extends DynamicBaseWidget {
    public static String g = "";
    public ImageView i;
    public Runnable ix;
    public volatile boolean jf;
    public InteractViewContainer q;
    public Runnable st;

    @com.byazt.od.st(st = {0, 1, 54, 2290})
    public static class ix implements x<Bitmap> {
        public final WeakReference<DynamicBaseWidget> ix;
        public final WeakReference<View> st;

        public ix(View view, DynamicBaseWidget dynamicBaseWidget) {
            this.st = new WeakReference<>(view);
            this.ix = new WeakReference<>(dynamicBaseWidget);
        }

        @Override // com.byazt.mr.x
        public void onFailed(int i, String str, Throwable th) {
        }

        @Override // com.byazt.mr.x
        public void onSuccess(e<Bitmap> eVar) {
            Bitmap result;
            DynamicBaseWidget dynamicBaseWidget;
            View view = this.st.get();
            if (view == null || (result = eVar.getResult()) == null || eVar.getOriginResult() == null || (dynamicBaseWidget = this.ix.get()) == null) {
                return;
            }
            view.setBackground(dynamicBaseWidget.st(result));
        }
    }

    @com.byazt.od.st(st = {0, 1, 54, 1704})
    public static class l implements m {
        public final int ix;
        public final WeakReference<Context> st;

        public l(Context context, int i) {
            this.st = new WeakReference<>(context);
            this.ix = i;
        }

        @Override // com.byazt.mr.m
        public Bitmap coverterTo(Bitmap bitmap) {
            Context context = this.st.get();
            if (context != null) {
                return com.byazt.qh.ix.st(context, bitmap, this.ix);
            }
            return null;
        }
    }

    @com.byazt.od.st(st = {0, 1, 54, 2369})
    public static class st implements x<Bitmap> {
        public final WeakReference<DynamicRootView> ix;
        public final dm l;
        public final WeakReference<View> st;

        public st(View view, DynamicRootView dynamicRootView, dm dmVar) {
            this.st = new WeakReference<>(view);
            this.ix = new WeakReference<>(dynamicRootView);
            this.l = dmVar;
        }

        @Override // com.byazt.mr.x
        public void onFailed(int i, String str, Throwable th) {
        }

        @Override // com.byazt.mr.x
        public void onSuccess(e<Bitmap> eVar) {
            View view = this.st.get();
            if (!com.byazt.xf.k.st()) {
                DynamicRootView dynamicRootView = this.ix.get();
                if (dynamicRootView == null) {
                    return;
                }
                if ("open_ad".equals(dynamicRootView.getRenderRequest().re()) || "splash_ad".equals(dynamicRootView.getRenderRequest().re())) {
                    view.setBackground(new BitmapDrawable(eVar.getResult()));
                    return;
                } else {
                    view.setBackground(new BitmapDrawable(eVar.getResult()));
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(eVar.getResult()));
            dm dmVar = this.l;
            if (dmVar == null || dmVar.m() == null || 6 != this.l.m().st() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }
    }

    public DynamicBaseWidgetImp(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
        this.jf = true;
        setTag(Integer.valueOf(getClickArea()));
        String type = dmVar.m().getType();
        if ("logo-union".equals(type)) {
            dynamicRootView.setLogoUnionHeight(this.dm - ((int) com.byazt.qh.dm.st(context, this.sl.ix() + this.sl.st())));
        } else if ("scoreCountWithIcon".equals(type)) {
            dynamicRootView.setScoreCountWithIcon(this.dm - ((int) com.byazt.qh.dm.st(context, this.sl.ix() + this.sl.st())));
        }
    }

    private static String getBuildModel() {
        try {
            g = dw.st();
        } catch (Throwable unused) {
            g = Build.MODEL;
        }
        if (TextUtils.isEmpty(g)) {
            g = Build.MODEL;
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable ix(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    str2 = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = mi.st(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable st2 = st(st(str2), iArr);
            st2.setShape(0);
            st2.setCornerRadius(com.byazt.qh.dm.st(this.v, this.sl.ek()));
            return st2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void lg() {
        if (this.jf) {
            int jz = this.sl.jz();
            int b = this.sl.b();
            Runnable runnable = new Runnable() { // from class: com.byazt.jw.DynamicBaseWidgetImp.6
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = DynamicBaseWidgetImp.this.ax;
                    if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                        DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                        DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp.q = new InteractViewContainer(dynamicBaseWidgetImp2.v, dynamicBaseWidgetImp2, dynamicBaseWidgetImp2.sl);
                    } else {
                        t renderRequest = DynamicBaseWidgetImp.this.ax.getRenderRequest();
                        com.byazt.ft.m mVar = new com.byazt.ft.m();
                        mVar.st(renderRequest.f());
                        mVar.ix(renderRequest.q());
                        mVar.l(renderRequest.g());
                        mVar.st(renderRequest.jf());
                        mVar.ix(renderRequest.i());
                        mVar.l(renderRequest.p());
                        mVar.k(renderRequest.x());
                        mVar.eb(renderRequest.c());
                        DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                        DynamicBaseWidgetImp dynamicBaseWidgetImp4 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp3.q = new InteractViewContainer(dynamicBaseWidgetImp4.v, dynamicBaseWidgetImp4, dynamicBaseWidgetImp4.sl, mVar, renderRequest);
                    }
                    DynamicBaseWidgetImp dynamicBaseWidgetImp5 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp5.ix(dynamicBaseWidgetImp5.q);
                    if (DynamicBaseWidgetImp.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) DynamicBaseWidgetImp.this.getParent()).setClipChildren(false);
                    }
                    DynamicBaseWidgetImp.this.setClipChildren(false);
                    DynamicBaseWidgetImp.this.q.setTag(2);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp6 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp6.st((ViewGroup) dynamicBaseWidgetImp6);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp7 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp7.addView(dynamicBaseWidgetImp7.q, new FrameLayout.LayoutParams(-1, -1));
                    DynamicBaseWidgetImp.this.q.l();
                }
            };
            this.st = runnable;
            postDelayed(runnable, jz * 1000);
            if (this.sl.a() || b >= Integer.MAX_VALUE || jz >= b) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.byazt.jw.DynamicBaseWidgetImp.7
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    if (dynamicBaseWidgetImp.q != null) {
                        dynamicBaseWidgetImp.jf = false;
                        DynamicBaseWidgetImp.this.q.k();
                        DynamicBaseWidgetImp.this.q.setVisibility(4);
                        DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp2.removeView(dynamicBaseWidgetImp2.q);
                    }
                }
            };
            this.ix = runnable2;
            postDelayed(runnable2, b * 1000);
        }
    }

    @Override // com.byazt.jw.k
    public boolean dm() {
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject optJSONObject;
        final View view = this.ek;
        if (view == null) {
            view = this;
        }
        setContentDescription(this.t.st(this.sl.gi()));
        String uj = this.sl.uj();
        String str = null;
        String st2 = (TextUtils.isEmpty(uj) || (dynamicRootView = this.ax) == null || dynamicRootView.getRenderRequest() == null || this.ax.getRenderRequest().eb() == null || (optJSONObject = this.ax.getRenderRequest().eb().optJSONObject(ClickAreaSource.CREATIVE)) == null) ? null : st(optJSONObject.opt(uj));
        if (TextUtils.isEmpty(st2)) {
            st2 = this.sl.jf();
        }
        if (this.sl.g()) {
            com.byazt.cb.st.st().eb().from(this.sl.ix).type(2).converter(new l(this.v, this.sl.q())).to(new ix(view, this));
        } else if (!TextUtils.isEmpty(st2)) {
            if (!st2.startsWith("http:") && !st2.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.ax;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    str = this.ax.getRenderRequest().gi();
                }
                st2 = lg.ix(st2, str);
            }
            ax type = com.byazt.cb.st.st().eb().from(st2).type(2);
            st(type);
            if (com.byazt.xf.k.st()) {
                type.to(new st(view, this.ax, this.t));
            } else if ((view instanceof FrameLayout) && TextUtils.equals(this.t.m().getType(), "vessel")) {
                if (com.byazt.qh.m.ix(st2)) {
                    this.i = new GifView(this.v);
                } else {
                    this.i = new ImageView(this.v);
                }
                ((FrameLayout) view).addView(this.i, new FrameLayout.LayoutParams(-1, -1));
                type.type(3).to(new x() { // from class: com.byazt.jw.DynamicBaseWidgetImp.1
                    @Override // com.byazt.mr.x
                    public void onFailed(int i, String str2, Throwable th) {
                    }

                    @Override // com.byazt.mr.x
                    public void onSuccess(e eVar) {
                        Object result = eVar.getResult();
                        if (result instanceof byte[]) {
                            DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                            re.ix(DynamicBaseWidgetImp.this.i, (byte[]) result, dynamicBaseWidgetImp.mi, dynamicBaseWidgetImp.dm);
                        }
                    }
                }, 4);
            } else {
                st(type, view);
            }
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.sl.z() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.byazt.jw.DynamicBaseWidgetImp.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DynamicBaseWidgetImp.this.sl.vr() > 0) {
                            DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                            Drawable ix2 = dynamicBaseWidgetImp.ix(dynamicBaseWidgetImp.ax.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.sl.vr())));
                            if (ix2 == null) {
                                DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                                ix2 = dynamicBaseWidgetImp2.st(true, dynamicBaseWidgetImp2.ax.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.sl.vr())));
                            }
                            if (ix2 != null) {
                                view.setBackground(ix2);
                                return;
                            }
                            View view2 = view;
                            DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                            view2.setBackground(dynamicBaseWidgetImp3.st(true, dynamicBaseWidgetImp3.ax.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.sl.z() * 1000.0d));
        }
        View view2 = this.ek;
        if (view2 != null) {
            view2.setPadding((int) com.byazt.qh.dm.st(this.v, this.sl.l()), (int) com.byazt.qh.dm.st(this.v, this.sl.ix()), (int) com.byazt.qh.dm.st(this.v, this.sl.k()), (int) com.byazt.qh.dm.st(this.v, this.sl.st()));
        }
        if (this.e || this.sl.ax() > 0.0d) {
            setShouldInvisible(true);
            view.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.mi, this.dm);
    }

    @Override // com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.ek;
        if (view == null) {
            view = this;
        }
        double g2 = this.t.m().eb().g();
        if (g2 < 90.0d && g2 > 0.0d) {
            com.byazt.hd.lg.ix().postDelayed(new Runnable() { // from class: com.byazt.jw.DynamicBaseWidgetImp.4
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp.this.setVisibility(8);
                }
            }, (long) (g2 * 1000.0d));
        }
        st(this.t.m().eb().q(), view);
        if (!TextUtils.isEmpty(this.sl.tp())) {
            lg();
        }
        super.onAttachedToWindow();
    }

    @Override // com.byazt.jw.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.st);
            removeCallbacks(this.ix);
        } catch (Exception unused) {
        }
    }

    private String st(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return st(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return st((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private void st(ax axVar, final View view) {
        axVar.to(new x<Bitmap>() { // from class: com.byazt.jw.DynamicBaseWidgetImp.3
            @Override // com.byazt.mr.x
            public void onFailed(int i, String str, Throwable th) {
            }

            @Override // com.byazt.mr.x
            public void onSuccess(e<Bitmap> eVar) {
                DynamicRootView dynamicRootView = DynamicBaseWidgetImp.this.ax;
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().re()) && !"splash_ad".equals(DynamicBaseWidgetImp.this.ax.getRenderRequest().re())) {
                    view.setBackground(new BitmapDrawable(eVar.getResult()));
                } else {
                    if (!com.byazt.xf.k.st()) {
                        view.setBackground(new BitmapDrawable(eVar.getResult()));
                        return;
                    }
                    view.setBackground(new com.byazt.jw.st(eVar.getResult(), ((DynamicRoot) DynamicBaseWidgetImp.this.ax.getChildAt(0)).st));
                }
            }
        });
    }

    private static void st(ax axVar) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            axVar.config(Bitmap.Config.ARGB_8888);
        }
    }

    private void st(double d, final View view) {
        if (d > 0.0d) {
            com.byazt.hd.lg.ix().postDelayed(new Runnable() { // from class: com.byazt.jw.DynamicBaseWidgetImp.5
                @Override // java.lang.Runnable
                public void run() {
                    if (DynamicBaseWidgetImp.this.t.m().eb().dv() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    DynamicBaseWidgetImp.this.setVisibility(0);
                }
            }, (long) (d * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof InteractViewContainer) {
                viewGroup.removeViewAt(i);
            }
        }
    }
}
