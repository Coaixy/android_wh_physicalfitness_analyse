package com.zjwh.android_wh_physicalfitness.utils.pic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.alibaba.idst.nui.FileUtil;
import com.kuaishou.weapon.p0.t;
import com.yalantis.ucrop.UCrop;
import com.yfanads.android.libs.net.UrlHttpUtil;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import com.zjwh.android_wh_physicalfitness.utils.DateUtil;
import com.zjwh.android_wh_physicalfitness.utils.SdkVersionUtil;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class PictureUtils {
    private static String DEFAULT_FOLDER_NAME = "EasyImage";
    private static final String FOLDER_LOCATION = "pl.aprilapps.folder_location";
    private static final String FOLDER_NAME = "pl.aprilapps.folder_name";
    public static final String KEY_LAST_CAMERA_PHOTO = "camera_last_photo_path";
    public static final String KEY_PHOTO_URI = "camera_photo_uri";
    private static final String PUBLIC_TEMP = "pl.aprilapps.public_temp";
    private static String TEMP_FOLDER_NAME = "Temp";
    private static boolean isHorizontalPic = false;

    private static UCrop advancedConfig(@NonNull UCrop uCrop) {
        UCrop.Options options = new UCrop.Options();
        options.setCompressionFormat(Bitmap.CompressFormat.JPEG);
        options.setCropGridColumnCount(0);
        options.setCropGridRowCount(0);
        options.setToolbarColor(-16777216);
        options.setStatusBarColor(-16777216);
        options.setCompressionQuality(100);
        options.setHideBottomControls(true);
        options.setFreeStyleCropEnabled(false);
        options.setAllowedGestures(1, 1, 1);
        return uCrop.withOptions(options);
    }

    private static UCrop basisConfig(@NonNull UCrop uCrop, int ratioX, int ratioY) {
        return (ratioX <= 0 || ratioY <= 0) ? uCrop : uCrop.withAspectRatio(ratioX, ratioY);
    }

    public static void choosePictureCallBack2(Context context, List<String> imagePaths, int radioX, int radioY) {
        File file;
        if (imagePaths != null) {
            try {
                if (imagePaths.size() > 0) {
                    String str = imagePaths.get(0);
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (SdkVersionUtil.greaterOrEqualQ()) {
                        file = new File(parseImagePathToAndroidQ(MyApplication.getMInstance(), str, System.currentTimeMillis() + ".jpg"));
                    } else {
                        file = new File(str);
                    }
                    Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".fileprovider", pickedExistingPicture(context, Uri.fromFile(file)));
                    if (uriForFile != null) {
                        startCropActivity(context, uriForFile, radioX, radioY);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static Intent createCameraIntent(Context context, File file) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        try {
            Uri createCameraPictureFile = createCameraPictureFile(context, file);
            grantWritePermission(context, intent, createCameraPictureFile);
            intent.putExtra("output", createCameraPictureFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return intent;
    }

    private static Uri createCameraPictureFile(Context context, File imagePath) {
        Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".fileprovider", imagePath);
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putString(KEY_PHOTO_URI, uriForFile.toString());
        edit.putString(KEY_LAST_CAMERA_PHOTO, imagePath.toString());
        edit.apply();
        return uriForFile;
    }

    private static int getBitmapDegree(String path) {
        try {
            int attributeInt = new ExifInterface(path).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static File getCameraPicturesLocation(Context context) throws IOException {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), DEFAULT_FOLDER_NAME);
        if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
            file = Environment.getExternalStorageDirectory();
        }
        return File.createTempFile(UUID.randomUUID().toString(), ".jpg", file);
    }

    private static String getFolderLocation(Context context) {
        File publicAppExternalDir = publicAppExternalDir(context);
        return PreferenceManager.getDefaultSharedPreferences(context).getString(FOLDER_LOCATION, publicAppExternalDir != null ? publicAppExternalDir.getPath() : null);
    }

    private static String getFolderName(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(FOLDER_NAME, DEFAULT_FOLDER_NAME);
    }

    public static Bitmap getImageBitmapToAndroidQ(Context context, Uri uri) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, t.k);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            return BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor(), null, options);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static float getImageRate(final String imgPath) {
        Bitmap decodeFile;
        if (imgPath.contains("content://")) {
            decodeFile = getImageBitmapToAndroidQ(MyApplication.getMInstance().getApplicationContext(), Uri.parse(imgPath));
        } else {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            decodeFile = BitmapFactory.decodeFile(imgPath, options);
        }
        if (decodeFile != null) {
            return (decodeFile.getHeight() * 1.0f) / decodeFile.getWidth();
        }
        return -1.0f;
    }

    private static String getMimeType(Context context, Uri uri) {
        return uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
    }

    private static void grantWritePermission(Context context, Intent intent, Uri uri) {
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            context.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    private static boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static void onCameraCallback(Context context) {
        onCameraCallback(context, 1, 1);
    }

    public static String parseImagePathToAndroidQ(Context ctx, String path, String customFileName) {
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            try {
                parcelFileDescriptor = ctx.getContentResolver().openFileDescriptor(Uri.parse(path), t.k);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (parcelFileDescriptor == null) {
                PictureFileUtils.close(parcelFileDescriptor);
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
            String lastImgSuffix = PictureMimeType.getLastImgSuffix("image/jpeg");
            String diskCacheDir = PictureFileUtils.getDiskCacheDir(ctx.getApplicationContext());
            if (TextUtils.isEmpty(customFileName)) {
                customFileName = DateUtil.INSTANCE.getCreateFileName("IMG_") + lastImgSuffix;
            }
            String str = diskCacheDir + File.separator + customFileName;
            File file = new File(str);
            if (file.exists()) {
                PictureFileUtils.close(parcelFileDescriptor);
                return str;
            }
            if (PictureFileUtils.copyFile(fileInputStream, file)) {
                PictureFileUtils.close(parcelFileDescriptor);
                return str;
            }
            PictureFileUtils.close(parcelFileDescriptor);
            return "";
        } catch (Throwable th) {
            PictureFileUtils.close(null);
            throw th;
        }
    }

    public static List<String> parseRealPath(Context context, List<String> imagePaths) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : imagePaths) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".fileprovider", pickedExistingPicture(context, Uri.fromFile(SdkVersionUtil.greaterOrEqualQ() ? new File(parseImagePathToAndroidQ(MyApplication.getMInstance(), str, System.currentTimeMillis() + ".jpg")) : new File(str)))).getPath());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    private static File pickedExistingPicture(Context context, Uri photoUri) throws IOException {
        InputStream openInputStream = context.getContentResolver().openInputStream(photoUri);
        File file = new File(tempImageDirectory(context), UUID.randomUUID().toString() + FileUtil.FILE_EXTENSION_SEPARATOR + getMimeType(context, photoUri));
        file.createNewFile();
        writeToFile(openInputStream, file);
        return file;
    }

    private static File privateTempDir(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), getFolderName(context));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private static File publicAppExternalDir(Context context) {
        return context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
    }

    private static File publicTempDir(Context context) {
        File file = new File(new File(getFolderLocation(context), getFolderName(context)), TEMP_FOLDER_NAME);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static void revokeWritePermission(Context context, Uri uri) {
        context.revokeUriPermission(uri, 3);
    }

    private static boolean saveMyBitmap(Bitmap mBitmap, String path) {
        if (mBitmap != null) {
            File file = new File(MyKey.TAKE_PICTURE_SAVE_PATH);
            try {
                if (!file.exists()) {
                    file.mkdirs();
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
                    mBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    try {
                        fileOutputStream.flush();
                        try {
                            fileOutputStream.close();
                            mBitmap.recycle();
                            return true;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return false;
                        }
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return false;
                    }
                } catch (FileNotFoundException e3) {
                    e3.printStackTrace();
                    return false;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        return false;
    }

    public static void setIsHorizontalPic(boolean isHor) {
        isHorizontalPic = isHor;
    }

    public static void showCameraAction(Context context) {
        showCameraAction(null, context);
    }

    private static void startCropActivity(Context context, @NonNull Uri uri, int ratioX, int ratioY) {
        advancedConfig(basisConfig(UCrop.of(uri, Uri.fromFile(new File(context.getCacheDir(), "CropImage.jpg"))), ratioX, ratioY)).start((Activity) context);
    }

    public static void startPhotoZoom(Context context, Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, UrlHttpUtil.FILE_TYPE_IMAGE);
        intent.putExtra("crop", "true");
        if (isHorizontalPic) {
            intent.putExtra("aspectX", 16);
            intent.putExtra("aspectY", 10);
            intent.putExtra("outputX", 960);
            intent.putExtra("outputY", 600);
        } else {
            intent.putExtra("aspectX", 1);
            intent.putExtra("aspectY", 1);
            intent.putExtra("outputX", 160);
            intent.putExtra("outputY", 160);
        }
        File file = new File(MyKey.TAKE_PICTURE_SAVE_PATH);
        if (!file.exists()) {
            file.mkdirs();
        }
        intent.putExtra("output", Uri.fromFile(new File(file, MyKey.TAKE_PICTURE_UNIVERSAL_NAME)));
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("scale", true);
        intent.putExtra("scaleUpIfNeeded", true);
        ((Activity) context).startActivityForResult(intent, 2);
    }

    @Nullable
    private static File takenCameraPicture(Context context) {
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(KEY_LAST_CAMERA_PHOTO, null);
        if (string != null) {
            return new File(string);
        }
        return null;
    }

    private static File tempImageDirectory(Context context) {
        File publicTempDir = PreferenceManager.getDefaultSharedPreferences(context).getBoolean(PUBLIC_TEMP, false) ? publicTempDir(context) : privateTempDir(context);
        if (!publicTempDir.exists()) {
            publicTempDir.mkdirs();
        }
        return publicTempDir;
    }

    private static void writeToFile(InputStream in, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = in.read(bArr);
                if (read <= 0) {
                    fileOutputStream.close();
                    in.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String zoomCallBack(Context context) {
        try {
            String str = MyKey.TAKE_PICTURE_SAVE_PATH;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            Bitmap decodeStream = BitmapFactory.decodeStream(context.getContentResolver().openInputStream(Uri.fromFile(new File(file, MyKey.TAKE_PICTURE_UNIVERSAL_NAME))));
            String str2 = str + System.currentTimeMillis() + MyKey.TAKE_PICTURE_UNIVERSAL_NAME;
            return saveMyBitmap(decodeStream, str2) ? str2 : "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static void onCameraCallback(Context context, int radioX, int radioY) {
        try {
            String string = PreferenceManager.getDefaultSharedPreferences(context).getString(KEY_PHOTO_URI, null);
            if (!TextUtils.isEmpty(string)) {
                revokeWritePermission(context, Uri.parse(string));
            }
            Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".fileprovider", takenCameraPicture(context));
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriForFile));
            startCropActivity(context, uriForFile, radioX, radioY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showCameraAction(Fragment fragment, Context context) {
        try {
            File cameraPicturesLocation = getCameraPicturesLocation(context);
            Intent createCameraIntent = createCameraIntent(context, cameraPicturesLocation);
            if (createCameraIntent.resolveActivity(context.getPackageManager()) == null) {
                ToastUtil.show(R.string.query_camera_error);
            } else if (!cameraPicturesLocation.exists()) {
                ToastUtil.show(R.string.msg_not_found_storage_card);
            } else if (context.getPackageManager().resolveActivity(createCameraIntent, 65536) == null) {
                ToastUtil.show(R.string.query_camera_error);
            } else if (fragment != null) {
                fragment.startActivityForResult(createCameraIntent, 1);
                MediaScannerConnection.scanFile(MyApplication.getMInstance(), new String[]{cameraPicturesLocation.getPath()}, null, null);
            } else {
                ((Activity) context).startActivityForResult(createCameraIntent, 1);
                MediaScannerConnection.scanFile(MyApplication.getMInstance(), new String[]{cameraPicturesLocation.getPath()}, null, null);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
