package com.zjwh.android_wh_physicalfitness.entity.run;

import com.zjwh.android_wh_physicalfitness.utils.MyRunningGoalStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001d\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005\u001a\u0012\u0010\u0006\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\u001a\n\u0010\t\u001a\u00020\u0001*\u00020\n\u001a\n\u0010\u000b\u001a\u00020\u0004*\u00020\f¨\u0006\r"}, d2 = {"displayToGoalsValue", "", "goalType", "displayValue", "", "(ILjava/lang/String;)Ljava/lang/Integer;", "optionToDisplay", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsTypeOptionsModel;", "value", "toApiRunType", "Lcom/zjwh/android_wh_physicalfitness/utils/MyRunningGoalStore$RunType;", "toDisplayString", "Lcom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsLastModel;", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunGoalsModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunGoalsModels.kt\ncom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsModelsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1549#2:160\n1620#2,3:161\n766#2:164\n857#2,2:165\n1549#2:167\n1620#2,3:168\n766#2:171\n857#2,2:172\n*S KotlinDebug\n*F\n+ 1 RunGoalsModels.kt\ncom/zjwh/android_wh_physicalfitness/entity/run/RunGoalsModelsKt\n*L\n95#1:160\n95#1:161,3\n95#1:164\n95#1:165,2\n119#1:167\n119#1:168,3\n119#1:171\n119#1:172,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class RunGoalsModelsKt {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MyRunningGoalStore.RunType.values().length];
            try {
                iArr[MyRunningGoalStore.RunType.CREDIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MyRunningGoalStore.RunType.FREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MyRunningGoalStore.RunType.OUTDOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public static final Integer displayToGoalsValue(int i, @NotNull String displayValue) {
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(displayValue, "displayValue");
        if (i == 1) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.trim((CharSequence) StringsKt.replace$default(displayValue, "公里", "", false, 4, (Object) null)).toString());
            if (doubleOrNull != null) {
                return Integer.valueOf((int) (doubleOrNull.doubleValue() * 1000));
            }
            return null;
        }
        if (i != 2) {
            if (i != 3) {
                return Integer.valueOf(Integer.parseInt(displayValue));
            }
            List split$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(StringsKt.trim((CharSequence) displayValue).toString(), "''", "'", false, 4, (Object) null), new String[]{"'", ":"}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
            Iterator it = split$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            String str = (String) CollectionsKt.getOrNull(arrayList2, 0);
            if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                int intValue = intOrNull.intValue();
                String str2 = (String) CollectionsKt.getOrNull(arrayList2, 1);
                if (str2 != null && (intOrNull2 = StringsKt.toIntOrNull(str2)) != null) {
                    r9 = intOrNull2.intValue();
                }
                if (intValue >= 0 && intValue < 24 && r9 >= 0 && r9 < 60) {
                    return Integer.valueOf((intValue * 60) + r9);
                }
            }
            return null;
        }
        if (StringsKt.endsWith$default(displayValue, "分钟", false, 2, (Object) null)) {
            Integer intOrNull3 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) StringsKt.replace$default(displayValue, "分钟", "", false, 4, (Object) null)).toString());
            if (intOrNull3 != null) {
                return Integer.valueOf(intOrNull3.intValue() * 60);
            }
            return null;
        }
        List split$default2 = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) displayValue).toString(), new String[]{":"}, false, 0, 6, (Object) null);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default2, 10));
        Iterator it2 = split$default2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (!StringsKt.isBlank((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        int size = arrayList4.size();
        if (size == 1) {
            return StringsKt.toIntOrNull((String) arrayList4.get(0));
        }
        if (size == 2) {
            Integer intOrNull4 = StringsKt.toIntOrNull((String) arrayList4.get(0));
            int intValue2 = intOrNull4 != null ? intOrNull4.intValue() : 0;
            Integer intOrNull5 = StringsKt.toIntOrNull((String) arrayList4.get(1));
            return Integer.valueOf((intValue2 * 60) + (intOrNull5 != null ? intOrNull5.intValue() : 0));
        }
        if (size != 3) {
            return null;
        }
        Integer intOrNull6 = StringsKt.toIntOrNull((String) arrayList4.get(0));
        int intValue3 = intOrNull6 != null ? intOrNull6.intValue() : 0;
        Integer intOrNull7 = StringsKt.toIntOrNull((String) arrayList4.get(1));
        int intValue4 = intOrNull7 != null ? intOrNull7.intValue() : 0;
        Integer intOrNull8 = StringsKt.toIntOrNull((String) arrayList4.get(2));
        return Integer.valueOf((intValue3 * 3600) + (intValue4 * 60) + (intOrNull8 != null ? intOrNull8.intValue() : 0));
    }

    @NotNull
    public static final String optionToDisplay(@NotNull RunGoalsTypeOptionsModel runGoalsTypeOptionsModel, int i) {
        Intrinsics.checkNotNullParameter(runGoalsTypeOptionsModel, "<this>");
        int goalType = runGoalsTypeOptionsModel.getGoalType();
        if (goalType == 1) {
            double d = i / 1000.0d;
            long j = (long) d;
            if (d == j) {
                return j + "公里";
            }
            return d + "公里";
        }
        if (goalType != 2) {
            if (goalType != 3) {
                return String.valueOf(i);
            }
            String format = String.format((i / 60) + "'%02d''", Arrays.copyOf(new Object[]{Integer.valueOf(i % 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        int i2 = i / 60;
        int i3 = i % 60;
        if (i3 == 0) {
            return i2 + "分钟";
        }
        int i4 = i / 3600;
        int i5 = (i % 3600) / 60;
        String format2 = i4 > 0 ? String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i3)}, 3)) : String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{0, Integer.valueOf(i5), Integer.valueOf(i3)}, 3));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return format2;
    }

    public static final int toApiRunType(@NotNull MyRunningGoalStore.RunType runType) {
        Intrinsics.checkNotNullParameter(runType, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[runType.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 6;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final String toDisplayString(@NotNull RunGoalsLastModel runGoalsLastModel) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(runGoalsLastModel, "<this>");
        int goalType = runGoalsLastModel.getGoalType();
        if (goalType == 1) {
            double goalValue = runGoalsLastModel.getGoalValue() / 1000.0d;
            long j = (long) goalValue;
            if (goalValue == j) {
                sb = new StringBuilder();
                sb.append(j);
            } else {
                sb = new StringBuilder();
                sb.append(goalValue);
            }
            sb.append("公里");
            return sb.toString();
        }
        if (goalType == 2) {
            int goalValue2 = runGoalsLastModel.getGoalValue();
            String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(goalValue2 / 3600), Integer.valueOf((goalValue2 % 3600) / 60), Integer.valueOf(goalValue2 % 60)}, 3));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }
        if (goalType != 3) {
            if (goalType != 4) {
                return String.valueOf(runGoalsLastModel.getGoalValue());
            }
            return runGoalsLastModel.getGoalValue() + " 千卡";
        }
        String format2 = String.format((runGoalsLastModel.getGoalValue() / 60) + "'%02d''", Arrays.copyOf(new Object[]{Integer.valueOf(runGoalsLastModel.getGoalValue() % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        return format2;
    }
}
