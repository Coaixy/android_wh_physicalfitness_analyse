package com.yfanads.android.adx.core.impl;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yfanads.android.adx.AdxSdkConfig;
import com.yfanads.android.adx.CustomController;
import com.yfanads.android.adx.core.model.PrivateData;
import com.yfanads.android.adx.service.c;
import com.yfanads.android.libs.utils.DeviceUtils;
import com.yfanads.android.model.YFAdsPhone;
import com.yfanads.android.utils.YFLog;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class g implements PrivateData {
    public g(AdxSdkConfig adxSdkConfig) {
        com.yfanads.android.adx.service.c.a().a(com.yfanads.android.adx.service.d.a(), adxSdkConfig);
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String country() {
        return c.a.f12505a.f12504a;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceAdid() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        if (b == null || !b.canUseAndroidId()) {
            return "";
        }
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        if (!TextUtils.isEmpty(cVar.v)) {
            return cVar.v;
        }
        String string = Settings.System.getString(context.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        cVar.v = string;
        return string == null ? "" : string;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final int deviceApiLevel() {
        return c.a.f12505a.j;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceAppStoreVer() {
        return c.a.f12505a.A;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceBatteryLevel() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceBootMark() {
        return c.a.f12505a.n;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceBrand() {
        return c.a.f12505a.h;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceCarrier() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        if (b == null || !b.canUsePhoneState()) {
            return "";
        }
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        cVar.getClass();
        if (!com.yfanads.android.adx.utils.b.a(context, "android.permission.READ_PHONE_STATE")) {
            com.yfanads.android.adx.utils.a.d("carrier has no READ_PHONE_STATE");
            return "";
        }
        if (TextUtils.isEmpty(cVar.u)) {
            try {
                cVar.u = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            } catch (Exception e) {
                YFLog.error("getCarrier fail " + e.getMessage());
            }
        }
        String str = cVar.u;
        return str == null ? "" : str;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceDensity() {
        return String.valueOf(c.a.f12505a.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.yfanads.android.adx.core.model.PrivateData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String[] deviceGeo() {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.core.impl.g.deviceGeo():java.lang.String[]");
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceHeight() {
        return String.valueOf(c.a.f12505a.d);
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceHmsCore() {
        return c.a.f12505a.z;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceId() {
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        if (!TextUtils.isEmpty(cVar.x)) {
            return cVar.x;
        }
        String clientId = DeviceUtils.getClientId();
        cVar.x = clientId;
        return clientId;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceImei() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        return b != null ? b.canUsePhoneState() ? c.a.f12505a.a(com.yfanads.android.adx.service.d.b) : b.devImei() != null ? b.devImei() : "" : "";
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceImsi() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        return (b == null || !b.canUsePhoneState()) ? "" : c.a.f12505a.b(com.yfanads.android.adx.service.d.b);
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceMac() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        if (b == null || !b.canUseMacAddress()) {
            return "";
        }
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        cVar.getClass();
        if (!com.yfanads.android.adx.utils.b.a(context, com.kuaishou.weapon.p0.g.d)) {
            com.yfanads.android.adx.utils.a.d("mac has no ACCESS_WIFI_STATE");
            return "";
        }
        if (TextUtils.isEmpty(cVar.r)) {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
            if (wifiManager.getConnectionInfo() != null) {
                cVar.r = wifiManager.getConnectionInfo().getMacAddress();
            }
        }
        String str = cVar.r;
        return str == null ? "" : str;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceModel() {
        return c.a.f12505a.i;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceNetwork() {
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        cVar.getClass();
        return String.valueOf(com.yfanads.android.adx.service.c.c(context));
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceOaid() {
        return YFAdsPhone.getInstance().getDeviceId();
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceOrientation() {
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        cVar.getClass();
        int i = context.getResources().getConfiguration().orientation;
        return String.valueOf(i != 2 ? i == 1 ? 0 : -1 : 1);
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String devicePpi() {
        return String.valueOf(c.a.f12505a.g);
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceRoomVersion() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceSsid() {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        CustomController b = com.yfanads.android.adx.service.d.b();
        if (b == null || !b.canUseMacAddress()) {
            return "";
        }
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        cVar.getClass();
        if (!com.yfanads.android.adx.utils.b.a(context, com.kuaishou.weapon.p0.g.d)) {
            com.yfanads.android.adx.utils.a.d("ssid has no ACCESS_WIFI_STATE");
            return "";
        }
        if (TextUtils.isEmpty(cVar.w) && (wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)) != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
            String ssid = connectionInfo.getSSID();
            if (ssid.length() > 2 && ssid.charAt(0) == '\"' && ssid.charAt(ssid.length() - 1) == '\"') {
                cVar.w = ssid.substring(1, ssid.length() - 1);
            }
        }
        String str = cVar.w;
        return str == null ? "" : str;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceSysInit() {
        return c.a.f12505a.l;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceSysUpdate() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceSyscmpTime() {
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceTypeOS() {
        return c.a.f12505a.k;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceUA() {
        c.a.f12505a.getClass();
        return TextUtils.isEmpty(DeviceUtils.getUA()) ? com.yfanads.android.adx.service.c.H : DeviceUtils.getUA();
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceUpdateMark() {
        return c.a.f12505a.o;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceWidth() {
        return String.valueOf(c.a.f12505a.c);
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String deviceWifiMac() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        if (b == null || !b.canUseMacAddress()) {
            return "";
        }
        com.yfanads.android.adx.service.c cVar = c.a.f12505a;
        Context context = com.yfanads.android.adx.service.d.b;
        cVar.getClass();
        if (!com.yfanads.android.adx.utils.b.a(context, com.kuaishou.weapon.p0.g.d)) {
            com.yfanads.android.adx.utils.a.d("mac has no ACCESS_WIFI_STATE");
            return "";
        }
        if (TextUtils.isEmpty(cVar.r)) {
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
            if (wifiManager.getConnectionInfo() != null) {
                cVar.r = wifiManager.getConnectionInfo().getMacAddress();
            }
        }
        String str = cVar.r;
        return str == null ? "" : str;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String getClientTime() {
        try {
            return new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSSZ").format(new Date());
        } catch (Exception e) {
            com.yfanads.android.adx.components.base.e.a(e, new StringBuilder("getClientTime "));
            return "";
        }
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final long getDeviceAvailableDiskSize() {
        return c.a.f12505a.E;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final long getDeviceAvailableMemorySize() {
        return c.a.f12505a.G;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String getDeviceBootTime() {
        return c.a.f12505a.m;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final long getDeviceDiskSize() {
        return c.a.f12505a.D;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final long getDeviceMemorySize() {
        return c.a.f12505a.F;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String getDeviceScreenSize() {
        return c.a.f12505a.C;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String getSDKVersion() {
        return c.a.f12505a.p;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String installedApp() {
        CustomController b = com.yfanads.android.adx.service.d.b();
        if (b != null && b.canUseAppList()) {
            c.a.f12505a.getClass();
        }
        return "";
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final String language() {
        return c.a.f12505a.b;
    }

    @Override // com.yfanads.android.adx.core.model.PrivateData
    public final boolean supportWX() {
        return c.a.f12505a.B;
    }
}
