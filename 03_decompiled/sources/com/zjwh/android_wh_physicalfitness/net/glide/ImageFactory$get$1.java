package com.zjwh.android_wh_physicalfitness.net.glide;

import com.acse.ottn.p3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.net.glide.ImageFactory", f = "ImageFactory.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {64, 80, 43}, m = p3.f, n = {"this", "url", "$this$withLock_u24default$iv", "this", "url", "$this$withLock_u24default$iv", "this", "url", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ImageFactory$get$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImageFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageFactory$get$1(ImageFactory imageFactory, Continuation<? super ImageFactory$get$1> continuation) {
        super(continuation);
        this.this$0 = imageFactory;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.get(null, this);
    }
}
