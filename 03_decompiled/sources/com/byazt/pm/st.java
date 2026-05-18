package com.byazt.pm;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 688, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st<T> implements BlockingQueue<T> {
    public final BlockingQueue<T> st;

    public st(BlockingQueue blockingQueue) {
        if (blockingQueue == null) {
            this.st = new SynchronousQueue();
        } else {
            this.st = blockingQueue;
        }
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue, java.util.Collection
    public boolean add(T t) {
        return this.st.add(t);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        return this.st.addAll(collection);
    }

    @Override // java.util.Collection
    public void clear() {
        this.st.clear();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean contains(Object obj) {
        return this.st.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.st.containsAll(collection);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection collection) {
        return this.st.drainTo(collection);
    }

    @Override // java.util.Queue
    public T element() {
        return this.st.element();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.st.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.st.iterator();
    }

    public final BlockingQueue ix() {
        return this.st;
    }

    public int l() {
        return this.st.size();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean offer(T t) {
        return this.st.offer(t);
    }

    @Override // java.util.Queue
    public T peek() {
        return this.st.peek();
    }

    @Override // java.util.concurrent.BlockingQueue
    public T poll(long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            return this.st.poll(j, timeUnit);
        } catch (IllegalMonitorStateException unused) {
            return null;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(T t) throws InterruptedException {
        this.st.put(t);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return this.st.remainingCapacity();
    }

    @Override // java.util.Queue
    public T remove() {
        return this.st.remove();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        return this.st.removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        return this.st.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return l();
    }

    public final String st() {
        return this.st.getClass().getName();
    }

    @Override // java.util.concurrent.BlockingQueue
    public T take() throws InterruptedException {
        return this.st.take();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return new Object[0];
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection collection, int i) {
        return this.st.drainTo(collection, i);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(T t, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.st.offer(t, j, timeUnit);
    }

    @Override // java.util.Queue
    public T poll() {
        return this.st.poll();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean remove(Object obj) {
        return this.st.remove(obj);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length > 0) {
            tArr[0] = null;
        }
        return tArr;
    }
}
