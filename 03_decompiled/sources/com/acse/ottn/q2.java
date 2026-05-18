package com.acse.ottn;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.acse.ottn.activity.AcseHelpManager;
import com.acse.ottn.io.reactivex.functions.Consumer;
import com.acse.ottn.io.reactivex.schedulers.Schedulers;
import com.acse.ottn.util.HelpShopAppUtil;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.igexin.assist.util.AssistUtils;
import com.kwad.sdk.liteapi.encrypt.LiteEncryptUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.ObjectStreamException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class q2 {

    /* renamed from: a, reason: collision with root package name */
    public static q2 f2110a;
    public static Activity b;

    public class a implements Consumer<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2111a;
        public final /* synthetic */ c b;

        public a(String str, c cVar) {
            this.f2111a = str;
            this.b = cVar;
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) throws Exception {
            h2.a("MobclickAgentUtil", "统计发送成功 ==" + this.f2111a);
            if ("heart_beat".equals(this.f2111a)) {
                JSONObject jSONObject = new JSONObject(str);
                l0.e = true;
                n3.a().b("appHeartbeat", s0.d().a());
                n3.a().b(LiteEncryptUtils.KEY_AES, jSONObject.getString(LiteEncryptUtils.KEY_AES));
                n3.a().b("show_ad_activity", str);
                h2.a("MobclickAgentUtilsamon", "s= ==" + str);
                n3.a().b("ocr_screen_scroll", jSONObject.getString("ocr_screen_scroll"));
                n3.a().b("statistic_view", jSONObject.getString("statistic_view"));
                n3.a().b("applet_data", jSONObject.getString("local_toast_info"));
                n3.a().a("local_toast_status", jSONObject.getInt("local_toast_status"));
                n3.a().b("view_gather", jSONObject.getString("view_gather"));
                n3.a().b("popup_state", jSONObject.getString("popup_state"));
                q2.this.c();
                d.d().o = false;
                try {
                    if (!"xiaomi".equals(n4.b()) && !AcseHelpManager.mIsDebug) {
                        r1.c().g();
                    }
                } catch (Exception unused) {
                }
                n3.a().b("notification_control", jSONObject.getString("notification_control"));
                if (jSONObject.getString("app_list").equals("1")) {
                    n3.a().a("click_state", Boolean.TRUE);
                    try {
                        if (!AssistUtils.BRAND_HON.equals(n4.b())) {
                            o.c().b();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                c cVar = this.b;
                if (cVar != null) {
                    cVar.a();
                }
                h2.a("MobclickAgentUtil", "appStatistics s= " + str);
            }
        }
    }

    public class b implements Consumer<Throwable> {
        public b() {
        }

        @Override // com.acse.ottn.io.reactivex.functions.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            h2.a("MobclickAgentUtil", "统计发送失败 throwable =" + th.getMessage());
        }
    }

    public interface c {
        void a();
    }

    public static q2 b() {
        if (f2110a == null) {
            synchronized (q2.class) {
                try {
                    if (f2110a == null) {
                        f2110a = new q2();
                    }
                } finally {
                }
            }
        }
        return f2110a;
    }

    public static boolean d() {
        if (g3.a().d()) {
            return com.acse.ottn.b.c().e() && com.acse.ottn.b.c().a() && b5.a().b(l0.w);
        }
        return true;
    }

    public void a(Activity activity) {
        b = activity;
    }

    public void c() {
        int i;
        String string;
        int i2 = 0;
        n3.a().a("accession_size", 0);
        try {
            i = Settings.Secure.getInt(HelpShopAppUtil.getContext().getContentResolver(), "accessibility_enabled");
        } catch (Exception e) {
            h2.b("AccessibilityIntroduce", "Error finding setting, default accessibility to not found: " + e.getMessage());
            i = 0;
        }
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        if (i != 1 || (string = Settings.Secure.getString(HelpShopAppUtil.getContext().getContentResolver(), "enabled_accessibility_services")) == null) {
            return;
        }
        simpleStringSplitter.setString(string);
        while (simpleStringSplitter.hasNext()) {
            if (simpleStringSplitter.next().contains(".service.ShopHelperService")) {
                i2++;
                n3.a().a("accession_size", i2);
            }
        }
    }

    public final Object e() throws ObjectStreamException {
        return f2110a;
    }

    public void a(String str) {
        if (n3.a() == null || TextUtils.isEmpty(HelpShopAppUtil.getHmKey())) {
            return;
        }
        HelpShopAppUtil.getInstance();
        if (TextUtils.isEmpty(HelpShopAppUtil.sessionExID())) {
            return;
        }
        a(str, null, null);
    }

    public static Map<String, String> a(String str, String str2) {
        if (n3.a() == null) {
            return null;
        }
        TreeMap treeMap = new TreeMap();
        HelpShopAppUtil.getInstance();
        treeMap.put("sessionid", HelpShopAppUtil.sessionExID());
        treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_AK, HelpShopAppUtil.getHmKey());
        treeMap.put("open_all_permission", d() ? "1" : "0");
        treeMap.put("flow_permission", com.acse.ottn.b.c().a() ? "1" : "0");
        treeMap.put("accessiblity_permission", com.acse.ottn.b.c().e() ? "1" : "0");
        treeMap.put("battery_permission", b5.a().b(l0.w) ? "1" : "0");
        treeMap.put("statistics_type", str);
        treeMap.put("mobile_id", n4.o());
        if ("heart_beat".equals(str)) {
            treeMap.put("is_snt", "3");
        } else {
            treeMap.put("is_snt", "0");
        }
        if (!TextUtils.isEmpty(str2)) {
            treeMap.put("accessiblity_list", str2);
        }
        treeMap.put("maven_version", f0.f);
        treeMap.put("mobile", n4.b());
        treeMap.put("mobile_version_release", l0.y);
        treeMap.put("app_versione", l0.x);
        treeMap.put("app_system_model", n4.d());
        treeMap.put(CrashHianalyticsData.TIME, System.currentTimeMillis() + "");
        treeMap.put("system_model", n4.p());
        treeMap.put("new_version", l0.k);
        return treeMap;
    }

    public void b(String str, String str2) {
        if (n3.a() == null || TextUtils.isEmpty(HelpShopAppUtil.getHmKey())) {
            return;
        }
        HelpShopAppUtil.getInstance();
        if (TextUtils.isEmpty(HelpShopAppUtil.sessionExID())) {
            return;
        }
        a(str, str2, null);
    }

    public void b(String str, String str2, c cVar) {
        if (n3.a() == null || TextUtils.isEmpty(HelpShopAppUtil.getHmKey())) {
            return;
        }
        HelpShopAppUtil.getInstance();
        if (TextUtils.isEmpty(HelpShopAppUtil.sessionExID())) {
            return;
        }
        a(str, str2, cVar);
    }

    public final void a(String str, String str2, c cVar) {
        h2.a("MobclickAgentUtil", "埋点");
        if (n3.a() == null) {
            return;
        }
        new g0().a(t0.b().a(a(str, str2), str)).subscribeOn(Schedulers.newThread()).observeOn(i.a()).subscribe(new a(str, cVar), new b());
    }

    public void a() {
        List<AccessibilityServiceInfo> installedAccessibilityServiceList = ((AccessibilityManager) HelpShopAppUtil.getContext().getSystemService("accessibility")).getInstalledAccessibilityServiceList();
        ArrayList arrayList = new ArrayList();
        for (AccessibilityServiceInfo accessibilityServiceInfo : installedAccessibilityServiceList) {
            String str = accessibilityServiceInfo.getResolveInfo().serviceInfo.name;
            String str2 = accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName;
            arrayList.add("应用名称：" + accessibilityServiceInfo.getResolveInfo().loadLabel(HelpShopAppUtil.getContext().getPackageManager()).toString() + "--->app包名：" + str2 + "---->service路径：" + str);
        }
        b().b("accessiblity_list", JSON.toJSONString(arrayList));
    }
}
