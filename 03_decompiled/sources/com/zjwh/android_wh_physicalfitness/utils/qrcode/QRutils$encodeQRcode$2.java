package com.zjwh.android_wh_physicalfitness.utils.qrcode;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.igexin.push.g.s;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.qrcode.QRutils$encodeQRcode$2", f = "QRutils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class QRutils$encodeQRcode$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ String $contents;
    final /* synthetic */ int $height;
    final /* synthetic */ int $margin;
    final /* synthetic */ int $width;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRutils$encodeQRcode$2(int i, String str, int i2, int i3, Continuation<? super QRutils$encodeQRcode$2> continuation) {
        super(2, continuation);
        this.$margin = i;
        this.$contents = str;
        this.$width = i2;
        this.$height = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new QRutils$encodeQRcode$2(this.$margin, this.$contents, this.$width, this.$height, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        QRCodeWriter wirte;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        HashMap hashMap = new HashMap();
        hashMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);
        hashMap.put(EncodeHintType.CHARACTER_SET, s.b);
        hashMap.put(EncodeHintType.MARGIN, Boxing.boxInt(this.$margin));
        try {
            wirte = QRutils.INSTANCE.getWirte();
            BitMatrix encode = wirte.encode(this.$contents, BarcodeFormat.QR_CODE, this.$width, this.$height, hashMap);
            int[] iArr = new int[this.$width * this.$height];
            int i = 0;
            while (true) {
                int i2 = this.$height;
                if (i >= i2) {
                    Bitmap createBitmap = Bitmap.createBitmap(this.$width, i2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                    int i3 = this.$width;
                    createBitmap.setPixels(iArr, 0, i3, 0, 0, i3, this.$height);
                    return createBitmap;
                }
                for (int i4 = 0; i4 < this.$width; i4++) {
                    if (encode.get(i4, i)) {
                        iArr[(this.$width * i) + i4] = -16777216;
                    } else {
                        iArr[(this.$width * i) + i4] = -1;
                    }
                }
                i++;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Bitmap> continuation) {
        return ((QRutils$encodeQRcode$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
