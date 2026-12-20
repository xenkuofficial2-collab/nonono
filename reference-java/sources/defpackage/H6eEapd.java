package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class H6eEapd implements Comparator {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ H6eEapd(int i) {
        this.ADIKda = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        switch (this.ADIKda) {
            case 25:
                EWq0W eWq0W = (EWq0W) obj;
                j7r8eGMa2 j7r8egma2 = eWq0W.f6rOkeW;
                if (j7r8egma2 != null) {
                    i = j7r8egma2.f6rOkeW.whjgU;
                } else {
                    k2fALI6 k2fali6 = eWq0W.whjgU;
                    k2fali6.getClass();
                    i = k2fali6.whjgU;
                }
                Integer valueOf = Integer.valueOf(i);
                EWq0W eWq0W2 = (EWq0W) obj2;
                j7r8eGMa2 j7r8egma22 = eWq0W2.f6rOkeW;
                if (j7r8egma22 != null) {
                    i2 = j7r8egma22.f6rOkeW.whjgU;
                } else {
                    k2fALI6 k2fali62 = eWq0W2.whjgU;
                    k2fali62.getClass();
                    i2 = k2fali62.whjgU;
                }
                break;
            case 27:
                DataModel_eQlr9C eqlr9c = MZ0JgHC.f6rOkeW;
                int ordinal = ((Zz9gPye) obj).whjgU.ordinal();
                int i4 = 0;
                if (ordinal == 0) {
                    i3 = 2;
                } else if (ordinal == 1) {
                    i3 = 1;
                } else if (ordinal != 2) {
                    if (ordinal == 3) {
                        i3 = 3;
                    }
                    Analytics_hLre3N.ADIKda();
                    break;
                } else {
                    i3 = 0;
                }
                Integer valueOf2 = Integer.valueOf(i3);
                int ordinal2 = ((Zz9gPye) obj2).whjgU.ordinal();
                if (ordinal2 == 0) {
                    i4 = 2;
                } else if (ordinal2 == 1) {
                    i4 = 1;
                } else if (ordinal2 != 2) {
                    if (ordinal2 == 3) {
                        i4 = 3;
                    }
                    Analytics_hLre3N.ADIKda();
                }
                break;
        }
        return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
    }
}
