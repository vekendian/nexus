package org.vekendian.nexus.config;

import android.content.DialogInterface;

/** Hook that may rewrite the button/item index of an option dialog click before the option handles it. */
interface ConfigOptionWhichFilter {
    int filterWhich(DialogInterface dialogInterface, int which);
}
