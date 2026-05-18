package cn.fly.commons.a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.ae;
import cn.fly.commons.x;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class i extends c {
    public i() {
        super(x.b("003Kehdbeh"), 0L, x.b("006+ehdbehdi)ci"), 2592000L, c.a(x.b("003Kehdbeh"), (Long) 0L));
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        DH.requester(FlySDK.getContext()).getSA().request(new DH.DHResponder() { // from class: cn.fly.commons.a.i.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                ArrayList<HashMap<String, String>> sa = dHResponse.getSA();
                if (sa == null || sa.isEmpty()) {
                    return;
                }
                long b = ae.b().b(ae.d, 0L);
                long b2 = i.this.b() * 1000;
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = currentTimeMillis - b2 >= b;
                if (!z) {
                    ArrayList<HashMap<String, String>> readArrayListFromFile = ResHelper.readArrayListFromFile(cn.fly.commons.n.e, true);
                    Iterator<HashMap<String, String>> it = sa.iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str = it.next().get(x.b("003i_dgdi"));
                        if (!TextUtils.isEmpty(str)) {
                            Iterator<HashMap<String, String>> it2 = readArrayListFromFile.iterator();
                            while (it2.hasNext()) {
                                if (str.equals(it2.next().get(x.b("003iBdgdi")))) {
                                    break;
                                }
                            }
                            z = true;
                            break loop0;
                        }
                    }
                }
                if (z) {
                    i.this.a(0L, "SALMT", sa);
                    ResHelper.saveArrayListToFile(sa, cn.fly.commons.n.e, true);
                    ae.b().a(ae.d, currentTimeMillis);
                }
            }
        });
    }
}
