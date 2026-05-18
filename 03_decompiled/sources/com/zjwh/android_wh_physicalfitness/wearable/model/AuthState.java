package com.zjwh.android_wh_physicalfitness.wearable.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/wearable/model/AuthState;", "", "(Ljava/lang/String;I)V", "NOT_REQUESTED", "REQUESTING", "GRANTED", "PARTIAL", "DENIED", "REVOKED", "wearable_core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AuthState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthState[] $VALUES;
    public static final AuthState NOT_REQUESTED = new AuthState("NOT_REQUESTED", 0);
    public static final AuthState REQUESTING = new AuthState("REQUESTING", 1);
    public static final AuthState GRANTED = new AuthState("GRANTED", 2);
    public static final AuthState PARTIAL = new AuthState("PARTIAL", 3);
    public static final AuthState DENIED = new AuthState("DENIED", 4);
    public static final AuthState REVOKED = new AuthState("REVOKED", 5);

    private static final /* synthetic */ AuthState[] $values() {
        return new AuthState[]{NOT_REQUESTED, REQUESTING, GRANTED, PARTIAL, DENIED, REVOKED};
    }

    static {
        AuthState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AuthState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AuthState> getEntries() {
        return $ENTRIES;
    }

    public static AuthState valueOf(String str) {
        return (AuthState) Enum.valueOf(AuthState.class, str);
    }

    public static AuthState[] values() {
        return (AuthState[]) $VALUES.clone();
    }
}
