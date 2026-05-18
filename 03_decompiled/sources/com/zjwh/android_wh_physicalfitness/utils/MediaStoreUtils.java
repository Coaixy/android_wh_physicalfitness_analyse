package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/MediaStoreUtils;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mediaStoreCollection", "Landroid/net/Uri;", "getMediaStoreCollection", "()Landroid/net/Uri;", "getImages", "", "Lcom/zjwh/android_wh_physicalfitness/utils/MediaStoreFile;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestImageFilename", "", "getMediaStoreImageCursor", "Landroid/database/Cursor;", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoreUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoreUtils.kt\ncom/zjwh/android_wh_physicalfitness/utils/MediaStoreUtils\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,89:1\n36#2:90\n*S KotlinDebug\n*F\n+ 1 MediaStoreUtils.kt\ncom/zjwh/android_wh_physicalfitness/utils/MediaStoreUtils\n*L\n30#1:90\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MediaStoreUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String imageDataColumnIndex = "_data";

    @NotNull
    private static final String imageIdColumnIndex = "_id";

    @NotNull
    private final Context context;

    @Nullable
    private final Uri mediaStoreCollection;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/MediaStoreUtils$Companion;", "", "()V", "imageDataColumnIndex", "", "getImageDataColumnIndex$annotations", "imageIdColumnIndex", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getImageDataColumnIndex$annotations() {
        }

        private Companion() {
        }
    }

    public MediaStoreUtils(@NotNull Context context) {
        Uri fromFile;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        if (Build.VERSION.SDK_INT >= 29) {
            fromFile = MediaStore.Images.Media.getContentUri("external");
        } else {
            File externalFilesDir = context.getExternalFilesDir(null);
            fromFile = externalFilesDir != null ? Uri.fromFile(externalFilesDir) : null;
        }
        this.mediaStoreCollection = fromFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMediaStoreImageCursor(android.net.Uri r7, kotlin.coroutines.Continuation<? super android.database.Cursor> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$1
            if (r0 == 0) goto L13
            r0 = r8
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$1 r0 = (com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            kotlinx.coroutines.CoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getIO()
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$2 r4 = new com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getMediaStoreImageCursor$2
            r5 = 0
            r4.<init>(r8, r6, r7, r5)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            r7 = r8
        L53:
            T r7 = r7.element
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils.getMediaStoreImageCursor(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:12:0x0052, B:14:0x0058, B:16:0x0068, B:20:0x007a, B:22:0x0080, B:24:0x00a9), top: B:11:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068 A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:12:0x0052, B:14:0x0058, B:16:0x0068, B:20:0x007a, B:22:0x0080, B:24:0x00a9), top: B:11:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080 A[Catch: all -> 0x0063, LOOP:0: B:20:0x007a->B:22:0x0080, LOOP_END, TryCatch #1 {all -> 0x0063, blocks: (B:12:0x0052, B:14:0x0058, B:16:0x0068, B:20:0x007a, B:22:0x0080, B:24:0x00a9), top: B:11:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getImages(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.zjwh.android_wh_physicalfitness.utils.MediaStoreFile>> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getImages$1
            if (r0 == 0) goto L13
            r0 = r12
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getImages$1 r0 = (com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getImages$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getImages$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getImages$1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L50
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            android.net.Uri r2 = r11.mediaStoreCollection
            if (r2 != 0) goto L42
            return r12
        L42:
            r0.L$0 = r12
            r0.label = r3
            java.lang.Object r0 = r11.getMediaStoreImageCursor(r2, r0)
            if (r0 != r1) goto L4d
            return r1
        L4d:
            r10 = r0
            r0 = r12
            r12 = r10
        L50:
            java.io.Closeable r12 = (java.io.Closeable) r12
            r1 = r12
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: java.lang.Throwable -> L63
            r2 = 0
            if (r1 == 0) goto L65
            java.lang.String r3 = "_data"
            int r3 = r1.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)     // Catch: java.lang.Throwable -> L63
            goto L66
        L63:
            r0 = move-exception
            goto Laf
        L65:
            r3 = r2
        L66:
            if (r1 == 0) goto L73
            java.lang.String r4 = "_id"
            int r4 = r1.getColumnIndexOrThrow(r4)     // Catch: java.lang.Throwable -> L63
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)     // Catch: java.lang.Throwable -> L63
            goto L74
        L73:
            r4 = r2
        L74:
            if (r1 == 0) goto La9
            if (r3 == 0) goto La9
            if (r4 == 0) goto La9
        L7a:
            boolean r5 = r1.moveToNext()     // Catch: java.lang.Throwable -> L63
            if (r5 == 0) goto La9
            int r5 = r4.intValue()     // Catch: java.lang.Throwable -> L63
            long r5 = r1.getLong(r5)     // Catch: java.lang.Throwable -> L63
            android.net.Uri r7 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Throwable -> L63
            android.net.Uri r7 = android.content.ContentUris.withAppendedId(r7, r5)     // Catch: java.lang.Throwable -> L63
            java.lang.String r8 = "withAppendedId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)     // Catch: java.lang.Throwable -> L63
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L63
            int r9 = r3.intValue()     // Catch: java.lang.Throwable -> L63
            java.lang.String r9 = r1.getString(r9)     // Catch: java.lang.Throwable -> L63
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L63
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreFile r9 = new com.zjwh.android_wh_physicalfitness.utils.MediaStoreFile     // Catch: java.lang.Throwable -> L63
            r9.<init>(r7, r8, r5)     // Catch: java.lang.Throwable -> L63
            r0.add(r9)     // Catch: java.lang.Throwable -> L63
            goto L7a
        La9:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L63
            kotlin.io.CloseableKt.closeFinally(r12, r2)
            return r0
        Laf:
            throw r0     // Catch: java.lang.Throwable -> Lb0
        Lb0:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r12, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils.getImages(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getLatestImageFilename(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getLatestImageFilename$1
            if (r0 == 0) goto L13
            r0 = r7
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getLatestImageFilename$1 r0 = (com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getLatestImageFilename$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getLatestImageFilename$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils$getLatestImageFilename$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            android.net.Uri r2 = r6.mediaStoreCollection
            if (r2 != 0) goto L43
            return r3
        L43:
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r0 = r6.getMediaStoreImageCursor(r2, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            r5 = r0
            r0 = r7
            r7 = r5
        L51:
            java.io.Closeable r7 = (java.io.Closeable) r7
            r1 = r7
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L74
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L72
            if (r2 != r4) goto L74
            java.lang.String r2 = "_data"
            int r2 = r1.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = r1.getString(r2)     // Catch: java.lang.Throwable -> L72
            r0.element = r1     // Catch: java.lang.Throwable -> L72
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L72
            kotlin.io.CloseableKt.closeFinally(r7, r3)
            T r7 = r0.element
            return r7
        L72:
            r0 = move-exception
            goto L78
        L74:
            kotlin.io.CloseableKt.closeFinally(r7, r3)
            return r3
        L78:
            throw r0     // Catch: java.lang.Throwable -> L79
        L79:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r7, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.MediaStoreUtils.getLatestImageFilename(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Uri getMediaStoreCollection() {
        return this.mediaStoreCollection;
    }
}
