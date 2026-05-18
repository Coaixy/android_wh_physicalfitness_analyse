package com.byazt.pxn;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.pxn.YogaLayout;
import com.byazt.ujz.m;
import com.byazt.ujz.mi;
import com.byazt.ujz.v;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 261, 2353})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class VirtualYogaLayout extends ViewGroup {
    public final Map<View, m> ix;
    public final m l;
    public final List<View> st;

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof VirtualYogaLayout) {
            VirtualYogaLayout virtualYogaLayout = (VirtualYogaLayout) view;
            virtualYogaLayout.st(this);
            m yogaNode = virtualYogaLayout.getYogaNode();
            m mVar = this.l;
            mVar.st(yogaNode, mVar.st());
            return;
        }
        m st = v.st();
        YogaLayout.st(new YogaLayout.st(layoutParams), st, view);
        st.st(view);
        st.st((mi) new YogaLayout.ix());
        m mVar2 = this.l;
        mVar2.st(st, mVar2.st());
        st(view, st);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof YogaLayout.st;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new YogaLayout.st(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new YogaLayout.st(layoutParams);
    }

    public m getYogaNode() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }

    public void st(View view, m mVar) {
        this.st.add(view);
        this.ix.put(view, mVar);
    }

    public void st(ViewGroup viewGroup) {
        if (viewGroup instanceof VirtualYogaLayout) {
            for (View view : this.st) {
                ((VirtualYogaLayout) viewGroup).st(view, this.ix.get(view));
            }
        } else if (viewGroup instanceof YogaLayout) {
            for (View view2 : this.st) {
                ((YogaLayout) viewGroup).st(view2, this.ix.get(view2));
            }
        } else {
            throw new RuntimeException("VirtualYogaLayout cannot transfer children to ViewGroup of type " + viewGroup.getClass().getCanonicalName() + ".  Must either be a VirtualYogaLayout or a YogaLayout.");
        }
        this.st.clear();
    }
}
