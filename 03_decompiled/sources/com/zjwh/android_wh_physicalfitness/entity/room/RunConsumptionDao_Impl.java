package com.zjwh.android_wh_physicalfitness.entity.room;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunConsumptionEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunConsumptionDao_Impl;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunConsumptionDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "__insertionAdapterOfRunConsumptionEntity", "Landroidx/room/EntityInsertionAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunConsumptionEntity;", "__preparedStmtOfDeleteBySession", "Landroidx/room/SharedSQLiteStatement;", "deleteBySession", "", "sessionTimestamp", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastSegment", "insert", "entity", "(Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunConsumptionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryBySession", "", "queryTotalKcal", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunConsumptionDao_Impl implements RunConsumptionDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @NotNull
    private final EntityInsertionAdapter<RunConsumptionEntity> __insertionAdapterOfRunConsumptionEntity;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDeleteBySession;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunConsumptionDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public RunConsumptionDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertionAdapterOfRunConsumptionEntity = new EntityInsertionAdapter<RunConsumptionEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `RunConsumption` (`session_timestamp`,`segment_start_sec`,`delta_kcal`,`total_kcal`,`id`) VALUES (?,?,?,?,nullif(?, 0))";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull RunConsumptionEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getSessionTimestamp());
                statement.bindLong(2, entity.getSegmentStartSec());
                statement.bindLong(3, entity.getDeltaKcal());
                statement.bindLong(4, entity.getTotalKcal());
                statement.bindLong(5, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteBySession = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM RunConsumption WHERE session_timestamp = ?";
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao
    @Nullable
    public Object deleteBySession(final long j, @NotNull Continuation<? super Unit> continuation) {
        Object execute = CoroutinesRoom.INSTANCE.execute(this.__db, true, new Callable<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl$deleteBySession$2
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Unit call() {
                call2();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2() {
                SharedSQLiteStatement sharedSQLiteStatement;
                SharedSQLiteStatement sharedSQLiteStatement2;
                RoomDatabase roomDatabase;
                RoomDatabase roomDatabase2;
                RoomDatabase roomDatabase3;
                sharedSQLiteStatement = RunConsumptionDao_Impl.this.__preparedStmtOfDeleteBySession;
                SupportSQLiteStatement acquire = sharedSQLiteStatement.acquire();
                acquire.bindLong(1, j);
                try {
                    roomDatabase = RunConsumptionDao_Impl.this.__db;
                    roomDatabase.beginTransaction();
                    try {
                        acquire.executeUpdateDelete();
                        roomDatabase3 = RunConsumptionDao_Impl.this.__db;
                        roomDatabase3.setTransactionSuccessful();
                    } finally {
                        roomDatabase2 = RunConsumptionDao_Impl.this.__db;
                        roomDatabase2.endTransaction();
                    }
                } finally {
                    sharedSQLiteStatement2 = RunConsumptionDao_Impl.this.__preparedStmtOfDeleteBySession;
                    sharedSQLiteStatement2.release(acquire);
                }
            }
        }, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao
    @Nullable
    public Object getLastSegment(long j, @NotNull Continuation<? super RunConsumptionEntity> continuation) {
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunConsumption WHERE session_timestamp = ? ORDER BY segment_start_sec DESC LIMIT 1", 1);
        acquire.bindLong(1, j);
        return CoroutinesRoom.INSTANCE.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<RunConsumptionEntity>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl$getLastSegment$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            @Nullable
            public RunConsumptionEntity call() {
                RoomDatabase roomDatabase;
                roomDatabase = RunConsumptionDao_Impl.this.__db;
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    return query.moveToFirst() ? new RunConsumptionEntity(query.getLong(CursorUtil.getColumnIndexOrThrow(query, "session_timestamp")), query.getLong(CursorUtil.getColumnIndexOrThrow(query, "segment_start_sec")), query.getInt(CursorUtil.getColumnIndexOrThrow(query, "delta_kcal")), query.getInt(CursorUtil.getColumnIndexOrThrow(query, "total_kcal")), query.getLong(CursorUtil.getColumnIndexOrThrow(query, "id"))) : null;
                } finally {
                    query.close();
                    acquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao
    @Nullable
    public Object insert(@NotNull final RunConsumptionEntity runConsumptionEntity, @NotNull Continuation<? super Unit> continuation) {
        Object execute = CoroutinesRoom.INSTANCE.execute(this.__db, true, new Callable<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl$insert$2
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Unit call() {
                call2();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2() {
                RoomDatabase roomDatabase;
                RoomDatabase roomDatabase2;
                EntityInsertionAdapter entityInsertionAdapter;
                RoomDatabase roomDatabase3;
                roomDatabase = RunConsumptionDao_Impl.this.__db;
                roomDatabase.beginTransaction();
                try {
                    entityInsertionAdapter = RunConsumptionDao_Impl.this.__insertionAdapterOfRunConsumptionEntity;
                    entityInsertionAdapter.insert((EntityInsertionAdapter) runConsumptionEntity);
                    roomDatabase3 = RunConsumptionDao_Impl.this.__db;
                    roomDatabase3.setTransactionSuccessful();
                } finally {
                    roomDatabase2 = RunConsumptionDao_Impl.this.__db;
                    roomDatabase2.endTransaction();
                }
            }
        }, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao
    @Nullable
    public Object queryBySession(long j, @NotNull Continuation<? super List<RunConsumptionEntity>> continuation) {
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunConsumption WHERE session_timestamp = ? ORDER BY segment_start_sec ASC", 1);
        acquire.bindLong(1, j);
        return CoroutinesRoom.INSTANCE.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<? extends RunConsumptionEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl$queryBySession$2
            @Override // java.util.concurrent.Callable
            @NotNull
            public List<? extends RunConsumptionEntity> call() {
                RoomDatabase roomDatabase;
                roomDatabase = RunConsumptionDao_Impl.this.__db;
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "session_timestamp");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "segment_start_sec");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "delta_kcal");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "total_kcal");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "id");
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        arrayList.add(new RunConsumptionEntity(query.getLong(columnIndexOrThrow), query.getLong(columnIndexOrThrow2), query.getInt(columnIndexOrThrow3), query.getInt(columnIndexOrThrow4), query.getLong(columnIndexOrThrow5)));
                    }
                    return arrayList;
                } finally {
                    query.close();
                    acquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao
    @Nullable
    public Object queryTotalKcal(long j, @NotNull Continuation<? super Integer> continuation) {
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT COALESCE(MAX(total_kcal), 0) FROM RunConsumption WHERE session_timestamp = ?", 1);
        acquire.bindLong(1, j);
        return CoroutinesRoom.INSTANCE.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<Integer>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl$queryTotalKcal$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            @NotNull
            public Integer call() {
                RoomDatabase roomDatabase;
                roomDatabase = RunConsumptionDao_Impl.this.__db;
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    Integer valueOf = Integer.valueOf(query.moveToFirst() ? query.getInt(0) : 0);
                    query.close();
                    acquire.release();
                    return valueOf;
                } catch (Throwable th) {
                    query.close();
                    acquire.release();
                    throw th;
                }
            }
        }, continuation);
    }
}
