package com.yfanads.android.adx.components.base;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bm;
import com.yfanads.android.adx.interact.a;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f12451a = new LinkedHashMap();
    public final LinkedList b = new LinkedList();

    /* renamed from: com.yfanads.android.adx.components.base.a$a, reason: collision with other inner class name */
    public static class C1178a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f12452a = new a();
    }

    public a() {
        com.yfanads.android.adx.interact.a.a().a(new a.InterfaceC1180a() { // from class: fb1
            @Override // com.yfanads.android.adx.interact.a.InterfaceC1180a
            public final void a(int i, String[] strArr) {
                com.yfanads.android.adx.components.base.a.this.b(i, strArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i, String[] strArr) {
        if (com.yfanads.android.adx.utils.b.b()) {
            com.yfanads.android.adx.utils.a.c("ActionHelper action done");
            a(i, strArr);
        }
    }

    public final void a(int i, String[] strArr) {
        if (this.b.isEmpty()) {
            YFLog.warn("ActionHelper action but has no show views, return.");
            return;
        }
        double d = 0.0d;
        int i2 = 0;
        for (View view : this.b) {
            ThreadPoolExecutor threadPoolExecutor = com.yfanads.android.adx.utils.b.f12509a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int width = view.getWidth();
            int height = (view.getHeight() / 2) + i4;
            int[] iArr2 = c.a.f12505a.y;
            int i5 = ((width / 2) + i3) - iArr2[0];
            int i6 = height - iArr2[1];
            double sqrt = Math.sqrt((i6 * i6) + (i5 * i5));
            YFLog.debug("ActionHelper viewDistance " + sqrt);
            if (sqrt < d || d == 0.0d) {
                i2 = view.hashCode();
                d = sqrt;
            }
        }
        if (i2 <= 0) {
            com.yfanads.android.adx.utils.a.d("ActionHelper action minHashCode is 0");
            return;
        }
        com.yfanads.android.adx.components.model.a aVar = (com.yfanads.android.adx.components.model.a) this.f12451a.get(Integer.valueOf(i2));
        com.yfanads.android.adx.utils.a.a("ActionHelper action findCenter view start is " + aVar);
        if (aVar != null && aVar.g != null) {
            try {
                if (aVar.f) {
                    com.yfanads.android.adx.components.model.a aVar2 = (com.yfanads.android.adx.components.model.a) this.f12451a.remove(Integer.valueOf(i2));
                    boolean remove = this.b.remove(aVar.f12462a);
                    StringBuilder sb = new StringBuilder("ActionHelper action remove register ");
                    sb.append(aVar2 != null);
                    sb.append(" , showView ");
                    sb.append(remove);
                    com.yfanads.android.adx.utils.a.a(sb.toString());
                    if (remove) {
                        a("removeView");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            a("findCenterAds");
            aVar.g.a(i, strArr);
        }
        com.yfanads.android.adx.utils.a.a("ActionHelper action findCenter view end");
    }

    public static void b() {
        com.yfanads.android.adx.interact.a aVar = a.b.f12490a;
        if (aVar.k) {
            com.yfanads.android.adx.utils.a.a("ActionHelper stopAction ");
            try {
                com.yfanads.android.adx.interact.b bVar = aVar.e;
                if (bVar != null) {
                    bVar.a();
                    aVar.e = null;
                    aVar.b = null;
                }
                com.yfanads.android.adx.interact.d dVar = aVar.f;
                if (dVar != null) {
                    dVar.a();
                    aVar.f = null;
                    aVar.b = null;
                }
                aVar.k = false;
                com.yfanads.android.adx.utils.a.a("action stop success");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void a(boolean z) {
        Iterator it = this.f12451a.values().iterator();
        while (it.hasNext()) {
            b bVar = ((com.yfanads.android.adx.components.model.a) it.next()).h;
            if (bVar != null) {
                bVar.b(z);
            }
        }
    }

    public final void a() {
        com.yfanads.android.adx.interact.a aVar = a.b.f12490a;
        if (aVar.k) {
            com.yfanads.android.adx.utils.a.a("ActionHelper action is working");
            return;
        }
        if (YFListUtils.isEmpty(this.b)) {
            com.yfanads.android.adx.utils.a.d("ActionHelper startAction but showView is empty");
            b();
            return;
        }
        com.yfanads.android.adx.components.model.a aVar2 = (com.yfanads.android.adx.components.model.a) this.f12451a.get(Integer.valueOf(((View) this.b.get(0)).hashCode()));
        com.yfanads.android.adx.utils.a.a("ActionHelper startAction " + aVar2);
        if (aVar2 != null) {
            boolean z = !aVar2.d;
            aVar.j = z;
            int i = aVar2.b;
            aVar.c = i;
            if (i == 1) {
                float f = 10.0f;
                try {
                    BigDecimal bigDecimal = new BigDecimal(aVar2.e);
                    BigDecimal bigDecimal2 = new BigDecimal(14.0f);
                    BigDecimal bigDecimal3 = new BigDecimal(10.0f);
                    BigDecimal multiply = bigDecimal2.subtract(bigDecimal3).multiply(bigDecimal);
                    BigDecimal bigDecimal4 = new BigDecimal(100);
                    RoundingMode roundingMode = RoundingMode.HALF_UP;
                    f = bigDecimal3.add(multiply.divide(bigDecimal4, 2, roundingMode)).setScale(2, roundingMode).floatValue();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                aVar.d = f;
            } else if (i == 2) {
                float f2 = aVar2.e;
                float f3 = z ? 0.5f : 1.0f;
                float f4 = 0.1f;
                try {
                    BigDecimal bigDecimal5 = new BigDecimal(f2);
                    BigDecimal bigDecimal6 = new BigDecimal(f3);
                    BigDecimal bigDecimal7 = new BigDecimal(0.1f);
                    BigDecimal multiply2 = bigDecimal6.subtract(bigDecimal7).multiply(bigDecimal5);
                    BigDecimal bigDecimal8 = new BigDecimal(100);
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    f4 = bigDecimal7.add(multiply2.divide(bigDecimal8, 2, roundingMode2)).setScale(2, roundingMode2).floatValue();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                aVar.d = f4;
            }
            com.yfanads.android.adx.utils.a.a("action start registerAction");
            try {
                int i2 = aVar.c;
                if (i2 == 1) {
                    Context context = com.yfanads.android.adx.service.d.b;
                    if (aVar.b == null) {
                        aVar.b = (Vibrator) context.getApplicationContext().getSystemService("vibrator");
                    }
                    if (aVar.f12489a == null) {
                        aVar.f12489a = (SensorManager) context.getApplicationContext().getSystemService(bm.ac);
                    }
                    if (aVar.e == null) {
                        com.yfanads.android.adx.interact.b bVar = new com.yfanads.android.adx.interact.b(aVar);
                        aVar.e = bVar;
                        bVar.f12491a = aVar.d;
                    }
                    aVar.e.a(aVar.f12489a);
                    aVar.k = true;
                    com.yfanads.android.adx.utils.a.a("action start shake success");
                    return;
                }
                if (i2 == 2) {
                    Context context2 = com.yfanads.android.adx.service.d.b;
                    if (aVar.b == null) {
                        aVar.b = (Vibrator) context2.getApplicationContext().getSystemService("vibrator");
                    }
                    if (aVar.f12489a == null) {
                        aVar.f12489a = (SensorManager) context2.getApplicationContext().getSystemService(bm.ac);
                    }
                    if (aVar.f == null) {
                        com.yfanads.android.adx.interact.d dVar = new com.yfanads.android.adx.interact.d(aVar);
                        aVar.f = dVar;
                        float f5 = aVar.d;
                        dVar.f12496a = f5;
                        YFLog.debug("twistDetector threshold:" + f5);
                    }
                    boolean a2 = aVar.f.a(aVar.f12489a);
                    aVar.k = true;
                    com.yfanads.android.adx.utils.a.a("action start twist :".concat(a2 ? "Success" : "Fail"));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public final void a(String str) {
        com.yfanads.android.adx.utils.a.a("ActionHelper checkStartAction from " + str + " , show " + this.b.size());
        if (YFListUtils.isEmpty(this.b)) {
            b();
        } else {
            a();
        }
    }

    public final synchronized void a(View view) {
        try {
            if (this.b.contains(view)) {
                com.yfanads.android.adx.components.model.a aVar = (com.yfanads.android.adx.components.model.a) this.f12451a.get(Integer.valueOf(view.hashCode()));
                if (aVar != null) {
                    this.b.remove(aVar.f12462a);
                }
                com.yfanads.android.adx.utils.a.a("ActionHelper removeShowView " + view.hashCode() + " , " + this.b.size());
                a("removeShowView");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(com.yfanads.android.adx.components.model.a aVar) {
        try {
            if (aVar == null) {
                YFLog.high("ActionHelper unRegisterViewAction actionModel is null");
                return;
            }
            YFLog.debug("unRegisterViewAction showViews size" + this.b.size() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + aVar.f12462a);
            ViewGroup viewGroup = aVar.f12462a;
            if (viewGroup != null) {
                this.f12451a.remove(Integer.valueOf(viewGroup.hashCode()));
                this.b.remove(aVar.f12462a);
                b bVar = aVar.h;
                if (bVar != null) {
                    bVar.b(aVar.f12462a);
                    aVar.h = null;
                }
                aVar.f12462a = null;
                aVar.g = null;
                YFLog.debug("unRegisterViewAction showViews size" + this.b.size());
            } else {
                YFLog.high("ActionHelper unRegisterViewAction action view is null");
            }
            aVar.g = null;
            a("unRegisterViewAction");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
