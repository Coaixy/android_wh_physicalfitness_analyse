package cn.fly.commons.a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.ae;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import com.cdo.oaps.ad.OapsKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e extends c {
    public e() {
        super("l", 0L, cn.fly.commons.n.a("004e'ch$bh"), 86400L, c.a("l", (Long) 0L));
    }

    @Override // cn.fly.commons.a.c
    public void a() throws Throwable {
        long b = ae.b().b("key_lgwst", 0L);
        if (DH.SyncMtd.checkPermission(cn.fly.commons.n.a("036bcTbabhbibgbabjZhdObhbdbgdgdgbgbiLc8bjcbdidbcegbegbfedcceaccbfcjdadbdaeg")) && DH.SyncMtd.checkPermission(cn.fly.commons.n.a("036bcYbabhbibgbabj$hd%bhbdbgdgdgbgbi[cNbjdbcbcbegcjcjbfedcceaccbfcjdadbdaeg")) && System.currentTimeMillis() - b >= 1800000) {
            C1257r.a(new cn.fly.tools.utils.d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.e.1
                @Override // cn.fly.tools.utils.d
                public void a(ArrayList<HashMap<String, Object>> arrayList) {
                    ae.b().a("key_lgwst", System.currentTimeMillis());
                    e.this.a(arrayList);
                }
            });
        } else {
            a((ArrayList<HashMap<String, Object>>) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ArrayList<HashMap<String, Object>> arrayList) {
        try {
            a(arrayList, 2);
            a(arrayList, 1);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    private void a(final ArrayList<HashMap<String, Object>> arrayList, final int i) {
        DH.RequestBuilder mbcdi = DH.requester(FlySDK.getContext()).getMcdi().getMbcdi();
        if (i == 1) {
            mbcdi.getPosCommForce(30, 0, true, false);
        } else {
            mbcdi.getPosCommForce(0, 15, true, false);
        }
        mbcdi.request(new DH.DHResponder() { // from class: cn.fly.commons.a.e.2
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                List posCommForce = dHResponse.getPosCommForce(new int[0]);
                if (posCommForce == null || posCommForce.isEmpty()) {
                    return;
                }
                List<HashMap<String, Object>> a2 = e.this.a(posCommForce);
                if (a2 != null && !a2.isEmpty()) {
                    for (HashMap<String, Object> hashMap : a2) {
                        if (hashMap != null && !hashMap.isEmpty()) {
                            e.this.a(hashMap, hashMap);
                            String mcdi = dHResponse.getMcdi();
                            String mbcdi2 = dHResponse.getMbcdi();
                            if (!TextUtils.isEmpty(mbcdi2)) {
                                hashMap.put("cbsmt", mbcdi2);
                            }
                            if (!TextUtils.isEmpty(mcdi)) {
                                hashMap.put("cssmt", mcdi);
                            }
                            if (e.this.i()) {
                                hashMap.put(OapsKey.KEY_PAGE_TYPE, 1);
                            } else {
                                hashMap.put(OapsKey.KEY_PAGE_TYPE, 2);
                            }
                            hashMap.put("lctpmt", Integer.valueOf(i));
                            ArrayList arrayList2 = arrayList;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                hashMap.put("wilmt", arrayList);
                            }
                            e.this.a("LCMT", hashMap);
                        }
                    }
                }
                if (i == 1) {
                    cn.fly.tools.utils.e.a().a(posCommForce.get(posCommForce.size() - 1));
                }
            }
        });
    }
}
