package com.life.humanaction.staisport.utils.record;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000=\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0018\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020 R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u0006$"}, d2 = {"Lcom/life/humanaction/staisport/utils/record/WindfallRecordManager;", "", "outFilePath", "", "frameCount", "", "shotView", "Landroid/view/View;", "(Ljava/lang/String;ILandroid/view/View;)V", "currentBitmap", "Landroid/graphics/Bitmap;", "getCurrentBitmap", "()Landroid/graphics/Bitmap;", "setCurrentBitmap", "(Landroid/graphics/Bitmap;)V", "getFrameCount", "()I", "videoEncoder", "Lcom/life/humanaction/staisport/utils/record/YapVideoEncoder;", "getVideoEncoder", "()Lcom/life/humanaction/staisport/utils/record/YapVideoEncoder;", "videoEncoder$delegate", "Lkotlin/Lazy;", "videoProvider", "com/life/humanaction/staisport/utils/record/WindfallRecordManager$videoProvider$1", "Lcom/life/humanaction/staisport/utils/record/WindfallRecordManager$videoProvider$1;", "crateShotBitmap", "getBitmap", "mergeBitmap", "backBitmap", "frontBitmap", "pauseRecord", "", "resumeRecord", "startRecord", "stopRecord", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class WindfallRecordManager {

    @Nullable
    private Bitmap currentBitmap;
    private final int frameCount;

    /* renamed from: videoEncoder$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoEncoder;

    @NotNull
    private final WindfallRecordManager$videoProvider$1 videoProvider;

    /* JADX WARN: Type inference failed for: r2v2, types: [com.life.humanaction.staisport.utils.record.WindfallRecordManager$videoProvider$1] */
    public WindfallRecordManager(@NotNull final String outFilePath, int i, @Nullable final View view) {
        Intrinsics.checkNotNullParameter(outFilePath, "outFilePath");
        this.frameCount = i;
        this.videoEncoder = LazyKt.lazy(new Function0<YapVideoEncoder>() { // from class: com.life.humanaction.staisport.utils.record.WindfallRecordManager$videoEncoder$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final YapVideoEncoder invoke() {
                WindfallRecordManager$videoProvider$1 windfallRecordManager$videoProvider$1;
                windfallRecordManager$videoProvider$1 = WindfallRecordManager.this.videoProvider;
                return new YapVideoEncoder(windfallRecordManager$videoProvider$1, new File(outFilePath), WindfallRecordManager.this.getFrameCount());
            }
        });
        this.videoProvider = new IYapVideoProvider<Bitmap>() { // from class: com.life.humanaction.staisport.utils.record.WindfallRecordManager$videoProvider$1
            @Override // com.life.humanaction.staisport.utils.record.IYapVideoProvider
            public void progress(float progress) {
            }

            @Override // com.life.humanaction.staisport.utils.record.IYapVideoProvider
            public int size() {
                if (WindfallRecordManager.this.getFrameCount() <= 0) {
                    return 12000;
                }
                return WindfallRecordManager.this.getFrameCount() * 300;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.life.humanaction.staisport.utils.record.IYapVideoProvider
            @Nullable
            public Bitmap next() {
                Bitmap bitmap;
                WindfallRecordManager windfallRecordManager = WindfallRecordManager.this;
                bitmap = windfallRecordManager.getBitmap(view, windfallRecordManager.getCurrentBitmap());
                return bitmap;
            }
        };
    }

    private final Bitmap crateShotBitmap(View shotView) {
        Bitmap shotBitmap = Bitmap.createBitmap(shotView.getWidth(), shotView.getHeight(), Bitmap.Config.ARGB_8888);
        shotView.draw(new Canvas(shotBitmap));
        Intrinsics.checkNotNullExpressionValue(shotBitmap, "shotBitmap");
        return shotBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap getBitmap(View shotView, Bitmap currentBitmap) {
        return (currentBitmap == null || shotView == null) ? currentBitmap : mergeBitmap(currentBitmap, crateShotBitmap(shotView));
    }

    private final YapVideoEncoder getVideoEncoder() {
        return (YapVideoEncoder) this.videoEncoder.getValue();
    }

    private final Bitmap mergeBitmap(Bitmap backBitmap, Bitmap frontBitmap) {
        new Canvas(backBitmap).drawBitmap(frontBitmap, new Rect(0, 0, frontBitmap.getWidth(), frontBitmap.getHeight()), new Rect(0, 0, backBitmap.getWidth(), backBitmap.getHeight()), (Paint) null);
        return backBitmap;
    }

    @Nullable
    public final Bitmap getCurrentBitmap() {
        return this.currentBitmap;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    public final void pauseRecord() {
        getVideoEncoder().setPause(true);
    }

    public final void resumeRecord() {
        getVideoEncoder().setPause(false);
    }

    public final void setCurrentBitmap(@Nullable Bitmap bitmap) {
        this.currentBitmap = bitmap;
    }

    public final void startRecord() {
        getVideoEncoder().start();
    }

    public final void stopRecord() {
        getVideoEncoder().setComplete(true);
    }

    public /* synthetic */ WindfallRecordManager(String str, int i, View view, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 40 : i, (i2 & 4) != 0 ? null : view);
    }
}
