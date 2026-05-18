package com.zjwh.android_wh_physicalfitness.entity;

import androidx.annotation.DrawableRes;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B!\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tB\u001b\b\u0016\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0007¢\u0006\u0002\u0010\fR\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/PagerSlidingTabBean;", "", "()V", "text", "", "(Ljava/lang/String;)V", "type", "", "messageCount", "(Ljava/lang/String;II)V", "imageResIdNormal", "imageResIdSelected", "(II)V", "imageResId", "getImageResId", "()I", "setImageResId", "(I)V", "imageSelectResId", "getImageSelectResId", "setImageSelectResId", "getMessageCount", "setMessageCount", "getText", "()Ljava/lang/String;", "setText", "getType", "setType", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PagerSlidingTabBean {
    public static final int TYPE_IMAGE = 1;
    public static final int TYPE_MESSAGE = 2;
    public static final int TYPE_MESSAGE_WITH_COUNT = 3;
    private int imageResId;
    private int imageSelectResId;
    private int messageCount;

    @Nullable
    private String text;
    private int type;

    public PagerSlidingTabBean() {
    }

    public final int getImageResId() {
        return this.imageResId;
    }

    public final int getImageSelectResId() {
        return this.imageSelectResId;
    }

    public final int getMessageCount() {
        return this.messageCount;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final void setImageResId(int i) {
        this.imageResId = i;
    }

    public final void setImageSelectResId(int i) {
        this.imageSelectResId = i;
    }

    public final void setMessageCount(int i) {
        this.messageCount = i;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public PagerSlidingTabBean(@Nullable String str) {
        this.text = str;
    }

    public PagerSlidingTabBean(@Nullable String str, int i, int i2) {
        this.text = str;
        this.type = i;
        this.messageCount = i2;
    }

    public PagerSlidingTabBean(@DrawableRes int i, @DrawableRes int i2) {
        this.imageResId = i;
        this.imageSelectResId = i2;
        this.type = 1;
    }
}
