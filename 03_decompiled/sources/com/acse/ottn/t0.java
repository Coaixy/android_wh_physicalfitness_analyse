package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.acse.ottn.activity.AcseHelpManager;
import com.acse.ottn.model.AdPackageModel;
import com.acse.ottn.model.PageSettingTypeModel;
import com.acse.ottn.model.ShowWindowModel;
import com.acse.ottn.model.WxClickDataModel;
import com.acse.ottn.util.HelpShopAppUtil;
import com.alibaba.fastjson.JSON;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectStreamException;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public static t0 f2235a = null;
    public static String b = "t0";

    public class a implements AccessibilityService$TakeScreenshotCallback {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2236a;

        public a(String str) {
            this.f2236a = str;
        }

        public void onFailure(int i) {
            h2.c("samon ScreenShotResult", "onFailure code is " + i);
        }

        @RequiresApi(api = 30)
        public void onSuccess(@NonNull AccessibilityService.ScreenshotResult screenshotResult) {
            HardwareBuffer hardwareBuffer;
            ColorSpace colorSpace;
            Bitmap wrapHardwareBuffer;
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            colorSpace = screenshotResult.getColorSpace();
            wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
            t0.a(wrapHardwareBuffer, this.f2236a);
            t0.b(wrapHardwareBuffer);
        }
    }

    public interface b {
        void a(String str, int i, String str2, String str3);
    }

    public static t0 b() {
        if (f2235a == null) {
            synchronized (t0.class) {
                try {
                    if (f2235a == null) {
                        f2235a = new t0();
                    }
                } finally {
                }
            }
        }
        return f2235a;
    }

    public AdPackageModel c() {
        if (n3.a() == null) {
            h2.a(b, "parserHeardBeatData samon parserHeardBeatData is null");
            return new AdPackageModel();
        }
        String e = n3.a().e("show_ad_activity");
        if (TextUtils.isEmpty(e)) {
            h2.a(b, "show_ad_activity = null");
            return new AdPackageModel();
        }
        h2.a(b, "show_ad_activity = " + e);
        AdPackageModel adPackageModel = (AdPackageModel) JSON.parseObject(e, AdPackageModel.class);
        if (adPackageModel == null) {
            return new AdPackageModel();
        }
        h2.a(b, "adPackageModel = " + adPackageModel.toString());
        return adPackageModel;
    }

    public final Object d() throws ObjectStreamException {
        return f2235a;
    }

    public WxClickDataModel e(String str) {
        try {
            if (n3.a() == null) {
                h2.a(b, "getShowWxAppletData adPackageModel is null ");
                return null;
            }
            String e = n3.a().e("applet_data");
            h2.a(b, "getShowWxAppletData applet_data =" + e);
            return c(a2.b(e).get(str));
        } catch (Exception e2) {
            h2.a(b, "getShowWxAppletData Exception e =" + e2.getMessage());
            return null;
        }
    }

    public void f(String str) {
        h2.a("samon-->", str.length() + "b");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: Exception -> 0x0025, all -> 0x0060, TRY_LEAVE, TryCatch #1 {Exception -> 0x0025, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x001c, B:10:0x0028, B:14:0x0037), top: B:2:0x0004, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String g(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "com.taobao.tao.welcome.Welcome"
            java.lang.String r1 = "tag_homepage_info"
            com.acse.ottn.n3 r2 = com.acse.ottn.n3.a()     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            if (r2 == 0) goto L60
            com.acse.ottn.n3 r2 = com.acse.ottn.n3.a()     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            java.lang.String r2 = r2.e(r1)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            java.util.Map r2 = com.acse.ottn.a2.b(r2)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            boolean r3 = r5.equals(r0)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            if (r3 != 0) goto L27
            java.lang.String r3 = "com.taobao.tao.TBMainActivity"
            boolean r3 = r5.equals(r3)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            if (r3 == 0) goto L28
            goto L27
        L25:
            r5 = move-exception
            goto L46
        L27:
            r5 = r0
        L28:
            java.lang.Object r0 = r2.get(r5)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            if (r3 == 0) goto L37
            java.lang.String r5 = ""
            return r5
        L37:
            r2.remove(r5)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            com.acse.ottn.n3 r5 = com.acse.ottn.n3.a()     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            java.lang.String r2 = com.alibaba.fastjson.JSON.toJSONString(r2)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            r5.b(r1, r2)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L60
            return r0
        L46:
            java.lang.String r0 = com.acse.ottn.t0.b     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r1.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = "getShowAdActivityPackageName Exception e ="
            r1.append(r2)     // Catch: java.lang.Throwable -> L60
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L60
            r1.append(r5)     // Catch: java.lang.Throwable -> L60
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L60
            com.acse.ottn.h2.a(r0, r5)     // Catch: java.lang.Throwable -> L60
        L60:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.acse.ottn.t0.g(java.lang.String):java.lang.String");
    }

    public boolean h(String str) {
        AdPackageModel c;
        try {
            if (n3.a() != null && (c = b().c()) != null) {
                for (int i = 0; i < c.getKeywords_names().size(); i++) {
                    if (str.toLowerCase().contains(c.getKeywords_names().get(i))) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            h2.a(b, "isAccordType Exception e =" + e.getMessage());
        }
        return false;
    }

    public boolean i(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public String j(String str) {
        String str2;
        String str3 = str + "pic_type";
        h2.a(b + "--samon", "isShowBigPicture ");
        if (str3.equals(o.c().l)) {
            str3 = o.c().J;
        }
        h2.a(b + "--samon", "pageName= " + str3);
        if (n3.a() != null) {
            h2.a(b + "--samon", "QuickPreference.getInstance() is not null= ");
            str2 = n3.a().e(str3);
        } else {
            str2 = "";
        }
        h2.a(b + "--samon", "pageName= " + str2);
        ShowWindowModel showWindowModel = (TextUtils.isEmpty(str2) || str2 == null) ? new ShowWindowModel() : (ShowWindowModel) JSON.parseObject(str2, ShowWindowModel.class);
        showWindowModel.setAppName(str3);
        String a2 = s0.d().a();
        h2.a(b + "--samon", "date= " + a2);
        h2.a(b + "--samon", "label.getShowBigWindowData()= " + showWindowModel.getShowBigWindowData());
        return !showWindowModel.getShowBigWindowData().equals(a2) ? "1" : "0";
    }

    public void k(String str) {
        try {
            n3.a().b("business_date", str);
        } catch (Exception unused) {
        }
    }

    public String l(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Map<String, String> b2 = a2.b(n3.a().e("business_date"));
        if (b2 != null) {
            str2 = b2.get(str);
            if (!TextUtils.isEmpty(str2)) {
                b2.remove(str);
                n3.a().b("business_date", JSON.toJSONString(b2));
            }
        }
        return str2;
    }

    public boolean a(List<String> list, int i) {
        if (list == null || list.size() == 0) {
            h2.a(b, "judgeData lists = null");
            return false;
        }
        if (!d(list)) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2) != null && (list.get(i2).trim().contains("￥") || list.get(i2).trim().contains("¥"))) {
                return list.size() >= i;
            }
        }
        return false;
    }

    public boolean d(List<String> list) {
        if (list == null || list.size() == 0) {
            h2.a(b, "getPrice lists = null");
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != null && list.get(i).replace("0", "").length() > 17) {
                return true;
            }
        }
        return false;
    }

    public boolean b(List<String> list) {
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) != null && (list.get(i).contains("￥") || list.get(i).contains("¥"))) {
                    return true;
                }
            }
            return false;
        }
        h2.a(b, "getPrice lists = null");
        return false;
    }

    public PageSettingTypeModel d(String str) {
        try {
            if (n3.a() != null) {
                AdPackageModel c = b().c();
                if (c != null) {
                    h2.a(b, "getShowAdActivityPackageName adPackageModel is not null ");
                    n3.a().b("read_timeout", c.getRead_timeout());
                    n3.a().a("delay_read_time", c.getDelay_readpage_time());
                    if (TextUtils.isEmpty(c.getNew_package_setting())) {
                        h2.a(b, "getShowAdActivityPackageName getNew_package_setting is not null ");
                        return null;
                    }
                    h2.a(b, "getShowAdActivityPackageName =" + a2.b(c.getNew_package_setting()));
                    return b(a2.b(c.getNew_package_setting()).get(str));
                }
                h2.a(b, "getShowAdActivityPackageName adPackageModel is null ");
            }
        } catch (Exception e) {
            h2.a(b, "getShowAdActivityPackageName Exception e =" + e.getMessage());
        }
        return null;
    }

    public RequestBody a(Map map, String str) {
        String jSONString = JSON.toJSONString(map);
        h2.a(b, "内容  getTitle=" + jSONString);
        h2.a(q3.e, "samon importantData =" + jSONString);
        TreeMap treeMap = new TreeMap();
        if ("heart_beat".equals(str)) {
            treeMap.put("heart_beat", "1");
            String replaceAll = g.a().b(jSONString, true).replaceAll("\\n", "");
            treeMap.put("sdk_version", l0.l);
            treeMap.put("content", replaceAll);
            String jSONString2 = JSON.toJSONString(treeMap);
            h2.a(q3.e, "samon all request data = " + jSONString2);
            return RequestBody.create(MediaType.parse("application/json,utf-8"), jSONString2);
        }
        String replaceAll2 = g.a().b(jSONString, false).replaceAll("\\n", "");
        if (TextUtils.isEmpty(l0.a(false))) {
            return RequestBody.create(MediaType.parse("application/json,utf-8"), jSONString);
        }
        treeMap.put("sdk_version", l0.l);
        treeMap.put("content", replaceAll2);
        String jSONString3 = JSON.toJSONString(treeMap);
        h2.a(q3.e, "samon all request data = " + jSONString3);
        return RequestBody.create(MediaType.parse("application/json,utf-8"), jSONString3);
    }

    public int b(int i) {
        if (AcseHelpManager.mIsDebug) {
            h2.a(b, "setReadTime is debug");
            return i;
        }
        h2.a(b, "setReadTime is release");
        return i;
    }

    public boolean c(String str, int i) {
        return str.split("，").length < i;
    }

    public String c(List<String> list) {
        if (list != null && list.size() != 0) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) != null) {
                    stringBuffer.append(list.get(i));
                    stringBuffer.append(",");
                }
            }
            return stringBuffer.toString();
        }
        h2.a(b, " getTbTitle lists = null");
        return "";
    }

    public PageSettingTypeModel b(String str) {
        h2.a(b, "getCurrentPageSettingData json =" + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (PageSettingTypeModel) JSON.parseObject(str, PageSettingTypeModel.class);
    }

    public boolean b(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.contains("月销") || str.contains("已售") || str.matches("[1-9]\\d*\\.?\\d*") || str.contains("￥") || str.contains("¥")) {
            return true;
        }
        if (str.length() > i || a(str)) {
            return c(str, 2);
        }
        return false;
    }

    public WxClickDataModel c(String str) {
        h2.a(b, "getCurrentWxAppletData json =" + str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (WxClickDataModel) JSON.parseObject(str, WxClickDataModel.class);
    }

    public static void b(Bitmap bitmap) {
        if (AcseHelpManager.mIsDebug) {
            a(bitmap, new File(a() + "/" + new Random().nextInt(10000) + "shotdd.png"));
        }
    }

    public RequestBody a(Map map) {
        String replaceAll = f.b().a(JSON.toJSONString(map)).replaceAll("\\n", "");
        TreeMap treeMap = new TreeMap();
        treeMap.put("data", replaceAll);
        String jSONString = JSON.toJSONString(treeMap);
        h2.a(q3.e, "samon all request data = " + jSONString);
        return RequestBody.create(MediaType.parse("application/json,utf-8"), jSONString);
    }

    public int a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        int length = str.length();
        return length < 2048 ? length + i : length;
    }

    public boolean a(int i) {
        if (i <= 8192) {
            return true;
        }
        n3.a().b("scroll_state", l0.p);
        return false;
    }

    public final boolean a(String str) {
        return str.matches(".*\\d+.*");
    }

    public boolean a(List<String> list) {
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) != null && (list.get(i).contains("https") || !list.get(i).contains("匿名") || list.get(i).length() > 17)) {
                    return true;
                }
            }
            return false;
        }
        h2.a(b, "getGoodsTitle lists = null");
        return false;
    }

    public void a(List<String> list, List<String> list2, b bVar) {
        if (list2.size() == 0 || list.size() == 0) {
            return;
        }
        for (int i = 0; i < list2.size(); i++) {
            String[] split = list2.get(i).split("\\|");
            if (split.length < 0) {
                return;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (!TextUtils.isEmpty(split[0]) && list.get(i2).contains(split[0])) {
                    if (split[1].equals("0")) {
                        bVar.a(split[1], Integer.parseInt(split[2]), "", "");
                        return;
                    }
                    if (split[1].equals("1")) {
                        bVar.a(split[1], Integer.parseInt(split[2]), list.get(i2), "");
                        return;
                    }
                    if (split[1].equals("2")) {
                        bVar.a(split[1], Integer.parseInt(split[2]), "", "");
                        return;
                    }
                    if (split[1].equals("3")) {
                        bVar.a(split[1], Integer.parseInt(split[2]), split[3], split[4]);
                        return;
                    } else if (split[1].equals("4")) {
                        bVar.a(split[1], Integer.parseInt(split[2]), split[3], split[4]);
                        return;
                    } else if (split[1].equals("5")) {
                        bVar.a(split[1], 0, "", "");
                        return;
                    }
                }
            }
        }
    }

    public boolean a(List<String> list, String str, String str2) {
        boolean z = false;
        boolean z2 = false;
        for (String str3 : list) {
            if (!TextUtils.isEmpty(str3) && str.equals(str3)) {
                z = true;
            }
            if (!TextUtils.isEmpty(str3) && str2.equals(str3)) {
                z2 = true;
            }
        }
        return z && z2;
    }

    public void a(String str, WxClickDataModel wxClickDataModel) {
        try {
            if (n3.a() != null) {
                String e = n3.a().e("applet_data");
                h2.a(b, "changeHeartAppletData applet_data =" + e);
                if (TextUtils.isEmpty(e)) {
                    return;
                }
                Map<String, String> b2 = a2.b(e);
                if (wxClickDataModel.getToast_times() == 0) {
                    b2.remove(str);
                } else {
                    b2.put(str, JSON.toJSONString(wxClickDataModel));
                }
                n3.a().b("applet_data", JSON.toJSONString(b2));
            }
            h2.a(b, "changeHeartAppletData adPackageModel is null ");
        } catch (Exception e2) {
            h2.a(b, "changeHeartAppletData Exception e =" + e2.getMessage());
        }
    }

    public static void a(AccessibilityService accessibilityService, String str) {
        Executor mainExecutor;
        if (Build.VERSION.SDK_INT < 30 || accessibilityService == null) {
            return;
        }
        mainExecutor = HelpShopAppUtil.getContext().getMainExecutor();
        accessibilityService.takeScreenshot(0, mainExecutor, new a(str));
    }

    public static void a(Bitmap bitmap, String str) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 20, byteArrayOutputStream);
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            r1.c();
            r1.a(encodeToString, str);
        } catch (Throwable unused) {
        }
    }

    public static File a() {
        File externalFilesDir = HelpShopAppUtil.getContext().getExternalFilesDir("crash");
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir;
    }

    public static void a(Bitmap bitmap, File file) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 20, byteArrayOutputStream);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
