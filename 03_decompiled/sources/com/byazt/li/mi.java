package com.byazt.li;

import com.byazt.li.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public final st st;

    public interface st {
        st.ix st(int i, int i2, int i3, Object obj);

        void st(st.ix ixVar);
    }

    public mi(st stVar) {
        this.st = stVar;
    }

    private void l(List<st.ix> list, int i, st.ix ixVar, int i2, st.ix ixVar2) {
        int i3 = ixVar.k;
        int i4 = ixVar2.ix;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = ixVar.ix;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            ixVar.ix = i6 + ixVar2.k;
        }
        int i7 = ixVar2.ix;
        if (i7 <= i3) {
            ixVar.k = i3 + ixVar2.k;
        }
        ixVar2.ix = i7 + i5;
        list.set(i, ixVar2);
        list.set(i2, ixVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ix(java.util.List<com.byazt.li.st.ix> r9, int r10, com.byazt.li.st.ix r11, int r12, com.byazt.li.st.ix r13) {
        /*
            r8 = this;
            int r0 = r11.k
            int r1 = r13.ix
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.ix = r1
            goto L20
        Ld:
            int r5 = r13.k
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.k = r5
            com.byazt.li.mi$st r0 = r8.st
            int r1 = r11.ix
            java.lang.Object r5 = r13.l
            com.byazt.li.st$ix r0 = r0.st(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.ix
            int r5 = r13.ix
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.ix = r5
            goto L41
        L2b:
            int r6 = r13.k
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            com.byazt.li.mi$st r4 = r8.st
            int r1 = r1 + r3
            java.lang.Object r3 = r13.l
            com.byazt.li.st$ix r4 = r4.st(r2, r1, r5, r3)
            int r1 = r13.k
            int r1 = r1 - r5
            r13.k = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.k
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            com.byazt.li.mi$st r11 = r8.st
            r11.st(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.mi.ix(java.util.List, int, com.byazt.li.st$ix, int, com.byazt.li.st$ix):void");
    }

    public void st(List<st.ix> list) {
        while (true) {
            int ix = ix(list);
            if (ix == -1) {
                return;
            } else {
                st(list, ix, ix + 1);
            }
        }
    }

    private void st(List<st.ix> list, int i, int i2) {
        st.ix ixVar = list.get(i);
        st.ix ixVar2 = list.get(i2);
        int i3 = ixVar2.st;
        if (i3 == 1) {
            l(list, i, ixVar, i2, ixVar2);
        } else if (i3 == 2) {
            st(list, i, ixVar, i2, ixVar2);
        } else {
            if (i3 != 4) {
                return;
            }
            ix(list, i, ixVar, i2, ixVar2);
        }
    }

    public void st(List<st.ix> list, int i, st.ix ixVar, int i2, st.ix ixVar2) {
        boolean z;
        int i3 = ixVar.ix;
        int i4 = ixVar.k;
        boolean z2 = false;
        if (i3 < i4) {
            if (ixVar2.ix == i3 && ixVar2.k == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (ixVar2.ix == i4 + 1 && ixVar2.k == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = ixVar2.ix;
        if (i4 < i5) {
            ixVar2.ix = i5 - 1;
        } else {
            int i6 = ixVar2.k;
            if (i4 < i5 + i6) {
                ixVar2.k = i6 - 1;
                ixVar.st = 2;
                ixVar.k = 1;
                if (ixVar2.k == 0) {
                    list.remove(i2);
                    this.st.st(ixVar2);
                    return;
                }
                return;
            }
        }
        int i7 = ixVar.ix;
        int i8 = ixVar2.ix;
        st.ix ixVar3 = null;
        if (i7 <= i8) {
            ixVar2.ix = i8 + 1;
        } else {
            int i9 = ixVar2.k;
            if (i7 < i8 + i9) {
                ixVar3 = this.st.st(2, i7 + 1, (i8 + i9) - i7, null);
                ixVar2.k = ixVar.ix - ixVar2.ix;
            }
        }
        if (z2) {
            list.set(i, ixVar2);
            list.remove(i2);
            this.st.st(ixVar);
            return;
        }
        if (z) {
            if (ixVar3 != null) {
                int i10 = ixVar.ix;
                if (i10 > ixVar3.ix) {
                    ixVar.ix = i10 - ixVar3.k;
                }
                int i11 = ixVar.k;
                if (i11 > ixVar3.ix) {
                    ixVar.k = i11 - ixVar3.k;
                }
            }
            int i12 = ixVar.ix;
            if (i12 > ixVar2.ix) {
                ixVar.ix = i12 - ixVar2.k;
            }
            int i13 = ixVar.k;
            if (i13 > ixVar2.ix) {
                ixVar.k = i13 - ixVar2.k;
            }
        } else {
            if (ixVar3 != null) {
                int i14 = ixVar.ix;
                if (i14 >= ixVar3.ix) {
                    ixVar.ix = i14 - ixVar3.k;
                }
                int i15 = ixVar.k;
                if (i15 >= ixVar3.ix) {
                    ixVar.k = i15 - ixVar3.k;
                }
            }
            int i16 = ixVar.ix;
            if (i16 >= ixVar2.ix) {
                ixVar.ix = i16 - ixVar2.k;
            }
            int i17 = ixVar.k;
            if (i17 >= ixVar2.ix) {
                ixVar.k = i17 - ixVar2.k;
            }
        }
        list.set(i, ixVar2);
        if (ixVar.ix != ixVar.k) {
            list.set(i2, ixVar);
        } else {
            list.remove(i2);
        }
        if (ixVar3 != null) {
            list.add(i, ixVar3);
        }
    }

    private int ix(List<st.ix> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).st != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
