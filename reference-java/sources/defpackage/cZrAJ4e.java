package defpackage;

import org.mozilla.javascript.Context;

/* loaded from: classes.dex */
public final class cZrAJ4e {
    public final MML1nYge6 UgSSdblux;
    public final DataModel_rDGEZzxE ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public Object l844Z;
    public boolean ul9uLJUM;
    public final DataModel_rDGEZzxE whjgU;

    public cZrAJ4e(int i, int i2, int i3) {
        this.f6rOkeW = i3;
        switch (i3) {
            case 1:
                this.whjgU = new DataModel_rDGEZzxE(i);
                this.ezDzCv6 = new DataModel_rDGEZzxE(i2);
                this.UgSSdblux = new MML1nYge6(i, 30, 100);
                break;
            default:
                this.whjgU = new DataModel_rDGEZzxE(i);
                this.ezDzCv6 = new DataModel_rDGEZzxE(i2);
                this.UgSSdblux = new MML1nYge6(i, 90, Context.VERSION_ES6);
                break;
        }
    }

    public final void f6rOkeW(int i, int i2) {
        int i3 = this.f6rOkeW;
        DataModel_rDGEZzxE rdgezzxe = this.ezDzCv6;
        MML1nYge6 mML1nYge6 = this.UgSSdblux;
        DataModel_rDGEZzxE rdgezzxe2 = this.whjgU;
        switch (i3) {
            case 0:
                if (i < TimelineKeyframeEngine.ezDzCv6) {
                    DpV6Uo.f6rOkeW("Index should be non-negative");
                }
                rdgezzxe2.ADIKda(i);
                mML1nYge6.ezDzCv6(i);
                rdgezzxe.ADIKda(i2);
                break;
            default:
                if (i < TimelineKeyframeEngine.ezDzCv6) {
                    DpV6Uo.f6rOkeW("Index should be non-negative (" + i + ')');
                }
                rdgezzxe2.ADIKda(i);
                mML1nYge6.ezDzCv6(i);
                rdgezzxe.ADIKda(i2);
                break;
        }
    }
}
