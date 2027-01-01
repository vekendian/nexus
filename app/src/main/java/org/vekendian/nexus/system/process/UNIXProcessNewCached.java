package org.vekendian.nexus.system.process;

import java.security.PrivilegedAction;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

class UNIXProcessNewCached implements PrivilegedAction {
    UNIXProcessNewCached() {
    }

    @Override
    public Executor run() {
        return Executors.newCachedThreadPool(new UNIXProcess3_2(null));
    }

    static class UNIXProcess3_2 implements ThreadFactory {

        private static final ThreadGroup THREAD_GROUP = getThreadGroup2();

        private UNIXProcess3_2() {
        }

        UNIXProcess3_2(UNIXProcessNewCached uNIXProcess$a) {
            this();
        }

        private static ThreadGroup getThreadGroup2() {
            return (ThreadGroup) UNIXProcess.getDoPrivileged(new UNIXProcessCurrentThread_2());
        }

        @Override
        public Thread newThread(Runnable r) {
            Thread thread = new Thread(THREAD_GROUP, r, "process reaper", 32768L);
            thread.setDaemon(true);
            thread.setPriority(10);
            return thread;
        }
    }

    static class UNIXProcessCurrentThread_2 implements PrivilegedAction {
        UNIXProcessCurrentThread_2() {
        }

        @Override
        public ThreadGroup run() {
            ThreadGroup root = Thread.currentThread().getThreadGroup();
            while (true) {
                ThreadGroup parent = root.getParent();
                if (parent == null || root == parent) {
                    break;
                }
                root = parent;
            }
            return root;
        }
    }

}
