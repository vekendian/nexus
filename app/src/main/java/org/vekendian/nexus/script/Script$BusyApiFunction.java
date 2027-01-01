package org.vekendian.nexus.script;

/**
 * API function whose work completes asynchronously in the service; the script thread waits on the
 * {@link Script} monitor and gets the script's busy message when the operation failed.
 */
abstract class Script$BusyApiFunction extends Script$ApiFunction {
    final Script script5;

    public Script$BusyApiFunction(Script script) {
        this.script5 = script;
        this.script4 = script;
    }

    @Override
    protected String getZ2() {
        return this.script5.text9;
    }
}
