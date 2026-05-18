package com.kwad.sdk.core;

import android.util.Pair;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static final b aKk = new b(100);
    private static final a aKl = new a(10, 0);
    private static List<c> aKm = new ArrayList(50);
    private static final List<List<c>> aKn = new ArrayList();
    private static final List<Map<String, Double>> aKo = new ArrayList();
    private static c aKp;

    public static class a extends b {
        public /* synthetic */ a(int i, byte b) {
            this(10);
        }

        @Override // com.kwad.sdk.core.e.b
        public final char IJ() {
            return ',';
        }

        public final List<String> IK() {
            return new ArrayList(this.aKr);
        }

        @Override // com.kwad.sdk.core.e.b
        public final boolean n(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            if (this.aKr.size() >= this.aKq) {
                this.aKr.poll();
            }
            return this.aKr.offer((String) obj);
        }

        private a(int i) {
            super(i);
        }
    }

    public static class b {
        public final int aKq;
        public final Queue<String> aKr = new LinkedList();

        public b(int i) {
            this.aKq = i;
        }

        public char IJ() {
            return '|';
        }

        public final void clear() {
            this.aKr.clear();
        }

        public boolean n(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            if (this.aKr.size() >= this.aKq) {
                this.aKr.poll();
            }
            HashMap hashMap = new HashMap();
            c cVar = (c) obj;
            double IL = cVar.IL();
            double IM = cVar.IM();
            hashMap.put("x", Double.valueOf(IL));
            hashMap.put("y", Double.valueOf(IM));
            e.aKo.add(hashMap);
            return this.aKr.offer(IL + BundleUtil.UNDERLINE_TAG + IM);
        }

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = this.aKr.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(IJ());
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        }
    }

    public static class c {
        private int action;
        private double x;
        private double y;

        public c(MotionEvent motionEvent) {
            this.x = motionEvent.getX();
            this.y = motionEvent.getY();
            this.action = motionEvent.getAction();
        }

        private int getAction() {
            return this.action;
        }

        public final double IL() {
            return this.x;
        }

        public final double IM() {
            return this.y;
        }

        public final boolean a(c cVar) {
            return this.x == cVar.IL() && this.y == cVar.IM() && this.action == cVar.getAction();
        }
    }

    private static double E(List<Map<String, Double>> list) {
        double d = 0.0d;
        try {
            ArrayList arrayList = new ArrayList(list.size());
            ArrayList arrayList2 = new ArrayList(list.size());
            ArrayList arrayList3 = new ArrayList(list.size());
            ArrayList arrayList4 = new ArrayList(list.size());
            a(list, arrayList, arrayList2, arrayList3, arrayList4);
            int i = 1;
            for (int i2 = 1; i < list.size() - i2; i2 = 1) {
                int i3 = i;
                double abs = Math.abs((((Double) arrayList.get(i)).doubleValue() * ((Double) arrayList4.get(i)).doubleValue()) - (((Double) arrayList2.get(i)).doubleValue() * ((Double) arrayList3.get(i)).doubleValue())) / Math.pow(Math.pow(((Double) arrayList.get(i)).doubleValue(), 2.0d) + Math.pow(((Double) arrayList2.get(i)).doubleValue(), 2.0d), 1.5d);
                if (abs > d) {
                    d = abs;
                }
                i = i3 + 1;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return d;
    }

    public static Pair<List<String>, Double> IF() {
        Iterator<List<c>> it = aKn.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            Iterator<c> it2 = it.next().iterator();
            while (it2.hasNext()) {
                aKk.n(it2.next());
            }
            List<Map<String, Double>> list = aKo;
            double E = E(list);
            if (E > d) {
                d = E;
            }
            list.clear();
            a aVar = aKl;
            b bVar = aKk;
            aVar.n(bVar.toString());
            bVar.clear();
        }
        return new Pair<>(IG(), Double.valueOf(d));
    }

    private static List<String> IG() {
        List<String> IK = aKl.IK();
        II();
        IH();
        return IK;
    }

    private static void IH() {
        aKo.clear();
        aKn.clear();
        aKm.clear();
    }

    private static void II() {
        aKl.clear();
        aKk.clear();
    }

    private static void a(MotionEvent motionEvent, boolean z) {
        c cVar = new c(motionEvent);
        c cVar2 = aKp;
        if (cVar2 == null || !cVar2.a(cVar)) {
            aKm.add(cVar);
            aKp = cVar;
            if (z) {
                if (aKm.size() > 3 && aKm.size() < 100) {
                    aKn.add(aKm);
                }
                aKm = new ArrayList(50);
                aKp = null;
            }
        }
    }

    public static void h(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3 && action != 4) {
                        return;
                    }
                }
            }
            a(motionEvent, true);
            return;
        }
        a(motionEvent, false);
    }

    private static void a(List<Map<String, Double>> list, List<Double> list2, List<Double> list3, List<Double> list4, List<Double> list5) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list2.add(Double.valueOf(0.0d));
            list3.add(Double.valueOf(0.0d));
            list4.add(Double.valueOf(0.0d));
            list5.add(Double.valueOf(0.0d));
        }
        int i2 = 1;
        while (i2 < size - 1) {
            int i3 = i2 + 1;
            double doubleValue = list.get(i3).get("x").doubleValue();
            int i4 = i2 - 1;
            double doubleValue2 = list.get(i4).get("x").doubleValue();
            double doubleValue3 = list.get(i3).get("y").doubleValue();
            double doubleValue4 = list.get(i4).get("y").doubleValue();
            double doubleValue5 = list.get(i2).get("x").doubleValue();
            double doubleValue6 = list.get(i2).get("y").doubleValue();
            list2.set(i2, Double.valueOf((doubleValue - doubleValue2) / 2.0d));
            list3.set(i2, Double.valueOf((doubleValue3 - doubleValue4) / 2.0d));
            list4.set(i2, Double.valueOf((doubleValue - (doubleValue5 * 2.0d)) + doubleValue2));
            list5.set(i2, Double.valueOf((doubleValue3 - (doubleValue6 * 2.0d)) + doubleValue4));
            i2 = i3;
        }
    }
}
