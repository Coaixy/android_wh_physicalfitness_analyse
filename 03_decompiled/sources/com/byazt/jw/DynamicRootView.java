package com.byazt.jw;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.ft.dm;
import com.byazt.ft.re;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.byazt.ty.ax;
import com.byazt.ty.t;
import com.byazt.ty.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 54, 1438})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicRootView extends FrameLayout implements com.byazt.ez.k, com.byazt.sr.st {
    public int ax;
    public com.byazt.ez.ix dm;
    public Context e;
    public DynamicBaseWidget eb;
    public t ek;
    public Map<Integer, String> f;
    public boolean ix;
    public String iy;
    public v k;
    public View l;
    public ViewGroup lg;
    public int m;
    public ThemeStatusBroadcastReceiver mi;
    public com.byazt.qf.st re;
    public com.byazt.ez.eb sl;
    public final ax st;
    public int t;
    public List<com.byazt.ez.l> v;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, t tVar, com.byazt.qf.st stVar) {
        super(context);
        this.lg = null;
        this.m = 0;
        this.v = new ArrayList();
        this.t = 0;
        this.ax = 0;
        this.e = context;
        ax axVar = new ax();
        this.st = axVar;
        axVar.st(2);
        this.re = stVar;
        stVar.st(this);
        this.mi = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.st(this);
        this.ix = z;
        this.ek = tVar;
    }

    @Override // com.byazt.sr.st
    public void b_(int i) {
        DynamicBaseWidget dynamicBaseWidget = this.eb;
        if (dynamicBaseWidget == null) {
            return;
        }
        dynamicBaseWidget.st(i);
    }

    public String getBgColor() {
        return this.iy;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.f;
    }

    public com.byazt.qf.st getDynamicClickListener() {
        return this.re;
    }

    public int getLogoUnionHeight() {
        return this.t;
    }

    public v getRenderListener() {
        return this.k;
    }

    public t getRenderRequest() {
        return this.ek;
    }

    public int getScoreCountWithIcon() {
        return this.ax;
    }

    public ViewGroup getTimeOut() {
        return this.lg;
    }

    public List<com.byazt.ez.l> getTimeOutListener() {
        return this.v;
    }

    public int getTimedown() {
        return this.m;
    }

    public void ix() {
        st(this.eb, 4);
    }

    public void setBgColor(String str) {
        this.iy = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.f = map;
    }

    public void setDislikeView(View view) {
        this.re.ix(view);
    }

    public void setLogoUnionHeight(int i) {
        this.t = i;
    }

    public void setMuteListener(com.byazt.ez.ix ixVar) {
        this.dm = ixVar;
    }

    public void setRenderListener(v vVar) {
        this.k = vVar;
        this.re.st(vVar);
    }

    public void setScoreCountWithIcon(int i) {
        this.ax = i;
    }

    @Override // com.byazt.ez.k
    public void setSoundMute(boolean z) {
        com.byazt.ez.ix ixVar = this.dm;
        if (ixVar != null) {
            ixVar.setSoundMute(z);
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.lg = viewGroup;
    }

    public void setTimeOutListener(com.byazt.ez.l lVar) {
        this.v.add(lVar);
    }

    public void setTimeUpdate(int i) {
        this.sl.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.m = i;
    }

    public void setVideoListener(com.byazt.ez.eb ebVar) {
        this.sl = ebVar;
    }

    public void st(dm dmVar, int i) {
        this.eb = st(dmVar, this, i);
        this.st.st(true);
        this.st.st(this.eb.eb);
        this.st.ix(this.eb.re);
        this.st.st(this.l);
        this.k.st(this.st);
    }

    public DynamicBaseWidget st(dm dmVar, ViewGroup viewGroup, int i) {
        if (dmVar == null) {
            return null;
        }
        List<dm> v = dmVar.v();
        DynamicBaseWidget st = com.byazt.lz.ix.st(this.e, this, dmVar);
        if (st instanceof DynamicUnKnowView) {
            st(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        st(dmVar);
        st.st();
        if (viewGroup != null) {
            viewGroup.addView(st);
            st(viewGroup, dmVar);
        }
        if (v == null || v.size() <= 0) {
            return null;
        }
        Iterator<dm> it = v.iterator();
        while (it.hasNext()) {
            st(it.next(), st, i);
        }
        return st;
    }

    private void st(dm dmVar) {
        re eb;
        com.byazt.ft.eb m = dmVar.m();
        if (m == null || (eb = m.eb()) == null) {
            return;
        }
        this.st.ix(eb.h());
    }

    private void st(ViewGroup viewGroup, dm dmVar) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !dmVar.x()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void st(double d, double d2, double d3, double d4, float f) {
        this.st.l(d);
        this.st.k(d2);
        this.st.eb(d3);
        this.st.re(d4);
        this.st.st(f);
        this.st.ix(f);
        this.st.l(f);
        this.st.k(f);
    }

    public void st(int i, String str) {
        this.st.st(false);
        this.st.ix(i);
        this.st.st(str);
        this.k.st(this.st);
    }

    public void st() {
        st(this.eb, 0);
    }

    public void st(DynamicBaseWidget dynamicBaseWidget, int i) {
        if (dynamicBaseWidget == null) {
            return;
        }
        if (dynamicBaseWidget.getBeginInvisibleAndShow()) {
            dynamicBaseWidget.setVisibility(i);
            View view = dynamicBaseWidget.ek;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = dynamicBaseWidget.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (dynamicBaseWidget.getChildAt(i2) instanceof DynamicBaseWidget) {
                st((DynamicBaseWidget) dynamicBaseWidget.getChildAt(i2), i);
            }
        }
    }

    @Override // com.byazt.ez.k
    public void st(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.v.size(); i3++) {
            if (this.v.get(i3) != null) {
                this.v.get(i3).st(charSequence, i == 1, i2, z);
            }
        }
    }
}
