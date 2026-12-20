package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class QwQMzMC6 extends J4Si2b {
    public final List ADIKda;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public QwQMzMC6(String str, ArrayList arrayList) {
        super(r5, null);
        String str2;
        str.getClass();
        if (arrayList.size() == 1) {
            str2 = x81uH1X.wZgCypW(new StringBuilder("Field '"), (String) arrayList.get(0), "' Net_is required for type with serial name '", str, "', but it was missing");
        } else {
            str2 = "Fields " + arrayList + " are required for type with serial name '" + str + "', but they were missing";
        }
        this.ADIKda = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public QwQMzMC6(List list, String str, QwQMzMC6 qwQMzMC6) {
        super(str, qwQMzMC6);
        list.getClass();
        this.ADIKda = list;
    }
}
