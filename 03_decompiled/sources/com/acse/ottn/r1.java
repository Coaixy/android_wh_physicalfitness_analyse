package com.acse.ottn;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.acse.ottn.activity.AcseHelpManager;
import com.acse.ottn.io.reactivex.functions.Consumer;
import com.acse.ottn.io.reactivex.schedulers.Schedulers;
import com.acse.ottn.model.AccessiblityModel;
import com.acse.ottn.util.HelpShopAppUtil;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.obs.services.internal.Constants;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.ObjectStreamException;
import java.util.List;
import java.util.TreeMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class r1 {

    /* renamed from: a, reason: collision with root package name */
    public static r1 f2118a = null;
    public static String b = "HttpUtil";

    public class a implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnIndividuationCallBack f2119a;

        public a(AcseHelpManager.OnIndividuationCallBack onIndividuationCallBack) {
            this.f2119a = onIndividuationCallBack;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            this.f2119a.onIndividuationState(true);
            h2.b("ShopHelperService", "报错了=" + th.getMessage());
        }
    }

    public class a0 implements Consumer<Throwable> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class b implements Consumer<String> {
        public b() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.getInt(com.kuaishou.weapon.p0.t.k) != 1) {
                    return;
                }
                n3.a().b("tag_homepage_info", jSONObject.getString("data"));
            } catch (Throwable unused) {
            }
        }
    }

    public class b0 implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnOpenPermission f2121a;

        public b0(AcseHelpManager.OnOpenPermission onOpenPermission) {
            this.f2121a = onOpenPermission;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt(com.kuaishou.weapon.p0.t.k) != 1) {
                AcseHelpManager.OnOpenPermission onOpenPermission = this.f2121a;
                if (onOpenPermission != null) {
                    onOpenPermission.openPermission(false);
                    return;
                }
                return;
            }
            n3.a().b("oppo_state", jSONObject.getString("oppo_state"));
            if (jSONObject.getInt("open_plugin_permission") == 1) {
                AcseHelpManager.OnOpenPermission onOpenPermission2 = this.f2121a;
                if (onOpenPermission2 != null) {
                    onOpenPermission2.openPermission(true);
                    return;
                }
                return;
            }
            AcseHelpManager.OnOpenPermission onOpenPermission3 = this.f2121a;
            if (onOpenPermission3 != null) {
                onOpenPermission3.openPermission(false);
            }
        }
    }

    public class c implements Consumer<Throwable> {
        public c() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            h2.b("HttpUtil", "报错了=" + th.getMessage());
        }
    }

    public class c0 implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnOpenPermission f2123a;

        public c0(AcseHelpManager.OnOpenPermission onOpenPermission) {
            this.f2123a = onOpenPermission;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            AcseHelpManager.OnOpenPermission onOpenPermission = this.f2123a;
            if (onOpenPermission != null) {
                onOpenPermission.openPermission(false);
            }
        }
    }

    public class d implements Consumer<String> {
        public d() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt(com.kuaishou.weapon.p0.t.k) == 1) {
                n3.a().b("tag_homepage_info", jSONObject.getString("data"));
            } else {
                n3.a().b("tag_homepage_info", "");
            }
        }
    }

    public class d0 implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnOpenPermission f2125a;

        public d0(AcseHelpManager.OnOpenPermission onOpenPermission) {
            this.f2125a = onOpenPermission;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f2125a != null) {
                if (jSONObject.getInt(com.kuaishou.weapon.p0.t.k) == 1) {
                    this.f2125a.openPermission(AcseHelpManager.isOPenPermission());
                } else {
                    this.f2125a.openPermission(true);
                }
            }
        }
    }

    public class e implements Consumer<Throwable> {
        public e() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            h2.b("HttpUtil", "报错了=" + th.getMessage());
        }
    }

    public class e0 implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnOpenPermission f2127a;

        public e0(AcseHelpManager.OnOpenPermission onOpenPermission) {
            this.f2127a = onOpenPermission;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            AcseHelpManager.OnOpenPermission onOpenPermission = this.f2127a;
            if (onOpenPermission != null) {
                onOpenPermission.openPermission(AcseHelpManager.isOPenPermission());
            }
        }
    }

    public class f implements Consumer<AccessiblityModel> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2128a;
        public final /* synthetic */ i0 b;

        public f(String str, i0 i0Var) {
            this.f2128a = str;
            this.b = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(AccessiblityModel accessiblityModel) throws Exception {
            h2.a(r1.b, "请求成功 string =" + accessiblityModel.toString());
            p4.a().b(2, this.f2128a, " r =" + accessiblityModel.getR());
            i0 i0Var = this.b;
            if (i0Var != null) {
                i0Var.a(accessiblityModel);
            }
            n3.a().a("coupon_request_time", 0L);
        }
    }

    public class f0 implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2129a;

        public f0(String str) {
            this.f2129a = str;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            o1.c().a(this.f2129a);
        }
    }

    public class g implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2130a;

        public g(i0 i0Var) {
            this.f2130a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            h2.b(r1.b, "报错了=" + th.getMessage());
            i0 i0Var = this.f2130a;
            if (i0Var != null) {
                i0Var.a(th.getMessage());
            }
        }
    }

    public class g0 implements Consumer<Throwable> {
        public g0() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class h implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2132a;

        public h(i0 i0Var) {
            this.f2132a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            int i = new JSONObject(str).getInt(com.kuaishou.weapon.p0.t.k);
            i0 i0Var = this.f2132a;
            if (i0Var != null) {
                if (i == 1) {
                    i0Var.a((AccessiblityModel) null);
                } else {
                    i0Var.a((String) null);
                }
            }
        }
    }

    public class h0 implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AcseHelpManager.OnIndividuationCallBack f2133a;

        public h0(AcseHelpManager.OnIndividuationCallBack onIndividuationCallBack) {
            this.f2133a = onIndividuationCallBack;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            if (new JSONObject(str).getInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL) == 1) {
                this.f2133a.onIndividuationState(true);
            } else {
                this.f2133a.onIndividuationState(false);
            }
        }
    }

    public class i implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2134a;

        public i(i0 i0Var) {
            this.f2134a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            i0 i0Var = this.f2134a;
            if (i0Var != null) {
                i0Var.a((String) null);
            }
        }
    }

    public interface i0 {
        void a(AccessiblityModel accessiblityModel);

        void a(String str);
    }

    public class j implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2135a;

        public j(i0 i0Var) {
            this.f2135a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(com.kuaishou.weapon.p0.t.k);
            i0 i0Var = this.f2135a;
            if (i0Var != null) {
                if (i != 1) {
                    i0Var.a((String) null);
                    return;
                }
                int i2 = jSONObject.getInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                AccessiblityModel accessiblityModel = new AccessiblityModel();
                accessiblityModel.setRed_package(i2);
                this.f2135a.a(accessiblityModel);
            }
        }
    }

    public interface j0 {
        void a(int i, int i2);
    }

    public class k implements Consumer<String> {
        public k() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
        }
    }

    public class l implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2137a;

        public l(i0 i0Var) {
            this.f2137a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            i0 i0Var = this.f2137a;
            if (i0Var != null) {
                i0Var.a((String) null);
            }
        }
    }

    public class m implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2138a;

        public m(i0 i0Var) {
            this.f2138a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            if (new JSONObject(str).getInt(com.kuaishou.weapon.p0.t.k) == 1) {
                this.f2138a.a((AccessiblityModel) null);
            } else {
                this.f2138a.a((String) null);
            }
        }
    }

    public class n implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i0 f2139a;

        public n(i0 i0Var) {
            this.f2139a = i0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            i0 i0Var = this.f2139a;
            if (i0Var != null) {
                i0Var.a((String) null);
            }
        }
    }

    public class o implements Consumer<String> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
        }
    }

    public class p implements Consumer<Throwable> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class q implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j0 f2140a;

        public q(j0 j0Var) {
            this.f2140a = j0Var;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(com.kuaishou.weapon.p0.t.k);
            int i2 = jSONObject.getInt("code");
            j0 j0Var = this.f2140a;
            if (j0Var != null) {
                j0Var.a(i, i2);
            }
        }
    }

    public class r implements Consumer<Throwable> {
        public r() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class s implements Consumer<String> {
        public s() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            t0.b().k(str);
        }
    }

    public class t implements Consumer<Throwable> {
        public t() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            StringBuilder sb = new StringBuilder();
            sb.append("throwable =");
            sb.append(th.getMessage());
        }
    }

    public class u implements Consumer<String> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
        }
    }

    public class v implements Consumer<Throwable> {
        public v() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class w implements Consumer<Throwable> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class x implements Consumer<String> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            JSONObject jSONObject = new JSONObject(str);
            n3.a().b("auto_start", jSONObject.getString("auto_start"));
            n3.a().b("relevancy_start", jSONObject.getString("relevancy_start"));
            n3.a().b("service_show_view", jSONObject.getString("service_show_view"));
        }
    }

    public class y implements Consumer<Throwable> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
        }
    }

    public class z implements Consumer<String> {
        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
        }
    }

    public static r1 c() {
        if (f2118a == null) {
            synchronized (r1.class) {
                try {
                    if (f2118a == null) {
                        f2118a = new r1();
                    }
                } finally {
                }
            }
        }
        return f2118a;
    }

    public static void f() {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        new com.acse.ottn.g0().q(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new x(), new y());
    }

    public void b() {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put(bm.H, n4.i());
        treeMap.put("device_product", n4.j());
        treeMap.put(bm.F, n4.b());
        treeMap.put("system_model", n4.p());
        treeMap.put(bm.E, n4.a());
        treeMap.put("device_device", n4.d());
        treeMap.put("device_fubgerprint", n4.f());
        treeMap.put("device_SDK", n4.k() + "");
        treeMap.put("system_version", n3.a().e("getSystemVersion"));
        treeMap.put("plunin_version", "0");
        treeMap.put("is_snt", "0");
        new com.acse.ottn.g0().e(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new k(), new v());
    }

    public final Object d() throws ObjectStreamException {
        return f2118a;
    }

    public void e() {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put(Constants.ObsRequestParams.MARKER, HelpShopAppUtil.sessionExID());
        treeMap.put("new_version", l0.k);
        treeMap.put("maven_version", com.acse.ottn.f0.f);
        new l1().a(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new d(), new e());
    }

    public void g() {
        TreeMap treeMap = new TreeMap();
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put("version", com.acse.ottn.f0.f);
        treeMap.put("mobile_id", n4.o());
        treeMap.put("mobile", n4.b());
        treeMap.put("mobile_version_release", l0.y);
        treeMap.put("app_versione", l0.x);
        treeMap.put("app_system_model", n4.d());
        treeMap.put("device_product", n4.j());
        treeMap.put(CrashHianalyticsData.TIME, System.currentTimeMillis() + "");
        treeMap.put("device_SDK", n4.k() + "");
        treeMap.put("system_model", n4.p());
        new v0().a(t0.b().a(treeMap)).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new s(), new t());
    }

    public static void d(String str) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put("app", str);
        treeMap.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        new l1().g(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new o(), new p());
    }

    public void a(Activity activity, AcseHelpManager.OnOpenPermission onOpenPermission) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put(bm.H, n4.i());
        treeMap.put("device_product", n4.j());
        treeMap.put(bm.F, n4.b());
        treeMap.put("system_model", n4.p());
        treeMap.put(bm.E, n4.a());
        treeMap.put("device_device", n4.d());
        treeMap.put("device_fubgerprint", n4.f());
        treeMap.put("device_SDK", n4.k() + "");
        treeMap.put("system_version", n4.q());
        treeMap.put("harmonyDisplayVersion", n4.e());
        treeMap.put("accessiblity_state", com.acse.ottn.b.c().e() ? "1" : "0");
        treeMap.put("flow_window_state", Settings.canDrawOverlays(activity) ? "1" : "0");
        treeMap.put("maven_version", com.acse.ottn.f0.f);
        if (activity != null) {
            treeMap.put("plunin_version", w1.a().a((Context) activity).getVersion());
        }
        treeMap.put("is_snt", "0");
        new com.acse.ottn.g0().l(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new b0(onOpenPermission), new c0(onOpenPermission));
    }

    public static void c(String str) {
        n3.a().b("sys_dialog_text", "");
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, str);
        new com.acse.ottn.g0().m(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new z(), new a0());
    }

    public void b(String str) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put(Constants.ObsRequestParams.MARKER, HelpShopAppUtil.sessionExID());
        treeMap.put("new_version", l0.k);
        treeMap.put("app", str);
        treeMap.put("maven_version", com.acse.ottn.f0.f);
        new l1().b(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new b(), new c());
    }

    public void a(AcseHelpManager.OnOpenPermission onOpenPermission) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put(bm.H, n4.i());
        treeMap.put("device_product", n4.j());
        treeMap.put(bm.F, n4.b());
        treeMap.put("system_model", n4.p());
        treeMap.put(bm.E, n4.a());
        treeMap.put("device_device", n4.d());
        treeMap.put("device_fubgerprint", n4.f());
        treeMap.put("device_SDK", n4.k() + "");
        treeMap.put("system_version", n3.a().e("getSystemVersion"));
        treeMap.put("plunin_version", w1.a().a(HelpShopAppUtil.getContext().getPackageName()).getVersion());
        treeMap.put("is_snt", "0");
        new com.acse.ottn.g0().h(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new d0(onOpenPermission), new e0(onOpenPermission));
    }

    public static void b(String str, String str2, i0 i0Var) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("username", str);
        treeMap.put("password", str2);
        new l1().l(RequestBody.create(MediaType.parse("application/json,utf-8"), JSON.toJSONString(treeMap))).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new h(i0Var), new i(i0Var));
    }

    public void a(String str) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put("version", w1.a().a(HelpShopAppUtil.getContext().getPackageName()).getVersion());
        treeMap.put("is_snt", "0");
        treeMap.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, str);
        new com.acse.ottn.g0().d(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new f0(str), new g0());
    }

    public void a(AcseHelpManager.OnIndividuationCallBack onIndividuationCallBack) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        new com.acse.ottn.g0().o(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new h0(onIndividuationCallBack), new a(onIndividuationCallBack));
    }

    public void a(List<String> list, String str, String str2, String str3, i0 i0Var) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            TreeMap treeMap = new TreeMap();
            treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
            treeMap.put("app", str);
            HelpShopAppUtil.getInstance();
            treeMap.put(Constants.ObsRequestParams.MARKER, HelpShopAppUtil.sessionExID());
            if (list != null) {
                String jSONString = JSON.toJSONString(list);
                if (l0.d) {
                    n3.a().b("title_data", jSONString);
                }
                treeMap.put("data", jSONString);
            } else {
                n3.a().b("title_data", "");
                treeMap.put("data", "");
            }
            treeMap.put("title", str3);
            treeMap.put("tb_title_pic", com.acse.ottn.d.d().m);
            treeMap.put("tb_title_pic_by", com.acse.ottn.d.d().n);
            treeMap.put("new_version", l0.k);
            treeMap.put("coupon_type", t0.b().j(str));
            treeMap.put("genuine_packagename", str2);
            treeMap.put(bm.F, n4.b());
            treeMap.put("current_system_time", System.currentTimeMillis() + "");
            treeMap.put("is_snt", l0.k);
            treeMap.put("version", n4.r());
            treeMap.put("maven_version", com.acse.ottn.f0.f);
            treeMap.put("flow_permission", com.acse.ottn.b.c().a() ? "1" : "0");
            treeMap.put("mobile", n4.b());
            treeMap.put("mobile_version_release", l0.y);
            treeMap.put("lon", n3.a().e("longitude"));
            treeMap.put(com.umeng.analytics.pro.f.C, n3.a().e("latitude"));
            treeMap.put("loca_type", n3.a().e("location_state"));
            treeMap.put("is_open_adb", n4.d(HelpShopAppUtil.getContext()) ? "1" : "0");
            treeMap.put("accession_size", n3.a().c("accession_size") + "");
            treeMap.put("is_ist_xp", n3.a().a("xposed_state") ? "1" : "0");
            treeMap.put("is_debug", "0");
            treeMap.put("is_developermode_enabled", n4.e(HelpShopAppUtil.getContext()) ? "1" : "0");
            if (list != null) {
                h2.a(b, "getCouponInfo string =" + JSON.toJSONString(list));
            }
            new l1().c(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new f(str, i0Var), new g(i0Var));
            return;
        }
        h2.a(b, "isShowConpunInfor is " + l0.e);
    }

    public static void a(i0 i0Var) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("secret", "abwvAq57vugUhUcTvDAVXWWV1gaqoNQA");
        new l1().e(RequestBody.create(MediaType.parse("application/json,utf-8"), JSON.toJSONString(treeMap))).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new j(i0Var), new l(i0Var));
    }

    public static void a(String str, String str2, i0 i0Var) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("secret", "abwvAq57vugUhUcTvDAVXWWV1gaqoNQA");
        treeMap.put("password", str);
        treeMap.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, str2);
        new l1().k(RequestBody.create(MediaType.parse("application/json,utf-8"), JSON.toJSONString(treeMap))).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new m(i0Var), new n(i0Var));
    }

    public void a(String str, j0 j0Var) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put("limitType", "coupon");
        treeMap.put("is_snt", "0");
        treeMap.put("package_name", str);
        new com.acse.ottn.g0().i(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new q(j0Var), new r());
    }

    public static void a(String str, String str2) {
        TreeMap treeMap = new TreeMap();
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put(SocializeConstants.KEY_PIC, str);
        treeMap.put("pic_effect", str2);
        new com.acse.ottn.g0().p(t0.b().a(treeMap, "")).subscribeOn(Schedulers.newThread()).observeOn(com.acse.ottn.i.a()).subscribe(new u(), new w());
    }
}
