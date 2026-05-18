package com.zjwh.android_wh_physicalfitness.entity.room;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 %2\u00020\u0001:\u0001%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J0\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao_Impl;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "__deletionAdapterOfRunDataEntity", "Landroidx/room/EntityDeletionOrUpdateAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "__insertionAdapterOfRunDataEntity", "Landroidx/room/EntityInsertionAdapter;", "__preparedStmtOfDelete", "Landroidx/room/SharedSQLiteStatement;", "__preparedStmtOfDeleteUuid", "__updateAdapterOfRunDataEntity", "addRecord", "", "recordEntity", Launcher.Method.DELETE_CALLBACK, "recordId", "", "uid", "deleteUuid", "getSpecificPageData", "", "pageSize", "", "offset", "upload_success", "", "queryAllRecorder", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRecord", "queryTime", "timestamp", "", "queryUUID", "update", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunDataDao_Impl implements RunDataDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<RunDataEntity> __deletionAdapterOfRunDataEntity;

    @NotNull
    private final EntityInsertionAdapter<RunDataEntity> __insertionAdapterOfRunDataEntity;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDelete;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDeleteUuid;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<RunDataEntity> __updateAdapterOfRunDataEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final List<Class<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }

        private Companion() {
        }
    }

    public RunDataDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertionAdapterOfRunDataEntity = new EntityInsertionAdapter<RunDataEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "INSERT OR ABORT INTO `RunData` (`rrid`,`uuid`,`uid`,`run_data`,`step_freq_json`,`speed_json`,`segment_json`,`fixed_point_json`,`runFaceCheck`,`type`,`upload_success`,`timestamp`,`file`,`laps_json`,`runId`,`isUploadSuccess`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,nullif(?, 0),?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull RunDataEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindString(1, entity.getRrid());
                statement.bindString(2, entity.getUuid());
                statement.bindString(3, entity.getUid());
                statement.bindString(4, entity.getRun_data());
                statement.bindString(5, entity.getStep_freq_json());
                statement.bindString(6, entity.getSpeed_json());
                statement.bindString(7, entity.getSegment_json());
                statement.bindString(8, entity.getFixed_point_json());
                String runFaceCheck = entity.getRunFaceCheck();
                if (runFaceCheck == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, runFaceCheck);
                }
                statement.bindString(10, entity.getType());
                statement.bindLong(11, entity.getUpload_success() ? 1L : 0L);
                statement.bindLong(12, entity.getTimestamp());
                String file = entity.getFile();
                if (file == null) {
                    statement.bindNull(13);
                } else {
                    statement.bindString(13, file);
                }
                String laps_json = entity.getLaps_json();
                if (laps_json == null) {
                    statement.bindNull(14);
                } else {
                    statement.bindString(14, laps_json);
                }
                statement.bindLong(15, entity.getRunId());
                statement.bindLong(16, entity.getIsUploadSuccess() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfRunDataEntity = new EntityDeletionOrUpdateAdapter<RunDataEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM `RunData` WHERE `runId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull RunDataEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getRunId());
            }
        };
        this.__updateAdapterOfRunDataEntity = new EntityDeletionOrUpdateAdapter<RunDataEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "UPDATE OR ABORT `RunData` SET `rrid` = ?,`uuid` = ?,`uid` = ?,`run_data` = ?,`step_freq_json` = ?,`speed_json` = ?,`segment_json` = ?,`fixed_point_json` = ?,`runFaceCheck` = ?,`type` = ?,`upload_success` = ?,`timestamp` = ?,`file` = ?,`laps_json` = ?,`runId` = ?,`isUploadSuccess` = ? WHERE `runId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull RunDataEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindString(1, entity.getRrid());
                statement.bindString(2, entity.getUuid());
                statement.bindString(3, entity.getUid());
                statement.bindString(4, entity.getRun_data());
                statement.bindString(5, entity.getStep_freq_json());
                statement.bindString(6, entity.getSpeed_json());
                statement.bindString(7, entity.getSegment_json());
                statement.bindString(8, entity.getFixed_point_json());
                String runFaceCheck = entity.getRunFaceCheck();
                if (runFaceCheck == null) {
                    statement.bindNull(9);
                } else {
                    statement.bindString(9, runFaceCheck);
                }
                statement.bindString(10, entity.getType());
                statement.bindLong(11, entity.getUpload_success() ? 1L : 0L);
                statement.bindLong(12, entity.getTimestamp());
                String file = entity.getFile();
                if (file == null) {
                    statement.bindNull(13);
                } else {
                    statement.bindString(13, file);
                }
                String laps_json = entity.getLaps_json();
                if (laps_json == null) {
                    statement.bindNull(14);
                } else {
                    statement.bindString(14, laps_json);
                }
                statement.bindLong(15, entity.getRunId());
                statement.bindLong(16, entity.getIsUploadSuccess() ? 1L : 0L);
                statement.bindLong(17, entity.getRunId());
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM RunData WHERE rrid = ? AND uid = ?";
            }
        };
        this.__preparedStmtOfDeleteUuid = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM RunData WHERE uuid = ? AND uid = ?";
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    public void addRecord(@NotNull RunDataEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfRunDataEntity.insert((EntityInsertionAdapter<RunDataEntity>) recordEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    public void delete(@NotNull RunDataEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfRunDataEntity.handle(recordEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    public void deleteUuid(@NotNull String recordId, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfDeleteUuid.acquire();
        acquire.bindString(1, recordId);
        acquire.bindString(2, uid);
        try {
            this.__db.beginTransaction();
            try {
                acquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfDeleteUuid.release(acquire);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    @Nullable
    public List<RunDataEntity> getSpecificPageData(@NotNull String uid, int pageSize, int offset, boolean upload_success) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int i;
        String string;
        String string2;
        int i2;
        String str;
        String str2 = "getString(...)";
        Intrinsics.checkNotNullParameter(uid, "uid");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData WHERE upload_success = ? AND uid = ? LIMIT ? OFFSET ?", 4);
        acquire.bindLong(1, upload_success ? 1L : 0L);
        acquire.bindString(2, uid);
        acquire.bindLong(3, pageSize);
        acquire.bindLong(4, offset);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "laps_json");
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "runId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "isUploadSuccess");
            int i3 = columnIndexOrThrow13;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                String string3 = query.getString(columnIndexOrThrow);
                Intrinsics.checkNotNullExpressionValue(string3, str2);
                int i4 = columnIndexOrThrow;
                String string4 = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string4, str2);
                int i5 = columnIndexOrThrow2;
                String string5 = query.getString(columnIndexOrThrow3);
                Intrinsics.checkNotNullExpressionValue(string5, str2);
                int i6 = columnIndexOrThrow3;
                String string6 = query.getString(columnIndexOrThrow4);
                Intrinsics.checkNotNullExpressionValue(string6, str2);
                int i7 = columnIndexOrThrow4;
                String string7 = query.getString(columnIndexOrThrow5);
                Intrinsics.checkNotNullExpressionValue(string7, str2);
                int i8 = columnIndexOrThrow5;
                String string8 = query.getString(columnIndexOrThrow6);
                Intrinsics.checkNotNullExpressionValue(string8, str2);
                int i9 = columnIndexOrThrow6;
                String string9 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string9, str2);
                int i10 = columnIndexOrThrow7;
                String string10 = query.getString(columnIndexOrThrow8);
                Intrinsics.checkNotNullExpressionValue(string10, str2);
                if (query.isNull(columnIndexOrThrow9)) {
                    i = columnIndexOrThrow8;
                    string = null;
                } else {
                    i = columnIndexOrThrow8;
                    string = query.getString(columnIndexOrThrow9);
                }
                String string11 = query.getString(columnIndexOrThrow10);
                Intrinsics.checkNotNullExpressionValue(string11, str2);
                boolean z = query.getInt(columnIndexOrThrow11) != 0;
                long j = query.getLong(columnIndexOrThrow12);
                String str3 = str2;
                int i11 = i3;
                if (query.isNull(i11)) {
                    i3 = i11;
                    string2 = null;
                } else {
                    string2 = query.getString(i11);
                    i3 = i11;
                }
                int i12 = columnIndexOrThrow14;
                if (query.isNull(i12)) {
                    columnIndexOrThrow14 = i12;
                    i2 = columnIndexOrThrow15;
                    str = null;
                } else {
                    String string12 = query.getString(i12);
                    columnIndexOrThrow14 = i12;
                    i2 = columnIndexOrThrow15;
                    str = string12;
                }
                columnIndexOrThrow15 = i2;
                RunDataEntity runDataEntity = new RunDataEntity(string3, string4, string5, string6, string7, string8, string9, string10, string, string11, z, j, string2, str, query.getInt(i2));
                int i13 = columnIndexOrThrow16;
                runDataEntity.setUploadSuccess(query.getInt(i13) != 0);
                arrayList.add(runDataEntity);
                columnIndexOrThrow16 = i13;
                columnIndexOrThrow = i4;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow6 = i9;
                columnIndexOrThrow7 = i10;
                columnIndexOrThrow8 = i;
                str2 = str3;
            }
            query.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    @Nullable
    public Object queryAllRecorder(@NotNull Continuation<? super List<RunDataEntity>> continuation) {
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData ", 0);
        return CoroutinesRoom.INSTANCE.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<RunDataEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl$queryAllRecorder$2
            @Override // java.util.concurrent.Callable
            @Nullable
            public List<RunDataEntity> call() {
                RoomDatabase roomDatabase;
                RunDataDao_Impl$queryAllRecorder$2 runDataDao_Impl$queryAllRecorder$2;
                int columnIndexOrThrow;
                int columnIndexOrThrow2;
                int columnIndexOrThrow3;
                int columnIndexOrThrow4;
                int columnIndexOrThrow5;
                int columnIndexOrThrow6;
                int columnIndexOrThrow7;
                int columnIndexOrThrow8;
                int columnIndexOrThrow9;
                int columnIndexOrThrow10;
                int columnIndexOrThrow11;
                int columnIndexOrThrow12;
                int columnIndexOrThrow13;
                int i;
                String string;
                String string2;
                int i2;
                String string3;
                int i3;
                String str = "getString(...)";
                roomDatabase = RunDataDao_Impl.this.__db;
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
                    columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
                    columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
                    columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
                    columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
                    columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
                    columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
                    columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
                    columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
                    columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
                    columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
                    columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
                } catch (Throwable th) {
                    th = th;
                    runDataDao_Impl$queryAllRecorder$2 = this;
                }
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "laps_json");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "runId");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "isUploadSuccess");
                    int i4 = columnIndexOrThrow13;
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        String string4 = query.getString(columnIndexOrThrow);
                        Intrinsics.checkNotNullExpressionValue(string4, str);
                        int i5 = columnIndexOrThrow;
                        String string5 = query.getString(columnIndexOrThrow2);
                        Intrinsics.checkNotNullExpressionValue(string5, str);
                        int i6 = columnIndexOrThrow2;
                        String string6 = query.getString(columnIndexOrThrow3);
                        Intrinsics.checkNotNullExpressionValue(string6, str);
                        int i7 = columnIndexOrThrow3;
                        String string7 = query.getString(columnIndexOrThrow4);
                        Intrinsics.checkNotNullExpressionValue(string7, str);
                        int i8 = columnIndexOrThrow4;
                        String string8 = query.getString(columnIndexOrThrow5);
                        Intrinsics.checkNotNullExpressionValue(string8, str);
                        int i9 = columnIndexOrThrow5;
                        String string9 = query.getString(columnIndexOrThrow6);
                        Intrinsics.checkNotNullExpressionValue(string9, str);
                        int i10 = columnIndexOrThrow6;
                        String string10 = query.getString(columnIndexOrThrow7);
                        Intrinsics.checkNotNullExpressionValue(string10, str);
                        int i11 = columnIndexOrThrow7;
                        String string11 = query.getString(columnIndexOrThrow8);
                        Intrinsics.checkNotNullExpressionValue(string11, str);
                        if (query.isNull(columnIndexOrThrow9)) {
                            i = columnIndexOrThrow8;
                            string = null;
                        } else {
                            i = columnIndexOrThrow8;
                            string = query.getString(columnIndexOrThrow9);
                        }
                        String string12 = query.getString(columnIndexOrThrow10);
                        Intrinsics.checkNotNullExpressionValue(string12, str);
                        boolean z = query.getInt(columnIndexOrThrow11) != 0;
                        long j = query.getLong(columnIndexOrThrow12);
                        String str2 = str;
                        int i12 = i4;
                        if (query.isNull(i12)) {
                            i4 = i12;
                            i2 = columnIndexOrThrow14;
                            string2 = null;
                        } else {
                            string2 = query.getString(i12);
                            i4 = i12;
                            i2 = columnIndexOrThrow14;
                        }
                        if (query.isNull(i2)) {
                            columnIndexOrThrow14 = i2;
                            i3 = columnIndexOrThrow15;
                            string3 = null;
                        } else {
                            string3 = query.getString(i2);
                            columnIndexOrThrow14 = i2;
                            i3 = columnIndexOrThrow15;
                        }
                        columnIndexOrThrow15 = i3;
                        RunDataEntity runDataEntity = new RunDataEntity(string4, string5, string6, string7, string8, string9, string10, string11, string, string12, z, j, string2, string3, query.getInt(i3));
                        int i13 = columnIndexOrThrow16;
                        runDataEntity.setUploadSuccess(query.getInt(i13) != 0);
                        arrayList.add(runDataEntity);
                        columnIndexOrThrow16 = i13;
                        columnIndexOrThrow = i5;
                        columnIndexOrThrow2 = i6;
                        columnIndexOrThrow3 = i7;
                        columnIndexOrThrow4 = i8;
                        columnIndexOrThrow5 = i9;
                        columnIndexOrThrow6 = i10;
                        columnIndexOrThrow7 = i11;
                        columnIndexOrThrow8 = i;
                        str = str2;
                    }
                    query.close();
                    acquire.release();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    runDataDao_Impl$queryAllRecorder$2 = this;
                    query.close();
                    acquire.release();
                    throw th;
                }
            }
        }, continuation);
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    @Nullable
    public RunDataEntity queryRecord(@NotNull String recordId) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        RunDataEntity runDataEntity;
        String string;
        int i;
        String string2;
        int i2;
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData WHERE rrid LIKE ? LIMIT 1", 1);
        acquire.bindString(1, recordId);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "laps_json");
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "runId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "isUploadSuccess");
            if (query.moveToFirst()) {
                String string3 = query.getString(columnIndexOrThrow);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = query.getString(columnIndexOrThrow3);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = query.getString(columnIndexOrThrow4);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = query.getString(columnIndexOrThrow5);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = query.getString(columnIndexOrThrow6);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = query.getString(columnIndexOrThrow8);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9);
                String string12 = query.getString(columnIndexOrThrow10);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                boolean z = query.getInt(columnIndexOrThrow11) != 0;
                long j = query.getLong(columnIndexOrThrow12);
                if (query.isNull(columnIndexOrThrow13)) {
                    i = columnIndexOrThrow14;
                    string = null;
                } else {
                    string = query.getString(columnIndexOrThrow13);
                    i = columnIndexOrThrow14;
                }
                if (query.isNull(i)) {
                    i2 = columnIndexOrThrow15;
                    string2 = null;
                } else {
                    string2 = query.getString(i);
                    i2 = columnIndexOrThrow15;
                }
                runDataEntity = new RunDataEntity(string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, z, j, string, string2, query.getInt(i2));
                runDataEntity.setUploadSuccess(query.getInt(columnIndexOrThrow16) != 0);
            } else {
                runDataEntity = null;
            }
            query.close();
            roomSQLiteQuery.release();
            return runDataEntity;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    @Nullable
    public RunDataEntity queryTime(long timestamp) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        RunDataEntity runDataEntity;
        String string;
        int i;
        String string2;
        int i2;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData WHERE timestamp LIKE ? LIMIT 1", 1);
        acquire.bindLong(1, timestamp);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "laps_json");
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "runId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "isUploadSuccess");
            if (query.moveToFirst()) {
                String string3 = query.getString(columnIndexOrThrow);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = query.getString(columnIndexOrThrow3);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = query.getString(columnIndexOrThrow4);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = query.getString(columnIndexOrThrow5);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = query.getString(columnIndexOrThrow6);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = query.getString(columnIndexOrThrow8);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9);
                String string12 = query.getString(columnIndexOrThrow10);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                boolean z = query.getInt(columnIndexOrThrow11) != 0;
                long j = query.getLong(columnIndexOrThrow12);
                if (query.isNull(columnIndexOrThrow13)) {
                    i = columnIndexOrThrow14;
                    string = null;
                } else {
                    string = query.getString(columnIndexOrThrow13);
                    i = columnIndexOrThrow14;
                }
                if (query.isNull(i)) {
                    i2 = columnIndexOrThrow15;
                    string2 = null;
                } else {
                    string2 = query.getString(i);
                    i2 = columnIndexOrThrow15;
                }
                runDataEntity = new RunDataEntity(string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, z, j, string, string2, query.getInt(i2));
                runDataEntity.setUploadSuccess(query.getInt(columnIndexOrThrow16) != 0);
            } else {
                runDataEntity = null;
            }
            query.close();
            roomSQLiteQuery.release();
            return runDataEntity;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    @Nullable
    public RunDataEntity queryUUID(@NotNull String recordId, @NotNull String uid) {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        RunDataEntity runDataEntity;
        String string;
        int i;
        String string2;
        int i2;
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData   WHERE uuid = ? AND uid = ? LIMIT 1", 2);
        acquire.bindString(1, recordId);
        acquire.bindString(2, uid);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "laps_json");
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "runId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "isUploadSuccess");
            if (query.moveToFirst()) {
                String string3 = query.getString(columnIndexOrThrow);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = query.getString(columnIndexOrThrow3);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = query.getString(columnIndexOrThrow4);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String string7 = query.getString(columnIndexOrThrow5);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = query.getString(columnIndexOrThrow6);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                String string10 = query.getString(columnIndexOrThrow8);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = query.isNull(columnIndexOrThrow9) ? null : query.getString(columnIndexOrThrow9);
                String string12 = query.getString(columnIndexOrThrow10);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                boolean z = query.getInt(columnIndexOrThrow11) != 0;
                long j = query.getLong(columnIndexOrThrow12);
                if (query.isNull(columnIndexOrThrow13)) {
                    i = columnIndexOrThrow14;
                    string = null;
                } else {
                    string = query.getString(columnIndexOrThrow13);
                    i = columnIndexOrThrow14;
                }
                if (query.isNull(i)) {
                    i2 = columnIndexOrThrow15;
                    string2 = null;
                } else {
                    string2 = query.getString(i);
                    i2 = columnIndexOrThrow15;
                }
                runDataEntity = new RunDataEntity(string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, z, j, string, string2, query.getInt(i2));
                runDataEntity.setUploadSuccess(query.getInt(columnIndexOrThrow16) != 0);
            } else {
                runDataEntity = null;
            }
            query.close();
            roomSQLiteQuery.release();
            return runDataEntity;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    public void update(@NotNull RunDataEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfRunDataEntity.handle(recordEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao
    public void delete(@NotNull String recordId, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
        acquire.bindString(1, recordId);
        acquire.bindString(2, uid);
        try {
            this.__db.beginTransaction();
            try {
                acquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfDelete.release(acquire);
        }
    }
}
