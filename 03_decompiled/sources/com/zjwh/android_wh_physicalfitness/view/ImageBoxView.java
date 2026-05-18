package com.zjwh.android_wh_physicalfitness.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020-H\u0002J\b\u0010/\u001a\u00020-H\u0002J\b\u00100\u001a\u00020-H\u0014J\u0010\u00101\u001a\u00020-2\u0006\u00102\u001a\u000203H\u0015J\u0018\u00104\u001a\u00020-2\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0007H\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/ImageBoxView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bitmapShader", "Landroid/graphics/BitmapShader;", "borderBitmap", "Landroid/graphics/Bitmap;", "value", "", "borderImageUrl", "getBorderImageUrl", "()Ljava/lang/String;", "setBorderImageUrl", "(Ljava/lang/String;)V", "borderPaint", "Landroid/graphics/Paint;", "currentImageShader", "errorResId", "getErrorResId", "()I", "setErrorResId", "(I)V", "imageBitmap", "", "imageUrl", "getImageUrl", "()Ljava/lang/Object;", "setImageUrl", "(Ljava/lang/Object;)V", "interiorDp", "getInteriorDp", "setInteriorDp", "matrix", "Landroid/graphics/Matrix;", "paint", "drawableToBitmap", "drawable", "Landroid/graphics/drawable/Drawable;", "loadBorderImage", "", "loadDefaultImage", "loadImage", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageBoxView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageBoxView.kt\ncom/zjwh/android_wh_physicalfitness/view/ImageBoxView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,203:1\n1#2:204\n95#3:205\n*S KotlinDebug\n*F\n+ 1 ImageBoxView.kt\ncom/zjwh/android_wh_physicalfitness/view/ImageBoxView\n*L\n186#1:205\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ImageBoxView extends View {

    @Nullable
    private final BitmapShader bitmapShader;

    @Nullable
    private Bitmap borderBitmap;

    @NotNull
    private String borderImageUrl;

    @NotNull
    private final Paint borderPaint;

    @Nullable
    private BitmapShader currentImageShader;
    private int errorResId;

    @Nullable
    private Bitmap imageBitmap;

    @NotNull
    private Object imageUrl;
    private int interiorDp;

    @NotNull
    private final Matrix matrix;

    @NotNull
    private final Paint paint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageBoxView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
            return bitmap;
        }
        Integer valueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (valueOf.intValue() <= 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 100;
        Integer valueOf2 = Integer.valueOf(drawable.getIntrinsicHeight());
        Integer num = valueOf2.intValue() > 0 ? valueOf2 : null;
        Bitmap createBitmap = Bitmap.createBitmap(intValue, num != null ? num.intValue() : 100, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private final void loadBorderImage() {
        if (this.borderImageUrl.length() != 0) {
            Glide.with(getContext()).asBitmap().load(this.borderImageUrl).into((RequestBuilder<Bitmap>) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.view.ImageBoxView$loadBorderImage$1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                    ImageBoxView.this.borderBitmap = null;
                    ImageBoxView.this.invalidate();
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    ImageBoxView.this.borderBitmap = resource;
                    ImageBoxView.this.invalidate();
                }
            });
        } else {
            this.borderBitmap = null;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadDefaultImage() {
        try {
            Drawable drawable = ContextCompat.getDrawable(getContext(), this.errorResId);
            if (drawable != null) {
                this.imageBitmap = drawableToBitmap(drawable);
                invalidate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void loadImage() {
        if (this.imageUrl.toString().length() == 0) {
            loadDefaultImage();
        } else {
            Glide.with(getContext()).asBitmap().load(this.imageUrl).error(this.errorResId).into((RequestBuilder) new CustomTarget<Bitmap>() { // from class: com.zjwh.android_wh_physicalfitness.view.ImageBoxView$loadImage$1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(@Nullable Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable errorDrawable) {
                    ImageBoxView.this.loadDefaultImage();
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    ImageBoxView.this.imageBitmap = resource;
                    ImageBoxView.this.invalidate();
                }
            });
        }
    }

    @NotNull
    public final String getBorderImageUrl() {
        return this.borderImageUrl;
    }

    public final int getErrorResId() {
        return this.errorResId;
    }

    @NotNull
    public final Object getImageUrl() {
        return this.imageUrl;
    }

    public final int getInteriorDp() {
        return this.interiorDp;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.imageBitmap = null;
        this.borderBitmap = null;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = (this.interiorDp * getResources().getDisplayMetrics().density) / 2.0f;
        float f2 = (((this.interiorDp * 10) / 7) * getResources().getDisplayMetrics().density) / 2.0f;
        Bitmap bitmap = this.imageBitmap;
        if (bitmap != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.currentImageShader = new BitmapShader(bitmap, tileMode, tileMode);
            float f3 = 2;
            float f4 = f * f3;
            float max = Math.max(f4 / bitmap.getWidth(), f4 / bitmap.getHeight());
            this.matrix.reset();
            this.matrix.setScale(max, max);
            this.matrix.postTranslate(width - ((bitmap.getWidth() * max) / f3), height - ((bitmap.getHeight() * max) / f3));
            BitmapShader bitmapShader = this.currentImageShader;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(this.matrix);
            }
            this.paint.setShader(this.currentImageShader);
            canvas.drawCircle(width, height, f, this.paint);
        }
        Bitmap bitmap2 = this.borderBitmap;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, new RectF(width - f2, height - f2, width + f2, height + f2), this.borderPaint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int max = Math.max((int) (this.interiorDp * getResources().getDisplayMetrics().density), (int) (((this.interiorDp * 10) / 7) * getResources().getDisplayMetrics().density));
        setMeasuredDimension(max, max);
    }

    public final void setBorderImageUrl(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.borderImageUrl = value;
        loadBorderImage();
    }

    public final void setErrorResId(int i) {
        this.errorResId = i;
        loadDefaultImage();
    }

    public final void setImageUrl(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.imageUrl = value;
        loadImage();
    }

    public final void setInteriorDp(int i) {
        this.interiorDp = i;
        requestLayout();
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageBoxView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ImageBoxView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageBoxView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.interiorDp = 70;
        this.imageUrl = "";
        this.borderImageUrl = "";
        this.errorResId = -1;
        Paint paint = new Paint(1);
        this.paint = paint;
        Paint paint2 = new Paint(1);
        this.borderPaint = paint2;
        this.matrix = new Matrix();
        paint.setAntiAlias(true);
        paint2.setAntiAlias(true);
    }
}
