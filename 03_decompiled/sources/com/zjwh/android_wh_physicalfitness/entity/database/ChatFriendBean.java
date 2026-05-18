package com.zjwh.android_wh_physicalfitness.entity.database;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.db.table.DbModel;
import org.xutils.ex.DbException;

@Table(name = "chat_friend")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChatFriendBean implements Parcelable {
    public static final Parcelable.Creator<ChatFriendBean> CREATOR = new Parcelable.Creator<ChatFriendBean>() { // from class: com.zjwh.android_wh_physicalfitness.entity.database.ChatFriendBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatFriendBean createFromParcel(Parcel source) {
            return new ChatFriendBean(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChatFriendBean[] newArray(int size) {
            return new ChatFriendBean[size];
        }
    };
    public static final int SECRETARY_UID = 217661;

    @Column(name = "avatarUrl")
    private String avatarUrl;

    @Column(name = "forbidden")
    private int forbidden;

    @SerializedName("uid")
    @Column(name = "friendUId")
    private int friendUId;

    @Column(name = CommonConstant.KEY_GENDER)
    private int gender;

    @Column(isId = true, name = "id")
    private String id;

    @Column(name = "interestStatus")
    private int interestStatus;

    @Column(name = "myselfUId")
    private int myselfUId;

    @Column(name = "name")
    private String name;

    @Column(name = "updateTimestamp")
    private long updateTimestamp;

    public ChatFriendBean() {
    }

    public static void deleteMessage(DbManager dbManager, int uid, int friendUId) throws DbException {
        dbManager.delete(ChatFriendBean.class, WhereBuilder.b("myselfUId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uid)).and("friendUId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(friendUId)));
    }

    public static ChatFriendBean getChatFriendBean(DbManager dbManager, int uid, int friendUId) throws DbException {
        return (ChatFriendBean) dbManager.selector(ChatFriendBean.class).where("myselfUId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uid)).and("friendUId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(friendUId)).findFirst();
    }

    public static List<Integer> getChatFriendUIds(DbManager dbManager, int uid) throws DbException {
        ArrayList arrayList = new ArrayList();
        List<DbModel> findAll = dbManager.selector(ChatFriendBean.class).select("friendUId").where("myselfUId", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uid)).findAll();
        if (findAll != null) {
            Iterator<DbModel> it = findAll.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getInt("friendUId")));
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public int getForbidden() {
        return this.forbidden;
    }

    public int getFriendUId() {
        return this.friendUId;
    }

    public int getGender() {
        return this.gender;
    }

    public String getId() {
        return this.id;
    }

    public int getInterestStatus() {
        return this.interestStatus;
    }

    public int getMyselfUId() {
        return this.myselfUId;
    }

    public String getName() {
        return this.friendUId == 217661 ? "小秘书" : this.name;
    }

    public long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public void setForbidden(int forbidden) {
        this.forbidden = forbidden;
    }

    public void setFriendUId(int friendUId) {
        this.friendUId = friendUId;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setInterestStatus(int interestStatus) {
        this.interestStatus = interestStatus;
    }

    public void setMyselfUId(int myselfUId) {
        this.myselfUId = myselfUId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUpdateTimestamp(long updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
    }

    public String toString() {
        return "ChatFriendBean{id='" + this.id + "', avatarUrl='" + this.avatarUrl + "', gender=" + this.gender + ", interestStatus=" + this.interestStatus + ", name='" + this.name + "', friendUId=" + this.friendUId + ", updateTimestamp=" + this.updateTimestamp + ", myselfUId=" + this.myselfUId + ", forbidden=" + this.forbidden + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.id);
        dest.writeString(this.avatarUrl);
        dest.writeInt(this.gender);
        dest.writeInt(this.interestStatus);
        dest.writeString(this.name);
        dest.writeInt(this.myselfUId);
        dest.writeLong(this.updateTimestamp);
        dest.writeInt(this.friendUId);
        dest.writeInt(this.forbidden);
    }

    public ChatFriendBean(Parcel in) {
        this.id = in.readString();
        this.avatarUrl = in.readString();
        this.gender = in.readInt();
        this.interestStatus = in.readInt();
        this.name = in.readString();
        this.myselfUId = in.readInt();
        this.updateTimestamp = in.readLong();
        this.friendUId = in.readInt();
        this.forbidden = in.readInt();
    }
}
