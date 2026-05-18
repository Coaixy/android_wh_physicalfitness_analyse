package com.life.humanaction.staisport.utils.record;

import androidx.core.app.NotificationCompat;
import com.bumptech.glide.Registry;
import com.cdo.oaps.ad.OapsKey;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00018\u0000H¦\u0002¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/life/humanaction/staisport/utils/record/IYapVideoProvider;", Registry.BUCKET_BITMAP, "", "next", "()Ljava/lang/Object;", NotificationCompat.CATEGORY_PROGRESS, "", "", OapsKey.KEY_SIZE, "", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IYapVideoProvider<Bitmap> {
    @Nullable
    Bitmap next();

    void progress(float progress);

    int size();
}
