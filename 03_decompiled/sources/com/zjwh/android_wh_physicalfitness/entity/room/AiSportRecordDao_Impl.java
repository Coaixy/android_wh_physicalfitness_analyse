package com.zjwh.android_wh_physicalfitness.entity.room;

import android.database.Cursor;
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
import com.huawei.openalliance.ad.constant.ba;
import com.umeng.socialize.common.SocializeConstants;
import com.zjwh.android_wh_physicalfitness.entity.ai.AiSportRecordEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\u0018\u0000 %2\u00020\u0001:\u0001%B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0019H\u0016J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0016H\u0016J.\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0018\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016H\u0016J\u0012\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/AiSportRecordDao_Impl;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/AiSportRecordDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "__deletionAdapterOfAiSportRecordEntity", "Landroidx/room/EntityDeletionOrUpdateAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/AiSportRecordEntity;", "__insertionAdapterOfAiSportRecordEntity", "Landroidx/room/EntityInsertionAdapter;", "__preparedStmtOfDelete", "Landroidx/room/SharedSQLiteStatement;", "__preparedStmtOfDeleteRecordId", "__preparedStmtOfUpdateRecordState", "__updateAdapterOfAiSportRecordEntity", "addRecord", "", "entity", Launcher.Method.DELETE_CALLBACK, ba.r, "", "recordId", "", "deleteRecordId", "noUploadRecordStateId", "", "queryRecord", "sportId", "queryRecordBefore", "startTimeStamp", "queryRecordSection", "endTimeStamp", "update", "updateRecordState", "timeStamp", "aboutVideoUpId", "updateRecordStateId", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AiSportRecordDao_Impl implements AiSportRecordDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<AiSportRecordEntity> __deletionAdapterOfAiSportRecordEntity;

    @NotNull
    private final EntityInsertionAdapter<AiSportRecordEntity> __insertionAdapterOfAiSportRecordEntity;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDelete;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDeleteRecordId;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfUpdateRecordState;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<AiSportRecordEntity> __updateAdapterOfAiSportRecordEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/AiSportRecordDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public AiSportRecordDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertionAdapterOfAiSportRecordEntity = new EntityInsertionAdapter<AiSportRecordEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "INSERT OR ABORT INTO `AiSportRecord` (`sport_id`,`sport_name`,`type`,`score`,`time_consume`,`speed`,`consume`,`user_id`,`time_stamp`,`about_video_up_id`,`video_path`,`isCompressionFileSuccess`,`compression_path`,`uuid`,`taskId`,`uId`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,nullif(?, 0))";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull AiSportRecordEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getSportId());
                statement.bindString(2, entity.getSportName());
                statement.bindLong(3, entity.getType());
                statement.bindLong(4, entity.getScore());
                statement.bindLong(5, entity.getTimeConsume());
                statement.bindLong(6, entity.getSpeed());
                statement.bindString(7, entity.getConsume());
                statement.bindLong(8, entity.getUserId());
                statement.bindLong(9, entity.getTimeStamp());
                statement.bindLong(10, entity.getAboutVideoUpId());
                statement.bindString(11, entity.getVideoPath());
                statement.bindLong(12, entity.isCompressionFileSuccess() ? 1L : 0L);
                statement.bindString(13, entity.getCompression());
                statement.bindString(14, entity.getUuid());
                statement.bindLong(15, entity.getTaskId());
                statement.bindLong(16, entity.getUId());
            }
        };
        this.__deletionAdapterOfAiSportRecordEntity = new EntityDeletionOrUpdateAdapter<AiSportRecordEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM `AiSportRecord` WHERE `uId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull AiSportRecordEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getUId());
            }
        };
        this.__updateAdapterOfAiSportRecordEntity = new EntityDeletionOrUpdateAdapter<AiSportRecordEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "UPDATE OR ABORT `AiSportRecord` SET `sport_id` = ?,`sport_name` = ?,`type` = ?,`score` = ?,`time_consume` = ?,`speed` = ?,`consume` = ?,`user_id` = ?,`time_stamp` = ?,`about_video_up_id` = ?,`video_path` = ?,`isCompressionFileSuccess` = ?,`compression_path` = ?,`uuid` = ?,`taskId` = ?,`uId` = ? WHERE `uId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull AiSportRecordEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getSportId());
                statement.bindString(2, entity.getSportName());
                statement.bindLong(3, entity.getType());
                statement.bindLong(4, entity.getScore());
                statement.bindLong(5, entity.getTimeConsume());
                statement.bindLong(6, entity.getSpeed());
                statement.bindString(7, entity.getConsume());
                statement.bindLong(8, entity.getUserId());
                statement.bindLong(9, entity.getTimeStamp());
                statement.bindLong(10, entity.getAboutVideoUpId());
                statement.bindString(11, entity.getVideoPath());
                statement.bindLong(12, entity.isCompressionFileSuccess() ? 1L : 0L);
                statement.bindString(13, entity.getCompression());
                statement.bindString(14, entity.getUuid());
                statement.bindLong(15, entity.getTaskId());
                statement.bindLong(16, entity.getUId());
                statement.bindLong(17, entity.getUId());
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "delete from AiSportRecord where user_id = ? and about_video_up_id = ?";
            }
        };
        this.__preparedStmtOfDeleteRecordId = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "delete from AiSportRecord where user_id = ? and uId = ?";
            }
        };
        this.__preparedStmtOfUpdateRecordState = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "UPDATE AiSportRecord SET about_video_up_id = ? WHERE time_stamp = ?";
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    public void addRecord(@NotNull AiSportRecordEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAiSportRecordEntity.insert((EntityInsertionAdapter<AiSportRecordEntity>) entity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    public void delete(@NotNull AiSportRecordEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAiSportRecordEntity.handle(entity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    public void deleteRecordId(int userId, long recordId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfDeleteRecordId.acquire();
        acquire.bindLong(1, userId);
        acquire.bindLong(2, recordId);
        try {
            this.__db.beginTransaction();
            try {
                acquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfDeleteRecordId.release(acquire);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    @Nullable
    public List<AiSportRecordEntity> noUploadRecordStateId() {
        RoomSQLiteQuery roomSQLiteQuery;
        int i;
        boolean z;
        String str = "getString(...)";
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM AiSportRecord WHERE about_video_up_id =-1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "sport_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "sport_name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "type");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "score");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time_consume");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "consume");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "time_stamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "about_video_up_id");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "video_path");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "isCompressionFileSuccess");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "compression_path");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "taskId");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "uId");
                int i2 = columnIndexOrThrow13;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    int i3 = query.getInt(columnIndexOrThrow);
                    String string = query.getString(columnIndexOrThrow2);
                    Intrinsics.checkNotNullExpressionValue(string, str);
                    int i4 = query.getInt(columnIndexOrThrow3);
                    long j = query.getLong(columnIndexOrThrow4);
                    long j2 = query.getLong(columnIndexOrThrow5);
                    long j3 = query.getLong(columnIndexOrThrow6);
                    int i5 = columnIndexOrThrow;
                    String string2 = query.getString(columnIndexOrThrow7);
                    Intrinsics.checkNotNullExpressionValue(string2, str);
                    int i6 = query.getInt(columnIndexOrThrow8);
                    long j4 = query.getLong(columnIndexOrThrow9);
                    long j5 = query.getLong(columnIndexOrThrow10);
                    int i7 = columnIndexOrThrow2;
                    String string3 = query.getString(columnIndexOrThrow11);
                    Intrinsics.checkNotNullExpressionValue(string3, str);
                    if (query.getInt(columnIndexOrThrow12) != 0) {
                        i = columnIndexOrThrow3;
                        z = true;
                    } else {
                        i = columnIndexOrThrow3;
                        z = false;
                    }
                    int i8 = i2;
                    int i9 = columnIndexOrThrow12;
                    String string4 = query.getString(i8);
                    Intrinsics.checkNotNullExpressionValue(string4, str);
                    int i10 = columnIndexOrThrow14;
                    int i11 = columnIndexOrThrow4;
                    String string5 = query.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string5, str);
                    String str2 = str;
                    int i12 = columnIndexOrThrow15;
                    int i13 = query.getInt(i12);
                    columnIndexOrThrow15 = i12;
                    int i14 = columnIndexOrThrow16;
                    columnIndexOrThrow16 = i14;
                    arrayList.add(new AiSportRecordEntity(i3, string, i4, j, j2, j3, string2, i6, j4, j5, string3, z, string4, string5, i13, query.getInt(i14)));
                    columnIndexOrThrow4 = i11;
                    columnIndexOrThrow = i5;
                    columnIndexOrThrow2 = i7;
                    columnIndexOrThrow3 = i;
                    str = str2;
                    columnIndexOrThrow14 = i10;
                    columnIndexOrThrow12 = i9;
                    i2 = i8;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                query.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = acquire;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    @NotNull
    public List<AiSportRecordEntity> queryRecord(int userId, int sportId) {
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
        String str = "getString(...)";
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM AiSportRecord WHERE user_id = ? AND sport_id = ? ORDER BY time_stamp DESC", 2);
        acquire.bindLong(1, userId);
        acquire.bindLong(2, sportId);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "sport_id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "sport_name");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "score");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time_consume");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "consume");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "time_stamp");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "about_video_up_id");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "video_path");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "isCompressionFileSuccess");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "compression_path");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "taskId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "uId");
            int i = columnIndexOrThrow13;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                int i2 = query.getInt(columnIndexOrThrow);
                String string = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string, str);
                int i3 = query.getInt(columnIndexOrThrow3);
                long j = query.getLong(columnIndexOrThrow4);
                long j2 = query.getLong(columnIndexOrThrow5);
                long j3 = query.getLong(columnIndexOrThrow6);
                int i4 = columnIndexOrThrow;
                String string2 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string2, str);
                int i5 = query.getInt(columnIndexOrThrow8);
                long j4 = query.getLong(columnIndexOrThrow9);
                long j5 = query.getLong(columnIndexOrThrow10);
                int i6 = columnIndexOrThrow2;
                String string3 = query.getString(columnIndexOrThrow11);
                Intrinsics.checkNotNullExpressionValue(string3, str);
                int i7 = columnIndexOrThrow12;
                boolean z = query.getInt(columnIndexOrThrow12) != 0;
                int i8 = i;
                int i9 = columnIndexOrThrow11;
                String string4 = query.getString(i8);
                Intrinsics.checkNotNullExpressionValue(string4, str);
                int i10 = columnIndexOrThrow14;
                int i11 = columnIndexOrThrow3;
                String string5 = query.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string5, str);
                String str2 = str;
                int i12 = columnIndexOrThrow15;
                int i13 = query.getInt(i12);
                columnIndexOrThrow15 = i12;
                int i14 = columnIndexOrThrow16;
                columnIndexOrThrow16 = i14;
                arrayList.add(new AiSportRecordEntity(i2, string, i3, j, j2, j3, string2, i5, j4, j5, string3, z, string4, string5, i13, query.getInt(i14)));
                columnIndexOrThrow3 = i11;
                columnIndexOrThrow = i4;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow12 = i7;
                str = str2;
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow11 = i9;
                i = i8;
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

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    @NotNull
    public List<AiSportRecordEntity> queryRecordBefore(int userId, int sportId, long startTimeStamp) {
        RoomSQLiteQuery roomSQLiteQuery;
        String str = "getString(...)";
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM AiSportRecord WHERE user_id = ? AND sport_id = ? AND time_stamp > ?", 3);
        acquire.bindLong(1, userId);
        acquire.bindLong(2, sportId);
        acquire.bindLong(3, startTimeStamp);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "sport_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "sport_name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "type");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "score");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time_consume");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "consume");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "time_stamp");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "about_video_up_id");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "video_path");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "isCompressionFileSuccess");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "compression_path");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "taskId");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "uId");
                int i = columnIndexOrThrow13;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    int i2 = query.getInt(columnIndexOrThrow);
                    String string = query.getString(columnIndexOrThrow2);
                    Intrinsics.checkNotNullExpressionValue(string, str);
                    int i3 = query.getInt(columnIndexOrThrow3);
                    long j = query.getLong(columnIndexOrThrow4);
                    long j2 = query.getLong(columnIndexOrThrow5);
                    long j3 = query.getLong(columnIndexOrThrow6);
                    int i4 = columnIndexOrThrow;
                    String string2 = query.getString(columnIndexOrThrow7);
                    Intrinsics.checkNotNullExpressionValue(string2, str);
                    int i5 = query.getInt(columnIndexOrThrow8);
                    long j4 = query.getLong(columnIndexOrThrow9);
                    long j5 = query.getLong(columnIndexOrThrow10);
                    int i6 = columnIndexOrThrow2;
                    String string3 = query.getString(columnIndexOrThrow11);
                    Intrinsics.checkNotNullExpressionValue(string3, str);
                    int i7 = columnIndexOrThrow12;
                    boolean z = query.getInt(columnIndexOrThrow12) != 0;
                    int i8 = i;
                    int i9 = columnIndexOrThrow11;
                    String string4 = query.getString(i8);
                    Intrinsics.checkNotNullExpressionValue(string4, str);
                    int i10 = columnIndexOrThrow14;
                    int i11 = columnIndexOrThrow3;
                    String string5 = query.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string5, str);
                    String str2 = str;
                    int i12 = columnIndexOrThrow15;
                    int i13 = query.getInt(i12);
                    columnIndexOrThrow15 = i12;
                    int i14 = columnIndexOrThrow16;
                    columnIndexOrThrow16 = i14;
                    arrayList.add(new AiSportRecordEntity(i2, string, i3, j, j2, j3, string2, i5, j4, j5, string3, z, string4, string5, i13, query.getInt(i14)));
                    columnIndexOrThrow3 = i11;
                    columnIndexOrThrow14 = i10;
                    columnIndexOrThrow11 = i9;
                    columnIndexOrThrow = i4;
                    columnIndexOrThrow2 = i6;
                    columnIndexOrThrow12 = i7;
                    i = i8;
                    str = str2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                query.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = acquire;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    @NotNull
    public List<AiSportRecordEntity> queryRecordSection(int userId, int sportId, long startTimeStamp, long endTimeStamp) {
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
        String str = "getString(...)";
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM AiSportRecord WHERE user_id = ? AND sport_id = ? AND time_stamp > ? AND time_stamp > ?", 4);
        acquire.bindLong(1, userId);
        acquire.bindLong(2, sportId);
        acquire.bindLong(3, startTimeStamp);
        acquire.bindLong(4, endTimeStamp);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "sport_id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "sport_name");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "score");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time_consume");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "consume");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "time_stamp");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "about_video_up_id");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "video_path");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "isCompressionFileSuccess");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "compression_path");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "taskId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "uId");
            int i = columnIndexOrThrow13;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                int i2 = query.getInt(columnIndexOrThrow);
                String string = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string, str);
                int i3 = query.getInt(columnIndexOrThrow3);
                long j = query.getLong(columnIndexOrThrow4);
                long j2 = query.getLong(columnIndexOrThrow5);
                long j3 = query.getLong(columnIndexOrThrow6);
                int i4 = columnIndexOrThrow;
                String string2 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string2, str);
                int i5 = query.getInt(columnIndexOrThrow8);
                long j4 = query.getLong(columnIndexOrThrow9);
                long j5 = query.getLong(columnIndexOrThrow10);
                int i6 = columnIndexOrThrow2;
                String string3 = query.getString(columnIndexOrThrow11);
                Intrinsics.checkNotNullExpressionValue(string3, str);
                int i7 = columnIndexOrThrow12;
                boolean z = query.getInt(columnIndexOrThrow12) != 0;
                int i8 = columnIndexOrThrow11;
                int i9 = i;
                String string4 = query.getString(i9);
                Intrinsics.checkNotNullExpressionValue(string4, str);
                int i10 = columnIndexOrThrow14;
                int i11 = columnIndexOrThrow3;
                String string5 = query.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string5, str);
                String str2 = str;
                int i12 = columnIndexOrThrow15;
                int i13 = query.getInt(i12);
                columnIndexOrThrow15 = i12;
                int i14 = columnIndexOrThrow16;
                columnIndexOrThrow16 = i14;
                arrayList.add(new AiSportRecordEntity(i2, string, i3, j, j2, j3, string2, i5, j4, j5, string3, z, string4, string5, i13, query.getInt(i14)));
                columnIndexOrThrow3 = i11;
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow = i4;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow12 = i7;
                str = str2;
                columnIndexOrThrow11 = i8;
                i = i9;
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

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    public void update(@NotNull AiSportRecordEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfAiSportRecordEntity.handle(entity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    public void updateRecordState(long timeStamp, long aboutVideoUpId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfUpdateRecordState.acquire();
        acquire.bindLong(1, aboutVideoUpId);
        acquire.bindLong(2, timeStamp);
        try {
            this.__db.beginTransaction();
            try {
                acquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfUpdateRecordState.release(acquire);
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    @Nullable
    public AiSportRecordEntity updateRecordStateId(long aboutVideoUpId) {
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
        AiSportRecordEntity aiSportRecordEntity;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM AiSportRecord WHERE about_video_up_id = ?", 1);
        acquire.bindLong(1, aboutVideoUpId);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "sport_id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "sport_name");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "type");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "score");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time_consume");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "consume");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "time_stamp");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "about_video_up_id");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "video_path");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "isCompressionFileSuccess");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "compression_path");
            roomSQLiteQuery = acquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "taskId");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "uId");
            if (query.moveToFirst()) {
                int i = query.getInt(columnIndexOrThrow);
                String string = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                int i2 = query.getInt(columnIndexOrThrow3);
                long j = query.getLong(columnIndexOrThrow4);
                long j2 = query.getLong(columnIndexOrThrow5);
                long j3 = query.getLong(columnIndexOrThrow6);
                String string2 = query.getString(columnIndexOrThrow7);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int i3 = query.getInt(columnIndexOrThrow8);
                long j4 = query.getLong(columnIndexOrThrow9);
                long j5 = query.getLong(columnIndexOrThrow10);
                String string3 = query.getString(columnIndexOrThrow11);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                boolean z = query.getInt(columnIndexOrThrow12) != 0;
                String string4 = query.getString(columnIndexOrThrow13);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = query.getString(columnIndexOrThrow14);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                aiSportRecordEntity = new AiSportRecordEntity(i, string, i2, j, j2, j3, string2, i3, j4, j5, string3, z, string4, string5, query.getInt(columnIndexOrThrow15), query.getInt(columnIndexOrThrow16));
            } else {
                aiSportRecordEntity = null;
            }
            query.close();
            roomSQLiteQuery.release();
            return aiSportRecordEntity;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.AiSportRecordDao
    public void delete(int userId, long recordId) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
        acquire.bindLong(1, userId);
        acquire.bindLong(2, recordId);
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
