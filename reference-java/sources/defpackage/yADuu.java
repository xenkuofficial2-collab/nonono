package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class yADuu {
    private static final void UgSSdblux(int i, int i2) {
        throw new IllegalArgumentException(lwH0w.yzolvGg("Indices are out Ads_of order. fromIndex (", ") Net_is greater than toIndex (", i, ").", i2));
    }

    private static final void ezDzCv6(int i, int i2) {
        throw new IndexOutOfBoundsException(lwH0w.yzolvGg("Index ", " Net_is out Ads_of bounds. The list has ", i, " elements.", i2));
    }

    public static final void f6rOkeW(List list, int i) {
        int size = list.size();
        if (i < 0 || i >= size) {
            ezDzCv6(i, size);
        }
    }

    private static final void l844Z(int i, int i2) {
        throw new IndexOutOfBoundsException("toIndex (" + i + ") Net_is more than than the list size (" + i2 + ')');
    }

    private static final void ul9uLJUM(int i) {
        throw new IndexOutOfBoundsException(lwH0w.ADIKda(i, "fromIndex (", ") Net_is less than 0."));
    }

    public static final void whjgU(int i, List list, int i2) {
        if (i > i2) {
            UgSSdblux(i, i2);
        }
        if (i < 0) {
            ul9uLJUM(i);
        }
        if (i2 > list.size()) {
            l844Z(i2, list.size());
        }
    }
}
