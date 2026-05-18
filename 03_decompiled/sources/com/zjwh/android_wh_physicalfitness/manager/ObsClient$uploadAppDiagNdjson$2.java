package com.zjwh.android_wh_physicalfitness.manager;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadAppDiagNdjson$2", f = "ObsClient.kt", i = {0, 0}, l = {488}, m = "invokeSuspend", n = {"gzipFile", "uploaded"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nObsClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadAppDiagNdjson$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,587:1\n49#2:588\n51#2:592\n46#3:589\n51#3:591\n105#4:590\n*S KotlinDebug\n*F\n+ 1 ObsClient.kt\ncom/zjwh/android_wh_physicalfitness/manager/ObsClient$uploadAppDiagNdjson$2\n*L\n471#1:588\n471#1:592\n471#1:589\n471#1:591\n471#1:590\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ObsClient$uploadAppDiagNdjson$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $dateYmd;
    final /* synthetic */ File $plainNdjsonFile;
    final /* synthetic */ int $uid;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObsClient$uploadAppDiagNdjson$2(Context context, int i, String str, File file, Continuation<? super ObsClient$uploadAppDiagNdjson$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uid = i;
        this.$dateYmd = str;
        this.$plainNdjsonFile = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ObsClient$uploadAppDiagNdjson$2(this.$context, this.$uid, this.$dateYmd, this.$plainNdjsonFile, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00b3, code lost:
    
        r1.delete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00c5, code lost:
    
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        if (r15 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x00b1, code lost:
    
        if (r15 != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [int, java.io.File] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 != r3) goto L1f
            java.lang.Object r0 = r14.L$1
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            java.lang.Object r1 = r14.L$0
            java.io.File r1 = (java.io.File) r1
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            goto Lab
        L19:
            r15 = move-exception
            goto Lc6
        L1c:
            r15 = move-exception
            goto Lb7
        L1f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L27:
            kotlin.ResultKt.throwOnFailure(r15)
            java.io.File r1 = new java.io.File
            android.content.Context r15 = r14.$context
            java.io.File r15 = r15.getCacheDir()
            int r4 = r14.$uid
            java.lang.String r5 = r14.$dateYmd
            long r6 = java.lang.System.nanoTime()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "app_diag_upload_"
            r8.append(r9)
            r8.append(r4)
            java.lang.String r4 = "_"
            r8.append(r4)
            r8.append(r5)
            r8.append(r4)
            r8.append(r6)
            java.lang.String r4 = ".gz"
            r8.append(r4)
            java.lang.String r4 = r8.toString()
            r1.<init>(r15, r4)
            com.zjwh.android_wh_physicalfitness.utils.AppDiagLogCompressor r15 = com.zjwh.android_wh_physicalfitness.utils.AppDiagLogCompressor.INSTANCE     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            java.io.File r4 = r14.$plainNdjsonFile     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            boolean r15 = r15.compressPlainFileToGzip(r4, r1)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            if (r15 != 0) goto L79
            java.lang.Boolean r15 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            boolean r0 = r1.exists()
            if (r0 == 0) goto L78
            r1.delete()
        L78:
            return r15
        L79:
            com.zjwh.android_wh_physicalfitness.manager.ObsClient r15 = com.zjwh.android_wh_physicalfitness.manager.ObsClient.INSTANCE     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            java.lang.String r4 = r14.$dateYmd     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            int r5 = r14.$uid     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            java.lang.String r8 = r15.appLogObjectKey(r4, r5)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            kotlin.jvm.internal.Ref$BooleanRef r15 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            r15.<init>()     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            com.zjwh.android_wh_physicalfitness.net.CommonApiManager r6 = com.zjwh.android_wh_physicalfitness.net.CommonApiManager.INSTANCE     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            java.lang.String r7 = "iydsj-hbase-hot"
            java.lang.String r9 = "Put"
            java.lang.String r10 = "application/gzip"
            r12 = 16
            r13 = 0
            r11 = 0
            kotlinx.coroutines.flow.Flow r4 = com.zjwh.android_wh_physicalfitness.net.CommonApiManager.getObsTemporaryUrl$default(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadAppDiagNdjson$2$invokeSuspend$$inlined$map$1 r5 = new com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadAppDiagNdjson$2$invokeSuspend$$inlined$map$1     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            r5.<init>()     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            r14.L$0 = r1     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            r14.L$1 = r15     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            r14.label = r3     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            java.lang.Object r3 = kotlinx.coroutines.flow.FlowKt.collect(r5, r14)     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            if (r3 != r0) goto Laa
            return r0
        Laa:
            r0 = r15
        Lab:
            boolean r2 = r0.element     // Catch: java.lang.Throwable -> L19 java.lang.Exception -> L1c
            boolean r15 = r1.exists()
            if (r15 == 0) goto Lc1
        Lb3:
            r1.delete()
            goto Lc1
        Lb7:
            r15.printStackTrace()     // Catch: java.lang.Throwable -> L19
            boolean r15 = r1.exists()
            if (r15 == 0) goto Lc1
            goto Lb3
        Lc1:
            java.lang.Boolean r15 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r15
        Lc6:
            boolean r0 = r1.exists()
            if (r0 == 0) goto Lcf
            r1.delete()
        Lcf:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.manager.ObsClient$uploadAppDiagNdjson$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
        return ((ObsClient$uploadAppDiagNdjson$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
