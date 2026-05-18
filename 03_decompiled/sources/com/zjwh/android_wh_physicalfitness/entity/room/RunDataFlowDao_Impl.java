package com.zjwh.android_wh_physicalfitness.entity.room;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006H\u0016J\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataFlowDao_Impl;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataFlowDao;", "__db", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;)V", "queryFlowAllRecorder", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "queryFlowNoUpload", "recordId", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunDataFlowDao_Impl implements RunDataFlowDao {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final RoomDatabase __db;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataFlowDao_Impl$Companion;", "", "()V", "getRequiredConverters", "", "Ljava/lang/Class;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public RunDataFlowDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
    }

    @JvmStatic
    @NotNull
    public static final List<Class<?>> getRequiredConverters() {
        return INSTANCE.getRequiredConverters();
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao
    @NotNull
    public Flow<List<RunDataEntity>> queryFlowAllRecorder() {
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData WHERE upload_success = '0' ", 0);
        return CoroutinesRoom.INSTANCE.createFlow(this.__db, false, new String[]{"RunData"}, new Callable<List<? extends RunDataEntity>>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao_Impl$queryFlowAllRecorder$1
            public final void finalize() {
                acquire.release();
            }

            @Override // java.util.concurrent.Callable
            @Nullable
            public List<? extends RunDataEntity> call() {
                RoomDatabase roomDatabase;
                int i;
                String string;
                String string2;
                int i2;
                String string3;
                int i3;
                String str = "getString(...)";
                roomDatabase = RunDataFlowDao_Impl.this.__db;
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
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
                    return arrayList;
                } finally {
                    query.close();
                }
            }
        });
    }

    @Override // com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao
    @NotNull
    public Flow<RunDataEntity> queryFlowNoUpload(@NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.INSTANCE.acquire("SELECT * FROM RunData WHERE uuid LIKE ? LIMIT 1", 1);
        acquire.bindString(1, recordId);
        return CoroutinesRoom.INSTANCE.createFlow(this.__db, false, new String[]{"RunData"}, new Callable<RunDataEntity>() { // from class: com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao_Impl$queryFlowNoUpload$1
            public final void finalize() {
                acquire.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            @Nullable
            public RunDataEntity call() {
                RoomDatabase roomDatabase;
                RunDataEntity runDataEntity;
                String string;
                int i;
                String string2;
                int i2;
                roomDatabase = RunDataFlowDao_Impl.this.__db;
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rrid");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, Constant.MAP_KEY_UUID);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "uid");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "run_data");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "step_freq_json");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "speed_json");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "segment_json");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "fixed_point_json");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "runFaceCheck");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "upload_success");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "timestamp");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "file");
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
                    return runDataEntity;
                } finally {
                    query.close();
                }
            }
        });
    }
}
