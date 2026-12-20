package defpackage;

import android.os.LocaleList;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class UI_JLOwBldxe {
    public static LocaleList f6rOkeW(String str) {
        return LocaleList.forLanguageTags(str);
    }

    public static void whjgU(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
