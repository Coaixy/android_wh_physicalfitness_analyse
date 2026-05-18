package com.yfanads.android;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.yfanads.android.b;
import com.yfanads.android.callback.BaseEnsureListener;
import com.yfanads.android.db.d;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.yfanads.android.libs.utils.DeviceUtils;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.model.EventData;
import com.yfanads.android.model.SdkConfModel;
import com.yfanads.android.model.YFAdsPhone;
import com.yfanads.android.qapp.QuickMgr;
import com.yfanads.android.upload.b;
import com.yfanads.android.upload.e;
import com.yfanads.android.upload.f;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import com.yfanads.android.utils.YFUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b {
    public static final String[] d = {"hap://", "hnquickapp://", "hiapp://", "oaps://mk/web", "http://hapjs.org/app", "https://hapjs.org/app", "hwfastapp://"};

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f12519a = new CopyOnWriteArrayList();
    public int b = 1;
    public String c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final b f12520a = new b();
    }

    /* renamed from: com.yfanads.android.b$b, reason: collision with other inner class name */
    public interface InterfaceC1184b {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Application application, String str, String str2, long j) {
        YFLog.traceDebug("sdk thread start");
        YFAdsPhone.getInstance().init(application, str);
        boolean z = com.yfanads.android.upload.b.e;
        com.yfanads.android.upload.b bVar = b.a.f12572a;
        bVar.getClass();
        bVar.a(YFAdsConst.ReportETypeValue.APP_OPEN.getValue(), str2);
        int value = YFAdsConst.ReportETypeValue.APP_OPEN_RT.getValue();
        if (InitUtils.isRTReport(value)) {
            EventData eventData = new EventData();
            eventData.eId = Util.getRandomUuid();
            eventData.rId = str2;
            eventData.eType = value;
            eventData.t = Util.getCurrentTime();
            try {
                bVar.b();
                bVar.f12571a.d(eventData);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        InitUtils.impSdkAdapter(application.getApplicationContext(), str2);
        YFLog.traceDebug("sdk thread success, start call back, time is " + (System.currentTimeMillis() - j));
        a.f12520a.b();
        YFLog.high("readFromAssets start");
        List<String> pInfoList = DeviceUtils.getPInfoList();
        if (pInfoList == null || pInfoList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            try {
                InputStream open = application.getAssets().open("packages/packages");
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else {
                                arrayList.add(readLine);
                            }
                        } finally {
                        }
                    }
                    bufferedReader.close();
                    if (open != null) {
                        open.close();
                    }
                } finally {
                }
            } catch (IOException e2) {
                YFLog.warn("readAppListFromAssets " + e2.getMessage());
            }
            DeviceUtils.setPInoList(arrayList);
            YFLog.high("readInfo end size = " + arrayList.size());
        } else {
            YFLog.high("readFromAssets end server size =" + pInfoList.size());
        }
        Context applicationContext = application.getApplicationContext();
        try {
            if (InitUtils.isQueryAllPackage()) {
                List<String> pInfoList2 = DeviceUtils.getPInfoList();
                if (pInfoList2 != null && !pInfoList2.isEmpty()) {
                    YFLog.high("searchAppList start size = " + pInfoList2.size());
                    StringBuilder sb = new StringBuilder();
                    int i = 0;
                    for (String str3 : pInfoList2) {
                        if (!TextUtils.isEmpty(str3)) {
                            try {
                                if (applicationContext.getPackageManager().getPackageInfo(str3, 0) != null) {
                                    i++;
                                    sb.append(str3);
                                    sb.append(",");
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                        }
                    }
                    String sb2 = sb.toString();
                    if (sb2.endsWith(",")) {
                        sb2 = sb2.substring(0, sb2.length() - 1);
                    }
                    String encrypt = TextUtils.isEmpty(sb2) ? "" : Util.encrypt(sb2, UrlConst.getPkgKey(), UrlConst.getPkgIV());
                    Util.setAppHash(sb2, encrypt);
                    DeviceUtils.setPInoList(null);
                    String[] strArr = {Util.APP_SOURCE_KEY, Util.APP_HASH_KEY};
                    String[] strArr2 = {sb2, encrypt};
                    SharedPreferences.Editor edit = YFAdsManager.getInstance().getContext().getSharedPreferences("adsConfig", 0).edit();
                    for (int i2 = 0; i2 < 2; i2++) {
                        if (i2 < 2) {
                            edit.putString(strArr[i2], strArr2[i2]);
                        }
                    }
                    edit.apply();
                    YFLog.debug("searchAppList size = " + i + " , save true");
                }
            } else {
                YFLog.high("searchAppList is not, return.");
            }
        } catch (Exception e3) {
            YFLog.warn("searchAppList " + e3.getMessage());
        }
        try {
            Context applicationContext2 = application.getApplicationContext();
            SdkConfModel confModel = InitUtils.getConfModel();
            String str4 = confModel != null ? confModel.getVer() + "" : "0";
            HashMap hashMap = new HashMap();
            hashMap.put("appID", YFAdsManager.getInstance().getYFAdsConfig().getAppId());
            hashMap.put("ver", str4);
            d dVar = d.a.f12530a;
            com.yfanads.android.a aVar = new com.yfanads.android.a(this, applicationContext2, confModel);
            dVar.getClass();
            boolean z2 = com.yfanads.android.upload.b.e;
            b.a.f12572a.a(YFAdsConst.ReportETypeValue.APP_CONFIG_START.getValue(), "");
            UrlHttpUtil.get(UrlConst.getGetAds("/app"), hashMap, new com.yfanads.android.db.a(dVar, aVar));
        } catch (Exception e4) {
            YFLog.warn("updateNextConfig error " + e4.getMessage());
        }
        f.e = InitUtils.isCrashUpd();
        f.f12576a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new f());
        boolean z3 = com.yfanads.android.upload.b.e;
        b.a.f12572a.getClass();
        if (!f.e) {
            YFLog.high("crash log not upload, return.");
        } else if (f.b) {
            YFLog.high("crash is uploading, return.");
        } else if (YFAdsManager.getInstance().getContext() == null) {
            YFLog.error("crash context is null, return.");
        } else {
            File cacheDir = YFAdsManager.getInstance().getContext().getCacheDir();
            File file = new File(cacheDir, "yfcrash_info");
            if (!file.exists()) {
                YFLog.high("crash log dir is not exists, return.");
            } else if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles == null || listFiles.length == 0) {
                    YFLog.high("crash has no, return.");
                } else {
                    String str5 = f.c + BundleUtil.UNDERLINE_TAG + YFAdsPhone.getInstance().getSDKVersion() + BundleUtil.UNDERLINE_TAG + f.d + BundleUtil.UNDERLINE_TAG + new SimpleDateFormat("MM-dd HH_mm_ss", Locale.getDefault()).format(new Date()) + "_crash.zip";
                    File file2 = new File(cacheDir, "yfcrash_zip");
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    Util.zipFolder(file.getAbsolutePath(), file2.getAbsolutePath() + "/" + str5);
                    String str6 = UrlConst.getUploadLog() + "?sign=" + Util.md5(str5 + ":" + UrlConst.getSignKey()) + "&device_type=0&file_type=1&package=" + f.c + "&need_save=1&appID=" + YFAdsManager.getInstance().getYFAdsConfig().getAppId() + "&devID=" + YFAdsPhone.getInstance().getDeviceId() + "&sdk_v=" + YFAdsPhone.getInstance().getSDKVersion() + "&app_v=" + YFAdsManager.getInstance().getYFAdsConfig().getAppVer();
                    f.b = true;
                    UrlHttpUtil.uploadFile(str6, new File(file2.getAbsolutePath() + "/" + str5), str5, "file", "application/zip", new e(file, file2));
                }
            } else {
                YFLog.high("crash log is not dir, return.");
            }
        }
        YFLog.traceDebug("sdk thread other work.");
    }

    public final void b(final Application application, final String str, final String str2, final long j) {
        Util.EXECUTOR.submit(new Runnable() { // from class: xf1
            @Override // java.lang.Runnable
            public final void run() {
                com.yfanads.android.b.this.a(application, str2, str, j);
            }
        });
    }

    public final void b() {
        synchronized (this) {
            this.b = 3;
        }
        if (this.f12519a.isEmpty()) {
            YFLog.debug("onSuccess initListeners is empty, return.");
            return;
        }
        Iterator it = this.f12519a.iterator();
        while (it.hasNext()) {
            final InterfaceC1184b interfaceC1184b = (InterfaceC1184b) it.next();
            Objects.requireNonNull(interfaceC1184b);
            YFUtil.switchMainThread("onSuccess", new BaseEnsureListener() { // from class: sh1
                @Override // com.yfanads.android.callback.BaseEnsureListener
                public final void ensure() {
                    b.InterfaceC1184b.this.a();
                }
            });
        }
        this.f12519a.clear();
    }

    public static void a(final Context context, SdkConfModel sdkConfModel) {
        if (sdkConfModel != null) {
            try {
                if (sdkConfModel.isQabOpen()) {
                    final String[] qal = sdkConfModel.getQal();
                    if (YFListUtils.isArrayEmpty(qal)) {
                        qal = d;
                    }
                    YFUtil.MAIN_HANDLER.post(new Runnable() { // from class: vg1
                        @Override // java.lang.Runnable
                        public final void run() {
                            QuickMgr.install(context, "YFAds-Hap", qal);
                        }
                    });
                }
            } catch (Exception e) {
                YFLog.warn("initQab error " + e.getMessage());
            }
        }
    }

    public final synchronized boolean a() {
        return this.b == 2;
    }
}
