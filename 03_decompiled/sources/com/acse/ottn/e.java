package com.acse.ottn;

import android.view.accessibility.AccessibilityEvent;
import com.acse.ottn.io.reactivex.functions.Consumer;
import com.acse.ottn.io.reactivex.schedulers.Schedulers;
import com.acse.ottn.model.AccessiblityModel;
import com.acse.ottn.util.HelpShopAppUtil;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.ObjectStreamException;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public static e f1939a = null;
    public static String b = "acse_ShopHelperService";

    public class a implements Consumer<String> {
        public a() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
        }
    }

    public class b implements Consumer<Throwable> {
        public b() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            h2.b(e.b, "报错了=" + th.getMessage());
        }
    }

    public static e c() {
        if (f1939a == null) {
            synchronized (e.class) {
                try {
                    if (f1939a == null) {
                        f1939a = new e();
                    }
                } finally {
                }
            }
        }
        return f1939a;
    }

    public void a(AccessibilityEvent accessibilityEvent) {
    }

    public void b() {
    }

    public final Object d() throws ObjectStreamException {
        return f1939a;
    }

    public void a(AccessiblityModel accessiblityModel) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        treeMap.put("para", accessiblityModel.getData().getCoupon_activity_name());
        treeMap.put("app", accessiblityModel.getData().getPackage_name());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put("is_snt", "0");
        new l1().i(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(i.a()).subscribe(new a(), new b());
    }
}
