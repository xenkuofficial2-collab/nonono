package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class ux extends zu {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ ux(int i) {
        this.ADIKda = i;
    }

    public static void wZgCypW(ByteBuffer byteBuffer, int i) {
        float f = (float) (i * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f) ? 0 : Float.floatToIntBits(f));
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02c3 A[ADDED_TO_REGION, LOOP:19: B:118:0x02c3->B:119:0x02c5, LOOP_START, PHI: r2
      0x02c3: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:75:0x018c, B:119:0x02c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018e  */
    @Override // defpackage.qu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ADIKda(ByteBuffer byteBuffer) {
        int i;
        ByteBuffer AAWjF6fH;
        switch (this.ADIKda) {
            case 0:
                int position = byteBuffer.position();
                int limit = byteBuffer.limit();
                int i2 = limit - position;
                int i3 = this.whjgU.ezDzCv6;
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 21) {
                            if (i3 != 22) {
                                if (i3 != 268435456) {
                                    if (i3 != 1342177280) {
                                        if (i3 != 1610612736) {
                                            if (i3 != 1879048192) {
                                                if (i3 != 1895825408) {
                                                    if (i3 != 1912602624) {
                                                        Analytics_xd5R7wH.ADIKda();
                                                        break;
                                                    }
                                                }
                                            }
                                            i2 /= 4;
                                        }
                                    }
                                }
                                ByteBuffer AAWjF6fH2 = AAWjF6fH(i2);
                                i = this.whjgU.ezDzCv6;
                                if (i == 3) {
                                    while (position < limit) {
                                        AAWjF6fH2.put((byte) 0);
                                        AAWjF6fH2.put((byte) ((byteBuffer.get(position) & 255) - 128));
                                        position++;
                                    }
                                } else if (i == 4) {
                                    while (position < limit) {
                                        float f = byteBuffer.getFloat(position);
                                        String str = to0.f6rOkeW;
                                        short max = (short) (Math.max(-1.0f, Math.min(f, 1.0f)) * 32767.0f);
                                        AAWjF6fH2.put((byte) (max & 255));
                                        AAWjF6fH2.put((byte) ((max >> 8) & 255));
                                        position += 4;
                                    }
                                } else if (i == 21) {
                                    while (position < limit) {
                                        AAWjF6fH2.put(byteBuffer.get(position + 1));
                                        AAWjF6fH2.put(byteBuffer.get(position + 2));
                                        position += 3;
                                    }
                                } else if (i == 22) {
                                    while (position < limit) {
                                        AAWjF6fH2.put(byteBuffer.get(position + 2));
                                        AAWjF6fH2.put(byteBuffer.get(position + 3));
                                        position += 4;
                                    }
                                } else if (i == 268435456) {
                                    while (position < limit) {
                                        AAWjF6fH2.put(byteBuffer.get(position + 1));
                                        AAWjF6fH2.put(byteBuffer.get(position));
                                        position += 2;
                                    }
                                } else if (i == 1342177280) {
                                    while (position < limit) {
                                        AAWjF6fH2.put(byteBuffer.get(position + 1));
                                        AAWjF6fH2.put(byteBuffer.get(position));
                                        position += 3;
                                    }
                                } else if (i == 1610612736) {
                                    while (position < limit) {
                                        AAWjF6fH2.put(byteBuffer.get(position + 1));
                                        AAWjF6fH2.put(byteBuffer.get(position));
                                        position += 4;
                                    }
                                } else if (i == 1879048192) {
                                    while (position < limit) {
                                        short max2 = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(position), 1.0d)) * 32767.0d);
                                        AAWjF6fH2.put((byte) (max2 & 255));
                                        AAWjF6fH2.put((byte) ((max2 >> 8) & 255));
                                        position += 8;
                                    }
                                } else if (i == 1895825408) {
                                    while (position < limit) {
                                        float intBitsToFloat = Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(position)));
                                        String str2 = to0.f6rOkeW;
                                        short max3 = (short) (Math.max(-1.0f, Math.min(intBitsToFloat, 1.0f)) * 32767.0f);
                                        AAWjF6fH2.put((byte) (max3 & 255));
                                        AAWjF6fH2.put((byte) ((max3 >> 8) & 255));
                                        position += 4;
                                    }
                                } else if (i != 1912602624) {
                                    Analytics_xd5R7wH.ADIKda();
                                    break;
                                } else {
                                    while (position < limit) {
                                        short max4 = (short) (Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(position))), 1.0d)) * 32767.0d);
                                        AAWjF6fH2.put((byte) (max4 & 255));
                                        AAWjF6fH2.put((byte) ((max4 >> 8) & 255));
                                        position += 8;
                                    }
                                }
                                byteBuffer.position(byteBuffer.limit());
                                AAWjF6fH2.flip();
                                break;
                            }
                        }
                        i2 /= 3;
                    }
                    i2 /= 2;
                    ByteBuffer AAWjF6fH22 = AAWjF6fH(i2);
                    i = this.whjgU.ezDzCv6;
                    if (i == 3) {
                    }
                    byteBuffer.position(byteBuffer.limit());
                    AAWjF6fH22.flip();
                }
                i2 += i2;
                ByteBuffer AAWjF6fH222 = AAWjF6fH(i2);
                i = this.whjgU.ezDzCv6;
                if (i == 3) {
                }
                byteBuffer.position(byteBuffer.limit());
                AAWjF6fH222.flip();
            default:
                int position2 = byteBuffer.position();
                int limit2 = byteBuffer.limit();
                int i4 = limit2 - position2;
                int i5 = this.whjgU.ezDzCv6;
                if (i5 == 2) {
                    AAWjF6fH = AAWjF6fH(i4 + i4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, byteBuffer.getShort(position2) << 16);
                        position2 += 2;
                    }
                } else if (i5 == 3) {
                    AAWjF6fH = AAWjF6fH(i4 * 4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, ((byteBuffer.get(position2) & 255) - 128) << 24);
                        position2++;
                    }
                } else if (i5 == 21) {
                    AAWjF6fH = AAWjF6fH((i4 / 3) * 4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, (byteBuffer.get(position2 + 2) << 24) | ((byteBuffer.get(position2 + 1) & 255) << 16) | ((byteBuffer.get(position2) & 255) << 8));
                        position2 += 3;
                    }
                } else if (i5 == 22) {
                    AAWjF6fH = AAWjF6fH(i4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, byteBuffer.getInt(position2));
                        position2 += 4;
                    }
                } else if (i5 == 268435456) {
                    AAWjF6fH = AAWjF6fH(i4 + i4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, Short.reverseBytes(byteBuffer.getShort(position2)) << 16);
                        position2 += 2;
                    }
                } else if (i5 == 1342177280) {
                    AAWjF6fH = AAWjF6fH((i4 / 3) * 4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, (byteBuffer.get(position2) << 24) | ((byteBuffer.get(position2 + 1) & 255) << 16) | ((byteBuffer.get(position2 + 2) & 255) << 8));
                        position2 += 3;
                    }
                } else if (i5 == 1610612736) {
                    AAWjF6fH = AAWjF6fH(i4);
                    while (position2 < limit2) {
                        wZgCypW(AAWjF6fH, Integer.reverseBytes(byteBuffer.getInt(position2)));
                        position2 += 4;
                    }
                } else if (i5 == 1879048192) {
                    AAWjF6fH = AAWjF6fH(i4 / 2);
                    while (position2 < limit2) {
                        AAWjF6fH.putFloat((float) byteBuffer.getDouble(position2));
                        position2 += 8;
                    }
                } else if (i5 == 1895825408) {
                    AAWjF6fH = AAWjF6fH(i4);
                    while (position2 < limit2) {
                        AAWjF6fH.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(position2))));
                        position2 += 4;
                    }
                } else if (i5 != 1912602624) {
                    Analytics_xd5R7wH.ADIKda();
                    break;
                } else {
                    AAWjF6fH = AAWjF6fH(i4 / 2);
                    while (position2 < limit2) {
                        AAWjF6fH.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(position2))));
                        position2 += 8;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                AAWjF6fH.flip();
                break;
        }
    }

    @Override // defpackage.zu
    public final os QVd7WzeM(os osVar) {
        switch (this.ADIKda) {
            case 0:
                int i = osVar.ezDzCv6;
                if (to0.ul9uLJUM(i)) {
                    return i != 2 ? new os(osVar.f6rOkeW, osVar.whjgU, 2) : os.l844Z;
                }
                throw new du("Unhandled input format:", osVar);
            default:
                int i2 = osVar.ezDzCv6;
                if (to0.ul9uLJUM(i2)) {
                    return i2 != 4 ? new os(osVar.f6rOkeW, osVar.whjgU, 4) : os.l844Z;
                }
                throw new du("Unhandled input format:", osVar);
        }
    }
}
