package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class MpbwWVK implements mcuUQ {
    public final mcuUQ f6rOkeW;
    public final ggHyE4Yk whjgU;

    public MpbwWVK(mcuUQ mcuuq) {
        oAYBzcx oaybzcx = oAYBzcx.f6rOkeW;
        this.f6rOkeW = mcuuq;
        this.whjgU = new ggHyE4Yk(oAYBzcx.whjgU, mcuuq.ul9uLJUM());
    }

    @Override // defpackage.mcuUQ
    public Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        yAHK1u.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() * 2;
        Graphics_YAHK1u ul9uLJUM = yAHK1u.ul9uLJUM(ul9uLJUM());
        while (true) {
            int UgSSdblux = ul9uLJUM.UgSSdblux(ul9uLJUM());
            if (UgSSdblux == -1) {
                ul9uLJUM.qLct9R1Ik(ul9uLJUM());
                return linkedHashMap;
            }
            int i = UgSSdblux + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            oAYBzcx oaybzcx = oAYBzcx.f6rOkeW;
            ggHyE4Yk gghye4yk = this.whjgU;
            Object yzolvGg = ul9uLJUM.yzolvGg(gghye4yk, i, oaybzcx, null);
            int UgSSdblux2 = ul9uLJUM.UgSSdblux(gghye4yk);
            if (UgSSdblux2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(yzolvGg);
                mcuUQ mcuuq = this.f6rOkeW;
                linkedHashMap2.put(yzolvGg, (!containsKey || (mcuuq.ul9uLJUM().l844Z() instanceof jF3Dn)) ? ul9uLJUM.yzolvGg(gghye4yk, UgSSdblux2, mcuuq, null) : ul9uLJUM.yzolvGg(gghye4yk, UgSSdblux2, mcuuq, P70L5.EdgpIq(yzolvGg, linkedHashMap2)));
            } else {
                MLInfer_w0AmcI.K9OlLG(lwH0w.AAWjF6fH("Value must follow key in a map, index for key: ", i, ", returned index for value: ", UgSSdblux2));
            }
        }
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return this.whjgU;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        ggHyE4Yk gghye4yk = this.whjgU;
        gghye4yk.getClass();
        BpNwn ezDzCv6 = bpNwn.ezDzCv6(gghye4yk);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            ezDzCv6.QVd7WzeM(gghye4yk, i, oAYBzcx.f6rOkeW, key);
            i += 2;
            ezDzCv6.QVd7WzeM(gghye4yk, i2, this.f6rOkeW, value);
        }
        ezDzCv6.LyrUgTu(gghye4yk);
    }
}
