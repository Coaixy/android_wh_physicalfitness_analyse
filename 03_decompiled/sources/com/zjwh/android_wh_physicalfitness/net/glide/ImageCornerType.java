package com.zjwh.android_wh_physicalfitness.net.glide;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.commons.codec.language.bm.Rule;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageCornerType;", "", "(Ljava/lang/String;I)V", Rule.ALL, "TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT", "TOP", "BOTTOM", "LEFT", "RIGHT", "OTHER_TOP_LEFT", "OTHER_TOP_RIGHT", "OTHER_BOTTOM_LEFT", "OTHER_BOTTOM_RIGHT", "DIAGONAL_FROM_TOP_LEFT", "DIAGONAL_FROM_TOP_RIGHT", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ImageCornerType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageCornerType[] $VALUES;
    public static final ImageCornerType ALL = new ImageCornerType(Rule.ALL, 0);
    public static final ImageCornerType TOP_LEFT = new ImageCornerType("TOP_LEFT", 1);
    public static final ImageCornerType TOP_RIGHT = new ImageCornerType("TOP_RIGHT", 2);
    public static final ImageCornerType BOTTOM_LEFT = new ImageCornerType("BOTTOM_LEFT", 3);
    public static final ImageCornerType BOTTOM_RIGHT = new ImageCornerType("BOTTOM_RIGHT", 4);
    public static final ImageCornerType TOP = new ImageCornerType("TOP", 5);
    public static final ImageCornerType BOTTOM = new ImageCornerType("BOTTOM", 6);
    public static final ImageCornerType LEFT = new ImageCornerType("LEFT", 7);
    public static final ImageCornerType RIGHT = new ImageCornerType("RIGHT", 8);
    public static final ImageCornerType OTHER_TOP_LEFT = new ImageCornerType("OTHER_TOP_LEFT", 9);
    public static final ImageCornerType OTHER_TOP_RIGHT = new ImageCornerType("OTHER_TOP_RIGHT", 10);
    public static final ImageCornerType OTHER_BOTTOM_LEFT = new ImageCornerType("OTHER_BOTTOM_LEFT", 11);
    public static final ImageCornerType OTHER_BOTTOM_RIGHT = new ImageCornerType("OTHER_BOTTOM_RIGHT", 12);
    public static final ImageCornerType DIAGONAL_FROM_TOP_LEFT = new ImageCornerType("DIAGONAL_FROM_TOP_LEFT", 13);
    public static final ImageCornerType DIAGONAL_FROM_TOP_RIGHT = new ImageCornerType("DIAGONAL_FROM_TOP_RIGHT", 14);

    private static final /* synthetic */ ImageCornerType[] $values() {
        return new ImageCornerType[]{ALL, TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT, TOP, BOTTOM, LEFT, RIGHT, OTHER_TOP_LEFT, OTHER_TOP_RIGHT, OTHER_BOTTOM_LEFT, OTHER_BOTTOM_RIGHT, DIAGONAL_FROM_TOP_LEFT, DIAGONAL_FROM_TOP_RIGHT};
    }

    static {
        ImageCornerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ImageCornerType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ImageCornerType> getEntries() {
        return $ENTRIES;
    }

    public static ImageCornerType valueOf(String str) {
        return (ImageCornerType) Enum.valueOf(ImageCornerType.class, str);
    }

    public static ImageCornerType[] values() {
        return (ImageCornerType[]) $VALUES.clone();
    }
}
