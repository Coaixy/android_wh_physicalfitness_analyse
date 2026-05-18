package com.zjwh.android_wh_physicalfitness.utils.music;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePackId;", "", "wireKey", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getWireKey", "()Ljava/lang/String;", "STANDARD_FEMALE", "STANDARD_MALE", "ANIME_ACGN", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class VoicePackId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VoicePackId[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String wireKey;
    public static final VoicePackId STANDARD_FEMALE = new VoicePackId("STANDARD_FEMALE", 0, "standard_female");
    public static final VoicePackId STANDARD_MALE = new VoicePackId("STANDARD_MALE", 1, "standard_male");
    public static final VoicePackId ANIME_ACGN = new VoicePackId("ANIME_ACGN", 2, "anime_acgn");

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePackId$Companion;", "", "()V", "fromWireKey", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoicePackId;", "key", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nVoicePackId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoicePackId.kt\ncom/zjwh/android_wh_physicalfitness/utils/music/VoicePackId$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final VoicePackId fromWireKey(@NotNull String key) {
            Object obj;
            Intrinsics.checkNotNullParameter(key, "key");
            Iterator<E> it = VoicePackId.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((VoicePackId) obj).getWireKey(), key)) {
                    break;
                }
            }
            return (VoicePackId) obj;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ VoicePackId[] $values() {
        return new VoicePackId[]{STANDARD_FEMALE, STANDARD_MALE, ANIME_ACGN};
    }

    static {
        VoicePackId[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    private VoicePackId(String str, int i, String str2) {
        this.wireKey = str2;
    }

    @NotNull
    public static EnumEntries<VoicePackId> getEntries() {
        return $ENTRIES;
    }

    public static VoicePackId valueOf(String str) {
        return (VoicePackId) Enum.valueOf(VoicePackId.class, str);
    }

    public static VoicePackId[] values() {
        return (VoicePackId[]) $VALUES.clone();
    }

    @NotNull
    public final String getWireKey() {
        return this.wireKey;
    }
}
