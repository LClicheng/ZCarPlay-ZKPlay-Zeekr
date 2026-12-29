package com.zcplay.ext.megaphone;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MegaphoneSpeakerDialog.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¨\u0006\b"}, d2 = {"partitionSpeakerOptions", "Lcom/zcplay/ext/megaphone/MegaphoneSpeakerGroups;", "options", "", "Lcom/zcplay/ext/megaphone/MegaphoneSpeakerOption;", "selectedAddresses", "", "", "ext-megaphone"}, k = MegaphonePrefs.BOOST_HIGH, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneSpeakerDialogKt {
    public static final MegaphoneSpeakerGroups fpPartitionOutOptions(List<MegaphoneSpeakerOption> list, Set<String> set) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(set, "selectedAddresses");
        List<MegaphoneSpeakerOption> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            MegaphoneSpeakerOption megaphoneSpeakerOption = (MegaphoneSpeakerOption) obj;
            if (megaphoneSpeakerOption.fpVerifyBaseOuter() || megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            MegaphoneSpeakerOption megaphoneSpeakerOption2 = (MegaphoneSpeakerOption) obj2;
            if (!megaphoneSpeakerOption2.fpVerifyBaseOuter() && !megaphoneSpeakerOption2.fpVerifyLikelyOuter()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        if (arrayList2.isEmpty()) {
            z = true;
        } else {
            ArrayList arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it = arrayList5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (set.contains(((MegaphoneSpeakerOption) it.next()).getAddress())) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        return new MegaphoneSpeakerGroups(arrayList2, arrayList4, z);
    }
}
