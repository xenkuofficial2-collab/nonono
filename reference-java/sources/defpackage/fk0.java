package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class fk0 implements qk0 {
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final String ul9uLJUM;
    public final Integer whjgU;

    public fk0(String str, Integer num, String str2, String str3, String str4, String str5) {
        this.f6rOkeW = str;
        this.whjgU = num;
        this.ezDzCv6 = str2;
        this.ul9uLJUM = str3;
        this.l844Z = str4;
        this.UgSSdblux = str5;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        Graphics_lc1.Nz1TwXGk("pn", bundle, this.f6rOkeW);
        Integer num = this.whjgU;
        if (num != null) {
            bundle.putInt("vc", num.intValue());
        }
        Graphics_lc1.Nz1TwXGk("vnm", bundle, this.ezDzCv6);
        Graphics_lc1.Nz1TwXGk("dl", bundle, this.ul9uLJUM);
        Graphics_lc1.Nz1TwXGk("ins_pn", bundle, this.l844Z);
        Graphics_lc1.Nz1TwXGk("ini_pn", bundle, this.UgSSdblux);
    }
}
