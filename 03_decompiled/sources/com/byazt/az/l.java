package com.byazt.az;

import android.text.TextUtils;
import com.byazt.np.m;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 1370, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    private static void ix(double d, double d2, double d3, com.byazt.np.ix ixVar, List<m> list) {
        if (d2 < d3 || d2 <= 0.0d || d < ixVar.dw()) {
            return;
        }
        if (d > ixVar.c() && d3 <= 0.0d) {
            list.addAll(ixVar.oj());
            return;
        }
        BigDecimal valueOf = BigDecimal.valueOf(d * d2);
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        double doubleValue = valueOf.setScale(2, roundingMode).doubleValue();
        double doubleValue2 = BigDecimal.valueOf(d * d3).setScale(2, roundingMode).doubleValue();
        List<m> oj = ixVar.oj();
        double d4 = -1.0d;
        double d5 = -1.0d;
        for (int i = 0; i < oj.size(); i++) {
            m mVar = oj.get(i);
            if (mVar.q() == 0) {
                double doubleValue3 = BigDecimal.valueOf(mVar.p()).setScale(2, RoundingMode.HALF_UP).doubleValue();
                if (doubleValue3 <= doubleValue && doubleValue3 >= doubleValue2) {
                    if (d4 == -1.0d || d4 < mVar.p()) {
                        d4 = mVar.p();
                    }
                    if (d5 == -1.0d || d5 > mVar.p()) {
                        d5 = mVar.p();
                    }
                    list.add(mVar);
                }
            } else {
                list.add(mVar);
            }
        }
        ixVar.mi().put("max_ecpm", Double.valueOf(d4));
        ixVar.mi().put("min_ecpm", Double.valueOf(d5));
        ixVar.mi().put("upper_cpm_x", Double.valueOf(doubleValue));
    }

    public static List<m> st(com.byazt.np.ix ixVar, String str) {
        return st(ixVar, str, 0.0d, 0.0d);
    }

    public static List<m> st(com.byazt.np.ix ixVar, String str, double d, double d2) {
        int i;
        double d3;
        if (ixVar == null || TextUtils.isEmpty(str)) {
            return null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        com.byazt.np.k eb = com.byazt.cm.ix.ix().eb(str);
        if (eb != null) {
            double st = eb.st();
            double ix = eb.ix();
            int l = eb.l();
            if (ixVar.dm() == 3 || ixVar.dm() == 4) {
                i = 1;
                double[] st2 = ix.k().st(ixVar.dm(), d, d2, ixVar.y(), str);
                double d4 = st2[0];
                ixVar.mi().put("price_from", Integer.valueOf((int) st2[1]));
                d3 = d4;
            } else if (ixVar.dm() == 2) {
                d3 = ix.k().st(3, str, l);
                i = 1;
            } else {
                i = 1;
                d3 = 0.0d;
            }
            if (!eb.eb() && d3 > 0.0d) {
                if (eb.getType() == i) {
                    ix(d3, st, ix, ixVar, copyOnWriteArrayList);
                } else if (eb.getType() == 2) {
                    st(d3, st, ix, ixVar, copyOnWriteArrayList);
                }
                List<com.byazt.np.l> re = com.byazt.cm.ix.ix().re(String.valueOf(ixVar.by()));
                if (re != null) {
                    Iterator<com.byazt.np.l> it = re.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.byazt.np.l next = it.next();
                        if (d3 > next.re() && d3 <= next.eb()) {
                            ixVar.mi().put("user_label_value", next);
                            break;
                        }
                    }
                }
            }
            ixVar.mi().put("rule_id", eb.k());
            ixVar.mi().put("ecpm", Double.valueOf(d3));
            ixVar.mi().put("rule_in_use", Integer.valueOf(copyOnWriteArrayList.size() == 0 ? 0 : i));
            ixVar.mi().put("group_type", Integer.valueOf(ixVar.dm()));
        }
        if (com.byazt.orw.ix.ix()) {
            if (copyOnWriteArrayList.size() != 0) {
                for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
                    com.byazt.orw.ix.st("DynamicRuleCalculate", "rit：" + ((m) copyOnWriteArrayList.get(i2)).f() + ",level：" + ((m) copyOnWriteArrayList.get(i2)).x());
                }
            } else {
                com.byazt.orw.ix.st("DynamicRuleCalculate", "走原waterfall，inUse ： 不生效");
            }
        }
        return copyOnWriteArrayList.size() != 0 ? copyOnWriteArrayList : ixVar.oj();
    }

    private static void st(double d, double d2, double d3, com.byazt.np.ix ixVar, List<m> list) {
        if (ixVar == null || d2 == 0.0d || d < ixVar.dw()) {
            return;
        }
        if (d > ixVar.c() && d3 <= 0.0d) {
            list.addAll(ixVar.oj());
        } else {
            st(ixVar, d, d2, d3, list);
        }
    }

    public static void st(com.byazt.np.ix ixVar, double d, double d2, double d3, List<m> list) {
        Map<Integer, List<m>> rt = ixVar.rt();
        if (rt != null) {
            ArrayList arrayList = new ArrayList(rt.keySet());
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((Integer) arrayList.get(i2)).intValue() > 0) {
                    arrayList2.add(arrayList.get(i2));
                } else {
                    List<m> list2 = rt.get(arrayList.get(i2));
                    if (list2 != null) {
                        list.addAll(list2);
                    }
                }
            }
            com.byazt.oo.ix.st(arrayList2);
            int size = arrayList2.size();
            if (size <= 0) {
                return;
            }
            int i3 = -1;
            int i4 = size;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                double d4 = i5;
                List<m> list3 = rt.get(arrayList2.get(i5));
                if (list3 != null) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= list3.size()) {
                            break;
                        }
                        m mVar = list3.get(i6);
                        if (mVar != null && mVar.q() == 0) {
                            double doubleValue = BigDecimal.valueOf(mVar.p()).setScale(2, RoundingMode.HALF_UP).doubleValue();
                            if (d == doubleValue) {
                                if (i3 < 0) {
                                    i3 = Math.max((int) (d4 - d2), 0);
                                }
                                if (i4 == size || d == doubleValue) {
                                    if (d3 > 0.0d) {
                                        i4 = Math.min((int) (d4 + d3), size - 1);
                                    }
                                }
                            } else if (d > doubleValue) {
                                if (i3 < 0) {
                                    i3 = Math.max((int) Math.ceil(((d4 + (d4 - 1.0d)) / 2.0d) - d2), 0);
                                }
                                if (i4 == size) {
                                    if (d3 > 0.0d) {
                                        i4 = Math.min((int) Math.floor(((d4 + (d4 - 1.0d)) / 2.0d) + d3), size - 1);
                                    }
                                }
                            }
                        }
                        i6++;
                    }
                    i4 = size - 1;
                }
            }
            if (i3 < 0) {
                i3 = 0;
            }
            if (i4 >= size) {
                i4 = size - 1;
            }
            int i7 = i3;
            double d5 = -1.0d;
            double d6 = -1.0d;
            double d7 = -1.0d;
            while (i7 <= i4) {
                List<m> list4 = rt.get(arrayList2.get(i7));
                if (list4 != null && list4.size() != 0) {
                    while (i < list4.size()) {
                        m mVar2 = list4.get(i);
                        if (mVar2 != null) {
                            if (d6 < mVar2.p() || d6 == -1.0d) {
                                d6 = mVar2.p();
                            }
                            if (d7 > mVar2.p() || d7 == -1.0d) {
                                d7 = mVar2.p();
                            }
                            list.add(mVar2);
                            if (i7 == i3) {
                                d5 = d6;
                            }
                        }
                        i++;
                    }
                }
                i7++;
                i = 0;
            }
            ixVar.mi().put("upper_cpm_x", Double.valueOf(d5));
            ixVar.mi().put("max_ecpm", Double.valueOf(d6));
            ixVar.mi().put("min_ecpm", Double.valueOf(d7));
        }
    }
}
