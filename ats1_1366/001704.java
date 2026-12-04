package com.example.pqc;

import javax.net.ssl.SSLParameters;

public class NamedGroupsArray {
    private static final String CLASSICAL = "secp256r1";
    private static final String HYBRID = "X25519MLKEM768";

    void configure(SSLParameters params, String group, String[] groups) {
        // Given a literal classical-only array, when setting named groups, then report it.
        // {must_match}
        params.setNamedGroups(new String[] {"x25519", "secp256r1"});
        // {must_match}
        params.setNamedGroups(new String[] {"ffdhe2048"});
        // {must_match}
        params.setNamedGroups(new String[] {
            "x25519",
            "secp384r1",
        });

        // {must_match}
        params.setNamedGroups(new java.lang.String[] {"x25519", "secp256r1"});
        // {must_match}
        params.setNamedGroups(new String[] {"x25519" /* preferred */, "secp256r1"});

        // Given comments mentioning ML-KEM, when all actual groups are classical, then report it.
        // {must_match}
        params.setNamedGroups(new String[] {"x25519", /* TODO: add MLKEM */ "secp256r1"});
        // {must_match}
        params.setNamedGroups(new String[] {
            "x25519", // preferred classical group
            "secp256r1"
        });

        // Given any hybrid group, when setting named groups, then do not report it.
        // {must_not_match}
        params.setNamedGroups(new String[] {"X25519MLKEM768", "x25519"});
        // {must_not_match}
        params.setNamedGroups(new String[] {"x25519", "SecP256r1MLKEM768"});
        // {must_not_match}
        params.setNamedGroups(new String[] {"x25519", "secp384r1mLkEm1024", "secp256r1"});
        // {must_not_match}
        params.setNamedGroups(new String[] {HYBRID, "x25519"});

        // {must_not_match}
        params.setNamedGroups(new String[] {"x25519", /* hybrid */ "X25519MLKEM768", /* fallback */ "secp256r1"});

        // Given unresolved array elements, when setting named groups, then skip the array.
        // {must_not_match}
        params.setNamedGroups(new String[] {group});
        // {must_not_match}
        params.setNamedGroups(new String[] {"x25519", group});
        // {must_not_match}
        params.setNamedGroups(new String[] {config.getGroup(), "x25519"});
        // {must_not_match}
        params.setNamedGroups(groups);
        // {must_not_match}
        params.getNamedGroups();
    }
}
