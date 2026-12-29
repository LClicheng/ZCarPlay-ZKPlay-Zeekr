package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayControlDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\u001e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayControlDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "modes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "params", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "method", "path", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayControlDiagnostics {
    public static final com.shilapi.xcertplay.airplay.AirPlayControlDiagnostics INSTANCE = new com.shilapi.xcertplay.airplay.AirPlayControlDiagnostics();

    private AirPlayControlDiagnostics() {
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0172  */
    /* JADX WARN: Code duplicated, block: B:88:0x019b  */
    public final java.lang.String modes(java.util.Map<java.lang.String, ? extends java.lang.Object> params) {
        java.lang.Integer numValueOf;
        java.lang.String str;
        java.lang.String str2;
        java.lang.String strJoinToString$default;
        java.lang.String str3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
        java.util.List<java.lang.String> listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"resourceID", "entity", "owner", "ownerEntity", "transferType", "transferPriority", "takeConstraint"});
        java.lang.Object obj = params.get("resources");
        java.util.List list = obj instanceof java.util.List ? (java.util.List) obj : null;
        java.util.List listTake = list != null ? kotlin.collections.CollectionsKt.take(list, 4) : null;
        if (listTake == null) {
            listTake = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj2 : listTake) {
            java.util.Map map = obj2 instanceof java.util.Map ? (java.util.Map) obj2 : null;
            if (map == null) {
                strJoinToString$default = null;
            } else {
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (java.lang.String str4 : listListOf) {
                    java.lang.Object obj3 = map.get(str4);
                    java.lang.Number number = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
                    if (number == null) {
                        str3 = null;
                    } else {
                        long jLongValue = number.longValue();
                        if (-1 > jLongValue || jLongValue >= 101) {
                            str3 = null;
                        } else {
                            str3 = str4 + "=" + jLongValue;
                        }
                    }
                    if (str3 != null) {
                        arrayList2.add(str3);
                    }
                }
                strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(arrayList2, ",", "[", "]", 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 56, (java.lang.Object) null);
            }
            if (strJoinToString$default != null) {
                arrayList.add(strJoinToString$default);
            }
        }
        java.util.ArrayList arrayList3 = arrayList;
        java.lang.Object obj4 = params.get("appStates");
        java.util.List list2 = obj4 instanceof java.util.List ? (java.util.List) obj4 : null;
        java.util.List listTake2 = list2 != null ? kotlin.collections.CollectionsKt.take(list2, 4) : null;
        if (listTake2 == null) {
            listTake2 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        for (java.lang.Object obj5 : listTake2) {
            java.util.Map map2 = obj5 instanceof java.util.Map ? (java.util.Map) obj5 : null;
            if (map2 == null) {
                str2 = null;
            } else {
                java.lang.Object obj6 = map2.get("appStateID");
                java.lang.Number number2 = obj6 instanceof java.lang.Number ? (java.lang.Number) obj6 : null;
                if (number2 != null) {
                    java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(number2.intValue());
                    int iIntValue = numValueOf2.intValue();
                    if (1 > iIntValue || iIntValue >= 4) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        int iIntValue2 = numValueOf2.intValue();
                        java.lang.Object obj7 = map2.get("speechMode");
                        java.lang.Number number3 = obj7 instanceof java.lang.Number ? (java.lang.Number) obj7 : null;
                        if (number3 != null) {
                            numValueOf = java.lang.Integer.valueOf(number3.intValue());
                            int iIntValue3 = numValueOf.intValue();
                            if (-1 > iIntValue3 || iIntValue3 >= 11) {
                                numValueOf = null;
                            }
                        } else {
                            numValueOf = null;
                        }
                        java.lang.Object obj8 = map2.get("state");
                        java.lang.Boolean bool = obj8 instanceof java.lang.Boolean ? (java.lang.Boolean) obj8 : null;
                        java.lang.String str5 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                        if (numValueOf != null) {
                            str = ",speechMode=" + numValueOf.intValue();
                            if (str == null) {
                                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                            }
                        } else {
                            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                        }
                        if (bool != null) {
                            java.lang.String str6 = ",state=" + bool.booleanValue();
                            if (str6 != null) {
                                str5 = str6;
                            }
                        }
                        str2 = "id=" + iIntValue2 + str + str5;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
            }
            if (str2 != null) {
                arrayList4.add(str2);
            }
        }
        return "AirPlay mode resources=" + kotlin.collections.CollectionsKt.joinToString$default(arrayList3, ";", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null) + " appStates=" + kotlin.collections.CollectionsKt.joinToString$default(arrayList4, ";", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }

    public final java.lang.String request(java.lang.String method, java.lang.String path, int bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
        if (!kotlin.collections.SetsKt.setOf(new java.lang.String[]{"GET", "POST", "SETUP", "RECORD", "TEARDOWN", "OPTIONS", "GET_PARAMETER", "SET_PARAMETER"}).contains(method)) {
            method = null;
        }
        if (method == null) {
            method = "OTHER";
        }
        java.lang.String lowerCase = kotlin.text.StringsKt.substringAfterLast$default(kotlin.text.StringsKt.substringBefore$default(kotlin.text.StringsKt.substringBefore$default(path, '?', (java.lang.String) null, 2, (java.lang.Object) null), '#', (java.lang.String) null, 2, (java.lang.Object) null), '/', (java.lang.String) null, 2, (java.lang.Object) null).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        java.lang.String str = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"info", "pair-setup", "pair-verify", "auth-setup", "fp-setup"}).contains(lowerCase) ? lowerCase : null;
        if (str == null) {
            str = "other";
        }
        return "airplay control request method=" + method + " route=" + str + " contentBytes=" + bytes;
    }
}
