package com.zjwh.android_wh_physicalfitness.utils.qrcode;

import android.graphics.Bitmap;
import com.google.zxing.qrcode.QRCodeReader;
import com.google.zxing.qrcode.QRCodeWriter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0019R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/qrcode/QRutils;", "", "()V", "reader", "Lcom/google/zxing/qrcode/QRCodeReader;", "getReader", "()Lcom/google/zxing/qrcode/QRCodeReader;", "reader$delegate", "Lkotlin/Lazy;", "wirte", "Lcom/google/zxing/qrcode/QRCodeWriter;", "getWirte", "()Lcom/google/zxing/qrcode/QRCodeWriter;", "wirte$delegate", "encodeQRcode", "Landroid/graphics/Bitmap;", "contents", "", "width", "", "height", "margin", "(Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseQRcode", "bitmap", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class QRutils {

    @NotNull
    public static final QRutils INSTANCE = new QRutils();

    /* renamed from: reader$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy reader = LazyKt.lazy(new Function0<QRCodeReader>() { // from class: com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$reader$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final QRCodeReader invoke() {
            return new QRCodeReader();
        }
    });

    /* renamed from: wirte$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy wirte = LazyKt.lazy(new Function0<QRCodeWriter>() { // from class: com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$wirte$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final QRCodeWriter invoke() {
            return new QRCodeWriter();
        }
    });

    private QRutils() {
    }

    public static /* synthetic */ Object encodeQRcode$default(QRutils qRutils, String str, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        return qRutils.encodeQRcode(str, i, i2, i3, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QRCodeReader getReader() {
        return (QRCodeReader) reader.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QRCodeWriter getWirte() {
        return (QRCodeWriter) wirte.getValue();
    }

    @Nullable
    public final Object encodeQRcode(@NotNull String str, int i, int i2, int i3, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new QRutils$encodeQRcode$2(i3, str, i, i2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object parseQRcode(@org.jetbrains.annotations.NotNull android.graphics.Bitmap r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$1
            if (r0 == 0) goto L13
            r0 = r7
            com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$1 r0 = (com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$1 r0 = new com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getDefault()
            com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$2 r2 = new com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$parseQRcode$2
            r4 = 0
            r2.<init>(r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            java.lang.String r6 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils.parseQRcode(android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
