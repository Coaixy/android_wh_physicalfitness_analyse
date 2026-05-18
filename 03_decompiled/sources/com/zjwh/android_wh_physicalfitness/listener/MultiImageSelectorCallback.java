package com.zjwh.android_wh_physicalfitness.listener;

import com.zjwh.android_wh_physicalfitness.entity.ImageEntity;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/listener/MultiImageSelectorCallback;", "", "onCameraShot", "", "imageFile", "Ljava/io/File;", "onImageSelected", "path", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageEntity;", "onImageUnselected", "onMultiImageSelect", "onSingleImageSelected", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface MultiImageSelectorCallback {
    void onCameraShot(@NotNull File imageFile);

    void onImageSelected(@NotNull ImageEntity path);

    void onImageUnselected(@NotNull ImageEntity path);

    void onMultiImageSelect();

    void onSingleImageSelected(@NotNull ImageEntity path);
}
