package com.zjwh.android_wh_physicalfitness.entity.room;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/VideoRecordDao;", "", "addRecord", "", "recordEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/VideoRecordEntity;", Launcher.Method.DELETE_CALLBACK, "recordId", "", "studentId", "queryRecord", "update", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface VideoRecordDao {
    @Insert
    void addRecord(@NotNull VideoRecordEntity recordEntity);

    @Delete
    void delete(@NotNull VideoRecordEntity recordEntity);

    @Query("DELETE FROM VideoRecord WHERE record_id = :recordId AND user_id = :studentId")
    void delete(@NotNull String recordId, @NotNull String studentId);

    @Query("SELECT * FROM VideoRecord WHERE record_id LIKE :recordId AND user_id LIKE :studentId LIMIT 1")
    @Nullable
    VideoRecordEntity queryRecord(@NotNull String recordId, @NotNull String studentId);

    @Update
    void update(@NotNull VideoRecordEntity recordEntity);
}
