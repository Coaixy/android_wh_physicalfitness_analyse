package com.tianmu.c.q;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.model.INativeAd;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.utils.g;
import com.tianmu.biz.utils.y0;
import com.tianmu.biz.utils.z;
import com.tianmu.c.j.e;
import com.tianmu.c.j.k;
import com.tianmu.c.p.n;
import com.tianmu.c.p.q;
import com.tianmu.c.p.v;
import com.tianmu.http.listener.SimpleHttpListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private View p;
    private String q;
    private int r;
    private int s;
    private String t;

    /* renamed from: a, reason: collision with root package name */
    private int f10789a = 0;
    private int b = 0;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int u = 0;
    private boolean v = false;

    public class a implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final b f10790a;

        public a(b bVar) {
            this.f10790a = bVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            this.f10790a.a(motionEvent);
            return false;
        }
    }

    /* renamed from: com.tianmu.c.q.b$b, reason: collision with other inner class name */
    public class RunnableC1101b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final View f10791a;
        final b b;

        public RunnableC1101b(b bVar, View view) {
            this.b = bVar;
            this.f10791a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.l = this.f10791a.getHeight();
            this.b.k = this.f10791a.getWidth();
        }
    }

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final View f10792a;
        final b b;

        public c(b bVar, View view) {
            this.b = bVar;
            this.f10792a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.l = this.f10792a.getHeight();
            this.b.k = this.f10792a.getWidth();
        }
    }

    public class d extends SimpleHttpListener {
        public d(b bVar) {
        }

        @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
        public void onRequestFailed(int i, String str, String str2) {
            if (i != -2001 || TextUtils.isEmpty(str2)) {
                return;
            }
            n.b().a().a(str2, null, null);
        }
    }

    private int a(com.tianmu.c.j.c cVar, int i) {
        if (cVar != null) {
            if (cVar.J() == 2) {
                return 2;
            }
            boolean Z = cVar.Z();
            if (i > 0 && !Z) {
                return 2;
            }
        }
        return i > 0 ? 1 : 0;
    }

    private String d() {
        return a() ? "" : this.q;
    }

    private void e() {
        this.f10789a = -999;
        this.c = -999;
        this.e = -999;
        this.g = -999;
        this.b = -999;
        this.d = -999;
        this.f = -999;
        this.h = -999;
    }

    public int b() {
        return this.u;
    }

    public int c() {
        return this.o;
    }

    private void c(View view) {
        int i;
        if (view instanceof com.tianmu.biz.widget.q.a) {
            com.tianmu.biz.widget.q.a aVar = (com.tianmu.biz.widget.q.a) view;
            this.f10789a = aVar.getDownX();
            this.c = aVar.getDownY();
            this.e = aVar.getUpX();
            this.g = aVar.getUpY();
            this.b = aVar.getDownSX();
            this.d = aVar.getDownSY();
            this.f = aVar.getUpSX();
            this.h = aVar.getUpSY();
            a(aVar);
        }
        int i2 = this.m;
        if (i2 <= 0 || (i = this.n) <= 0) {
            return;
        }
        if (this.f10789a == 0) {
            this.f10789a = i2;
        }
        if (this.c == 0) {
            this.c = i;
        }
        if (this.e == 0) {
            this.e = i2;
        }
        if (this.g == 0) {
            this.g = i;
        }
        if (this.b == 0) {
            this.b = i2;
        }
        if (this.d == 0) {
            this.d = i;
        }
        if (this.f == 0) {
            this.f = i2;
        }
        if (this.h == 0) {
            this.h = i;
        }
    }

    public String a(String str) {
        if (a()) {
            str = y0.a(str, this.s, this.t);
        }
        return (b() == 1 || b() == 2) ? y0.b(str, this.r) : str;
    }

    public void b(View view) {
        if (view != null) {
            view.setOnTouchListener(new a(this));
            this.l = view.getHeight();
            int width = view.getWidth();
            this.k = width;
            if (this.l == 0 && width == 0) {
                view.post(new RunnableC1101b(this, view));
            }
        }
    }

    public List<String> a(INativeAd iNativeAd) {
        List<String> t;
        ArrayList arrayList = null;
        if (iNativeAd != null && !this.i) {
            this.i = true;
            if ((iNativeAd instanceof com.tianmu.c.j.c) && (t = ((com.tianmu.c.j.c) iNativeAd).t()) != null && !t.isEmpty()) {
                arrayList = new ArrayList();
                for (int i = 0; i < t.size(); i++) {
                    arrayList.add(a(y0.a(y0.a(t.get(i), iNativeAd.getWidth(), iNativeAd.getHeight()), d())));
                }
            }
        }
        return arrayList;
    }

    public void b(String str) {
        this.q = str;
    }

    private void b(List<String> list, int i, int i2) {
        if (this.i) {
            return;
        }
        this.i = true;
        try {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                arrayList.add(y0.a(list.get(i3), i, i2));
            }
            a((List<String>) arrayList, true);
        } catch (Exception unused) {
        }
    }

    public void a(int i) {
        this.u = i;
    }

    private void b(Map<Object, Object> map) {
        if (map == null || map.isEmpty()) {
            map = null;
        }
        if (map != null) {
            try {
                if (map.containsKey(1)) {
                    this.f10789a = ((Integer) map.get(1)).intValue();
                }
                if (map.containsKey(3)) {
                    this.c = ((Integer) map.get(3)).intValue();
                }
                if (map.containsKey(5)) {
                    this.e = ((Integer) map.get(5)).intValue();
                }
                if (map.containsKey(7)) {
                    this.g = ((Integer) map.get(7)).intValue();
                }
                if (map.containsKey(2)) {
                    this.b = ((Integer) map.get(2)).intValue();
                }
                if (map.containsKey(4)) {
                    this.d = ((Integer) map.get(4)).intValue();
                }
                if (map.containsKey(6)) {
                    this.f = ((Integer) map.get(6)).intValue();
                }
                if (map.containsKey(8)) {
                    this.h = ((Integer) map.get(8)).intValue();
                }
                if (map.containsKey(0)) {
                    this.o = ((Integer) map.get(0)).intValue();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a(int i, int i2) {
        this.m = i;
        this.n = i2;
    }

    private void a(Context context, com.tianmu.c.j.c cVar, String str, boolean z) {
        if (cVar == null || !cVar.d0() || TextUtils.isEmpty(str) || !g.d(str)) {
            q.b().a(context, cVar, str, this.p, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f10789a = (int) motionEvent.getX();
            this.b = (int) motionEvent.getRawX();
            this.c = (int) motionEvent.getY();
            this.d = (int) motionEvent.getRawY();
            return;
        }
        if (action != 1) {
            return;
        }
        this.e = (int) motionEvent.getX();
        this.f = (int) motionEvent.getRawX();
        this.g = (int) motionEvent.getY();
        this.h = (int) motionEvent.getRawY();
    }

    public void a(View view) {
        if (view != null) {
            this.l = view.getHeight();
            int width = view.getWidth();
            this.k = width;
            if (this.l == 0 && width == 0) {
                view.post(new c(this, view));
            }
        }
    }

    public void a(View view, com.tianmu.c.j.c cVar, int i, Map<Object, Object> map, boolean z) {
        a(view, cVar, false, i, map, z);
    }

    public void a(View view, com.tianmu.c.j.c cVar, int i, boolean z) {
        a(view, cVar, false, i, z);
    }

    public void a(View view, com.tianmu.c.j.c cVar, boolean z) {
        a(view, cVar, false, 0, z);
    }

    private void a(View view, com.tianmu.c.j.c cVar, boolean z, int i, Map<Object, Object> map, boolean z2) {
        if (view == null || view.getContext() == null || cVar == null) {
            return;
        }
        this.p = view;
        if (i == -2) {
            a(map);
        } else if (i == -1) {
            b(map);
        }
        a(cVar, this.f10789a, this.c, this.e, this.g, this.b, this.d, this.f, this.h, this.k, this.l, z, this.o, z2, true);
    }

    private void a(View view, com.tianmu.c.j.c cVar, boolean z, int i, boolean z2) {
        if (view == null || view.getContext() == null || cVar == null) {
            return;
        }
        this.p = view;
        if (i == 1 || i == 5 || i == 999) {
            e();
        } else {
            c(view);
        }
        a(cVar, this.f10789a, this.c, this.e, this.g, this.b, this.d, this.f, this.h, this.k, this.l, z, this.o, z2, true);
    }

    private void a(com.tianmu.biz.widget.q.a aVar) {
        int upY;
        int a2 = v.a().a(aVar);
        this.o = a2;
        if (a2 == 1 || a2 == 4) {
            this.b = aVar.getDownX();
            this.d = aVar.getDownY();
            this.f = aVar.getUpX();
            upY = aVar.getUpY();
        } else {
            if (a2 != 2) {
                return;
            }
            this.e = aVar.getMoveX();
            this.g = aVar.getMoveY();
            this.f = aVar.getMoveSX();
            upY = aVar.getMoveSY();
        }
        this.h = upY;
    }

    public void a(com.tianmu.c.j.c cVar) {
        if (cVar == null || this.i) {
            return;
        }
        a(cVar.t(), cVar.getWidth(), cVar.getHeight());
    }

    private void a(com.tianmu.c.j.c cVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z, int i11) {
        if (cVar == null || cVar.q() == null || cVar.q().size() == 0 || this.j || n.b().a() == null) {
            return;
        }
        for (int i12 = 0; i12 < cVar.q().size(); i12++) {
            String str = cVar.q().get(i12);
            if (str != null) {
                String replace = y0.a(str, i, i2, i3, i4, i5, i6, i7, i8, i9, i10).replace(PPSLabelView.Code, "");
                if (z) {
                    replace = replace.replace("_ADM_OPTIMIZATION_", "1");
                }
                int a2 = a(cVar, i11);
                f0.d("click view clickType = " + a2);
                n.b().a().a(a(y0.a(y0.b(y0.a(replace, a2), cVar.E()), d())), null, new d(this));
            }
        }
        this.j = true;
    }

    public void a(com.tianmu.c.j.c cVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z, int i11, boolean z2, boolean z3) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (cVar == null) {
            return;
        }
        try {
            f0.d("click view coordinate px : (" + i + "," + i2 + "," + i3 + "," + i4 + ")");
            f0.d("click screen coordinate px : (" + i5 + "," + i6 + "," + i7 + "," + i8 + ")");
            StringBuilder sb = new StringBuilder();
            sb.append("click view size px : (width = ");
            sb.append(i9);
            sb.append(",hegith = ");
            sb.append(i10);
            sb.append(")clickState = ");
            sb.append(i11);
            f0.d(sb.toString());
            if (i != -999) {
                int b = z.b(i);
                int b2 = z.b(i2);
                int b3 = z.b(i3);
                int b4 = z.b(i4);
                int b5 = z.b(i5);
                int b6 = z.b(i6);
                int b7 = z.b(i7);
                i14 = b;
                i15 = z.b(i8);
                i13 = b2;
                i12 = b7;
                i16 = b3;
                i17 = b6;
                i18 = b4;
                i19 = b5;
            } else {
                i12 = i7;
                i13 = i2;
                i14 = i;
                i15 = i8;
                i16 = i3;
                i17 = i6;
                i18 = i4;
                i19 = i5;
            }
            int b8 = z.b(i9);
            int b9 = z.b(i10);
            StringBuilder sb2 = new StringBuilder();
            try {
                sb2.append("click view coordinate dp : (");
                sb2.append(i14);
                sb2.append(",");
                sb2.append(i13);
                sb2.append(",");
                sb2.append(i16);
                sb2.append(",");
                sb2.append(i18);
                sb2.append(")");
                f0.d(sb2.toString());
                f0.d("click screen coordinate dp : (" + i19 + "," + i17 + "," + i12 + "," + i15 + ")");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("click view size dp : (width = ");
                sb3.append(b8);
                sb3.append(",hegith = ");
                sb3.append(b9);
                sb3.append(")");
                f0.d(sb3.toString());
                com.tianmu.c.i.d.a.b().a(cVar, new k(i14, i13, i16, i18, i19, i17, i12, i15, b8, b9));
                b(cVar.t(), b8, b9);
                int i20 = i15;
                int i21 = i12;
                int i22 = i17;
                int i23 = i19;
                int i24 = i18;
                int i25 = i16;
                int i26 = i13;
                int i27 = i14;
                a(cVar, i14, i13, i16, i18, i19, i22, i21, i20, b8, b9, z, i11);
                if (z3) {
                    a(TianmuSDK.getInstance().getContext(), cVar, a(y0.a(cVar.getLandingPageUrl() + "", i27, i26, i25, i24, i23, i22, i21, i20, b8, b9)), z2);
                }
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void a(com.tianmu.c.j.c cVar, boolean z, int i, Map<Object, Object> map, boolean z2) {
        if (i == -2) {
            a(map);
        } else if (i == -1) {
            b(map);
        }
        a(cVar, this.f10789a, this.c, this.e, this.g, this.b, this.d, this.f, this.h, this.k, this.l, z, this.o, z2, false);
    }

    public void a(e eVar) {
        if (eVar != null) {
            this.r = eVar.d();
            this.s = eVar.c();
            this.t = eVar.b();
        }
    }

    private void a(List<String> list, int i, int i2) {
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                b(list, i, i2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void a(List<String> list, int i, boolean z) {
        HashMap<String, String> hashMap = new HashMap<>(4);
        hashMap.put("__TM_PLAY_DURATION__", String.valueOf(i / 1000));
        hashMap.put("__TM_PLAY_MILLI_DURATION__", String.valueOf(i));
        hashMap.put("__TM_PLAY_FINISH__", String.valueOf(z ? 1 : 0));
        hashMap.put("__TM_COMBINE_INFO__", d());
        if (a()) {
            hashMap.put("__TM_AZ_GROUP__", String.valueOf(this.s));
            hashMap.put("__TM_AZ_INFO__", this.t);
        }
        if (b() == 1 || b() == 2) {
            hashMap.put("__TM_CLICK_GROUP__", String.valueOf(this.r));
        }
        n.b().a(list, hashMap, false);
    }

    public void a(List<String> list, boolean z) {
        HashMap<String, String> hashMap = new HashMap<>(1);
        hashMap.put("__TM_COMBINE_INFO__", d());
        if (a()) {
            hashMap.put("__TM_AZ_GROUP__", String.valueOf(this.s));
            hashMap.put("__TM_AZ_INFO__", this.t);
        }
        if (b() == 1 || b() == 2) {
            hashMap.put("__TM_CLICK_GROUP__", String.valueOf(this.r));
        }
        n.b().a(list, hashMap, z);
    }

    private void a(Map<Object, Object> map) {
        if (map == null || map.isEmpty()) {
            map = null;
        }
        if (map != null) {
            try {
                if (map.containsKey(0)) {
                    this.o = ((Integer) map.get(0)).intValue();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a(boolean z) {
        this.v = z;
    }

    public boolean a() {
        return this.v;
    }
}
