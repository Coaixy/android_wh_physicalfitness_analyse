package com.zjwh.android_wh_physicalfitness.entity.database;

import com.huawei.hms.framework.common.ContainerUtils;
import com.zjwh.android_wh_physicalfitness.entity.message.MessageNewsBean;
import com.zjwh.android_wh_physicalfitness.utils.SafeAsyncTask;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xutils.DbManager;
import org.xutils.common.util.KeyValue;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

@Table(name = "communityNews")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class CommunityNewsBean {
    public static final int TYPE_ARTICLE = 1;
    public static final int TYPE_SURVEY = 3;
    public static final int TYPE_TOPIC = 2;

    @Column(name = "businessId")
    private int businessId;

    @Column(name = "businessType")
    private int businessType;

    @Column(name = "createTime")
    private long createTime;

    @Column(isId = true, name = "id")
    private int id;

    @Column(name = "isDetailRead")
    private boolean isDetailRead;

    @Column(name = "isNewsRead")
    private boolean isNewsRead;

    @Column(name = "uid")
    private int uid;

    public CommunityNewsBean() {
    }

    public static void deleteOrAddNews(final DbManager dbManager, final int uid, final MessageNewsBean bean) {
    }

    public static List<CommunityNewsBean> getLocalNews(DbManager dbManager, int uid, int businessType) throws DbException {
        List<CommunityNewsBean> findAll = dbManager.selector(CommunityNewsBean.class).where("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uid)).and("businessType", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(businessType)).orderBy("id", true).findAll();
        return findAll == null ? new ArrayList() : findAll;
    }

    private static int getNewMessageCount(final DbManager dbManager, final int uid, final String ids, final int type) throws DbException {
        List<CommunityNewsBean> localNews = getLocalNews(dbManager, uid, type);
        String[] split = ids.split(",");
        int i = 0;
        for (CommunityNewsBean communityNewsBean : localNews) {
            int i2 = 0;
            for (String str : split) {
                if (communityNewsBean.getBusinessId() == Integer.parseInt(str)) {
                    break;
                }
                i2++;
            }
            if (i2 == split.length) {
                Log.d("TAG", "getNewLocalNews call: " + communityNewsBean.getBusinessId());
                dbManager.delete(communityNewsBean);
            } else if (!communityNewsBean.isNewsRead) {
                i++;
            }
        }
        int i3 = i;
        for (String str2 : split) {
            Iterator<CommunityNewsBean> it = localNews.iterator();
            int i4 = 0;
            while (it.hasNext() && it.next().getBusinessId() != Integer.parseInt(str2)) {
                i4++;
            }
            if (i4 == localNews.size()) {
                dbManager.saveBindingId(new CommunityNewsBean(Integer.parseInt(str2), uid, type, System.currentTimeMillis()));
                i3++;
            }
        }
        return i3;
    }

    public static void updateLocalNews(final DbManager dbManager, final int uid) {
        new SafeAsyncTask<Void>() { // from class: com.zjwh.android_wh_physicalfitness.entity.database.CommunityNewsBean.1
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                DbManager.this.update(CommunityNewsBean.class, WhereBuilder.b("uid", ContainerUtils.KEY_VALUE_DELIMITER, Integer.valueOf(uid)).and("isNewsRead", ContainerUtils.KEY_VALUE_DELIMITER, Boolean.FALSE), new KeyValue("isNewsRead", Boolean.TRUE));
                return null;
            }
        }.execute();
    }

    public int getBusinessId() {
        return this.businessId;
    }

    public int getBusinessType() {
        return this.businessType;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getId() {
        return this.id;
    }

    public int getUid() {
        return this.uid;
    }

    public boolean isDetailRead() {
        return this.isDetailRead;
    }

    public boolean isNewsRead() {
        return this.isNewsRead;
    }

    public void setBusinessId(int businessId) {
        this.businessId = businessId;
    }

    public void setBusinessType(int businessType) {
        this.businessType = businessType;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDetailRead(boolean detailRead) {
        this.isDetailRead = detailRead;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNewsRead(boolean newsRead) {
        this.isNewsRead = newsRead;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String toString() {
        return "CommunityNewsBean{id=" + this.id + ", businessId=" + this.businessId + ", uid=" + this.uid + ", businessType=" + this.businessType + ", isNewsRead=" + this.isNewsRead + ", isDetailRead=" + this.isDetailRead + ", createTime=" + this.createTime + '}';
    }

    public CommunityNewsBean(int businessId, int uid, int businessType, long createTime) {
        this.businessId = businessId;
        this.uid = uid;
        this.businessType = businessType;
        this.createTime = createTime;
    }
}
