package com.zjwh.android_wh_physicalfitness.entity.room;

import androidx.room.Dao;
import androidx.room.Query;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003H'J\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataFlowDao;", "", "queryFlowAllRecorder", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "queryFlowNoUpload", "recordId", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RunDataFlowDao {
    @Query("SELECT * FROM RunData WHERE upload_success = '0' ")
    @NotNull
    Flow<List<RunDataEntity>> queryFlowAllRecorder();

    @Query("SELECT * FROM RunData WHERE uuid LIKE :recordId LIMIT 1")
    @NotNull
    Flow<RunDataEntity> queryFlowNoUpload(@NotNull String recordId);
}
