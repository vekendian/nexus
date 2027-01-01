package org.vekendian.nexus.config;

import org.vekendian.nexus.service.MainService;



class ConfigTimeMainServiceTask implements Runnable {

    final long longValue;

    ConfigTimeMainServiceTask(long j) {
        this.longValue = j;
    }

    @Override
    public void run() {
        MainService.instance.exitHelper.handleE2(this.longValue);
    }
}
