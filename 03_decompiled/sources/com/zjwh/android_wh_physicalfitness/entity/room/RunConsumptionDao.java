package com.zjwh.android_wh_physicalfitness.entity.room;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunConsumptionEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH§@¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunConsumptionDao;", "", "deleteBySession", "", "sessionTimestamp", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastSegment", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunConsumptionEntity;", "insert", "entity", "(Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunConsumptionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryBySession", "", "queryTotalKcal", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RunConsumptionDao {
    @Query("DELETE FROM RunConsumption WHERE session_timestamp = :sessionTimestamp")
    @Nullable
    Object deleteBySession(long j, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM RunConsumption WHERE session_timestamp = :sessionTimestamp ORDER BY segment_start_sec DESC LIMIT 1")
    @Nullable
    Object getLastSegment(long j, @NotNull Continuation<? super RunConsumptionEntity> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insert(@NotNull RunConsumptionEntity runConsumptionEntity, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM RunConsumption WHERE session_timestamp = :sessionTimestamp ORDER BY segment_start_sec ASC")
    @Nullable
    Object queryBySession(long j, @NotNull Continuation<? super List<RunConsumptionEntity>> continuation);

    @Query("SELECT COALESCE(MAX(total_kcal), 0) FROM RunConsumption WHERE session_timestamp = :sessionTimestamp")
    @Nullable
    Object queryTotalKcal(long j, @NotNull Continuation<? super Integer> continuation);
}
