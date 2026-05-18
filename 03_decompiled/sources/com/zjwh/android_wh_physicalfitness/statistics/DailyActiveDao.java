package com.zjwh.android_wh_physicalfitness.statistics;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tH'¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/statistics/DailyActiveDao;", "", "addRecord", "", "trackingModel", "Lcom/zjwh/android_wh_physicalfitness/statistics/TrackingModelData;", "deleteAllAndRecreate", "", "queryAllDailyActive", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface DailyActiveDao {
    @Insert
    long addRecord(@NotNull TrackingModelData trackingModel);

    @Query("DELETE FROM DailyActive")
    void deleteAllAndRecreate();

    @Query("SELECT * FROM DailyActive")
    @Nullable
    List<TrackingModelData> queryAllDailyActive();
}
