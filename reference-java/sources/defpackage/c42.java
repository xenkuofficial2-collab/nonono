package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes2.dex */
public abstract class c42 {
    public static final l51 f6rOkeW = h41.VqSO4Lt(12);

    public static h41 f6rOkeW(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles;
        int encapsulationType;
        int format;
        int[] channelMasks;
        audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(yniGfN6.ezDzCv6).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile HFMOOd6dn = drwz0HZ.HFMOOd6dn(it.next());
            encapsulationType = HFMOOd6dn.getEncapsulationType();
            if (encapsulationType != 1) {
                format = HFMOOd6dn.getFormat();
                if (to0.ul9uLJUM(format)) {
                    channelMasks = HFMOOd6dn.getChannelMasks();
                    for (int i : channelMasks) {
                        treeSet.add(Integer.valueOf(i));
                    }
                }
            }
        }
        return h41.O6GpiiET(treeSet);
    }
}
