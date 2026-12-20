package defpackage;

import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class d9qiD implements QxAZNNuy {
    public static final aHaHSh0H ADIKda;
    public static final DSOzra HFMOOd6dn;
    public static final Charset UgSSdblux = Charset.forName("UTF-8");
    public static final DSOzra pCMOplmOO;
    public final HashMap ezDzCv6;
    public OutputStream f6rOkeW;
    public final sfHVlev l844Z = new sfHVlev(this);
    public final L8xKr52 ul9uLJUM;
    public final HashMap whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        HFMOOd6dn = new DSOzra("key", Collections.unmodifiableMap(new HashMap(hashMap)));
        Analytics_LANlYUB lANlYUB2 = new Analytics_LANlYUB(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(O1etbvy.class, lANlYUB2);
        pCMOplmOO = new DSOzra(ES6Iterator.VALUE_PROPERTY, Collections.unmodifiableMap(new HashMap(hashMap2)));
        ADIKda = new aHaHSh0H(1);
    }

    public d9qiD(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, L8xKr52 l8xKr52) {
        this.f6rOkeW = byteArrayOutputStream;
        this.whjgU = hashMap;
        this.ezDzCv6 = hashMap2;
        this.ul9uLJUM = l8xKr52;
    }

    public static int QVd7WzeM(DSOzra dSOzra) {
        O1etbvy o1etbvy = (O1etbvy) ((Annotation) dSOzra.whjgU.get(O1etbvy.class));
        if (o1etbvy != null) {
            return o1etbvy.tag();
        }
        throw new ATHxjl("Field has Ads_no @Protobuf config");
    }

    public final void AAWjF6fH(L8xKr52 l8xKr52, DSOzra dSOzra, Object obj, boolean Ads_z) {
        EXy8Vb eXy8Vb = new EXy8Vb();
        eXy8Vb.ADIKda = 0L;
        try {
            OutputStream outputStream = this.f6rOkeW;
            this.f6rOkeW = eXy8Vb;
            try {
                l8xKr52.f6rOkeW(obj, this);
                this.f6rOkeW = outputStream;
                long j = eXy8Vb.ADIKda;
                eXy8Vb.close();
                if (Ads_z && j == 0) {
                    return;
                }
                ETXmI((QVd7WzeM(dSOzra) << 3) | 2);
                yzolvGg(j);
                l8xKr52.f6rOkeW(obj, this);
            } catch (Throwable th) {
                this.f6rOkeW = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                eXy8Vb.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void ADIKda(DSOzra dSOzra, Object obj, boolean Ads_z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (Ads_z && charSequence.length() == 0) {
                return;
            }
            ETXmI((QVd7WzeM(dSOzra) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(UgSSdblux);
            ETXmI(bytes.length);
            this.f6rOkeW.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                ADIKda(dSOzra, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                AAWjF6fH(ADIKda, dSOzra, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            whjgU(dSOzra, ((Double) obj).doubleValue(), Ads_z);
            return;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (Ads_z && floatValue == TimelineKeyframeEngine.ezDzCv6) {
                return;
            }
            ETXmI((QVd7WzeM(dSOzra) << 3) | 5);
            this.f6rOkeW.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            return;
        }
        if (obj instanceof Number) {
            pCMOplmOO(dSOzra, ((Number) obj).longValue(), Ads_z);
            return;
        }
        if (obj instanceof Boolean) {
            ezDzCv6(dSOzra, ((Boolean) obj).booleanValue() ? 1 : 0, Ads_z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (Ads_z && bArr.length == 0) {
                return;
            }
            ETXmI((QVd7WzeM(dSOzra) << 3) | 2);
            ETXmI(bArr.length);
            this.f6rOkeW.write(bArr);
            return;
        }
        L8xKr52 l8xKr52 = (L8xKr52) this.whjgU.get(obj.getClass());
        if (l8xKr52 != null) {
            AAWjF6fH(l8xKr52, dSOzra, obj, Ads_z);
            return;
        }
        rfGR9Ip rfgr9ip = (rfGR9Ip) this.ezDzCv6.get(obj.getClass());
        if (rfgr9ip != null) {
            sfHVlev sfhvlev = this.l844Z;
            sfhvlev.f6rOkeW = false;
            sfhvlev.ezDzCv6 = dSOzra;
            sfhvlev.whjgU = Ads_z;
            rfgr9ip.f6rOkeW(obj, sfhvlev);
            return;
        }
        if (obj instanceof b2CIRsOe) {
            ezDzCv6(dSOzra, ((b2CIRsOe) obj).ADIKda, true);
        } else if (obj instanceof Enum) {
            ezDzCv6(dSOzra, ((Enum) obj).ordinal(), true);
        } else {
            AAWjF6fH(this.ul9uLJUM, dSOzra, obj, Ads_z);
        }
    }

    public final void ETXmI(int i) {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.f6rOkeW;
            if (j == 0) {
                outputStream.write(i & Token.WITH);
                return;
            } else {
                outputStream.write((i & Token.WITH) | Token.CATCH);
                i >>>= 7;
            }
        }
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy HFMOOd6dn(DSOzra dSOzra, long j) {
        pCMOplmOO(dSOzra, j, true);
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy UgSSdblux(DSOzra dSOzra, double d) {
        whjgU(dSOzra, d, true);
        return this;
    }

    public final void ezDzCv6(DSOzra dSOzra, int i, boolean Ads_z) {
        if (Ads_z && i == 0) {
            return;
        }
        O1etbvy o1etbvy = (O1etbvy) ((Annotation) dSOzra.whjgU.get(O1etbvy.class));
        if (o1etbvy == null) {
            throw new ATHxjl("Field has Ads_no @Protobuf config");
        }
        int ordinal = o1etbvy.intEncoding().ordinal();
        if (ordinal == 0) {
            ETXmI(o1etbvy.tag() << 3);
            ETXmI(i);
        } else if (ordinal == 1) {
            ETXmI(o1etbvy.tag() << 3);
            ETXmI((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            ETXmI((o1etbvy.tag() << 3) | 5);
            this.f6rOkeW.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy f6rOkeW(DSOzra dSOzra, Object obj) {
        ADIKda(dSOzra, obj, true);
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy l844Z(DSOzra dSOzra, int i) {
        ezDzCv6(dSOzra, i, true);
        return this;
    }

    public final void pCMOplmOO(DSOzra dSOzra, long j, boolean Ads_z) {
        if (Ads_z && j == 0) {
            return;
        }
        O1etbvy o1etbvy = (O1etbvy) ((Annotation) dSOzra.whjgU.get(O1etbvy.class));
        if (o1etbvy == null) {
            throw new ATHxjl("Field has Ads_no @Protobuf config");
        }
        int ordinal = o1etbvy.intEncoding().ordinal();
        if (ordinal == 0) {
            ETXmI(o1etbvy.tag() << 3);
            yzolvGg(j);
        } else if (ordinal == 1) {
            ETXmI(o1etbvy.tag() << 3);
            yzolvGg((j >> 63) ^ (j << 1));
        } else {
            if (ordinal != 2) {
                return;
            }
            ETXmI((o1etbvy.tag() << 3) | 1);
            this.f6rOkeW.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy ul9uLJUM(DSOzra dSOzra, boolean Ads_z) {
        ezDzCv6(dSOzra, Ads_z ? 1 : 0, true);
        return this;
    }

    public final void whjgU(DSOzra dSOzra, double d, boolean Ads_z) {
        if (Ads_z && d == 0.0d) {
            return;
        }
        ETXmI((QVd7WzeM(dSOzra) << 3) | 1);
        this.f6rOkeW.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void yzolvGg(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.f6rOkeW;
            if (j2 == 0) {
                outputStream.write(((int) j) & Token.WITH);
                return;
            } else {
                outputStream.write((((int) j) & Token.WITH) | Token.CATCH);
                j >>>= 7;
            }
        }
    }
}
