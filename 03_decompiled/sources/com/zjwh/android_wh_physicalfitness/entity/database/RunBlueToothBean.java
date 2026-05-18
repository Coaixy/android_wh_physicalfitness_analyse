package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.framework.common.ContainerUtils;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.db.table.DbModel;
import org.xutils.ex.DbException;

@Table(name = "runBluetooth")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class RunBlueToothBean {

    @Column(name = CacheDataUtils.DEVICE_KEY_DEVICE_NAME)
    private String deviceName;

    @Column(name = "encryptMsg")
    private String encryptMsg;

    @Column(name = "flag")
    private long flag;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "uploadStatus")
    private int uploadStatus;

    public RunBlueToothBean() {
    }

    public static void deleteMsg(DbManager dbManager, long timeStamp) {
        try {
            dbManager.delete(RunBlueToothBean.class, WhereBuilder.b("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timeStamp)));
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    public static List<String> getDeviceName(DbManager dbManager, long timeStamp) throws DbException {
        ArrayList arrayList = new ArrayList();
        List<DbModel> findAll = dbManager.selector(RunBlueToothBean.class).select(CacheDataUtils.DEVICE_KEY_DEVICE_NAME).where("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timeStamp)).findAll();
        if (findAll != null) {
            Iterator<DbModel> it = findAll.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getString(CacheDataUtils.DEVICE_KEY_DEVICE_NAME));
            }
        }
        return arrayList;
    }

    public static List<String> getUploadMsgByType(DbManager dbManager, long timeStamp, int type) throws DbException {
        ArrayList arrayList = new ArrayList();
        List<DbModel> findAll = dbManager.selector(RunBlueToothBean.class).select("encryptMsg").where("uploadStatus", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(type)).and("flag", ContainerUtils.KEY_VALUE_DELIMITER, Long.valueOf(timeStamp)).findAll();
        if (findAll != null) {
            Iterator<DbModel> it = findAll.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getString("encryptMsg"));
            }
        }
        return arrayList;
    }

    public String getDevoceName() {
        return this.deviceName;
    }

    public String getEncryptMsg() {
        return this.encryptMsg;
    }

    public long getFlag() {
        return this.flag;
    }

    public int getId() {
        return this.id;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public void setDevoceName(String devoceName) {
        this.deviceName = devoceName;
    }

    public void setEncryptMsg(String encryptMsg) {
        this.encryptMsg = encryptMsg;
    }

    public void setFlag(long flag) {
        this.flag = flag;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUploadStatus(int uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    public String toString() {
        return "RunBlueToothBean{id=" + this.id + ", encryptMsg='" + this.encryptMsg + "', uploadStatus=" + this.uploadStatus + ", flag=" + this.flag + ", deviceName='" + this.deviceName + "'}";
    }

    public RunBlueToothBean(String encryptMsg, int uploadStatus, long flag, String deviceName) {
        this.encryptMsg = encryptMsg;
        this.uploadStatus = uploadStatus;
        this.flag = flag;
        this.deviceName = deviceName;
    }
}
