package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.ex.DbException;

@Table(name = "music_history")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MusicHistoryBean {

    @Column(name = "albumCount")
    private long albumCount;

    @Column(autoGen = false, isId = true, name = "albumId")
    private long albumId;

    @Column(name = "albumImageUrl")
    private String albumImageUrl;

    @Column(name = "albumName")
    private String albumName;

    @Column(name = "isPaid")
    private boolean isPaid;

    @Column(name = "nickName")
    private String nickName;

    @Column(name = "uid")
    private int uid;

    @Column(name = "updateTimestamp")
    private long updateTimestamp;

    public MusicHistoryBean() {
    }

    public static List<MusicHistoryBean> getMusicHistory(DbManager dbManager, int uId, int pageNum) throws DbException {
        return dbManager.selector(MusicHistoryBean.class).where("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).limit(20).offset((pageNum - 1) * 20).orderBy("updateTimestamp", true).findAll();
    }

    public long getAlbumCount() {
        return this.albumCount;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public String getAlbumImageUrl() {
        return this.albumImageUrl;
    }

    public String getAlbumName() {
        return this.albumName;
    }

    public String getNickName() {
        return this.nickName;
    }

    public int getUid() {
        return this.uid;
    }

    public long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public boolean isPaid() {
        return this.isPaid;
    }

    public void setAlbumCount(long albumCount) {
        this.albumCount = albumCount;
    }

    public void setAlbumId(long albumId) {
        this.albumId = albumId;
    }

    public void setAlbumImageUrl(String albumImageUrl) {
        this.albumImageUrl = albumImageUrl;
    }

    public void setAlbumName(String albumName) {
        this.albumName = albumName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public void setPaid(boolean paid) {
        this.isPaid = paid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUpdateTimestamp(long updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
    }

    public String toString() {
        return "MusicHistoryBean{albumId=" + this.albumId + ", uid=" + this.uid + ", albumImageUrl='" + this.albumImageUrl + "', albumName='" + this.albumName + "', albumCount=" + this.albumCount + ", nickName='" + this.nickName + "', isPaid=" + this.isPaid + ", updateTimestamp=" + this.updateTimestamp + '}';
    }

    public MusicHistoryBean(long albumId, int uid, String albumImageUrl, String albumName, long albumCount, String nickName, boolean isPaid, long updateTimestamp) {
        this.albumId = albumId;
        this.uid = uid;
        this.albumImageUrl = albumImageUrl;
        this.albumName = albumName;
        this.albumCount = albumCount;
        this.nickName = nickName;
        this.isPaid = isPaid;
        this.updateTimestamp = updateTimestamp;
    }
}
