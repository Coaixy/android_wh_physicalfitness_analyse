package com.zjwh.android_wh_physicalfitness.entity.room;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.constant.ba;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH'J\u0010\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\rH'J \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH'J(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\nH'J0\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH'J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH'J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\nH'¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/AiSportRecordDao;", "", "addRecord", "", "entity", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", Launcher.Method.DELETE_CALLBACK, ba.r, "", "recordId", "", "deleteRecordId", "noUploadRecordStateId", "", "queryRecord", "sportId", "queryRecordBefore", "startTimeStamp", "queryRecordSection", "endTimeStamp", "update", "updateRecordState", "timeStamp", "aboutVideoUpId", "updateRecordStateId", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface AiSportRecordDao {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List queryRecord$default(AiSportRecordDao aiSportRecordDao, int i, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecord");
            }
            if ((i3 & 1) != 0) {
                i = UserManager.getInstance().getUserInfo().getUid();
            }
            return aiSportRecordDao.queryRecord(i, i2);
        }

        public static /* synthetic */ List queryRecordBefore$default(AiSportRecordDao aiSportRecordDao, int i, int i2, long j, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecordBefore");
            }
            if ((i3 & 1) != 0) {
                i = UserManager.getInstance().getUserInfo().getUid();
            }
            return aiSportRecordDao.queryRecordBefore(i, i2, j);
        }

        public static /* synthetic */ List queryRecordSection$default(AiSportRecordDao aiSportRecordDao, int i, int i2, long j, long j2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryRecordSection");
            }
            if ((i3 & 1) != 0) {
                i = UserManager.getInstance().getUserInfo().getUid();
            }
            return aiSportRecordDao.queryRecordSection(i, i2, j, j2);
        }
    }

    @Insert
    void addRecord(@NotNull AiSportRecordEntity entity);

    @Query("delete from AiSportRecord where user_id = :userId and about_video_up_id = :recordId")
    void delete(int userId, long recordId);

    @Delete
    void delete(@NotNull AiSportRecordEntity entity);

    @Query("delete from AiSportRecord where user_id = :userId and uId = :recordId")
    void deleteRecordId(int userId, long recordId);

    @Query("SELECT * FROM AiSportRecord WHERE about_video_up_id =-1")
    @Nullable
    List<AiSportRecordEntity> noUploadRecordStateId();

    @Query("SELECT * FROM AiSportRecord WHERE user_id = :userId AND sport_id = :sportId ORDER BY time_stamp DESC")
    @NotNull
    List<AiSportRecordEntity> queryRecord(int userId, int sportId);

    @Query("SELECT * FROM AiSportRecord WHERE user_id = :userId AND sport_id = :sportId AND time_stamp > :startTimeStamp")
    @NotNull
    List<AiSportRecordEntity> queryRecordBefore(int userId, int sportId, long startTimeStamp);

    @Query("SELECT * FROM AiSportRecord WHERE user_id = :userId AND sport_id = :sportId AND time_stamp > :startTimeStamp AND time_stamp > :endTimeStamp")
    @NotNull
    List<AiSportRecordEntity> queryRecordSection(int userId, int sportId, long startTimeStamp, long endTimeStamp);

    @Update
    @Transaction
    void update(@NotNull AiSportRecordEntity entity);

    @Query("UPDATE AiSportRecord SET about_video_up_id = :aboutVideoUpId WHERE time_stamp = :timeStamp")
    void updateRecordState(long timeStamp, long aboutVideoUpId);

    @Query("SELECT * FROM AiSportRecord WHERE about_video_up_id = :aboutVideoUpId")
    @Nullable
    AiSportRecordEntity updateRecordStateId(long aboutVideoUpId);
}
