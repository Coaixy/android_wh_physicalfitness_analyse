package com.obs.services.internal.task;

import com.obs.services.AbstractClient;
import com.obs.services.model.PutObjectBasicRequest;
import com.obs.services.model.PutObjectRequest;
import com.obs.services.model.PutObjectResult;
import com.obs.services.model.TaskCallback;
import com.obs.services.model.UploadObjectsProgressListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class PutObjectTask extends AbstractPutTask {
    private PutObjectRequest taskRequest;

    public PutObjectTask(AbstractClient abstractClient, String str, PutObjectRequest putObjectRequest, TaskCallback<PutObjectResult, PutObjectBasicRequest> taskCallback, UploadObjectsProgressListener uploadObjectsProgressListener, UploadTaskProgressStatus uploadTaskProgressStatus, int i) {
        super(abstractClient, str, taskCallback, uploadObjectsProgressListener, uploadTaskProgressStatus, i);
        this.taskRequest = putObjectRequest;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x008c, code lost:
    
        if (r1 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x008e, code lost:
    
        getTaskStatus().addEndingTaskSize(r1.getTransferredBytes());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0099, code lost:
    
        getTaskStatus().removeTaskTable(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0109, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0106, code lost:
    
        if (r1 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void putObjects() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.obs.services.internal.task.PutObjectTask.putObjects():void");
    }

    public PutObjectRequest getTaskRequest() {
        return this.taskRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        putObjects();
    }

    public void setTaskRequest(PutObjectRequest putObjectRequest) {
        this.taskRequest = putObjectRequest;
    }
}
