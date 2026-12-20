package defpackage;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* loaded from: classes2.dex */
public class QU1NFV implements fcjID4v, DRvTD, e5Ajv, aeJj2uU, SDn1yRQ, uv2HvE, zMWLs, INDktqpx, j6nyh6tU, n54HmY39p, v1, rq {
    public static QU1NFV AAWjF6fH;
    public static final /* synthetic */ QU1NFV ETXmI = new QU1NFV(21);
    public static QU1NFV QVd7WzeM;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ QU1NFV(boolean Ads_z) {
        this.ADIKda = 23;
    }

    @Override // defpackage.SDn1yRQ
    public otdHhCrB AAWjF6fH(zSwqAfXe zswqafxe, Xvwkk4D xvwkk4D) {
        Class cls = zswqafxe.f6rOkeW;
        cls.getClass();
        return ul9uLJUM(cls, xvwkk4D);
    }

    @Override // defpackage.e5Ajv
    public void ADIKda(int i, Object obj) {
    }

    @Override // defpackage.fcjID4v
    public int ETXmI(int i) {
        return i;
    }

    @Override // defpackage.zMWLs
    public Object HFMOOd6dn(w42 w42Var) {
        DAUK5 dauk5 = (DAUK5) w42Var.pCMOplmOO();
        Stream stream = dauk5.whjgU.entrySet().stream();
        final yniGfN6 ynigfn6 = new yniGfN6(0);
        final yniGfN6 ynigfn62 = new yniGfN6(1);
        int i = gz2MX.f6rOkeW;
        int i2 = 3;
        return new SkiqRxxw0(dauk5.f6rOkeW, (KOhSKqo) stream.collect(Collector.Ads_of(new pih6Absb(i2), new BiConsumer() { // from class: JHaKHc
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ypVoBde ypvobde = (ypVoBde) obj;
                int i3 = gz2MX.f6rOkeW;
                Object apply = yniGfN6.this.apply(obj2);
                Object apply2 = ynigfn62.apply(obj2);
                int i4 = ypvobde.whjgU + 1;
                Object[] objArr = ypvobde.f6rOkeW;
                int length = objArr.length;
                int i5 = i4 + i4;
                if (i5 > length) {
                    ypvobde.f6rOkeW = Arrays.copyOf(objArr, dLVDzdc.whjgU(length, i5));
                }
                if (apply == null) {
                    Analytics_hLre3N.HFMOOd6dn("null key in entry: null=".concat(String.valueOf(apply2)));
                    return;
                }
                Object[] objArr2 = ypvobde.f6rOkeW;
                int i6 = ypvobde.whjgU;
                int i7 = i6 + i6;
                objArr2[i7] = apply;
                objArr2[i7 + 1] = apply2;
                ypvobde.whjgU = i6 + 1;
            }
        }, new jPOHjw4SA(i2), new yniGfN6(5), new Collector.Characteristics[0])));
    }

    @Override // defpackage.v1
    public byte QVd7WzeM(b2 b2Var, int i) {
        return b2Var.whjgU(i);
    }

    @Override // defpackage.n54HmY39p
    public q9tsaq UgSSdblux() {
        return new jv67WtL(-9223372036854775807L, 0L);
    }

    @Override // defpackage.INDktqpx
    public /* synthetic */ Object ezDzCv6() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new fTo5hQ(2));
        EffectDef_L2rF0s4.qLct9R1Ik(newSingleThreadExecutor);
        return newSingleThreadExecutor;
    }

    @Override // defpackage.j6nyh6tU
    public /* synthetic */ Constructor f6rOkeW() {
        int[] iArr = gnvYXV.QVd7WzeM;
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(A0HM74MYr.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        Graphics_gYOzq72AO gyozq72ao = new Graphics_gYOzq72AO(15);
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            Analytics_hLre3N.HFMOOd6dn("Null flags");
            return null;
        }
        hashMap.put(lQsc9bML5.ADIKda, new moC3pc(30000L, 86400000L, set));
        if (set == null) {
            Analytics_hLre3N.HFMOOd6dn("Null flags");
            return null;
        }
        hashMap.put(lQsc9bML5.QVd7WzeM, new moC3pc(1000L, 86400000L, set));
        if (set == null) {
            Analytics_hLre3N.HFMOOd6dn("Null flags");
            return null;
        }
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(KEWFip.AAWjF6fH)));
        if (unmodifiableSet == null) {
            Analytics_hLre3N.HFMOOd6dn("Null flags");
            return null;
        }
        hashMap.put(lQsc9bML5.AAWjF6fH, new moC3pc(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= lQsc9bML5.values().length) {
            new HashMap();
            return new B3etKRo4Q(gyozq72ao, hashMap);
        }
        Analytics_xd5R7wH.UgSSdblux("Not all priorities have been configured");
        return null;
    }

    @Override // defpackage.n54HmY39p
    public long l844Z(wxsYeFdA7 wxsyefda7) {
        return -1L;
    }

    @Override // defpackage.n54HmY39p
    public void pCMOplmOO(long j) {
    }

    @Override // defpackage.fcjID4v
    public int rGxYDgGQl(int i) {
        return i;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 10:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.SDn1yRQ
    public otdHhCrB ul9uLJUM(Class cls, Xvwkk4D xvwkk4D) {
        return whjgU(cls);
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW */
    public /* bridge */ /* synthetic */ void mo303wZgCypW(Object obj) {
        kq.UgSSdblux.execute(new si((oi) obj, 2));
    }

    @Override // defpackage.SDn1yRQ
    public otdHhCrB whjgU(Class cls) {
        return EffectDef_t4.UgSSdblux(cls);
    }

    @Override // defpackage.v1
    public b2 yzolvGg(b2 b2Var, int i, int i2) {
        byte[] bArr;
        int length;
        byte[] bArr2;
        if (i < 0 || i > i2 || i2 > (length = (bArr = b2Var.f6rOkeW).length) || i > i2 || i2 > length) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = i2 - i;
        if (i3 == 0) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[i3];
            System.arraycopy(bArr, i, bArr3, 0, i3);
            bArr2 = bArr3;
        }
        return new b2(bArr2);
    }

    public /* synthetic */ QU1NFV(int i) {
        this.ADIKda = i;
    }

    public QU1NFV(UI_y5 y5Var, ct0 ct0Var) {
        this.ADIKda = 24;
    }

    @Override // defpackage.v1
    /* renamed from: UgSSdblux, reason: collision with other method in class */
    public v1 mo6UgSSdblux() {
        return new QU1NFV(false);
    }
}
