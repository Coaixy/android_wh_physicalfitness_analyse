package com.zjwh.android_wh_physicalfitness.entity.database;

import android.database.Cursor;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

@Table(name = "chat_message")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ChatMessageBean {

    @Column(name = "chatGroup")
    private int chatGroup;

    @Column(name = "fromUid")
    private int fromUid;

    @Column(name = "isRead")
    private boolean isRead;

    @Column(name = "jumpUrl")
    private String jumpUrl;

    @Column(name = "message")
    private String message;

    @Column(isId = true, name = "messageId")
    private String messageId;

    @Column(name = "messageTimestamp")
    private long messageTimestamp;

    @Column(name = "picUrl")
    private String picUrl;

    @Column(name = "subTitle")
    private String subTitle;

    @Column(name = "title")
    private String title;

    @Column(name = "toUid")
    private int toUid;

    @Column(name = "type")
    private int type;

    @Column(name = "uid")
    private int uid;

    public static void deleteMessage(DbManager dbManager, int uid, int chatGroup) throws DbException {
        dbManager.delete(ChatMessageBean.class, WhereBuilder.b("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uid)).and("chatGroup", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(chatGroup)));
    }

    public static int getAllUnReadCount(DbManager dbManager, int uId) throws DbException {
        List findAll = dbManager.selector(ChatMessageBean.class).where("isRead", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).findAll();
        if (findAll == null) {
            return 0;
        }
        return findAll.size();
    }

    public static long getChatLastMessageTime(DbManager dbManager, int uId) throws DbException {
        ChatMessageBean chatMessageBean = (ChatMessageBean) dbManager.selector(ChatMessageBean.class).where("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).orderBy("messageTimestamp", true).findFirst();
        if (chatMessageBean == null) {
            return 0L;
        }
        return chatMessageBean.getMessageTimestamp();
    }

    public static List<ChatMessageBean> getGroupMessage(DbManager dbManager, int chatGroup, int uId, long lastUpdateTimestamp) throws DbException {
        return lastUpdateTimestamp == 0 ? dbManager.selector(ChatMessageBean.class).where("chatGroup", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(chatGroup)).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).orderBy("messageTimestamp", true).limit(20).offset(0).findAll() : dbManager.selector(ChatMessageBean.class).where("chatGroup", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(chatGroup)).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).and("messageTimestamp", "<", Long.valueOf(lastUpdateTimestamp)).orderBy("messageTimestamp", true).limit(20).offset(0).findAll();
    }

    public static synchronized List<ChatMessageBean> getGroupNewMessage(DbManager dbManager, int chatGroup, int uId, long timestamp) throws DbException {
        List<ChatMessageBean> findAll;
        synchronized (ChatMessageBean.class) {
            findAll = dbManager.selector(ChatMessageBean.class).where("chatGroup", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(chatGroup)).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).and("messageTimestamp", ">", Long.valueOf(timestamp)).orderBy("messageTimestamp", true).findAll();
        }
        return findAll;
    }

    public static List<ChatMessageBean> getLastEGroupMessage(DbManager dbManager, int uid) throws DbException {
        ArrayList arrayList = new ArrayList();
        if (dbManager.getTable(ChatMessageBean.class).tableIsExist()) {
            Cursor execQuery = dbManager.execQuery("SELECT * FROM (SELECT * FROM chat_message where uid = " + uid + " ORDER BY messageTimestamp DESC) as tt GROUP BY tt.chatGroup ORDER BY tt.messageTimestamp DESC");
            if (execQuery != null) {
                while (execQuery.moveToNext()) {
                    ChatMessageBean chatMessageBean = new ChatMessageBean();
                    chatMessageBean.setMessage(execQuery.getString(execQuery.getColumnIndex("message")));
                    chatMessageBean.setMessageId(execQuery.getString(execQuery.getColumnIndex("messageId")));
                    chatMessageBean.setFromUid(execQuery.getInt(execQuery.getColumnIndex("fromUid")));
                    chatMessageBean.setToUid(execQuery.getInt(execQuery.getColumnIndex("toUid")));
                    chatMessageBean.setMessageTimestamp(execQuery.getLong(execQuery.getColumnIndex("messageTimestamp")));
                    chatMessageBean.setUid(execQuery.getInt(execQuery.getColumnIndex("uid")));
                    chatMessageBean.setChatGroup(execQuery.getInt(execQuery.getColumnIndex("chatGroup")));
                    boolean z = true;
                    if (execQuery.getInt(execQuery.getColumnIndex("isRead")) != 1) {
                        z = false;
                    }
                    chatMessageBean.setRead(z);
                    chatMessageBean.setJumpUrl(execQuery.getString(execQuery.getColumnIndex("jumpUrl")));
                    chatMessageBean.setPicUrl(execQuery.getString(execQuery.getColumnIndex("picUrl")));
                    chatMessageBean.setType(execQuery.getInt(execQuery.getColumnIndex("type")));
                    chatMessageBean.setTitle(execQuery.getString(execQuery.getColumnIndex("title")));
                    arrayList.add(chatMessageBean);
                }
                execQuery.close();
            }
        }
        return arrayList;
    }

    public static void updateGroupAllRed2(DbManager dbManager, int chatGroup, int uId) throws DbException {
        List findAll = dbManager.selector(ChatMessageBean.class).where("chatGroup", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(chatGroup)).where("isRead", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE).and("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uId)).findAll();
        Iterator it = findAll.iterator();
        while (it.hasNext()) {
            ((ChatMessageBean) it.next()).setRead(true);
        }
        dbManager.saveOrUpdate(findAll);
    }

    public static void updateGroupLastRed(DbManager dbManager, int chatGroup, int uId) throws DbException {
        updateGroupAllRed2(dbManager, chatGroup, uId);
    }

    public int getChatGroup() {
        return this.chatGroup;
    }

    public int getFromUid() {
        return this.fromUid;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public long getMessageTimestamp() {
        return this.messageTimestamp;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToUid() {
        return this.toUid;
    }

    public int getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public void setChatGroup(int chatGroup) {
        this.chatGroup = chatGroup;
    }

    public void setFromUid(int fromUid) {
        this.fromUid = fromUid;
    }

    public void setJumpUrl(String jumpUrl) {
        this.jumpUrl = jumpUrl;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setMessageTimestamp(long messageTimestamp) {
        this.messageTimestamp = messageTimestamp;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    public void setRead(boolean read) {
        this.isRead = read;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setToUid(int toUid) {
        this.toUid = toUid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String toString() {
        return "ChatMessageBean{messageId='" + this.messageId + "', message='" + this.message + "', fromUid=" + this.fromUid + ", toUid=" + this.toUid + ", messageTimestamp=" + this.messageTimestamp + ", uid=" + this.uid + ", chatGroup=" + this.chatGroup + ", isRead=" + this.isRead + ", type=" + this.type + ", jumpUrl='" + this.jumpUrl + "', picUrl='" + this.picUrl + "', title='" + this.title + "', subTitle='" + this.subTitle + "'}";
    }
}
