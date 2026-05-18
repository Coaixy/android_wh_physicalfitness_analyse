package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$2", f = "MediaStoreUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MediaStoreUtils$getMediaStoreImageCursor$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Cursor> $cursor;
    final /* synthetic */ Uri $mediaStoreCollection;
    int label;
    final /* synthetic */ MediaStoreUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaStoreUtils$getMediaStoreImageCursor$2(Ref.ObjectRef<Cursor> objectRef, MediaStoreUtils mediaStoreUtils, Uri uri, Continuation<? super MediaStoreUtils$getMediaStoreImageCursor$2> continuation) {
        super(2, continuation);
        this.$cursor = objectRef;
        this.this$0 = mediaStoreUtils;
        this.$mediaStoreCollection = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaStoreUtils$getMediaStoreImageCursor$2(this.$cursor, this.this$0, this.$mediaStoreCollection, continuation);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.database.Cursor] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Context context;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef<Cursor> objectRef = this.$cursor;
        context = this.this$0.context;
        objectRef.element = context.getContentResolver().query(this.$mediaStoreCollection, new String[]{"_data", "_id"}, null, null, "DATE_ADDED DESC");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MediaStoreUtils$getMediaStoreImageCursor$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
