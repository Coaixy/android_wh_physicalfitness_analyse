package com.byakv.o;

import com.byazt.ic.st;
import com.byazt.ujz.ax;
import com.byazt.ujz.dm;
import com.byazt.ujz.eb;
import com.byazt.ujz.ix;
import com.byazt.ujz.k;
import com.byazt.ujz.l;
import com.byazt.ujz.m;
import com.byazt.ujz.mi;
import com.byazt.ujz.re;
import com.byazt.ujz.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@st
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class YogaNodeJNIBase extends m implements Cloneable {

    @st
    public float[] arr;
    public ix eb;
    public YogaNodeJNIBase ix;
    public mi k;
    public List<YogaNodeJNIBase> l;

    @st
    public int mLayoutDirection;
    public boolean mi;
    public Object re;
    public long st;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.mi = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.st = j;
    }

    @st
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.l;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.l.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.ix = this;
        return yogaNodeJNIBase.st;
    }

    @st
    public final float baseline(float f, float f2) {
        return this.eb.st(this, f, f2);
    }

    @Override // com.byazt.ujz.m
    public void dm(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void eb(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase ix(int i) {
        List<YogaNodeJNIBase> list = this.l;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase remove = list.remove(i);
        remove.ix = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.st, remove.st);
        return remove;
    }

    @Override // com.byazt.ujz.m
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase st(int i) {
        List<YogaNodeJNIBase> list = this.l;
        if (list != null) {
            return list.get(i);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @Override // com.byazt.ujz.m
    public void lg(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void m(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.st, f);
    }

    @st
    public final long measure(float f, int i, float f2, int i2) {
        if (sl()) {
            return this.k.st(this, f, dm.st(i), f2, dm.st(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.byazt.ujz.m
    public void mi(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void re(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void sl(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase ix() {
        return this.ix;
    }

    @Override // com.byazt.ujz.m
    public float dm() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.byazt.ujz.m
    public void eb() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.st);
    }

    @Override // com.byazt.ujz.m
    public float lg() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.byazt.ujz.m
    public Object m() {
        return this.re;
    }

    @Override // com.byazt.ujz.m
    public float mi() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.byazt.ujz.m
    public float re() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    public boolean sl() {
        return this.k != null;
    }

    @Override // com.byazt.ujz.m
    public int st() {
        List<YogaNodeJNIBase> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.byazt.ujz.m
    public void v(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void ix(com.byazt.ujz.st stVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.st, stVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(m mVar, int i) {
        if (mVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) mVar;
            if (yogaNodeJNIBase.ix == null) {
                if (this.l == null) {
                    this.l = new ArrayList(4);
                }
                this.l.add(i, yogaNodeJNIBase);
                yogaNodeJNIBase.ix = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.st, yogaNodeJNIBase.st, i);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @Override // com.byazt.ujz.m
    public void ix(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void l(com.byazt.ujz.st stVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.st, stVar.st());
    }

    @Override // com.byazt.ujz.m
    public void ix(k kVar, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.st, kVar.st(), f);
    }

    @Override // com.byazt.ujz.m
    public void l(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void k(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void l() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.st);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.byazt.ujz.m
    public void k() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.st);
    }

    @Override // com.byazt.ujz.m
    public void l(k kVar, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.st, kVar.st(), f);
    }

    @Override // com.byazt.ujz.m
    public int st(m mVar) {
        List<YogaNodeJNIBase> list = this.l;
        if (list == null) {
            return -1;
        }
        return list.indexOf(mVar);
    }

    @Override // com.byazt.ujz.m
    public void st(float f, float f2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            List<YogaNodeJNIBase> list = ((YogaNodeJNIBase) arrayList.get(i)).l;
            if (list != null) {
                Iterator<YogaNodeJNIBase> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].st;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.st, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.byazt.ujz.m
    public void st(l lVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.st, lVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(eb ebVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.st, ebVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(re reVar) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.st, reVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(com.byazt.ujz.st stVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.st, stVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(t tVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.st, tVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(ax axVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.st, axVar.st());
    }

    @Override // com.byazt.ujz.m
    public void st(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.st, f);
    }

    @Override // com.byazt.ujz.m
    public void st(k kVar, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.st, kVar.st(), f);
    }

    @Override // com.byazt.ujz.m
    public void st(mi miVar) {
        this.k = miVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.st, miVar != null);
    }

    @Override // com.byazt.ujz.m
    public void st(boolean z) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.st, z);
    }

    @Override // com.byazt.ujz.m
    public void st(Object obj) {
        this.re = obj;
    }
}
