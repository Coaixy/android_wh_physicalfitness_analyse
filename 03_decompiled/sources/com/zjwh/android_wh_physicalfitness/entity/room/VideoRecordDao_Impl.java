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
import com.umeng.socialize.common.SocializeConstants;
import com.zjwh.android_wh_physicalfitness.entity.ai.VideoRecordEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/VideoRecordDao_Impl;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/VideoRecordDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "__deletionAdapterOfVideoRecordEntity", "Landroidx/room/EntityDeletionOrUpdateAdapter;", "Lcom/zjwh/android_wh_physicalfitness/entity/ai/VideoRecordEntity;", "__insertionAdapterOfVideoRecordEntity", "Landroidx/room/EntityInsertionAdapter;", "__preparedStmtOfDelete", "Landroidx/room/SharedSQLiteStatement;", "__updateAdapterOfVideoRecordEntity", "addRecord", "", "recordEntity", Launcher.Method.DELETE_CALLBACK, "recordId", "", "studentId", "queryRecord", "update", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class VideoRecordDao_Impl implements VideoRecordDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<VideoRecordEntity> __deletionAdapterOfVideoRecordEntity;

    @NotNull
    private final EntityInsertionAdapter<VideoRecordEntity> __insertionAdapterOfVideoRecordEntity;

    @NotNull
    private final SharedSQLiteStatement __preparedStmtOfDelete;

    @NotNull
    private final EntityDeletionOrUpdateAdapter<VideoRecordEntity> __updateAdapterOfVideoRecordEntity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/VideoRecordDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public VideoRecordDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertionAdapterOfVideoRecordEntity = new EntityInsertionAdapter<VideoRecordEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "INSERT OR ABORT INTO `VideoRecord` (`record_id`,`user_id`,`local_path`,`remote_path`,`time_stamp`,`uId`,`isUploadSuccess`) VALUES (?,?,?,?,?,nullif(?, 0),?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull VideoRecordEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindString(1, entity.getRecordId());
                statement.bindString(2, entity.getUserId());
                statement.bindString(3, entity.getLocalPath());
                statement.bindString(4, entity.getRemotePath());
                statement.bindLong(5, entity.getTimeStamp());
                statement.bindLong(6, entity.getUId());
                statement.bindLong(7, entity.getIsUploadSuccess() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfVideoRecordEntity = new EntityDeletionOrUpdateAdapter<VideoRecordEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM `VideoRecord` WHERE `uId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull VideoRecordEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindLong(1, entity.getUId());
            }
        };
        this.__updateAdapterOfVideoRecordEntity = new EntityDeletionOrUpdateAdapter<VideoRecordEntity>(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "UPDATE OR ABORT `VideoRecord` SET `record_id` = ?,`user_id` = ?,`local_path` = ?,`remote_path` = ?,`time_stamp` = ?,`uId` = ?,`isUploadSuccess` = ? WHERE `uId` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(@NotNull SupportSQLiteStatement statement, @NotNull VideoRecordEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.bindString(1, entity.getRecordId());
                statement.bindString(2, entity.getUserId());
                statement.bindString(3, entity.getLocalPath());
                statement.bindString(4, entity.getRemotePath());
                statement.bindLong(5, entity.getTimeStamp());
                statement.bindLong(6, entity.getUId());
                statement.bindLong(7, entity.getIsUploadSuccess() ? 1L : 0L);
                statement.bindLong(8, entity.getUId());
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) { // from class: com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            @NotNull
            public String createQuery() {
                return "DELETE FROM VideoRecord WHERE record_id = ? AND user_id = ?";
            }
        };
    }

    @JvmStatic
    @NotNull
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao
    public void addRecord(@NotNull VideoRecordEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfVideoRecordEntity.insert((EntityInsertionAdapter<VideoRecordEntity>) recordEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao
    public void delete(@NotNull VideoRecordEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfVideoRecordEntity.handle(recordEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao
    @Nullable
    public VideoRecordEntity queryRecord(@NotNull String recordId, @NotNull String studentId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(studentId, "studentId");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM VideoRecord WHERE record_id LIKE ? AND user_id LIKE ? LIMIT 1", 2);
        boolean z = true;
        acquire.bindString(1, recordId);
        acquire.bindString(2, studentId);
        this.__db.assertNotSuspendingTransaction();
        VideoRecordEntity videoRecordEntity = null;
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, SocializeConstants.TENCENT_UID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "local_path");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "remote_path");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time_stamp");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "uId");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "isUploadSuccess");
            if (query.moveToFirst()) {
                String string = query.getString(columnIndexOrThrow);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = query.getString(columnIndexOrThrow2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = query.getString(columnIndexOrThrow3);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = query.getString(columnIndexOrThrow4);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                VideoRecordEntity videoRecordEntity2 = new VideoRecordEntity(string, string2, string3, string4, query.getLong(columnIndexOrThrow5), query.getInt(columnIndexOrThrow6));
                if (query.getInt(columnIndexOrThrow7) == 0) {
                    z = false;
                }
                videoRecordEntity2.setUploadSuccess(z);
                videoRecordEntity = videoRecordEntity2;
            }
            return videoRecordEntity;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao
    public void update(@NotNull VideoRecordEntity recordEntity) {
        Intrinsics.checkNotNullParameter(recordEntity, "recordEntity");
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfVideoRecordEntity.handle(recordEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.VideoRecordDao
    public void delete(@NotNull String recordId, @NotNull String studentId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(studentId, "studentId");
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement acquire = this.__preparedStmtOfDelete.acquire();
        acquire.bindString(1, recordId);
        acquire.bindString(2, studentId);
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
