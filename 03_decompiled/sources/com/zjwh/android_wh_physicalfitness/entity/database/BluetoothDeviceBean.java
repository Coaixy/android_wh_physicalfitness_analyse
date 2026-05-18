package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.framework.common.ContainerUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.ArrayList;
import java.util.List;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

@Table(name = "bluetoothDevice")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BluetoothDeviceBean {

    @Column(name = "deviceId")
    private int deviceId;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "recordId")
    private long recordId;

    @Column(name = "timestamp")
    private long timestamp;

    public BluetoothDeviceBean() {
    }

    public static void cleanOldData(long endTime, long recordId) throws DbException {
        Utils.getDb().delete(BluetoothDeviceBean.class, WhereBuilder.b("recordId", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(recordId)).and("timestamp", "<", Long.valueOf(endTime)));
    }

    public static List<BluetoothDeviceBean> getList(long startTime, long endTime, long recordId) throws DbException {
        List<BluetoothDeviceBean> findAll = Utils.getDb().selector(BluetoothDeviceBean.class).where("timestamp", ">", Long.valueOf(startTime)).and("timestamp", "<", Long.valueOf(endTime)).and("recordId", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(recordId)).findAll();
        return findAll == null ? new ArrayList() : findAll;
    }

    public int getDeviceId() {
        return this.deviceId;
    }

    public int getId() {
        return this.id;
    }

    public long getRecordId() {
        return this.recordId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRecordId(long recordId) {
        this.recordId = recordId;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String toString() {
        return "BluetoothDeviceBean{id=" + this.id + ", deviceId=" + this.deviceId + ", timestamp=" + this.timestamp + ", recordId=" + this.recordId + '}';
    }

    public BluetoothDeviceBean(int deviceId, long timestamp, long recordId) {
        this.deviceId = deviceId;
        this.timestamp = timestamp;
        this.recordId = recordId;
    }
}
