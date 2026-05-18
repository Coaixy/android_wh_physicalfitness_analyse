package cn.fly.commons.a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.ae;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class n extends c {
    public n() {
        super(cn.fly.commons.o.a("002Qfgdi"), 0L, cn.fly.commons.o.a("0052fgdiejKdj"), 3600L, c.a(cn.fly.commons.o.a("002Qfgdi"), (Long) 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        DH.requester(FlySDK.getContext()).getMwfo().getMwlfo().request(new DH.DHResponder() { // from class: cn.fly.commons.a.n.2
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                HashMap<String, Object> hashMap = new HashMap<>();
                HashMap<String, Object> mwfo = dHResponse.getMwfo();
                if (mwfo == null) {
                    return;
                }
                String str = (String) mwfo.get("bsmt");
                String str2 = (String) mwfo.get("ssmt");
                if (!TextUtils.isEmpty(str)) {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        Iterator<HashMap<String, Object>> it = mwlfo.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            HashMap<String, Object> next = it.next();
                            Object obj = next.get(cn.fly.commons.o.a("005)fjeleleefl"));
                            if (obj != null && String.valueOf(obj).equals(str)) {
                                hashMap.putAll(next);
                                break;
                            }
                        }
                        hashMap.remove(cn.fly.commons.o.a("005*fjeleleefl"));
                        hashMap.remove(cn.fly.commons.o.a("004^eleleefl"));
                    }
                } else if (TextUtils.isEmpty(str2) || cn.fly.commons.o.a("0148iedgMePehSeCdkfgRe6iffifididcig").equalsIgnoreCase(str2)) {
                    return;
                }
                hashMap.putAll(mwfo);
                hashMap.put("ssmt", str2);
                hashMap.put("bsmt", str);
                n.this.a("WIMT", hashMap, true);
                TreeMap treeMap = new TreeMap();
                treeMap.put("ssmt", str2);
                treeMap.put("bsmt", str);
                ae.b().a(ae.i, Data.MD5(new JSONObject(treeMap).toString()));
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void d() {
        cn.fly.tools.utils.k.a().a(getClass().getName(), new k.a() { // from class: cn.fly.commons.a.n.1
            @Override // cn.fly.tools.utils.k.a
            public void a() {
                if (n.this.g()) {
                    n.this.m();
                }
            }
        });
    }

    @Override // cn.fly.commons.a.c
    public void a() {
        m();
    }
}
