package androidx.camera.core.impl;

import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraFilter;
import androidx.camera.core.impl.CameraFilters;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class CameraFilters {
    public static final CameraFilter ANY = new CameraFilter() { // from class: d5
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            List lambda$static$0;
            lambda$static$0 = CameraFilters.lambda$static$0(list);
            return lambda$static$0;
        }
    };
    public static final CameraFilter NONE = new CameraFilter() { // from class: e5
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            List lambda$static$1;
            lambda$static$1 = CameraFilters.lambda$static$1(list);
            return lambda$static$1;
        }
    };

    private CameraFilters() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$static$0(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$static$1(List list) {
        return Collections.emptyList();
    }
}
