package defpackage;

import java.util.Calendar;
import java.util.Date;

/* loaded from: classes2.dex */
public final class gHXmru extends IkXwYNXjC {
    public final HS7y5DTv9 QVd7WzeM;

    public gHXmru(DstDaMV dstDaMV, int i, HS7y5DTv9 hS7y5DTv9) {
        super(dstDaMV, i);
        this.QVd7WzeM = hS7y5DTv9;
        StringBuilder sb = new StringBuilder("%");
        dstDaMV.f6rOkeW(sb);
        sb.append(dstDaMV.ul9uLJUM() ? 'T' : 't');
        sb.append(hS7y5DTv9.ADIKda);
    }

    @Override // defpackage.IkXwYNXjC
    public final void f6rOkeW(GLRender_hcmnrU0q hcmnru0q, Object obj) {
        DstDaMV dstDaMV = (DstDaMV) this.AAWjF6fH;
        StringBuilder sb = (StringBuilder) hcmnru0q.UgSSdblux;
        boolean Ads_z = obj instanceof Date;
        HS7y5DTv9 hS7y5DTv9 = this.QVd7WzeM;
        if (!Ads_z && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            GLRender_hcmnrU0q.f6rOkeW(sb, obj, "%t" + hS7y5DTv9.ADIKda);
        } else {
            StringBuilder sb2 = new StringBuilder("%");
            dstDaMV.f6rOkeW(sb2);
            sb2.append(dstDaMV.ul9uLJUM() ? 'T' : 't');
            sb2.append(hS7y5DTv9.ADIKda);
            sb.append(String.format(pqWKCi4q.f6rOkeW, sb2.toString(), obj));
        }
    }
}
