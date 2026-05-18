package com.zjwh.android_wh_physicalfitness.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils", f = "MediaStoreUtils.kt", i = {0}, l = {35}, m = "getMediaStoreImageCursor", n = {"cursor"}, s = {"L$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MediaStoreUtils$getMediaStoreImageCursor$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaStoreUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaStoreUtils$getMediaStoreImageCursor$1(MediaStoreUtils mediaStoreUtils, Continuation<? super MediaStoreUtils$getMediaStoreImageCursor$1> continuation) {
        super(continuation);
        this.this$0 = mediaStoreUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object mediaStoreImageCursor;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        mediaStoreImageCursor = this.this$0.getMediaStoreImageCursor(null, this);
        return mediaStoreImageCursor;
    }
}
