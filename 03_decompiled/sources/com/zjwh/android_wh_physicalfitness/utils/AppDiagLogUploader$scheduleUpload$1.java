package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Application;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.AppDiagLogUploader$scheduleUpload$1", f = "AppDiagLogUploader.kt", i = {0, 0}, l = {37}, m = "invokeSuspend", n = {"file", "key"}, s = {"L$1", "L$2"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppDiagLogUploader$scheduleUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Application $app;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDiagLogUploader$scheduleUpload$1(Application application, Continuation<? super AppDiagLogUploader$scheduleUpload$1> continuation) {
        super(2, continuation);
        this.$app = application;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AppDiagLogUploader$scheduleUpload$1(this.$app, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:6:0x0017, B:7:0x00cc, B:11:0x0051, B:13:0x0057, B:16:0x0068, B:19:0x0071, B:22:0x0084, B:25:0x00b7, B:9:0x00d4, B:42:0x0027, B:44:0x003c, B:46:0x003f), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d4 A[Catch: Exception -> 0x00e3, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e3, blocks: (B:6:0x0017, B:7:0x00cc, B:11:0x0051, B:13:0x0057, B:16:0x0068, B:19:0x0071, B:22:0x0084, B:25:0x00b7, B:9:0x00d4, B:42:0x0027, B:44:0x003c, B:46:0x003f), top: B:2:0x0007 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00c9 -> B:7:0x00cc). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r12.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r12.L$1
            java.io.File r3 = (java.io.File) r3
            java.lang.Object r4 = r12.L$0
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> Le3
            goto Lcc
        L1c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L24:
            kotlin.ResultKt.throwOnFailure(r13)
            com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils r13 = com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils.INSTANCE     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = "DEBUG_USER_KEY"
            r3 = 0
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)     // Catch: java.lang.Exception -> Le3
            java.lang.Object r13 = r13.getSyncData(r1, r3)     // Catch: java.lang.Exception -> Le3
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: java.lang.Exception -> Le3
            boolean r13 = r13.booleanValue()     // Catch: java.lang.Exception -> Le3
            if (r13 != 0) goto L3f
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> Le3
            return r13
        L3f:
            com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore r13 = com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore.INSTANCE     // Catch: java.lang.Exception -> Le3
            android.app.Application r1 = r12.$app     // Catch: java.lang.Exception -> Le3
            r13.pruneOldFiles(r1)     // Catch: java.lang.Exception -> Le3
            android.app.Application r1 = r12.$app     // Catch: java.lang.Exception -> Le3
            java.util.List r13 = r13.listNdjsonFiles(r1)     // Catch: java.lang.Exception -> Le3
            java.util.Iterator r13 = r13.iterator()     // Catch: java.lang.Exception -> Le3
            r4 = r13
        L51:
            boolean r13 = r4.hasNext()     // Catch: java.lang.Exception -> Le3
            if (r13 == 0) goto Le3
            java.lang.Object r13 = r4.next()     // Catch: java.lang.Exception -> Le3
            r3 = r13
            java.io.File r3 = (java.io.File) r3     // Catch: java.lang.Exception -> Le3
            long r5 = r3.length()     // Catch: java.lang.Exception -> Le3
            r7 = 0
            int r13 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r13 <= 0) goto L51
            com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore r13 = com.zjwh.android_wh_physicalfitness.utils.AppDiagLogStore.INSTANCE     // Catch: java.lang.Exception -> Le3
            kotlin.Pair r13 = r13.extractUidAndYmd(r3)     // Catch: java.lang.Exception -> Le3
            if (r13 != 0) goto L71
            goto L51
        L71:
            java.lang.Object r1 = r13.component1()     // Catch: java.lang.Exception -> Le3
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Exception -> Le3
            int r9 = r1.intValue()     // Catch: java.lang.Exception -> Le3
            java.lang.Object r13 = r13.component2()     // Catch: java.lang.Exception -> Le3
            r8 = r13
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> Le3
            if (r9 <= 0) goto L51
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le3
            r13.<init>()     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = "app_diag_upload_len_"
            r13.append(r1)     // Catch: java.lang.Exception -> Le3
            r13.append(r9)     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = "_"
            r13.append(r1)     // Catch: java.lang.Exception -> Le3
            r13.append(r8)     // Catch: java.lang.Exception -> Le3
            java.lang.String r1 = r13.toString()     // Catch: java.lang.Exception -> Le3
            com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils r13 = com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils.INSTANCE     // Catch: java.lang.Exception -> Le3
            r5 = -1
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)     // Catch: java.lang.Exception -> Le3
            java.lang.Object r13 = r13.getSyncData(r1, r5)     // Catch: java.lang.Exception -> Le3
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.lang.Exception -> Le3
            long r5 = r13.longValue()     // Catch: java.lang.Exception -> Le3
            long r10 = r3.length()     // Catch: java.lang.Exception -> Le3
            int r13 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r13 == 0) goto L51
            com.zjwh.android_wh_physicalfitness.manager.ObsClient r5 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.INSTANCE     // Catch: java.lang.Exception -> Le3
            android.app.Application r6 = r12.$app     // Catch: java.lang.Exception -> Le3
            r12.L$0 = r4     // Catch: java.lang.Exception -> Le3
            r12.L$1 = r3     // Catch: java.lang.Exception -> Le3
            r12.L$2 = r1     // Catch: java.lang.Exception -> Le3
            r12.label = r2     // Catch: java.lang.Exception -> Le3
            r7 = r3
            r10 = r12
            java.lang.Object r13 = r5.uploadAppDiagNdjson(r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> Le3
            if (r13 != r0) goto Lcc
            return r0
        Lcc:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: java.lang.Exception -> Le3
            boolean r13 = r13.booleanValue()     // Catch: java.lang.Exception -> Le3
            if (r13 == 0) goto L51
            com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils r13 = com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils.INSTANCE     // Catch: java.lang.Exception -> Le3
            long r5 = r3.length()     // Catch: java.lang.Exception -> Le3
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)     // Catch: java.lang.Exception -> Le3
            r13.putSyncData(r1, r3)     // Catch: java.lang.Exception -> Le3
            goto L51
        Le3:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.AppDiagLogUploader$scheduleUpload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AppDiagLogUploader$scheduleUpload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
