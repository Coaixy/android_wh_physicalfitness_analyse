package com.zjwh.android_wh_physicalfitness.common.action;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0012H\u0016J#\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\n\b\u0000\u0010\u0014*\u0004\u0018\u00010\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0016J#\u0010\u0017\u001a\u0004\u0018\u0001H\u0018\"\n\b\u0000\u0010\u0018*\u0004\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/common/action/BundleAction;", "", "getBoolean", "", "name", "", "defaultValue", "getBundle", "Landroid/os/Bundle;", "getDouble", "", "getFloat", "", "getInt", "", "getIntegerArrayList", "Ljava/util/ArrayList;", "getLong", "", "getParcelable", "P", "Landroid/os/Parcelable;", "(Ljava/lang/String;)Landroid/os/Parcelable;", "getSerializable", ExifInterface.LATITUDE_SOUTH, "Ljava/io/Serializable;", "(Ljava/lang/String;)Ljava/io/Serializable;", "getString", "getStringArrayList", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface BundleAction {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getBoolean(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return bundleAction.getBoolean(name, false);
        }

        public static double getDouble(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return bundleAction.getDouble(name, 0.0d);
        }

        public static float getFloat(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return bundleAction.getFloat(name, 0.0f);
        }

        public static int getInt(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return bundleAction.getInt(name, 0);
        }

        @Nullable
        public static ArrayList<Integer> getIntegerArrayList(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            if (bundle == null) {
                return null;
            }
            return bundle.getIntegerArrayList(name);
        }

        public static long getLong(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return bundleAction.getLong(name, 0L);
        }

        @Nullable
        public static <P extends Parcelable> P getParcelable(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            if (bundle == null) {
                return null;
            }
            return (P) bundle.getParcelable(name);
        }

        @Nullable
        public static <S extends Serializable> S getSerializable(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            if (bundle == null) {
                return null;
            }
            return (S) bundle.getSerializable(name);
        }

        @Nullable
        public static String getString(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            if (bundle == null) {
                return null;
            }
            return bundle.getString(name);
        }

        @Nullable
        public static ArrayList<String> getStringArrayList(@NotNull BundleAction bundleAction, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            if (bundle == null) {
                return null;
            }
            return bundle.getStringArrayList(name);
        }

        public static boolean getBoolean(@NotNull BundleAction bundleAction, @NotNull String name, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            return bundle == null ? z : bundle.getBoolean(name, z);
        }

        public static double getDouble(@NotNull BundleAction bundleAction, @NotNull String name, double d) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            return bundle == null ? d : bundle.getDouble(name, d);
        }

        public static float getFloat(@NotNull BundleAction bundleAction, @NotNull String name, float f) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            return bundle == null ? f : bundle.getFloat(name, f);
        }

        public static int getInt(@NotNull BundleAction bundleAction, @NotNull String name, int i) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            return bundle == null ? i : bundle.getInt(name, i);
        }

        public static long getLong(@NotNull BundleAction bundleAction, @NotNull String name, long j) {
            Intrinsics.checkNotNullParameter(name, "name");
            Bundle bundle = bundleAction.getBundle();
            return bundle == null ? j : bundle.getLong(name, j);
        }
    }

    boolean getBoolean(@NotNull String name);

    boolean getBoolean(@NotNull String name, boolean defaultValue);

    @Nullable
    Bundle getBundle();

    double getDouble(@NotNull String name);

    double getDouble(@NotNull String name, double defaultValue);

    float getFloat(@NotNull String name);

    float getFloat(@NotNull String name, float defaultValue);

    int getInt(@NotNull String name);

    int getInt(@NotNull String name, int defaultValue);

    @Nullable
    ArrayList<Integer> getIntegerArrayList(@NotNull String name);

    long getLong(@NotNull String name);

    long getLong(@NotNull String name, long defaultValue);

    @Nullable
    <P extends Parcelable> P getParcelable(@NotNull String name);

    @Nullable
    <S extends Serializable> S getSerializable(@NotNull String name);

    @Nullable
    String getString(@NotNull String name);

    @Nullable
    ArrayList<String> getStringArrayList(@NotNull String name);
}
