package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class DDnoX extends N1Z5V {
    public final /* synthetic */ int l844Z;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ DDnoX(String str, Class cls, boolean Ads_z, int i) {
        super(str, cls, Ads_z);
        this.l844Z = i;
    }

    @Override // defpackage.N1Z5V
    public void f6rOkeW(Object obj, pEvXpIS1 pevxpis1) {
        switch (this.l844Z) {
            case 1:
                aG0YXospu ag0yxospu = ((iwwRHjW) obj).f6rOkeW.QVd7WzeM;
                ag0yxospu.getClass();
                USniSftpO uSniSftpO = new USniSftpO(ag0yxospu, 1);
                while (uSniSftpO.hasNext()) {
                    Map.Entry entry = (Map.Entry) uSniSftpO.next();
                    if (((Set) entry.getValue()).isEmpty()) {
                        pevxpis1.f6rOkeW(null, (String) entry.getKey());
                    } else {
                        Iterator it = ((Set) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            pevxpis1.f6rOkeW(it.next(), (String) entry.getKey());
                        }
                    }
                }
                break;
            default:
                super.f6rOkeW(obj, pevxpis1);
                break;
        }
    }

    @Override // defpackage.N1Z5V
    public void whjgU(Iterator it, pEvXpIS1 pevxpis1) {
        switch (this.l844Z) {
            case 0:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean hasNext = it.hasNext();
                    String str = this.f6rOkeW;
                    if (!hasNext) {
                        pevxpis1.f6rOkeW(next, str);
                        break;
                    } else {
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(next);
                        do {
                            sb.append(',');
                            sb.append(it.next());
                        } while (it.hasNext());
                        sb.append(']');
                        pevxpis1.f6rOkeW(sb.toString(), str);
                        break;
                    }
                }
                break;
            default:
                super.whjgU(it, pevxpis1);
                break;
        }
    }
}
