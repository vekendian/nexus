package org.vekendian.nexus.core;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import org.vekendian.nexus.script.Script;
import org.vekendian.nexus.util.Tools;


/** Number parse error whose message can be re-localized for scripts (English number terms, en_US locale description). */
public class TextHelperLocaleDescException extends NumberFormatException {

    private ArrayList arrayList2;

    private String text;

    public TextHelperLocaleDescException(String message) {
        super(message);
        this.arrayList2 = null;
        this.text = null;
    }

    public void handleA(long value) {
        handleC(Tools.getConfigNumberLocale(DHelper.getG("__d__"), Long.valueOf(value)));
    }

    void handleB(Object value) {
        handleC(Tools.getConfigNumberLocale(DHelper.getG("__d__"), value));
    }

    public void handleC(String term) {
        ArrayList terms = this.arrayList2;
        if (terms == null) {
            terms = new ArrayList();
            this.arrayList2 = terms;
        }
        terms.add(term);
    }

    public void runLocaleDesc() {
        String message;
        boolean changed;
        if (this.text == null && (message = getMessage()) != null) {
            int localeUiIndex = message.indexOf(DHelper.getF(R.string.locale_ui));
            if (localeUiIndex > 0) {
                message = message.substring(0, localeUiIndex);
                changed = true;
            } else {
                changed = false;
            }
            ArrayList<String> terms = this.arrayList2;
            if (terms != null) {
                Collections.sort(terms, new TextHelperComparator_2(this));
                for (String term : terms) {
                    if (term != null) {
                        String localized = Script.getE3(term);
                        if (!term.equals(localized) && message.indexOf(term) >= 0) {
                            message = message.replace(term, localized);
                            changed = true;
                        }
                    }
                }
            }
            if (localeUiIndex > 0) {
                message = message + DHelper.getF(R.string.locale_script) + " (en_US):\n" + Tools.getConfigNumberLocale(TextHelper.getZ2(R.string.locale_desc), '.', ',');
            }
            if (changed) {
                this.text = message;
            }
        }
    }

    @Override
    public String getMessage() {
        String localized = this.text;
        return localized != null ? localized : super.getMessage();
    }

    /** Orders terms longest first so that longer terms are localized before their substrings. */
    static class TextHelperComparator_2 implements Comparator<String> {

        final TextHelperLocaleDescException t1_a2;

        TextHelperComparator_2(TextHelperLocaleDescException parseException) {
            this.t1_a2 = parseException;
        }

        @Override
        public int compare(String o1, String o2) {
            return o2.length() - o1.length();
        }
    }

}
