package com.example.pqc;

public class NamedGroupsProperty {
    private static final String GROUPS = "x25519,secp256r1";
    private static final String HYBRID = "SecP256r1MLKEM768,x25519";

    void configure(String groups) {
        // Given a classical-only literal, when setting named groups, then report it.
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", "x25519,secp256r1,secp384r1");
        // {must_match}
        java.lang.System.setProperty("jdk.tls.namedGroups", "ffdhe2048");
        // Given a resolvable constant, when setting named groups, then report it.
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", GROUPS);
        final String localGroups = "x25519";
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", localGroups);
        // {must_match}
        System.setProperty("jdk.tls.namedGroups", "x25519," + "secp256r1");

        // Given any hybrid group, when setting named groups, then do not report it.
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "X25519MLKEM768,x25519");
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "x25519,SecP384r1MLKEM1024");
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "x25519,secP256r1mLkEm768,secp384r1");
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", HYBRID);

        // Given dynamic configuration or a read, then do not report it.
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", groups);
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", config.getGroups());
        // {must_not_match}
        System.setProperty("jdk.tls.namedGroups", "x25519," + groups);
        // {must_not_match}
        System.getProperty("jdk.tls.namedGroups");
        // {must_not_match}
        System.setProperty("unrelated.namedGroups", "x25519");
    }
}
