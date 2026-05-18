package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.acse.ottn.activity.AcseHelpManager;
import com.acse.ottn.io.reactivex.functions.Consumer;
import com.acse.ottn.io.reactivex.schedulers.Schedulers;
import com.acse.ottn.model.AccessiblityModel;
import com.acse.ottn.util.HelpShopAppUtil;
import com.alibaba.fastjson.JSON;
import com.obs.services.internal.Constants;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.ObjectStreamException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class d4 {
    public static d4 c = null;
    public static String d = "ScrolledReadUtil";
    public static String e = "";

    /* renamed from: a, reason: collision with root package name */
    public List<String> f1921a;
    public int b = 0;

    public class a implements Consumer<AccessiblityModel> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f1922a;

        public a(String str) {
            this.f1922a = str;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(AccessiblityModel accessiblityModel) throws Exception {
            h2.a(d4.d, "请求成功 string =" + accessiblityModel.toString());
            if (1 == accessiblityModel.getR()) {
                d.d().a(accessiblityModel, this.f1922a);
            }
        }
    }

    public class b implements Consumer<Throwable> {
        public b() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            h2.b(d4.d, "报错了=" + th.getMessage());
            if (d4.this.f1921a != null) {
                d4.this.f1921a.removeAll(d4.this.f1921a);
            }
        }
    }

    public static d4 c() {
        if (c == null) {
            synchronized (d4.class) {
                try {
                    if (c == null) {
                        c = new d4();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final boolean b() {
        long d2 = n3.a().d("scrolled_screen_time");
        h2.b(d, "controlCouponShow appPageName =" + (System.currentTimeMillis() - d2));
        if (System.currentTimeMillis() - d2 < 1000) {
            h2.a(d, "controlCouponShow return false ");
            return false;
        }
        n3.a().a("scrolled_screen_time", System.currentTimeMillis());
        h2.a(d, "controlCouponShow return true");
        return true;
    }

    public final Object d() throws ObjectStreamException {
        return c;
    }

    public void a(AccessibilityService accessibilityService) {
        if (TextUtils.isEmpty(e)) {
            return;
        }
        if (e.equals(o.c().b) || e.equals(o.c().c) || e.equals(o.c().d) || e.equals(o.c().e) || e.equals(o.c().f) || e.equals(o.c().k) || e.equals(o.c().j) || e.equals(o.c().i) || e.equals(o.c().h)) {
            if (n3.a() == null) {
                new AcseHelpManager.InitSdk().setContext(accessibilityService.getApplication()).build();
            }
            String e2 = n3.a().e("scroll_state");
            h2.a(d, "CommonUtil.SCROLLED_SCREEN_START=" + e2);
            if (e2.equals(l0.q) && b()) {
                String str = o.c().t;
                if (!e.equals(o.c().h) && !e.equals(o.c().i)) {
                    if (e.equals(o.c().k) || e.equals(o.c().j)) {
                        str = o.c().u;
                    }
                } else {
                    str = o.c().w;
                }
                List<String> list = this.f1921a;
                if (list != null) {
                    list.removeAll(list);
                    this.f1921a.clear();
                }
                try {
                    this.f1921a = new ArrayList();
                    a(accessibilityService.getRootInActiveWindow());
                    if (a(this.f1921a)) {
                        n3.a().b("scroll_state", l0.p);
                        a(accessibilityService, this.f1921a, str, str + "m");
                    }
                } catch (Throwable th) {
                    List<String> list2 = this.f1921a;
                    if (list2 != null) {
                        list2.removeAll(list2);
                        this.b = 0;
                        this.f1921a = new ArrayList();
                        n3.a().b("scroll_state", "0");
                    }
                    h2.a(d, th.getMessage());
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getChildCount() != 0) {
            if (accessibilityNodeInfo != null) {
                for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
                    try {
                        if (accessibilityNodeInfo.getChild(i) != null) {
                            a(accessibilityNodeInfo.getChild(i));
                        }
                    } catch (Throwable th) {
                        n3.a().b("scroll_state", "0");
                        h2.a("ScrolledReadUtil", th.getMessage());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (accessibilityNodeInfo.getText() != null) {
            String trim = accessibilityNodeInfo.getText().toString().trim();
            if (trim.length() >= 25 || trim.length() <= 2) {
                return;
            }
            this.b = t0.b().a(trim, this.b);
            if (t0.b().a(this.b) && this.f1921a.size() < 100) {
                this.f1921a.add(trim);
                return;
            }
            List<String> list = this.f1921a;
            if (list != null) {
                list.removeAll(list);
                this.f1921a.clear();
                this.b = 0;
                n3.a().b("scroll_state", "0");
                return;
            }
            return;
        }
        if (accessibilityNodeInfo.getContentDescription() != null) {
            String trim2 = accessibilityNodeInfo.getContentDescription().toString().trim();
            if (trim2.length() >= 25 || trim2.length() <= 2) {
                return;
            }
            this.b = t0.b().a(trim2, this.b);
            if (t0.b().a(this.b) && this.f1921a.size() < 100) {
                this.f1921a.add(trim2);
                return;
            }
            List<String> list2 = this.f1921a;
            if (list2 != null) {
                list2.removeAll(list2);
                this.f1921a.clear();
                this.b = 0;
                n3.a().b("scroll_state", "0");
            }
        }
    }

    public boolean a(List<String> list) {
        if (list != null && list.size() != 0) {
            h2.a(d, "samon--lists  =" + list);
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).trim().equals("进店逛逛") || list.get(i).trim().equals("天猫国际") || list.get(i).trim().equals("去频道逛逛")) {
                    h2.a("zkj_samon", "包含");
                    return true;
                }
            }
            return false;
        }
        h2.a(d, "lists = null");
        return false;
    }

    public final void a(AccessibilityService accessibilityService, List<String> list, String str, String str2) {
        h2.a(d, "current packageName  =" + str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        treeMap.put("app", str);
        HelpShopAppUtil.getInstance();
        treeMap.put(Constants.ObsRequestParams.MARKER, HelpShopAppUtil.sessionExID());
        if (list != null) {
            treeMap.put("data", JSON.toJSONString(list));
            h2.a(d, "getCouponInfo string =" + JSON.toJSONString(list));
        } else {
            treeMap.put("data", "");
        }
        treeMap.put("product_info", n3.a().e("goods_info"));
        treeMap.put("new_version", l0.k);
        treeMap.put("coupon_type", t0.b().j(str));
        treeMap.put("genuine_packagename", str2);
        treeMap.put(bm.F, n4.b());
        treeMap.put("is_snt", l0.k);
        treeMap.put("version", l0.x);
        new l1().j(t0.b().a(treeMap, "")).observeOn(i.a()).subscribeOn(Schedulers.newThread()).subscribe(new a(str), new b());
    }
}
