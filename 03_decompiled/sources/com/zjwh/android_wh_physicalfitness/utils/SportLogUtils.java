package com.zjwh.android_wh_physicalfitness.utils;

import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SportLogUtils {
    private static final int WRITER_BUFFER_SIZE = 1024;
    private static SportLogUtils mInstance;
    private static SimpleDateFormat LOG_TEXT_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.ENGLISH);
    private static FileWriter mFileWriter = null;
    private static BufferedWriter mBufferedWriter = null;
    private static ExecutorService mSingleThreadExecutor = null;

    public static SportLogUtils getInstanceLog() {
        if (mInstance == null) {
            synchronized (SportLogUtils.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new SportLogUtils();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    private String getLogDirectoryPath() {
        File file = new File(CacheFileUtils.getSportLogPath() + File.separator + "log");
        if (!file.mkdirs()) {
            Log.i("sport", "sport 文件夹 已创建");
        }
        return file.getAbsolutePath();
    }

    public void flushAndCloseWriterBuffers() {
        try {
            BufferedWriter bufferedWriter = mBufferedWriter;
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                mBufferedWriter.close();
            }
            FileWriter fileWriter = mFileWriter;
            if (fileWriter != null) {
                fileWriter.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void init() {
        try {
            String logDirectoryPath = getLogDirectoryPath();
            mSingleThreadExecutor = Executors.newSingleThreadExecutor();
            mFileWriter = new FileWriter(new File(logDirectoryPath + File.separator + new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(new Date()) + "-Sport.txt"), true);
            mBufferedWriter = new BufferedWriter(mFileWriter, 1024);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void writeLogToSDCard(String msg) {
        final String str = LOG_TEXT_FORMAT.format(new Date()) + PPSLabelView.Code + msg + "\n";
        ExecutorService executorService = mSingleThreadExecutor;
        if (executorService == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.utils.SportLogUtils.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (SportLogUtils.mBufferedWriter != null) {
                        SportLogUtils.mBufferedWriter.write(str);
                        SportLogUtils.mBufferedWriter.flush();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
