package com.zjwh.android_wh_physicalfitness.utils.rundata;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao;
import com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao_Impl;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao_Impl;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0016J\u0016\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00170\u001aH\u0016J*\u0010\u001b\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u0017\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u00170\u00130\u0016H\u0014J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase_Impl;", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase;", "()V", "_runConsumptionDao", "Lkotlin/Lazy;", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunConsumptionDao;", "_runDataDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao;", "_runDataFlowDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataFlowDao;", "clearAllTables", "", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "createOpenHelper", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", b.X, "Landroidx/room/DatabaseConfiguration;", "getAutoMigrations", "", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "", "Ljava/lang/Class;", "Landroidx/room/migration/AutoMigrationSpec;", "getRequiredAutoMigrationSpecs", "", "getRequiredTypeConverters", "", "runConsumptionDao", "runDataFlowDao", "videoRecordDao", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunDataDatabase_Impl extends RunDataDatabase {

    @NotNull
    private final Lazy<RunDataDao> _runDataDao = LazyKt.lazy(new Function0<RunDataDao_Impl>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase_Impl$_runDataDao$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RunDataDao_Impl invoke() {
            return new RunDataDao_Impl(RunDataDatabase_Impl.this);
        }
    });

    @NotNull
    private final Lazy<RunDataFlowDao> _runDataFlowDao = LazyKt.lazy(new Function0<RunDataFlowDao_Impl>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase_Impl$_runDataFlowDao$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RunDataFlowDao_Impl invoke() {
            return new RunDataFlowDao_Impl(RunDataDatabase_Impl.this);
        }
    });

    @NotNull
    private final Lazy<RunConsumptionDao> _runConsumptionDao = LazyKt.lazy(new Function0<RunConsumptionDao_Impl>() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase_Impl$_runConsumptionDao$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RunConsumptionDao_Impl invoke() {
            return new RunConsumptionDao_Impl(RunDataDatabase_Impl.this);
        }
    });

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `RunData`");
            writableDatabase.execSQL("DELETE FROM `RunConsumption`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "RunData", "RunConsumption");
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public SupportSQLiteOpenHelper createOpenHelper(@NotNull DatabaseConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.INSTANCE.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase_Impl$createOpenHelper$_openCallback$1
            {
                super(7);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(@NotNull SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("CREATE TABLE IF NOT EXISTS `RunData` (`rrid` TEXT NOT NULL, `uuid` TEXT NOT NULL, `uid` TEXT NOT NULL, `run_data` TEXT NOT NULL, `step_freq_json` TEXT NOT NULL, `speed_json` TEXT NOT NULL, `segment_json` TEXT NOT NULL, `fixed_point_json` TEXT NOT NULL, `runFaceCheck` TEXT, `type` TEXT NOT NULL, `upload_success` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `file` TEXT, `laps_json` TEXT, `runId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `isUploadSuccess` INTEGER NOT NULL)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `RunConsumption` (`session_timestamp` INTEGER NOT NULL, `segment_start_sec` INTEGER NOT NULL, `delta_kcal` INTEGER NOT NULL, `total_kcal` INTEGER NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd0561fa4a7fdb9a6c6d53d0e161aac37')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(@NotNull SupportSQLiteDatabase db) {
                List list;
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("DROP TABLE IF EXISTS `RunData`");
                db.execSQL("DROP TABLE IF EXISTS `RunConsumption`");
                list = ((RoomDatabase) RunDataDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(@NotNull SupportSQLiteDatabase db) {
                List list;
                Intrinsics.checkNotNullParameter(db, "db");
                list = ((RoomDatabase) RunDataDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(@NotNull SupportSQLiteDatabase db) {
                List list;
                Intrinsics.checkNotNullParameter(db, "db");
                ((RoomDatabase) RunDataDatabase_Impl.this).mDatabase = db;
                RunDataDatabase_Impl.this.internalInitInvalidationTracker(db);
                list = ((RoomDatabase) RunDataDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(@NotNull SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(@NotNull SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            @NotNull
            public RoomOpenHelper.ValidationResult onValidateSchema(@NotNull SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                HashMap hashMap = new HashMap(16);
                hashMap.put("rrid", new TableInfo.Column("rrid", "TEXT", true, 0, null, 1));
                hashMap.put(Constant.MAP_KEY_UUID, new TableInfo.Column(Constant.MAP_KEY_UUID, "TEXT", true, 0, null, 1));
                hashMap.put("uid", new TableInfo.Column("uid", "TEXT", true, 0, null, 1));
                hashMap.put("run_data", new TableInfo.Column("run_data", "TEXT", true, 0, null, 1));
                hashMap.put("step_freq_json", new TableInfo.Column("step_freq_json", "TEXT", true, 0, null, 1));
                hashMap.put("speed_json", new TableInfo.Column("speed_json", "TEXT", true, 0, null, 1));
                hashMap.put("segment_json", new TableInfo.Column("segment_json", "TEXT", true, 0, null, 1));
                hashMap.put("fixed_point_json", new TableInfo.Column("fixed_point_json", "TEXT", true, 0, null, 1));
                hashMap.put("runFaceCheck", new TableInfo.Column("runFaceCheck", "TEXT", false, 0, null, 1));
                hashMap.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                hashMap.put("upload_success", new TableInfo.Column("upload_success", "INTEGER", true, 0, null, 1));
                hashMap.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                hashMap.put("file", new TableInfo.Column("file", "TEXT", false, 0, null, 1));
                hashMap.put("laps_json", new TableInfo.Column("laps_json", "TEXT", false, 0, null, 1));
                hashMap.put("runId", new TableInfo.Column("runId", "INTEGER", true, 1, null, 1));
                hashMap.put("isUploadSuccess", new TableInfo.Column("isUploadSuccess", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("RunData", hashMap, new HashSet(0), new HashSet(0));
                TableInfo.Companion companion = TableInfo.INSTANCE;
                TableInfo read = companion.read(db, "RunData");
                if (!tableInfo.equals(read)) {
                    return new RoomOpenHelper.ValidationResult(false, "RunData(com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + read);
                }
                HashMap hashMap2 = new HashMap(5);
                hashMap2.put("session_timestamp", new TableInfo.Column("session_timestamp", "INTEGER", true, 0, null, 1));
                hashMap2.put("segment_start_sec", new TableInfo.Column("segment_start_sec", "INTEGER", true, 0, null, 1));
                hashMap2.put("delta_kcal", new TableInfo.Column("delta_kcal", "INTEGER", true, 0, null, 1));
                hashMap2.put("total_kcal", new TableInfo.Column("total_kcal", "INTEGER", true, 0, null, 1));
                hashMap2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                TableInfo tableInfo2 = new TableInfo("RunConsumption", hashMap2, new HashSet(0), new HashSet(0));
                TableInfo read2 = companion.read(db, "RunConsumption");
                if (tableInfo2.equals(read2)) {
                    return new RoomOpenHelper.ValidationResult(true, null);
                }
                return new RoomOpenHelper.ValidationResult(false, "RunConsumption(com.zjwh.android_wh_physicalfitness.entity.rundata.RunConsumptionEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + read2);
            }
        }, "d0561fa4a7fdb9a6c6d53d0e161aac37", "1ebe5c312c8e3f917632fd21a4c45ce5")).build());
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public List<Migration> getAutoMigrations(@NotNull Map<Class<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NotNull
    public Map<Class<? extends Object>, List<Class<? extends Object>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(RunDataDao.class, RunDataDao_Impl.INSTANCE.getRequiredConverters());
        hashMap.put(RunDataFlowDao.class, RunDataFlowDao_Impl.INSTANCE.getRequiredConverters());
        hashMap.put(RunConsumptionDao.class, RunConsumptionDao_Impl.INSTANCE.getRequiredConverters());
        return hashMap;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase
    @NotNull
    public RunConsumptionDao runConsumptionDao() {
        return this._runConsumptionDao.getValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase
    @NotNull
    public RunDataFlowDao runDataFlowDao() {
        return this._runDataFlowDao.getValue();
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase
    @NotNull
    public RunDataDao videoRecordDao() {
        return this._runDataDao.getValue();
    }
}
