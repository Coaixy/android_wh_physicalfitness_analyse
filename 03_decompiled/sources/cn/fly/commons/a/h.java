package cn.fly.commons.a;

import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.ae;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h extends c {
    public h() {
        super(null, null, c.a(cn.fly.commons.m.a("003fii"), (Long) 0L));
    }

    private boolean m() {
        return cn.fly.commons.c.a(cn.fly.commons.m.a("003fii"));
    }

    private boolean n() {
        return cn.fly.commons.c.a(cn.fly.commons.m.a("002 fk%g"));
    }

    private boolean o() {
        return cn.fly.commons.c.a(cn.fly.commons.m.a("002EfiQg"));
    }

    @Override // cn.fly.commons.a.c
    public long b() {
        try {
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(new Date())));
            calendar.add(5, 1);
            long timeInMillis2 = (calendar.getTimeInMillis() - timeInMillis) + new SecureRandom().nextInt(240000);
            return (timeInMillis2 / 1000) + (timeInMillis2 % 1000 == 0 ? 0 : 1);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0L;
        }
    }

    @Override // cn.fly.commons.a.c
    public boolean g() {
        return m() && h();
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        if (m()) {
            if (!n()) {
                o();
            }
            long currentTimeMillis = System.currentTimeMillis();
            long longValue = ((Long) a(cn.fly.commons.m.a("004f;hkFlf"), (String) 2592000L)).longValue() * 1000;
            long b = ae.b().b(ae.c, 0L);
            boolean a2 = C1257r.a(currentTimeMillis, b);
            Object obj = this.f1142a;
            final boolean z = true;
            boolean z2 = obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            if (currentTimeMillis - longValue < b && a2) {
                z = false;
            }
            if (z || z2) {
                DH.requester(FlySDK.getContext()).getIAForce(false, z2).request(new DH.DHResponder() { // from class: cn.fly.commons.a.h.1
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        ArrayList<HashMap<String, String>> iAForce = dHResponse.getIAForce(new int[0]);
                        if (iAForce == null || iAForce.isEmpty() || !z) {
                            return;
                        }
                        h.this.a(iAForce);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ArrayList<HashMap<String, String>> arrayList) {
        a(((Long) a(cn.fly.commons.m.a("004fDfe!ih"), (String) 0L)).longValue(), "ALSAMT", arrayList);
        ae.b().a(ae.c, System.currentTimeMillis());
    }
}
