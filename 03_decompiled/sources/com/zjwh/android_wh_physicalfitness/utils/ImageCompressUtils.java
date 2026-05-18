package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor;
import com.zjwh.android_wh_physicalfitness.utils.pic.PictureUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ImageCompressUtils {
    public static String DEFAULT_DISK_CACHE_DIR = "jimu_thumb";
    public static final int FIRST_GEAR = 1;
    private static final String TAG = "com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils";
    public static final int THIRD_GEAR = 3;
    private final File mCacheDir;
    private File mFile;
    private List<File> mFileList;
    private File[] mResultList;
    private int gear = 3;
    private int mPosition = 0;
    private int count = 0;
    private List<File> files = new ArrayList();
    private AsyncExecutor executor = new AsyncExecutor();

    public class CompressWorker extends AsyncExecutor.Worker<File> {
        private OnCompressListener listener;
        private File mOriginal;
        private int mType;

        public CompressWorker(File file, int type, OnCompressListener l) {
            this.mType = type;
            this.mOriginal = file;
            this.listener = l;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.Worker
        public File doInBackground() {
            try {
                return this.mType == 1 ? ImageCompressUtils.this.firstCompress(this.mOriginal) : ImageCompressUtils.this.thirdCompress(this.mOriginal.getAbsolutePath());
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.Worker
        public void onPostExecute(File data) {
            super.onPostExecute((CompressWorker) data);
            if (data == null) {
                this.listener.onError();
            } else {
                this.listener.onSuccess(data);
            }
        }
    }

    public class CompressWorkerMulti extends AsyncExecutor.Worker<List<File>> {
        private OnCompressMultiListener listener;
        private List<File> mOriginal;
        private int mType;

        public CompressWorkerMulti(List<File> files, int type, OnCompressMultiListener l) {
            this.mType = type;
            this.mOriginal = files;
            this.listener = l;
        }

        @Override // com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.Worker
        public List<File> doInBackground() {
            File file;
            ArrayList arrayList = new ArrayList();
            for (File file2 : this.mOriginal) {
                try {
                    file = this.mType == 1 ? ImageCompressUtils.this.firstCompress(file2) : ImageCompressUtils.this.thirdCompress(file2.getAbsolutePath());
                } catch (Exception e) {
                    e.printStackTrace();
                    file = null;
                }
                arrayList.add(file);
            }
            return arrayList;
        }

        @Override // com.zjwh.android_wh_physicalfitness.utils.AsyncExecutor.Worker
        public void onPostExecute(List<File> data) {
            super.onPostExecute((CompressWorkerMulti) data);
            if (data == null) {
                this.listener.onError();
            } else {
                this.listener.onSuccess(data);
            }
        }
    }

    public class MyRunnable implements Runnable {
        private File file;
        private OnCompressMultiListener listener;
        private int pos;
        private int size;

        public MyRunnable(File file, int pos, int size, OnCompressMultiListener listener) {
            this.file = file;
            this.size = size;
            this.listener = listener;
            this.pos = pos;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file;
            OnCompressMultiListener onCompressMultiListener;
            try {
                file = ImageCompressUtils.this.gear == 1 ? ImageCompressUtils.this.firstCompress(this.file) : ImageCompressUtils.this.thirdCompress(this.file.getAbsolutePath());
            } catch (Exception e) {
                e.printStackTrace();
                file = null;
            }
            ImageCompressUtils.this.mResultList[this.pos] = file;
            ImageCompressUtils.this.mPosition++;
            if (this.size != ImageCompressUtils.this.mPosition || (onCompressMultiListener = this.listener) == null) {
                return;
            }
            onCompressMultiListener.onSuccess(Arrays.asList(ImageCompressUtils.this.mResultList));
        }
    }

    public interface OnCompressListener {
        void onError();

        void onSuccess(File file);
    }

    public interface OnCompressMultiListener {
        void onError();

        void onSuccess(List<File> files);
    }

    private ImageCompressUtils(Context context) {
        this.mCacheDir = getPhotoCacheDir(context);
    }

    private int[] calculateTargetSize(int width, int height, boolean isJpg) {
        int max = Math.max(width, height);
        int min = Math.min(width, height);
        int i = isJpg ? 4000 : 2000;
        if (max <= i && min >= 64) {
            return new int[]{width, height};
        }
        float f = max > i ? i / max : 1.0f;
        float f2 = min < 64 ? 64 / min : 1.0f;
        if (max * f2 <= i) {
            f = Math.max(f, f2);
        }
        if (f == 1.0f) {
            return new int[]{width, height};
        }
        int round = Math.round(width * f);
        int round2 = Math.round(height * f);
        if (round < round2) {
            round = Math.max(round, 64);
        } else {
            round2 = Math.max(round2, 64);
        }
        return new int[]{round, round2};
    }

    private Bitmap compress(String imagePath, int width, int height) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(imagePath, options);
        int i2 = options.outHeight;
        int i3 = options.outWidth;
        if (i2 > height || i3 > width) {
            int i4 = i2 / 2;
            int i5 = i3 / 2;
            i = 1;
            while (i4 / i > height && i5 / i > width) {
                i *= 2;
            }
        } else {
            i = 1;
        }
        options.inSampleSize = i;
        options.inJustDecodeBounds = false;
        int ceil = (int) Math.ceil(options.outHeight / height);
        int ceil2 = (int) Math.ceil(options.outWidth / width);
        if (ceil > 1 || ceil2 > 1) {
            if (ceil > ceil2) {
                options.inSampleSize = ceil;
            } else {
                options.inSampleSize = ceil2;
            }
        }
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(imagePath, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized File firstCompress(final File file) {
        String absolutePath;
        absolutePath = file.getAbsolutePath();
        return compress(absolutePath, this.mCacheDir.getAbsolutePath() + "/" + System.currentTimeMillis() + ".jpg", 0, 0, getImageSpinAngle(absolutePath), 512L);
    }

    public static ImageCompressUtils from(Context weakReference) {
        Context context = (Context) new WeakReference(weakReference).get();
        return context == null ? new ImageCompressUtils(weakReference) : new ImageCompressUtils(context);
    }

    private String getImageMimeType(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        options.inJustDecodeBounds = false;
        return options.outMimeType;
    }

    private int getImageSpinAngle(String path) {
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

    public static File getPhotoCacheDir(Context context) {
        return getPhotoCacheDir(context, DEFAULT_DISK_CACHE_DIR);
    }

    public static boolean isFileExists(Context context, String filePath) {
        return Build.VERSION.SDK_INT >= 29 ? isFileExistsQ(context, filePath) || isFileExistsLegacy(filePath) : isFileExistsLegacy(filePath);
    }

    private static boolean isFileExistsLegacy(String filePath) {
        return new File(filePath).exists();
    }

    @RequiresApi(api = 29)
    private static boolean isFileExistsQ(Context context, String filePath) {
        Cursor query;
        try {
            query = context.getContentResolver().query(Uri.parse(filePath), null, null, null, null);
        } catch (Exception unused) {
        }
        if (query != null && query.getCount() > 0) {
            query.close();
            return true;
        }
        if (query != null) {
            query.close();
        }
        return false;
    }

    private boolean isJpegFormat(String mimeType) {
        if (mimeType == null) {
            return false;
        }
        return mimeType.equals("image/jpeg") || mimeType.equals("image/jpg");
    }

    private static Bitmap rotatingImage(int angle, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private File saveImage(String filePath, Bitmap bitmap, long hopeSize) {
        long j = 1024 * hopeSize;
        int i = 0;
        File file = new File(filePath.substring(0, filePath.lastIndexOf("/")));
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        long length = byteArrayOutputStream.toByteArray().length;
        while (true) {
            int i3 = i2 - i;
            if (i3 > 0.5d) {
                byteArrayOutputStream.reset();
                int i4 = (i3 / 2) + i;
                bitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                long length2 = byteArrayOutputStream.toByteArray().length;
                if (Math.abs(j - length2) > 32768 && Math.abs(length - length2) > 32768) {
                    if (length2 > j) {
                        i2 = i4;
                    } else {
                        i = i4;
                    }
                    length = length2;
                }
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(filePath);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return new File(filePath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized File thirdCompress(final String filePath) {
        String str;
        int imageSpinAngle;
        int i;
        int i2;
        double d;
        double pow;
        try {
            str = this.mCacheDir.getAbsolutePath() + "/" + System.currentTimeMillis() + ".jpg";
            imageSpinAngle = getImageSpinAngle(filePath);
            int i3 = getImageSize(filePath)[0];
            int i4 = 1;
            int i5 = getImageSize(filePath)[1];
            if (i3 % 2 == 1) {
                i3++;
            }
            if (i5 % 2 == 1) {
                i5++;
            }
            int min = Math.min(i3, i5);
            int max = Math.max(i3, i5);
            double d2 = max;
            double d3 = min / d2;
            double d4 = 100.0d;
            if (d3 <= 1.0d && d3 > 0.5625d) {
                d = 60.0d;
                if (max < 1664) {
                    double pow2 = ((min * max) / Math.pow(1664.0d, 2.0d)) * 150.0d;
                    if (pow2 >= 60.0d) {
                        d = pow2;
                    }
                    i = i3;
                    i2 = i5;
                } else if (max < 4990) {
                    i = min / 2;
                    i2 = max / 2;
                    double pow3 = ((i * i2) / Math.pow(2495.0d, 2.0d)) * 300.0d;
                    if (pow3 >= 60.0d) {
                        d = pow3;
                    }
                } else if (max < 10240) {
                    i = min / 4;
                    i2 = max / 4;
                    pow = ((i * i2) / Math.pow(2560.0d, 2.0d)) * 300.0d;
                    if (pow < 100.0d) {
                    }
                    d4 = pow;
                } else {
                    int i6 = max / 1280;
                    i = min / i6;
                    i2 = max / i6;
                    pow = ((i * i2) / Math.pow(2560.0d, 2.0d)) * 300.0d;
                    if (pow < 100.0d) {
                    }
                    d4 = pow;
                }
            } else if (d3 > 0.5625d || d3 <= 0.5d) {
                double d5 = 1280.0d / d3;
                int ceil = (int) Math.ceil(d2 / d5);
                i = min / ceil;
                i2 = max / ceil;
                double d6 = ((i * i2) / (d5 * 1280.0d)) * 500.0d;
                if (d6 >= 100.0d) {
                    d4 = d6;
                }
            } else {
                if (max / 1280 != 0) {
                    i4 = max / 1280;
                }
                i = min / i4;
                i2 = max / i4;
                double d7 = ((i * i2) / 3686400.0d) * 200.0d;
                if (d7 >= 100.0d) {
                    d4 = d7;
                }
            }
            d = d4;
        } catch (Throwable th) {
            throw th;
        }
        return compress(filePath, str, i, i2, imageSpinAngle, (long) d);
    }

    public void asyncMulti(final OnCompressMultiListener listener) {
        List<File> list = this.mFileList;
        if (list == null) {
            throw new NullPointerException("the image file list cannot be null, please call .load() before this method!");
        }
        if (listener == null) {
            throw new NullPointerException("the listener must be attached!");
        }
        int size = list.size();
        this.mResultList = new File[size];
        this.mPosition = 0;
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.min(size, 5));
        for (int i = 0; i < size; i++) {
            newFixedThreadPool.execute(new MyRunnable(this.mFileList.get(i), i, size, listener));
        }
    }

    public void asyncMulti2(final OnCompressMultiListener listener) {
        List<File> list = this.mFileList;
        if (list == null) {
            throw new NullPointerException("the image file list cannot be null, please call .load() before this method!");
        }
        if (listener == null) {
            throw new NullPointerException("the listener must be attached!");
        }
        this.count = 0;
        final int size = list.size();
        final HandlerThread handlerThread = new HandlerThread("asyncMulti");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper()) { // from class: com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils.1
            @Override // android.os.Handler
            public void handleMessage(@NonNull Message msg) {
                File file;
                super.handleMessage(msg);
                ImageCompressUtils.this.count++;
                File file2 = (File) msg.obj;
                try {
                    file = ImageCompressUtils.this.gear == 1 ? ImageCompressUtils.this.firstCompress(file2) : ImageCompressUtils.this.thirdCompress(file2.getAbsolutePath());
                } catch (Exception e) {
                    e.printStackTrace();
                    file = null;
                }
                ImageCompressUtils.this.files.add(file);
                if (size == ImageCompressUtils.this.count) {
                    listener.onSuccess(ImageCompressUtils.this.files);
                    handlerThread.quit();
                }
            }
        };
        for (int i = 0; i < size; i++) {
            Message obtain = Message.obtain();
            obtain.obj = this.mFileList.get(i);
            handler.sendMessage(obtain);
        }
    }

    public void cancel() {
        if (this.executor != null) {
            AsyncExecutor.shutdownNow();
        }
    }

    public synchronized File compressWithPixelLimit(final File file) {
        String absolutePath;
        String str;
        int imageSpinAngle;
        int[] calculateTargetSize;
        absolutePath = file.getAbsolutePath();
        str = this.mCacheDir.getAbsolutePath() + "/" + System.currentTimeMillis() + ".jpg";
        imageSpinAngle = getImageSpinAngle(absolutePath);
        boolean isJpegFormat = isJpegFormat(getImageMimeType(absolutePath));
        int[] imageSize = getImageSize(absolutePath);
        calculateTargetSize = calculateTargetSize(imageSize[0], imageSize[1], isJpegFormat);
        return compress(absolutePath, str, calculateTargetSize[0], calculateTargetSize[1], imageSpinAngle, 3840L);
    }

    public void execute(final OnCompressListener listener) {
        File file = this.mFile;
        if (file == null) {
            throw new NullPointerException("the image file cannot be null, please call .load() before this method!");
        }
        if (listener == null) {
            throw new NullPointerException("the listener must be attached!");
        }
        this.executor.execute(new CompressWorker(file, this.gear, listener));
    }

    public void executeMulti(final OnCompressMultiListener listener) {
        List<File> list = this.mFileList;
        if (list == null) {
            throw new NullPointerException("the image file cannot be null, please call .load() before this method!");
        }
        if (listener == null) {
            throw new NullPointerException("the listener must be attached!");
        }
        this.executor.execute(new CompressWorkerMulti(list, this.gear, listener));
    }

    public int[] getImageSize(String imagePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeFile(imagePath, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    public ImageCompressUtils load(File file) {
        this.mFile = file;
        return this;
    }

    public ImageCompressUtils putGear(int gear) {
        this.gear = gear;
        return this;
    }

    public static File getPhotoCacheDir(Context context, String cacheName) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            String str = TAG;
            if (Log.isLoggable(str, 6)) {
                Log.e(str, "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, cacheName);
        if (file.mkdirs() || (file.exists() && file.isDirectory())) {
            return file;
        }
        return null;
    }

    public ImageCompressUtils load(String path) {
        this.mFile = new File(path);
        return this;
    }

    public ImageCompressUtils load(List<String> filePaths) {
        File file;
        if (this.mFileList == null) {
            this.mFileList = new ArrayList();
        }
        this.mFileList.clear();
        for (String str : filePaths) {
            Uri parse = Uri.parse(str);
            if (SdkVersionUtil.greaterOrEqualQ() && "content".equalsIgnoreCase(parse.getScheme())) {
                file = new File(PictureUtils.parseImagePathToAndroidQ(MyApplication.getMInstance(), str, System.currentTimeMillis() + ".jpg"));
            } else {
                file = new File(str);
            }
            this.mFileList.add(file);
        }
        return this;
    }

    private File compress(String largeImagePath, String thumbFilePath, int width, int height, int angle, long size) {
        Bitmap decodeFile;
        if (width > 0 && height > 0) {
            decodeFile = compress(largeImagePath, width, height);
        } else {
            decodeFile = BitmapFactory.decodeFile(largeImagePath);
        }
        return saveImage(thumbFilePath, rotatingImage(angle, decodeFile), size);
    }
}
