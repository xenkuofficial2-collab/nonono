package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes2.dex */
public final class r32 extends zu {
    public DataModel_m61 AAWjF6fH;
    public DataModel_m61 ADIKda;

    @Override // defpackage.qu
    public final void ADIKda(ByteBuffer byteBuffer) {
        DataModel_m61 m61Var = this.AAWjF6fH;
        m61Var.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer AAWjF6fH = AAWjF6fH(((limit - position) / this.whjgU.ul9uLJUM) * this.ezDzCv6.ul9uLJUM);
        while (position < limit) {
            for (int i = 0; i < m61Var.AAWjF6fH; i++) {
                int UgSSdblux = (to0.UgSSdblux(this.whjgU.ezDzCv6) * m61Var.f6rOkeW(i)) + position;
                int i2 = this.whjgU.ezDzCv6;
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 21) {
                                if (i2 != 22) {
                                    if (i2 != 268435456) {
                                        if (i2 != 1342177280) {
                                            if (i2 != 1610612736) {
                                                if (i2 != 1879048192) {
                                                    if (i2 != 1895825408) {
                                                        if (i2 != 1912602624) {
                                                            Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.wZgCypW("Unexpected encoding: ", i2, new StringBuilder(String.valueOf(i2).length() + 21)));
                                                            return;
                                                        }
                                                    }
                                                }
                                                AAWjF6fH.putDouble(byteBuffer.getDouble(UgSSdblux));
                                            }
                                        }
                                    }
                                }
                                AAWjF6fH.putInt(byteBuffer.getInt(UgSSdblux));
                            }
                            ByteOrder order = byteBuffer.order();
                            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                            byte Ads_b = byteBuffer.get(order == byteOrder ? UgSSdblux : UgSSdblux + 2);
                            byte b2 = byteBuffer.get(UgSSdblux + 1);
                            if (byteBuffer.order() == byteOrder) {
                                UgSSdblux += 2;
                            }
                            int i3 = ((Ads_b << 24) & (-16777216)) | ((b2 << 16) & 16711680) | ((byteBuffer.get(UgSSdblux) << 8) & 65280);
                            int i4 = i3 >> 8;
                            PoseTrack_ATPsxy9L.Je7HgT((i4 & (-16777216)) == 0 || (i4 & (-8388608)) == -8388608, "Value out Ads_of range Ads_of 24-bit integer: %s", Integer.toHexString(i4));
                            PoseTrack_ATPsxy9L.IexGxNR(AAWjF6fH.remaining() >= 3);
                            AAWjF6fH.put((byte) (AAWjF6fH.order() == byteOrder ? (i3 >> 24) & 255 : i4 & 255)).put((byte) ((i3 >> 16) & 255)).put((byte) (AAWjF6fH.order() == byteOrder ? i4 & 255 : (i3 >> 24) & 255));
                        }
                        AAWjF6fH.putFloat(byteBuffer.getFloat(UgSSdblux));
                    } else {
                        AAWjF6fH.put(byteBuffer.get(UgSSdblux));
                    }
                }
                AAWjF6fH.putShort(byteBuffer.getShort(UgSSdblux));
            }
            position += this.whjgU.ul9uLJUM;
        }
        byteBuffer.position(limit);
        AAWjF6fH.flip();
    }

    @Override // defpackage.zu
    public final void LyrUgTu() {
        this.AAWjF6fH = null;
        this.ADIKda = null;
    }

    @Override // defpackage.zu
    public final os QVd7WzeM(os osVar) {
        DataModel_m61 m61Var = this.ADIKda;
        if (m61Var == null) {
            return os.l844Z;
        }
        int i = osVar.ezDzCv6;
        if (!to0.ul9uLJUM(i)) {
            throw new du("Unhandled input format:", osVar);
        }
        int i2 = m61Var.AAWjF6fH;
        int i3 = osVar.whjgU;
        boolean Ads_z = i3 != i2;
        int i4 = 0;
        while (i4 < i2) {
            int f6rOkeW = m61Var.f6rOkeW(i4);
            if (f6rOkeW >= i3) {
                String m61Var2 = m61Var.toString();
                throw new du(lwH0w.LyrUgTu("Channel map (", m61Var2, ") trying to access non-existent input channel.", new StringBuilder(m61Var2.length() + 59)), osVar);
            }
            Ads_z |= f6rOkeW != i4;
            i4++;
        }
        return Ads_z ? new os(osVar.f6rOkeW, i2, i) : os.l844Z;
    }

    @Override // defpackage.zu
    public final void yzolvGg() {
        this.AAWjF6fH = this.ADIKda;
    }
}
