package cn.fly.commons.a;

import android.text.TextUtils;
import cn.fly.commons.C1257r;
import cn.fly.commons.ae;
import cn.fly.commons.x;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.k;
import com.cdo.oaps.ad.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class o extends c {
    private volatile long b;
    private volatile AtomicInteger c;

    public o() {
        super(x.b("002Ref4f"), 0L, x.b("004;ef4f!ehci"), 300L, c.a(x.b("002Ref4f"), (Long) 0L));
        this.b = 0L;
        this.c = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.b = System.currentTimeMillis();
        C1257r.a(new cn.fly.tools.utils.d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.o.2
            @Override // cn.fly.tools.utils.d
            public void a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(x.b("005Reidkdkddek"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String MD5 = Data.MD5(TextUtils.join("", arrayList2));
                        ae b = ae.b();
                        String str = ae.j;
                        String b2 = b.b(str, (String) null);
                        long currentTimeMillis = System.currentTimeMillis();
                        ae b3 = ae.b();
                        String str2 = ae.k;
                        long b4 = b3.b(str2, 0L);
                        long intValue = ((Integer) o.this.a(x.b("005?ef+f?di;ci"), (String) Integer.valueOf(p.j))).intValue() * 1000;
                        if (b2 == null || !b2.equals(MD5) || currentTimeMillis - intValue >= b4) {
                            o.this.a(0L, "WLMT", (Object) arrayList, true);
                            ae.b().a(str, MD5);
                            ae.b().a(str2, currentTimeMillis);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().w(th);
                    }
                }
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void d() {
        cn.fly.tools.utils.k.a().a(getClass().getName(), new k.a() { // from class: cn.fly.commons.a.o.1
            @Override // cn.fly.tools.utils.k.a
            public void a() {
                if (o.this.g()) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis() - o.this.b;
                        long intValue = ((Integer) cn.fly.commons.c.a("wsct", 300)).intValue() * 1000;
                        if (currentTimeMillis >= intValue) {
                            o.this.m();
                        } else if (o.this.c.get() == 0) {
                            o.this.c.getAndSet(1);
                            o.this.a(Boolean.TRUE);
                            d.a().a(o.this, (intValue - currentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                }
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        Object obj = this.f1142a;
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            this.c.set(0);
        }
        m();
    }
}
