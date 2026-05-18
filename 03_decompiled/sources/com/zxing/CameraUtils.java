package com.zxing;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.Camera;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CameraUtils {
    private static CameraUtils myCamPara;
    private CameraSizeComparator sizeComparator = new CameraSizeComparator();

    public static class CameraSizeComparator implements Comparator<Camera.Size> {
        private CameraSizeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Camera.Size lhs, Camera.Size rhs) {
            int i = lhs.width;
            int i2 = rhs.width;
            if (i == i2) {
                return 0;
            }
            return i > i2 ? 1 : -1;
        }
    }

    private boolean equalRate(Camera.Size s, float rate) {
        return ((double) Math.abs((((float) s.width) / ((float) s.height)) - rate)) <= 0.2d;
    }

    private Camera.Size getBestSize(List<Camera.Size> list, float rate) {
        float f = 100.0f;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Camera.Size size = list.get(i2);
            float f2 = rate - (size.width / size.height);
            if (Math.abs(f2) < f) {
                f = Math.abs(f2);
                i = i2;
            }
        }
        return list.get(i);
    }

    public static CameraUtils getInstance() {
        CameraUtils cameraUtils = myCamPara;
        if (cameraUtils != null) {
            return cameraUtils;
        }
        CameraUtils cameraUtils2 = new CameraUtils();
        myCamPara = cameraUtils2;
        return cameraUtils2;
    }

    public static int getNavigationBarHeight(Resources resources) {
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    private static void makeDir(File file) {
        File file2 = new File(file.getParent());
        if (file2.exists()) {
            return;
        }
        file2.mkdirs();
    }

    private Bitmap rotatingImageView(int id, int angle, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        if (id == 1) {
            matrix.postScale(-1.0f, 1.0f);
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public Camera.Size getPictureSize(List<Camera.Size> list, int th, float rate) {
        Collections.sort(list, this.sizeComparator);
        int i = 0;
        for (Camera.Size size : list) {
            if (size.width > th && equalRate(size, rate)) {
                break;
            }
            i++;
        }
        return i == list.size() ? getBestSize(list, rate) : list.get(i);
    }

    public Camera.Size getPreviewSize(List<Camera.Size> list, int th, float rate) {
        Collections.sort(list, this.sizeComparator);
        int i = 0;
        for (Camera.Size size : list) {
            if (size.width > th && equalRate(size, rate)) {
                break;
            }
            i++;
        }
        return i == list.size() ? getBestSize(list, rate) : list.get(i);
    }

    public void setCameraDisplayOrientation(Activity activity, int cameraId, Camera camera) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(cameraId, cameraInfo);
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int i = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i = 90;
            } else if (rotation == 2) {
                i = 180;
            } else if (rotation == 3) {
                i = 270;
            }
        }
        int i2 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i) % 360)) % 360 : ((cameraInfo.orientation - i) + 360) % 360;
        if (camera != null) {
            camera.setDisplayOrientation(i2);
        }
    }

    public Bitmap setTakePictureOrientation(int id, Bitmap bitmap) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(id, cameraInfo);
        return rotatingImageView(id, cameraInfo.orientation, bitmap);
    }
}
