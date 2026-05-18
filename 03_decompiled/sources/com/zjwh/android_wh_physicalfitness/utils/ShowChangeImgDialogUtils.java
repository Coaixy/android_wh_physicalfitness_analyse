package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.aop.PermissionCallback;
import com.zjwh.android_wh_physicalfitness.entity.PermissionsEntity;
import com.zjwh.android_wh_physicalfitness.mvi.MultiImageSelectorActivity;
import com.zjwh.android_wh_physicalfitness.othe.PermissionManager;
import com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils;
import com.zjwh.android_wh_physicalfitness.utils.pic.PictureUtils;
import com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ShowChangeImgDialogUtils {

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$1, reason: invalid class name */
    public class AnonymousClass1 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;
        final /* synthetic */ int val$selectCount;
        final /* synthetic */ int val$selectMode;

        public AnonymousClass1(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener, final int val$selectCount, final int val$selectMode) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
            this.val$selectCount = val$selectCount;
            this.val$selectMode = val$selectMode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr, final int i, final int i2) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.1.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        Intent intent = new Intent(activity, (Class<?>) MultiImageSelectorActivity.class);
                        intent.putExtra("show_camera", false);
                        intent.putExtra("max_select_count", i);
                        intent.putExtra("select_count_mode", i2);
                        if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                            activity.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.INSTANCE.show("无法启动系统相册");
                        }
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于上传头像", "💾", false));
                strArr = new String[]{Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于上传头像", "💾", false));
                strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            final int i = this.val$selectCount;
            final int i2 = this.val$selectMode;
            final String[] strArr2 = strArr;
            permissionManager.showPermissions((Context) activity, strArr, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooO0OO
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass1.this.lambda$onClick$0(activity, strArr2, zArr, i, i2);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$2, reason: invalid class name */
    public class AnonymousClass2 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;

        public AnonymousClass2(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.2.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        PictureUtils.showCameraAction(activity);
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            this.val$permissionsList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于头像", "📷", false));
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于上传头像", "💾", false));
                strArr = new String[]{Permission.CAMERA, Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于上传头像", "💾", false));
                strArr = new String[]{Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            final String[] strArr2 = strArr;
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            permissionManager.showPermissions((Context) activity, strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooO0o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass2.this.lambda$onClick$0(activity, strArr2, zArr);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$3, reason: invalid class name */
    public class AnonymousClass3 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;
        final /* synthetic */ int val$selectCount;
        final /* synthetic */ int val$selectMode;

        public AnonymousClass3(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener, final int val$selectCount, final int val$selectMode) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
            this.val$selectCount = val$selectCount;
            this.val$selectMode = val$selectMode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr, final int i, final int i2) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.3.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        Intent intent = new Intent(activity, (Class<?>) MultiImageSelectorActivity.class);
                        intent.putExtra("show_camera", false);
                        intent.putExtra("max_select_count", i);
                        intent.putExtra("select_count_mode", i2);
                        if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                            activity.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.INSTANCE.show("无法启动系统相册");
                        }
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于上传头像", "💾", false));
                strArr = new String[]{Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于上传头像", "💾", false));
                strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            final int i = this.val$selectCount;
            final int i2 = this.val$selectMode;
            final String[] strArr2 = strArr;
            permissionManager.showPermissions((Context) activity, strArr, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooO
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass3.this.lambda$onClick$0(activity, strArr2, zArr, i, i2);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$4, reason: invalid class name */
    public class AnonymousClass4 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;

        public AnonymousClass4(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.4.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        PictureUtils.showCameraAction(activity);
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            this.val$permissionsList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于头像", "📷", false));
            final String[] strArr = Build.VERSION.SDK_INT >= 33 ? new String[]{Permission.CAMERA} : new String[]{Permission.CAMERA};
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            permissionManager.showPermissions((Context) activity, strArr, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooOO0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass4.this.lambda$onClick$0(activity, strArr, zArr);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$5, reason: invalid class name */
    public class AnonymousClass5 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;
        final /* synthetic */ int val$selectCount;
        final /* synthetic */ int val$selectMode;

        public AnonymousClass5(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener, final int val$selectCount, final int val$selectMode) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
            this.val$selectCount = val$selectCount;
            this.val$selectMode = val$selectMode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr, final int i, final int i2) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.5.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        Intent intent = new Intent(activity, (Class<?>) MultiImageSelectorActivity.class);
                        intent.putExtra("show_camera", false);
                        intent.putExtra("max_select_count", i);
                        intent.putExtra("select_count_mode", i2);
                        if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                            activity.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.INSTANCE.show("无法启动系统相册");
                        }
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于上传凭证", "💾", false));
                strArr = new String[]{Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于上传凭证", "💾", false));
                strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            final int i = this.val$selectCount;
            final int i2 = this.val$selectMode;
            final String[] strArr2 = strArr;
            permissionManager.showPermissions((Context) activity, strArr, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooOO0O
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass5.this.lambda$onClick$0(activity, strArr2, zArr, i, i2);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$6, reason: invalid class name */
    public class AnonymousClass6 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;

        public AnonymousClass6(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.6.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        PictureUtils.showCameraAction(activity);
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            this.val$permissionsList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于上传凭证", "📷", false));
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于上传凭证", "💾", false));
                strArr = new String[]{Permission.CAMERA, Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于上传凭证", "💾", false));
                strArr = new String[]{Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            final String[] strArr2 = strArr;
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            permissionManager.showPermissions((Context) activity, strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooOOO0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass6.this.lambda$onClick$0(activity, strArr2, zArr);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$7, reason: invalid class name */
    public class AnonymousClass7 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;
        final /* synthetic */ int val$selectCount;
        final /* synthetic */ int val$selectMode;

        public AnonymousClass7(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener, final int val$selectCount, final int val$selectMode) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
            this.val$selectCount = val$selectCount;
            this.val$selectMode = val$selectMode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr, final int i, final int i2) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.7.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        Intent intent = new Intent(activity, (Class<?>) MultiImageSelectorActivity.class);
                        intent.putExtra("show_camera", false);
                        intent.putExtra("max_select_count", i);
                        intent.putExtra("select_count_mode", i2);
                        if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                            activity.startActivityForResult(intent, 0);
                        } else {
                            ToastUtil.INSTANCE.show("无法启动系统相册");
                        }
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于发送动态", "💾", false));
                strArr = new String[]{Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于发送动态", "💾", false));
                strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            final int i = this.val$selectCount;
            final int i2 = this.val$selectMode;
            final String[] strArr2 = strArr;
            permissionManager.showPermissions((Context) activity, strArr, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooOOO
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass7.this.lambda$onClick$0(activity, strArr2, zArr, i, i2);
                    return lambda$onClick$0;
                }
            });
        }
    }

    /* renamed from: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils$8, reason: invalid class name */
    public class AnonymousClass8 implements ActionItemDialog.OnSheetItemClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ boolean[] val$isCallCancelListener;
        final /* synthetic */ ArrayList val$permissionsList;

        public AnonymousClass8(final ArrayList val$permissionsList, final Activity val$activity, final boolean[] val$isCallCancelListener) {
            this.val$permissionsList = val$permissionsList;
            this.val$activity = val$activity;
            this.val$isCallCancelListener = val$isCallCancelListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Unit lambda$onClick$0(final Activity activity, String[] strArr, final boolean[] zArr) {
            XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.8.1
                @Override // com.hjq.permissions.OnPermissionCallback
                public void onGranted(List<String> permissions, boolean all) {
                    if (all) {
                        zArr[0] = false;
                        PictureUtils.showCameraAction(activity);
                    }
                }
            });
            return null;
        }

        @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
        public void onClick(int which) {
            String[] strArr;
            this.val$permissionsList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于发送动态", "📷", false));
            if (Build.VERSION.SDK_INT >= 33) {
                this.val$permissionsList.add(new PermissionsEntity(0, "读取照片", "用于发送动态", "💾", false));
                strArr = new String[]{Permission.CAMERA, Permission.READ_MEDIA_IMAGES};
            } else {
                this.val$permissionsList.add(new PermissionsEntity(0, "存储权限", "用于发送动态", "💾", false));
                strArr = new String[]{Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            final String[] strArr2 = strArr;
            PermissionManager permissionManager = PermissionManager.INSTANCE;
            final Activity activity = this.val$activity;
            ArrayList arrayList = this.val$permissionsList;
            final boolean[] zArr = this.val$isCallCancelListener;
            permissionManager.showPermissions((Context) activity, strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: com.zjwh.android_wh_physicalfitness.utils.OooOOOO
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$onClick$0;
                    lambda$onClick$0 = ShowChangeImgDialogUtils.AnonymousClass8.this.lambda$onClick$0(activity, strArr2, zArr);
                    return lambda$onClick$0;
                }
            });
        }
    }

    public static void actionChangeDynamicDialog(final Activity activity, final int selectCount, final int selectMode, final View.OnClickListener cancelListener) {
        ActionItemDialog builder = new ActionItemDialog(activity).builder();
        final boolean[] zArr = {true};
        if (cancelListener != null) {
            builder.setOnListenerCancel(new View.OnClickListener() { // from class: tt0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShowChangeImgDialogUtils.lambda$actionChangeDynamicDialog$3(zArr, cancelListener, view);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        ActionItemDialog canceledOnTouchOutside = builder.setCancelable(true).setCanceledOnTouchOutside(true);
        String string = activity.getString(R.string.txt_take_pic);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Black;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new AnonymousClass8(arrayList, activity, zArr)).addSheetItem(activity.getString(R.string.txt_choose_local_pic), sheetItemColor, new AnonymousClass7(arrayList, activity, zArr, selectCount, selectMode)).show();
    }

    public static void actionChangeIconBoxDialog(final Activity activity, final int selectCount, final int selectMode, final View.OnClickListener cancelListener) {
        ActionItemDialog builder = new ActionItemDialog(activity).builder();
        final boolean[] zArr = {true};
        if (cancelListener != null) {
            builder.setOnListenerCancel(new View.OnClickListener() { // from class: au0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShowChangeImgDialogUtils.lambda$actionChangeIconBoxDialog$1(zArr, cancelListener, view);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        ActionItemDialog canceledOnTouchOutside = builder.setCancelable(true).setCanceledOnTouchOutside(true);
        String string = activity.getString(R.string.txt_take_pic);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Black;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new AnonymousClass4(arrayList, activity, zArr)).addSheetItem(activity.getString(R.string.txt_choose_local_pic), sheetItemColor, new AnonymousClass3(arrayList, activity, zArr, selectCount, selectMode)).show();
    }

    private static void actionChangeIconDialog(final Activity activity, final int selectCount, final int selectMode, final View.OnClickListener cancelListener) {
        ActionItemDialog builder = new ActionItemDialog(activity).builder();
        final boolean[] zArr = {true};
        if (cancelListener != null) {
            builder.setOnListenerCancel(new View.OnClickListener() { // from class: yt0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShowChangeImgDialogUtils.lambda$actionChangeIconDialog$0(zArr, cancelListener, view);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        ActionItemDialog canceledOnTouchOutside = builder.setCancelable(true).setCanceledOnTouchOutside(true);
        String string = activity.getString(R.string.txt_take_pic);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Black;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new AnonymousClass2(arrayList, activity, zArr)).addSheetItem(activity.getString(R.string.txt_choose_local_pic), sheetItemColor, new AnonymousClass1(arrayList, activity, zArr, selectCount, selectMode)).show();
    }

    private static void actionChangeOpenAlbumDialog(final Activity activity, final int selectCount, final int selectMode, final View.OnClickListener cancelListener) {
        ActionItemDialog builder = new ActionItemDialog(activity).builder();
        final boolean[] zArr = {true};
        if (cancelListener != null) {
            builder.setOnListenerCancel(new View.OnClickListener() { // from class: qt0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShowChangeImgDialogUtils.lambda$actionChangeOpenAlbumDialog$2(zArr, cancelListener, view);
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        ActionItemDialog canceledOnTouchOutside = builder.setCancelable(true).setCanceledOnTouchOutside(true);
        String string = activity.getString(R.string.txt_take_pic);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Black;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new AnonymousClass6(arrayList, activity, zArr)).addSheetItem(activity.getString(R.string.txt_choose_local_pic), sheetItemColor, new AnonymousClass5(arrayList, activity, zArr, selectCount, selectMode)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$actionChangeDynamicDialog$3(boolean[] zArr, View.OnClickListener onClickListener, View view) {
        if (zArr[0]) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$actionChangeIconBoxDialog$1(boolean[] zArr, View.OnClickListener onClickListener, View view) {
        if (zArr[0]) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$actionChangeIconDialog$0(boolean[] zArr, View.OnClickListener onClickListener, View view) {
        if (zArr[0]) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$actionChangeOpenAlbumDialog$2(boolean[] zArr, View.OnClickListener onClickListener, View view) {
        if (zArr[0]) {
            onClickListener.onClick(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$showChangeIconDialog$4(final Fragment fragment, String[] strArr) {
        XXPermissions.with(fragment).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.9
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(List<String> permissions, boolean allGranted) {
                if (allGranted) {
                    Fragment fragment2 = Fragment.this;
                    PictureUtils.showCameraAction(fragment2, fragment2.getContext());
                }
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showChangeIconDialog$5(ArrayList arrayList, final Fragment fragment, int i) {
        String[] strArr;
        arrayList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于背景", "📷", false));
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(new PermissionsEntity(0, "读取照片", "用于上传背景", "💾", false));
            strArr = new String[]{Permission.CAMERA, Permission.READ_MEDIA_IMAGES};
        } else {
            arrayList.add(new PermissionsEntity(0, "存储权限", "用于上传背景", "💾", false));
            strArr = new String[]{Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        final String[] strArr2 = strArr;
        PermissionManager.INSTANCE.showPermissions(fragment.getContext(), strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: rt0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$showChangeIconDialog$4;
                lambda$showChangeIconDialog$4 = ShowChangeImgDialogUtils.lambda$showChangeIconDialog$4(Fragment.this, strArr2);
                return lambda$showChangeIconDialog$4;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$showChangeIconDialog$6(final Fragment fragment, String[] strArr, final int i, final int i2) {
        XXPermissions.with(fragment).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.10
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(List<String> permissions, boolean allGranted) {
                if (allGranted) {
                    Intent intent = new Intent(Fragment.this.getActivity(), (Class<?>) MultiImageSelectorActivity.class);
                    intent.putExtra("show_camera", false);
                    intent.putExtra("max_select_count", i);
                    intent.putExtra("select_count_mode", i2);
                    if (Fragment.this.getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                        Fragment.this.startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.INSTANCE.show("无法启动系统相册");
                    }
                }
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showChangeIconDialog$7(ArrayList arrayList, final Fragment fragment, final int i, final int i2, int i3) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(new PermissionsEntity(0, "读取照片", "用于上传背景", "💾", false));
            strArr = new String[]{Permission.READ_MEDIA_IMAGES};
        } else {
            arrayList.add(new PermissionsEntity(0, "存储权限", "用于上传背景", "💾", false));
            strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        final String[] strArr2 = strArr;
        PermissionManager.INSTANCE.showPermissions(fragment.getContext(), strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: zt0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$showChangeIconDialog$6;
                lambda$showChangeIconDialog$6 = ShowChangeImgDialogUtils.lambda$showChangeIconDialog$6(Fragment.this, strArr2, i, i2);
                return lambda$showChangeIconDialog$6;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$showUserBgDialog$10(final Activity activity, String[] strArr, final int i, final int i2) {
        XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.12
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(List<String> permissions, boolean allGranted) {
                if (allGranted) {
                    Intent intent = new Intent(activity, (Class<?>) MultiImageSelectorActivity.class);
                    intent.putExtra("show_camera", false);
                    intent.putExtra("max_select_count", i);
                    intent.putExtra("select_count_mode", i2);
                    if (activity.getPackageManager().resolveActivity(intent, 65536) != null) {
                        activity.startActivityForResult(intent, 0);
                    } else {
                        ToastUtil.INSTANCE.show("无法启动系统相册");
                    }
                }
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showUserBgDialog$11(ArrayList arrayList, final Activity activity, final int i, final int i2, int i3) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(new PermissionsEntity(0, "读取照片", "用于上传背景", "💾", false));
            strArr = new String[]{Permission.READ_MEDIA_IMAGES};
        } else {
            arrayList.add(new PermissionsEntity(0, "存储权限", "用于上传背景", "💾", false));
            strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        final String[] strArr2 = strArr;
        PermissionManager.INSTANCE.showPermissions((Context) activity, strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: xt0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$showUserBgDialog$10;
                lambda$showUserBgDialog$10 = ShowChangeImgDialogUtils.lambda$showUserBgDialog$10(activity, strArr2, i, i2);
                return lambda$showUserBgDialog$10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$showUserBgDialog$8(final Activity activity, String[] strArr) {
        XXPermissions.with(activity).permission(strArr).request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils.11
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(List<String> permissions, boolean allGranted) {
                if (allGranted) {
                    PictureUtils.showCameraAction(activity);
                }
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showUserBgDialog$9(ArrayList arrayList, final Activity activity, int i) {
        String[] strArr;
        arrayList.add(new PermissionsEntity(0, "摄像头", "用于拍摄照片，并将照片用于背景", "📷", false));
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(new PermissionsEntity(0, "读取照片", "用于上传背景", "💾", false));
            strArr = new String[]{Permission.CAMERA, Permission.READ_MEDIA_IMAGES};
        } else {
            arrayList.add(new PermissionsEntity(0, "存储权限", "用于上传背景", "💾", false));
            strArr = new String[]{Permission.CAMERA, "android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        final String[] strArr2 = strArr;
        PermissionManager.INSTANCE.showPermissions((Context) activity, strArr2, (List<PermissionsEntity>) arrayList, true, new Function0() { // from class: ut0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$showUserBgDialog$8;
                lambda$showUserBgDialog$8 = ShowChangeImgDialogUtils.lambda$showUserBgDialog$8(activity, strArr2);
                return lambda$showUserBgDialog$8;
            }
        });
    }

    public static void showChangeIconDialog(final Activity activity, final int selectCount, final int selectMode) {
        actionChangeIconDialog(activity, selectCount, selectMode, null);
    }

    public static void showChangeOpenAlbumDialog(final Activity activity, final int selectCount, final int selectMode, final View.OnClickListener cancelListener) {
        actionChangeOpenAlbumDialog(activity, selectCount, selectMode, cancelListener);
    }

    public static void showUserBgDialog(final Activity activity, final int selectCount, final int selectMode) {
        final ArrayList arrayList = new ArrayList();
        ActionItemDialog canceledOnTouchOutside = new ActionItemDialog(activity).builder().setCancelable(true).setCanceledOnTouchOutside(true);
        String string = activity.getString(R.string.txt_take_pic);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Black;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new ActionItemDialog.OnSheetItemClickListener() { // from class: pt0
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i) {
                ShowChangeImgDialogUtils.lambda$showUserBgDialog$9(arrayList, activity, i);
            }
        }).addSheetItem(activity.getString(R.string.txt_choose_local_pic), sheetItemColor, new ActionItemDialog.OnSheetItemClickListener() { // from class: st0
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i) {
                ShowChangeImgDialogUtils.lambda$showUserBgDialog$11(arrayList, activity, selectCount, selectMode, i);
            }
        }).show();
    }

    public static void showChangeIconDialog(final Activity activity, final int selectCount, final int selectMode, final View.OnClickListener cancelListener) {
        actionChangeIconDialog(activity, selectCount, selectMode, cancelListener);
    }

    public static void showChangeIconDialog(final Fragment fragment, final int selectCount, final int selectMode) {
        final ArrayList arrayList = new ArrayList();
        ActionItemDialog canceledOnTouchOutside = new ActionItemDialog(fragment.getContext()).builder().setCancelable(true).setCanceledOnTouchOutside(true);
        String string = fragment.getString(R.string.txt_take_pic);
        ActionItemDialog.SheetItemColor sheetItemColor = ActionItemDialog.SheetItemColor.Black;
        canceledOnTouchOutside.addSheetItem(string, sheetItemColor, new ActionItemDialog.OnSheetItemClickListener() { // from class: vt0
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i) {
                ShowChangeImgDialogUtils.lambda$showChangeIconDialog$5(arrayList, fragment, i);
            }
        }).addSheetItem(fragment.getString(R.string.txt_choose_local_pic), sheetItemColor, new ActionItemDialog.OnSheetItemClickListener() { // from class: wt0
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ActionItemDialog.OnSheetItemClickListener
            public final void onClick(int i) {
                ShowChangeImgDialogUtils.lambda$showChangeIconDialog$7(arrayList, fragment, selectCount, selectMode, i);
            }
        }).show();
    }
}
