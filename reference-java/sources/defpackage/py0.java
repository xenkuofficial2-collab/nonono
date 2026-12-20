package defpackage;

import android.net.NetworkCapabilities;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class py0 extends sy0 {
    public final Map HFMOOd6dn;
    public final /* synthetic */ int UgSSdblux;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public py0(p3 p3Var, dy0 dy0Var, Map map, f11 f11Var, int i) {
        super("GURqWW4QG4REAys/dgFhV2rABuJukglkUpCWgGo2gA8o+tUa4gm5w5mbLTr1WVBG", "PM6sqImGl2uv8ekyTTAKbgbICIvsUCCuiaNt0GnSUZg=", p3Var, dy0Var, f11Var.f6rOkeW(Token.CONTINUE));
        this.UgSSdblux = i;
        switch (i) {
            case 1:
                super("JHPgrF/GJ+xfdFc5M0Va3VgcDOPprwjcv3t5xEePlXbcDZRjC1x7kZViVabklJhB", "PXMSyPL2PaN0Txfytv/w/tYKy/8JjWBBsH5AksHt7WE=", p3Var, dy0Var, f11Var.f6rOkeW(Token.SWITCH));
                this.HFMOOd6dn = map;
                break;
            default:
                this.HFMOOd6dn = map;
                break;
        }
    }

    @Override // defpackage.sy0
    public final void f6rOkeW(Method method, p3 p3Var) {
        Object obj;
        switch (this.UgSSdblux) {
            case 0:
                List list = (List) this.HFMOOd6dn.get("vst");
                if (list == null) {
                    return;
                }
                Object invoke = method.invoke("", list);
                invoke.getClass();
                Long l = (Long) invoke;
                synchronized (p3Var) {
                    try {
                        int ezDzCv6 = cJndfciT.ezDzCv6(l.intValue());
                        if (ezDzCv6 == 0) {
                            throw null;
                        }
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).fOimT(ezDzCv6);
                    } finally {
                    }
                }
                return;
            default:
                Map map = this.HFMOOd6dn;
                Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) map.get("ntc"), (Long) map.get("UI_vs"), (Long) map.get("vf"));
                objArr.getClass();
                synchronized (p3Var) {
                    try {
                        long longValue = ((Long) objArr[0]).longValue();
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).Iae6nVod2(longValue);
                        long longValue2 = ((Long) objArr[1]).longValue();
                        if (longValue2 >= 0) {
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).IlzY9q(longValue2);
                        }
                        long longValue3 = ((Long) objArr[2]).longValue();
                        if (longValue3 >= 0) {
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).bZnQgG(longValue3);
                        }
                        if (objArr.length > 3 && (obj = objArr[3]) != null) {
                            int ul9uLJUM = cJndfciT.ul9uLJUM(((Long) obj).intValue());
                            if (ul9uLJUM == 0) {
                                throw null;
                            }
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).JYycKj(ul9uLJUM);
                        }
                    } finally {
                    }
                }
                return;
        }
    }
}
