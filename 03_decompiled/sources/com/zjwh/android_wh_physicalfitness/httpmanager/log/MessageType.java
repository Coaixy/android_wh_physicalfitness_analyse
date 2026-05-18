package com.zjwh.android_wh_physicalfitness.httpmanager.log;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/log/MessageType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "REQUEST_URL", "REQUEST_TIME", "REQUEST_METHOD", "REQUEST_HEADER", "REQUEST_BODY", "REQUEST_END", "RESPONSE_TIME", "RESPONSE_STATUS", "RESPONSE_HEADER", "RESPONSE_BODY", "RESPONSE_END", "RESPONSE_ERROR", "UNKNOWN", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class MessageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MessageType[] $VALUES;

    @NotNull
    private String type;
    public static final MessageType REQUEST_URL = new MessageType("REQUEST_URL", 0, "RQU");
    public static final MessageType REQUEST_TIME = new MessageType("REQUEST_TIME", 1, "RQT");
    public static final MessageType REQUEST_METHOD = new MessageType("REQUEST_METHOD", 2, "RQM");
    public static final MessageType REQUEST_HEADER = new MessageType("REQUEST_HEADER", 3, "RQH");
    public static final MessageType REQUEST_BODY = new MessageType("REQUEST_BODY", 4, "RQB");
    public static final MessageType REQUEST_END = new MessageType("REQUEST_END", 5, "RQD");
    public static final MessageType RESPONSE_TIME = new MessageType("RESPONSE_TIME", 6, "RST");
    public static final MessageType RESPONSE_STATUS = new MessageType("RESPONSE_STATUS", 7, "RSS");
    public static final MessageType RESPONSE_HEADER = new MessageType("RESPONSE_HEADER", 8, "RSH");
    public static final MessageType RESPONSE_BODY = new MessageType("RESPONSE_BODY", 9, "RSB");
    public static final MessageType RESPONSE_END = new MessageType("RESPONSE_END", 10, "RSD");
    public static final MessageType RESPONSE_ERROR = new MessageType("RESPONSE_ERROR", 11, "REE");
    public static final MessageType UNKNOWN = new MessageType("UNKNOWN", 12, "UNKNOWN");

    private static final /* synthetic */ MessageType[] $values() {
        return new MessageType[]{REQUEST_URL, REQUEST_TIME, REQUEST_METHOD, REQUEST_HEADER, REQUEST_BODY, REQUEST_END, RESPONSE_TIME, RESPONSE_STATUS, RESPONSE_HEADER, RESPONSE_BODY, RESPONSE_END, RESPONSE_ERROR, UNKNOWN};
    }

    static {
        MessageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MessageType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public static EnumEntries<MessageType> getEntries() {
        return $ENTRIES;
    }

    public static MessageType valueOf(String str) {
        return (MessageType) Enum.valueOf(MessageType.class, str);
    }

    public static MessageType[] values() {
        return (MessageType[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
