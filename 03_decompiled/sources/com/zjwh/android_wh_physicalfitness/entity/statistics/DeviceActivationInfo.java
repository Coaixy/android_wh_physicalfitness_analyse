package com.zjwh.android_wh_physicalfitness.entity.statistics;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DeviceActivationInfo {
    public String channel;
    public String device_model;
    public String imei;
    public String imsi;
    public String mac_address;
    public String os_version;

    public DeviceActivationInfo(String device_model, String os_version, String mac_address, String imei, String imsi, String channel) {
        this.device_model = device_model;
        this.os_version = os_version;
        this.mac_address = mac_address;
        this.imei = imei;
        this.imsi = imsi;
        this.channel = channel;
    }

    public String toString() {
        return "DeviceActivationInfo{device_model='" + this.device_model + "', os_version='" + this.os_version + "', mac_address='" + this.mac_address + "', imei='" + this.imei + "', imsi='" + this.imsi + "', channel='" + this.channel + "'}";
    }

    public DeviceActivationInfo(String device_model, String os_version, String imei, String channel) {
        this.device_model = device_model;
        this.os_version = os_version;
        this.imei = imei;
        this.channel = channel;
    }

    public DeviceActivationInfo() {
    }
}
