package com.life.humanaction.staisport.feed;

import android.graphics.PointF;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003\u001a&\u0010\u0006\u001a\u00020\u0003*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u001a\u001a\u0010\u000b\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r\u001a\u001a\u0010\u000f\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u0010"}, d2 = {"isThis", "", "value", "", "min", "max", "cosAngle", "Lcom/life/humanaction/staisport/feed/FeedbackTypicality;", "vector1", "", "vector2", "spacing", "point1", "Landroid/graphics/PointF;", "point2", "tanAngle", "STAIsport_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class FeedbackTypicalityKt {
    public static final float cosAngle(@NotNull FeedbackTypicality feedbackTypicality, @NotNull List<Float> vector1, @NotNull List<Float> vector2) {
        Intrinsics.checkNotNullParameter(feedbackTypicality, "<this>");
        Intrinsics.checkNotNullParameter(vector1, "vector1");
        Intrinsics.checkNotNullParameter(vector2, "vector2");
        double d = 2;
        return ((vector1.get(0).floatValue() * vector2.get(0).floatValue()) + (vector1.get(1).floatValue() * vector2.get(1).floatValue())) / ((float) Math.sqrt(((float) (Math.pow(vector1.get(0).floatValue(), d) + Math.pow(vector1.get(1).floatValue(), d))) * ((float) (Math.pow(vector2.get(0).floatValue(), d) + Math.pow(vector2.get(1).floatValue(), d)))));
    }

    public static final boolean isThis(float f, float f2, float f3) {
        return f2 <= f && f <= f3;
    }

    public static final float spacing(@NotNull FeedbackTypicality feedbackTypicality, @NotNull PointF point1, @NotNull PointF point2) {
        Intrinsics.checkNotNullParameter(feedbackTypicality, "<this>");
        Intrinsics.checkNotNullParameter(point1, "point1");
        Intrinsics.checkNotNullParameter(point2, "point2");
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(point1.x - point2.x, d)) + ((float) Math.pow(point1.y - point2.y, d)));
    }

    public static final float tanAngle(@NotNull FeedbackTypicality feedbackTypicality, @NotNull PointF point1, @NotNull PointF point2) {
        Intrinsics.checkNotNullParameter(feedbackTypicality, "<this>");
        Intrinsics.checkNotNullParameter(point1, "point1");
        Intrinsics.checkNotNullParameter(point2, "point2");
        return Math.abs(point1.x - point2.x) / Math.abs(point1.y - point2.y);
    }
}
