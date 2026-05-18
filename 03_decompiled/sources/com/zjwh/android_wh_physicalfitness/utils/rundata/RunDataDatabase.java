package com.zjwh.android_wh_physicalfitness.utils.rundata;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.zjwh.android_wh_physicalfitness.entity.room.RunConsumptionDao;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataDao;
import com.zjwh.android_wh_physicalfitness.entity.room.RunDataFlowDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunConsumptionEntity;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Database(entities = {RunDataEntity.class, RunConsumptionEntity.class}, exportSchema = false, version = 7)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase;", "Landroidx/room/RoomDatabase;", "()V", "runConsumptionDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunConsumptionDao;", "runDataFlowDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataFlowDao;", "videoRecordDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunDataDao;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class RunDataDatabase extends RoomDatabase {

    @Nullable
    private static volatile RunDataDatabase INSTANCE;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final RunDataDatabase$Companion$migration_1_to_2$1 migration_1_to_2 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase$Companion$migration_1_to_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE RunData ADD COLUMN timestamp INTEGER NOT NULL DEFAULT 0");
        }
    };

    @NotNull
    private static final RunDataDatabase$Companion$migration_2_to_3$1 migration_2_to_3 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase$Companion$migration_2_to_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE RunData ADD COLUMN file TEXT");
        }
    };

    @NotNull
    private static final RunDataDatabase$Companion$migration_3_to_4$1 migration_3_to_4 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase$Companion$migration_3_to_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE RunData ADD COLUMN runFaceCheck TEXT ");
        }
    };

    @NotNull
    private static final RunDataDatabase$Companion$migration_4_to_5$1 migration_4_to_5 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase$Companion$migration_4_to_5$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
        }
    };

    @NotNull
    private static final RunDataDatabase$Companion$migration_5_to_6$1 migration_5_to_6 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase$Companion$migration_5_to_6$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS RunConsumption (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    session_timestamp INTEGER NOT NULL,\n    segment_start_sec INTEGER NOT NULL,\n    delta_kcal INTEGER NOT NULL,\n    total_kcal INTEGER NOT NULL\n)");
        }
    };

    @NotNull
    private static final RunDataDatabase$Companion$migration_6_to_7$1 migration_6_to_7 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunDataDatabase$Companion$migration_6_to_7$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE RunData ADD COLUMN laps_json TEXT ");
        }
    };

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0006\u0006\t\f\u000f\u0012\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase;", "migration_1_to_2", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_1_to_2$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_1_to_2$1;", "migration_2_to_3", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_2_to_3$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_2_to_3$1;", "migration_3_to_4", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_3_to_4$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_3_to_4$1;", "migration_4_to_5", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_4_to_5$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_4_to_5$1;", "migration_5_to_6", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_5_to_6$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_5_to_6$1;", "migration_6_to_7", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_6_to_7$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunDataDatabase$Companion$migration_6_to_7$1;", "getDatabase", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RunDataDatabase getDatabase(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            RunDataDatabase runDataDatabase = RunDataDatabase.INSTANCE;
            if (runDataDatabase == null) {
                synchronized (this) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    runDataDatabase = (RunDataDatabase) Room.databaseBuilder(applicationContext, RunDataDatabase.class, "run_data_database").addMigrations(RunDataDatabase.migration_1_to_2, RunDataDatabase.migration_2_to_3, RunDataDatabase.migration_3_to_4, RunDataDatabase.migration_4_to_5, RunDataDatabase.migration_5_to_6, RunDataDatabase.migration_6_to_7).build();
                    Companion companion = RunDataDatabase.INSTANCE;
                    RunDataDatabase.INSTANCE = runDataDatabase;
                }
            }
            return runDataDatabase;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract RunConsumptionDao runConsumptionDao();

    @NotNull
    public abstract RunDataFlowDao runDataFlowDao();

    @NotNull
    public abstract RunDataDao videoRecordDao();
}
