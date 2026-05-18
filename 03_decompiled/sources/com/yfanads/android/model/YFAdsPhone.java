package com.yfanads.android.model;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.Os;
import android.system.StructStat;
import android.system.StructTimespec;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.alibaba.idst.nui.FileUtil;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yfanads.android.YFAdsConfig;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.adx.BuildConfig;
import com.yfanads.android.db.f;
import com.yfanads.android.libs.utils.DeviceUtils;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.model.YFAdsPhone;
import com.yfanads.android.oaid.ifs.a;
import com.yfanads.android.oaid.ifs.b;
import com.yfanads.android.oaid.impl.m;
import com.yfanads.android.oaid.utils.RomUtils;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.ScreenUtil;
import com.yfanads.android.utils.YFLog;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YFAdsPhone {
    public static final int NETWORK_TYPE_NR = 5;
    public static final int SDK_VERSION_Q = 29;
    private long activationTime;
    private String androidId;
    public String apiLevel;
    public String bootMark;
    public String brand;
    public String county;
    private int curChannel;
    public float density;
    public int densityDPI;
    public int devHeight;
    public int devWidth;
    private String imei;
    private String imsi;
    public boolean isTablet;
    public String language;
    public String model;
    private boolean needFilterJD;
    public String os;
    public String sysOpenTime;
    public String updateMark;

    public static final class YFAdsPhoneHold {
        private static final YFAdsPhone INSTANCE = new YFAdsPhone();

        private YFAdsPhoneHold() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043 A[Catch: Exception -> 0x001a, TRY_LEAVE, TryCatch #0 {Exception -> 0x001a, blocks: (B:4:0x0006, B:6:0x0015, B:9:0x0043, B:16:0x001c, B:18:0x0036, B:20:0x003c), top: B:3:0x0006 }] */
    @androidx.annotation.RequiresPermission("android.permission.READ_PHONE_STATE")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int adjustNetworkType(android.content.Context r5, int r6) {
        /*
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L52
            java.lang.String r0 = "phone"
            java.lang.Object r5 = r5.getSystemService(r0)     // Catch: java.lang.Exception -> L1a
            android.telephony.TelephonyManager r5 = (android.telephony.TelephonyManager) r5     // Catch: java.lang.Exception -> L1a
            int r0 = r4.getSubId()     // Catch: java.lang.Exception -> L1a
            r1 = -1
            if (r0 != r1) goto L1c
            android.telephony.ServiceState r5 = r5.getServiceState()     // Catch: java.lang.Exception -> L1a
            goto L40
        L1a:
            r5 = move-exception
            goto L4f
        L1c:
            java.lang.String r1 = "android.telephony.TelephonyManager"
            java.lang.String r2 = "getServiceStateForSubscriber"
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L1a
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Exception -> L1a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L1a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L1a
            java.lang.Object r0 = com.yfanads.android.utils.ReflectionUtils.invokeMethod(r5, r1, r2, r3, r0)     // Catch: java.lang.Exception -> L1a
            boolean r1 = r0 instanceof android.telephony.ServiceState     // Catch: java.lang.Exception -> L1a
            if (r1 == 0) goto L39
            android.telephony.ServiceState r0 = (android.telephony.ServiceState) r0     // Catch: java.lang.Exception -> L1a
            goto L3a
        L39:
            r0 = 0
        L3a:
            if (r0 != 0) goto L41
            android.telephony.ServiceState r5 = r5.getServiceState()     // Catch: java.lang.Exception -> L1a
        L40:
            r0 = r5
        L41:
            if (r0 == 0) goto L52
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Exception -> L1a
            boolean r5 = r4.isServiceStateFiveGAvailable(r5)     // Catch: java.lang.Exception -> L1a
            if (r5 == 0) goto L52
            r6 = 5
            goto L52
        L4f:
            r5.printStackTrace()
        L52:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.model.YFAdsPhone.adjustNetworkType(android.content.Context, int):int");
    }

    private String getBootMark() {
        return "";
    }

    public static YFAdsPhone getInstance() {
        return YFAdsPhoneHold.INSTANCE;
    }

    private int getSubId() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    private String getUpdateMark() {
        StructTimespec structTimespec;
        long j;
        long j2;
        try {
            int i = Build.VERSION.SDK_INT;
            StructStat stat = Os.stat("/data/data");
            if (i < 27) {
                return stat.st_atime + ".0";
            }
            structTimespec = stat.st_atim;
            StringBuilder sb = new StringBuilder();
            j = structTimespec.tv_sec;
            sb.append(j);
            sb.append(FileUtil.FILE_EXTENSION_SEPARATOR);
            j2 = structTimespec.tv_nsec;
            sb.append(j2);
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private void initAppInfo(Context context) {
        YFAdsConfig yFAdsConfig = YFAdsManager.getInstance().getYFAdsConfig();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            yFAdsConfig.setAppPackage(packageInfo.packageName);
            yFAdsConfig.setAppVer(packageInfo.versionName);
            YFLog.high("packageName " + yFAdsConfig.getAppPackage() + " , versionName " + yFAdsConfig.getAppVer());
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            yFAdsConfig.setAppName((String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 0)));
            YFLog.high("appName " + yFAdsConfig.getAppName());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void initBaseInfo() {
        try {
            String trim = Build.BRAND.trim();
            if (!TextUtils.isEmpty(trim)) {
                trim = trim.toLowerCase();
            }
            this.brand = trim;
            this.model = Build.MODEL.trim();
            this.apiLevel = String.valueOf(Build.VERSION.SDK_INT);
            this.os = String.valueOf(Build.VERSION.RELEASE);
            this.sysOpenTime = String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
            this.bootMark = getBootMark();
            this.updateMark = getUpdateMark();
            if (RomUtils.isHonor()) {
                this.curChannel = 13;
            } else {
                if (!RomUtils.isOHuawei() && !RomUtils.isEmui()) {
                    if (!RomUtils.isXiaomi() && !RomUtils.isMiui() && !RomUtils.isBlackShark()) {
                        if (!RomUtils.isOppo() && !RomUtils.isOnePlus()) {
                            if (RomUtils.isVivo()) {
                                this.curChannel = 10;
                            } else {
                                this.curChannel = -1;
                            }
                        }
                        this.curChannel = 8;
                    }
                    this.curChannel = 7;
                }
                this.curChannel = 6;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        YFLog.high("this phone type is " + this.curChannel);
    }

    private void initBusInfo(Context context) {
        readJDInfo(context);
    }

    private void initDeviceId(final Context context, String str) {
        try {
            YFLog.high("devOaid " + str);
            DeviceUtils.getDeviceId(context);
            if (DeviceUtils.hasOaID()) {
                YFLog.high("has oaid, return. " + DeviceUtils.getCacheOAID());
            } else {
                if (!m.a(context).a()) {
                    YFLog.error("initDeviceId is not support oaid, return. ");
                    return;
                }
                a aVar = new a() { // from class: com.yfanads.android.model.YFAdsPhone.1
                    @Override // com.yfanads.android.oaid.ifs.a
                    public void onOAIDGetFail(Exception exc) {
                        StringBuilder sb = new StringBuilder("getOAID error ");
                        sb.append(exc != null ? exc.getMessage() : "");
                        YFLog.error(sb.toString());
                    }

                    @Override // com.yfanads.android.oaid.ifs.a
                    public void onOAIDGetSuccess(String str2) {
                        if (DeviceUtils.isRealOAID(str2)) {
                            DeviceUtils.setOaID(context, str2);
                        }
                        YFLog.high("init oaid success " + str2);
                    }
                };
                b a2 = m.a(context);
                YFLog.debug("OAID implements class: ".concat(a2.getClass().getName()));
                a2.a(aVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initLanguage(Resources resources) {
        try {
            Locale locale = resources.getConfiguration().locale;
            this.county = locale != null ? locale.getCountry() : "CN";
            this.language = locale != null ? locale.getLanguage() : "zh";
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initSize(Context context, DisplayMetrics displayMetrics) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            this.devWidth = point.x;
            this.devHeight = point.y;
            this.density = displayMetrics.density;
            this.densityDPI = displayMetrics.densityDpi;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initTablet(DisplayMetrics displayMetrics) {
        try {
            this.isTablet = Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 9.0d;
            YFLog.high("initTablet " + this.isTablet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initUA(final Context context) {
        Util.EXECUTOR.submit(new Runnable() { // from class: m91
            @Override // java.lang.Runnable
            public final void run() {
                YFAdsPhone.lambda$initUA$1(context);
            }
        });
    }

    private boolean isCanLoadHW(int i) {
        return this.curChannel == 13 && i == 6;
    }

    private boolean isServiceStateFiveGAvailable(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("nrState=NOT_RESTRICTED") || str.contains("nrState=CONNECTED"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initUA$1(Context context) {
        DeviceUtils.initWua(context, new DeviceUtils.OnUAResult() { // from class: l91
            @Override // com.yfanads.android.libs.utils.DeviceUtils.OnUAResult
            public final void hasUAResult() {
                YFLog.debug("initWua success ");
            }
        });
    }

    private void readJDInfo(Context context) {
        try {
            if (InitUtils.canQueryJdPackage()) {
                this.needFilterJD = context.getPackageManager().getPackageInfo("com.jingdong.app.mall", 0) == null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.needFilterJD = true;
        }
        YFLog.debug("readJDInfo needFilterJD:" + this.needFilterJD);
    }

    public long getActivationTime() {
        return this.activationTime;
    }

    public String getAndroidId(Context context) {
        if (!TextUtils.isEmpty(this.androidId)) {
            return this.androidId;
        }
        String string = Settings.System.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        this.androidId = string;
        return string == null ? "" : string;
    }

    public String getDeviceId() {
        YFAdsConfig yFAdsConfig = YFAdsManager.getInstance().getYFAdsConfig();
        return !TextUtils.isEmpty(yFAdsConfig.getDevOaid()) ? yFAdsConfig.getDevOaid() : !TextUtils.isEmpty(yFAdsConfig.getDevImei()) ? yFAdsConfig.getDevImei() : TextUtils.isEmpty(DeviceUtils.getCacheOAID()) ? DeviceUtils.getClientId() : DeviceUtils.getCacheOAID();
    }

    public String[] getDeviceIds() {
        YFAdsConfig yFAdsConfig = YFAdsManager.getInstance().getYFAdsConfig();
        return !TextUtils.isEmpty(yFAdsConfig.getDevOaid()) ? new String[]{yFAdsConfig.getDevOaid(), yFAdsConfig.getDevOaid()} : !TextUtils.isEmpty(yFAdsConfig.getDevImei()) ? new String[]{yFAdsConfig.getDevImei(), ""} : TextUtils.isEmpty(DeviceUtils.getCacheOAID()) ? new String[]{DeviceUtils.getClientId(), ""} : new String[]{DeviceUtils.getCacheOAID(), ""};
    }

    public String getImei(Context context) {
        if (!Util.checkSelfPermission(context, "android.permission.READ_PHONE_STATE", 0)) {
            return "";
        }
        if (TextUtils.isEmpty(this.imei)) {
            this.imei = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        }
        String str = this.imei;
        return str == null ? "" : str;
    }

    public String getImsi(Context context) {
        if (!Util.checkSelfPermission(context, "android.permission.READ_PHONE_STATE", 0)) {
            return "";
        }
        if (TextUtils.isEmpty(this.imsi)) {
            this.imsi = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        }
        String str = this.imsi;
        return str == null ? "" : str;
    }

    public int getPhoneType() {
        return this.curChannel;
    }

    public String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public float getTemplateScale(Context context, boolean z, int i) {
        if (isTablet()) {
            return (!isTabSplitScreen(context) || z) ? 2.0f : 1.0f;
        }
        if (isPhoneSplitScreen(context, i) && isScreenPortrait(i) && z) {
            return ScreenUtil.getWindowHeight(context) / ScreenUtil.getScreenWidth(context);
        }
        return 1.0f;
    }

    public void init(Context context, String str) {
        long j;
        YFLog.debug("PhoneService init start");
        try {
            f.a(context);
            initDeviceId(context, str);
            initAppInfo(context);
            Resources resources = context.getResources();
            initLanguage(resources);
            if (resources != null) {
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                initSize(context, displayMetrics);
                initTablet(displayMetrics);
            }
            initBaseInfo();
            initBusInfo(context);
            AtomicLong atomicLong = f.f12533a;
            if (atomicLong.get() > 0) {
                j = atomicLong.get();
            } else {
                atomicLong.set(context.getSharedPreferences(DeviceUtils.SP_NAME, 0).getLong("init_time_long", 0L));
                j = atomicLong.get();
            }
            this.activationTime = j;
            initUA(context);
        } catch (Exception e) {
            e.printStackTrace();
        }
        YFLog.debug("PhoneService init end");
    }

    public boolean isLandscape(Context context, int i, float f) {
        return ScreenUtil.isLandscape(context, f);
    }

    public boolean isPhoneSplitScreen(Context context, int i) {
        return isScreenLand(i) ? ScreenUtil.getWindowWidth(context) < (ScreenUtil.getScreenWidth(context) * 9) / 10 : ScreenUtil.getWindowHeight(context) < (ScreenUtil.getScreenHeight(context) * 9) / 10;
    }

    public boolean isPhoneType(int i) {
        int i2 = this.curChannel;
        if (i2 == -1) {
            return false;
        }
        return i == i2 || isCanLoadHW(i);
    }

    public boolean isScreenLand(int i) {
        return i == 2;
    }

    public boolean isScreenPortrait(int i) {
        return i == 1;
    }

    public boolean isTabSplitScreen(Context context) {
        return ScreenUtil.getWindowWidth(context) < (ScreenUtil.getScreenWidth(context) * 9) / 10 || ScreenUtil.getWindowHeight(context) < (ScreenUtil.getScreenHeight(context) * 9) / 10;
    }

    public boolean isTablet() {
        return this.isTablet;
    }

    public boolean needFilterJD(int i) {
        return i == 9 && this.needFilterJD;
    }

    private YFAdsPhone() {
        this.needFilterJD = false;
    }

    public boolean isScreenLand(Activity activity) {
        return (activity == null || activity.getResources() == null || activity.getResources().getConfiguration().orientation != 2) ? false : true;
    }
}
