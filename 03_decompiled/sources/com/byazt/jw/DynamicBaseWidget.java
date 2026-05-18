package com.byazt.jw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import com.byazt.ft.mi;
import com.byazt.ft.re;
import com.byazt.hd.ax;
import com.byazt.hd.x;
import com.byazt.ty.t;
import com.bytedance.component.sdk.annotation.ColorInt;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 54, 1808})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class DynamicBaseWidget extends FrameLayout implements com.byazt.nw.ix, eb, k {
    public static final View.OnTouchListener p = new View.OnTouchListener() { // from class: com.byazt.jw.DynamicBaseWidget.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    public static final View.OnClickListener x = new View.OnClickListener() { // from class: com.byazt.jw.DynamicBaseWidget.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    public DynamicRootView ax;
    public int dm;
    public boolean e;
    public float eb;
    public View ek;
    public com.byazt.nw.st f;
    public float g;
    public boolean i;
    public float ix;
    public com.byazt.fd.ix iy;
    public x jf;
    public float k;
    public float l;
    public int lg;
    public int m;
    public int mi;
    public float q;
    public float re;
    public mi sl;
    public float st;
    public dm t;
    public Context v;

    public DynamicBaseWidget(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context);
        this.i = true;
        this.v = context;
        this.ax = dynamicRootView;
        this.t = dmVar;
        this.l = dmVar.re();
        this.k = dmVar.mi();
        this.eb = dmVar.dm();
        this.re = dmVar.lg();
        this.lg = (int) com.byazt.qh.dm.st(this.v, this.l);
        this.m = (int) com.byazt.qh.dm.st(this.v, this.k);
        this.mi = (int) com.byazt.qh.dm.st(this.v, this.eb);
        this.dm = (int) com.byazt.qh.dm.st(this.v, this.re);
        mi miVar = new mi(dmVar.m());
        this.sl = miVar;
        if (miVar.f() > 0) {
            this.mi += this.sl.f() * 2;
            this.dm += this.sl.f() * 2;
            this.lg -= this.sl.f();
            this.m -= this.sl.f();
            List<dm> v = dmVar.v();
            if (v != null) {
                for (dm dmVar2 : v) {
                    dmVar2.l(dmVar2.re() + com.byazt.qh.dm.ix(this.v, this.sl.f()));
                    dmVar2.k(dmVar2.mi() + com.byazt.qh.dm.ix(this.v, this.sl.f()));
                    dmVar2.st(com.byazt.qh.dm.ix(this.v, this.sl.f()));
                    dmVar2.ix(com.byazt.qh.dm.ix(this.v, this.sl.f()));
                }
            }
        }
        this.e = this.sl.ax() > 0.0d;
        this.f = new com.byazt.nw.st();
    }

    private void lg() {
        if (isShown()) {
            int st = com.byazt.dd.st.st(this.sl);
            if (st == 2) {
                if (this.jf == null) {
                    this.jf = new x(getContext().getApplicationContext(), 1, this.i);
                }
                this.jf.st(new x.st() { // from class: com.byazt.jw.DynamicBaseWidget.3
                    @Override // com.byazt.hd.x.st
                    public void st(int i) {
                        if (i == 1 && DynamicBaseWidget.this.isShown()) {
                            DynamicBaseWidget.this.m();
                        }
                    }
                });
                t renderRequest = this.ax.getRenderRequest();
                if (renderRequest != null) {
                    this.jf.st(renderRequest.f());
                    this.jf.eb(renderRequest.x());
                    this.jf.l(renderRequest.i());
                    this.jf.ix(renderRequest.g());
                    this.jf.re(renderRequest.c());
                    this.jf.st(renderRequest.jf());
                    this.jf.ix(renderRequest.p());
                }
            } else if (st == 3) {
                if (this.jf == null) {
                    this.jf = new x(getContext().getApplicationContext(), 2, this.i);
                }
                this.jf.st(new x.st() { // from class: com.byazt.jw.DynamicBaseWidget.4
                    @Override // com.byazt.hd.x.st
                    public void st(int i) {
                        if (i == 2 && DynamicBaseWidget.this.isShown()) {
                            DynamicBaseWidget.this.m();
                        }
                    }
                });
                t renderRequest2 = this.ax.getRenderRequest();
                if (renderRequest2 != null) {
                    this.jf.ix(renderRequest2.g());
                    this.jf.re(renderRequest2.c());
                    this.jf.st(renderRequest2.jf());
                    this.jf.ix(renderRequest2.p());
                }
            }
            x xVar = this.jf;
            if (xVar != null) {
                DynamicRootView dynamicRootView = this.ax;
                if (dynamicRootView == null) {
                    xVar.st(0);
                    return;
                }
                t renderRequest3 = dynamicRootView.getRenderRequest();
                if (renderRequest3 != null) {
                    this.jf.st(renderRequest3.z());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            View view = this.ek;
            if (view == null) {
                view = this;
            }
            view.setOnClickListener((View.OnClickListener) getDynamicClickListener());
            view.performClick();
            view.setOnClickListener(x);
        } catch (Exception unused) {
        }
    }

    public void eb() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mi, this.dm);
        layoutParams.topMargin = this.m;
        int i = this.lg;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public Drawable getBackgroundDrawable() {
        return st(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.e;
    }

    public int getClickArea() {
        return this.sl.gi();
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.byazt.qf.st getDynamicClickListener() {
        return this.ax.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.dm;
    }

    public re getDynamicLayoutBrickValue() {
        com.byazt.ft.eb m;
        dm dmVar = this.t;
        if (dmVar == null || (m = dmVar.m()) == null) {
            return null;
        }
        return m.eb();
    }

    public int getDynamicWidth() {
        return this.mi;
    }

    public String getImageObjectFit() {
        return this.sl.an();
    }

    @Override // com.byazt.nw.ix
    public float getMarqueeValue() {
        return this.q;
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(st(ix(this.sl.ut().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.byazt.nw.ix
    public float getRippleValue() {
        return this.st;
    }

    @Override // com.byazt.nw.ix
    public float getShineValue() {
        return this.ix;
    }

    public float getStretchValue() {
        return this.g;
    }

    public void ix(View view) {
        re eb;
        dm dmVar = this.t;
        if (dmVar == null || (eb = dmVar.m().eb()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(eb.h()));
    }

    public boolean k() {
        mi miVar = this.sl;
        return (miVar == null || miVar.gi() == 0) ? false : true;
    }

    public boolean l() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.ek;
        if (view == null) {
            view = this;
        }
        if (k()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = p;
            onClickListener = x;
        }
        if (onTouchListener != null && onClickListener != null) {
            view.setOnTouchListener(onTouchListener);
            view.setOnClickListener(onClickListener);
            int st = com.byazt.dd.st.st(this.sl);
            if (st == 2 || st == 3) {
                view.setOnClickListener(x);
            } else {
                view.setOnClickListener(onClickListener);
            }
        }
        st(view);
        ix(view);
        return true;
    }

    public boolean mi() {
        dm dmVar = this.t;
        return dmVar == null || dmVar.m() == null || this.t.m().eb() == null || this.t.m().eb().dv() == null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        re();
        lg();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ix();
        super.onDetachedFromWindow();
        if (this.jf != null) {
            DynamicRootView dynamicRootView = this.ax;
            if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                this.jf.ix(0);
            } else {
                this.jf.ix(this.ax.getRenderRequest().z());
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f.st(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.byazt.nw.st stVar = this.f;
        View view = this.ek;
        if (view == null) {
            view = this;
        }
        stVar.st(view, i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.jf != null) {
            DynamicRootView dynamicRootView = this.ax;
            if (dynamicRootView == null || dynamicRootView.getRenderRequest() == null) {
                if (z) {
                    this.jf.st(0);
                    return;
                } else {
                    this.jf.ix(0);
                    return;
                }
            }
            if (z) {
                this.jf.st(this.ax.getRenderRequest().z());
            } else {
                this.jf.ix(this.ax.getRenderRequest().z());
            }
        }
    }

    public void re() {
        if (mi()) {
            return;
        }
        View view = this.ek;
        if (view == null) {
            view = this;
        }
        com.byazt.fd.ix ixVar = new com.byazt.fd.ix(view, this.t.m().eb().dv());
        this.iy = ixVar;
        ixVar.st();
    }

    public void setCanUseSensor(boolean z) {
        this.i = z;
    }

    public void setMarqueeValue(float f) {
        this.q = f;
        postInvalidate();
    }

    public void setRippleValue(float f) {
        this.st = f;
        postInvalidate();
    }

    public void setShineValue(float f) {
        this.ix = f;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z) {
        this.e = z;
    }

    public void setStretchValue(float f) {
        this.g = f;
        this.f.st(this, f);
    }

    public boolean st() {
        dm();
        eb();
        l();
        return true;
    }

    private List<String> ix(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z = true;
            } else if (str.charAt(i3) == ')' && i - 1 == 0 && z) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z = false;
            }
        }
        return arrayList;
    }

    public void st(int i) {
        mi miVar = this.sl;
        if (miVar != null && miVar.st(i)) {
            dm();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof DynamicBaseWidget)) {
                    ((DynamicBaseWidget) childAt).st(i);
                }
            }
        }
    }

    public void ix() {
        com.byazt.fd.ix ixVar = this.iy;
        if (ixVar != null) {
            ixVar.ix();
        }
    }

    public void st(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.t.dm());
            jSONObject.put("height", this.t.lg());
            if (com.byazt.xf.k.st()) {
                view.setTag(com.byazt.ez.st.g, this.sl.by());
                view.setTag(com.byazt.ez.st.jf, this.t.m().getType());
                view.setTag(com.byazt.ez.st.i, this.t.l());
                view.setTag(com.byazt.ez.st.p, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.sl.by());
            view.setTag(2097610715, this.t.m().getType());
            view.setTag(2097610714, this.t.l());
            view.setTag(2097610713, jSONObject.toString());
            int st = com.byazt.dd.st.st(this.sl);
            if (st == 1) {
                view.setTag(2097610707, new Pair(this.sl.c(), Long.valueOf(this.sl.dw())));
                view.setTag(2097610708, Integer.valueOf(st));
            }
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    public Drawable st(boolean z, String str) {
        String[] split;
        int[] iArr;
        int qj;
        if (!TextUtils.isEmpty(this.sl.ut())) {
            try {
                String ut = this.sl.ut();
                String substring = ut.substring(ut.indexOf("(") + 1, ut.length() - 1);
                if (substring.contains("rgba") && substring.contains("%")) {
                    split = new String[]{substring.substring(0, substring.indexOf(",")).trim(), substring.substring(substring.indexOf(",") + 1, substring.indexOf("%") + 1).trim(), substring.substring(substring.indexOf("%") + 2).trim()};
                    iArr = new int[]{mi.st(split[1]), mi.st(split[2])};
                } else {
                    split = substring.split(", ");
                    iArr = new int[]{mi.st(split[1].substring(0, 7)), mi.st(split[2].substring(0, 7))};
                }
                try {
                    double parseDouble = Double.parseDouble(substring.substring(substring.indexOf("linear-gradient(") + 1, substring.indexOf("deg")));
                    if (parseDouble > 225.0d && parseDouble < 315.0d) {
                        int i = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable st = st(st(split[0]), iArr);
                st.setShape(0);
                st.setCornerRadius(com.byazt.qh.dm.st(this.v, this.sl.ek()));
                return st;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float st2 = com.byazt.qh.dm.st(this.v, this.sl.ek());
        drawable.setCornerRadius(st2);
        if (st2 < 1.0f) {
            float st3 = com.byazt.qh.dm.st(this.v, this.sl.ab());
            float st4 = com.byazt.qh.dm.st(this.v, this.sl.wy());
            float st5 = com.byazt.qh.dm.st(this.v, this.sl.mp());
            float st6 = com.byazt.qh.dm.st(this.v, this.sl.y());
            float[] fArr = new float[8];
            if (st3 > 0.0f) {
                fArr[0] = st3;
                fArr[1] = st3;
            }
            if (st4 > 0.0f) {
                fArr[2] = st4;
                fArr[3] = st4;
            }
            if (st5 > 0.0f) {
                fArr[4] = st5;
                fArr[5] = st5;
            }
            if (st6 > 0.0f) {
                fArr[6] = st6;
                fArr[7] = st6;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z) {
            qj = Color.parseColor(str);
        } else {
            qj = this.sl.qj();
        }
        drawable.setColor(qj);
        if (this.sl.iy() > 0.0f) {
            drawable.setStroke((int) com.byazt.qh.dm.st(this.v, this.sl.iy()), this.sl.e());
        } else if (this.sl.f() > 0) {
            drawable.setStroke(this.sl.f(), this.sl.e());
            drawable.setAlpha(50);
            if (TextUtils.equals(this.t.m().getType(), "video-vd")) {
                setLayerType(1, null);
                return new l((int) st2, this.sl.f());
            }
        }
        return drawable;
    }

    public ix st(Bitmap bitmap) {
        return new st(bitmap, null);
    }

    private Drawable[] st(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = split.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = mi.st(split[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable st = st(st(split[0]), iArr);
                st.setShape(0);
                st.setCornerRadius(com.byazt.qh.dm.st(this.v, this.sl.ek()));
                drawableArr[(list.size() - 1) - i] = st;
            }
        }
        return drawableArr;
    }

    public GradientDrawable st(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    public GradientDrawable.Orientation st(String str) {
        try {
            int parseFloat = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (parseFloat <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseFloat <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseFloat <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }
}
