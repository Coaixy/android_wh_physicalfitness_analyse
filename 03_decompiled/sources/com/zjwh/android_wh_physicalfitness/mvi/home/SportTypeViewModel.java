package com.zjwh.android_wh_physicalfitness.mvi.home;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.umeng.analytics.pro.bm;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.aop.PermissionCallback;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.entity.PermissionsEntity;
import com.zjwh.android_wh_physicalfitness.entity.RunAreaModels;
import com.zjwh.android_wh_physicalfitness.entity.database.RunPoint;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFenceBean;
import com.zjwh.android_wh_physicalfitness.entity.sport.GeoFencesBean;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog;
import com.zjwh.sw.map.entity.SWLatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 N2\u00020\u0001:\u0001NB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00020@JB\u0010A\u001a\u00020B2\u0006\u0010?\u001a\u00020@2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020D2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020B0H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020B0HJB\u0010J\u001a\u00020B2\u0006\u0010?\u001a\u00020@2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020D2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020B0H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020B0HJJ\u0010K\u001a\u00020B2\u0006\u0010?\u001a\u00020@2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020D2\u0006\u0010L\u001a\u00020M2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020B0H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020B0HR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\bR\u001e\u00101\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u0010\u0018R\u001a\u0010;\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010+\"\u0004\b=\u0010-¨\u0006O"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "currentSelectedButton", "", "getCurrentSelectedButton", "()I", "setCurrentSelectedButton", "(I)V", "fiveType", "getFiveType", "setFiveType", "geoFencesBean", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "getGeoFencesBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "setGeoFencesBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;)V", "geoFencesList", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFencesBean;", "getGeoFencesList", "()Ljava/util/List;", "setGeoFencesList", "(Ljava/util/List;)V", "mCurLocLl", "Lcom/zjwh/sw/map/entity/SWLatLng;", "getMCurLocLl", "()Lcom/zjwh/sw/map/entity/SWLatLng;", "setMCurLocLl", "(Lcom/zjwh/sw/map/entity/SWLatLng;)V", "mCurLocation", "getMCurLocation", "setMCurLocation", "mPId", "getMPId", "setMPId", "mRunPoints", "", "Lcom/zjwh/android_wh_physicalfitness/entity/database/RunPoint;", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", bm.bw, "getPolicy", "setPolicy", MyKey.ROOM_ID, "getRoomId", "()Ljava/lang/Integer;", "setRoomId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "runAreaModels", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "getRunAreaModels", "setRunAreaModels", "runes", "getRunes", "setRunes", "getPermissions", "context", "Landroid/content/Context;", "getPermissionsBackgroundLocation", "", "text", "", CommonNetImpl.CANCEL, "confirm", "onCancel", "Lkotlin/Function0;", "onSuccess", "getPermissionsLocation", "getPermissionsType", "faceEnable", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportTypeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportTypeViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,441:1\n766#2:442\n857#2,2:443\n766#2:449\n857#2,2:450\n766#2:456\n857#2,2:457\n37#3,2:445\n37#3,2:452\n37#3,2:459\n13309#4,2:447\n13309#4,2:454\n13309#4,2:461\n*S KotlinDebug\n*F\n+ 1 SportTypeViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel\n*L\n129#1:442\n129#1:443,2\n250#1:449\n250#1:450,2\n372#1:456\n372#1:457,2\n130#1:445,2\n252#1:452,2\n373#1:459,2\n131#1:447,2\n253#1:454,2\n374#1:461,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportTypeViewModel extends ViewModel {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int selectedFreePosition;
    private static int selectedPosition;

    @Nullable
    private GeoFenceBean geoFencesBean;

    @Nullable
    private SWLatLng mCurLocLl;

    @Nullable
    private SWLatLng mCurLocation;

    @Nullable
    private String message;

    @Nullable
    private Integer roomId;

    @Nullable
    private List<RunAreaModels> runAreaModels;
    private int currentSelectedButton = 2;
    private int fiveType = -1;
    private int mPId = -1;
    private int policy = -1;

    @NotNull
    private String runes = "";

    @NotNull
    private final List<RunPoint> mRunPoints = new ArrayList();

    @NotNull
    private List<? extends GeoFencesBean> geoFencesList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel$Companion;", "", "()V", "selectedFreePosition", "", "getSelectedFreePosition$annotations", "getSelectedFreePosition", "()I", "setSelectedFreePosition", "(I)V", "selectedPosition", "getSelectedPosition$annotations", "getSelectedPosition", "setSelectedPosition", "filterGeoFences", "", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFencesBean;", "geoFence", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/GeoFenceBean;", "runAreaModels", "Lcom/zjwh/android_wh_physicalfitness/entity/RunAreaModels;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportTypeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportTypeViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,441:1\n1194#2,2:442\n1222#2,4:444\n1603#2,9:448\n1855#2:457\n1856#2:459\n1612#2:460\n1#3:458\n*S KotlinDebug\n*F\n+ 1 SportTypeViewModel.kt\ncom/zjwh/android_wh_physicalfitness/mvi/home/SportTypeViewModel$Companion\n*L\n49#1:442,2\n49#1:444,4\n52#1:448,9\n52#1:457\n52#1:459\n52#1:460\n52#1:458\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getSelectedFreePosition$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getSelectedPosition$annotations() {
        }

        @Nullable
        public final List<GeoFencesBean> filterGeoFences(@Nullable GeoFenceBean geoFence, @NotNull RunAreaModels runAreaModels) {
            List<GeoFencesBean> geoFences;
            Intrinsics.checkNotNullParameter(runAreaModels, "runAreaModels");
            if (geoFence == null || (geoFences = geoFence.getGeoFences()) == null || geoFences.isEmpty()) {
                return null;
            }
            List<GeoFencesBean> geoFences2 = geoFence.getGeoFences();
            Intrinsics.checkNotNullExpressionValue(geoFences2, "getGeoFences(...)");
            List<GeoFencesBean> list = geoFences2;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(Integer.valueOf(((GeoFencesBean) obj).getId()), obj);
            }
            List<Integer> fenceIds = runAreaModels.getFenceIds();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = fenceIds.iterator();
            while (it.hasNext()) {
                GeoFencesBean geoFencesBean = (GeoFencesBean) linkedHashMap.get(Integer.valueOf(((Number) it.next()).intValue()));
                if (geoFencesBean != null) {
                    arrayList.add(geoFencesBean);
                }
            }
            return arrayList;
        }

        public final int getSelectedFreePosition() {
            return SportTypeViewModel.selectedFreePosition;
        }

        public final int getSelectedPosition() {
            return SportTypeViewModel.selectedPosition;
        }

        public final void setSelectedFreePosition(int i) {
            SportTypeViewModel.selectedFreePosition = i;
        }

        public final void setSelectedPosition(int i) {
            SportTypeViewModel.selectedPosition = i;
        }

        private Companion() {
        }
    }

    public static final int getSelectedFreePosition() {
        return INSTANCE.getSelectedFreePosition();
    }

    public static final int getSelectedPosition() {
        return INSTANCE.getSelectedPosition();
    }

    public static final void setSelectedFreePosition(int i) {
        INSTANCE.setSelectedFreePosition(i);
    }

    public static final void setSelectedPosition(int i) {
        INSTANCE.setSelectedPosition(i);
    }

    public final int getCurrentSelectedButton() {
        return this.currentSelectedButton;
    }

    public final int getFiveType() {
        return this.fiveType;
    }

    @Nullable
    public final GeoFenceBean getGeoFencesBean() {
        return this.geoFencesBean;
    }

    @NotNull
    public final List<GeoFencesBean> getGeoFencesList() {
        return this.geoFencesList;
    }

    @Nullable
    public final SWLatLng getMCurLocLl() {
        return this.mCurLocLl;
    }

    @Nullable
    public final SWLatLng getMCurLocation() {
        return this.mCurLocation;
    }

    public final int getMPId() {
        return this.mPId;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0064 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getPermissions(@org.jetbrains.annotations.NotNull android.content.Context r10) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils r0 = com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils.INSTANCE
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r2 = "OPEN_BACKGROUND_SENSOR"
            java.lang.Object r0 = r0.getSyncData(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            boolean r1 = com.gyf.immersionbar.OSUtils.isFlymeOS()
            java.lang.String r2 = "android.permission.ACTIVITY_RECOGNITION"
            java.lang.String r3 = "android.permission.MANAGE_EXTERNAL_STORAGE"
            java.lang.String r4 = "android.permission.BODY_SENSORS"
            r5 = 2
            if (r1 != 0) goto L4e
            java.lang.String r1 = com.zjwh.android_wh_physicalfitness.utils.DeviceInfo.getDeviceName()
            java.lang.String r6 = "getDeviceName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r6)
            java.lang.String r6 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            r6 = 0
            r7 = 0
            java.lang.String r8 = "meizu"
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r8, r6, r5, r7)
            if (r1 != 0) goto L4e
            if (r0 == 0) goto L43
            goto L4e
        L43:
            java.lang.String r0 = "android.permission.BODY_SENSORS_BACKGROUND"
            java.lang.String[] r0 = new java.lang.String[]{r4, r0, r3, r2}
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            goto L56
        L4e:
            java.lang.String[] r0 = new java.lang.String[]{r4, r3, r2}
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
        L56:
            java.lang.String r1 = "android.permission.ACCESS_FINE_LOCATION"
            java.lang.String r2 = "android.permission.ACCESS_COARSE_LOCATION"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            boolean r1 = com.hjq.permissions.XXPermissions.isGranted(r10, r1)
            if (r1 != 0) goto L66
            r10 = 1
            return r10
        L66:
            boolean r10 = com.hjq.permissions.XXPermissions.isGranted(r10, r0)
            if (r10 == 0) goto L6d
            goto L6e
        L6d:
            r5 = 3
        L6e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel.getPermissions(android.content.Context):int");
    }

    public final void getPermissionsBackgroundLocation(@NotNull final Context context, @NotNull CharSequence text, @NotNull CharSequence cancel, @NotNull CharSequence confirm, @NotNull final Function0<Unit> onCancel, @NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        final ArrayList arrayListOf = CollectionsKt.arrayListOf(Permission.ACCESS_BACKGROUND_LOCATION);
        ArrayList arrayListOf2 = CollectionsKt.arrayListOf("用于应用在后台时，记录用户运动数据。需要选择《始终允许》，而不能选择《仅在使用中允许》");
        ArrayList arrayList = new ArrayList();
        if (XXPermissions.isGranted(context, arrayListOf)) {
            onSuccess.invoke();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListOf) {
            if (true ^ XXPermissions.isGranted(context, arrayListOf)) {
                arrayList2.add(obj);
            }
        }
        List zip = CollectionsKt.zip(arrayList2, arrayListOf2);
        for (Pair pair : (Pair[]) zip.toArray(new Pair[0])) {
            String str = (String) pair.getFirst();
            if (Intrinsics.areEqual(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
                String string = context.getString(R.string.common_permission_location_background);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new PermissionsEntity(0, string, (String) pair.getSecond(), "📍", false));
            } else if (Intrinsics.areEqual(str, Permission.CAMERA)) {
                arrayList.add(new PermissionsEntity(0, "相机", (String) pair.getSecond(), "📷", false));
            }
        }
        new PermissionsDialog.Builder(context).setTitle("权限提醒").setContent(text).setConfirm(confirm).setCancelable(true).setCanceledOnTouchOutside(true).setList(arrayList, true).setListener(new PermissionsDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel$getPermissionsBackgroundLocation$2
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                onCancel.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
            public void onSelected(@Nullable BaseDialog dialog) {
                XXPermissions permission = XXPermissions.with(context).permission(arrayListOf);
                final Function0<Unit> function0 = onSuccess;
                final Function0<Unit> function02 = onCancel;
                permission.request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel$getPermissionsBackgroundLocation$2$onSelected$1
                    @Override // com.hjq.permissions.OnPermissionCallback
                    public void onGranted(@NotNull List<String> permissions, boolean allGranted) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        if (allGranted) {
                            function0.invoke();
                        } else {
                            AppExtendKt.toast("授权失败");
                            function02.invoke();
                        }
                    }
                });
            }
        }).show();
    }

    public final void getPermissionsLocation(@NotNull final Context context, @NotNull CharSequence text, @NotNull CharSequence cancel, @NotNull CharSequence confirm, @NotNull final Function0<Unit> onCancel, @NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        final ArrayList arrayListOf = CollectionsKt.arrayListOf("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
        ArrayList arrayListOf2 = CollectionsKt.arrayListOf("用于获取用户的精准定位，生成跑步轨迹", "用于获取用户的粗略定位，生成跑步轨迹");
        ArrayList arrayList = new ArrayList();
        if (XXPermissions.isGranted(context, arrayListOf)) {
            onSuccess.invoke();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListOf) {
            if (true ^ XXPermissions.isGranted(context, arrayListOf)) {
                arrayList2.add(obj);
            }
        }
        List zip = CollectionsKt.zip(arrayList2, arrayListOf2);
        for (Pair pair : (Pair[]) zip.toArray(new Pair[0])) {
            String str = (String) pair.getFirst();
            if (Intrinsics.areEqual(str, "android.permission.ACCESS_FINE_LOCATION")) {
                arrayList.add(new PermissionsEntity(0, "精准定位权限", (String) pair.getSecond(), "📍", false));
            } else if (Intrinsics.areEqual(str, "android.permission.ACCESS_COARSE_LOCATION")) {
                arrayList.add(new PermissionsEntity(0, "粗略定位权限", (String) pair.getSecond(), "📍", false));
            }
        }
        new PermissionsDialog.Builder(context).setTitle("权限提醒").setContent(text).setConfirm(confirm).setCancelable(true).setCanceledOnTouchOutside(true).setList(arrayList, true).setListener(new PermissionsDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel$getPermissionsLocation$2
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
            public void onCancel(@Nullable BaseDialog dialog) {
                onCancel.invoke();
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.PermissionsDialog.OnListener
            public void onSelected(@Nullable BaseDialog dialog) {
                XXPermissions permission = XXPermissions.with(context).permission(arrayListOf);
                final Function0<Unit> function0 = onSuccess;
                final Function0<Unit> function02 = onCancel;
                permission.request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel$getPermissionsLocation$2$onSelected$1
                    @Override // com.hjq.permissions.OnPermissionCallback
                    public void onGranted(@NotNull List<String> permissions, boolean allGranted) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        if (allGranted) {
                            function0.invoke();
                        } else {
                            AppExtendKt.toast("授权失败");
                            function02.invoke();
                        }
                    }
                });
            }
        }).show();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getPermissionsType(@org.jetbrains.annotations.NotNull final android.content.Context r23, @org.jetbrains.annotations.NotNull java.lang.CharSequence r24, @org.jetbrains.annotations.NotNull java.lang.CharSequence r25, @org.jetbrains.annotations.NotNull java.lang.CharSequence r26, boolean r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.home.SportTypeViewModel.getPermissionsType(android.content.Context, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    public final int getPolicy() {
        return this.policy;
    }

    @Nullable
    public final Integer getRoomId() {
        return this.roomId;
    }

    @Nullable
    public final List<RunAreaModels> getRunAreaModels() {
        return this.runAreaModels;
    }

    @NotNull
    public final String getRunes() {
        return this.runes;
    }

    public final void setCurrentSelectedButton(int i) {
        this.currentSelectedButton = i;
    }

    public final void setFiveType(int i) {
        this.fiveType = i;
    }

    public final void setGeoFencesBean(@Nullable GeoFenceBean geoFenceBean) {
        this.geoFencesBean = geoFenceBean;
    }

    public final void setGeoFencesList(@NotNull List<? extends GeoFencesBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.geoFencesList = list;
    }

    public final void setMCurLocLl(@Nullable SWLatLng sWLatLng) {
        this.mCurLocLl = sWLatLng;
    }

    public final void setMCurLocation(@Nullable SWLatLng sWLatLng) {
        this.mCurLocation = sWLatLng;
    }

    public final void setMPId(int i) {
        this.mPId = i;
    }

    public final void setMessage(@Nullable String str) {
        this.message = str;
    }

    public final void setPolicy(int i) {
        this.policy = i;
    }

    public final void setRoomId(@Nullable Integer num) {
        this.roomId = num;
    }

    public final void setRunAreaModels(@Nullable List<RunAreaModels> list) {
        this.runAreaModels = list;
    }

    public final void setRunes(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.runes = str;
    }
}
