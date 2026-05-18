package com.zjwh.android_wh_physicalfitness.entity.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.constant.ba;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH'J*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH'¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunFaceCheckDao;", "", "addRecord", "", "entity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunFaceCheckEntity;", Launcher.Method.DELETE_CALLBACK, ba.r, "", "flag", "", "queryRecord", "", "sportId", "queryRecordByType", "type", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RunFaceCheckDao {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List queryRecord$default(RunFaceCheckDao runFaceCheckDao, int i, long j, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecord");
            }
            if ((i2 & 1) != 0) {
                i = UserManager.getInstance().getUserInfo().getUid();
            }
            return runFaceCheckDao.queryRecord(i, j);
        }

        public static /* synthetic */ List queryRecordByType$default(RunFaceCheckDao runFaceCheckDao, int i, long j, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecordByType");
            }
            if ((i3 & 1) != 0) {
                i = UserManager.getInstance().getUserInfo().getUid();
            }
            return runFaceCheckDao.queryRecordByType(i, j, i2);
        }
    }

    @Insert
    void addRecord(@NotNull RunFaceCheckEntity entity);

    @Query("delete from runFaceCheck where user_id = :userId and flag = :flag")
    void delete(int userId, long flag);

    @Query("SELECT * FROM runFaceCheck WHERE user_id = :userId AND flag = :sportId ORDER BY timestamp DESC")
    @Transaction
    @Nullable
    List<RunFaceCheckEntity> queryRecord(int userId, long sportId);

    @Query("SELECT * FROM runFaceCheck WHERE user_id = :userId AND flag = :sportId AND type = :type ORDER BY timestamp DESC")
    @Nullable
    List<RunFaceCheckEntity> queryRecordByType(int userId, long sportId, int type);
}
