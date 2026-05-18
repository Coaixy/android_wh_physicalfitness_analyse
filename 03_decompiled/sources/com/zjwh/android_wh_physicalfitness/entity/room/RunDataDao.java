package com.zjwh.android_wh_physicalfitness.entity.room;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J2\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H'J\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH§@¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH'J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0017H'J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH'J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao;", "", "addRecord", "", "recordEntity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", Launcher.Method.DELETE_CALLBACK, "recordId", "", "uid", "deleteUuid", "getSpecificPageData", "", "pageSize", "", "offset", "upload_success", "", "queryAllRecorder", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRecord", "queryTime", "timestamp", "", "queryUUID", "update", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface RunDataDao {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ List getSpecificPageData$default(RunDataDao runDataDao, String str, int i, int i2, boolean z, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSpecificPageData");
            }
            if ((i3 & 8) != 0) {
                z = false;
            }
            return runDataDao.getSpecificPageData(str, i, i2, z);
        }
    }

    @Insert
    void addRecord(@NotNull RunDataEntity recordEntity);

    @Delete
    void delete(@NotNull RunDataEntity recordEntity);

    @Query("DELETE FROM RunData WHERE rrid = :recordId AND uid = :uid")
    void delete(@NotNull String recordId, @NotNull String uid);

    @Query("DELETE FROM RunData WHERE uuid = :recordId AND uid = :uid")
    void deleteUuid(@NotNull String recordId, @NotNull String uid);

    @Query("SELECT * FROM RunData WHERE upload_success = :upload_success AND uid = :uid LIMIT :pageSize OFFSET :offset")
    @Nullable
    List<RunDataEntity> getSpecificPageData(@NotNull String uid, int pageSize, int offset, boolean upload_success);

    @Query("SELECT * FROM RunData ")
    @Nullable
    Object queryAllRecorder(@NotNull Continuation<? super List<RunDataEntity>> continuation);

    @Query("SELECT * FROM RunData WHERE rrid LIKE :recordId LIMIT 1")
    @Nullable
    RunDataEntity queryRecord(@NotNull String recordId);

    @Query("SELECT * FROM RunData WHERE timestamp LIKE :timestamp LIMIT 1")
    @Nullable
    RunDataEntity queryTime(long timestamp);

    @Query("SELECT * FROM RunData   WHERE uuid = :recordId AND uid = :uid LIMIT 1")
    @Nullable
    RunDataEntity queryUUID(@NotNull String recordId, @NotNull String uid);

    @Update
    void update(@NotNull RunDataEntity recordEntity);
}
