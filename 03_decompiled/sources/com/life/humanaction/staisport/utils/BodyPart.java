package com.life.humanaction.staisport.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/life/humanaction/staisport/utils/BodyPart;", "", "position", "", "(Ljava/lang/String;II)V", "getPosition", "()I", "HEAD_TOP", "HADN_BOTTOM", "LEFT_SHOULDER", "RIGHT_SHOULDER", "LEFT_ELBOW", "RIGHT_ELBOW", "LEFT_WRIST", "RIGHT_WRIST", "LEFT_HIP", "RIGHT_HIP", "LEFT_KNEE", "RIGHT_KNEE", "LEFT_ANKLE", "RIGHT_ANKLE", "Companion", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBodyPart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BodyPart.kt\ncom/life/humanaction/staisport/utils/BodyPart\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,34:1\n8811#2,2:35\n9071#2,4:37\n*S KotlinDebug\n*F\n+ 1 BodyPart.kt\ncom/life/humanaction/staisport/utils/BodyPart\n*L\n31#1:35,2\n31#1:37,4\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum BodyPart {
    HEAD_TOP(0),
    HADN_BOTTOM(1),
    LEFT_SHOULDER(2),
    RIGHT_SHOULDER(3),
    LEFT_ELBOW(4),
    RIGHT_ELBOW(5),
    LEFT_WRIST(6),
    RIGHT_WRIST(7),
    LEFT_HIP(8),
    RIGHT_HIP(9),
    LEFT_KNEE(10),
    RIGHT_KNEE(11),
    LEFT_ANKLE(12),
    RIGHT_ANKLE(13);


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<Integer, BodyPart> map;
    private final int position;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/life/humanaction/staisport/utils/BodyPart$Companion;", "", "()V", "map", "", "", "Lcom/life/humanaction/staisport/utils/BodyPart;", "fromInt", "position", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BodyPart fromInt(int position) {
            return (BodyPart) MapsKt.getValue(BodyPart.map, Integer.valueOf(position));
        }

        private Companion() {
        }
    }

    static {
        BodyPart[] values = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(values.length), 16));
        for (BodyPart bodyPart : values) {
            linkedHashMap.put(Integer.valueOf(bodyPart.position), bodyPart);
        }
        map = linkedHashMap;
    }

    BodyPart(int i) {
        this.position = i;
    }

    public final int getPosition() {
        return this.position;
    }
}
