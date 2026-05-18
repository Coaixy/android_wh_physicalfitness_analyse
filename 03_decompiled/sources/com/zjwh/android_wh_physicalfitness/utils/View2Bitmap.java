package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.zjwh.android_wh_physicalfitness.utils.View2Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/View2Bitmap;", "", "activity", "Landroid/app/Activity;", "targetView", "Landroid/view/View;", "getCacheResult", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "(Landroid/app/Activity;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class View2Bitmap {
    public View2Bitmap(@NotNull Activity activity, @NotNull View targetView, @NotNull final Function1<? super Bitmap, Unit> getCacheResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(getCacheResult, "getCacheResult");
        final Bitmap createBitmap = Bitmap.createBitmap(targetView.getWidth(), targetView.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        int[] iArr = new int[2];
        targetView.getLocationInWindow(iArr);
        Window window = activity.getWindow();
        int i = iArr[0];
        PixelCopy.request(window, new Rect(i, iArr[1], targetView.getWidth() + i, iArr[1] + targetView.getHeight()), createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: v21
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i2) {
                View2Bitmap._init_$lambda$0(Function1.this, createBitmap, i2);
            }
        }, new Handler(Looper.getMainLooper()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Function1 getCacheResult, Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(getCacheResult, "$getCacheResult");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        if (i == 0) {
            getCacheResult.invoke(bitmap);
        }
    }
}
