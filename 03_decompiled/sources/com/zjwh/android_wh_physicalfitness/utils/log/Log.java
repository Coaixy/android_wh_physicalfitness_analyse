package com.zjwh.android_wh_physicalfitness.utils.log;

import android.os.Environment;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Log implements Constant {
    private static boolean IS_LOG = false;
    private static boolean IS_LOG_TO_SDCARD = false;
    private static final String TAG = "Log";
    private static final int WRITER_BUFFER_SIZE = 1024;
    private static Log mInstance;
    private static SimpleDateFormat LOG_TEXT_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.ENGLISH);
    private static FileWriter mFileWriter = null;
    private static BufferedWriter mBufferedWriter = null;
    private static ExecutorService mSingleThreadExecutor = null;

    public static void d(String tag, String msg) {
        printLog(2, tag, msg);
        if (IS_LOG_TO_SDCARD) {
            writeLogToSDCard(tag, msg, 'd');
        }
    }

    public static void e(String tag, String msg) {
        printLog(5, tag, msg);
        if (IS_LOG_TO_SDCARD) {
            writeLogToSDCard(tag, msg, 'e');
        }
    }

    public static File getDiskCacheDir(String uniqueName) {
        boolean equals = "mounted".equals(Environment.getExternalStorageState());
        File externalCacheDir = MyApplication.getMInstance().getExternalCacheDir();
        File file = new File(((!equals || externalCacheDir == null) ? MyApplication.getMInstance().getCacheDir().getPath() : externalCacheDir.getAbsolutePath()) + File.separator + uniqueName);
        if (!file.mkdirs()) {
            i(TAG, uniqueName + "文件夹 已创建");
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }

    public static Log getInstanceLog() {
        if (mInstance == null) {
            synchronized (Log.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new Log();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static void i(String tag, String msg) {
        printLog(3, tag, msg);
        if (IS_LOG_TO_SDCARD) {
            writeLogToSDCard(tag, msg, 'i');
        }
    }

    public static void json(String tag, String jsonFormat) {
        printLog(7, tag, jsonFormat);
        if (IS_LOG_TO_SDCARD) {
            writeLogToSDCard(tag, jsonFormat, 'e');
        }
    }

    private static void printLog(int type, String tagStr, String objectMsg) {
        if (IS_LOG) {
            String[] wrapperContent = wrapperContent(tagStr, objectMsg);
            String str = wrapperContent[0];
            String str2 = wrapperContent[1];
            String str3 = wrapperContent[2];
            switch (type) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    BaseLog.printDefault(type, str, str3 + str2);
                    break;
                case 7:
                    JsonLog.printJson(str, str2, str3);
                    break;
            }
        }
    }

    public static void v(String tag, String msg) {
        printLog(1, tag, msg);
        if (IS_LOG_TO_SDCARD) {
            writeLogToSDCard(tag, msg, 'v');
        }
    }

    public static void w(String tag, String msg) {
        printLog(4, tag, msg);
        if (IS_LOG_TO_SDCARD) {
            writeLogToSDCard(tag, msg, 'w');
        }
    }

    private static String[] wrapperContent(String tagStr, String objectMsg) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String fileName = stackTrace[5].getFileName();
        String methodName = stackTrace[5].getMethodName();
        int lineNumber = stackTrace[5].getLineNumber();
        String str = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
        if (tagStr == null) {
            tagStr = fileName;
        }
        if (objectMsg == null) {
            objectMsg = Constant.NULL_TIPS;
        }
        return new String[]{tagStr, objectMsg, "[ (" + fileName + ":" + lineNumber + ")#" + str + " ] "};
    }

    private static void writeLogToSDCard(String tag, String msg, char level) {
        final String str = LOG_TEXT_FORMAT.format(new Date()) + "  " + level + "  " + tag + "  " + msg + "\n";
        ExecutorService executorService = mSingleThreadExecutor;
        if (executorService == null) {
            return;
        }
        executorService.execute(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.utils.log.Log.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Log.mBufferedWriter.write(str);
                    Log.mBufferedWriter.flush();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void flushAndCloseWriterBuffers() {
        try {
            mBufferedWriter.flush();
            mBufferedWriter.close();
            mFileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void flushWriterBuffers() {
        try {
            mBufferedWriter.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getLatestLogFilePath() {
        Date date;
        String[] list = new File(getLogDirectoryPath()).list();
        Date date2 = new Date();
        String str = "";
        long j = -1;
        for (String str2 : list) {
            d("LogFile", str2);
            try {
                date = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).parse(str2.substring(0, 10));
            } catch (Exception unused) {
                date = null;
            }
            if (date != null) {
                long time = date2.getTime() - date.getTime();
                if (j == -1 || time <= j) {
                    str = str2;
                    j = time;
                }
            }
        }
        return str;
    }

    public String getLogDirectoryPath() {
        return getDiskCacheDir(TAG).getAbsolutePath();
    }

    public void init() {
        String logDirectoryPath = getLogDirectoryPath();
        mSingleThreadExecutor = Executors.newSingleThreadExecutor();
        try {
            mFileWriter = new FileWriter(new File(logDirectoryPath + File.separator + new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(new Date()) + "Log.txt"), true);
            mBufferedWriter = new BufferedWriter(mFileWriter, 1024);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setIsLog(boolean isLog) {
        IS_LOG = isLog;
    }

    public void setIsLogToSdcard(boolean isLogToSdcard) {
        IS_LOG_TO_SDCARD = isLogToSdcard;
    }
}
