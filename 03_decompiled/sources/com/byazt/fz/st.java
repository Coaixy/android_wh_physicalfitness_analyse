package com.byazt.fz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface st {
    String getAndroidId();

    String getAppLogDid();

    String getBoot();

    String getBuildSerial();

    String getCarrierName();

    String getCompilingTime();

    int getConnType();

    String getDeviceModel();

    String getDeviceName();

    int getDeviceType(boolean z);

    String getDisplayDensity();

    String getIP();

    String getImei(Boolean bool);

    String getImsi(Boolean bool);

    String getIpv6();

    String getLanguage();

    String getLocalLanguage();

    l getLocation();

    String getMacAddress(Boolean bool);

    String getMcc();

    String getMnc();

    String[] getNewIpAddrs(boolean z);

    String getOAID(boolean z);

    int getOs();

    String getOsVersion();

    String getRom();

    String getSSID(Boolean bool);

    String getTimeZone();

    int getTimeZoneInt();

    String getTotalMem();

    String getTotalSpace();

    String getUUId();

    String getUserAgent();

    String getVendor();

    String getWebViewUA();

    String getWifiMac(Boolean bool);
}
