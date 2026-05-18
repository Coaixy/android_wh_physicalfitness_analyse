package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0004J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/AiCertificateUtils;", "", "()V", "CACHE_IMEI_DIR", "", "CERTIFICATE_FILE_NAME", "downCertificate", "updateUrl", "expirationTime", "", "mContext", "Landroid/content/Context;", "(Ljava/lang/String;JLandroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCertificateDir", "Ljava/io/File;", "context", "getExpirationTime", "filePath", "isExpired", "", "readCertificate", "file", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCertificate", "", "str", "setExpirationTime", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AiCertificateUtils {

    @NotNull
    private static final String CACHE_IMEI_DIR = "certificate/file";

    @NotNull
    private static final String CERTIFICATE_FILE_NAME = ".CERTIFICATE";

    @NotNull
    public static final AiCertificateUtils INSTANCE = new AiCertificateUtils();

    private AiCertificateUtils() {
    }

    private final long getExpirationTime(String filePath) {
        return ((Number) DataStoreUtils.INSTANCE.getSyncData(filePath, 0L)).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExpirationTime(String filePath, long expirationTime) {
        DataStoreUtils.INSTANCE.putSyncData(filePath, Long.valueOf(expirationTime));
    }

    @Nullable
    public final Object downCertificate(@NotNull String str, long j, @NotNull Context context, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AiCertificateUtils$downCertificate$2(str, context, j, null), continuation);
    }

    @NotNull
    public final File getCertificateDir(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(context.getFilesDir(), CACHE_IMEI_DIR);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, CERTIFICATE_FILE_NAME);
    }

    public final boolean isExpired(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        long expirationTime = getExpirationTime(filePath);
        return expirationTime <= 0 || System.currentTimeMillis() > expirationTime;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readCertificate(@org.jetbrains.annotations.NotNull java.io.File r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$1
            if (r0 == 0) goto L13
            r0 = r7
            com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$1 r0 = (com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L48
            goto L47
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L48
            com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$2 r2 = new com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils$readCertificate$2     // Catch: java.lang.Exception -> L48
            r2.<init>(r6, r3)     // Catch: java.lang.Exception -> L48
            r0.label = r4     // Catch: java.lang.Exception -> L48
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)     // Catch: java.lang.Exception -> L48
            if (r7 != r1) goto L47
            return r1
        L47:
            return r7
        L48:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.AiCertificateUtils.readCertificate(java.io.File, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void saveCertificate(@Nullable String str, @NotNull Context context, long expirationTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AiCertificateUtils$saveCertificate$1(context, str, expirationTime, null), 2, null);
    }
}
