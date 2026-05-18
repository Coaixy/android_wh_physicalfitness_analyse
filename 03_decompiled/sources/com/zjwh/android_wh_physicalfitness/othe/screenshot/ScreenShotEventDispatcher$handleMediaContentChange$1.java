package com.zjwh.android_wh_physicalfitness.othe.screenshot;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher$handleMediaContentChange$1", f = "ScreenShotEventDispatcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ScreenShotEventDispatcher$handleMediaContentChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $contentUri;
    final /* synthetic */ Context $context;
    final /* synthetic */ Long $startListenTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotEventDispatcher$handleMediaContentChange$1(Context context, Uri uri, Long l, Continuation<? super ScreenShotEventDispatcher$handleMediaContentChange$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$contentUri = uri;
        this.$startListenTime = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ScreenShotEventDispatcher$handleMediaContentChange$1(this.$context, this.$contentUri, this.$startListenTime, continuation);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, android.database.Cursor] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Point point;
        String screenShotFilePath;
        boolean isFilePathLegal;
        long screenShotFileDateAdded;
        boolean isFileCreationTimeLegal;
        Pair screenShotFileSize;
        boolean isFileSizeLegal;
        Point realScreenSize;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$context == null) {
            throw new IllegalStateException(new Function0<String>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher$handleMediaContentChange$1.1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "context is null";
                }
            }.toString());
        }
        point = ScreenShotEventDispatcher.screenRealSize;
        if (point == null) {
            realScreenSize = ScreenShotEventDispatcher.INSTANCE.getRealScreenSize(this.$context);
            ScreenShotEventDispatcher.screenRealSize = realScreenSize;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = ScreenShotEventDispatcher.getContentResolverCursor$default(ScreenShotEventDispatcher.INSTANCE, this.$contentUri, this.$context, 0, 4, null);
        } catch (Exception unused) {
        }
        T t = objectRef.element;
        if (t == 0 || !((Cursor) t).moveToFirst()) {
            throw new IllegalStateException(new Function0<String>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotEventDispatcher$handleMediaContentChange$1.2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "cannot move to first";
                }
            }.toString());
        }
        T t2 = objectRef.element;
        Long l = this.$startListenTime;
        Cursor cursor = (Cursor) t2;
        int columnIndex = cursor.getColumnIndex("_data");
        int columnIndex2 = cursor.getColumnIndex("date_added");
        int columnIndex3 = cursor.getColumnIndex("width");
        int columnIndex4 = cursor.getColumnIndex("height");
        ScreenShotEventDispatcher screenShotEventDispatcher = ScreenShotEventDispatcher.INSTANCE;
        screenShotFilePath = screenShotEventDispatcher.getScreenShotFilePath((Cursor) objectRef.element, columnIndex);
        isFilePathLegal = screenShotEventDispatcher.isFilePathLegal(screenShotFilePath);
        if (isFilePathLegal) {
            screenShotFileDateAdded = screenShotEventDispatcher.getScreenShotFileDateAdded((Cursor) objectRef.element, columnIndex2);
            isFileCreationTimeLegal = screenShotEventDispatcher.isFileCreationTimeLegal(Boxing.boxLong(screenShotFileDateAdded), l);
            if (isFileCreationTimeLegal) {
                screenShotFileSize = screenShotEventDispatcher.getScreenShotFileSize((Cursor) objectRef.element, screenShotFilePath, columnIndex3, columnIndex4);
                isFileSizeLegal = screenShotEventDispatcher.isFileSizeLegal(Boxing.boxInt(((Number) screenShotFileSize.component1()).intValue()), Boxing.boxInt(((Number) screenShotFileSize.component2()).intValue()));
                if (isFileSizeLegal) {
                    screenShotEventDispatcher.handleScreenShot(screenShotFilePath);
                }
            }
        }
        if (!((Cursor) objectRef.element).isClosed()) {
            ((Cursor) objectRef.element).close();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ScreenShotEventDispatcher$handleMediaContentChange$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
