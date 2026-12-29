package com.zcplay.plugin.sdk;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EncryptedExtensionVault.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u000389:B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u001e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fJ0\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\u0005J&\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fJ8\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020$J9\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u00052\u001a\b\u0002\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020&0*H\u0000¢\u0006\u0002\b+J\u0018\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH\u0002J2\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\b\b\u0002\u0010#\u001a\u00020$J\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010/\u001a\u000200J\u0016\u00101\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\fJ\u0016\u00102\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\fJ\u0016\u00103\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\fJ\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\f052\u0006\u0010 \u001a\u00020\u001fJ \u00106\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH\u0002J\u0010\u00107\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/zcplay/plugin/sdk/EncryptedExtensionVault;", "", "<init>", "()V", "SERVER_ENVELOPE_MAGIC", "", "LOCAL_VAULT_MAGIC", "ENVELOPE_HEADER_LEN", "", "GCM_TAG_BITS", "NONCE_LEN", "KEYSTORE_PROVIDER", "", "VAULT_KEY_ALIAS", "VAULT_SUBDIR", "loadKey", "Ljavax/crypto/SecretKey;", "alias", "isServerEnvelope", "", "bytes", "deriveTransportAesKey", "transportSeedBytes", "extensionId", "deviceId", "wrapServerEnvelope", "rawZkModBytes", "nonce", "unwrapServerEnvelope", "envelopeBytes", "sealToVault", "Ljava/io/File;", "vaultRootDir", "packageName", "deviceFingerprint", "keyProvider", "Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$VaultKeyProvider;", "writeSealedFile", "", "target", "ciphertext", "replace", "Lkotlin/Function2;", "writeSealedFile$plugin_sdk", "replaceVaultFile", "tmp", "openFromVault", "context", "Landroid/content/Context;", "vaultFile", "hasVaultEntry", "removeVaultEntry", "listSealedExtensionIds", "", "buildLocalVaultAad", "sanitizeExtensionFileName", "VaultKeyProvider", "AndroidKeyStoreVaultKeyProvider", "TrialKey", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EncryptedExtensionVault {
    private static final int ENVELOPE_HEADER_LEN = 18;
    private static final int GCM_TAG_BITS = 128;
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private static final int NONCE_LEN = 12;
    private static final String VAULT_KEY_ALIAS = "zcplay_ext_vault_aes256_v1";
    private static final String VAULT_SUBDIR = "zcplay_ext_vault";
    public static final EncryptedExtensionVault INSTANCE = new EncryptedExtensionVault();
    private static final byte[] SERVER_ENVELOPE_MAGIC = {90, 75, 69, 49};
    private static final byte[] LOCAL_VAULT_MAGIC = {90, 75, 86, 49};

    /* JADX INFO: compiled from: EncryptedExtensionVault.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$VaultKeyProvider;", "", "getOrCreateAesKey", "Ljavax/crypto/SecretKey;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface VaultKeyProvider {
        SecretKey getOrCreateAesKey();
    }

    private EncryptedExtensionVault() {
    }

    /* JADX INFO: compiled from: EncryptedExtensionVault.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$AndroidKeyStoreVaultKeyProvider;", "Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$VaultKeyProvider;", "<init>", "()V", "getOrCreateAesKey", "Ljavax/crypto/SecretKey;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AndroidKeyStoreVaultKeyProvider implements VaultKeyProvider {
        public static final AndroidKeyStoreVaultKeyProvider INSTANCE = new AndroidKeyStoreVaultKeyProvider();

        private AndroidKeyStoreVaultKeyProvider() {
        }

        @Override // com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider
        public synchronized SecretKey getOrCreateAesKey() {
            return EncryptedExtensionVault.INSTANCE.loadKey(EncryptedExtensionVault.VAULT_KEY_ALIAS);
        }
    }

    /* JADX INFO: compiled from: EncryptedExtensionVault.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$TrialKey;", "Lcom/zcplay/plugin/sdk/EncryptedExtensionVault$VaultKeyProvider;", TtmlNode.ATTR_ID, "", "<init>", "(Ljava/lang/String;)V", "alias", "getOrCreateAesKey", "Ljavax/crypto/SecretKey;", "destroy", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrialKey implements VaultKeyProvider {
        private final String alias;

        public TrialKey(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.alias = "zcplay_trial_v1_" + EncryptedExtensionVault.INSTANCE.sanitizeExtensionFileName(id);
        }

        @Override // com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider
        public SecretKey getOrCreateAesKey() {
            return EncryptedExtensionVault.INSTANCE.loadKey(this.alias);
        }

        public final void destroy() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            KeyStore keyStore = KeyStore.getInstance(EncryptedExtensionVault.KEYSTORE_PROVIDER);
            keyStore.load(null);
            if (keyStore.containsAlias(this.alias)) {
                keyStore.deleteEntry(this.alias);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized SecretKey loadKey(String alias) {
        KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
        keyStore.load(null);
        Key key = keyStore.getKey(alias, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", KEYSTORE_PROVIDER);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(alias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setRandomizedEncryptionRequired(true).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }

    public final boolean isServerEnvelope(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length > 34) {
            byte b = bytes[0];
            byte[] bArr = SERVER_ENVELOPE_MAGIC;
            if (b == bArr[0] && bytes[1] == bArr[1] && bytes[2] == bArr[2] && bytes[3] == bArr[3]) {
                return true;
            }
        }
        return false;
    }

    public final SecretKey deriveTransportAesKey(byte[] transportSeedBytes, String extensionId, String deviceId) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(transportSeedBytes, "transportSeedBytes");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(transportSeedBytes, "HmacSHA256"));
        byte[] bytes = ("ZKE1|" + extensionId + "|" + deviceId).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new SecretKeySpec(mac.doFinal(bytes), "AES");
    }

    public static /* synthetic */ byte[] wrapServerEnvelope$default(EncryptedExtensionVault encryptedExtensionVault, byte[] bArr, byte[] bArr2, String str, String str2, byte[] bArr3, int i, Object obj) {
        if ((i & 16) != 0) {
            bArr3 = new byte[12];
            new SecureRandom().nextBytes(bArr3);
        }
        return encryptedExtensionVault.wrapServerEnvelope(bArr, bArr2, str, str2, bArr3);
    }

    public final byte[] wrapServerEnvelope(byte[] rawZkModBytes, byte[] transportSeedBytes, String extensionId, String deviceId, byte[] nonce) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(rawZkModBytes, "rawZkModBytes");
        Intrinsics.checkNotNullParameter(transportSeedBytes, "transportSeedBytes");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        if (nonce.length != 12) {
            throw new IllegalArgumentException("GCM nonce must be 12 bytes".toString());
        }
        SecretKey secretKeyDeriveTransportAesKey = deriveTransportAesKey(transportSeedBytes, extensionId, deviceId);
        byte[] bytes = ("ZKE1|" + extensionId + "|" + deviceId).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeyDeriveTransportAesKey, new GCMParameterSpec(128, nonce));
        cipher.updateAAD(bytes);
        byte[] bArrDoFinal = cipher.doFinal(rawZkModBytes);
        byte[] bArr = new byte[bArrDoFinal.length + 18];
        System.arraycopy(SERVER_ENVELOPE_MAGIC, 0, bArr, 0, 4);
        bArr[4] = 1;
        bArr[5] = 0;
        System.arraycopy(nonce, 0, bArr, 6, 12);
        System.arraycopy(bArrDoFinal, 0, bArr, 18, bArrDoFinal.length);
        return bArr;
    }

    public final byte[] unwrapServerEnvelope(byte[] envelopeBytes, byte[] transportSeedBytes, String extensionId, String deviceId) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(envelopeBytes, "envelopeBytes");
        Intrinsics.checkNotNullParameter(transportSeedBytes, "transportSeedBytes");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        if (!isServerEnvelope(envelopeBytes)) {
            throw new IllegalArgumentException("Invalid ZKE1 envelope header".toString());
        }
        byte b = envelopeBytes[4];
        if (b != 1) {
            throw new IllegalArgumentException(("Unsupported ZKE1 version " + ((int) b)).toString());
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(envelopeBytes, 6, 18);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(envelopeBytes, 18, envelopeBytes.length);
        SecretKey secretKeyDeriveTransportAesKey = deriveTransportAesKey(transportSeedBytes, extensionId, deviceId);
        byte[] bytes = ("ZKE1|" + extensionId + "|" + deviceId).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeyDeriveTransportAesKey, new GCMParameterSpec(128, bArrCopyOfRange));
        cipher.updateAAD(bytes);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public static /* synthetic */ File sealToVault$default(EncryptedExtensionVault encryptedExtensionVault, File file, String str, String str2, String str3, byte[] bArr, VaultKeyProvider vaultKeyProvider, int i, Object obj) {
        if ((i & 32) != 0) {
            vaultKeyProvider = AndroidKeyStoreVaultKeyProvider.INSTANCE;
        }
        return encryptedExtensionVault.sealToVault(file, str, str2, str3, bArr, vaultKeyProvider);
    }

    public final File sealToVault(File vaultRootDir, String packageName, String extensionId, String deviceFingerprint, byte[] rawZkModBytes, VaultKeyProvider keyProvider) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        Intrinsics.checkNotNullParameter(vaultRootDir, "vaultRootDir");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(deviceFingerprint, "deviceFingerprint");
        Intrinsics.checkNotNullParameter(rawZkModBytes, "rawZkModBytes");
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        vaultRootDir.mkdirs();
        SecretKey orCreateAesKey = keyProvider.getOrCreateAesKey();
        byte[] bArrBuildLocalVaultAad = buildLocalVaultAad(packageName, extensionId, deviceFingerprint);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, orCreateAesKey);
        cipher.updateAAD(bArrBuildLocalVaultAad);
        byte[] iv = cipher.getIV();
        if (iv == null || iv.length != 12) {
            throw new IllegalArgumentException("Unexpected GCM IV length".toString());
        }
        byte[] bArrDoFinal = cipher.doFinal(rawZkModBytes);
        byte[] bArr = new byte[bArrDoFinal.length + 18];
        System.arraycopy(LOCAL_VAULT_MAGIC, 0, bArr, 0, 4);
        bArr[4] = 1;
        bArr[5] = 0;
        System.arraycopy(iv, 0, bArr, 6, 12);
        System.arraycopy(bArrDoFinal, 0, bArr, 18, bArrDoFinal.length);
        File fileVaultFile = vaultFile(vaultRootDir, extensionId);
        writeSealedFile$plugin_sdk$default(this, fileVaultFile, bArr, null, 4, null);
        return fileVaultFile;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void writeSealedFile$plugin_sdk$default(EncryptedExtensionVault encryptedExtensionVault, File file, byte[] bArr, Function2 function2, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            function2 = new EncryptedExtensionVault$writeSealedFile$1(encryptedExtensionVault);
        }
        encryptedExtensionVault.writeSealedFile$plugin_sdk(file, bArr, function2);
    }

    public final void writeSealedFile$plugin_sdk(File target, byte[] ciphertext, Function2<? super File, ? super File, Unit> replace) throws IOException {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
        Intrinsics.checkNotNullParameter(replace, "replace");
        File fileCreateTempFile = File.createTempFile("vault-", ".tmp", target.getParentFile());
        try {
            Intrinsics.checkNotNull(fileCreateTempFile);
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                fileOutputStream2.write(ciphertext);
                fileOutputStream2.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                replace.invoke(fileCreateTempFile, target);
                if (fileCreateTempFile.exists()) {
                    fileCreateTempFile.delete();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (fileCreateTempFile.exists()) {
                fileCreateTempFile.delete();
            }
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void replaceVaultFile(File tmp, File target) throws IOException {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Files.move(tmp.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException unused) {
                Files.move(tmp.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } else {
            if (tmp.renameTo(target)) {
                return;
            }
            if (target.exists()) {
                target.delete();
            }
            if (!tmp.renameTo(target)) {
                throw new IllegalStateException(("Failed to atomically commit vault file " + target).toString());
            }
        }
    }

    public static /* synthetic */ byte[] openFromVault$default(EncryptedExtensionVault encryptedExtensionVault, File file, String str, String str2, String str3, VaultKeyProvider vaultKeyProvider, int i, Object obj) {
        if ((i & 16) != 0) {
            vaultKeyProvider = AndroidKeyStoreVaultKeyProvider.INSTANCE;
        }
        return encryptedExtensionVault.openFromVault(file, str, str2, str3, vaultKeyProvider);
    }

    public final byte[] openFromVault(File vaultRootDir, String packageName, String extensionId, String deviceFingerprint, VaultKeyProvider keyProvider) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(vaultRootDir, "vaultRootDir");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        Intrinsics.checkNotNullParameter(deviceFingerprint, "deviceFingerprint");
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        File fileVaultFile = vaultFile(vaultRootDir, extensionId);
        if (!fileVaultFile.isFile() || fileVaultFile.length() <= 34) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            EncryptedExtensionVault encryptedExtensionVault = this;
            byte[] bytes = FilesKt.readBytes(fileVaultFile);
            byte b = bytes[0];
            byte[] bArr = LOCAL_VAULT_MAGIC;
            if (b == bArr[0] && bytes[1] == bArr[1] && bytes[2] == bArr[2] && bytes[3] == bArr[3]) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bytes, 6, 18);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bytes, 18, bytes.length);
                SecretKey orCreateAesKey = keyProvider.getOrCreateAesKey();
                byte[] bArrBuildLocalVaultAad = buildLocalVaultAad(packageName, extensionId, deviceFingerprint);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, orCreateAesKey, new GCMParameterSpec(128, bArrCopyOfRange));
                cipher.updateAAD(bArrBuildLocalVaultAad);
                objM511constructorimpl = Result.m511constructorimpl(cipher.doFinal(bArrCopyOfRange2));
                return (byte[]) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final File vaultRootDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getNoBackupFilesDir(), VAULT_SUBDIR);
    }

    public final File vaultFile(File vaultRootDir, String extensionId) {
        Intrinsics.checkNotNullParameter(vaultRootDir, "vaultRootDir");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        return new File(vaultRootDir, sanitizeExtensionFileName(extensionId) + ".zke");
    }

    public final boolean hasVaultEntry(File vaultRootDir, String extensionId) {
        Intrinsics.checkNotNullParameter(vaultRootDir, "vaultRootDir");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        File fileVaultFile = vaultFile(vaultRootDir, extensionId);
        return fileVaultFile.isFile() && fileVaultFile.length() > 34;
    }

    public final boolean removeVaultEntry(File vaultRootDir, String extensionId) {
        Intrinsics.checkNotNullParameter(vaultRootDir, "vaultRootDir");
        Intrinsics.checkNotNullParameter(extensionId, "extensionId");
        File fileVaultFile = vaultFile(vaultRootDir, extensionId);
        return !fileVaultFile.exists() || fileVaultFile.delete();
    }

    public final List<String> listSealedExtensionIds(File vaultRootDir) {
        Intrinsics.checkNotNullParameter(vaultRootDir, "vaultRootDir");
        if (!vaultRootDir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = vaultRootDir.listFiles();
        List<String> listSorted = null;
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.endsWith$default(name, ".zke", false, 2, (Object) null)) {
                        arrayList.add(file);
                    }
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String name2 = ((File) it.next()).getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                arrayList3.add(StringsKt.removeSuffix(name2, (CharSequence) ".zke"));
            }
            listSorted = CollectionsKt.sorted(arrayList3);
        }
        return listSorted == null ? CollectionsKt.emptyList() : listSorted;
    }

    private final byte[] buildLocalVaultAad(String packageName, String extensionId, String deviceFingerprint) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = ("ZKV1|" + packageName + "|" + extensionId + "|" + deviceFingerprint).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return bArrDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String sanitizeExtensionFileName(String extensionId) {
        return new Regex("[^a-zA-Z0-9._-]").replace(StringsKt.trim((CharSequence) extensionId).toString(), "_");
    }
}
