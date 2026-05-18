package com.zjwh.android_wh_physicalfitness.utils.rundata;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Database(entities = {RunFaceCheckEntity.class}, exportSchema = false, version = 4)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase;", "Landroidx/room/RoomDatabase;", "()V", "runFaceCheckDao", "Lcom/zjwh/android_wh_physicalfitness/entity/room/RunFaceCheckDao;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class RunFaceCheckDatabase extends RoomDatabase {

    @Nullable
    private static volatile RunFaceCheckDatabase INSTANCE;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final RunFaceCheckDatabase$Companion$MIGRATION_1_2$1 MIGRATION_1_2 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase$Companion$MIGRATION_1_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE runFaceCheck ADD COLUMN failure_reason INTEGER NOT NULL DEFAULT 0");
            database.execSQL("ALTER TABLE runFaceCheck ADD COLUMN server_check_status INTEGER NOT NULL DEFAULT 0");
        }
    };

    @NotNull
    private static final RunFaceCheckDatabase$Companion$MIGRATION_2_3$1 MIGRATION_2_3 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase$Companion$MIGRATION_2_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE runFaceCheck ADD COLUMN verifyType INTEGER NOT NULL DEFAULT 1");
        }
    };

    @NotNull
    private static final RunFaceCheckDatabase$Companion$MIGRATION_3_4$1 MIGRATION_3_4 = new Migration() { // from class: com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase$Companion$MIGRATION_3_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(@NotNull SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE runFaceCheck ADD COLUMN uuid TEXT NOT NULL DEFAULT ''");
        }
    };

    @Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0003\u0006\t\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase;", "MIGRATION_1_2", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion$MIGRATION_1_2$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion$MIGRATION_1_2$1;", "MIGRATION_2_3", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion$MIGRATION_2_3$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion$MIGRATION_2_3$1;", "MIGRATION_3_4", "com/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion$MIGRATION_3_4$1", "Lcom/zjwh/android_wh_physicalfitness/utils/rundata/RunFaceCheckDatabase$Companion$MIGRATION_3_4$1;", "getDatabase", "context", "Landroid/content/Context;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RunFaceCheckDatabase getDatabase(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            RunFaceCheckDatabase runFaceCheckDatabase = RunFaceCheckDatabase.INSTANCE;
            if (runFaceCheckDatabase == null) {
                synchronized (this) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    runFaceCheckDatabase = (RunFaceCheckDatabase) Room.databaseBuilder(applicationContext, RunFaceCheckDatabase.class, "run_face_check_database").addMigrations(RunFaceCheckDatabase.MIGRATION_1_2, RunFaceCheckDatabase.MIGRATION_2_3, RunFaceCheckDatabase.MIGRATION_3_4).build();
                    Companion companion = RunFaceCheckDatabase.INSTANCE;
                    RunFaceCheckDatabase.INSTANCE = runFaceCheckDatabase;
                }
            }
            return runFaceCheckDatabase;
        }

        private Companion() {
        }
    }

    @NotNull
    public abstract RunFaceCheckDao runFaceCheckDao();
}
