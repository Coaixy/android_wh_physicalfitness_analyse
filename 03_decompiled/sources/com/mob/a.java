package com.mob;

import android.content.pm.PackageInfo;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import cn.fly.FlyCustomController;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends FlyCustomController {

    /* renamed from: a, reason: collision with root package name */
    private final MobCustomController f7020a;

    private a(MobCustomController mobCustomController) {
        this.f7020a = mobCustomController;
    }

    public static a a(MobCustomController mobCustomController) {
        if (mobCustomController == null) {
            return null;
        }
        return new a(mobCustomController);
    }

    @Override // cn.fly.FlyCustomController
    public int getActiveSubscriptionInfoCount() {
        return this.f7020a.getActiveSubscriptionInfoCount();
    }

    @Override // cn.fly.FlyCustomController
    public List<SubscriptionInfo> getActiveSubscriptionInfoList() {
        return this.f7020a.getActiveSubscriptionInfoList();
    }

    @Override // cn.fly.FlyCustomController
    public String getAdvertisingId() {
        return this.f7020a.getAdvertisingId();
    }

    @Override // cn.fly.FlyCustomController
    public List<CellInfo> getAllCellInfo() {
        return this.f7020a.getAllCellInfo();
    }

    @Override // cn.fly.FlyCustomController
    public String getAndroidId() {
        return this.f7020a.getAndroidId();
    }

    @Override // cn.fly.FlyCustomController
    public String getCellIpv4() {
        return this.f7020a.getCellIpv4();
    }

    @Override // cn.fly.FlyCustomController
    public String getCellIpv6() {
        return this.f7020a.getCellIpv6();
    }

    @Override // cn.fly.FlyCustomController
    public CellLocation getCellLocation() {
        return this.f7020a.getCellLocation();
    }

    @Override // cn.fly.FlyCustomController
    public WifiInfo getConnectionInfo() {
        return this.f7020a.getConnectionInfo();
    }

    @Override // cn.fly.FlyCustomController
    public String getIpAddress() {
        return this.f7020a.getIpAddress();
    }

    @Override // cn.fly.FlyCustomController
    public Location getLocation() {
        return this.f7020a.getLocation();
    }

    @Override // cn.fly.FlyCustomController
    public List<NeighboringCellInfo> getNeighboringCellInfo() {
        return this.f7020a.getNeighboringCellInfo();
    }

    @Override // cn.fly.FlyCustomController
    @Deprecated
    public int getNetworkType() {
        return this.f7020a.getNetworkType();
    }

    @Override // cn.fly.FlyCustomController
    public String getOaid() {
        return this.f7020a.getOaid();
    }

    @Override // cn.fly.FlyCustomController
    public List<PackageInfo> getPackageInfos() {
        return this.f7020a.getPackageInfos();
    }

    @Override // cn.fly.FlyCustomController
    @Deprecated
    public ServiceState getServiceState() {
        return this.f7020a.getServiceState();
    }

    @Override // cn.fly.FlyCustomController
    public String getSimOperator() {
        return this.f7020a.getSimOperator();
    }

    @Override // cn.fly.FlyCustomController
    public String getSimOperatorName() {
        return this.f7020a.getSimOperatorName();
    }

    @Override // cn.fly.FlyCustomController
    public List<ScanResult> getWifiScanResults() {
        return this.f7020a.getWifiScanResults();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isAdvertisingIdEnable() {
        return this.f7020a.isAdvertisingIdEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isAndroidIdEnable() {
        return this.f7020a.isAndroidIdEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isAppListDataEnable() {
        return this.f7020a.isAppListDataEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isCellLocationDataEnable() {
        return this.f7020a.isCellLocationDataEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isConfigEnable() {
        return this.f7020a.isConfigEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isDREnable() {
        return this.f7020a.isDREnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isIpAddressEnable() {
        return this.f7020a.isIpAddressEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isLocationDataEnable() {
        return this.f7020a.isLocationDataEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isOaidEnable() {
        return this.f7020a.isOaidEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isPhoneStateDataEnable() {
        return this.f7020a.isPhoneStateDataEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isSocietyPlatformDataEnable() {
        return this.f7020a.isSocietyPlatformDataEnable();
    }

    @Override // cn.fly.FlyCustomController
    public boolean isWifiDataEnable() {
        return this.f7020a.isWifiDataEnable();
    }
}
