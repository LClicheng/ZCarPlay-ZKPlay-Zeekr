package com.shilapi.xcertplay.iap2.catalog;

/* JADX INFO: compiled from: Iap2Endpoint.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b{\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001J\u0011\u0010\u0088\u0001\u001a\u00020\u00052\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001JP\u0010\u0089\u0001\u001a\u00020\u00052\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\n\b\u0002\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0011\b\u0002\u0010\u0091\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0081\u0001H\u0002J1\u0010\u0093\u0001\u001a\u00020\u00052\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002JS\u0010\u0094\u0001\u001a\u00030\u0092\u00012\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\b\u0010\u0095\u0001\u001a\u00030\u0096\u00012\n\b\u0002\u0010\u0097\u0001\u001a\u00030\u0098\u00012\n\b\u0002\u0010\u0099\u0001\u001a\u00030\u0098\u00012\u0011\b\u0002\u0010\u009a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0081\u0001H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0011\u0010B\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0011\u0010D\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0011\u0010F\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0011\u0010H\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0011\u0010J\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0011\u0010L\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0011\u0010N\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0011\u0010P\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0011\u0010R\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0011\u0010T\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0007R\u0011\u0010V\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u0011\u0010X\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0007R\u0011\u0010Z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0007R\u0011\u0010\\\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0007R\u0011\u0010^\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u0011\u0010`\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0007R\u0011\u0010b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0007R\u0011\u0010d\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0007R\u0011\u0010f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bg\u0010\u0007R\u0011\u0010h\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\u0007R\u0011\u0010j\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u0007R\u0011\u0010l\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u0007R\u0011\u0010n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0007R\u0011\u0010p\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bq\u0010\u0007R\u0011\u0010r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bs\u0010\u0007R\u0011\u0010t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0007R\u0011\u0010v\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0007R\u0011\u0010x\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0007R\u0011\u0010z\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\u0007R\u0011\u0010|\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0007R\u0011\u0010~\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0007R\u001b\u0010\u0080\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050\u0081\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001d\u0010\u0084\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0004\u0012\u00020\u00050\u0085\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009b\u0001"}, d2 = {"Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoints;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "START_IDENTIFICATION", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoint;", "getSTART_IDENTIFICATION", "()Lcom/shilapi/xcertplay/iap2/catalog/Iap2Endpoint;", "IDENTIFICATION_INFORMATION", "getIDENTIFICATION_INFORMATION", "IDENTIFICATION_ACCEPTED", "getIDENTIFICATION_ACCEPTED", "IDENTIFICATION_REJECTED", "getIDENTIFICATION_REJECTED", "CANCEL_IDENTIFICATION", "getCANCEL_IDENTIFICATION", "IDENTIFICATION_INFORMATION_UPDATE", "getIDENTIFICATION_INFORMATION_UPDATE", "REQUEST_AUTHENTICATION_CERTIFICATE", "getREQUEST_AUTHENTICATION_CERTIFICATE", "AUTHENTICATION_CERTIFICATE", "getAUTHENTICATION_CERTIFICATE", "REQUEST_AUTHENTICATION_CHALLENGE_RESPONSE", "getREQUEST_AUTHENTICATION_CHALLENGE_RESPONSE", "AUTHENTICATION_RESPONSE", "getAUTHENTICATION_RESPONSE", "AUTHENTICATION_FAILED", "getAUTHENTICATION_FAILED", "AUTHENTICATION_SUCCEEDED", "getAUTHENTICATION_SUCCEEDED", "AUTHENTICATION_CERTIFICATE_SERIAL", "getAUTHENTICATION_CERTIFICATE_SERIAL", "REQUEST_DEVICE_CERTIFICATE", "getREQUEST_DEVICE_CERTIFICATE", "DEVICE_AUTHENTICATION_CERTIFICATE", "getDEVICE_AUTHENTICATION_CERTIFICATE", "REQUEST_DEVICE_CHALLENGE_RESPONSE", "getREQUEST_DEVICE_CHALLENGE_RESPONSE", "DEVICE_AUTHENTICATION_RESPONSE", "getDEVICE_AUTHENTICATION_RESPONSE", "DEVICE_AUTHENTICATION_FAILED", "getDEVICE_AUTHENTICATION_FAILED", "DEVICE_AUTHENTICATION_SUCCEEDED", "getDEVICE_AUTHENTICATION_SUCCEEDED", "CARPLAY_AVAILABILITY", "getCARPLAY_AVAILABILITY", "CARPLAY_START_SESSION", "getCARPLAY_START_SESSION", "AVAILABLE_DIGITAL_CAR_KEYS", "getAVAILABLE_DIGITAL_CAR_KEYS", "MATCHED_DIGITAL_CAR_KEYS", "getMATCHED_DIGITAL_CAR_KEYS", "REQUEST_WIFI_INFORMATION", "getREQUEST_WIFI_INFORMATION", "WIFI_INFORMATION", "getWIFI_INFORMATION", "REQUEST_ACCESSORY_WIFI_CONFIGURATION", "getREQUEST_ACCESSORY_WIFI_CONFIGURATION", "ACCESSORY_WIFI_CONFIGURATION", "getACCESSORY_WIFI_CONFIGURATION", "GPRMC_DATA_STATUS_VALUES", "getGPRMC_DATA_STATUS_VALUES", "START_LOCATION_INFORMATION", "getSTART_LOCATION_INFORMATION", "LOCATION_INFORMATION", "getLOCATION_INFORMATION", "STOP_LOCATION_INFORMATION", "getSTOP_LOCATION_INFORMATION", "START_POWER_UPDATES", "getSTART_POWER_UPDATES", "POWER_UPDATE", "getPOWER_UPDATE", "STOP_POWER_UPDATES", "getSTOP_POWER_UPDATES", "POWER_SOURCE_UPDATE", "getPOWER_SOURCE_UPDATE", "ACCESSORY_POWER_UPDATE", "getACCESSORY_POWER_UPDATE", "ACCESSORY_RESET_BASE_CURRENT", "getACCESSORY_RESET_BASE_CURRENT", "START_ROUTE_GUIDANCE_UPDATES", "getSTART_ROUTE_GUIDANCE_UPDATES", "STOP_ROUTE_GUIDANCE_UPDATES", "getSTOP_ROUTE_GUIDANCE_UPDATES", "START_NOW_PLAYING_UPDATES", "getSTART_NOW_PLAYING_UPDATES", "STOP_NOW_PLAYING_UPDATES", "getSTOP_NOW_PLAYING_UPDATES", "START_COMMUNICATIONS_UPDATES", "getSTART_COMMUNICATIONS_UPDATES", "START_CALL_STATE_UPDATES", "getSTART_CALL_STATE_UPDATES", "STOP_COMMUNICATIONS_UPDATES", "getSTOP_COMMUNICATIONS_UPDATES", "STOP_CALL_STATE_UPDATES", "getSTOP_CALL_STATE_UPDATES", "DEVICE_INFORMATION_UPDATE", "getDEVICE_INFORMATION_UPDATE", "DEVICE_LANGUAGE_UPDATE", "getDEVICE_LANGUAGE_UPDATE", "DEVICE_TIME_UPDATE", "getDEVICE_TIME_UPDATE", "DEVICE_UUID_UPDATE", "getDEVICE_UUID_UPDATE", "WIRELESS_CARPLAY_UPDATE", "getWIRELESS_CARPLAY_UPDATE", "DEVICE_TRANSPORT_IDENTIFIER", "getDEVICE_TRANSPORT_IDENTIFIER", "EXTERNAL_ACCESSORY_OPEN_SESSION", "getEXTERNAL_ACCESSORY_OPEN_SESSION", "EXTERNAL_ACCESSORY_CLOSE_SESSION", "getEXTERNAL_ACCESSORY_CLOSE_SESSION", "EXTERNAL_ACCESSORY_STATUS_SESSION", "getEXTERNAL_ACCESSORY_STATUS_SESSION", "PING", "getPING", "USER_NOTIFICATION", "getUSER_NOTIFICATION", "SEND_PING_ACC", "getSEND_PING_ACC", "PING_ACC", "getPING_ACC", "DIGITAL_AUDIO_START", "getDIGITAL_AUDIO_START", "DIGITAL_AUDIO_INFORMATION_UPDATE", "getDIGITAL_AUDIO_INFORMATION_UPDATE", "DIGITAL_AUDIO_STOP", "getDIGITAL_AUDIO_STOP", "ALL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getALL", "()Ljava/util/List;", "byId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", "require", "endpoint", "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "feature", "direction", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Direction;", "confidence", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2Confidence;", "fields", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2FieldSpec;", "registryEndpoint", "field", "type", "Lcom/shilapi/xcertplay/iap2/catalog/Iap2WireType;", "required", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "repeatable", "children", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2Endpoints {
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint ACCESSORY_POWER_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint ACCESSORY_RESET_BASE_CURRENT;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint ACCESSORY_WIFI_CONFIGURATION;
    private static final java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint> ALL;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint AUTHENTICATION_CERTIFICATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint AUTHENTICATION_CERTIFICATE_SERIAL;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint AUTHENTICATION_FAILED;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint AUTHENTICATION_RESPONSE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint AUTHENTICATION_SUCCEEDED;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint AVAILABLE_DIGITAL_CAR_KEYS;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint CANCEL_IDENTIFICATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint CARPLAY_AVAILABILITY;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint CARPLAY_START_SESSION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_AUTHENTICATION_CERTIFICATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_AUTHENTICATION_FAILED;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_AUTHENTICATION_RESPONSE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_AUTHENTICATION_SUCCEEDED;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_INFORMATION_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_LANGUAGE_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_TIME_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_TRANSPORT_IDENTIFIER;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DEVICE_UUID_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DIGITAL_AUDIO_INFORMATION_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DIGITAL_AUDIO_START;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint DIGITAL_AUDIO_STOP;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint EXTERNAL_ACCESSORY_CLOSE_SESSION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint EXTERNAL_ACCESSORY_OPEN_SESSION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint EXTERNAL_ACCESSORY_STATUS_SESSION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint GPRMC_DATA_STATUS_VALUES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint IDENTIFICATION_ACCEPTED;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint IDENTIFICATION_INFORMATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint IDENTIFICATION_INFORMATION_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint IDENTIFICATION_REJECTED;
    public static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints INSTANCE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint LOCATION_INFORMATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint MATCHED_DIGITAL_CAR_KEYS;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint PING;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint PING_ACC;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint POWER_SOURCE_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint POWER_UPDATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint REQUEST_ACCESSORY_WIFI_CONFIGURATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint REQUEST_AUTHENTICATION_CERTIFICATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint REQUEST_AUTHENTICATION_CHALLENGE_RESPONSE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint REQUEST_DEVICE_CERTIFICATE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint REQUEST_DEVICE_CHALLENGE_RESPONSE;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint REQUEST_WIFI_INFORMATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint SEND_PING_ACC;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_CALL_STATE_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_COMMUNICATIONS_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_IDENTIFICATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_LOCATION_INFORMATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_NOW_PLAYING_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_POWER_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint START_ROUTE_GUIDANCE_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint STOP_CALL_STATE_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint STOP_COMMUNICATIONS_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint STOP_LOCATION_INFORMATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint STOP_NOW_PLAYING_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint STOP_POWER_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint STOP_ROUTE_GUIDANCE_UPDATES;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint USER_NOTIFICATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint WIFI_INFORMATION;
    private static final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint WIRELESS_CARPLAY_UPDATE;
    private static final java.util.Map<java.lang.Integer, com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint> byId;

    private Iap2Endpoints() {
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchIdentificationCore() {
        return START_IDENTIFICATION;
    }

    static {
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints iap2Endpoints = new com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints();
        INSTANCE = iap2Endpoints;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2IdentificationClient.START_IDENTIFICATION, "StartIdentification", "Identification", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        START_IDENTIFICATION = iap2EndpointEndpoint$default;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default2 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2IdentificationClient.IDENTIFICATION_INFORMATION, "IdentificationInformation", "Identification", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "name", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 1, "modelIdentifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 2, "manufacturer", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 3, "serialNumber", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 4, "firmwareVersion", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 5, "hardwareVersion", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 6, "MessagesSentByAccessory", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16_LIST, true, false, null, 48, null), field$default(iap2Endpoints, 7, "MessagesReceivedFromDevice", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16_LIST, true, false, null, 48, null), field$default(iap2Endpoints, 8, "powerProvidingCapability", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 9, "maximumCurrentDrawnFromDevice", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 10, "externalAccessoryProtocols", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, null, 56, null), field$default(iap2Endpoints, 12, "currentLanguage", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 13, "supportedLanguages", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING_LIST, true, false, null, 48, null), field$default(iap2Endpoints, 16, "USBHostTransport", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "componentID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 1, "name", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 2, "isSupported", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null), field$default(iap2Endpoints, 3, "interfaceNumber", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 4, "isAvailable", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 17, "BluetoothTransport", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "componentID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 1, "name", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 2, "isSupported", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null), field$default(iap2Endpoints, 3, "bluetoothMAC", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.BYTES, false, false, null, 56, null), field$default(iap2Endpoints, 4, "transportName", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 5, "isAvailable", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 20, "VehicleInformation", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, null, 56, null), field$default(iap2Endpoints, 21, "VehicleStatus", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, null, 56, null), field$default(iap2Endpoints, 22, "LocationInformation", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, null, 56, null), field$default(iap2Endpoints, 24, "WirelessCarPlayTransport", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "componentID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 1, "SSID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 2, "isSupported", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null), field$default(iap2Endpoints, 3, "transportIdentifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 4, "isAvailable", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null), field$default(iap2Endpoints, 5, "isEnabled", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 30, "RouteGuidanceDisplayComponent", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "Identifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, true, false, null, 48, null), field$default(iap2Endpoints, 1, "Name", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, true, false, null, 48, null), field$default(iap2Endpoints, 2, "MaxCurrentRoadNameLength", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 4, "MaxAfterManeuverRoadNameLength", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 6, "MaxGuidanceManeuverStorageCapacity", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 7, "MaxLaneGuidanceDescriptionLength", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 8, "MaxLaneGuidanceStorageCapacity", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null)}), 24, null)}), 16, null);
        IDENTIFICATION_INFORMATION = iap2EndpointEndpoint$default2;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default3 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2IdentificationClient.IDENTIFICATION_ACCEPTED, "IdentificationAccepted", "Identification", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        IDENTIFICATION_ACCEPTED = iap2EndpointEndpoint$default3;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default4 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2IdentificationClient.IDENTIFICATION_REJECTED, "IdentificationRejected", "Identification", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.BIDIRECTIONAL, null, null, 48, null);
        IDENTIFICATION_REJECTED = iap2EndpointEndpoint$default4;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default5 = endpoint$default(iap2Endpoints, 7429, "CancelIdentification", "Identification", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        CANCEL_IDENTIFICATION = iap2EndpointEndpoint$default5;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default6 = endpoint$default(iap2Endpoints, 7430, "IdentificationInformationUpdate", "Identification", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        IDENTIFICATION_INFORMATION_UPDATE = iap2EndpointEndpoint$default6;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default7 = endpoint$default(iap2Endpoints, 43520, "RequestAuthenticationCertificate", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        REQUEST_AUTHENTICATION_CERTIFICATE = iap2EndpointEndpoint$default7;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default8 = endpoint$default(iap2Endpoints, 43521, "AuthenticationCertificate", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "certificate", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.BYTES, true, false, null, 48, null)), 16, null);
        AUTHENTICATION_CERTIFICATE = iap2EndpointEndpoint$default8;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default9 = endpoint$default(iap2Endpoints, 43522, "RequestAuthenticationChallengeResponse", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "challenge", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.BYTES, true, false, null, 48, null)), 16, null);
        REQUEST_AUTHENTICATION_CHALLENGE_RESPONSE = iap2EndpointEndpoint$default9;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default10 = endpoint$default(iap2Endpoints, 43523, "AuthenticationResponse", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "signatureResponse", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.BYTES, true, false, null, 48, null)), 16, null);
        AUTHENTICATION_RESPONSE = iap2EndpointEndpoint$default10;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default11 = endpoint$default(iap2Endpoints, 43524, "AuthenticationFailed", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        AUTHENTICATION_FAILED = iap2EndpointEndpoint$default11;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default12 = endpoint$default(iap2Endpoints, 43525, "AuthenticationSucceeded", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        AUTHENTICATION_SUCCEEDED = iap2EndpointEndpoint$default12;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default13 = endpoint$default(iap2Endpoints, 43526, "AuthenticationCertificateSerial", "AccAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        AUTHENTICATION_CERTIFICATE_SERIAL = iap2EndpointEndpoint$default13;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default14 = endpoint$default(iap2Endpoints, 43536, "RequestDeviceCertificate", "DeviceAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        REQUEST_DEVICE_CERTIFICATE = iap2EndpointEndpoint$default14;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default15 = endpoint$default(iap2Endpoints, 43537, "AuthenticationCertificate", "DeviceAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        DEVICE_AUTHENTICATION_CERTIFICATE = iap2EndpointEndpoint$default15;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default16 = endpoint$default(iap2Endpoints, 43538, "RequestDeviceChallengeResponse", "DeviceAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        REQUEST_DEVICE_CHALLENGE_RESPONSE = iap2EndpointEndpoint$default16;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default17 = endpoint$default(iap2Endpoints, 43539, "AuthenticationResponse", "DeviceAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        DEVICE_AUTHENTICATION_RESPONSE = iap2EndpointEndpoint$default17;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default18 = endpoint$default(iap2Endpoints, 43540, "DeviceAuthenticationFailed", "DeviceAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        DEVICE_AUTHENTICATION_FAILED = iap2EndpointEndpoint$default18;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default19 = endpoint$default(iap2Endpoints, 43541, "DeviceAuthenticationSucceeded", "DeviceAuthentication", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        DEVICE_AUTHENTICATION_SUCCEEDED = iap2EndpointEndpoint$default19;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default20 = endpoint$default(iap2Endpoints, 17152, "CarPlayAvailability", "CarPlayConnectionRequest", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "wired", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "wiredAvailable", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 1, "usbIdentifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 1, "wireless", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "wirelessAvailable", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 1, "bluetoothIdentifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 2, "themeAssets", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "themeAssetsAvailable", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null)), 24, null)}), 16, null);
        CARPLAY_AVAILABILITY = iap2EndpointEndpoint$default20;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default21 = endpoint$default(iap2Endpoints, 17153, "CarPlayStartSession", "CarPlayConnectionRequest", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "wired", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "wiredIP", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, true, null, 40, null), field$default(iap2Endpoints, 1, "reserved", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U32, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 1, "wireless", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "SSID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 1, "passphrase", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 2, "channel", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 3, "wirelessIP", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, true, null, 40, null), field$default(iap2Endpoints, 4, "securityType", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 2, "airPlayPort", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U32, false, false, null, 56, null), field$default(iap2Endpoints, 3, "deviceIdentifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 4, "publicKey", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 5, "sourceVersion", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 6, "SDKVersion", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 7, "clusterAsset", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.GROUP, false, false, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "assetID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 1, "assetVersion", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U32, false, false, null, 56, null)}), 24, null), field$default(iap2Endpoints, 8, "mutualAuth", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null)}), 16, null);
        CARPLAY_START_SESSION = iap2EndpointEndpoint$default21;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default22 = endpoint$default(iap2Endpoints, 17154, "AvailableDigitalCarKeys", "DigitalCarKey_Matching", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        AVAILABLE_DIGITAL_CAR_KEYS = iap2EndpointEndpoint$default22;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default23 = endpoint$default(iap2Endpoints, 17155, "MatchedDigitalCarKeys", "DigitalCarKey_Matching", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        MATCHED_DIGITAL_CAR_KEYS = iap2EndpointEndpoint$default23;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default24 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.REQUEST_WIFI_INFORMATION, "RequestWiFiInformation", "WiFiSharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        REQUEST_WIFI_INFORMATION = iap2EndpointEndpoint$default24;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default25 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.WIFI_INFORMATION, "WiFiInformation", "WiFiSharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "status", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, true, false, null, 48, null), field$default(iap2Endpoints, 1, "securityType", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 2, "SSID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 3, "passphrase", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)}), 16, null);
        WIFI_INFORMATION = iap2EndpointEndpoint$default25;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default26 = endpoint$default(iap2Endpoints, 22274, "RequestAccessoryWiFiConfigurationInformation", "WiFiSharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        REQUEST_ACCESSORY_WIFI_CONFIGURATION = iap2EndpointEndpoint$default26;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default27 = endpoint$default(iap2Endpoints, 22275, "AccessoryWiFiConfigurationInformation", "WiFiSharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "BSSID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.BYTES, false, false, null, 56, null), field$default(iap2Endpoints, 1, "SSID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 2, "passphrase", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 3, "securityType", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 4, "channel", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null)}), 16, null);
        ACCESSORY_WIFI_CONFIGURATION = iap2EndpointEndpoint$default27;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default28 = endpoint$default(iap2Endpoints, 65520, "GPRMCDataStatusValues", "Location", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        GPRMC_DATA_STATUS_VALUES = iap2EndpointEndpoint$default28;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default29 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2LocationMessages.START_LOCATION_INFORMATION, "StartLocationInformation", "Location", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        START_LOCATION_INFORMATION = iap2EndpointEndpoint$default29;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default30 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2LocationMessages.LOCATION_INFORMATION, "LocationInformation", "Location", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "NMEA", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)), 16, null);
        LOCATION_INFORMATION = iap2EndpointEndpoint$default30;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default31 = endpoint$default(iap2Endpoints, com.shilapi.xcertplay.transport.Iap2LocationMessages.STOP_LOCATION_INFORMATION, "StopLocationInformation", "Location", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        STOP_LOCATION_INFORMATION = iap2EndpointEndpoint$default31;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default32 = endpoint$default(iap2Endpoints, 44544, "StartPowerUpdates", "Power", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        START_POWER_UPDATES = iap2EndpointEndpoint$default32;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default33 = endpoint$default(iap2Endpoints, 44545, "PowerUpdate", "Power", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        POWER_UPDATE = iap2EndpointEndpoint$default33;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default34 = endpoint$default(iap2Endpoints, 44546, "StopPowerUpdates", "Power", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        STOP_POWER_UPDATES = iap2EndpointEndpoint$default34;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default35 = endpoint$default(iap2Endpoints, 44547, "PowerSourceUpdate", "Power", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "AvailableCurrentForDevice", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 1, "IsDeviceBatteryCharging", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, false, false, null, 56, null), field$default(iap2Endpoints, 3, "AvailableSiphoningCurrent", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 4, "ReserveCurrent", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U16, false, false, null, 56, null), field$default(iap2Endpoints, 5, "MaxNonSiphoningCurrentExceeded", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.VOID, false, false, null, 56, null)}), 16, null);
        POWER_SOURCE_UPDATE = iap2EndpointEndpoint$default35;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default36 = endpoint$default(iap2Endpoints, 44549, "AccessoryPowerUpdate", "Power", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        ACCESSORY_POWER_UPDATE = iap2EndpointEndpoint$default36;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default37 = endpoint$default(iap2Endpoints, 44550, "AccessoryResetBaseCurrent", "Power", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        ACCESSORY_RESET_BASE_CURRENT = iap2EndpointEndpoint$default37;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default38 = endpoint$default(iap2Endpoints, 20992, "StartRouteGuidanceUpdates", "Navigation", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        START_ROUTE_GUIDANCE_UPDATES = iap2EndpointEndpoint$default38;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default39 = endpoint$default(iap2Endpoints, 20995, "StopRouteGuidanceUpdates", "Navigation", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        STOP_ROUTE_GUIDANCE_UPDATES = iap2EndpointEndpoint$default39;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default40 = endpoint$default(iap2Endpoints, 20480, "StartNowPlayingUpdates", "Now Playing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        START_NOW_PLAYING_UPDATES = iap2EndpointEndpoint$default40;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default41 = endpoint$default(iap2Endpoints, 20482, "StopNowPlayingUpdates", "Now Playing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        STOP_NOW_PLAYING_UPDATES = iap2EndpointEndpoint$default41;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default42 = endpoint$default(iap2Endpoints, 16727, "startCommunicationsUpdatesHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        START_COMMUNICATIONS_UPDATES = iap2EndpointEndpoint$default42;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default43 = endpoint$default(iap2Endpoints, 16724, "startCallStateUpdatesHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        START_CALL_STATE_UPDATES = iap2EndpointEndpoint$default43;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default44 = endpoint$default(iap2Endpoints, 16729, "stopCommunicationsUpdatesHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        STOP_COMMUNICATIONS_UPDATES = iap2EndpointEndpoint$default44;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default45 = endpoint$default(iap2Endpoints, 16726, "stopCallStateUpdatesHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        STOP_CALL_STATE_UPDATES = iap2EndpointEndpoint$default45;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default46 = endpoint$default(iap2Endpoints, 19977, "DeviceInformationUpdate", "DeviceNotifications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "deviceName", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)), 16, null);
        DEVICE_INFORMATION_UPDATE = iap2EndpointEndpoint$default46;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default47 = endpoint$default(iap2Endpoints, 19978, "DeviceLanguageUpdate", "DeviceNotifications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "language", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)), 16, null);
        DEVICE_LANGUAGE_UPDATE = iap2EndpointEndpoint$default47;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default48 = endpoint$default(iap2Endpoints, 19979, "DeviceTimeUpdate", "DeviceNotifications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "secondsSinceReferenceDate", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U64, false, false, null, 56, null), field$default(iap2Endpoints, 1, "timeZoneOffsetMinutes", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.I16, false, false, null, 56, null), field$default(iap2Endpoints, 2, "daylightSavingsOffsetMinutes", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.I8, false, false, null, 56, null)}), 16, null);
        DEVICE_TIME_UPDATE = iap2EndpointEndpoint$default48;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default49 = endpoint$default(iap2Endpoints, 19980, "DeviceUuidUpdate", "DeviceNotifications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "deviceUUID", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)), 16, null);
        DEVICE_UUID_UPDATE = iap2EndpointEndpoint$default49;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default50 = endpoint$default(iap2Endpoints, 19981, "WirelessCarPlayUpdate", "DeviceNotifications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(field$default(iap2Endpoints, 0, "availability", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.U8, true, false, null, 48, null)), 16, null);
        WIRELESS_CARPLAY_UPDATE = iap2EndpointEndpoint$default50;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default51 = endpoint$default(iap2Endpoints, 19982, "DeviceTransportIdentifierNotification", "DeviceNotifications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec[]{field$default(iap2Endpoints, 0, "bluetoothMAC", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null), field$default(iap2Endpoints, 1, "usbTransportIdentifier", com.shilapi.xcertplay.iap2.catalog.Iap2WireType.STRING, false, false, null, 56, null)}), 16, null);
        DEVICE_TRANSPORT_IDENTIFIER = iap2EndpointEndpoint$default51;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default52 = endpoint$default(iap2Endpoints, 59904, "externalAccessory_openEASession", "ExternalAccessory", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        EXTERNAL_ACCESSORY_OPEN_SESSION = iap2EndpointEndpoint$default52;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default53 = endpoint$default(iap2Endpoints, 59905, "externalAccessory_closeEASession", "ExternalAccessory", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        EXTERNAL_ACCESSORY_CLOSE_SESSION = iap2EndpointEndpoint$default53;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default54 = endpoint$default(iap2Endpoints, 59907, "externalaccessory_statusEASessionHandler", "ExternalAccessory", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        EXTERNAL_ACCESSORY_STATUS_SESSION = iap2EndpointEndpoint$default54;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default55 = endpoint$default(iap2Endpoints, 0, "pingHandler", "Test", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        PING = iap2EndpointEndpoint$default55;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default56 = endpoint$default(iap2Endpoints, 1, "userNotificationHandler", "Test", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        USER_NOTIFICATION = iap2EndpointEndpoint$default56;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default57 = endpoint$default(iap2Endpoints, 4, "sendPingAccHandler", "Test", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        SEND_PING_ACC = iap2EndpointEndpoint$default57;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default58 = endpoint$default(iap2Endpoints, 5, "pingAccHandler", "Test", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        PING_ACC = iap2EndpointEndpoint$default58;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default59 = endpoint$default(iap2Endpoints, 55808, "digitalAudio_start", "DigitalAudio", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        DIGITAL_AUDIO_START = iap2EndpointEndpoint$default59;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default60 = endpoint$default(iap2Endpoints, 55809, "DigitalAudioInformationUpdate", "DigitalAudio", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY, null, null, 48, null);
        DIGITAL_AUDIO_INFORMATION_UPDATE = iap2EndpointEndpoint$default60;
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointEndpoint$default61 = endpoint$default(iap2Endpoints, 55810, "digitalAudio_stop", "DigitalAudio", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE, null, null, 48, null);
        DIGITAL_AUDIO_STOP = iap2EndpointEndpoint$default61;
        java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint> listListOf = kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint[]{iap2EndpointEndpoint$default, iap2EndpointEndpoint$default2, iap2EndpointEndpoint$default3, iap2EndpointEndpoint$default4, iap2EndpointEndpoint$default5, iap2EndpointEndpoint$default6, iap2EndpointEndpoint$default7, iap2EndpointEndpoint$default8, iap2EndpointEndpoint$default9, iap2EndpointEndpoint$default10, iap2EndpointEndpoint$default11, iap2EndpointEndpoint$default12, iap2EndpointEndpoint$default13, iap2EndpointEndpoint$default14, iap2EndpointEndpoint$default15, iap2EndpointEndpoint$default16, iap2EndpointEndpoint$default17, iap2EndpointEndpoint$default18, iap2EndpointEndpoint$default19, iap2EndpointEndpoint$default20, iap2EndpointEndpoint$default21, iap2EndpointEndpoint$default22, iap2EndpointEndpoint$default23, iap2EndpointEndpoint$default24, iap2EndpointEndpoint$default25, iap2EndpointEndpoint$default26, iap2EndpointEndpoint$default27, iap2EndpointEndpoint$default28, iap2EndpointEndpoint$default29, iap2EndpointEndpoint$default30, iap2EndpointEndpoint$default31, iap2EndpointEndpoint$default32, iap2EndpointEndpoint$default33, iap2EndpointEndpoint$default34, iap2EndpointEndpoint$default35, iap2EndpointEndpoint$default36, iap2EndpointEndpoint$default37, iap2EndpointEndpoint$default38, iap2EndpointEndpoint$default39, iap2EndpointEndpoint$default40, iap2EndpointEndpoint$default41, iap2EndpointEndpoint$default42, iap2EndpointEndpoint$default43, iap2EndpointEndpoint$default44, iap2EndpointEndpoint$default45, iap2EndpointEndpoint$default46, iap2EndpointEndpoint$default47, iap2EndpointEndpoint$default48, iap2EndpointEndpoint$default49, iap2EndpointEndpoint$default50, iap2EndpointEndpoint$default51, iap2EndpointEndpoint$default52, iap2EndpointEndpoint$default53, iap2EndpointEndpoint$default54, iap2EndpointEndpoint$default55, iap2EndpointEndpoint$default56, iap2EndpointEndpoint$default57, iap2EndpointEndpoint$default58, iap2EndpointEndpoint$default59, iap2EndpointEndpoint$default60, iap2EndpointEndpoint$default61, iap2Endpoints.fpOpRegistryEndpoint(com.shilapi.xcertplay.transport.Iap2VehicleStatus.START_VEHICLE_STATUS_UPDATES, "StartVehicleStatusUpdates", "Vehicle", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(com.shilapi.xcertplay.transport.Iap2VehicleStatus.VEHICLE_STATUS_UPDATE, "VehicleStatusUpdate", "Vehicle", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(com.shilapi.xcertplay.transport.Iap2VehicleStatus.STOP_VEHICLE_STATUS_UPDATES, "StopVehicleStatusUpdates", "Vehicle", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(20481, "NowPlayingUpdate", "Now Playing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(20483, "SetNowPlayingInfo", "Now Playing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19456, "StartMediaLibraryInformation", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19457, "MediaLibraryInformation", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(19458, "StopMediaLibraryInformation", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19459, "StartMediaLibraryUpdates", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19460, "MediaLibraryUpdate", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(19461, "StopMediaLibraryUpdates", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19462, "PlayMediaLibraryCurrentSelection", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19463, "PlayMediaLibraryItems", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19464, "PlayMediaLibraryCollection", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19465, "PlayMediaLibrarySpecial", "Media Library", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(com.shilapi.xcertplay.hud.RouteGuidanceState.ROUTE_GUIDANCE_UPDATE, "RouteGuidanceUpdate", "Navigation", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(com.shilapi.xcertplay.hud.RouteGuidanceState.ROUTE_GUIDANCE_MANEUVER_UPDATE, "RouteGuidanceManeuverUpdate", "Navigation", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(20996, "LaneGuidanceInfoUpdate", "Navigation", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(com.shilapi.xcertplay.hud.CarPlayCallState.CALL_STATE_UPDATE, "CallStateUpdate", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(16728, "CommunicationsUpdate", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(16730, "initiateCallHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16731, "acceptCallHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16732, "endCallHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16733, "swapCallHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16734, "mergeCallHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16735, "holdStatusUpdateHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16736, "muteStatusUpdateHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16737, "sendDTMFHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16752, "startListUpdatesHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(16753, "ListUpdate", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(16754, "stopListUpdatesHandler", "Communications", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19969, "BluetoothComponentInfo", "Bluetooth connection status", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19971, "StartBluetoothConnectionUpdates", "Bluetooth connection status", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(19972, "BluetoothConnectionUpdate", "Bluetooth connection status", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(19973, "StopBluetoothConnectionUpdates", "Bluetooth connection status", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(44288, "appLinks_start", "App links and launch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(44289, "AppLinksUpdate", "App links and launch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(44290, "appLinks_stop", "App links and launch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(44291, "appLinks_requestAppIcons", "App links and launch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(44292, "AppIconResponse", "App links and launch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(59906, "requestAppLaunchHandler", "External Accessory", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(26624, "hid_StartHIDMsgHandler", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(26625, "hid_OutReport", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(26626, "hid_AccessoryHIDReportHandler", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(26627, "hid_StopHIDMsgHandler", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(26628, "hid_GetReport", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(26629, "hid_AccessoryHIDGetReportResponseHandler", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(26631, "hid_ComponentUpdate", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(32256, "usbHostMode_StartUSBHostModeHandler", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(32258, "usbHostMode_StopUSBHostModeHandler", "HID and USB host", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(21504, "assistiveTouch_startAssistiveTouchHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(21505, "assistiveTouch_stopAssistiveTouchHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(21506, "assistiveTouch_startAssistiveTouchUpdateHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(21507, "NotifyStatusUpdate", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(21508, "assistiveTouch_stopAssistiveTouchUpdateHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22017, "voiceOver_moveCursorHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22018, "voiceOver_selectCursorHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22019, "voiceOver_scrollPageHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22022, "voiceOver_speakTextHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22024, "voiceOver_pauseSpeakingHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22025, "voiceOver_resumeSpeakingHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22027, "voiceOver_startInformationHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22028, "VoiceOverInformation", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(22029, "voiceOver_stopInformationHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22030, "voiceOver_updateInformationHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22031, "voiceOver_startCursorInformationHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22032, "VoiceOverCursorInformation", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(22033, "voiceOver_stopCursorInformationHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22034, "VoiceOver_startVoiceOverHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(22035, "VoiceOver_stopVoiceOverHandler", "VoiceOver and AssistiveTouch", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(2816, "oobBtPairing2_startPairing", "BLE and OOB pairing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(2817, "oobBtPairing2_accessoryInfoHandler", "BLE and OOB pairing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(2818, "oobBtPairing2_statusHandler", "BLE and OOB pairing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(2819, "oobBtPairing2_stopPairing", "BLE and OOB pairing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(4314, "destinationSharing_StartDestinationInformation", "Destination sharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(4315, "DestinationInformationUpdate", "Destination sharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(4316, "destinationSharing_StopDestinationInformation", "Destination sharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(4317, "destinationSharing_DestinationInformationStatus", "Destination sharing", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(176, "oobBtPairing_startPairing", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(177, "oobBtPairing_accessoryInfoHandler", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(178, "oobBtPairing_pairingLinkKeyInfo", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(179, "oobBtPairing_completionInfoHandler", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(180, "oobBtPairing_stopPairing", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(3328, "StartRoadObjectDetection", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(3329, "RoadObjectDetectionUpdate", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(3330, "StopRoadObjectDetection", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY), iap2Endpoints.fpOpRegistryEndpoint(45314, "blePairing_accessoryStateUpdateHandler", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(45315, "blePairing_accessoryPairingInfoHandler", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(45317, "blePairing_accessoryPairingDataHandler", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.ACCESSORY_TO_IPHONE), iap2Endpoints.fpOpRegistryEndpoint(45319, "blePairing_stopBLEUpdates", "Other endpoints", com.shilapi.xcertplay.iap2.catalog.Iap2Direction.IPHONE_TO_ACCESSORY)});
        ALL = listListOf;
        java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint> list = listListOf;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (java.lang.Object obj : list) {
            linkedHashMap.put(java.lang.Integer.valueOf(((com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint) obj).getId()), obj);
        }
        byId = linkedHashMap;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchInformation() {
        return IDENTIFICATION_INFORMATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchAccepted() {
        return IDENTIFICATION_ACCEPTED;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchRejected() {
        return IDENTIFICATION_REJECTED;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchIdentification() {
        return CANCEL_IDENTIFICATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatchEx() {
        return IDENTIFICATION_INFORMATION_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchCertificateImpl() {
        return REQUEST_AUTHENTICATION_CERTIFICATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchCertificate() {
        return AUTHENTICATION_CERTIFICATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchRespImpl() {
        return REQUEST_AUTHENTICATION_CHALLENGE_RESPONSE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchResp() {
        return AUTHENTICATION_RESPONSE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchFailed() {
        return AUTHENTICATION_FAILED;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSucceeded() {
        return AUTHENTICATION_SUCCEEDED;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSerial() {
        return AUTHENTICATION_CERTIFICATE_SERIAL;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchCertificateFlow() {
        return REQUEST_DEVICE_CERTIFICATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchCertificateCore() {
        return DEVICE_AUTHENTICATION_CERTIFICATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchRespFlow() {
        return REQUEST_DEVICE_CHALLENGE_RESPONSE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchRespCore() {
        return DEVICE_AUTHENTICATION_RESPONSE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchFailedCore() {
        return DEVICE_AUTHENTICATION_FAILED;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSucceededCore() {
        return DEVICE_AUTHENTICATION_SUCCEEDED;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchAvailability() {
        return CARPLAY_AVAILABILITY;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSess() {
        return CARPLAY_START_SESSION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchKeys() {
        return AVAILABLE_DIGITAL_CAR_KEYS;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchKeysCore() {
        return MATCHED_DIGITAL_CAR_KEYS;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchInformationImpl() {
        return REQUEST_WIFI_INFORMATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchInformationAlt() {
        return WIFI_INFORMATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSpecCore() {
        return REQUEST_ACCESSORY_WIFI_CONFIGURATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSpec() {
        return ACCESSORY_WIFI_CONFIGURATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchValues() {
        return GPRMC_DATA_STATUS_VALUES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchInformationFlow() {
        return START_LOCATION_INFORMATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchInformationCore() {
        return LOCATION_INFORMATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchInformationStep() {
        return STOP_LOCATION_INFORMATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdatesFlow() {
        return START_POWER_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatch3() {
        return POWER_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdates3() {
        return STOP_POWER_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatch2() {
        return POWER_SOURCE_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatch() {
        return ACCESSORY_POWER_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchActive() {
        return ACCESSORY_RESET_BASE_CURRENT;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdatesStep() {
        return START_ROUTE_GUIDANCE_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdates4() {
        return STOP_ROUTE_GUIDANCE_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdatesImpl() {
        return START_NOW_PLAYING_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdates2() {
        return STOP_NOW_PLAYING_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdatesCore() {
        return START_COMMUNICATIONS_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdates() {
        return START_CALL_STATE_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdatesEx() {
        return STOP_COMMUNICATIONS_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchUpdatesAlt() {
        return STOP_CALL_STATE_UPDATES;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatchCore() {
        return DEVICE_INFORMATION_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatchImpl() {
        return DEVICE_LANGUAGE_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatchFlow() {
        return DEVICE_TIME_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatchStep() {
        return DEVICE_UUID_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatch4() {
        return WIRELESS_CARPLAY_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchIdentifier() {
        return DEVICE_TRANSPORT_IDENTIFIER;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSessImpl() {
        return EXTERNAL_ACCESSORY_OPEN_SESSION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSessCore() {
        return EXTERNAL_ACCESSORY_CLOSE_SESSION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchSessFlow() {
        return EXTERNAL_ACCESSORY_STATUS_SESSION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPing() {
        return PING;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchAlert() {
        return USER_NOTIFICATION;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchAccCore() {
        return SEND_PING_ACC;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchAcc() {
        return PING_ACC;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchLaunch() {
        return DIGITAL_AUDIO_START;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchPatchAlt() {
        return DIGITAL_AUDIO_INFORMATION_UPDATE;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpFetchHalt() {
        return DIGITAL_AUDIO_STOP;
    }

    public final java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint> fpFetchEvery() {
        return ALL;
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpByUid(int i) {
        return byId.get(java.lang.Integer.valueOf(i));
    }

    public final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint require(int id) {
        com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint iap2EndpointFpByUid = fpByUid(id);
        if (iap2EndpointFpByUid != null) {
            return iap2EndpointFpByUid;
        }
        java.lang.String string = java.lang.Integer.toString(id, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        throw new java.lang.IllegalArgumentException("Unknown iAP2 endpoint 0x" + kotlin.text.StringsKt.padStart(string, 4, '0'));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint endpoint$default(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints iap2Endpoints, int i, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.iap2.catalog.Iap2Direction iap2Direction, com.shilapi.xcertplay.iap2.catalog.Iap2Confidence iap2Confidence, java.util.List list, int i2, java.lang.Object obj) {
        if ((i2 & 16) != 0) {
            iap2Confidence = com.shilapi.xcertplay.iap2.catalog.Iap2Confidence.HIGH;
        }
        com.shilapi.xcertplay.iap2.catalog.Iap2Confidence iap2Confidence2 = iap2Confidence;
        if ((i2 & 32) != 0) {
            list = kotlin.collections.CollectionsKt.emptyList();
        }
        return iap2Endpoints.endpoint(i, str, str2, iap2Direction, iap2Confidence2, list);
    }

    private final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint endpoint(int id, java.lang.String name, java.lang.String feature, com.shilapi.xcertplay.iap2.catalog.Iap2Direction direction, com.shilapi.xcertplay.iap2.catalog.Iap2Confidence confidence, java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> fields) {
        return new com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint(id, name, feature, direction, confidence, fields);
    }

    private final com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint fpOpRegistryEndpoint(int i, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.iap2.catalog.Iap2Direction iap2Direction) {
        return new com.shilapi.xcertplay.iap2.catalog.Iap2Endpoint(i, str, str2, iap2Direction, null, kotlin.collections.CollectionsKt.emptyList(), 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec field$default(com.shilapi.xcertplay.iap2.catalog.Iap2Endpoints iap2Endpoints, int i, java.lang.String str, com.shilapi.xcertplay.iap2.catalog.Iap2WireType iap2WireType, boolean z, boolean z2, java.util.List list, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        if ((i2 & 32) != 0) {
            list = kotlin.collections.CollectionsKt.emptyList();
        }
        return iap2Endpoints.field(i, str, iap2WireType, z, z2, list);
    }

    private final com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec field(int id, java.lang.String name, com.shilapi.xcertplay.iap2.catalog.Iap2WireType type, boolean required, boolean repeatable, java.util.List<com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec> children) {
        return new com.shilapi.xcertplay.iap2.catalog.Iap2FieldSpec(id, name, type, required, repeatable, children);
    }
}
