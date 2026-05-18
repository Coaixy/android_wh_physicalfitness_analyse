package com.zjwh.android_wh_physicalfitness.othe.screenshot;

import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u00017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J'\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u0005J!\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010&J\u0012\u0010'\u001a\u00020$2\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0002J!\u0010(\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010+J\u0006\u0010,\u001a\u00020\u001eJ\u0010\u0010-\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010\u0012J\u0014\u0010/\u001a\u00020\f*\u00020\u00142\u0006\u00100\u001a\u00020\bH\u0002J\u0014\u00101\u001a\u00020\u0005*\u00020\u00142\u0006\u00102\u001a\u00020\bH\u0002J0\u00103\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b04*\u00020\u00142\u0006\u0010\"\u001a\u00020\u00052\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\bH\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotEventDispatcher;", "", "()V", "KEYWORDS", "", "", "[Ljava/lang/String;", "MAX_COST_TIME", "", "MEDIA_PROJECTIONS", "MEDIA_PROJECTIONS_API_16", "SCREEN_SHOT_DEBOUNCE_MS", "", "debounceLock", "lastDispatchedTime", "screenRealSize", "Landroid/graphics/Point;", "screenShotConfigListener", "Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotListener;", "getContentResolverCursor", "Landroid/database/Cursor;", "contentUri", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "maxCount", "getImageSize", "imagePath", "getRealScreenSize", "handleMediaContentChange", "", "startListenTime", "(Landroid/net/Uri;Landroid/content/Context;Ljava/lang/Long;)V", "handleScreenShot", "filePath", "isFileCreationTimeLegal", "", "dateAdded", "(Ljava/lang/Long;Ljava/lang/Long;)Z", "isFilePathLegal", "isFileSizeLegal", "width", "height", "(Ljava/lang/Integer;Ljava/lang/Integer;)Z", "refreshScreenShotConfig", "setScreenShotConfig", "screenShotListener", "getScreenShotFileDateAdded", "dateAddedIndex", "getScreenShotFilePath", "dataIndex", "getScreenShotFileSize", "Lkotlin/Pair;", "widthIndex", "heightIndex", "ScreenShotTrackerLRUMap", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ScreenShotEventDispatcher {
    private static final int MAX_COST_TIME = 10000;
    private static final long SCREEN_SHOT_DEBOUNCE_MS = 2500;
    private static volatile long lastDispatchedTime;

    @Nullable
    private static Point screenRealSize;

    @Nullable
    private static ScreenShotListener screenShotConfigListener;

    @NotNull
    public static final ScreenShotEventDispatcher INSTANCE = new ScreenShotEventDispatcher();

    @NotNull
    private static final Object debounceLock = new Object();

    @NotNull
    private static final String[] MEDIA_PROJECTIONS = {"_data", "date_added"};

    @NotNull
    private static final String[] MEDIA_PROJECTIONS_API_16 = {"_data", "date_added", "width", "height"};

    @NotNull
    private static final String[] KEYWORDS = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0002\b\u0002\b\u0002\u0018\u0000 \n2\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004:\u0001\nB\u0005¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotEventDispatcher$ScreenShotTrackerLRUMap;", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "()V", "removeEldestEntry", "", "eldest", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ScreenShotTrackerLRUMap extends LinkedHashMap<String, Long> {
        private static final float LOAD_FACTOR = 0.75f;
        private static final int MAX_CAPACITY = 30;

        public ScreenShotTrackerLRUMap() {
            super(30, 0.75f, true);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        public /* bridge */ boolean containsValue(Long l) {
            return super.containsValue((Object) l);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
            return getEntries();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Long get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public final /* bridge */ Long getOrDefault(Object obj, Long l) {
            return !(obj instanceof String) ? l : getOrDefault((String) obj, l);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Long> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Long remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(@Nullable Map.Entry<String, Long> eldest) {
            return size() > 30;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<Long> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof Long) {
                return containsValue((Long) obj);
            }
            return false;
        }

        public /* bridge */ Long get(String str) {
            return (Long) super.get((Object) str);
        }

        public /* bridge */ Long getOrDefault(String str, Long l) {
            return (Long) super.getOrDefault((Object) str, (String) l);
        }

        public /* bridge */ Long remove(String str) {
            return (Long) super.remove((Object) str);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (Long) obj2);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof Long)) {
                return remove((String) obj, (Long) obj2);
            }
            return false;
        }

        public /* bridge */ boolean remove(String str, Long l) {
            return super.remove((Object) str, (Object) l);
        }
    }

    private ScreenShotEventDispatcher() {
    }

    private final Cursor getContentResolverCursor(Uri contentUri, Context context, int maxCount) {
        if (Build.VERSION.SDK_INT >= 29) {
            Bundle bundle = new Bundle();
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_modified"});
            bundle.putInt("android:query-arg-sort-direction", 1);
            bundle.putInt("android:query-arg-limit", maxCount);
            return context.getContentResolver().query(contentUri, MEDIA_PROJECTIONS_API_16, bundle, null);
        }
        return context.getContentResolver().query(contentUri, MEDIA_PROJECTIONS, null, null, "date_modified desc limit " + maxCount);
    }

    public static /* synthetic */ Cursor getContentResolverCursor$default(ScreenShotEventDispatcher screenShotEventDispatcher, Uri uri, Context context, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1;
        }
        return screenShotEventDispatcher.getContentResolverCursor(uri, context, i);
    }

    private final Point getImageSize(String imagePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(imagePath, options);
        return new Point(options.outWidth, options.outHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Point getRealScreenSize(Context context) {
        Point point;
        Point point2 = null;
        try {
            point = new Point();
        } catch (Exception unused) {
        }
        try {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
            return point;
        } catch (Exception unused2) {
            point2 = point;
            return point2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getScreenShotFileDateAdded(Cursor cursor, int i) {
        return cursor.getLong(i) * 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getScreenShotFilePath(Cursor cursor, int i) {
        String string = cursor.getString(i);
        return string == null ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Integer, Integer> getScreenShotFileSize(Cursor cursor, String str, int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            return new Pair<>(Integer.valueOf(cursor.getInt(i)), Integer.valueOf(cursor.getInt(i2)));
        }
        Point imageSize = getImageSize(str);
        return new Pair<>(Integer.valueOf(imageSize.x), Integer.valueOf(imageSize.y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFileCreationTimeLegal(Long dateAdded, Long startListenTime) {
        if (dateAdded != null && startListenTime != null) {
            long j = 1000;
            if (dateAdded.longValue() / j >= startListenTime.longValue() / j && System.currentTimeMillis() - dateAdded.longValue() <= 10000) {
                return true;
            }
        }
        AppExtendKt.log("  startListenTime: " + startListenTime + " \n");
        Objects.toString(Unit.INSTANCE);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFilePathLegal(String filePath) {
        if (filePath == null || filePath.length() == 0) {
            AppExtendKt.log("error: path " + filePath);
            return false;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = filePath.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        for (String str : KEYWORDS) {
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFileSizeLegal(Integer width, Integer height) {
        Point point = screenRealSize;
        if (point == null || width == null || height == null) {
            return false;
        }
        if ((width.intValue() <= point.x && height.intValue() <= point.y) || (height.intValue() <= point.x && width.intValue() <= point.y)) {
            return true;
        }
        AppExtendKt.log("error: size");
        return false;
    }

    public final void handleMediaContentChange(@NotNull Uri contentUri, @Nullable Context context, @Nullable Long startListenTime) {
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new ScreenShotEventDispatcher$handleMediaContentChange$1(context, contentUri, startListenTime, null), 3, null);
    }

    public final void handleScreenShot(@Nullable String filePath) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ScreenShotEventDispatcher$handleScreenShot$1(filePath, null), 3, null);
    }

    public final void refreshScreenShotConfig() {
        screenShotConfigListener = null;
        lastDispatchedTime = 0L;
    }

    public final void setScreenShotConfig(@Nullable ScreenShotListener screenShotListener) {
        screenShotConfigListener = screenShotListener;
    }
}
