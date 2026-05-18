package com.yfanads.android.utils.log.writer;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SimpleWriter extends Writer {
    private BufferedWriter bufferedWriter;
    private File logFile;
    private String logFileName;

    @Override // com.yfanads.android.utils.log.writer.Writer
    public void appendLog(String str) {
        try {
            this.bufferedWriter.write(str);
            this.bufferedWriter.newLine();
            this.bufferedWriter.flush();
        } catch (Exception e) {
            System.out.println("append log failed: " + e.getMessage());
        }
    }

    @Override // com.yfanads.android.utils.log.writer.Writer
    public boolean close() {
        BufferedWriter bufferedWriter = this.bufferedWriter;
        if (bufferedWriter != null) {
            try {
                bufferedWriter.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.bufferedWriter = null;
        this.logFileName = null;
        this.logFile = null;
        return true;
    }

    @Override // com.yfanads.android.utils.log.writer.Writer
    public File getOpenedFile() {
        return this.logFile;
    }

    @Override // com.yfanads.android.utils.log.writer.Writer
    public String getOpenedFileName() {
        return this.logFileName;
    }

    @Override // com.yfanads.android.utils.log.writer.Writer
    public boolean isOpened() {
        return this.bufferedWriter != null && this.logFile.exists();
    }

    public void onNewFileCreated(File file) {
    }

    @Override // com.yfanads.android.utils.log.writer.Writer
    public boolean open(File file) {
        boolean z;
        this.logFileName = file.getName();
        this.logFile = file;
        if (file.exists()) {
            z = false;
        } else {
            try {
                File parentFile = this.logFile.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                this.logFile.createNewFile();
                z = true;
            } catch (Exception e) {
                e.printStackTrace();
                close();
                return false;
            }
        }
        try {
            this.bufferedWriter = new BufferedWriter(new FileWriter(this.logFile, true));
            if (z) {
                onNewFileCreated(this.logFile);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            close();
            return false;
        }
    }
}
