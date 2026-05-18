package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.framework.common.ContainerUtils;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.ex.DbException;

@Table(name = "bluetoothSign")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BluetoothSignBean {

    @Column(name = "lastUploadTime")
    private long lastUploadTime;

    @Column(autoGen = false, isId = true, name = "recordId")
    private long recordId;

    @Column(name = "validTime")
    private long validTime;

    public static BluetoothSignBean getBean(long recordId) throws DbException {
        return (BluetoothSignBean) Utils.getDb().selector(BluetoothSignBean.class).where("recordId", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(recordId)).findFirst();
    }

    public long getLastUploadTime() {
        return this.lastUploadTime;
    }

    public long getRecordId() {
        return this.recordId;
    }

    public long getValidTime() {
        return this.validTime;
    }

    public void setLastUploadTime(long lastUploadTime) {
        this.lastUploadTime = lastUploadTime;
    }

    public void setRecordId(long recordId) {
        this.recordId = recordId;
    }

    public void setValidTime(long validTime) {
        this.validTime = validTime;
    }

    public String toString() {
        return "BluetoothSignBean{recordId=" + this.recordId + ", validTime=" + this.validTime + ", lastUploadTime=" + this.lastUploadTime + '}';
    }
}
