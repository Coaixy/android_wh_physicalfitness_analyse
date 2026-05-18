package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.zjwh.android_wh_physicalfitness.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ(\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bJ\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J$\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/TextViewDrawable;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mBOTTOM", "", "mLEFT", "mRIGHT", "mTOP", "clearAllDrawable", "", "drawDrawable", "mDrawable", "Landroid/graphics/drawable/Drawable;", "mWidth", "mHeight", "mLocation", "init", "initDrawable", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextViewDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextViewDrawable.kt\ncom/zjwh/android_wh_physicalfitness/view/TextViewDrawable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1#2:89\n1559#3:90\n1590#3,4:91\n*S KotlinDebug\n*F\n+ 1 TextViewDrawable.kt\ncom/zjwh/android_wh_physicalfitness/view/TextViewDrawable\n*L\n45#1:90\n45#1:91,4\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TextViewDrawable extends AppCompatTextView {
    private final int mBOTTOM;
    private final int mLEFT;
    private final int mRIGHT;
    private final int mTOP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextViewDrawable(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTOP = 1;
        this.mBOTTOM = 2;
        this.mLEFT = 3;
        this.mRIGHT = 4;
        if (attributeSet != null) {
            init(attributeSet);
        }
    }

    private final void init(AttributeSet attrs) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.TextViewDrawable);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        CollectionsKt.arrayListOf(Integer.valueOf(this.mTOP), Integer.valueOf(this.mBOTTOM), Integer.valueOf(this.mLEFT), Integer.valueOf(this.mRIGHT));
        ArrayList arrayListOf = CollectionsKt.arrayListOf(Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableTopWidth), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableBottomWidth), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableLeftWidth), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableRightWidth));
        ArrayList arrayListOf2 = CollectionsKt.arrayListOf(Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableTopHeight), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableBottomHeight), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableLeftHeight), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableRightHeight));
        ArrayList arrayListOf3 = CollectionsKt.arrayListOf(Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableTop), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableBottom), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableLeft), Integer.valueOf(R.styleable.TextViewDrawable_cusDrawableRight));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayListOf3, 10));
        int i = 0;
        for (Object obj : arrayListOf3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Drawable drawable = obtainStyledAttributes.getDrawable(((Number) obj).intValue());
            Object obj2 = arrayListOf.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(((Number) obj2).intValue(), 0);
            Object obj3 = arrayListOf2.get(i);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            arrayList.add(initDrawable(drawable, dimensionPixelSize, obtainStyledAttributes.getDimensionPixelSize(((Number) obj3).intValue(), 0)));
            i = i2;
        }
        if (arrayList.isEmpty()) {
            clearAllDrawable();
        } else {
            setCompoundDrawables((Drawable) arrayList.get(2), (Drawable) arrayList.get(0), (Drawable) arrayList.get(3), (Drawable) arrayList.get(1));
        }
        obtainStyledAttributes.recycle();
    }

    private final Drawable initDrawable(Drawable mDrawable, int mWidth, int mHeight) {
        if (mWidth != 0 && mHeight != 0 && mDrawable != null) {
            mDrawable.setBounds(0, 0, mWidth, mHeight);
        }
        return mDrawable;
    }

    public final void clearAllDrawable() {
        setCompoundDrawables(null, null, null, null);
    }

    public final void drawDrawable(@Nullable Drawable mDrawable, int mWidth, int mHeight, int mLocation) {
        if (mWidth != 0 && mHeight != 0 && mDrawable != null) {
            mDrawable.setBounds(0, 0, mWidth, mHeight);
        }
        if (mLocation == this.mLEFT) {
            setCompoundDrawables(mDrawable, null, null, null);
            return;
        }
        if (mLocation == this.mTOP) {
            setCompoundDrawables(null, mDrawable, null, null);
        } else if (mLocation == this.mRIGHT) {
            setCompoundDrawables(null, null, mDrawable, null);
        } else if (mLocation == this.mBOTTOM) {
            setCompoundDrawables(null, null, null, mDrawable);
        }
    }
}
