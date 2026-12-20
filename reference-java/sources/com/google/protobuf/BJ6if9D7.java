package com.google.protobuf;

import defpackage.E0uO4B;
import defpackage.G07r1S;
import defpackage.PckWl;
import defpackage.c6VIEU;
import defpackage.hLre3N;
import defpackage.iicFlsFGM;
import defpackage.lEQ3MlMC;
import defpackage.ocRHAsFW;
import defpackage.tobfIrTQ;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BJ6if9D7 extends G07r1S implements ocRHAsFW {
    public final <Type> BJ6if9D7 addExtension(PckWl pckWl, Type type) {
        c6VIEU access$000 = V1u4irID.access$000(pckWl);
        ezDzCv6(access$000);
        copyOnWrite();
        whjgU().f6rOkeW(access$000.ul9uLJUM, access$000.whjgU(type));
        return this;
    }

    @Override // defpackage.G07r1S, defpackage.iCCvwEy
    public final K1RHrz buildPartial() {
        boolean isMutable = ((K1RHrz) this.instance).isMutable();
        V1u4irID v1u4irID = this.instance;
        if (!isMutable) {
            return (K1RHrz) v1u4irID;
        }
        ((K1RHrz) v1u4irID).extensions.ETXmI();
        return (K1RHrz) super.buildPartial();
    }

    public final BJ6if9D7 clearExtension(PckWl pckWl) {
        c6VIEU access$000 = V1u4irID.access$000(pckWl);
        ezDzCv6(access$000);
        copyOnWrite();
        E0uO4B whjgU = whjgU();
        tobfIrTQ tobfirtq = access$000.ul9uLJUM;
        iicFlsFGM iicflsfgm = whjgU.f6rOkeW;
        iicflsfgm.remove(tobfirtq);
        iicflsfgm.isEmpty();
        return this;
    }

    @Override // defpackage.G07r1S
    public void copyOnWriteInternal() {
        super.copyOnWriteInternal();
        V1u4irID v1u4irID = this.instance;
        if (((K1RHrz) v1u4irID).extensions != E0uO4B.ezDzCv6) {
            ((K1RHrz) v1u4irID).extensions = ((K1RHrz) v1u4irID).extensions.clone();
        }
    }

    public final void ezDzCv6(c6VIEU c6vieu) {
        if (c6vieu.f6rOkeW == getDefaultInstanceForType()) {
            return;
        }
        hLre3N.wZgCypW("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }

    public final <Type> Type getExtension(PckWl pckWl) {
        return (Type) ((K1RHrz) this.instance).getExtension(pckWl);
    }

    public final <Type> int getExtensionCount(PckWl pckWl) {
        return ((K1RHrz) this.instance).getExtensionCount(pckWl);
    }

    public final <Type> boolean hasExtension(PckWl pckWl) {
        return ((K1RHrz) this.instance).hasExtension(pckWl);
    }

    public void internalSetExtensionSet(E0uO4B e0uO4B) {
        copyOnWrite();
        ((K1RHrz) this.instance).extensions = e0uO4B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <Type> BJ6if9D7 setExtension(PckWl pckWl, Type type) {
        c6VIEU access$000 = V1u4irID.access$000(pckWl);
        ezDzCv6(access$000);
        copyOnWrite();
        E0uO4B whjgU = whjgU();
        tobfIrTQ tobfirtq = access$000.ul9uLJUM;
        if (!tobfirtq.ETXmI) {
            type = (Type) access$000.whjgU(type);
        } else if (tobfirtq.QVd7WzeM.ADIKda == lEQ3MlMC.ENUM) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                arrayList.add(access$000.whjgU(it.next()));
            }
            type = arrayList;
        }
        whjgU.wZgCypW(tobfirtq, type);
        return this;
    }

    public final E0uO4B whjgU() {
        E0uO4B e0uO4B = ((K1RHrz) this.instance).extensions;
        if (!e0uO4B.whjgU) {
            return e0uO4B;
        }
        E0uO4B clone = e0uO4B.clone();
        ((K1RHrz) this.instance).extensions = clone;
        return clone;
    }

    public final <Type> Type getExtension(PckWl pckWl, int i) {
        return (Type) ((K1RHrz) this.instance).getExtension(pckWl, i);
    }

    public final <Type> BJ6if9D7 setExtension(PckWl pckWl, int i, Type type) {
        c6VIEU access$000 = V1u4irID.access$000(pckWl);
        ezDzCv6(access$000);
        copyOnWrite();
        E0uO4B whjgU = whjgU();
        tobfIrTQ tobfirtq = access$000.ul9uLJUM;
        Object whjgU2 = access$000.whjgU(type);
        if (tobfirtq.ETXmI) {
            Object obj = whjgU.f6rOkeW.get(tobfirtq);
            if (obj != null) {
                E0uO4B.K9OlLG(tobfirtq, whjgU2);
                ((List) obj).set(i, whjgU2);
                return this;
            }
            throw new IndexOutOfBoundsException();
        }
        hLre3N.wZgCypW("getRepeatedField() can only be called on repeated fields.");
        return null;
    }
}
