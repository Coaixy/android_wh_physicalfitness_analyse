package com.mob.tools.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.view.View;
import cn.fly.tools.utils.DH;
import com.mob.tools.MobLog;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DH {

    public interface DHResponder {
        void onResponse(DHResponse dHResponse) throws Throwable;
    }

    public static class RequestBuilder {

        /* renamed from: a, reason: collision with root package name */
        private final DH.RequestBuilder f7071a;

        public RequestBuilder checkDebbing() {
            this.f7071a.checkDebbing();
            return this;
        }

        public RequestBuilder checkNetworkAvailable() {
            this.f7071a.checkNetworkAvailable();
            return this;
        }

        public RequestBuilder checkPad() {
            this.f7071a.checkPad();
            return this;
        }

        public RequestBuilder checkUA() {
            this.f7071a.checkUA();
            return this;
        }

        public RequestBuilder cx() {
            this.f7071a.cx();
            return this;
        }

        public RequestBuilder debugable() {
            this.f7071a.debugable();
            return this;
        }

        public RequestBuilder devEnable() {
            this.f7071a.devEnable();
            return this;
        }

        public RequestBuilder getACIfo() {
            this.f7071a.getACIfo();
            return this;
        }

        public RequestBuilder getAInfo() {
            this.f7071a.getAInfo();
            return this;
        }

        public RequestBuilder getAInfoForPkg(String str, int i) {
            this.f7071a.getAInfoForPkg(str, i);
            return this;
        }

        public RequestBuilder getAInfoForPkgForce(boolean z, String str, int i) {
            this.f7071a.getAInfoForPkgForce(z, str, i);
            return this;
        }

        public RequestBuilder getALLD() {
            this.f7071a.getALLD();
            return this;
        }

        public RequestBuilder getAbis() {
            this.f7071a.getAbis();
            return this;
        }

        public RequestBuilder getAdvertisingID() {
            this.f7071a.getAdvertisingID();
            return this;
        }

        public RequestBuilder getAppLastUpdateTime() {
            this.f7071a.getAppLastUpdateTime();
            return this;
        }

        public RequestBuilder getAppName() {
            this.f7071a.getAppName();
            return this;
        }

        public RequestBuilder getAppNameForPkg(String str) {
            this.f7071a.getAppNameForPkg(str);
            return this;
        }

        public RequestBuilder getBaseband() {
            this.f7071a.getBaseband();
            return this;
        }

        public RequestBuilder getBdT() {
            this.f7071a.getBdT();
            return this;
        }

        public RequestBuilder getBoardFromSysProperty() {
            this.f7071a.getBoardFromSysProperty();
            return this;
        }

        public RequestBuilder getBoardPlatform() {
            this.f7071a.getBoardPlatform();
            return this;
        }

        public RequestBuilder getBssid() {
            this.f7071a.getBssid();
            return this;
        }

        public RequestBuilder getBssidForce(boolean z) {
            this.f7071a.getBssidForce(z);
            return this;
        }

        public RequestBuilder getBtM() {
            return this;
        }

        public RequestBuilder getCInfo() {
            this.f7071a.getCInfo();
            return this;
        }

        public RequestBuilder getCLoc() {
            this.f7071a.getCLoc();
            return this;
        }

        public RequestBuilder getCPUInfo() {
            this.f7071a.getCPUInfo();
            return this;
        }

        public RequestBuilder getCarrier() {
            this.f7071a.getCarrier();
            return this;
        }

        public RequestBuilder getCarrierForce(boolean z) {
            this.f7071a.getCarrierForce(z);
            return this;
        }

        public RequestBuilder getCarrierName() {
            this.f7071a.getCarrierName();
            return this;
        }

        public RequestBuilder getCarrierNameForce(boolean z) {
            this.f7071a.getCarrierNameForce(z);
            return this;
        }

        public RequestBuilder getCarrierNameStrict(boolean z) {
            this.f7071a.getCarrierNameStrict(z);
            return this;
        }

        public RequestBuilder getCarrierStrict(boolean z) {
            this.f7071a.getCarrierStrict(z);
            return this;
        }

        public RequestBuilder getCgroup() {
            this.f7071a.getCgroup();
            return this;
        }

        public RequestBuilder getCurrentWifiInfo() {
            this.f7071a.getCurrentWifiInfo();
            return this;
        }

        public RequestBuilder getDM(boolean z) {
            this.f7071a.getDM(z);
            return this;
        }

        public RequestBuilder getDataNtType() {
            this.f7071a.getDataNtType();
            return this;
        }

        public RequestBuilder getDataNtTypeStrict() {
            this.f7071a.getDataNtTypeStrict();
            return this;
        }

        public RequestBuilder getDetailNetworkTypeForStatic() {
            this.f7071a.getDetailNetworkTypeForStatic();
            return this;
        }

        public RequestBuilder getDeviceData() {
            this.f7071a.getDeviceData();
            return this;
        }

        public RequestBuilder getDeviceDataNotAES() {
            this.f7071a.getDeviceDataNotAES();
            return this;
        }

        public RequestBuilder getDeviceId() {
            return this;
        }

        public RequestBuilder getDeviceKey() {
            this.f7071a.getDeviceKey();
            return this;
        }

        public RequestBuilder getDeviceKeyFromCache(boolean z) {
            this.f7071a.getDeviceKeyFromCache(z);
            return this;
        }

        public RequestBuilder getDeviceName() {
            this.f7071a.getDeviceName();
            return this;
        }

        public RequestBuilder getDeviceType() {
            this.f7071a.getDeviceType();
            return this;
        }

        public RequestBuilder getDrID() {
            this.f7071a.getDrID();
            return this;
        }

        public RequestBuilder getFlavor() {
            this.f7071a.getFlavor();
            return this;
        }

        public RequestBuilder getGrammaticalGender() {
            this.f7071a.getGrammaticalGender();
            return this;
        }

        public RequestBuilder getHmEPMState() {
            this.f7071a.getHmEPMState();
            return this;
        }

        public RequestBuilder getHmOsDetailedVer() {
            this.f7071a.getHmOsDetailedVer();
            return this;
        }

        public RequestBuilder getHmOsVer() {
            this.f7071a.getHmOsVer();
            return this;
        }

        public RequestBuilder getHmPMState() {
            this.f7071a.getHmPMState();
            return this;
        }

        public RequestBuilder getIA(boolean z) {
            this.f7071a.getIA(z);
            return this;
        }

        public RequestBuilder getIAForce(boolean z, boolean z2) {
            this.f7071a.getIAForce(z, z2);
            return this;
        }

        public RequestBuilder getIMEI() {
            return this;
        }

        public RequestBuilder getIMSI() {
            return this;
        }

        public RequestBuilder getIPAddress() {
            this.f7071a.getIPAddress();
            return this;
        }

        public RequestBuilder getIPAddressStrict() {
            this.f7071a.getIPAddressStrict();
            return this;
        }

        public RequestBuilder getInnerAppLanguage() {
            this.f7071a.getInnerAppLanguage();
            return this;
        }

        public RequestBuilder getLATime(String str) {
            this.f7071a.getLATime(str);
            return this;
        }

        public RequestBuilder getLocation(int i, int i2, boolean z) {
            this.f7071a.getLocation(i, i2, z);
            return this;
        }

        public RequestBuilder getMIUIVersion() {
            this.f7071a.getMIUIVersion();
            return this;
        }

        public RequestBuilder getMbcdi() {
            this.f7071a.getMbcdi();
            return this;
        }

        public RequestBuilder getMbcdiForce(boolean z) {
            this.f7071a.getMbcdiForce(z);
            return this;
        }

        public RequestBuilder getMcdi() {
            this.f7071a.getMcdi();
            return this;
        }

        public RequestBuilder getMcdiForce(boolean z) {
            this.f7071a.getMcdiForce(z);
            return this;
        }

        public RequestBuilder getMemoryInfo() {
            this.f7071a.getMemoryInfo();
            return this;
        }

        public RequestBuilder getMnbclfo() {
            this.f7071a.getMnbclfo();
            return this;
        }

        public RequestBuilder getMpfo(String str, int i) {
            this.f7071a.getMpfo(str, i);
            return this;
        }

        public RequestBuilder getMpfof(boolean z, String str, int i) {
            this.f7071a.getMpfof(z, str, i);
            return this;
        }

        public RequestBuilder getMpfos(int i, String str, int i2) {
            this.f7071a.getMpfos(i, str, i2);
            return this;
        }

        public RequestBuilder getMwfo() {
            this.f7071a.getMwfo();
            return this;
        }

        public RequestBuilder getMwfoForce(boolean z) {
            this.f7071a.getMwfoForce(z);
            return this;
        }

        public RequestBuilder getMwlfo() {
            this.f7071a.getMwlfo();
            return this;
        }

        public RequestBuilder getNeighboringCellInfo() {
            this.f7071a.getNeighboringCellInfo();
            return this;
        }

        @Deprecated
        public RequestBuilder getNetworkType() {
            this.f7071a.getNetworkType();
            return this;
        }

        public RequestBuilder getNetworkTypeForStatic() {
            this.f7071a.getNetworkTypeForStatic();
            return this;
        }

        public RequestBuilder getNetworkTypeForce(boolean z) {
            this.f7071a.getNetworkTypeForce(z);
            return this;
        }

        public RequestBuilder getNetworkTypeNew() {
            this.f7071a.getNetworkTypeNew();
            return this;
        }

        public RequestBuilder getOD() {
            this.f7071a.getOD();
            return this;
        }

        public RequestBuilder getODH() {
            this.f7071a.getODH();
            return this;
        }

        public RequestBuilder getPInfo(String str, int i) {
            this.f7071a.getPInfo(str, i);
            return this;
        }

        public RequestBuilder getPInfoForce(boolean z, String str, int i) {
            this.f7071a.getPInfoForce(z, str, i);
            return this;
        }

        public RequestBuilder getPInfoStrategy(int i, String str, int i2) {
            this.f7071a.getPInfoStrategy(i, str, i2);
            return this;
        }

        public RequestBuilder getPosCommForce(int i, int i2, boolean z, boolean z2) {
            this.f7071a.getPosCommForce(i, i2, z, z2);
            return this;
        }

        public RequestBuilder getQemuKernel() {
            this.f7071a.getQemuKernel();
            return this;
        }

        public RequestBuilder getSA() {
            this.f7071a.getSA();
            return this;
        }

        public RequestBuilder getSSID() {
            this.f7071a.getSSID();
            return this;
        }

        public RequestBuilder getSSIDForce(boolean z) {
            this.f7071a.getSSIDForce(z);
            return this;
        }

        public RequestBuilder getScreenInch() {
            this.f7071a.getScreenInch();
            return this;
        }

        public RequestBuilder getScreenPpi() {
            this.f7071a.getScreenPpi();
            return this;
        }

        public RequestBuilder getScreenSize() {
            this.f7071a.getScreenSize();
            return this;
        }

        public RequestBuilder getSdcardState() {
            return this;
        }

        public RequestBuilder getSecurePch() {
            this.f7071a.getSecurePch();
            return this;
        }

        public RequestBuilder getSerialno() {
            return this;
        }

        public RequestBuilder getSignMD5() {
            this.f7071a.getSignMD5();
            return this;
        }

        public RequestBuilder getSignMD5ForPkg(String str) {
            this.f7071a.getSignMD5ForPkg(str);
            return this;
        }

        public RequestBuilder getSimSerialNumber() {
            return this;
        }

        public RequestBuilder getSizeInfo() {
            this.f7071a.getSizeInfo();
            return this;
        }

        public RequestBuilder getSystemProperties(String str) {
            this.f7071a.getSystemProperties(str);
            return this;
        }

        public RequestBuilder getTTYDriversInfo() {
            this.f7071a.getTTYDriversInfo();
            return this;
        }

        public RequestBuilder getTopActivity() {
            return this;
        }

        public RequestBuilder getUpM() {
            return this;
        }

        public RequestBuilder isHmOs() {
            this.f7071a.isHmOs();
            return this;
        }

        public RequestBuilder isMwpy() {
            this.f7071a.isMwpy();
            return this;
        }

        public RequestBuilder isPackageInstalled(String str) {
            this.f7071a.isPackageInstalled(str);
            return this;
        }

        public RequestBuilder isRooted() {
            this.f7071a.isRooted();
            return this;
        }

        public RequestBuilder isWifiProxy() {
            this.f7071a.isWifiProxy();
            return this;
        }

        public RequestBuilder queryIMEI() {
            return this;
        }

        public RequestBuilder queryIMSI() {
            return this;
        }

        public RequestBuilder queryIntentServices(Intent intent, int i) {
            this.f7071a.queryIntentServices(intent, i);
            return this;
        }

        public void request(final DHResponder dHResponder) {
            this.f7071a.request(new DH.DHResponder() { // from class: com.mob.tools.utils.DH.RequestBuilder.1
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                    dHResponder.onResponse(DHResponse.a(dHResponse));
                }
            });
        }

        public RequestBuilder resolveActivity(Intent intent, int i) {
            this.f7071a.resolveActivity(intent, i);
            return this;
        }

        public RequestBuilder usbEnable() {
            this.f7071a.usbEnable();
            return this;
        }

        public RequestBuilder vpn() {
            this.f7071a.vpn();
            return this;
        }

        private RequestBuilder(Context context) {
            this.f7071a = cn.fly.tools.utils.DH.requester(context);
        }
    }

    public static final class SyncMtd {
        public static String Base64AES(String str, String str2) {
            return Data.Base64AES(str, str2);
        }

        public static boolean checkPermission(String str) {
            return DH.SyncMtd.checkPermission(str);
        }

        public static Object currentActivityThread() {
            return DH.SyncMtd.currentActivityThread();
        }

        public static String getAppLanguage() {
            return DH.SyncMtd.getAppLanguage();
        }

        public static int getAppVersion() {
            return DH.SyncMtd.getAppVersion();
        }

        public static String getAppVersionName() {
            return DH.SyncMtd.getAppVersionName();
        }

        public static Context getApplication() {
            return DH.SyncMtd.getApplication();
        }

        public static String getBrand() {
            return DH.SyncMtd.getBrand();
        }

        public static String getCurrentProcessName() {
            return DH.SyncMtd.getCurrentProcessName();
        }

        public static String getManufacturer() {
            return DH.SyncMtd.getManufacturer();
        }

        public static String getModel() {
            return DH.SyncMtd.getModel();
        }

        public static String getOSCountry() {
            return DH.SyncMtd.getOSCountry();
        }

        public static String getOSLanguage() {
            return DH.SyncMtd.getOSLanguage();
        }

        public static int getOSVersionInt() {
            return DH.SyncMtd.getOSVersionInt();
        }

        public static String getOSVersionName() {
            return DH.SyncMtd.getOSVersionName();
        }

        public static String getPackageName() {
            return DH.SyncMtd.getPackageName();
        }

        public static int getPlatformCode() {
            return 1;
        }

        public static String getSandboxPath() {
            return DH.SyncMtd.getSandboxPath();
        }

        public static String getSystemProperties(String str) {
            return DH.SyncMtd.getSystemProperties(str);
        }

        public static Object getSystemServiceSafe(String str) {
            return DH.SyncMtd.getSystemServiceSafe(str);
        }

        public static String getTimezone() {
            return DH.SyncMtd.getTimezone();
        }

        public static void hideSoftInput(View view) {
            DH.SyncMtd.hideSoftInput(view);
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) {
            return (T) ReflectHelper.invokeInstanceMethodNoThrow(obj, str, null, objArr);
        }

        public static boolean isAut() {
            return DH.SyncMtd.isAut();
        }

        public static boolean isInMainProcess() {
            return DH.SyncMtd.isInMainProcess();
        }

        public static void showSoftInput(View view) {
            DH.SyncMtd.showSoftInput(view);
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
            try {
                return (T) ReflectHelper.invokeInstanceMethod(obj, str, objArr, clsArr);
            } catch (Throwable th) {
                if (!(th instanceof InvocationTargetException)) {
                    if (!(th instanceof PackageManager.NameNotFoundException)) {
                        MobLog.getInstance().d(th);
                        return null;
                    }
                    MobLog.getInstance().d("Exception: " + th.getClass().getName() + ": " + th.getMessage(), new Object[0]);
                    return null;
                }
                String name = th.getClass().getName();
                String message = th.getMessage();
                Throwable cause = th.getCause();
                if (cause != null) {
                    name = cause.getClass().getName();
                    message = cause.getMessage();
                }
                MobLog.getInstance().d("Exception: " + name + ": " + message, new Object[0]);
                return null;
            }
        }
    }

    public static RequestBuilder requester(Context context) {
        return new RequestBuilder(context);
    }

    public static class DHResponse {

        /* renamed from: a, reason: collision with root package name */
        private final DH.DHResponse f7070a;

        public DHResponse() {
            this.f7070a = new DH.DHResponse();
        }

        public static DHResponse a(DH.DHResponse dHResponse) {
            return new DHResponse(dHResponse);
        }

        public boolean checkDebbing() {
            return this.f7070a.checkDebbing();
        }

        public boolean checkNetworkAvailable() {
            return this.f7070a.checkNetworkAvailable();
        }

        public boolean checkPad() {
            return this.f7070a.checkPad();
        }

        public boolean checkUA() {
            return this.f7070a.checkUA();
        }

        public boolean cx() {
            return this.f7070a.cx();
        }

        public boolean debugable() {
            return this.f7070a.debugable();
        }

        public boolean devEnable() {
            return this.f7070a.devEnable();
        }

        public ArrayList<HashMap<String, Object>> getACIfo() {
            return this.f7070a.getACIfo();
        }

        public ApplicationInfo getAInfo() {
            return this.f7070a.getAInfo();
        }

        public ApplicationInfo getAInfoForPkg(int... iArr) {
            return this.f7070a.getAInfoForPkg(iArr);
        }

        public ApplicationInfo getAInfoForPkgForce(int... iArr) {
            return this.f7070a.getAInfoForPkgForce(iArr);
        }

        public HashMap<String, Object> getALLD() {
            return this.f7070a.getALLD();
        }

        public String getAbis() {
            return this.f7070a.getAbis();
        }

        public String getAdvertisingID() {
            return this.f7070a.getAdvertisingID();
        }

        public long getAppLastUpdateTime() {
            return this.f7070a.getAppLastUpdateTime();
        }

        public String getAppName() {
            return this.f7070a.getAppName();
        }

        public String getAppNameForPkg(int... iArr) {
            return this.f7070a.getAppNameForPkg(iArr);
        }

        public String getBaseband() {
            return this.f7070a.getBaseband();
        }

        public long getBdT() {
            return this.f7070a.getBdT();
        }

        public String getBoardFromSysProperty() {
            return this.f7070a.getBoardFromSysProperty();
        }

        public String getBoardPlatform() {
            return this.f7070a.getBoardPlatform();
        }

        public String getBssid() {
            return this.f7070a.getBssid();
        }

        public String getBssidForce(int... iArr) {
            return this.f7070a.getBssidForce(iArr);
        }

        public String getBtM() {
            return this.f7070a.getBtM();
        }

        public String getCInfo() {
            return this.f7070a.getCInfo();
        }

        public Object getCLoc() {
            return this.f7070a.getCLoc();
        }

        public HashMap<String, Object> getCPUInfo() {
            return this.f7070a.getCPUInfo();
        }

        public String getCarrier() {
            return this.f7070a.getCarrier();
        }

        public String getCarrierForce(int... iArr) {
            return this.f7070a.getCarrierForce(iArr);
        }

        public String getCarrierName() {
            return this.f7070a.getCarrierName();
        }

        public String getCarrierNameForce(int... iArr) {
            return this.f7070a.getCarrierNameForce(iArr);
        }

        public String getCarrierNameStrict(int... iArr) {
            return this.f7070a.getCarrierNameStrict(iArr);
        }

        public String getCarrierStrict(int... iArr) {
            return this.f7070a.getCarrierStrict(iArr);
        }

        public String getCgroup() {
            return this.f7070a.getCgroup();
        }

        public HashMap<String, Object> getCurrentWifiInfo() {
            return this.f7070a.getCurrentWifiInfo();
        }

        public String getDM() {
            return this.f7070a.getDM();
        }

        public int getDataNtType() {
            return this.f7070a.getDataNtType();
        }

        public int getDataNtTypeStrict() {
            return this.f7070a.getDataNtTypeStrict();
        }

        public String getDetailNetworkTypeForStatic() {
            return this.f7070a.getDetailNetworkTypeForStatic();
        }

        public String getDeviceData() {
            return this.f7070a.getDeviceData();
        }

        public String getDeviceDataNotAES() {
            return this.f7070a.getDeviceDataNotAES();
        }

        public String getDeviceId() {
            return null;
        }

        public String getDeviceKey() {
            return this.f7070a.getDeviceKey();
        }

        public String getDeviceKeyFromCache(int... iArr) {
            return this.f7070a.getDeviceKeyFromCache(iArr);
        }

        public String getDeviceName() {
            return this.f7070a.getDeviceName();
        }

        public String getDeviceType() {
            return this.f7070a.getDeviceType();
        }

        public String getDrID() {
            return this.f7070a.getDrID();
        }

        public String getFlavor() {
            return this.f7070a.getFlavor();
        }

        public int getGrammaticalGender() {
            return this.f7070a.getGrammaticalGender();
        }

        public int getHmEPMState() {
            return this.f7070a.getHmEPMState();
        }

        public String getHmOsDetailedVer() {
            return this.f7070a.getHmOsDetailedVer();
        }

        public String getHmOsVer() {
            return this.f7070a.getHmOsVer();
        }

        public int getHmPMState() {
            return this.f7070a.getHmPMState();
        }

        public ArrayList<HashMap<String, String>> getIA(int... iArr) {
            return this.f7070a.getIA(iArr);
        }

        public ArrayList<HashMap<String, String>> getIAForce(int... iArr) {
            return this.f7070a.getIAForce(iArr);
        }

        public String getIMEI() {
            return null;
        }

        public String getIMSI() {
            return null;
        }

        public String getIPAddress() {
            return this.f7070a.getIPAddress();
        }

        public String getIPAddressStrict() {
            return this.f7070a.getIPAddressStrict();
        }

        public String getInnerAppLanguage() {
            return this.f7070a.getInnerAppLanguage();
        }

        public long getLATime(int... iArr) {
            return this.f7070a.getLATime(iArr);
        }

        public Location getLocation(int... iArr) {
            return this.f7070a.getLocation(iArr);
        }

        public String getMIUIVersion() {
            return this.f7070a.getMIUIVersion();
        }

        public String getMbcdi() {
            return this.f7070a.getMbcdi();
        }

        public String getMbcdiForce(int... iArr) {
            return this.f7070a.getMbcdiForce(iArr);
        }

        public String getMcdi() {
            return this.f7070a.getMcdi();
        }

        public String getMcdiForce(int... iArr) {
            return this.f7070a.getMcdiForce(iArr);
        }

        public HashMap<String, Long> getMemoryInfo() {
            return this.f7070a.getMemoryInfo();
        }

        public ArrayList<HashMap<String, Object>> getMnbclfo() {
            return this.f7070a.getMnbclfo();
        }

        public Object getMpfo(int... iArr) {
            return this.f7070a.getMpfo(iArr);
        }

        public Object getMpfof(int... iArr) {
            return this.f7070a.getMpfof(iArr);
        }

        public Object getMpfos(int... iArr) {
            return this.f7070a.getMpfos(iArr);
        }

        public HashMap<String, Object> getMwfo() {
            return this.f7070a.getMwfo();
        }

        public HashMap<String, Object> getMwfoForce(int... iArr) {
            return this.f7070a.getMwfoForce(iArr);
        }

        public ArrayList<HashMap<String, Object>> getMwlfo() {
            return this.f7070a.getMwlfo();
        }

        public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
            return this.f7070a.getNeighboringCellInfo();
        }

        public String getNetworkType() {
            return this.f7070a.getNetworkType();
        }

        public String getNetworkTypeForStatic() {
            return this.f7070a.getNetworkTypeForStatic();
        }

        public String getNetworkTypeForce(int... iArr) {
            return this.f7070a.getNetworkTypeForce(iArr);
        }

        public String getNetworkTypeNew() {
            return this.f7070a.getNetworkTypeNew();
        }

        public String getOD() {
            return this.f7070a.getOD();
        }

        public String getODH() {
            return this.f7070a.getODH();
        }

        public PackageInfo getPInfo(int... iArr) {
            return this.f7070a.getPInfo(iArr);
        }

        public PackageInfo getPInfoForce(int... iArr) {
            return this.f7070a.getPInfoForce(iArr);
        }

        public PackageInfo getPInfoStrategy(int... iArr) {
            return this.f7070a.getPInfoStrategy(iArr);
        }

        public List getPosCommForce(int... iArr) {
            return this.f7070a.getPosCommForce(iArr);
        }

        public String getQemuKernel() {
            return this.f7070a.getQemuKernel();
        }

        public ArrayList<HashMap<String, String>> getSA() {
            return this.f7070a.getSA();
        }

        public String getSSID() {
            return this.f7070a.getSSID();
        }

        public String getSSIDForce(int... iArr) {
            return this.f7070a.getSSIDForce(iArr);
        }

        public double getScreenInch() {
            return this.f7070a.getScreenInch();
        }

        public int getScreenPpi() {
            return this.f7070a.getScreenPpi();
        }

        public String getScreenSize() {
            return this.f7070a.getScreenSize();
        }

        public boolean getSdcardState() {
            return false;
        }

        public String getSecurePch() {
            return this.f7070a.getSecurePch();
        }

        public String getSerialno() {
            return null;
        }

        public String getSignMD5() {
            return this.f7070a.getSignMD5();
        }

        public String getSignMD5ForPkg(int... iArr) {
            return this.f7070a.getSignMD5ForPkg(iArr);
        }

        public String getSimSerialNumber() {
            return null;
        }

        public HashMap<String, HashMap<String, Long>> getSizeInfo() {
            return this.f7070a.getSizeInfo();
        }

        public String getSystemProperties(int... iArr) {
            return this.f7070a.getSystemProperties(iArr);
        }

        public ArrayList<ArrayList<String>> getTTYDriversInfo() {
            return this.f7070a.getTTYDriversInfo();
        }

        public Activity getTopActivity() {
            return null;
        }

        public String getUpM() {
            return this.f7070a.getUpM();
        }

        public boolean isHmOs() {
            return this.f7070a.isHmOs();
        }

        public boolean isMwpy() {
            return this.f7070a.isMwpy();
        }

        public boolean isPackageInstalled(int... iArr) {
            return this.f7070a.isPackageInstalled(iArr);
        }

        public boolean isRooted() {
            return this.f7070a.isRooted();
        }

        public boolean isWifiProxy() {
            return this.f7070a.isWifiProxy();
        }

        public String[] queryIMEI() {
            return null;
        }

        public String[] queryIMSI() {
            return null;
        }

        public List<ResolveInfo> queryIntentServices(int... iArr) {
            return this.f7070a.queryIntentServices(iArr);
        }

        public ResolveInfo resolveActivity(int... iArr) {
            return this.f7070a.resolveActivity(iArr);
        }

        public boolean usbEnable() {
            return this.f7070a.usbEnable();
        }

        public boolean vpn() {
            return this.f7070a.vpn();
        }

        private DHResponse(DH.DHResponse dHResponse) {
            this.f7070a = dHResponse;
        }
    }
}
