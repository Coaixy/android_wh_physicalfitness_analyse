package com.zjwh.android_wh_physicalfitness.entity.request;

import com.zjwh.android_wh_physicalfitness.entity.database.BluetoothDeviceBean;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BluetoothUploadInfoItem {
    private long end;
    private List<BluetoothDeviceBean> json;
    private long recordId;
    private long start;
    private String uuid;

    public BluetoothUploadInfoItem() {
    }

    public long getEnd() {
        return this.end;
    }

    public List<BluetoothDeviceBean> getJson() {
        return this.json;
    }

    public long getRecordId() {
        return this.recordId;
    }

    public long getStart() {
        return this.start;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setEnd(long end) {
        this.end = end;
    }

    public void setJson(List<BluetoothDeviceBean> json) {
        this.json = json;
    }

    public void setRecordId(long recordId) {
        this.recordId = recordId;
    }

    public void setStart(long start) {
        this.start = start;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String toString() {
        return "BluetoothUploadInfoItem{end=" + this.end + ", start=" + this.start + ", recordId=" + this.recordId + ", uuid='" + this.uuid + "', json=" + this.json + '}';
    }

    public BluetoothUploadInfoItem(long end, long start, long recordId, String uuid, List<BluetoothDeviceBean> json) {
        this.end = end;
        this.start = start;
        this.recordId = recordId;
        this.uuid = uuid;
        this.json = json;
    }
}
