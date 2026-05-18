package com.zjwh.android_wh_physicalfitness.config;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.alibaba.idst.nui.FileUtil;
import com.zjwh.android_wh_physicalfitness.utils.pic.PictureFileUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PictureMimeType {
    public static final String DCIM = "DCIM/Camera";
    public static final String JPEG = ".jpg";
    public static final String MIME_TYPE_3GP = "video/3gp";
    public static final String MIME_TYPE_AUDIO = "audio/mpeg";
    public static final String MIME_TYPE_AVI = "video/avi";
    public static final String MIME_TYPE_BMP = "image/bmp";
    public static final String MIME_TYPE_GIF = "image/gif";
    public static final String MIME_TYPE_IMAGE = "image/jpeg";
    public static final String MIME_TYPE_JPEG = "image/jpeg";
    public static final String MIME_TYPE_JPG = "image/jpg";
    public static final String MIME_TYPE_MP4 = "video/mp4";
    public static final String MIME_TYPE_MPEG = "video/mpeg";
    public static final String MIME_TYPE_PNG = "image/png";
    public static final String MIME_TYPE_PREFIX_AUDIO = "audio";
    public static final String MIME_TYPE_PREFIX_IMAGE = "image";
    public static final String MIME_TYPE_PREFIX_VIDEO = "video";
    public static final String MIME_TYPE_VIDEO = "video/mp4";
    public static final String MIME_TYPE_WEBP = "image/webp";
    public static final String MP4 = ".mp4";
    public static final String PNG = ".png";

    public static boolean eqAudio(String mimeType) {
        return mimeType != null && mimeType.startsWith("audio");
    }

    public static boolean eqImage(String mimeType) {
        return mimeType != null && mimeType.startsWith("image");
    }

    public static boolean eqVideo(String mimeType) {
        return mimeType != null && mimeType.startsWith("video");
    }

    public static String getImageMimeType(String path) {
        try {
            if (TextUtils.isEmpty(path)) {
                return "image/jpeg";
            }
            String name = new File(path).getName();
            return "image/" + name.substring(name.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR) + 1);
        } catch (Exception e) {
            e.printStackTrace();
            return "image/jpeg";
        }
    }

    public static String getLastImgSuffix(String mineType) {
        try {
            int lastIndexOf = mineType.lastIndexOf("/") + 1;
            if (lastIndexOf <= 0) {
                return PNG;
            }
            return FileUtil.FILE_EXTENSION_SEPARATOR + mineType.substring(lastIndexOf);
        } catch (Exception e) {
            e.printStackTrace();
            return PNG;
        }
    }

    public static String getLastImgType(String path) {
        char c;
        try {
            int lastIndexOf = path.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR);
            if (lastIndexOf <= 0) {
                return PNG;
            }
            String substring = path.substring(lastIndexOf);
            switch (substring.hashCode()) {
                case 1436279:
                    if (substring.equals(".BMP")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1440950:
                    if (substring.equals(".GIF")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1449755:
                    if (substring.equals(".PNG")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1468055:
                    if (substring.equals(".bmp")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1472726:
                    if (substring.equals(".gif")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 1475827:
                    if (substring.equals(".jpg")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1481531:
                    if (substring.equals(PNG)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 44765590:
                    if (substring.equals(".JPEG")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 45142218:
                    if (substring.equals(".WEBP")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 45750678:
                    if (substring.equals(".jpeg")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 46127306:
                    if (substring.equals(".webp")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                    return substring;
                default:
                    return PNG;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return PNG;
        }
    }

    public static String getMimeType(File file) {
        if (file != null) {
            String name = file.getName();
            if (name.endsWith(".mp4") || name.endsWith(".avi") || name.endsWith(".3gpp") || name.endsWith(".3gp") || name.endsWith(".mov")) {
                return "video/mp4";
            }
            if (name.endsWith(".PNG") || name.endsWith(PNG) || name.endsWith(".jpeg") || name.endsWith(".gif") || name.endsWith(".GIF") || name.endsWith(".jpg") || name.endsWith(".webp") || name.endsWith(".WEBP") || name.endsWith(".JPEG") || name.endsWith(".bmp")) {
                return "image/jpeg";
            }
            if (name.endsWith(PictureFileUtils.POST_AUDIO) || name.endsWith(".amr") || name.endsWith(".aac") || name.endsWith(".war") || name.endsWith(".flac") || name.endsWith(".lamr")) {
                return "audio/mpeg";
            }
        }
        return "image/jpeg";
    }

    public static String getMimeTypeFromMediaContentUri(Context context, Uri uri) {
        String type = uri.getScheme().equals("content") ? context.getContentResolver().getType(uri) : MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString()).toLowerCase());
        return TextUtils.isEmpty(type) ? "image/jpeg" : type;
    }

    public static boolean isGif(String mimeType) {
        return mimeType != null && (mimeType.equals("image/gif") || mimeType.equals("image/GIF"));
    }

    public static boolean isHttp(String path) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.startsWith("http") || path.startsWith("https") || path.startsWith("/http") || path.startsWith("/https");
    }

    public static boolean isJPEG(String mimeType) {
        if (TextUtils.isEmpty(mimeType)) {
            return false;
        }
        return mimeType.startsWith("image/jpeg") || mimeType.startsWith("image/jpg");
    }

    public static boolean isJPG(String mimeType) {
        if (TextUtils.isEmpty(mimeType)) {
            return false;
        }
        return mimeType.startsWith("image/jpg");
    }

    public static boolean isMimeTypeSame(String oldMimeType, String newMimeType) {
        return getMimeType(oldMimeType) == getMimeType(newMimeType);
    }

    public static boolean isSuffixOfImage(String name) {
        return (!TextUtils.isEmpty(name) && name.endsWith(".PNG")) || name.endsWith(PNG) || name.endsWith(".jpeg") || name.endsWith(".gif") || name.endsWith(".GIF") || name.endsWith(".jpg") || name.endsWith(".webp") || name.endsWith(".WEBP") || name.endsWith(".JPEG") || name.endsWith(".bmp");
    }

    public static final String of3GP() {
        return MIME_TYPE_3GP;
    }

    public static final String ofAVI() {
        return MIME_TYPE_AVI;
    }

    public static final int ofAll() {
        return 0;
    }

    @Deprecated
    public static final int ofAudio() {
        return 3;
    }

    public static final String ofBMP() {
        return MIME_TYPE_BMP;
    }

    public static final String ofGIF() {
        return "image/gif";
    }

    public static final int ofImage() {
        return 1;
    }

    public static final String ofJPEG() {
        return "image/jpeg";
    }

    public static final String ofMP4() {
        return "video/mp4";
    }

    public static final String ofMPEG() {
        return "video/mpeg";
    }

    public static final String ofPNG() {
        return "image/png";
    }

    public static final int ofVideo() {
        return 2;
    }

    public static final String ofWEBP() {
        return MIME_TYPE_WEBP;
    }

    public static String s(Context context, String mimeType) {
        context.getApplicationContext();
        if (eqVideo(mimeType)) {
            return "";
        }
        eqAudio(mimeType);
        return "";
    }

    public static String getMimeType(Context context, Uri uri) {
        Cursor query;
        int columnIndexOrThrow;
        if ("content".equals(uri.getScheme()) && (query = context.getApplicationContext().getContentResolver().query(uri, new String[]{"mime_type"}, null, null, null)) != null) {
            if (query.moveToFirst() && (columnIndexOrThrow = query.getColumnIndexOrThrow("mime_type")) > -1) {
                return query.getString(columnIndexOrThrow);
            }
            query.close();
            return "image/jpeg";
        }
        return "image/jpeg";
    }

    public static int getMimeType(String mimeType) {
        if (TextUtils.isEmpty(mimeType)) {
            return 1;
        }
        if (mimeType.startsWith("video")) {
            return 2;
        }
        return mimeType.startsWith("audio") ? 3 : 1;
    }
}
