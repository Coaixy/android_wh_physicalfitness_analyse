package com.yfanads.android.adx.thirdpart.filedownload.message;

import com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshotFlow;
import com.yfanads.android.adx.thirdpart.filedownload.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class MessageSnapshotThreadPool {
    private final List<FlowSingleExecutor> executorList = new ArrayList();
    private final MessageSnapshotFlow.MessageReceiver receiver;

    public class FlowSingleExecutor {
        private final List<Integer> enQueueTaskIdList = new ArrayList();
        private final Executor mExecutor;

        public FlowSingleExecutor(int i) {
            this.mExecutor = FileDownloadExecutors.newDefaultThreadPool(1, "Flow-" + i);
        }

        public void enqueue(int i) {
            this.enQueueTaskIdList.add(Integer.valueOf(i));
        }

        public void execute(final MessageSnapshot messageSnapshot) {
            this.mExecutor.execute(new Runnable() { // from class: com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshotThreadPool.FlowSingleExecutor.1
                @Override // java.lang.Runnable
                public void run() {
                    MessageSnapshotThreadPool.this.receiver.receive(messageSnapshot);
                    FlowSingleExecutor.this.enQueueTaskIdList.remove(Integer.valueOf(messageSnapshot.getId()));
                }
            });
        }
    }

    public MessageSnapshotThreadPool(int i, MessageSnapshotFlow.MessageReceiver messageReceiver) {
        this.receiver = messageReceiver;
        for (int i2 = 0; i2 < i; i2++) {
            this.executorList.add(new FlowSingleExecutor(i2));
        }
    }

    public void execute(MessageSnapshot messageSnapshot) {
        FlowSingleExecutor flowSingleExecutor = null;
        try {
            synchronized (this.executorList) {
                try {
                    int id = messageSnapshot.getId();
                    Iterator<FlowSingleExecutor> it = this.executorList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        FlowSingleExecutor next = it.next();
                        if (next.enQueueTaskIdList.contains(Integer.valueOf(id))) {
                            flowSingleExecutor = next;
                            break;
                        }
                    }
                    if (flowSingleExecutor == null) {
                        Iterator<FlowSingleExecutor> it2 = this.executorList.iterator();
                        int i = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            FlowSingleExecutor next2 = it2.next();
                            if (next2.enQueueTaskIdList.size() <= 0) {
                                flowSingleExecutor = next2;
                                break;
                            } else if (i == 0 || next2.enQueueTaskIdList.size() < i) {
                                i = next2.enQueueTaskIdList.size();
                                flowSingleExecutor = next2;
                            }
                        }
                    }
                    flowSingleExecutor.enqueue(id);
                } finally {
                }
            }
        } finally {
            flowSingleExecutor.execute(messageSnapshot);
        }
    }
}
