package com.byazt.rl;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.byazt.brl.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 289, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static final /* synthetic */ boolean l = true;
    public boolean[] eb;
    public long[] ix;
    public final com.byazt.rl.st k;
    public long[] re;
    public int[] st;

    @com.byazt.od.st(st = {0, 1, 289, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static class ix implements Comparable<ix> {
        public int ix;
        public int st;

        private ix() {
        }

        @Override // java.lang.Comparable
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compareTo(ix ixVar) {
            int i = this.ix;
            int i2 = ixVar.ix;
            return i != i2 ? i - i2 : this.st - ixVar.st;
        }

        public String toString() {
            return "Order{order=" + this.ix + ", index=" + this.st + '}';
        }
    }

    @com.byazt.od.st(st = {0, 1, 289, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public int ix;
        public List<l> st;

        public void st() {
            this.st = null;
            this.ix = 0;
        }
    }

    public k(com.byazt.rl.st stVar) {
        this.k = stVar;
    }

    private int eb(com.byazt.rl.ix ixVar, boolean z) {
        return z ? ixVar.ax() : ixVar.t();
    }

    private int k(boolean z) {
        return z ? this.k.getPaddingBottom() : this.k.getPaddingEnd();
    }

    private int l(boolean z) {
        return z ? this.k.getPaddingTop() : this.k.getPaddingStart();
    }

    private int re(com.byazt.rl.ix ixVar, boolean z) {
        return z ? ixVar.e() : ixVar.ek();
    }

    public int ix(long j) {
        return (int) (j >> 32);
    }

    public int st(long j) {
        return (int) j;
    }

    public long ix(int i, int i2) {
        return (i & KeyboardMap.kValueMask) | (i2 << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] st(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.k.getFlexItemCount();
        List<ix> ix2 = ix(flexItemCount);
        ix ixVar = new ix();
        if (view == null || !(layoutParams instanceof com.byazt.rl.ix)) {
            ixVar.ix = 1;
        } else {
            ixVar.ix = ((com.byazt.rl.ix) layoutParams).l();
        }
        if (i == -1 || i == flexItemCount) {
            ixVar.st = flexItemCount;
        } else if (i < this.k.getFlexItemCount()) {
            ixVar.st = i;
            while (i < flexItemCount) {
                ix2.get(i).st++;
                i++;
            }
        } else {
            ixVar.st = flexItemCount;
        }
        ix2.add(ixVar);
        return st(flexItemCount + 1, ix2, sparseIntArray);
    }

    private List<ix> ix(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.byazt.rl.ix ixVar = (com.byazt.rl.ix) this.k.st(i2).getLayoutParams();
            ix ixVar2 = new ix();
            ixVar2.ix = ixVar.l();
            ixVar2.st = i2;
            arrayList.add(ixVar2);
        }
        return arrayList;
    }

    private int k(com.byazt.rl.ix ixVar, boolean z) {
        if (z) {
            return ixVar.ek();
        }
        return ixVar.e();
    }

    private int l(com.byazt.rl.ix ixVar, boolean z) {
        if (z) {
            return ixVar.t();
        }
        return ixVar.ax();
    }

    private void l(int i) {
        boolean[] zArr = this.eb;
        if (zArr == null) {
            this.eb = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.eb = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean ix(SparseIntArray sparseIntArray) {
        int flexItemCount = this.k.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View st2 = this.k.st(i);
            if (st2 != null && ((com.byazt.rl.ix) st2.getLayoutParams()).l() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public void ix(st stVar, int i, int i2) {
        st(stVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<l>) null);
    }

    private int ix(boolean z) {
        if (z) {
            return this.k.getPaddingEnd();
        }
        return this.k.getPaddingBottom();
    }

    public int[] st(SparseIntArray sparseIntArray) {
        int flexItemCount = this.k.getFlexItemCount();
        return st(flexItemCount, ix(flexItemCount), sparseIntArray);
    }

    private int ix(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] st(int i, List<ix> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (ix ixVar : list) {
            int i3 = ixVar.st;
            iArr[i2] = i3;
            sparseIntArray.append(i3, ixVar.ix);
            i2++;
        }
        return iArr;
    }

    private int ix(com.byazt.rl.ix ixVar, boolean z) {
        if (z) {
            return ixVar.ix();
        }
        return ixVar.st();
    }

    private void ix(int i, int i2, l lVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8 = lVar.eb;
        float f = lVar.v;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i8) {
            return;
        }
        float f3 = (i8 - i3) / f;
        lVar.eb = i4 + lVar.re;
        if (!z) {
            lVar.mi = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < lVar.dm) {
            int i11 = lVar.ek + i9;
            View ix2 = this.k.ix(i11);
            if (ix2 == null || ix2.getVisibility() == 8) {
                i5 = i8;
                i6 = i9;
            } else {
                com.byazt.rl.ix ixVar = (com.byazt.rl.ix) ix2.getLayoutParams();
                int flexDirection = this.k.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = ix2.getMeasuredHeight();
                    long[] jArr = this.re;
                    if (jArr != null) {
                        measuredHeight = ix(jArr[i11]);
                    }
                    int measuredWidth = ix2.getMeasuredWidth();
                    long[] jArr2 = this.re;
                    if (jArr2 != null) {
                        measuredWidth = st(jArr2[i11]);
                    }
                    if (this.eb[i11] || ixVar.eb() <= f2) {
                        i5 = i8;
                        i6 = i9;
                    } else {
                        float eb = measuredHeight - (ixVar.eb() * f3);
                        if (i9 == lVar.dm - 1) {
                            eb += f4;
                            f4 = f2;
                        }
                        int round = Math.round(eb);
                        if (round < ixVar.dm()) {
                            round = ixVar.dm();
                            this.eb[i11] = true;
                            lVar.v -= ixVar.eb();
                            i5 = i8;
                            i6 = i9;
                            z2 = true;
                        } else {
                            f4 += eb - round;
                            i5 = i8;
                            i6 = i9;
                            double d = f4;
                            if (d > 1.0d) {
                                round++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                round--;
                                f4 += 1.0f;
                            }
                        }
                        int st2 = st(i, ixVar, lVar.t);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        ix2.measure(st2, makeMeasureSpec);
                        measuredWidth = ix2.getMeasuredWidth();
                        int measuredHeight2 = ix2.getMeasuredHeight();
                        st(i11, st2, makeMeasureSpec, ix2);
                        measuredHeight = measuredHeight2;
                    }
                    i7 = Math.max(i10, measuredWidth + ixVar.t() + ixVar.ek() + this.k.st(ix2));
                    lVar.eb += measuredHeight + ixVar.ax() + ixVar.e();
                } else {
                    i5 = i8;
                    int i12 = i9;
                    int measuredWidth2 = ix2.getMeasuredWidth();
                    long[] jArr3 = this.re;
                    if (jArr3 != null) {
                        measuredWidth2 = st(jArr3[i11]);
                    }
                    int measuredHeight3 = ix2.getMeasuredHeight();
                    long[] jArr4 = this.re;
                    if (jArr4 != null) {
                        measuredHeight3 = ix(jArr4[i11]);
                    }
                    if (this.eb[i11] || ixVar.eb() <= 0.0f) {
                        i6 = i12;
                    } else {
                        float eb2 = measuredWidth2 - (ixVar.eb() * f3);
                        i6 = i12;
                        if (i6 == lVar.dm - 1) {
                            eb2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(eb2);
                        if (round2 < ixVar.mi()) {
                            round2 = ixVar.mi();
                            this.eb[i11] = true;
                            lVar.v -= ixVar.eb();
                            z2 = true;
                        } else {
                            f4 += eb2 - round2;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                round2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                round2--;
                                f4 += 1.0f;
                            }
                        }
                        int ix3 = ix(i2, ixVar, lVar.t);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        ix2.measure(makeMeasureSpec2, ix3);
                        int measuredWidth3 = ix2.getMeasuredWidth();
                        int measuredHeight4 = ix2.getMeasuredHeight();
                        st(i11, makeMeasureSpec2, ix3, ix2);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int max = Math.max(i10, measuredHeight3 + ixVar.ax() + ixVar.e() + this.k.st(ix2));
                    lVar.eb += measuredWidth2 + ixVar.t() + ixVar.ek();
                    i7 = max;
                }
                lVar.mi = Math.max(lVar.mi, i7);
                i10 = i7;
            }
            i9 = i6 + 1;
            i8 = i5;
            f2 = 0.0f;
        }
        int i13 = i8;
        if (!z2 || i13 == lVar.eb) {
            return;
        }
        ix(i, i2, lVar, i3, i4, true);
    }

    public void st(st stVar, int i, int i2) {
        st(stVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<l>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void st(st stVar, int i, int i2, int i3, int i4, int i5, List<l> list) {
        int i6;
        st stVar2;
        int i7;
        int i8;
        int i9;
        List<l> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i;
        int i20 = i2;
        int i21 = i5;
        boolean st2 = this.k.st();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<l> arrayList = list == null ? new ArrayList() : list;
        stVar.st = arrayList;
        int i22 = i21 == -1 ? 1 : 0;
        int st3 = st(st2);
        int ix2 = ix(st2);
        int l2 = l(st2);
        int k = k(st2);
        l lVar = new l();
        int i23 = i4;
        lVar.ek = i23;
        int i24 = ix2 + st3;
        lVar.eb = i24;
        int flexItemCount = this.k.getFlexItemCount();
        int i25 = i22;
        int i26 = Integer.MIN_VALUE;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            if (i23 >= flexItemCount) {
                i6 = i28;
                stVar2 = stVar;
                break;
            }
            View ix3 = this.k.ix(i23);
            if (ix3 == null) {
                if (st(i23, flexItemCount, lVar)) {
                    st(arrayList, lVar, i23, i27);
                }
            } else if (ix3.getVisibility() == 8) {
                lVar.lg++;
                lVar.dm++;
                if (st(i23, flexItemCount, lVar)) {
                    st(arrayList, lVar, i23, i27);
                }
            } else {
                if (ix3 instanceof CompoundButton) {
                    st((CompoundButton) ix3);
                }
                com.byazt.rl.ix ixVar = (com.byazt.rl.ix) ix3.getLayoutParams();
                int i30 = flexItemCount;
                if (ixVar.re() == 4) {
                    lVar.ax.add(Integer.valueOf(i23));
                }
                int st4 = st(ixVar, st2);
                if (ixVar.sl() != -1.0f && mode == 1073741824) {
                    st4 = Math.round(size * ixVar.sl());
                }
                if (st2) {
                    int st5 = this.k.st(i19, i24 + l(ixVar, true) + k(ixVar, true), st4);
                    i7 = size;
                    i8 = mode;
                    int ix4 = this.k.ix(i20, l2 + k + eb(ixVar, true) + re(ixVar, true) + i27, ix(ixVar, true));
                    ix3.measure(st5, ix4);
                    st(i23, st5, ix4, ix3);
                    i9 = st5;
                } else {
                    i7 = size;
                    i8 = mode;
                    int st6 = this.k.st(i20, l2 + k + eb(ixVar, false) + re(ixVar, false) + i27, ix(ixVar, false));
                    int ix5 = this.k.ix(i19, l(ixVar, false) + i24 + k(ixVar, false), st4);
                    ix3.measure(st6, ix5);
                    st(i23, st6, ix5, ix3);
                    i9 = ix5;
                }
                st(ix3, i23);
                i28 = View.combineMeasuredStates(i28, ix3.getMeasuredState());
                int i31 = i27;
                int i32 = i24;
                l lVar2 = lVar;
                int i33 = i23;
                list2 = arrayList;
                int i34 = i9;
                if (st(ix3, i8, i7, lVar.eb, k(ixVar, st2) + st(ix3, st2) + l(ixVar, st2), ixVar, i33, i29, arrayList.size())) {
                    i23 = i33;
                    if (lVar2.ix() > 0) {
                        st(list2, lVar2, i23 > 0 ? i23 - 1 : 0, i31);
                        i27 = lVar2.mi + i31;
                    } else {
                        i27 = i31;
                    }
                    if (st2) {
                        if (ixVar.ix() == -1) {
                            com.byazt.rl.st stVar3 = this.k;
                            i10 = i2;
                            i11 = -1;
                            view = ix3;
                            view.measure(i34, stVar3.ix(i10, stVar3.getPaddingTop() + this.k.getPaddingBottom() + ixVar.ax() + ixVar.e() + i27, ixVar.ix()));
                            st(view, i23);
                        } else {
                            i10 = i2;
                            view = ix3;
                            i11 = -1;
                        }
                    } else {
                        i10 = i2;
                        view = ix3;
                        i11 = -1;
                        if (ixVar.st() == -1) {
                            com.byazt.rl.st stVar4 = this.k;
                            view.measure(stVar4.st(i10, stVar4.getPaddingLeft() + this.k.getPaddingRight() + ixVar.t() + ixVar.ek() + i27, ixVar.st()), i34);
                            st(view, i23);
                        }
                    }
                    lVar = new l();
                    i13 = 1;
                    lVar.dm = 1;
                    i12 = i32;
                    lVar.eb = i12;
                    lVar.ek = i23;
                    i15 = Integer.MIN_VALUE;
                    i14 = 0;
                } else {
                    i10 = i2;
                    i23 = i33;
                    view = ix3;
                    i11 = -1;
                    lVar = lVar2;
                    i12 = i32;
                    i13 = 1;
                    lVar.dm++;
                    i14 = i29 + 1;
                    i27 = i31;
                    i15 = i26;
                }
                lVar.iy = (lVar.iy ? 1 : 0) | (ixVar.k() != 0.0f ? i13 : 0);
                lVar.f = (lVar.f ? 1 : 0) | (ixVar.eb() != 0.0f ? i13 : 0);
                int[] iArr = this.st;
                if (iArr != null) {
                    iArr[i23] = list2.size();
                }
                lVar.eb += st(view, st2) + l(ixVar, st2) + k(ixVar, st2);
                lVar.m += ixVar.k();
                lVar.v += ixVar.eb();
                this.k.st(view, i23, i14, lVar);
                int max = Math.max(i15, ix(view, st2) + eb(ixVar, st2) + re(ixVar, st2) + this.k.st(view));
                lVar.mi = Math.max(lVar.mi, max);
                if (st2) {
                    if (this.k.getFlexWrap() != 2) {
                        lVar.sl = Math.max(lVar.sl, view.getBaseline() + ixVar.ax());
                    } else {
                        lVar.sl = Math.max(lVar.sl, (view.getMeasuredHeight() - view.getBaseline()) + ixVar.e());
                    }
                }
                i16 = i30;
                if (st(i23, i16, lVar)) {
                    st(list2, lVar, i23, i27);
                    i27 += lVar.mi;
                }
                i17 = i5;
                if (i17 == i11 || list2.size() <= 0 || list2.get(list2.size() - i13).e < i17 || i23 < i17 || i25 != 0) {
                    i18 = i3;
                } else {
                    i27 = -lVar.st();
                    i18 = i3;
                    i25 = i13;
                }
                if (i27 > i18 && i25 != 0) {
                    stVar2 = stVar;
                    i6 = i28;
                    break;
                }
                i29 = i14;
                i26 = max;
                i23++;
                i19 = i;
                flexItemCount = i16;
                i20 = i10;
                i24 = i12;
                arrayList = list2;
                size = i7;
                mode = i8;
                i21 = i17;
            }
            i7 = size;
            i8 = mode;
            i10 = i20;
            i17 = i21;
            i12 = i24;
            list2 = arrayList;
            i16 = flexItemCount;
            i23++;
            i19 = i;
            flexItemCount = i16;
            i20 = i10;
            i24 = i12;
            arrayList = list2;
            size = i7;
            mode = i8;
            i21 = i17;
        }
        stVar2.ix = i6;
    }

    private int ix(int i, com.byazt.rl.ix ixVar, int i2) {
        com.byazt.rl.st stVar = this.k;
        int ix2 = stVar.ix(i, stVar.getPaddingTop() + this.k.getPaddingBottom() + ixVar.ax() + ixVar.e() + i2, ixVar.ix());
        int size = View.MeasureSpec.getSize(ix2);
        if (size > ixVar.m()) {
            return View.MeasureSpec.makeMeasureSpec(ixVar.m(), View.MeasureSpec.getMode(ix2));
        }
        return size < ixVar.dm() ? View.MeasureSpec.makeMeasureSpec(ixVar.dm(), View.MeasureSpec.getMode(ix2)) : ix2;
    }

    public void ix(int i, int i2, int i3) {
        int i4;
        int i5;
        int flexDirection = this.k.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            i4 = View.MeasureSpec.getMode(i);
            i5 = View.MeasureSpec.getSize(i);
        } else {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            i4 = mode;
            i5 = size;
        }
        List<l> flexLinesInternal = this.k.getFlexLinesInternal();
        if (i4 == 1073741824) {
            int sumOfCrossSize = this.k.getSumOfCrossSize() + i3;
            int i6 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).mi = i5 - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.k.getAlignContent();
                if (alignContent == 1) {
                    int i7 = i5 - sumOfCrossSize;
                    l lVar = new l();
                    lVar.mi = i7;
                    flexLinesInternal.add(0, lVar);
                    return;
                }
                if (alignContent == 2) {
                    this.k.setFlexLines(st(flexLinesInternal, i5, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < i5) {
                        float size2 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size3 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i6 < size3) {
                            arrayList.add(flexLinesInternal.get(i6));
                            if (i6 != flexLinesInternal.size() - 1) {
                                l lVar2 = new l();
                                if (i6 == flexLinesInternal.size() - 2) {
                                    lVar2.mi = Math.round(f + size2);
                                    f = 0.0f;
                                } else {
                                    lVar2.mi = Math.round(size2);
                                }
                                int i8 = lVar2.mi;
                                f += size2 - i8;
                                if (f > 1.0f) {
                                    lVar2.mi = i8 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    lVar2.mi = i8 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(lVar2);
                            }
                            i6++;
                        }
                        this.k.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= i5) {
                        this.k.setFlexLines(st(flexLinesInternal, i5, sumOfCrossSize));
                        return;
                    }
                    int size4 = (i5 - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    l lVar3 = new l();
                    lVar3.mi = size4;
                    for (l lVar4 : flexLinesInternal) {
                        arrayList2.add(lVar3);
                        arrayList2.add(lVar4);
                        arrayList2.add(lVar3);
                    }
                    this.k.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < i5) {
                    float size5 = (i5 - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i6 < size6) {
                        l lVar5 = flexLinesInternal.get(i6);
                        float f3 = lVar5.mi + size5;
                        if (i6 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int round = Math.round(f3);
                        f2 += f3 - round;
                        if (f2 > 1.0f) {
                            round++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            round--;
                            f2 += 1.0f;
                        }
                        lVar5.mi = round;
                        i6++;
                    }
                }
            }
        }
    }

    private void st(CompoundButton compoundButton) {
        com.byazt.rl.ix ixVar = (com.byazt.rl.ix) compoundButton.getLayoutParams();
        int mi = ixVar.mi();
        int dm = ixVar.dm();
        Drawable st2 = com.byazt.brl.eb.st(compoundButton);
        int minimumWidth = st2 == null ? 0 : st2.getMinimumWidth();
        int minimumHeight = st2 != null ? st2.getMinimumHeight() : 0;
        if (mi == -1) {
            mi = minimumWidth;
        }
        ixVar.st(mi);
        if (dm == -1) {
            dm = minimumHeight;
        }
        ixVar.ix(dm);
    }

    private int st(boolean z) {
        if (z) {
            return this.k.getPaddingStart();
        }
        return this.k.getPaddingTop();
    }

    private int st(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void ix(View view, int i, int i2) {
        int measuredHeight;
        com.byazt.rl.ix ixVar = (com.byazt.rl.ix) view.getLayoutParams();
        int min = Math.min(Math.max(((i - ixVar.t()) - ixVar.ek()) - this.k.st(view), ixVar.mi()), ixVar.lg());
        long[] jArr = this.re;
        if (jArr != null) {
            measuredHeight = ix(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        st(i2, makeMeasureSpec2, makeMeasureSpec, view);
    }

    private int st(com.byazt.rl.ix ixVar, boolean z) {
        if (z) {
            return ixVar.st();
        }
        return ixVar.ix();
    }

    private boolean st(View view, int i, int i2, int i3, int i4, com.byazt.rl.ix ixVar, int i5, int i6, int i7) {
        if (this.k.getFlexWrap() == 0) {
            return false;
        }
        if (ixVar.v()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.k.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int st2 = this.k.st(view, i5, i6);
        if (st2 > 0) {
            i4 += st2;
        }
        return i2 < i3 + i4;
    }

    private boolean st(int i, int i2, l lVar) {
        return i == i2 - 1 && lVar.ix() != 0;
    }

    private void st(List<l> list, l lVar, int i, int i2) {
        lVar.t = i2;
        this.k.st(lVar);
        lVar.e = i;
        list.add(lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.byazt.rl.ix r0 = (com.byazt.rl.ix) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.mi()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.mi()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.lg()
            if (r1 <= r3) goto L26
            int r1 = r0.lg()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.dm()
            if (r2 >= r5) goto L32
            int r2 = r0.dm()
            goto L3e
        L32:
            int r5 = r0.m()
            if (r2 <= r5) goto L3d
            int r2 = r0.m()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.st(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.rl.k.st(android.view.View, int):void");
    }

    public void st(int i, int i2) {
        st(i, i2, 0);
    }

    public void st(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        l(this.k.getFlexItemCount());
        if (i3 >= this.k.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.k.getFlexDirection();
        int flexDirection2 = this.k.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.k.getLargestMainSize();
            }
            paddingLeft = this.k.getPaddingTop();
            paddingRight = this.k.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.k.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.k.getPaddingLeft();
            paddingRight = this.k.getPaddingRight();
        }
        int i4 = paddingLeft + paddingRight;
        int[] iArr = this.st;
        List<l> flexLinesInternal = this.k.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i5 = iArr != null ? iArr[i3] : 0; i5 < size2; i5++) {
            l lVar = flexLinesInternal.get(i5);
            int i6 = lVar.eb;
            if (i6 < size && lVar.iy) {
                st(i, i2, lVar, size, i4, false);
            } else if (i6 > size && lVar.f) {
                ix(i, i2, lVar, size, i4, false);
            }
        }
    }

    private void st(int i, int i2, l lVar, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int i7;
        double d;
        int i8;
        double d2;
        float f = lVar.m;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = lVar.eb)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        lVar.eb = i4 + lVar.re;
        if (!z) {
            lVar.mi = Integer.MIN_VALUE;
        }
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        float f4 = 0.0f;
        while (i9 < lVar.dm) {
            int i11 = lVar.ek + i9;
            View ix2 = this.k.ix(i11);
            if (ix2 == null || ix2.getVisibility() == 8) {
                i6 = i5;
            } else {
                com.byazt.rl.ix ixVar = (com.byazt.rl.ix) ix2.getLayoutParams();
                int flexDirection = this.k.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = ix2.getMeasuredHeight();
                    long[] jArr = this.re;
                    if (jArr != null) {
                        measuredHeight = ix(jArr[i11]);
                    }
                    int measuredWidth = ix2.getMeasuredWidth();
                    long[] jArr2 = this.re;
                    if (jArr2 != null) {
                        measuredWidth = st(jArr2[i11]);
                    }
                    if (this.eb[i11] || ixVar.k() <= f2) {
                        i8 = i5;
                    } else {
                        float k = measuredHeight + (ixVar.k() * f3);
                        if (i9 == lVar.dm - 1) {
                            k += f4;
                            f4 = f2;
                        }
                        int round = Math.round(k);
                        if (round > ixVar.m()) {
                            round = ixVar.m();
                            this.eb[i11] = true;
                            lVar.m -= ixVar.k();
                            i8 = i5;
                            z2 = true;
                        } else {
                            f4 += k - round;
                            i8 = i5;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                round++;
                                d2 = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                round--;
                                d2 = d3 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int st2 = st(i, ixVar, lVar.t);
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                        ix2.measure(st2, makeMeasureSpec);
                        measuredWidth = ix2.getMeasuredWidth();
                        int measuredHeight2 = ix2.getMeasuredHeight();
                        st(i11, st2, makeMeasureSpec, ix2);
                        measuredHeight = measuredHeight2;
                    }
                    i7 = Math.max(i10, measuredWidth + ixVar.t() + ixVar.ek() + this.k.st(ix2));
                    lVar.eb += measuredHeight + ixVar.ax() + ixVar.e();
                    i6 = i8;
                } else {
                    int i12 = i5;
                    int measuredWidth2 = ix2.getMeasuredWidth();
                    long[] jArr3 = this.re;
                    if (jArr3 != null) {
                        measuredWidth2 = st(jArr3[i11]);
                    }
                    int measuredHeight3 = ix2.getMeasuredHeight();
                    long[] jArr4 = this.re;
                    i6 = i12;
                    if (jArr4 != null) {
                        measuredHeight3 = ix(jArr4[i11]);
                    }
                    if (!this.eb[i11] && ixVar.k() > 0.0f) {
                        float k2 = measuredWidth2 + (ixVar.k() * f3);
                        if (i9 == lVar.dm - 1) {
                            k2 += f4;
                            f4 = 0.0f;
                        }
                        int round2 = Math.round(k2);
                        if (round2 > ixVar.lg()) {
                            round2 = ixVar.lg();
                            this.eb[i11] = true;
                            lVar.m -= ixVar.k();
                            z2 = true;
                        } else {
                            f4 += k2 - round2;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                round2++;
                                d = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                round2--;
                                d = d4 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int ix3 = ix(i2, ixVar, lVar.t);
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                        ix2.measure(makeMeasureSpec2, ix3);
                        int measuredWidth3 = ix2.getMeasuredWidth();
                        int measuredHeight4 = ix2.getMeasuredHeight();
                        st(i11, makeMeasureSpec2, ix3, ix2);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int max = Math.max(i10, measuredHeight3 + ixVar.ax() + ixVar.e() + this.k.st(ix2));
                    lVar.eb += measuredWidth2 + ixVar.t() + ixVar.ek();
                    i7 = max;
                }
                lVar.mi = Math.max(lVar.mi, i7);
                i10 = i7;
            }
            i9++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i13 = i5;
        if (!z2 || i13 == lVar.eb) {
            return;
        }
        st(i, i2, lVar, i3, i4, true);
    }

    private int st(int i, com.byazt.rl.ix ixVar, int i2) {
        com.byazt.rl.st stVar = this.k;
        int st2 = stVar.st(i, stVar.getPaddingLeft() + this.k.getPaddingRight() + ixVar.t() + ixVar.ek() + i2, ixVar.st());
        int size = View.MeasureSpec.getSize(st2);
        if (size > ixVar.lg()) {
            return View.MeasureSpec.makeMeasureSpec(ixVar.lg(), View.MeasureSpec.getMode(st2));
        }
        return size < ixVar.mi() ? View.MeasureSpec.makeMeasureSpec(ixVar.mi(), View.MeasureSpec.getMode(st2)) : st2;
    }

    private List<l> st(List<l> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        l lVar = new l();
        lVar.mi = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(lVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(lVar);
            }
        }
        return arrayList;
    }

    public void st() {
        st(0);
    }

    public void st(int i) {
        View ix2;
        if (i >= this.k.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.k.getFlexDirection();
        if (this.k.getAlignItems() == 4) {
            int[] iArr = this.st;
            List<l> flexLinesInternal = this.k.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                l lVar = flexLinesInternal.get(i2);
                int i3 = lVar.dm;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = lVar.ek + i4;
                    if (i4 < this.k.getFlexItemCount() && (ix2 = this.k.ix(i5)) != null && ix2.getVisibility() != 8) {
                        com.byazt.rl.ix ixVar = (com.byazt.rl.ix) ix2.getLayoutParams();
                        if (ixVar.re() == -1 || ixVar.re() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                ix(ix2, lVar.mi, i5);
                            } else {
                                st(ix2, lVar.mi, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (l lVar2 : this.k.getFlexLinesInternal()) {
            for (Integer num : lVar2.ax) {
                View ix3 = this.k.ix(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    ix(ix3, lVar2.mi, num.intValue());
                } else {
                    st(ix3, lVar2.mi, num.intValue());
                }
            }
        }
    }

    private void st(View view, int i, int i2) {
        int measuredWidth;
        com.byazt.rl.ix ixVar = (com.byazt.rl.ix) view.getLayoutParams();
        int min = Math.min(Math.max(((i - ixVar.ax()) - ixVar.e()) - this.k.st(view), ixVar.dm()), ixVar.m());
        long[] jArr = this.re;
        if (jArr != null) {
            measuredWidth = st(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        st(i2, makeMeasureSpec, makeMeasureSpec2, view);
    }

    public void st(View view, l lVar, int i, int i2, int i3, int i4) {
        com.byazt.rl.ix ixVar = (com.byazt.rl.ix) view.getLayoutParams();
        int alignItems = this.k.getAlignItems();
        if (ixVar.re() != -1) {
            alignItems = ixVar.re();
        }
        int i5 = lVar.mi;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.k.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - ixVar.e(), i3, i6 - ixVar.e());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + ixVar.ax(), i3, (i4 - i5) + view.getMeasuredHeight() + ixVar.ax());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + ixVar.ax()) - ixVar.e()) / 2;
                if (this.k.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.k.getFlexWrap() != 2) {
                    int max = Math.max(lVar.sl - view.getBaseline(), ixVar.ax());
                    view.layout(i, i2 + max, i3, i4 + max);
                    return;
                } else {
                    int max2 = Math.max((lVar.sl - view.getMeasuredHeight()) + view.getBaseline(), ixVar.e());
                    view.layout(i, i2 - max2, i3, i4 - max2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.k.getFlexWrap() != 2) {
            view.layout(i, i2 + ixVar.ax(), i3, i4 + ixVar.ax());
        } else {
            view.layout(i, i2 - ixVar.e(), i3, i4 - ixVar.e());
        }
    }

    public void st(View view, l lVar, boolean z, int i, int i2, int i3, int i4) {
        com.byazt.rl.ix ixVar = (com.byazt.rl.ix) view.getLayoutParams();
        int alignItems = this.k.getAlignItems();
        if (ixVar.re() != -1) {
            alignItems = ixVar.re();
        }
        int i5 = lVar.mi;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - ixVar.ek(), i2, ((i3 + i5) - view.getMeasuredWidth()) - ixVar.ek(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + ixVar.t(), i2, (i3 - i5) + view.getMeasuredWidth() + ixVar.t(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + re.st(marginLayoutParams)) - re.ix(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + ixVar.t(), i2, i3 + ixVar.t(), i4);
        } else {
            view.layout(i - ixVar.ek(), i2, i3 - ixVar.ek(), i4);
        }
    }

    private void st(int i, int i2, int i3, View view) {
        long[] jArr = this.ix;
        if (jArr != null) {
            jArr[i] = ix(i2, i3);
        }
        long[] jArr2 = this.re;
        if (jArr2 != null) {
            jArr2[i] = ix(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
