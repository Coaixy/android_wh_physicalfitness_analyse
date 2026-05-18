package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.components.offline.api.IOfflineCompo;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.f;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TbsDownloader {
    public static final boolean DEBUG_DISABLE_DOWNLOAD = false;
    public static boolean DOWNLOAD_OVERSEA_TBS = false;
    public static final String LOGTAG = "TbsDownload";
    public static final String TBS_METADATA = "com.tencent.mm.BuildInfo.CLIENT_VERSION";

    /* renamed from: a, reason: collision with root package name */
    static boolean f10134a = false;
    private static String b = null;
    private static Context c = null;
    private static Handler d = null;
    private static String e = null;
    private static Object f = new byte[0];
    private static m g = null;
    private static HandlerThread h = null;
    private static boolean i = false;
    private static String j = "";
    private static boolean k = false;
    private static boolean l = false;
    private static int m = 0;
    private static boolean n = false;
    private static int o = 0;
    private static long p = 0;
    private static int q = 0;
    private static JSONObject r = null;
    private static JSONObject s = null;
    private static boolean t = false;
    private static int u = 0;
    private static int v = 0;
    private static JSONObject w = null;
    private static long x = -1;

    public interface TbsDownloaderCallback {
        void onNeedDownloadFinish(boolean z, int i);
    }

    private static void c(int i2) {
        int i3;
        String str;
        int i4;
        int i5;
        try {
            TbsLog.i(LOGTAG, "sendRequestForOtherStableCore cpuType is " + i2 + " mJsonDataQuery is " + r + " mJsonDataDownloadUpdate is " + s);
            if (!com.tencent.smtt.utils.r.b(c)) {
                TbsLog.i(LOGTAG, "sendRequestForOtherStableCore isStableCoreForHostEnable is false and return ");
                return;
            }
            if (i2 < 32) {
                return;
            }
            if (r == null) {
                r = s;
            }
            if (r == null) {
                return;
            }
            if (System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_STABLE_CORE_OTHER_CPU, 0L) < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
                TbsLog.i(LOGTAG, "sendRequestForOtherStableCore less than and return ");
                return;
            }
            if (i2 == 64) {
                r.put("REQUEST_64", 1);
                i3 = 1;
            } else {
                if (i2 == 32) {
                    r.remove("REQUEST_64");
                }
                i3 = -1;
            }
            r.put("DOWNLOADDECOUPLECORE", 1);
            if (i2 == 64) {
                if (n.a(c).c("stable_64_tpatch_fail") == 1) {
                    str = "sendRequestForOtherStableCore stable_64_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                    TbsLog.i(LOGTAG, str);
                    i4 = 0;
                }
                i4 = 1;
            } else {
                if (n.a(c).c("stable_32_tpatch_fail") == 1) {
                    str = "sendRequestForOtherStableCore stable_32_last_tpatch_fail and set REQUEST_TPATCH  0 ";
                    TbsLog.i(LOGTAG, str);
                    i4 = 0;
                }
                i4 = 1;
            }
            r.put("REQUEST_TPATCH", i4);
            int tbsStableCoreVersion = TbsShareManager.getTbsStableCoreVersion(c, i2);
            r.put("TBSDV", p.a().j(c) % 10000);
            r.put("TBSBACKUPV", tbsStableCoreVersion);
            if (i4 == 0) {
                r.put("TBSDV", 0);
                r.put("TBSBACKUPV", 0);
            }
            if (tbsStableCoreVersion > 0) {
                r.put("FUNCTION", 1);
                i5 = 1;
            } else {
                r.put("FUNCTION", 0);
                i5 = 0;
            }
            r.put("TBSV", 0);
            String g2 = com.tencent.smtt.utils.n.a(c).g();
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] postUrl=" + g2);
            TbsLog.i(LOGTAG, "[TbsDownloader.sendRequestForOtherStableCore] mJsonDataQuery=" + r.toString());
            w = r;
            com.tencent.smtt.utils.r.b(c, "request_download_update_other", (((("requesttpatch=is=" + i4) + BundleUtil.UNDERLINE_TAG + "tbsdv=is=" + tbsStableCoreVersion) + BundleUtil.UNDERLINE_TAG + "tbsbackupv=is=" + tbsStableCoreVersion) + BundleUtil.UNDERLINE_TAG + "request64=is=" + i3) + BundleUtil.UNDERLINE_TAG + "functionUpload=is=" + i5);
            String a2 = com.tencent.smtt.utils.f.a(g2, r.toString().getBytes(com.igexin.push.g.s.b), new f.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.4
                @Override // com.tencent.smtt.utils.f.a
                public void a(int i6) {
                }
            }, false);
            StringBuilder sb = new StringBuilder();
            sb.append("[TbsDownloader.sendRequestForOtherStableCore] response=");
            sb.append(a2);
            TbsLog.i(LOGTAG, sb.toString());
            JSONObject jSONObject = new JSONObject(a2);
            TbsDownloadConfig.getInstance(c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_STABLE_CORE_OTHER_CPU, Long.valueOf(System.currentTimeMillis()));
            TbsDownloadConfig.getInstance(c).commit();
            String string = jSONObject.getString("DOWNLOADURL");
            long j2 = jSONObject.getLong("TBSAPKFILESIZE");
            String string2 = jSONObject.getString("PKGMD5");
            int i6 = jSONObject.getInt("TBSAPKSERVERVERSION");
            int i7 = jSONObject.getInt("RESPONSECODE");
            t = false;
            if (com.tencent.smtt.utils.r.b(c)) {
                int tbsStableCoreVersion2 = TbsShareManager.getTbsStableCoreVersion(c, i2);
                com.tencent.smtt.utils.r.b(c, "response_download_update_other", ((((("newcore=is=" + i6) + BundleUtil.UNDERLINE_TAG + "oldcore=is=" + tbsStableCoreVersion2) + BundleUtil.UNDERLINE_TAG + "RESPONSECODE=is=" + i7) + BundleUtil.UNDERLINE_TAG + "DOWNLOADURLEmpty=is=" + TextUtils.isEmpty(string)) + BundleUtil.UNDERLINE_TAG + "TBSAPKSERVERVERSION=is=" + i6) + BundleUtil.UNDERLINE_TAG + "TBSAPKFILESIZE=is=" + j2);
                if (tbsStableCoreVersion2 < i6) {
                    if (a(i6, tbsStableCoreVersion2, i2)) {
                        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
                        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, Integer.valueOf(i2));
                        tbsDownloadConfig.commit();
                        TbsLog.i(LOGTAG, "sendRequestForOtherStableCore stable core " + i6 + " copy from old backup and return ");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("oldcore=is=");
                        sb2.append(tbsStableCoreVersion2);
                        com.tencent.smtt.utils.r.b(c, "copy_other_cpu_core_ok", sb2.toString() + BundleUtil.UNDERLINE_TAG + "newcore=is=" + i6);
                        return;
                    }
                    TbsDownloadConfig tbsDownloadConfig2 = TbsDownloadConfig.getInstance(c);
                    tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, string);
                    tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, Long.valueOf(j2));
                    tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, Integer.valueOf(i2));
                    Map<String, Object> map = tbsDownloadConfig2.mSyncMap;
                    if (string2 == null) {
                        string2 = "";
                    }
                    map.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, string2);
                    tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 1);
                    tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, Integer.valueOf(i6));
                    tbsDownloadConfig2.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, Integer.valueOf(i7));
                    tbsDownloadConfig2.commit();
                    TbsLog.i(LOGTAG, "sendRequestForOtherStableCore downloadUrl is " + string, true);
                    if (!TextUtils.isEmpty(string)) {
                        g.b(false, true);
                    }
                } else if (TextUtils.isEmpty(string) && i6 == 0 && j2 > 0) {
                    t = true;
                }
            }
            d(i2);
            if (t) {
                int tbsStableCoreVersion3 = TbsShareManager.getTbsStableCoreVersion(c, i2);
                v = 0;
                boolean a3 = a(u, tbsStableCoreVersion3, i2);
                TbsLog.i(LOGTAG, "other cpu stable core is flowed and copyFromOldBackupDone is " + a3 + " tbsDownloadVersion is " + i6 + " oldBackupCoreVersion is " + v + " localStableCore is " + tbsStableCoreVersion3 + " cpuType is " + i2);
                com.tencent.smtt.utils.r.b(c, "copy_other_cpu_core_ok_flowed", (((("newcore=is=" + u) + BundleUtil.UNDERLINE_TAG + "backupcore=is=" + v) + BundleUtil.UNDERLINE_TAG + "localstablecore=is=" + tbsStableCoreVersion3) + BundleUtil.UNDERLINE_TAG + "cputype=is=" + i2) + BundleUtil.UNDERLINE_TAG + "result=is=" + a3);
            }
        } catch (Throwable unused) {
        }
    }

    private static synchronized void d() {
        synchronized (TbsDownloader.class) {
            try {
                if (h == null) {
                    h = o.a();
                    try {
                        g = new m(c);
                        d = new Handler(h.getLooper()) { // from class: com.tencent.smtt.sdk.TbsDownloader.2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // android.os.Handler
                            public void handleMessage(Message message) {
                                FileLock fileLock;
                                int i2 = message.what;
                                if (i2 != 108) {
                                    if (i2 == 109) {
                                        if (TbsDownloader.g != null) {
                                            TbsDownloader.g.f();
                                            return;
                                        }
                                        return;
                                    }
                                    switch (i2) {
                                        case 100:
                                            Object[] objArr = message.arg1 == 1;
                                            boolean b2 = TbsDownloader.b(true, false, false, message.arg2 == 1);
                                            Object obj = message.obj;
                                            if (obj != null && (obj instanceof TbsDownloaderCallback)) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish needStartDownload=" + b2);
                                                String str = (TbsDownloader.c == null || TbsDownloader.c.getApplicationContext() == null || TbsDownloader.c.getApplicationContext().getApplicationInfo() == null) ? "" : TbsDownloader.c.getApplicationContext().getApplicationInfo().packageName;
                                                if (b2 && objArr == false) {
                                                    if ("com.tencent.mm".equals(str) || "com.tencent.mobileqq".equals(str)) {
                                                        TbsLog.i(TbsDownloader.LOGTAG, "needDownload-onNeedDownloadFinish in mm or QQ callback needStartDownload = " + b2);
                                                    }
                                                }
                                                ((TbsDownloaderCallback) message.obj).onNeedDownloadFinish(b2, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                            }
                                            if (TbsShareManager.isThirdPartyApp(TbsDownloader.c) && b2) {
                                                TbsDownloader.startDownload(TbsDownloader.c);
                                                break;
                                            }
                                            break;
                                        case 102:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_REPORT_DOWNLOAD_STAT");
                                            int a2 = TbsShareManager.isThirdPartyApp(TbsDownloader.c) ? TbsShareManager.a(TbsDownloader.c, false) : p.a().n(TbsDownloader.c);
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] localTbsVersion=" + a2);
                                            TbsDownloader.g.a(a2);
                                            TbsLogReport.getInstance(TbsDownloader.c).dailyReport();
                                            break;
                                        case 103:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_CONTINUEINSTALL_TBSCORE");
                                            if (message.arg1 != 0) {
                                                p.a().a((Context) message.obj, false);
                                                break;
                                            } else {
                                                p.a().a((Context) message.obj, true);
                                                break;
                                            }
                                        case 104:
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsDownloader.handleMessage] MSG_UPLOAD_TBSLOG");
                                            TbsLogReport.getInstance(TbsDownloader.c).reportTbsLog();
                                            break;
                                    }
                                }
                                if (Apn.getApnType(TbsDownloader.c) != 3 && !QbSdk.getDownloadWithoutWifi()) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "not wifi,no need send request");
                                    QbSdk.n.onDownloadFinish(111);
                                    return;
                                }
                                FileOutputStream fileOutputStream = null;
                                FileLock fileLock2 = null;
                                if (TbsShareManager.isThirdPartyApp(TbsDownloader.c)) {
                                    fileLock = null;
                                } else {
                                    FileOutputStream b3 = FileUtil.b(TbsDownloader.c, false, "tbs_download_lock_file" + TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + ".txt");
                                    if (b3 != null) {
                                        fileLock2 = FileUtil.a(TbsDownloader.c, b3);
                                        if (fileLock2 == null) {
                                            QbSdk.n.onDownloadFinish(177);
                                            TbsLog.i(TbsDownloader.LOGTAG, "file lock locked,wx or qq is downloading");
                                            TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(OauthResult.ERROR_CODE_NETWORK_EXCEPTION);
                                            TbsLog.i(TbsDownloader.LOGTAG, "MSG_START_DOWNLOAD_DECOUPLECORE return #1");
                                            return;
                                        }
                                    } else if (FileUtil.a(TbsDownloader.c)) {
                                        QbSdk.n.onDownloadFinish(OauthResult.ERROR_CODE_RESPONSE_INVALID);
                                        TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(OauthResult.ERROR_CODE_RESPONSE_INVALID);
                                        TbsLog.i(TbsDownloader.LOGTAG, "MSG_START_DOWNLOAD_DECOUPLECORE return #2");
                                        return;
                                    }
                                    FileLock fileLock3 = fileLock2;
                                    fileOutputStream = b3;
                                    fileLock = fileLock3;
                                }
                                boolean z = message.arg1 == 1;
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(TbsDownloader.c);
                                boolean b4 = TbsDownloader.b(false, z, 108 == message.what, true);
                                StringBuilder sb = new StringBuilder();
                                sb.append("needStartDownload is ");
                                sb.append(b4);
                                sb.append(" forDecoupleCore is ");
                                sb.append(108 == message.what);
                                TbsLog.i(TbsDownloader.LOGTAG, sb.toString());
                                TbsLog.i(TbsDownloader.LOGTAG, "idownloadConfig.mPreferences.getBoolean(TbsConfigKey.KEY_NEEDDOWNLOAD, false) is " + tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false));
                                if (b4) {
                                    if (z && p.a().b(TbsDownloader.c, TbsDownloadConfig.getInstance(TbsDownloader.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0))) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "in needStartDownload true #1");
                                        QbSdk.n.onDownloadFinish(122);
                                        QbSdk.n.onInstallFinish(243);
                                        tbsDownloadConfig.setDownloadInterruptCode(-213);
                                    } else if (tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false)) {
                                        TbsDownloadConfig.getInstance(TbsDownloader.c).setDownloadInterruptCode(-215);
                                        if (108 == message.what) {
                                            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
                                            tbsDownloadConfig.commit();
                                        }
                                        TbsDownloader.g.b(z, 108 == message.what);
                                    }
                                    TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                    FileUtil.a(fileLock, fileOutputStream);
                                }
                                QbSdk.n.onDownloadFinish(110);
                                QbSdk.n.onInstallFinish(243);
                                TbsLog.i(TbsDownloader.LOGTAG, "------freeFileLock called :");
                                FileUtil.a(fileLock, fileOutputStream);
                            }
                        };
                    } catch (Exception unused) {
                        i = true;
                        TbsLog.e(LOGTAG, "TbsApkDownloader init has Exception");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean e() {
        try {
            return TbsDownloadConfig.getInstance(c).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_LAST_THIRDAPP_SENDREQUEST_COREVERSION, "").equals(g().toString());
        } catch (Exception unused) {
            return false;
        }
    }

    private static String[] f() {
        if (QbSdk.getOnlyDownload()) {
            return new String[]{c.getApplicationContext().getPackageName()};
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        String packageName = c.getApplicationContext().getPackageName();
        if (!packageName.equals(TbsShareManager.f(c))) {
            return coreProviderAppList;
        }
        int length = coreProviderAppList.length;
        String[] strArr = new String[length + 1];
        System.arraycopy(coreProviderAppList, 0, strArr, 0, length);
        strArr[length] = packageName;
        return strArr;
    }

    private static JSONArray g() {
        if (!TbsShareManager.isThirdPartyApp(c)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        int tbsVersion = QbSdk.getTbsVersion(c);
        if (tbsVersion > 0) {
            jSONArray.put(tbsVersion);
        }
        TbsLog.i(LOGTAG, "getSelfVersion QbSdk.getTbsVersion() is " + jSONArray.toString());
        a(jSONArray);
        TbsLog.i(LOGTAG, "getHostCoreVersions addStableVersionToJsonData is " + jSONArray.toString());
        return jSONArray;
    }

    public static String getBackupFileName(boolean z) {
        return getBackupFileName(z, 0);
    }

    public static int getCoreShareDecoupleCoreVersion() {
        return p.a().i(c);
    }

    public static int getCoreShareDecoupleCoreVersionByContext(Context context) {
        return p.a().i(context);
    }

    public static synchronized boolean getOverSea(Context context) {
        boolean z;
        synchronized (TbsDownloader.class) {
            try {
                if (!l) {
                    l = true;
                    TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                    if (tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
                        k = tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, false);
                        TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  first called. sOverSea = " + k);
                    }
                    TbsLog.i(LOGTAG, "[TbsDownloader.getOverSea]  sOverSea = " + k);
                }
                z = k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static long getRetryIntervalInSeconds() {
        return x;
    }

    public static HandlerThread getsTbsHandlerThread() {
        return h;
    }

    private static boolean h() {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadSuccessMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of success retrytimes", true);
            i2 = -115;
        } else if (tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, 0) >= tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] out of failed retrytimes", true);
            i2 = -116;
        } else {
            if (FileUtil.b(c)) {
                if (System.currentTimeMillis() - tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, 0L) <= 86400000) {
                    long j2 = tbsDownloadConfig.mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
                    TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] downloadFlow=" + j2);
                    if (j2 >= tbsDownloadConfig.getDownloadMaxflow()) {
                        TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] failed because you exceeded max flow!", true);
                        i2 = -120;
                    }
                }
                return true;
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needStartDownload] local rom freespace limit", true);
            i2 = -117;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    public static boolean isDownloadForeground() {
        m mVar = g;
        return mVar != null && mVar.d();
    }

    public static synchronized boolean isDownloading() {
        boolean z;
        synchronized (TbsDownloader.class) {
            TbsLog.i(LOGTAG, "[TbsDownloader.isDownloading] is " + f10134a);
            z = f10134a;
        }
        return z;
    }

    public static boolean needDownload(Context context, boolean z) {
        return needDownload(context, z, false, true, null);
    }

    public static boolean needDownloadDecoupleCore() {
        int i2;
        if (TbsShareManager.isThirdPartyApp(c) || a(c)) {
            return false;
        }
        return System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) >= TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000 && (i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0)) > 0 && i2 != p.a().i(c) && TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2;
    }

    public static boolean needSendRequest(Context context, boolean z) {
        c = context.getApplicationContext();
        TbsLog.initIfNeed(context);
        boolean z2 = false;
        if (!a(c, z)) {
            return false;
        }
        int n2 = p.a().n(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] localTbsVersion=" + n2);
        if (n2 > 0) {
            return false;
        }
        if (a(c, false, true)) {
            return true;
        }
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
        boolean contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] hasNeedDownloadKey=" + contains);
        boolean z3 = !contains ? true : tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] needDownload=" + z3);
        if (z3 && h()) {
            z2 = true;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needSendRequest] ret=" + z2);
        return z2;
    }

    public static void pauseDownload() {
        TbsLog.i(LOGTAG, "called pauseDownload,downloader=" + g);
        m mVar = g;
        if (mVar != null) {
            mVar.e();
        }
    }

    public static void resumeDownload() {
        TbsLog.i(LOGTAG, "called resumeDownload,downloader=" + g);
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(109);
            d.sendEmptyMessage(109);
        }
    }

    public static void setAppContext(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        c = context.getApplicationContext();
    }

    public static void setRetryIntervalInSeconds(Context context, long j2) {
        if (context == null) {
            return;
        }
        if (context.getApplicationInfo().packageName.equals("com.tencent.qqlive")) {
            x = j2;
        }
        TbsLog.i(LOGTAG, "mRetryIntervalInSeconds is " + x);
    }

    public static boolean startDecoupleCoreIfNeeded() {
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded closeStableCore ");
        return false;
    }

    public static boolean startDecoupleCoreIfNeededImpl() {
        String str;
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded ");
        if (TbsShareManager.isThirdPartyApp(c)) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #1");
        m.a(c);
        m.b(c);
        if (a(c) || d == null) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #2");
        if (System.currentTimeMillis() - TbsDownloadConfig.getInstance(c).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, 0L) < TbsDownloadConfig.getInstance(c).getRetryInterval() * 1000) {
            return false;
        }
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #3");
        int i2 = TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
        int tbsStableCoreVersion = com.tencent.smtt.utils.r.b(c) ? TbsShareManager.getTbsStableCoreVersion(c, 0) : p.a().i(c);
        TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded coreVersionForThirdApp is " + tbsStableCoreVersion + " deCoupleCoreVersion is " + i2);
        if (i2 <= 0 || i2 <= tbsStableCoreVersion) {
            str = "startDecoupleCoreIfNeeded no need, deCoupleCoreVersion is " + i2 + " localStableCoreVersion is " + tbsStableCoreVersion;
        } else {
            if (a(i2, tbsStableCoreVersion, 0)) {
                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(c);
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
                tbsDownloadConfig.commit();
                TbsLog.i(LOGTAG, "startDecoupleCoreIfNeededImpl stable core " + i2 + " copy from old backup and return ");
                StringBuilder sb = new StringBuilder();
                sb.append("oldcore=is=");
                sb.append(tbsStableCoreVersion);
                com.tencent.smtt.utils.r.b(c, "copy_my_cpu_core_ok", sb.toString() + BundleUtil.UNDERLINE_TAG + "newcore=is=" + i2);
                return false;
            }
            if (TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) != i2 || TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1) {
                TbsLog.i(LOGTAG, "startDecoupleCoreIfNeeded #4");
                f10134a = true;
                d.removeMessages(108);
                Message obtain = Message.obtain(d, 108, QbSdk.n);
                obtain.arg1 = 0;
                obtain.sendToTarget();
                TbsDownloadConfig.getInstance(c).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_LAST_DOWNLOAD_DECOUPLE_CORE, Long.valueOf(System.currentTimeMillis()));
                return true;
            }
            str = "startDecoupleCoreIfNeeded no need, KEY_TBS_DOWNLOAD_V is " + TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0) + " deCoupleCoreVersion is " + i2 + " KEY_TBS_DOWNLOAD_V_TYPE is " + TbsDownloadConfig.getInstance(c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0);
        }
        TbsLog.i(LOGTAG, str);
        return false;
    }

    public static void startDownload(Context context) {
        startDownload(context, false);
    }

    public static void stopDownload() {
        if (i) {
            return;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.stopDownload]");
        m mVar = g;
        if (mVar != null) {
            mVar.b();
        }
        Handler handler = d;
        if (handler != null) {
            handler.removeMessages(100);
            d.removeMessages(101);
            d.removeMessages(108);
        }
    }

    public static File a(int i2) {
        String str;
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                break;
            }
            String str2 = coreProviderAppList[i3];
            if (!str2.equals(c.getApplicationInfo().packageName)) {
                file = new File(FileUtil.a(c, str2, 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
                if (!file.exists()) {
                    str = "can not find local backup core file";
                } else {
                    if (com.tencent.smtt.utils.a.a(c, file) == i2) {
                        TbsLog.i(LOGTAG, "local tbs version fond,path = " + file.getAbsolutePath());
                        break;
                    }
                    str = "version is not match";
                }
                TbsLog.i(LOGTAG, str);
            }
            i3++;
        }
        return file;
    }

    public static File b(int i2) {
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        int length = coreProviderAppList.length;
        File file = null;
        int i3 = 0;
        while (i3 < length) {
            File file2 = new File(FileUtil.a(c, coreProviderAppList[i3], 4, false), getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false));
            if (file2.exists() && com.tencent.smtt.utils.a.a(c, file2) == i2) {
                TbsLog.i(LOGTAG, "local tbs version fond,path = " + file2.getAbsolutePath());
                return file2;
            }
            i3++;
            file = file2;
        }
        return file;
    }

    @TargetApi(11)
    public static void c(Context context) {
        TbsDownloadConfig.getInstance(context).clear();
        TbsLogReport.getInstance(context).clear();
        m.e(context);
        context.getSharedPreferences("tbs_extension_config", 4).edit().clear().commit();
        context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4).edit().clear().commit();
    }

    private static void d(int i2) {
        JSONObject jSONObject = w;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("FUNCTION", 2);
            String g2 = com.tencent.smtt.utils.n.a(c).g();
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] postUrl=" + g2);
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] mJsonDataQueryReset=" + w.toString());
            String a2 = com.tencent.smtt.utils.f.a(g2, w.toString().getBytes(com.igexin.push.g.s.b), new f.a() { // from class: com.tencent.smtt.sdk.TbsDownloader.5
                @Override // com.tencent.smtt.utils.f.a
                public void a(int i3) {
                }
            }, false);
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] response=" + a2);
            u = 0;
            JSONObject jSONObject2 = new JSONObject(a2);
            if (jSONObject2.getInt("RESETDECOUPLECORE") != 1) {
                u = jSONObject2.getInt("DECOUPLECOREVERSION");
                return;
            }
            Context packageContext = TbsShareManager.getPackageContext(c, "com.tencent.mm", false);
            File file = packageContext == null ? new File(FileUtil.a(c, "com.tencent.mm", 4, true)) : new File(FileUtil.a(packageContext, 4));
            TbsLog.i(LOGTAG, "[TbsDownloader.resetOtherCpuStableCore] resetDecoupleCore mFilePathStable is " + file.getAbsolutePath(), true);
            File[] listFiles = file.listFiles();
            Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(false, i2));
            for (File file2 : listFiles) {
                if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                    TbsLog.i(LOGTAG, "resetOtherCpuStableCore file is " + file2.getAbsolutePath(), true);
                    file2.delete();
                }
            }
            File file3 = new File(file, getBackupFileName(false, i2));
            TbsLog.i(LOGTAG, "resetOtherCpuStableCore file is " + file3.getAbsolutePath(), true);
            file3.delete();
        } catch (Throwable unused) {
        }
    }

    public static String getBackupFileName(boolean z, int i2) {
        boolean c2 = i2 == 64 ? true : i2 == 32 ? false : com.tencent.smtt.utils.b.c();
        return z ? c2 ? "x5.tbs.decouple.64" : "x5.tbs.decouple" : c2 ? "x5.tbs.org.64" : "x5.tbs.org";
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, TbsDownloaderCallback tbsDownloaderCallback) {
        return needDownload(context, z, z2, true, tbsDownloaderCallback);
    }

    public static synchronized void startDownload(Context context, boolean z) {
        synchronized (TbsDownloader.class) {
            TbsLog.initIfNeed(context);
            TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 160);
            tbsDownloadUpload.commit();
            TbsLog.i(LOGTAG, "[TbsDownloader.startDownload] sAppContext=" + c);
            if (p.b) {
                tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 161);
                tbsDownloadUpload.commit();
                return;
            }
            p.a().b(context, g.f10195a == 0);
            int b2 = p.a().b(context);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + b2);
            if (b2 != 0) {
                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                tbsLogInfo.f10144a = 129;
                tbsLogInfo.setFailDetail("code=2" + b2);
                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
            }
            if (b2 < 0) {
                TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + b2);
                return;
            }
            f10134a = true;
            Context applicationContext = context.getApplicationContext();
            c = applicationContext;
            TbsDownloadConfig.getInstance(applicationContext).setDownloadInterruptCode(IOfflineCompo.Priority.HIGHEST);
            d();
            if (i) {
                QbSdk.n.onDownloadFinish(121);
                TbsDownloadConfig.getInstance(c).setDownloadInterruptCode(OauthResult.ERROR_CODE_PARAMS_INVALID);
                tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 163);
                tbsDownloadUpload.commit();
                return;
            }
            if (z) {
                stopDownload();
            }
            d.removeMessages(101);
            d.removeMessages(100);
            Message obtain = Message.obtain(d, 101, QbSdk.n);
            obtain.arg1 = z ? 1 : 0;
            obtain.sendToTarget();
        }
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(android.content.Context r7) {
        /*
            java.lang.String r0 = "ISO8859-1"
            java.lang.String r1 = "UTF-8"
            java.lang.String r2 = com.tencent.smtt.sdk.TbsDownloader.b
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lf
            java.lang.String r7 = com.tencent.smtt.sdk.TbsDownloader.b
            return r7
        Lf:
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            r3.<init>()
            java.lang.String r4 = android.os.Build.VERSION.RELEASE
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L24
            byte[] r6 = r4.getBytes(r1)     // Catch: java.lang.Exception -> L24
            r5.<init>(r6, r0)     // Catch: java.lang.Exception -> L24
            r4 = r5
        L24:
            java.lang.String r5 = "1.0"
            if (r4 != 0) goto L2c
        L28:
            r3.append(r5)
            goto L35
        L2c:
            int r6 = r4.length()
            if (r6 <= 0) goto L28
            r3.append(r4)
        L35:
            java.lang.String r4 = "; "
            r3.append(r4)
            java.lang.String r5 = r2.getLanguage()
            if (r5 == 0) goto L57
            java.lang.String r5 = r5.toLowerCase()
            r3.append(r5)
            java.lang.String r2 = r2.getCountry()
            if (r2 == 0) goto L5c
            java.lang.String r5 = "-"
            r3.append(r5)
            java.lang.String r2 = r2.toLowerCase()
            goto L59
        L57:
            java.lang.String r2 = "en"
        L59:
            r3.append(r2)
        L5c:
            java.lang.String r2 = "REL"
            java.lang.String r5 = android.os.Build.VERSION.CODENAME
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L86
            java.lang.String r7 = com.tencent.smtt.utils.r.d(r7)
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Exception -> L74
            byte[] r1 = r7.getBytes(r1)     // Catch: java.lang.Exception -> L74
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L74
            r7 = r2
        L74:
            if (r7 != 0) goto L7a
            r3.append(r4)
            goto L86
        L7a:
            int r0 = r7.length()
            if (r0 <= 0) goto L86
            r3.append(r4)
            r3.append(r7)
        L86:
            java.lang.String r7 = android.os.Build.ID
            java.lang.String r0 = ""
            if (r7 != 0) goto L8d
            r7 = r0
        L8d:
            java.lang.String r1 = "[一-龥]"
            java.lang.String r7 = r7.replaceAll(r1, r0)
            java.lang.String r0 = " Build/"
            if (r7 != 0) goto La0
            r3.append(r0)
            java.lang.String r7 = "00"
        L9c:
            r3.append(r7)
            goto Laa
        La0:
            int r1 = r7.length()
            if (r1 <= 0) goto Laa
            r3.append(r0)
            goto L9c
        Laa:
            java.lang.String r7 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko)Version/4.0 Mobile Safari/533.1"
            java.lang.Object[] r0 = new java.lang.Object[]{r3}
            java.lang.String r7 = java.lang.String.format(r7, r0)
            com.tencent.smtt.sdk.TbsDownloader.b = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.b(android.content.Context):java.lang.String");
    }

    private static boolean c() {
        try {
            for (String str : TbsShareManager.getCoreProviderAppList()) {
                if (TbsShareManager.getSharedTbsCoreVersion(c, str) > 0) {
                    return true;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public static boolean needDownload(Context context, boolean z, boolean z2, boolean z3, TbsDownloaderCallback tbsDownloaderCallback) {
        boolean contains;
        boolean z4;
        int i2;
        com.tencent.smtt.utils.r.b(context, "need_download", "");
        com.tencent.smtt.utils.r.a(context, "need_download", "");
        c = context.getApplicationContext();
        com.tencent.smtt.utils.r.a("1");
        TbsLog.initIfNeed(context);
        TbsLog.i(LOGTAG, "needDownload,process=" + QbSdk.getCurrentProcessName(context) + "stack=" + Log.getStackTraceString(new Throwable()));
        TbsDownloadUpload.clear();
        TbsDownloadUpload tbsDownloadUpload = TbsDownloadUpload.getInstance(context);
        tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 140);
        tbsDownloadUpload.commit();
        p.a().b(context, g.f10195a == 0);
        int b2 = p.a().b(context);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],renameRet=" + b2);
        if (b2 != 0) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.f10144a = 129;
            tbsLogInfo.setFailDetail("code=2" + b2);
            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
        }
        if (b2 < 0) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needReNameFile=" + b2);
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] oversea=" + z + ",isDownloadForeground=" + z2);
        if (p.b) {
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#1 Static Installing, return false");
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 171);
            tbsDownloadUpload.commit();
            return false;
        }
        TbsLog.app_extra(LOGTAG, context);
        Context applicationContext = context.getApplicationContext();
        c = applicationContext;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(applicationContext);
        tbsDownloadConfig.setDownloadInterruptCode(-100);
        if (!a(c, z)) {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#2 Not shouldDoNeedDownload, return false");
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 141);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 172);
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        d();
        if (i) {
            tbsDownloadConfig.setDownloadInterruptCode(-105);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#3 TbsApkDownloader init Exception, return false");
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 142);
            tbsDownloadUpload.commit();
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 173);
            tbsDownloadUpload.commit();
            if (tbsDownloaderCallback != null) {
                tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
            }
            return false;
        }
        boolean a2 = a(c, z2, false);
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload],needSendRequest=" + a2);
        if (a2) {
            a(z2, tbsDownloaderCallback, z3);
            tbsDownloadConfig.setDownloadInterruptCode(-114);
        } else {
            tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 143);
            tbsDownloadUpload.commit();
        }
        d.removeMessages(102);
        Message.obtain(d, 102).sendToTarget();
        if (QbSdk.c || !TbsShareManager.isThirdPartyApp(context)) {
            contains = tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload] hasNeedDownloadKey=" + contains);
            z4 = (contains || TbsShareManager.isThirdPartyApp(context)) ? tbsDownloadConfig.mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false) : true;
        } else {
            z4 = false;
            contains = false;
        }
        TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#4,needDownload=" + z4 + ",hasNeedDownloadKey=" + contains);
        if (!z4) {
            int n2 = p.a().n(c);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#7,tbsLocalVersion=" + n2 + ",needSendRequest=" + a2);
            if (a2 || n2 <= 0) {
                d.removeMessages(103);
                ((n2 > 0 || a2) ? Message.obtain(d, 103, 1, 0, c) : Message.obtain(d, 103, 0, 0, c)).sendToTarget();
                i2 = -121;
            } else {
                i2 = -119;
            }
            tbsDownloadConfig.setDownloadInterruptCode(i2);
        } else if (h()) {
            tbsDownloadConfig.setDownloadInterruptCode(-118);
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#6");
        } else {
            TbsLog.i(LOGTAG, "[TbsDownloader.needDownload]#5,set needDownload = false");
            z4 = false;
        }
        if (!a2 && tbsDownloaderCallback != null) {
            tbsDownloaderCallback.onNeedDownloadFinish(false, 0);
        }
        tbsDownloadUpload.f10133a.put(TbsDownloadUpload.TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, Integer.valueOf(z4 ? TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE : 174));
        tbsDownloadUpload.commit();
        return z4;
    }

    private static JSONArray a(boolean z) {
        JSONArray jSONArray = new JSONArray();
        for (String str : TbsShareManager.getCoreProviderAppList()) {
            String a2 = FileUtil.a(c, str, 4, false);
            File file = z ? new File(a2, getOverSea(c) ? "x5.oversea.tbs.org" : getBackupFileName(false)) : new File(a2, "x5.tbs.decouple");
            if (file.exists()) {
                long a3 = com.tencent.smtt.utils.a.a(c, file);
                if (a3 > 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            jSONArray.put(a3);
                            break;
                        }
                        if (jSONArray.optInt(i2) == a3) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:78|79|80|(7:(1:82)(17:(1:183)|(1:85)(1:181)|86|(17:88|89|90|(2:167|(2:172|(1:177)(1:176))(1:171))(1:94)|95|96|(10:98|(1:100)(2:149|(1:151)(4:152|153|154|(10:156|157|158|102|103|104|105|106|(1:110)|112)))|101|102|103|104|105|106|(2:108|110)|112)(1:166)|113|114|115|116|117|118|119|(1:121)(1:(2:125|126)(2:127|(1:129)(1:130)))|122|123)|179|96|(0)(0)|113|114|115|116|117|118|119|(0)(0)|122|123)|117|118|119|(0)(0)|122|123)|83|(0)(0)|86|(0)|179|96|(0)(0)|113|114|115|116) */
    /* JADX WARN: Can't wrap try/catch for region: R(35:28|(1:30)(1:237)|31|(1:33)(1:236)|34|(1:36)(1:235)|37|(1:39)|40|(1:42)|43|(3:217|218|(25:222|(3:224|(1:226)(1:229)|227)(1:(1:231)(1:232))|228|46|47|48|49|50|52|53|55|56|57|58|(7:60|62|63|(1:65)(1:207)|66|(4:188|(3:190|(1:192)(1:204)|193)(1:205)|194|(3:(1:197)(1:(1:201)(1:202))|198|199)(1:203))(1:69)|(21:78|79|80|(1:82)(17:(1:183)|(1:85)(1:181)|86|(17:88|89|90|(2:167|(2:172|(1:177)(1:176))(1:171))(1:94)|95|96|(10:98|(1:100)(2:149|(1:151)(4:152|153|154|(10:156|157|158|102|103|104|105|106|(1:110)|112)))|101|102|103|104|105|106|(2:108|110)|112)(1:166)|113|114|115|116|117|118|119|(1:121)(1:(2:125|126)(2:127|(1:129)(1:130)))|122|123)|179|96|(0)(0)|113|114|115|116|117|118|119|(0)(0)|122|123)|83|(0)(0)|86|(0)|179|96|(0)(0)|113|114|115|116|117|118|119|(0)(0)|122|123)(3:(1:73)(2:(1:77)|75)|74|75))|209|62|63|(0)(0)|66|(0)|188|(0)(0)|194|(0)(0)))|45|46|47|48|49|50|52|53|55|56|57|58|(0)|209|62|63|(0)(0)|66|(0)|188|(0)(0)|194|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0792, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0793, code lost:
    
        r2 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0795, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0241, code lost:
    
        r19 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0220, code lost:
    
        r10 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0218, code lost:
    
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0210, code lost:
    
        r9 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0208, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x062f A[Catch: all -> 0x0695, TRY_ENTER, TryCatch #10 {all -> 0x0695, blocks: (B:118:0x0624, B:121:0x062f, B:122:0x0690, B:125:0x069a, B:127:0x0712, B:129:0x071a), top: B:117:0x0624 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03bc A[Catch: all -> 0x0797, TRY_ENTER, TryCatch #12 {all -> 0x0797, blocks: (B:79:0x0347, B:86:0x03be, B:181:0x03bc), top: B:78:0x0347 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0229 A[Catch: Exception -> 0x0230, TRY_LEAVE, TryCatch #0 {Exception -> 0x0230, blocks: (B:58:0x0221, B:60:0x0229), top: B:57:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0237 A[Catch: Exception -> 0x0241, TRY_LEAVE, TryCatch #15 {Exception -> 0x0241, blocks: (B:63:0x0231, B:65:0x0237), top: B:62:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03b9 A[Catch: all -> 0x038d, TRY_LEAVE, TryCatch #6 {all -> 0x038d, blocks: (B:82:0x0367, B:83:0x0389, B:85:0x03b9, B:100:0x0439, B:151:0x04c0, B:183:0x0394), top: B:80:0x0365 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x042f  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(final boolean r31, boolean r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 1986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.b(boolean, boolean, boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101 A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01f4 A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02c5 A[Catch: Exception -> 0x03a6, TRY_ENTER, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0383 A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x038a A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0397 A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03a1 A[Catch: Exception -> 0x03a6, TRY_LEAVE, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0234 A[Catch: Exception -> 0x03a6, TryCatch #0 {Exception -> 0x03a6, blocks: (B:121:0x0075, B:123:0x007d, B:125:0x0086, B:127:0x0095, B:128:0x009b, B:19:0x00dc, B:21:0x00ec, B:22:0x00f4, B:24:0x0101, B:26:0x0105, B:31:0x01c3, B:32:0x01d8, B:34:0x01f4, B:36:0x022d, B:37:0x0250, B:40:0x02c5, B:41:0x02ce, B:45:0x030c, B:46:0x031d, B:48:0x0325, B:51:0x032f, B:53:0x0335, B:54:0x0344, B:56:0x034e, B:57:0x033a, B:58:0x0319, B:59:0x0355, B:61:0x036a, B:63:0x0375, B:65:0x0379, B:67:0x0383, B:69:0x038a, B:70:0x038f, B:72:0x0397, B:74:0x03a1, B:83:0x0234, B:85:0x0241, B:89:0x024b, B:92:0x01ce, B:97:0x0110, B:99:0x0122, B:101:0x0139, B:103:0x0145, B:105:0x0156, B:107:0x017f, B:108:0x0191, B:110:0x01af, B:116:0x012d, B:129:0x00a0, B:131:0x00af, B:13:0x00b6, B:15:0x00c5, B:17:0x00cd, B:118:0x00d2, B:119:0x00d7), top: B:120:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.json.JSONObject a(boolean r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(boolean, boolean, boolean):org.json.JSONObject");
    }

    private static void a(JSONArray jSONArray) {
        for (String str : f()) {
            int stableCoreVersion = TbsShareManager.getStableCoreVersion(c, str);
            if (stableCoreVersion > 0) {
                Context packageContext = TbsShareManager.getPackageContext(c, str, false);
                if (packageContext == null || p.a().g(packageContext)) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= jSONArray.length()) {
                            TbsLog.i(LOGTAG, "addStableVersionToJsonData,pkg=" + str + ";version=" + stableCoreVersion);
                            jSONArray.put(stableCoreVersion);
                            break;
                        }
                        if (jSONArray.optInt(i2) == stableCoreVersion) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    TbsLog.e(LOGTAG, "addStableVersionToJsonData,host check failed,packageName = " + str);
                }
            }
        }
    }

    private static void a(boolean z, TbsDownloaderCallback tbsDownloaderCallback, boolean z2) {
        TbsLog.i(LOGTAG, "[TbsDownloader.queryConfig]");
        d.removeMessages(100);
        Message obtain = Message.obtain(d, 100);
        if (tbsDownloaderCallback != null) {
            obtain.obj = tbsDownloaderCallback;
        }
        obtain.arg1 = z ? 1 : 0;
        obtain.arg2 = z2 ? 1 : 0;
        obtain.sendToTarget();
    }

    private static boolean a(int i2, int i3, int i4) {
        int i5;
        try {
            TbsLog.i(LOGTAG, "copyFromOldBackupDone newCoreVersion is " + i2 + " localStableCoreVersion is " + i3 + " cpuType is " + i4);
            if (i2 > 0 && i2 != i3) {
                File file = new File(FileUtil.a(c, 3), getBackupFileName(false, i4));
                if (file.exists() && file.canRead()) {
                    i5 = com.tencent.smtt.utils.a.b(file);
                    if (i5 <= 0) {
                        i5 = com.tencent.smtt.utils.a.a(c, file);
                    }
                } else {
                    i5 = -1;
                }
                v = i5;
                TbsLog.i(LOGTAG, "copyFromOldBackupDone oldBackupCoreVersion is " + i5);
                if (i2 == i5) {
                    File file2 = new File(FileUtil.a(c, "com.tencent.mm", 4, true));
                    boolean b2 = FileUtil.b(file, new File(file2, getBackupFileName(false, i4)));
                    TbsLog.i(LOGTAG, "copyFromOldBackupDone #01 result is " + b2);
                    if (b2) {
                        File[] listFiles = file2.listFiles();
                        Pattern compile = Pattern.compile(com.tencent.smtt.utils.a.a(false, i4));
                        for (File file3 : listFiles) {
                            if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                file3.delete();
                            }
                        }
                        File file4 = new File(file2, com.tencent.smtt.utils.a.a(false, i4) + com.alibaba.idst.nui.FileUtil.FILE_EXTENSION_SEPARATOR + i2);
                        if (!file4.exists()) {
                            file4.createNewFile();
                        }
                    }
                    return b2;
                }
            }
        } catch (Throwable th) {
            TbsLog.i(LOGTAG, "stack is " + Log.getStackTraceString(th));
        }
        TbsLog.i(LOGTAG, "copyFromOldBackupDone result is false  #10");
        return false;
    }

    public static boolean a(Context context) {
        return TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
    }

    public static boolean a(Context context, int i2) {
        return Build.VERSION.SDK_INT > 28 && context.getApplicationInfo().targetSdkVersion > 28 && i2 > 0 && i2 < 45114;
    }

    private static boolean a(Context context, boolean z) {
        int i2;
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
        int i3 = Build.VERSION.SDK_INT;
        if (!QbSdk.c && TbsShareManager.isThirdPartyApp(c) && !c()) {
            return false;
        }
        if (!tbsDownloadConfig.mPreferences.contains(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA)) {
            if (z && !"com.tencent.mm".equals(context.getApplicationInfo().packageName)) {
                TbsLog.i(LOGTAG, "needDownload-oversea is true, but not WX");
                z = false;
            }
            tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_IS_OVERSEA, Boolean.valueOf(z));
            tbsDownloadConfig.commit();
            k = z;
            TbsLog.i(LOGTAG, "needDownload-first-called--isoversea = " + z);
        }
        if (getOverSea(context)) {
            TbsLog.i(LOGTAG, "needDownload- return false,  because of  version is " + i3 + ", and overea");
            i2 = -103;
        } else {
            Matcher matcher = null;
            String string = tbsDownloadConfig.mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DEVICE_CPUABI, null);
            e = string;
            if (TextUtils.isEmpty(string)) {
                return true;
            }
            try {
                matcher = Pattern.compile("i686|mips|x86_64|x86").matcher(e);
            } catch (Exception unused) {
            }
            if (matcher == null || !matcher.find()) {
                return true;
            }
            TbsLog.e(LOGTAG, "can not support x86 devices!!");
            i2 = -104;
        }
        tbsDownloadConfig.setDownloadInterruptCode(i2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(android.content.Context r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(android.content.Context, boolean, boolean):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:126:0x03ed
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0296 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02b1 A[Catch: Exception -> 0x02ba, TryCatch #12 {Exception -> 0x02ba, blocks: (B:62:0x02a9, B:64:0x02b1, B:65:0x02bd, B:67:0x02c5), top: B:61:0x02a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02c5 A[Catch: Exception -> 0x02ba, TRY_LEAVE, TryCatch #12 {Exception -> 0x02ba, blocks: (B:62:0x02a9, B:64:0x02b1, B:65:0x02bd, B:67:0x02c5), top: B:61:0x02a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02fc  */
    @android.annotation.TargetApi(11)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(java.lang.String r31, int r32, boolean r33, boolean r34, boolean r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2137
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsDownloader.a(java.lang.String, int, boolean, boolean, boolean):boolean");
    }
}
