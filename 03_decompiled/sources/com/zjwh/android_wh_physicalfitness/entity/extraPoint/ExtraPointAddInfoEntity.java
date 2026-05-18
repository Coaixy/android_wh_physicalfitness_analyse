package com.zjwh.android_wh_physicalfitness.entity.extraPoint;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/ExtraPointAddInfoEntity;", "", "sid", "", "sname", "", "categoryDTOS", "", "Lcom/zjwh/android_wh_physicalfitness/entity/extraPoint/CategoryDTOSEntity;", "(ILjava/lang/String;Ljava/util/List;)V", "getCategoryDTOS", "()Ljava/util/List;", "getSid", "()I", "getSname", "()Ljava/lang/String;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ExtraPointAddInfoEntity {

    @Nullable
    private final List<CategoryDTOSEntity> categoryDTOS;
    private final int sid;

    @Nullable
    private final String sname;

    public ExtraPointAddInfoEntity(int i, @Nullable String str, @Nullable List<CategoryDTOSEntity> list) {
        this.sid = i;
        this.sname = str;
        this.categoryDTOS = list;
    }

    @Nullable
    public final List<CategoryDTOSEntity> getCategoryDTOS() {
        return this.categoryDTOS;
    }

    public final int getSid() {
        return this.sid;
    }

    @Nullable
    public final String getSname() {
        return this.sname;
    }
}
