package com.zjwh.android_wh_physicalfitness.entity.room;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.socialize.common.SocializeConstants;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunFaceCheckDao_Impl;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunFaceCheckDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "__insertionAdapterOfRunFaceCheckEntity", "Landroidx/room/EntityInsertionAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunFaceCheckEntity;", "__preparedStmtOfDelete", "Landroidx/room/SharedSQLiteStatement;", "addRecord", "", "entity", Launcher.Method.DELETE_CALLBACK, ba.r, "", "flag", "", "queryRecord", "", "sportId", "queryRecordByType", "type", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunFaceCheckDao_Impl implements RunFaceCheckDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @NotNull
    private final EntityInsertionAdapter<RunFaceCheckEntity> __insertionAdapterOfRunFaceCheckEntity;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDelete;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunFaceCheckDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public RunFaceCheckDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertionAdapterOfRunFaceCheckEntity = new EntityInsertionAdapter<RunFaceCheckEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "INSERT OR ABORT INTO `runFaceCheck` (`runRecordId`,`flag`,`imageUrl`,`timestamp`,`distance`,`message`,`checkStatus`,`user_id`,`type`,`failure_reason`,`server_check_status`,`verifyType`,`uuid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull RunFaceCheckEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getRunRecordId());
                statement.bindLong(2, entity.getFlag());
                String imageUrl = entity.getImageUrl();
                if (imageUrl == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, imageUrl);
                }
                statement.bindLong(4, entity.getTimestamp());
                statement.bindDouble(5, entity.getDistance());
                String message = entity.getMessage();
                if (message == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, message);
                }
                statement.bindLong(7, entity.getCheckStatus() ? 1L : 0L);
                statement.bindLong(8, entity.getUserId());
                statement.bindLong(9, entity.getType());
                statement.bindLong(10, entity.getFailureReason());
                statement.bindLong(11, entity.getServerCheckStatus() ? 1L : 0L);
                statement.bindLong(12, entity.getVerifyType());
                statement.bindString(13, entity.getUuid());
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "delete from runFaceCheck where user_id = ? and flag = ?";
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao
    public void addRecord(@NotNull RunFaceCheckEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfRunFaceCheckEntity.insert((EntityInsertionAdapter<RunFaceCheckEntity>) entity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao
    public void delete(int userId, long flag) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
        acquire.bindLong(1, userId);
        acquire.bindLong(2, flag);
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

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao
    @Nullable
    public List<RunFaceCheckEntity> queryRecord(int userId, long sportId) {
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
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM runFaceCheck WHERE user_id = ? AND flag = ? ORDER BY timestamp DESC", 2);
        acquire.bindLong(1, userId);
        acquire.bindLong(2, sportId);
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            Cursor query = DBUtil.query(this.__db, acquire, false, null);
            try {
                columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "runRecordId");
                columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "flag");
                columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "imageUrl");
                columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
                columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "distance");
                columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "message");
                columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "checkStatus");
                columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
                columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "type");
                columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "failure_reason");
                columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "server_check_status");
                columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "verifyType");
                columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
                roomSQLiteQuery = acquire;
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                roomSQLiteQuery = acquire;
            }
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    int i = query.getInt(columnIndexOrThrow);
                    long j = query.getLong(columnIndexOrThrow2);
                    String string = query.isNull(columnIndexOrThrow3) ? null : query.getString(columnIndexOrThrow3);
                    long j2 = query.getLong(columnIndexOrThrow4);
                    float f = query.getFloat(columnIndexOrThrow5);
                    String string2 = query.isNull(columnIndexOrThrow6) ? null : query.getString(columnIndexOrThrow6);
                    boolean z = query.getInt(columnIndexOrThrow7) != 0;
                    int i2 = query.getInt(columnIndexOrThrow8);
                    int i3 = query.getInt(columnIndexOrThrow9);
                    int i4 = query.getInt(columnIndexOrThrow10);
                    boolean z2 = query.getInt(columnIndexOrThrow11) != 0;
                    int i5 = query.getInt(columnIndexOrThrow12);
                    String string3 = query.getString(columnIndexOrThrow13);
                    int i6 = columnIndexOrThrow11;
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    arrayList.add(new RunFaceCheckEntity(i, j, string, j2, f, string2, z, i2, i3, i4, z2, i5, string3));
                    columnIndexOrThrow11 = i6;
                }
                this.__db.setTransactionSuccessful();
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th3) {
                th = th3;
                query.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao
    @Nullable
    public List<RunFaceCheckEntity> queryRecordByType(int userId, long sportId, int type) {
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
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM runFaceCheck WHERE user_id = ? AND flag = ? AND type = ? ORDER BY timestamp DESC", 3);
        acquire.bindLong(1, userId);
        acquire.bindLong(2, sportId);
        acquire.bindLong(3, type);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "runRecordId");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "flag");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "imageUrl");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "distance");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "message");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "checkStatus");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "failure_reason");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "server_check_status");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "verifyType");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                int i = query.getInt(columnIndexOrThrow);
                long j = query.getLong(columnIndexOrThrow2);
                String string = query.isNull(columnIndexOrThrow3) ? null : query.getString(columnIndexOrThrow3);
                long j2 = query.getLong(columnIndexOrThrow4);
                float f = query.getFloat(columnIndexOrThrow5);
                String string2 = query.isNull(columnIndexOrThrow6) ? null : query.getString(columnIndexOrThrow6);
                boolean z = query.getInt(columnIndexOrThrow7) != 0;
                int i2 = query.getInt(columnIndexOrThrow8);
                int i3 = query.getInt(columnIndexOrThrow9);
                int i4 = query.getInt(columnIndexOrThrow10);
                boolean z2 = query.getInt(columnIndexOrThrow11) != 0;
                int i5 = query.getInt(columnIndexOrThrow12);
                String string3 = query.getString(columnIndexOrThrow13);
                int i6 = columnIndexOrThrow11;
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                arrayList.add(new RunFaceCheckEntity(i, j, string, j2, f, string2, z, i2, i3, i4, z2, i5, string3));
                columnIndexOrThrow11 = i6;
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
}
