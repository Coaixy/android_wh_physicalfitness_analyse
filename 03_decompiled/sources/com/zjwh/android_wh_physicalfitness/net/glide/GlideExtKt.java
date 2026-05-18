package com.zjwh.android_wh_physicalfitness.net.glide;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u001b\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0086\u0004¨\u0006\u0005"}, d2 = {"loadEngine", "Lcom/zjwh/android_wh_physicalfitness/net/glide/ImageLoader;", "Landroid/widget/ImageView;", "imagePath", "", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GlideExtKt {
    @NotNull
    public static final ImageLoader<?> loadEngine(@NotNull ImageView imageView, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        return new ImageLoader(imageView.getContext()).imageView(imageView).imagePath(obj);
    }
}
