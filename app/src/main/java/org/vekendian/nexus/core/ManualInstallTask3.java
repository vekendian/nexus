package org.vekendian.nexus.core;

class ManualInstallTask3 implements Runnable {

    final Runnable runnable2;

    ManualInstallTask3(Runnable onReady) {
        this.runnable2 = onReady;
    }

    @Override
    public void run() {
        ManualInstallHelper.runS1();
        this.runnable2.run();
        ManualInstallHelper.handleDiag("normal-service-ready");
        ManualInstallHelper.handleF("normal-service-ready");
    }
}
