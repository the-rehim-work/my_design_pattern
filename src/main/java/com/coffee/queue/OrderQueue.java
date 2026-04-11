package com.coffee.queue;

import com.coffee.model.Order;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class OrderQueue {
    private final Queue<Order> queue = new LinkedList<>();
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();
    private volatile boolean shutdown = false;

    public void addOrder(Order order) {
        lock.lock();
        try {
            queue.add(order);
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public Order takeOrder() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty() && !shutdown) {
                notEmpty.await();
            }
            if (shutdown && queue.isEmpty()) return null;
            return queue.poll();
        } finally {
            lock.unlock();
        }
    }

    public void shutdown() {
        lock.lock();
        try {
            shutdown = true;
            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public boolean isShutdown() { return shutdown; }

    public int size() {
        lock.lock();
        try {
            return queue.size();
        } finally {
            lock.unlock();
        }
    }
}