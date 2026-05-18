package com.zjwh.android_wh_physicalfitness.view.nifty;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Manager extends Handler {
    private static Manager INSTANCE;
    private boolean isSticky = false;
    private final Queue<NiftyNotificationView> notifyQueue = new LinkedBlockingQueue();

    public static final class Messages {
        public static final int ADD_TO_VIEW = 538183700;
        public static final int DISPLAY_NOTIFICATION = 538183699;
        public static final int REMOVE_NOTIFICATION = 538183701;
        public static final int REMOVE_NOTIFICATION_VIEW = 538183702;

        private Messages() {
        }
    }

    private Manager() {
    }

    private void addNotifyToView(final NiftyNotificationView notify) {
        if (notify.isShowing()) {
            return;
        }
        final View view = notify.getView();
        if (view.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            }
            if (notify.getViewGroup() == null) {
                Activity activity = notify.getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                } else {
                    activity.addContentView(view, layoutParams);
                }
            } else if (notify.getViewGroup() instanceof FrameLayout) {
                notify.getViewGroup().addView(view, layoutParams);
            } else {
                notify.getViewGroup().addView(view, 0, layoutParams);
            }
        }
        view.requestLayout();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zjwh.android_wh_physicalfitness.view.nifty.Manager.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                @TargetApi(16)
                public void onGlobalLayout() {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    notify.getEffects().getAnimator().setDuration(notify.getConfiguration().animDuration).in(notify.getView());
                    if (Manager.this.isSticky) {
                        return;
                    }
                    Manager manager = Manager.this;
                    NiftyNotificationView niftyNotificationView = notify;
                    manager.sendMessageDelayed(niftyNotificationView, Messages.REMOVE_NOTIFICATION, niftyNotificationView.getDispalyDuration() + notify.getInDuration());
                }
            });
        }
    }

    private long calculateCroutonDuration(NiftyNotificationView notify) {
        return notify.getDispalyDuration() + notify.getEffects().getAnimator().getDuration();
    }

    private void displayNotify(boolean sticky) {
        if (this.notifyQueue.isEmpty()) {
            return;
        }
        this.isSticky = sticky;
        NiftyNotificationView peek = this.notifyQueue.peek();
        if (peek.getActivity() == null) {
            this.notifyQueue.poll();
        }
        if (peek.isShowing()) {
            sendMessageDelayed(peek, Messages.DISPLAY_NOTIFICATION, calculateCroutonDuration(peek));
        } else {
            sendMessage(peek, Messages.ADD_TO_VIEW);
        }
    }

    public static synchronized Manager getInstance() {
        Manager manager;
        synchronized (Manager.class) {
            try {
                if (INSTANCE == null) {
                    INSTANCE = new Manager();
                }
                manager = INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return manager;
    }

    private void sendMessage(NiftyNotificationView crouton, final int messageId) {
        Message obtainMessage = obtainMessage(messageId);
        obtainMessage.obj = crouton;
        sendMessage(obtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageDelayed(NiftyNotificationView crouton, final int messageId, final long delay) {
        Message obtainMessage = obtainMessage(messageId);
        obtainMessage.obj = crouton;
        sendMessageDelayed(obtainMessage, delay);
    }

    public void add(NiftyNotificationView crouton, boolean repeat) {
        if (this.notifyQueue.size() < 1 || repeat) {
            this.notifyQueue.add(crouton);
            displayNotify(false);
        }
    }

    public void addSticky(NiftyNotificationView crouton) {
        StringBuilder sb = new StringBuilder();
        sb.append(crouton.getViewGroup().getChildCount());
        sb.append("   ");
        sb.append(this.notifyQueue.size());
        if (crouton.getViewGroup().getChildCount() == 0 && this.notifyQueue.size() == 1) {
            removeSticky();
        }
        if (this.notifyQueue.size() < 1) {
            this.notifyQueue.add(crouton);
            displayNotify(true);
        }
    }

    public void clean() {
        removeMessages(Messages.DISPLAY_NOTIFICATION);
        removeMessages(Messages.ADD_TO_VIEW);
        removeMessages(Messages.REMOVE_NOTIFICATION);
        removeMessages(Messages.REMOVE_NOTIFICATION_VIEW);
        removeCallbacksAndMessages(null);
        int size = this.notifyQueue.size();
        for (int i = 0; i < size; i++) {
            this.notifyQueue.poll();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        NiftyNotificationView niftyNotificationView = (NiftyNotificationView) msg.obj;
        if (niftyNotificationView == null) {
            return;
        }
        switch (msg.what) {
            case Messages.DISPLAY_NOTIFICATION /* 538183699 */:
                displayNotify(false);
                break;
            case Messages.ADD_TO_VIEW /* 538183700 */:
                addNotifyToView(niftyNotificationView);
                break;
            case Messages.REMOVE_NOTIFICATION /* 538183701 */:
                removeNotify(niftyNotificationView);
                break;
            case Messages.REMOVE_NOTIFICATION_VIEW /* 538183702 */:
                removeNotifyView(niftyNotificationView);
                break;
            default:
                super.handleMessage(msg);
                break;
        }
        super.handleMessage(msg);
    }

    public void removeNotify(NiftyNotificationView notify) {
        if (((ViewGroup) notify.getView().getParent()) != null) {
            notify.getEffects().getAnimator().setDuration(notify.getConfiguration().animDuration).out(notify.getView());
            sendMessageDelayed(notify, Messages.REMOVE_NOTIFICATION_VIEW, notify.getOutDuration());
            sendMessageDelayed(notify, Messages.DISPLAY_NOTIFICATION, notify.getOutDuration());
        }
    }

    public void removeNotifyView(NiftyNotificationView notify) {
        View view = notify.getView();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            NiftyNotificationView poll = this.notifyQueue.poll();
            viewGroup.removeView(view);
            if (poll != null) {
                poll.detachActivity();
                poll.detachViewGroup();
            }
        }
    }

    public void removeSticky() {
        NiftyNotificationView peek = this.notifyQueue.peek();
        if (peek != null) {
            sendMessageDelayed(peek, Messages.REMOVE_NOTIFICATION, 0L);
        }
    }
}
