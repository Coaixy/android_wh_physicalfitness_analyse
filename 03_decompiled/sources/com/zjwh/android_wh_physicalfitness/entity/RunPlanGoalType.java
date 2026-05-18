package com.zjwh.android_wh_physicalfitness.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/RunPlanGoalType;", "", "description", "", "icon", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getIcon", "WEIGHT_LOSS", "IMPROVE_RUNNING", "MAINTAIN_HEALTH", "COMPLETE_TASK", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunPlanGoalType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RunPlanGoalType[] $VALUES;

    @NotNull
    private final String description;

    @NotNull
    private final String icon;
    public static final RunPlanGoalType WEIGHT_LOSS = new RunPlanGoalType("WEIGHT_LOSS", 0, "减脂减重", "💪");
    public static final RunPlanGoalType IMPROVE_RUNNING = new RunPlanGoalType("IMPROVE_RUNNING", 1, "提升跑步能力", "🏃");
    public static final RunPlanGoalType MAINTAIN_HEALTH = new RunPlanGoalType("MAINTAIN_HEALTH", 2, "保持健康", "🔅");
    public static final RunPlanGoalType COMPLETE_TASK = new RunPlanGoalType("COMPLETE_TASK", 3, "只想完成学期任务", "🎯");

    private static final /* synthetic */ RunPlanGoalType[] $values() {
        return new RunPlanGoalType[]{WEIGHT_LOSS, IMPROVE_RUNNING, MAINTAIN_HEALTH, COMPLETE_TASK};
    }

    static {
        RunPlanGoalType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RunPlanGoalType(String str, int i, String str2, String str3) {
        this.description = str2;
        this.icon = str3;
    }

    @NotNull
    public static EnumEntries<RunPlanGoalType> getEntries() {
        return $ENTRIES;
    }

    public static RunPlanGoalType valueOf(String str) {
        return (RunPlanGoalType) Enum.valueOf(RunPlanGoalType.class, str);
    }

    public static RunPlanGoalType[] values() {
        return (RunPlanGoalType[]) $VALUES.clone();
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }
}
