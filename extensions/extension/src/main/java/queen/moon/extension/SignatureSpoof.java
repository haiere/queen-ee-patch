package queen.moon.extension;

import android.content.pm.Signature;

public class SignatureSpoof {
    private static Signature[] originalSignatures;

    public static Signature[] getOriginalSignature() {
        // Return spoofed signature or null to bypass
        return originalSignatures;
    }

    public static void setOriginalSignature(Signature[] sigs) {
        originalSignatures = sigs;
    }
}
