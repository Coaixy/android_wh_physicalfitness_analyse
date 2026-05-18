package com.zjwh.map.gaode;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.MapsInitializer;
import com.zjwh.sw.map.LocationUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class GaoDeLocationHelper {
    public static final String NOTIFICATION_CHANNEL_NAME = "SWLocation";
    public static final int NOTIFICATION_SERVICE = 123456789;
    private Notification mForNotification;
    private AMapLocationListener mListener;
    private AMapLocationClient mLocationClient = null;
    private NotificationManager notificationManager = null;
    private boolean isCreateChannel = false;

    @SuppressLint({"NewApi"})
    private Notification buildNotification(Context context) {
        if (this.notificationManager == null) {
            this.notificationManager = (NotificationManager) context.getSystemService("notification");
        }
        String packageName = context.getPackageName();
        if (!this.isCreateChannel) {
            NotificationChannel notificationChannel = new NotificationChannel(packageName, NOTIFICATION_CHANNEL_NAME, 3);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(-16776961);
            notificationChannel.setShowBadge(true);
            this.notificationManager.createNotificationChannel(notificationChannel);
            this.isCreateChannel = true;
        }
        Notification.Builder builder = new Notification.Builder(context.getApplicationContext(), packageName);
        builder.setSmallIcon(R.mipmap.small).setContentTitle("运动正在进行中").setContentText("运动数据请在运动世界查看").setWhen(System.currentTimeMillis());
        return builder.build();
    }

    private void initPrivacy(Context context) {
        MapsInitializer.updatePrivacyShow(context, true, true);
        MapsInitializer.updatePrivacyAgree(context, true);
    }

    public void disableBackgroundLocation() {
        this.mLocationClient.disableBackgroundLocation(true);
    }

    public void enableBackgroundLocation(Context context) {
        if (this.mForNotification == null) {
            this.mForNotification = buildNotification(context);
        }
        this.mLocationClient.enableBackgroundLocation(NOTIFICATION_SERVICE, this.mForNotification);
    }

    public void init(final Context context, AMapLocationClientOption aMapLocationClientOption, final AMapLocationListener aMapLocationListener) {
        if (this.mLocationClient == null) {
            initPrivacy(context);
            try {
                this.mLocationClient = new AMapLocationClient(context);
            } catch (Exception e) {
                e.printStackTrace();
                MapLogKt.loge(e.toString());
            }
            this.mLocationClient.setLocationOption(aMapLocationClientOption);
            AMapLocationListener aMapLocationListener2 = new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeLocationHelper.1
                @Override // com.amap.api.location.AMapLocationListener
                public void onLocationChanged(AMapLocation aMapLocation) {
                    String str;
                    if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
                        if (GaoDeLocationHelper.this.mLocationClient == null || !GaoDeLocationHelper.this.mLocationClient.isStarted()) {
                            return;
                        }
                        LocationUtils.setLastLocation(context, aMapLocation.getLatitude(), aMapLocation.getLongitude());
                        AMapLocationListener aMapLocationListener3 = aMapLocationListener;
                        if (aMapLocationListener3 != null) {
                            aMapLocationListener3.onLocationChanged(aMapLocation);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("onLocationChanged: ");
                    if (aMapLocation == null) {
                        str = "is null";
                    } else {
                        str = aMapLocation.getLocationDetail() + " code: " + aMapLocation.getErrorCode();
                    }
                    sb.append(str);
                    MapLogKt.loge(sb.toString());
                }
            };
            this.mListener = aMapLocationListener2;
            this.mLocationClient.setLocationListener(aMapLocationListener2);
        }
        if (this.mLocationClient.isStarted()) {
            return;
        }
        this.mLocationClient.startLocation();
    }

    public void initBackError(final Context context, AMapLocationClientOption aMapLocationClientOption, final AMapLocationListener aMapLocationListener) {
        if (this.mLocationClient == null) {
            initPrivacy(context);
            try {
                this.mLocationClient = new AMapLocationClient(context);
            } catch (Exception e) {
                e.printStackTrace();
                MapLogKt.loge(e.toString());
            }
            this.mLocationClient.setLocationOption(aMapLocationClientOption);
            AMapLocationListener aMapLocationListener2 = new AMapLocationListener() { // from class: com.zjwh.map.gaode.GaoDeLocationHelper.2
                @Override // com.amap.api.location.AMapLocationListener
                public void onLocationChanged(AMapLocation aMapLocation) {
                    String str;
                    if (aMapLocation == null || aMapLocation.getErrorCode() != 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("onLocationChanged: ");
                        if (aMapLocation == null) {
                            str = "is null";
                        } else {
                            str = aMapLocation.getErrorInfo() + " code: " + aMapLocation.getErrorCode();
                        }
                        sb.append(str);
                        MapLogKt.loge(sb.toString());
                    } else if (GaoDeLocationHelper.this.mLocationClient == null || !GaoDeLocationHelper.this.mLocationClient.isStarted()) {
                        return;
                    } else {
                        LocationUtils.setLastLocation(context, aMapLocation.getLatitude(), aMapLocation.getLongitude());
                    }
                    AMapLocationListener aMapLocationListener3 = aMapLocationListener;
                    if (aMapLocationListener3 != null) {
                        aMapLocationListener3.onLocationChanged(aMapLocation);
                    }
                }
            };
            this.mListener = aMapLocationListener2;
            this.mLocationClient.setLocationListener(aMapLocationListener2);
        }
        if (this.mLocationClient.isStarted()) {
            return;
        }
        this.mLocationClient.startLocation();
    }

    public void onDestroy() {
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
            this.mLocationClient.disableBackgroundLocation(true);
            this.mLocationClient.unRegisterLocationListener(this.mListener);
            this.mLocationClient.onDestroy();
            this.mLocationClient = null;
        }
    }

    public void startLocation() {
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.startLocation();
        }
    }

    public void stopLocation() {
        AMapLocationClient aMapLocationClient = this.mLocationClient;
        if (aMapLocationClient != null) {
            aMapLocationClient.stopLocation();
        }
    }
}
