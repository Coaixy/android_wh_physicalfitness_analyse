package com.mob.tools.gui;

import com.mob.tools.MobLog;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class CachePoolInner<K, V> {
    private int capacity;
    private OnRemoveListener<K, V> listener;
    private LinkedList<CachePoolInner<K, V>.Node<K, V>> pool = new LinkedList<>();
    private int poolSize;

    public class Node<K, V> {
        private long cacheTime;
        public K key;
        private int size;
        public V value;

        private Node() {
        }
    }

    public interface OnRemoveListener<K, V> {
        void onRemove(K k, V v);
    }

    public CachePoolInner(int i) {
        this.capacity = i;
    }

    public synchronized void clear() {
        try {
            LinkedList<CachePoolInner<K, V>.Node<K, V>> linkedList = this.pool;
            if (linkedList != null && this.capacity > 0) {
                if (this.listener == null) {
                    linkedList.clear();
                } else {
                    while (this.pool.size() > 0) {
                        CachePoolInner<K, V>.Node<K, V> removeLast = this.pool.removeLast();
                        if (removeLast != null) {
                            this.poolSize -= ((Node) removeLast).size;
                            OnRemoveListener<K, V> onRemoveListener = this.listener;
                            if (onRemoveListener != null) {
                                onRemoveListener.onRemove(removeLast.key, removeLast.value);
                            }
                        }
                    }
                }
                this.poolSize = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized V get(K k) {
        CachePoolInner<K, V>.Node<K, V> node;
        if (this.pool != null && this.capacity > 0) {
            while (this.poolSize > this.capacity) {
                try {
                    CachePoolInner<K, V>.Node<K, V> removeLast = this.pool.removeLast();
                    if (removeLast != null) {
                        this.poolSize -= ((Node) removeLast).size;
                        OnRemoveListener<K, V> onRemoveListener = this.listener;
                        if (onRemoveListener != null) {
                            onRemoveListener.onRemove(removeLast.key, removeLast.value);
                        }
                    }
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                }
            }
            Iterator<CachePoolInner<K, V>.Node<K, V>> it = this.pool.iterator();
            while (true) {
                if (!it.hasNext()) {
                    node = null;
                    break;
                }
                node = it.next();
                if (node != null && ((k == null && node.key == null) || (k != null && k.equals(node.key)))) {
                    break;
                }
            }
            if (node != null) {
                this.pool.set(0, node);
                ((Node) node).cacheTime = System.currentTimeMillis();
                return node.value;
            }
        }
        return null;
    }

    public synchronized boolean put(K k, V v, int i) {
        if (this.pool != null && this.capacity > 0) {
            try {
                CachePoolInner<K, V>.Node<K, V> node = new Node<>();
                node.key = k;
                node.value = v;
                ((Node) node).cacheTime = System.currentTimeMillis();
                ((Node) node).size = i;
                this.pool.add(0, node);
                this.poolSize += i;
                while (this.poolSize > this.capacity) {
                    CachePoolInner<K, V>.Node<K, V> removeLast = this.pool.removeLast();
                    if (removeLast != null) {
                        this.poolSize -= ((Node) removeLast).size;
                        OnRemoveListener<K, V> onRemoveListener = this.listener;
                        if (onRemoveListener != null) {
                            onRemoveListener.onRemove(removeLast.key, removeLast.value);
                        }
                    }
                }
                return true;
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
            }
        }
        return false;
    }

    public void setOnRemoveListener(OnRemoveListener<K, V> onRemoveListener) {
        this.listener = onRemoveListener;
    }

    public synchronized int size() {
        return this.poolSize;
    }

    public synchronized void trimBeforeTime(long j) {
        try {
            LinkedList<CachePoolInner<K, V>.Node<K, V>> linkedList = this.pool;
            if (linkedList != null && this.capacity > 0) {
                int size = linkedList.size() - 1;
                while (size >= 0) {
                    if (((Node) this.pool.get(size)).cacheTime < j) {
                        CachePoolInner<K, V>.Node<K, V> remove = this.pool.remove(size);
                        if (remove != null) {
                            this.poolSize -= ((Node) remove).size;
                            OnRemoveListener<K, V> onRemoveListener = this.listener;
                            if (onRemoveListener != null) {
                                onRemoveListener.onRemove(remove.key, remove.value);
                            }
                        }
                    } else {
                        size--;
                    }
                }
                while (this.poolSize > this.capacity) {
                    CachePoolInner<K, V>.Node<K, V> removeLast = this.pool.removeLast();
                    if (removeLast != null) {
                        this.poolSize -= ((Node) removeLast).size;
                        OnRemoveListener<K, V> onRemoveListener2 = this.listener;
                        if (onRemoveListener2 != null) {
                            onRemoveListener2.onRemove(removeLast.key, removeLast.value);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean put(K k, V v) {
        return put(k, v, 1);
    }
}
