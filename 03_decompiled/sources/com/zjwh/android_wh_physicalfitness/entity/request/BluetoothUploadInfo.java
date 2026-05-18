package com.zjwh.android_wh_physicalfitness.entity.request;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BluetoothUploadInfo {
    private List<BluetoothUploadInfoItem> data;

    public BluetoothUploadInfo(List<BluetoothUploadInfoItem> data) {
        this.data = data;
    }

    public List<BluetoothUploadInfoItem> getData() {
        return this.data;
    }

    public void setData(List<BluetoothUploadInfoItem> data) {
        this.data = data;
    }

    public String toString() {
        return "BluetoothUploadInfo{data=" + this.data + '}';
    }
}
