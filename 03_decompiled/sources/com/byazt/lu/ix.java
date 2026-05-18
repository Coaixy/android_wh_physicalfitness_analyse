package com.byazt.lu;

import com.byazt.aw.ax;
import com.byazt.aw.dm;
import com.byazt.aw.eb;
import com.byazt.aw.f;
import com.byazt.aw.iy;
import com.byazt.aw.lg;
import com.byazt.aw.q;
import com.byazt.aw.re;
import com.byazt.aw.sl;
import com.byazt.aw.t;
import com.byazt.aw.v;
import com.byazt.pob.k;
import com.byazt.pob.l;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 2263, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {

    @com.byazt.od.st(st = {0, 1, 2263, 81})
    /* renamed from: com.byazt.lu.ix$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[l.values().length];
            st = iArr;
            try {
                iArr[l.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[l.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[l.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[l.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[l.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[l.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                st[l.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                st[l.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                st[l.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                st[l.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                st[l.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                st[l.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                st[l.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private static Deque<com.byazt.zle.st> ix(List<com.byazt.zle.st> list, String str, int i) {
        LinkedList<com.byazt.zle.st> linkedList = new LinkedList(list);
        int i2 = 5;
        while (i2 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (com.byazt.zle.st stVar : linkedList) {
                if (!linkedList2.isEmpty() && l.st(((com.byazt.zle.st) linkedList2.peekLast()).st()) && ((l) ((com.byazt.zle.st) linkedList2.peekLast()).st()).ix() == i2) {
                    com.byazt.zle.st stVar2 = (com.byazt.zle.st) linkedList2.pollLast();
                    com.byazt.zle.st stVar3 = (com.byazt.zle.st) linkedList2.pollLast();
                    if (l.st(stVar3.st()) || l.st(stVar.st())) {
                        throw new IllegalArgumentException(str.substring(0, i));
                    }
                    linkedList2.addLast(st(stVar3, stVar2, stVar));
                } else {
                    linkedList2.addLast(stVar);
                }
            }
            i2--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    private static void l(List<com.byazt.zle.st> list, String str, int i) {
        Iterator<com.byazt.zle.st> it = list.iterator();
        while (it.hasNext()) {
            if (k.st(it.next().st())) {
                throw new IllegalArgumentException(str.substring(0, i));
            }
        }
    }

    public static com.byazt.zle.st st(List<com.byazt.zle.st> list, String str, int i) {
        l(list, str, i);
        Deque<com.byazt.zle.st> st = st(ix(list, str, i));
        if (st.size() == 1) {
            return st.getFirst();
        }
        throw new IllegalStateException();
    }

    private static Deque<com.byazt.zle.st> st(Deque<com.byazt.zle.st> deque) {
        LinkedList linkedList = new LinkedList();
        for (com.byazt.zle.st stVar : deque) {
            if (!linkedList.isEmpty() && ((com.byazt.zle.st) linkedList.peekLast()).st() == l.COLON) {
                linkedList.pollLast();
                com.byazt.zle.st stVar2 = (com.byazt.zle.st) linkedList.pollLast();
                if (((com.byazt.zle.st) linkedList.pollLast()).st() == l.QUESTION) {
                    com.byazt.zle.st stVar3 = (com.byazt.zle.st) linkedList.pollLast();
                    q qVar = new q();
                    qVar.st(stVar3);
                    qVar.ix(stVar2);
                    qVar.l(stVar);
                    linkedList.addLast(qVar);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                linkedList.addLast(stVar);
            }
        }
        return linkedList;
    }

    private static com.byazt.zle.st st(com.byazt.zle.st stVar, com.byazt.zle.st stVar2, com.byazt.zle.st stVar3) {
        iy vVar;
        switch (AnonymousClass1.st[((l) stVar2.st()).ordinal()]) {
            case 1:
                vVar = new v();
                break;
            case 2:
                vVar = new f();
                break;
            case 3:
                vVar = new com.byazt.aw.st();
                break;
            case 4:
                vVar = new t();
                break;
            case 5:
                vVar = new sl();
                break;
            case 6:
                vVar = new com.byazt.aw.k();
                break;
            case 7:
                vVar = new ax();
                break;
            case 8:
                vVar = new re();
                break;
            case 9:
                vVar = new lg();
                break;
            case 10:
                vVar = new eb();
                break;
            case 11:
                vVar = new dm();
                break;
            case 12:
                vVar = new com.byazt.aw.ix();
                break;
            case 13:
                vVar = new com.byazt.aw.l();
                break;
            default:
                throw new UnsupportedOperationException(stVar2.st().toString());
        }
        vVar.st(stVar);
        vVar.ix(stVar3);
        return vVar;
    }

    public static boolean st(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }
}
