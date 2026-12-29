package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016BU\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\nHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003J\t\u00106\u001a\u00020\u0010HÆ\u0003J\t\u00107\u001a\u00020\u0013HÆ\u0003J\t\u00108\u001a\u00020\u0010HÆ\u0003J\u0097\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0010HÆ\u0001J\u0013\u0010:\u001a\u00020\u00102\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\nHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0014\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&¨\u0006>"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "modelIdentifier", "manufacturer", "serialNumber", "firmwareVersion", "hardwareVersion", "carPlayUsbInterfaceNumber", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "language", "externalAccessoryProtocol", "wireless", "Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification;", "locationInformationEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "vehicleStatusEnabled", "chargingConnectors", "Lcom/shilapi/xcertplay/transport/EvChargingConnectors;", "vehicleSpeedEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification;ZZLcom/shilapi/xcertplay/transport/EvChargingConnectors;Z)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getModelIdentifier", "getManufacturer", "getSerialNumber", "getFirmwareVersion", "getHardwareVersion", "getCarPlayUsbInterfaceNumber", "()I", "getLanguage", "getExternalAccessoryProtocol", "getWireless", "()Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification;", "getLocationInformationEnabled", "()Z", "getVehicleStatusEnabled", "getChargingConnectors", "()Lcom/shilapi/xcertplay/transport/EvChargingConnectors;", "getVehicleSpeedEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2IdentificationConfig {
    private final int carPlayUsbInterfaceNumber;
    private final com.shilapi.xcertplay.transport.EvChargingConnectors chargingConnectors;
    private final java.lang.String externalAccessoryProtocol;
    private final java.lang.String firmwareVersion;
    private final java.lang.String hardwareVersion;
    private final java.lang.String language;
    private final boolean locationInformationEnabled;
    private final java.lang.String manufacturer;
    private final java.lang.String modelIdentifier;
    private final java.lang.String name;
    private final java.lang.String serialNumber;
    private final boolean vehicleSpeedEnabled;
    private final boolean vehicleStatusEnabled;
    private final com.shilapi.xcertplay.transport.Iap2WirelessIdentification wireless;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2WirelessIdentification getWireless() {
        return this.wireless;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getLocationInformationEnabled() {
        return this.locationInformationEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getVehicleStatusEnabled() {
        return this.vehicleStatusEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final com.shilapi.xcertplay.transport.EvChargingConnectors getChargingConnectors() {
        return this.chargingConnectors;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getVehicleSpeedEnabled() {
        return this.vehicleSpeedEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getModelIdentifier() {
        return this.modelIdentifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getSerialNumber() {
        return this.serialNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.String getHardwareVersion() {
        return this.hardwareVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCarPlayUsbInterfaceNumber() {
        return this.carPlayUsbInterfaceNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final java.lang.String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final java.lang.String getExternalAccessoryProtocol() {
        return this.externalAccessoryProtocol;
    }

    public final com.shilapi.xcertplay.transport.Iap2IdentificationConfig copy(java.lang.String name, java.lang.String modelIdentifier, java.lang.String manufacturer, java.lang.String serialNumber, java.lang.String firmwareVersion, java.lang.String hardwareVersion, int carPlayUsbInterfaceNumber, java.lang.String language, java.lang.String externalAccessoryProtocol, com.shilapi.xcertplay.transport.Iap2WirelessIdentification wireless, boolean locationInformationEnabled, boolean vehicleStatusEnabled, com.shilapi.xcertplay.transport.EvChargingConnectors chargingConnectors, boolean vehicleSpeedEnabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelIdentifier, "modelIdentifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firmwareVersion, "firmwareVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(language, "language");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(externalAccessoryProtocol, "externalAccessoryProtocol");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chargingConnectors, "chargingConnectors");
        return new com.shilapi.xcertplay.transport.Iap2IdentificationConfig(name, modelIdentifier, manufacturer, serialNumber, firmwareVersion, hardwareVersion, carPlayUsbInterfaceNumber, language, externalAccessoryProtocol, wireless, locationInformationEnabled, vehicleStatusEnabled, chargingConnectors, vehicleSpeedEnabled);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.Iap2IdentificationConfig)) {
            return false;
        }
        com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfig = (com.shilapi.xcertplay.transport.Iap2IdentificationConfig) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.name, iap2IdentificationConfig.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.modelIdentifier, iap2IdentificationConfig.modelIdentifier) && kotlin.jvm.internal.Intrinsics.areEqual(this.manufacturer, iap2IdentificationConfig.manufacturer) && kotlin.jvm.internal.Intrinsics.areEqual(this.serialNumber, iap2IdentificationConfig.serialNumber) && kotlin.jvm.internal.Intrinsics.areEqual(this.firmwareVersion, iap2IdentificationConfig.firmwareVersion) && kotlin.jvm.internal.Intrinsics.areEqual(this.hardwareVersion, iap2IdentificationConfig.hardwareVersion) && this.carPlayUsbInterfaceNumber == iap2IdentificationConfig.carPlayUsbInterfaceNumber && kotlin.jvm.internal.Intrinsics.areEqual(this.language, iap2IdentificationConfig.language) && kotlin.jvm.internal.Intrinsics.areEqual(this.externalAccessoryProtocol, iap2IdentificationConfig.externalAccessoryProtocol) && kotlin.jvm.internal.Intrinsics.areEqual(this.wireless, iap2IdentificationConfig.wireless) && this.locationInformationEnabled == iap2IdentificationConfig.locationInformationEnabled && this.vehicleStatusEnabled == iap2IdentificationConfig.vehicleStatusEnabled && this.chargingConnectors == iap2IdentificationConfig.chargingConnectors && this.vehicleSpeedEnabled == iap2IdentificationConfig.vehicleSpeedEnabled;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.name.hashCode() * 31) + this.modelIdentifier.hashCode()) * 31) + this.manufacturer.hashCode()) * 31) + this.serialNumber.hashCode()) * 31) + this.firmwareVersion.hashCode()) * 31) + this.hardwareVersion.hashCode()) * 31) + java.lang.Integer.hashCode(this.carPlayUsbInterfaceNumber)) * 31) + this.language.hashCode()) * 31) + this.externalAccessoryProtocol.hashCode()) * 31;
        com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification = this.wireless;
        return ((((((((iHashCode + (iap2WirelessIdentification == null ? 0 : iap2WirelessIdentification.hashCode())) * 31) + java.lang.Boolean.hashCode(this.locationInformationEnabled)) * 31) + java.lang.Boolean.hashCode(this.vehicleStatusEnabled)) * 31) + this.chargingConnectors.hashCode()) * 31) + java.lang.Boolean.hashCode(this.vehicleSpeedEnabled);
    }

    public java.lang.String toString() {
        return "Iap2IdentificationConfig(name=" + this.name + ", modelIdentifier=" + this.modelIdentifier + ", manufacturer=" + this.manufacturer + ", serialNumber=" + this.serialNumber + ", firmwareVersion=" + this.firmwareVersion + ", hardwareVersion=" + this.hardwareVersion + ", carPlayUsbInterfaceNumber=" + this.carPlayUsbInterfaceNumber + ", language=" + this.language + ", externalAccessoryProtocol=" + this.externalAccessoryProtocol + ", wireless=" + this.wireless + ", locationInformationEnabled=" + this.locationInformationEnabled + ", vehicleStatusEnabled=" + this.vehicleStatusEnabled + ", chargingConnectors=" + this.chargingConnectors + ", vehicleSpeedEnabled=" + this.vehicleSpeedEnabled + ")";
    }

    public Iap2IdentificationConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i, java.lang.String str7, java.lang.String str8, com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification, boolean z, boolean z2, com.shilapi.xcertplay.transport.EvChargingConnectors evChargingConnectors, boolean z3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "modelIdentifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "manufacturer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "serialNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "firmwareVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "hardwareVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "language");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str8, "externalAccessoryProtocol");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(evChargingConnectors, "chargingConnectors");
        this.name = str;
        this.modelIdentifier = str2;
        this.manufacturer = str3;
        this.serialNumber = str4;
        this.firmwareVersion = str5;
        this.hardwareVersion = str6;
        this.carPlayUsbInterfaceNumber = i;
        this.language = str7;
        this.externalAccessoryProtocol = str8;
        this.wireless = iap2WirelessIdentification;
        this.locationInformationEnabled = z;
        this.vehicleStatusEnabled = z2;
        this.chargingConnectors = evChargingConnectors;
        this.vehicleSpeedEnabled = z3;
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{str, str2, str3, str4, str5, str6}).iterator();
        while (it.hasNext()) {
            if (kotlin.text.StringsKt.isBlank((java.lang.String) it.next())) {
                throw new java.lang.IllegalArgumentException("Identification identity strings must not be blank".toString());
            }
        }
        if (kotlin.text.StringsKt.isBlank(this.language)) {
            throw new java.lang.IllegalArgumentException("Identification language must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(this.externalAccessoryProtocol)) {
            throw new java.lang.IllegalArgumentException("External accessory protocol must not be blank".toString());
        }
        java.util.Iterator it2 = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{this.name, this.modelIdentifier, this.manufacturer, this.serialNumber, this.firmwareVersion, this.hardwareVersion, this.language, this.externalAccessoryProtocol}).iterator();
        while (it2.hasNext()) {
            if (kotlin.text.StringsKt.contains$default((java.lang.String) it2.next(), (char) 0, false, 2, (java.lang.Object) null)) {
                throw new java.lang.IllegalArgumentException("NUL-terminated identification strings must not contain U+0000".toString());
            }
        }
        int i2 = this.carPlayUsbInterfaceNumber;
        if (i2 < 0 || i2 >= 256) {
            throw new java.lang.IllegalArgumentException("carPlayUsbInterfaceNumber must be in 0..255".toString());
        }
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.lang.String fpFetchModelIdentifier() {
        return this.modelIdentifier;
    }

    public final java.lang.String getManufacturer() {
        return this.manufacturer;
    }

    public final java.lang.String getSerialNumber() {
        return this.serialNumber;
    }

    public final java.lang.String fpFetchFirmwareRev() {
        return this.firmwareVersion;
    }

    public final java.lang.String fpFetchHardwareRev() {
        return this.hardwareVersion;
    }

    public final int fpFetchAutoStreamBusInterfaceNumber() {
        return this.carPlayUsbInterfaceNumber;
    }

    public /* synthetic */ Iap2IdentificationConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i, java.lang.String str7, java.lang.String str8, com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification, boolean z, boolean z2, com.shilapi.xcertplay.transport.EvChargingConnectors evChargingConnectors, boolean z3, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, i, (i2 & 128) != 0 ? com.shilapi.xcertplay.AppLocale.ENGLISH : str7, (i2 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? "com.shilapi.xcertplay" : str8, (i2 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : iap2WirelessIdentification, (i2 & 1024) != 0 ? false : z, (i2 & 2048) != 0 ? false : z2, (i2 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? com.shilapi.xcertplay.transport.EvChargingConnectors.CCS2_TYPE2 : evChargingConnectors, (i2 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? false : z3);
    }

    public final java.lang.String getLanguage() {
        return this.language;
    }

    public final java.lang.String fpFetchOuterAccessoryProtocol() {
        return this.externalAccessoryProtocol;
    }

    public final com.shilapi.xcertplay.transport.Iap2WirelessIdentification fpFetchRadio() {
        return this.wireless;
    }

    public final boolean fpFetchGeoInformationEnabled() {
        return this.locationInformationEnabled;
    }

    public final boolean fpFetchCarStateEnabled() {
        return this.vehicleStatusEnabled;
    }

    public final com.shilapi.xcertplay.transport.EvChargingConnectors fpFetchChargingConnectors() {
        return this.chargingConnectors;
    }

    public final boolean fpFetchCarVelEnabled() {
        return this.vehicleSpeedEnabled;
    }

    public /* synthetic */ Iap2IdentificationConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification, java.lang.String str7, java.lang.String str8, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, iap2WirelessIdentification, (i & 128) != 0 ? com.shilapi.xcertplay.AppLocale.ENGLISH : str7, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? "com.shilapi.xcertplay" : str8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Iap2IdentificationConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, com.shilapi.xcertplay.transport.Iap2WirelessIdentification iap2WirelessIdentification, java.lang.String str7, java.lang.String str8) {
        this(str, str2, str3, str4, str5, str6, 0, str7, str8, iap2WirelessIdentification, false, false, null, false, 15360, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "modelIdentifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "manufacturer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "serialNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "firmwareVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "hardwareVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessIdentification, "wireless");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "language");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str8, "externalAccessoryProtocol");
    }
}
